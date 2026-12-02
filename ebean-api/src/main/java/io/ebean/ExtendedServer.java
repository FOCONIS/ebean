package io.ebean;

import java.time.Clock;

/**
 * The extended API for Database.
 */
public interface ExtendedServer {

  /**
   * Change the clock for generated timestamps in tests.
   *
   * @deprecated New tests can configure their own database with {@link DatabaseBuilder#clock(Clock)}.
   */
  @Deprecated
  void setClock(Clock clock);

}
