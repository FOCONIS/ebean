package org.tests.merge;

import io.ebean.DB;
import io.ebean.ValuePair;
import io.ebean.xtest.BaseTestCase;
import org.junit.jupiter.api.Test;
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
}
