package org.tests.merge;

import io.ebean.BeanMergeOptions;
import io.ebean.DB;
import io.ebean.ValuePair;
import io.ebean.test.LoggedSql;
import io.ebean.xtest.BaseTestCase;
import io.ebeaninternal.server.transaction.DefaultPersistenceContext;
import jakarta.persistence.OptimisticLockException;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.tests.model.basic.Address;
import org.tests.model.basic.Contact;
import org.tests.model.basic.Customer;
import org.tests.model.json.EBasicJsonMap;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.tuple;

/**
 * @author Martin Trojak, Foconis Analytics GmbH
 */
class TestMergeBeans extends BaseTestCase {

  @Test
  void mergeBeans_copiesLoadedScalarsAndMarksExistingDirty() {
    EBasicJsonMap saved = new EBasicJsonMap();
    saved.setName("before");
    DB.save(saved);
    EBasicJsonMap existing = DB.find(EBasicJsonMap.class, saved.getId());

    EBasicJsonMap bean = new EBasicJsonMap();
    bean.setName("after");

    EBasicJsonMap merged = DB.getDefault().mergeBeans(bean, existing, null);

    assertThat(merged).isSameAs(existing);
    assertThat(existing.getName()).isEqualTo("after");
    Map<String, ValuePair> dirty = DB.beanState(existing).dirtyValues();
    assertThat(dirty).containsOnlyKeys("name");
    assertThat(dirty.get("name").getOldValue()).isEqualTo("before");

    DB.delete(existing);
  }

  @Test
  void mergeBeans_clonesMutableValues() {
    EBasicJsonMap saved = new EBasicJsonMap();
    saved.setName("json");
    DB.save(saved);
    EBasicJsonMap existing = DB.find(EBasicJsonMap.class, saved.getId());

    Map<String, Object> content = new LinkedHashMap<>();
    content.put("a", 1L);
    EBasicJsonMap bean = new EBasicJsonMap();
    bean.setContent(content);

    DB.getDefault().mergeBeans(bean, existing, null);
    content.put("b", 2L);

    assertThat(existing.getContent()).isNotSameAs(content);
    assertThat(existing.getContent()).containsOnlyKeys("a");
    assertThat(DB.beanState(existing).dirtyValues()).containsOnlyKeys("content");

    DB.delete(existing);
  }

  @Test
  @Disabled("red: BeanMergeHelp calls setLoaded() on a merged reference, which clears all change flags, so save writes nothing (also in 14.11)")
  void mergeBeans_intoReference_unmergedPropertiesStillLazyLoad() {
    Map<String, Object> content = new LinkedHashMap<>();
    content.put("a", 1L);
    EBasicJsonMap saved = new EBasicJsonMap();
    saved.setName("first");
    saved.setContent(content);
    DB.save(saved);

    EBasicJsonMap bean = new EBasicJsonMap();
    bean.setName("changed");
    EBasicJsonMap ref = DB.reference(EBasicJsonMap.class, saved.getId());

    DB.getDefault().mergeBeans(bean, ref, null);

    assertThat(ref.getContent()).containsOnlyKeys("a");
    assertThat(ref.getName()).isEqualTo("changed");
    assertThat(DB.beanState(ref).changedProps()).containsOnly("name");

    DB.delete(EBasicJsonMap.class, saved.getId());
  }

  @Test
  void mergeBeans_manyToOneWithOtherId_replacesAssociationAndKeepsOldBean() {
    Address address1 = new Address();
    address1.setLine1("address1");
    DB.save(address1);
    Address address2 = new Address();
    address2.setLine1("address2");
    DB.save(address2);

    Customer a = new Customer();
    a.setName("A");
    a.setBillingAddress(address1);
    a.setShippingAddress(address1);
    DB.save(a);

    Customer b = new Customer();
    b.setName("B");
    b.setBillingAddress(address2);
    b.setShippingAddress(address2);

    DB.getDefault().mergeBeans(b, a, new BeanMergeOptions());

    assertThat(a.getBillingAddress()).isEqualTo(address2);
    assertThat(a.getShippingAddress()).isSameAs(a.getBillingAddress());
    assertThat(address1.getId()).isNotEqualTo(address2.getId());
    assertThat(address1.getLine1()).isEqualTo("address1");

    DB.delete(Customer.class, a.getId());
    DB.delete(Address.class, address1.getId());
    DB.delete(Address.class, address2.getId());
  }

