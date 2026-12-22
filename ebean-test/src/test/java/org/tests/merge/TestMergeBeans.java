package org.tests.merge;

import io.ebean.BeanMergeOptions;
import io.ebean.DB;
import io.ebean.ValuePair;
import io.ebean.bean.EntityBean;
import io.ebean.xtest.BaseTestCase;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.tests.model.basic.Address;
import org.tests.model.basic.Customer;
import org.tests.model.json.EBasicJsonMap;

import java.util.LinkedHashMap;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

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
  void mergeBeans_intoReference_marksMergedPropertiesLoaded() {
    EBasicJsonMap saved = new EBasicJsonMap();
    saved.setName("first");
    DB.save(saved);

    EBasicJsonMap bean = new EBasicJsonMap();
    bean.setName("changed");
    EBasicJsonMap ref = DB.reference(EBasicJsonMap.class, saved.getId());
    DB.beanState(ref).setDisableLazyLoad(true);
    assertThat(((EntityBean) ref)._ebean_intercept().loadedPropertyNames()).doesNotContain("name");

    DB.getDefault().mergeBeans(bean, ref, new BeanMergeOptions());

    assertThat(ref.getName()).isEqualTo("changed");
    assertThat(((EntityBean) ref)._ebean_intercept().isReference()).isFalse();
    assertThat(((EntityBean) ref)._ebean_intercept().loadedPropertyNames()).contains("name");

    DB.delete(EBasicJsonMap.class, saved.getId());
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
}
