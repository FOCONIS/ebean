package io.ebean.bean;

/**
 * Common base features for EntityBeanIntercept.
 */
abstract class InterceptBase implements EntityBeanIntercept {

  final EntityBean owner;
  boolean fullyLoadedBean;

  /**
   * Create with a given entity.
   */
  InterceptBase(Object ownerBean) {
    this.owner = (EntityBean) ownerBean;
  }

  /**
   * EXPERIMENTAL - Constructor only for use by serialization frameworks.
   */
  InterceptBase() {
    this.owner = null;
  }

  protected ExtensionAccessor findAccessor(int index) {
    return owner._ebean_getExtensionAccessors().findAccessor(index);
  }

  private int getOffset(ExtensionAccessor accessor) {
    return owner._ebean_getExtensionAccessors().getOffset(accessor);
  }

  protected EntityBean getExtensionBean(ExtensionAccessor accessor) {
    return owner._ebean_getExtension(accessor);
  }

  @Override
  public final EntityBean owner() {
    return owner;
  }

  @Override
  public final boolean isFullyLoadedBean() {
    return fullyLoadedBean;
  }

  @Override
  public final void setFullyLoadedBean(boolean fullyLoadedBean) {
    this.fullyLoadedBean = fullyLoadedBean;
  }

  @Override
  public final String property(int propertyIndex) {
    if (propertyIndex == -1) {
      return null;
    }
    ExtensionAccessor accessor = findAccessor(propertyIndex);
    if (accessor == null) {
      return owner._ebean_getPropertyName(propertyIndex);
    } else {
      int offset = getOffset(accessor);
      return getExtensionBean(accessor)._ebean_getPropertyName(propertyIndex - offset);
    }
  }

  @Override
  public final int findProperty(String propertyName) {
    String[] names = owner._ebean_getPropertyNames();
    int i;
    for (i = 0; i < names.length; i++) {
      if (names[i].equals(propertyName)) {
        return i;
      }
    }
    for (ExtensionAccessor acc : owner._ebean_getExtensionAccessors()) {
      names = acc.getProperties();
      for (int j = 0; j < names.length; j++) {
        if (names[j].equals(propertyName)) {
          return i;
        }
        i++;
      }
    }
    return -1;
  }

  @Override
  public final StringBuilder loadedPropertyKey() {
    final StringBuilder sb = new StringBuilder();
    final int len = propertyLength();
    for (int i = 0; i < len; i++) {
      if (isLoadedProperty(i)) {
        sb.append(i).append(',');
      }
    }
    return sb;
  }

  /**
   * Number of properties including all extension properties.
   * Subclasses use super.propertyLength() to size their state arrays.
   */
  @Override
  public int propertyLength() {
    return owner._ebean_getPropertyNames().length
      + owner._ebean_getExtensionAccessors().getPropertyLength();
  }

  @Override
  public Object value(int index) {
    ExtensionAccessor accessor = findAccessor(index);
    if (accessor == null) {
      return owner._ebean_getField(index);
    } else {
      int offset = getOffset(accessor);
      return getExtensionBean(accessor)._ebean_getField(index - offset);
    }
  }

  @Override
  public Object valueIntercept(int index) {
    ExtensionAccessor accessor = findAccessor(index);
    if (accessor == null) {
      return owner._ebean_getFieldIntercept(index);
    } else {
      int offset = getOffset(accessor);
      return getExtensionBean(accessor)._ebean_getFieldIntercept(index - offset);
    }
  }

  @Override
  public void setValue(int index, Object value) {
    ExtensionAccessor accessor = findAccessor(index);
    if (accessor == null) {
      owner._ebean_setField(index, value);
    } else {
      int offset = getOffset(accessor);
      getExtensionBean(accessor)._ebean_setField(index - offset, value);
    }
  }

  @Override
  public void setValueIntercept(int index, Object value) {
    ExtensionAccessor accessor = findAccessor(index);
    if (accessor == null) {
      owner._ebean_setFieldIntercept(index, value);
    } else {
      int offset = getOffset(accessor);
      getExtensionBean(accessor)._ebean_setFieldIntercept(index - offset, value);
    }
  }
}
