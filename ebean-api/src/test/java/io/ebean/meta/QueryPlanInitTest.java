package io.ebean.meta;

import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

class QueryPlanInitTest {

  @Test
  void initialQueryPlanInit() {
    var init = new QueryPlanInit();
    assertThat(init.isEmpty()).isTrue();
    assertThat(init.isAll()).isFalse();
    assertThat(init.thresholdMicros()).isEqualTo(0L);
  }

  @Test
  void add_all() {
    var init = new QueryPlanInit();
    init.add("all", 57L);

    assertThat(init.isEmpty()).isFalse();
    assertThat(init.isAll()).isTrue();
    assertThat(init.thresholdMicros()).isEqualTo(57L);
  }

  @Test
  void addWithThresholds() {
    var init = new QueryPlanInit();
    init.thresholdMicros(1000);
    init.add("xOne", 0);
    init.add("xTwo", 2000L);

    assertThat(init.isEmpty()).isFalse();
    assertThat(init.isAll()).isFalse();
    assertThat(init.includeHash("xJunk")).isFalse();
    assertThat(init.includeHash("xOne")).isTrue();
    assertThat(init.includeHash("xTwo")).isTrue();
    assertThat(init.thresholdMicros("xJunk")).isEqualTo(1000L);
    assertThat(init.thresholdMicros("xOne")).isEqualTo(1000L);
    assertThat(init.thresholdMicros("xTwo")).isEqualTo(2000L);
  }

  /**
   * Die bisherige Hash-API verändert dieselbe Auswahl wie die neue API und erhält individuelle Schwellwerte.
   */
  @Test
  void legacyHashSelection() {
    var init = new QueryPlanInit();
    init.thresholdMicros(1000);
    init.hashes(Set.of("one", "two"));
    init.add("two", 2000);

    Set<String> hashes = init.hashes();
    assertThat(hashes.add("two")).isFalse();
    assertThat(init.thresholdMicros("two")).isEqualTo(2000);
    assertThat(hashes.remove("two")).isTrue();
    assertThat(hashes.add("three")).isTrue();
    assertThat(init.includeHash("two")).isFalse();
    assertThat(init.thresholdMicros("three")).isEqualTo(1000);

    init.hashes(hashes);
    assertThat(hashes).containsExactlyInAnyOrder("one", "three");
    hashes.clear();
    assertThat(init.isEmpty()).isTrue();
  }
}