  @Test
  void mergeBeans_collection_keepsOnlyIncomingItemsAndUpdatesThemInPlace() {
    Customer saved = new Customer();
    saved.setName("collection");
    Contact alfred = new Contact("Alfred", "P");
    Contact anton = new Contact("Anton", "P");
    saved.getContacts().add(alfred);
    saved.getContacts().add(anton);
    DB.save(saved);

    Customer existing = DB.find(Customer.class, saved.getId());
    Contact existingAlfred = existing.getContacts().stream()
      .filter(contact -> contact.getId() == alfred.getId())
      .findFirst().orElseThrow();

    Contact incoming = new Contact();
    incoming.setId(alfred.getId());
    incoming.setLastName("changed");
    Customer bean = new Customer();
    bean.getContacts().add(incoming);

    DB.getDefault().mergeBeans(bean, existing, null);

    assertThat(existing.getContacts()).hasSize(1);
    assertThat(existing.getContacts().get(0)).isSameAs(existingAlfred);
    assertThat(existingAlfred.getLastName()).isEqualTo("changed");
    assertThat(existingAlfred.getFirstName()).isEqualTo("Alfred");

    DB.delete(Customer.class, saved.getId());
  }

  @Test
  void mergeBeans_collectionWithoutClear_appendsLikeAdd() {
    Customer saved = new Customer();
    saved.setName("collection");
    Contact alfred = new Contact("Alfred", "P");
    Contact anton = new Contact("Anton", "P");
    saved.getContacts().add(alfred);
    saved.getContacts().add(anton);
    DB.save(saved);

    Customer existing = DB.find(Customer.class, saved.getId());
    Contact existingAlfred = existing.getContacts().stream()
      .filter(contact -> contact.getId() == alfred.getId())
      .findFirst().orElseThrow();

    Contact incoming = new Contact();
    incoming.setId(alfred.getId());
    incoming.setLastName("changed");
    Customer bean = new Customer();
    bean.getContacts().add(incoming);
    bean.getContacts().add(new Contact("Berta", "P"));

    BeanMergeOptions options = new BeanMergeOptions();
    options.setClearCollections(false);
    DB.getDefault().mergeBeans(bean, existing, options);

    assertThat(existing.getContacts()).extracting(Contact::getFirstName)
      .containsExactlyInAnyOrder("Alfred", "Anton", "Alfred", "Berta");
    assertThat(existing.getContacts()).filteredOn(contact -> contact == existingAlfred).hasSize(2);
    assertThat(existingAlfred.getLastName()).isEqualTo("changed");

    DB.save(existing);
    Customer reloaded = DB.find(Customer.class).setUseCache(false).where().idEq(saved.getId()).findOne();
    assertThat(reloaded.getContacts()).extracting(Contact::getFirstName, Contact::getLastName)
      .containsExactlyInAnyOrder(tuple("Alfred", "changed"), tuple("Anton", "P"), tuple("Berta", "P"));

    DB.delete(Customer.class, saved.getId());
  }

