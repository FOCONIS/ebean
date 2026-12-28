package org.tests.model.virtualprop.ext;

import io.ebean.bean.NotEnhancedException;
import io.ebean.bean.extend.EntityExtension;
import jakarta.persistence.Embedded;
import org.tests.model.embedded.Eembeddable;
import org.tests.model.virtualprop.VirtualEmbeddedBase;

/**
 * Ergänzt die Testentität um ein eingebettetes Objekt.
 *
 * @author Nico Dreessen, Foconis Analytics GmbH
 * @author Knut 🐻‍❄️, Foconis Analytics GmbH
 */
@EntityExtension(VirtualEmbeddedBase.class)
public class EmbeddedExtension {

  @Embedded
  private Eembeddable details;

  public Eembeddable getDetails() {
    return details;
  }

  public void setDetails(Eembeddable details) {
    this.details = details;
  }

  public static EmbeddedExtension get(VirtualEmbeddedBase base) {
    throw new NotEnhancedException();
  }
}
