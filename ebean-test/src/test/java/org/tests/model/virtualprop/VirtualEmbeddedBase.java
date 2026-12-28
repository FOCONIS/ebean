package org.tests.model.virtualprop;

import io.ebean.annotation.ChangeLog;
import jakarta.persistence.Entity;

/**
 * Testentität für ein eingebettetes Feld aus einer Extension.
 *
 * @author Nico Dreessen, Foconis Analytics GmbH
 * @author Knut 🐻‍❄️, Foconis Analytics GmbH
 */
@Entity
@ChangeLog
public class VirtualEmbeddedBase extends AbstractVirtualBase {
}