  @Test
  void mergeBeans_withMergeVersion_staleVersionFailsOnSave() {
    EBasicJsonMap saved = new EBasicJsonMap();
    saved.setName("first");
    DB.save(saved);
    EBasicJsonMap client = DB.find(EBasicJsonMap.class, saved.getId());

    EBasicJsonMap other = DB.find(EBasicJsonMap.class, saved.getId());
    other.setName("other");
    DB.save(other);

    EBasicJsonMap existing = DB.find(EBasicJsonMap.class, saved.getId());
    client.setName("client");
    BeanMergeOptions options = new BeanMergeOptions();
    options.setMergeVersion(true);
    DB.getDefault().mergeBeans(client, existing, options);

    assertThatThrownBy(() -> DB.save(existing)).isInstanceOf(OptimisticLockException.class);

    DB.delete(EBasicJsonMap.class, saved.getId());
  }

  @Test
  void mergeBeans_intoNewBean_takesOverIncomingId() {
    EBasicJsonMap bean = new EBasicJsonMap();
    bean.setId(4711L);
    bean.setName("import");

    EBasicJsonMap created = DB.getDefault().mergeBeans(bean, null, null);

    assertThat(created).isNotSameAs(bean);
    assertThat(created.getId()).isEqualTo(4711L);
  }

  @Test
  void mergeBeans_mergeHandler_getsPathAndCanSkipProperties() {
    Address address = new Address();
    address.setLine1("new line");
    address.setCity("new city");
    Customer bean = new Customer();
    bean.setName("name");
    bean.setBillingAddress(address);

    List<String> paths = new ArrayList<>();
    BeanMergeOptions options = new BeanMergeOptions();
    options.setMergeHandler((b, e, property, path) -> {
      String fullPath = path == null ? property.name() : path + "." + property.name();
      paths.add(fullPath);
      return !fullPath.equals("billingAddress.city");
    });
    Customer existing = new Customer();
    DB.getDefault().mergeBeans(bean, existing, options);

    assertThat(paths).containsExactlyInAnyOrder("name", "billingAddress", "billingAddress.line1", "billingAddress.city");
    assertThat(existing.getBillingAddress().getLine1()).isEqualTo("new line");
    assertThat(existing.getBillingAddress().getCity()).isNull();
  }

  @Test
  void mergeBeans_idOnlyReference_setsReferenceWithoutQuery() {
    Address address = new Address();
    address.setLine1("referenced");
    DB.save(address);
    Customer bean = DB.json().toBean(Customer.class, "{\"billingAddress\":{\"id\":" + address.getId() + "}}");
    Customer existing = new Customer();

    LoggedSql.start();
    DB.getDefault().mergeBeans(bean, existing, null);
    assertThat(LoggedSql.stop()).isEmpty();

    assertThat(DB.beanState(existing.getBillingAddress()).isReference()).isTrue();
    assertThat(existing.getBillingAddress().getLine1()).isEqualTo("referenced");

    DB.delete(Address.class, address.getId());
  }

  @Test
  @Disabled("red: BeanMergeHelp ignores addExistingToPersistenceContext and always uses true (also in 14.11)")
  void mergeBeans_withoutAddExistingToPersistenceContext_doesNotReuseExistingItems() {
    Customer saved = new Customer();
    saved.setName("collection");
    Contact alfred = new Contact("Alfred", "P");
    saved.getContacts().add(alfred);
    DB.save(saved);

    Customer existing = DB.find(Customer.class, saved.getId());
    Contact existingAlfred = existing.getContacts().get(0);

    Contact incoming = new Contact();
    incoming.setId(alfred.getId());
    incoming.setLastName("changed");
    Customer bean = new Customer();
    bean.getContacts().add(incoming);

    BeanMergeOptions options = new BeanMergeOptions();
    options.setPersistenceContext(new DefaultPersistenceContext());
    options.setAddExistingToPersistenceContext(false);
    DB.getDefault().mergeBeans(bean, existing, options);

    assertThat(existing.getContacts()).hasSize(1);
    assertThat(existing.getContacts().get(0)).isNotSameAs(existingAlfred);
    assertThat(existing.getContacts().get(0).getLastName()).isEqualTo("changed");
    assertThat(existingAlfred.getLastName()).isEqualTo("P");

    DB.delete(Customer.class, saved.getId());
  }
}
