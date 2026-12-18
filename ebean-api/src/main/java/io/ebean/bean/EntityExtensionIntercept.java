package io.ebean.bean;

import io.ebean.ValuePair;

import java.util.Map;
import java.util.Set;

/**
 * Intercept for classes annotated with &#64;EntityExtension. The intercept will delegate all calls to the base intercept of the
 * ExtendableBean and adds given offset to all field operations.
 *
 * @author Roland Praml, FOCONIS AG
 */
public class EntityExtensionIntercept implements EntityBeanIntercept {
  private final EntityBeanIntercept base;
  private final int offset;

  public EntityExtensionIntercept(Object ownerBean, int offset, EntityBean base) {
    this.base = base._ebean_getIntercept();
    this.offset = offset;
  }

  @Override
  public EntityBean owner() {
    throw new UnsupportedOperationException();
  }

  @Override
  public PersistenceContext persistenceContext() {
    throw new UnsupportedOperationException();
  }

  @Override
  public void setPersistenceContext(PersistenceContext persistenceContext) {
    throw new UnsupportedOperationException();
  }

  @Override
  public void setNodeUsageCollector(NodeUsageCollector usageCollector) {
    throw new UnsupportedOperationException();
  }

  @Override
  public Object ownerId() {
    throw new UnsupportedOperationException();
  }

  @Override
  public void setOwnerId(Object ownerId) {
    throw new UnsupportedOperationException();
  }

  @Override
  public Object embeddedOwner() {
    throw new UnsupportedOperationException();
  }

  @Override
  public int embeddedOwnerIndex() {
    throw new UnsupportedOperationException();
  }

  @Override
  public void clearGetterCallback() {
    throw new UnsupportedOperationException();
  }

  @Override
  public void registerGetterCallback(PreGetterCallback getterCallback) {
    throw new UnsupportedOperationException();
  }

  @Override
  public void setEmbeddedOwner(EntityBean parentBean, int embeddedOwnerIndex) {
    throw new UnsupportedOperationException();
  }

  @Override
  public void setBeanLoader(BeanLoader beanLoader, PersistenceContext ctx) {
    throw new UnsupportedOperationException();
  }

  @Override
  public void setBeanLoader(BeanLoader beanLoader) {
    throw new UnsupportedOperationException();
  }

  @Override
  public boolean isFullyLoadedBean() {
    throw new UnsupportedOperationException();
  }

  @Override
  public void setFullyLoadedBean(boolean fullyLoadedBean) {
    throw new UnsupportedOperationException();
  }

  @Override
  public boolean isPartial() {
    throw new UnsupportedOperationException();
  }

  @Override
  public boolean isDirty() {
    throw new UnsupportedOperationException();
  }

  @Override
  public void setEmbeddedDirty(int embeddedProperty) {
    throw new UnsupportedOperationException();
  }

  @Override
  public void setDirty(boolean dirty) {
    throw new UnsupportedOperationException();
  }

  @Override
  public boolean isNew() {
    throw new UnsupportedOperationException();
  }

  @Override
  public boolean isNewOrDirty() {
    throw new UnsupportedOperationException();
  }

  @Override
  public boolean hasIdOnly(int idIndex) {
    throw new UnsupportedOperationException();
  }

  @Override
  public boolean isReference() {
    throw new UnsupportedOperationException();
  }

  @Override
  public void setReference(int idPos) {
    throw new UnsupportedOperationException();
  }

  @Override
  public void setLoadedFromCache(boolean loadedFromCache) {
    throw new UnsupportedOperationException();
  }

  @Override
  public boolean isLoadedFromCache() {
    throw new UnsupportedOperationException();
  }

  @Override
  public void setForceUpdate(boolean forceUpdate) {
    throw new UnsupportedOperationException();
  }

  @Override
  public boolean isUpdate() {
    throw new UnsupportedOperationException();
  }

  @Override
  public boolean isLoaded() {
    throw new UnsupportedOperationException();
  }

  @Override
  public void setNew() {
    throw new UnsupportedOperationException();
  }

  @Override
  public void setLoaded() {
    throw new UnsupportedOperationException();
  }

  @Override
  public void setLoadedLazy() {
    throw new UnsupportedOperationException();
  }

  @Override
  public void setLazyLoadFailure(Object ownerId) {
    throw new UnsupportedOperationException();
  }

  @Override
  public boolean isLazyLoadFailure() {
    throw new UnsupportedOperationException();
  }

  @Override
  public boolean isDisableLazyLoad() {
    throw new UnsupportedOperationException();
  }

  @Override
  public void setDisableLazyLoad(boolean disableLazyLoad) {
    throw new UnsupportedOperationException();
  }

  @Override
  public void setEmbeddedLoaded(Object embeddedBean) {
    throw new UnsupportedOperationException();
  }

  @Override
  public boolean isEmbeddedNewOrDirty(Object embeddedBean) {
    throw new UnsupportedOperationException();
  }

  @Override
  public Object origValue(int propertyIndex) {
    throw new UnsupportedOperationException();
  }

  @Override
  public int findProperty(String propertyName) {
    throw new UnsupportedOperationException();
  }

  @Override
  public String property(int propertyIndex) {
    throw new UnsupportedOperationException();
  }

  @Override
  public int propertyLength() {
    throw new UnsupportedOperationException();
  }

  @Override
  public void setPropertyLoaded(String propertyName, boolean loaded) {
    throw new UnsupportedOperationException();
  }

  @Override
  public void setPropertyUnloaded(int propertyIndex) {
    throw new UnsupportedOperationException();
  }

  @Override
  public void setLoadedProperty(int propertyIndex) {
    throw new UnsupportedOperationException();
  }

  @Override
  public void setLoadedPropertyAll() {
    throw new UnsupportedOperationException();
  }

  @Override
  public boolean isLoadedProperty(int propertyIndex) {
    throw new UnsupportedOperationException();
  }

  @Override
  public boolean isChangedProperty(int propertyIndex) {
    throw new UnsupportedOperationException();
  }

  @Override
  public boolean isDirtyProperty(int propertyIndex) {
    throw new UnsupportedOperationException();
  }

  @Override
  public void markPropertyAsChanged(int propertyIndex) {
    throw new UnsupportedOperationException();
  }

  @Override
  public void setChangedProperty(int propertyIndex) {
    throw new UnsupportedOperationException();
  }

  @Override
  public void setChangeLoaded(int propertyIndex) {
    throw new UnsupportedOperationException();
  }

  @Override
  public void setEmbeddedPropertyDirty(int propertyIndex) {
    throw new UnsupportedOperationException();
  }

  @Override
  public void setOriginalValue(int propertyIndex, Object value) {
    throw new UnsupportedOperationException();
  }

  @Override
  public void setOriginalValueForce(int propertyIndex, Object value) {
    throw new UnsupportedOperationException();
  }

  @Override
  public void setNewBeanForUpdate() {
    throw new UnsupportedOperationException();
  }

  @Override
  public Set<String> loadedPropertyNames() {
    throw new UnsupportedOperationException();
  }

  @Override
  public boolean[] dirtyProperties() {
    throw new UnsupportedOperationException();
  }

  @Override
  public Set<String> dirtyPropertyNames() {
    throw new UnsupportedOperationException();
  }

  @Override
  public void addDirtyPropertyNames(Set<String> props, String prefix) {
    throw new UnsupportedOperationException();
  }

  @Override
  public boolean hasDirtyProperty(Set<String> propertyNames) {
    throw new UnsupportedOperationException();
  }

  @Override
  public Map<String, ValuePair> dirtyValues() {
    throw new UnsupportedOperationException();
  }

  @Override
  public void addDirtyPropertyValues(Map<String, ValuePair> dirtyValues, String prefix) {
    throw new UnsupportedOperationException();
  }

  @Override
  public void addDirtyPropertyValues(BeanDiffVisitor visitor) {
    throw new UnsupportedOperationException();
  }

  @Override
  public StringBuilder dirtyPropertyKey() {
    throw new UnsupportedOperationException();
  }

  @Override
  public void addDirtyPropertyKey(StringBuilder sb) {
    throw new UnsupportedOperationException();
  }

  @Override
  public StringBuilder loadedPropertyKey() {
    throw new UnsupportedOperationException();
  }

  @Override
  public boolean[] loaded() {
    throw new UnsupportedOperationException();
  }

  @Override
  public int lazyLoadPropertyIndex() {
    throw new UnsupportedOperationException();
  }

  @Override
  public String lazyLoadProperty() {
    throw new UnsupportedOperationException();
  }

  @Override
  public void loadBean(int loadProperty) {
    throw new UnsupportedOperationException();
  }

  @Override
  public void loadBeanInternal(int loadProperty, BeanLoader loader) {
    throw new UnsupportedOperationException();
  }

  @Override
  public void initialisedMany(int propertyIndex) {
    throw new UnsupportedOperationException();
  }

  @Override
  public void preGetterCallback(int propertyIndex) {
    throw new UnsupportedOperationException();
  }

  @Override
  public void preGetId() {
    throw new UnsupportedOperationException();
  }

  @Override
  public void preGetter(int propertyIndex) {
    base.preGetter(propertyIndex + offset);
  }

  @Override
  public void preSetterMany(boolean interceptField, int propertyIndex, Object oldValue, Object newValue) {
    base.preSetterMany(interceptField, propertyIndex + offset, oldValue, newValue);
  }

  @Override
  public void setChangedPropertyValue(int propertyIndex, boolean setDirtyState, Object origValue) {
    throw new UnsupportedOperationException();
  }

  @Override
  public void setDirtyStatus() {
    throw new UnsupportedOperationException();
  }

  @Override
  public void preSetter(boolean intercept, int propertyIndex, Object oldValue, Object newValue) {
    base.preSetter(intercept, propertyIndex + offset, oldValue, newValue);
  }

  @Override
  public void preSetter(boolean intercept, int propertyIndex, boolean oldValue, boolean newValue) {
    base.preSetter(intercept, propertyIndex + offset, oldValue, newValue);
  }

  @Override
  public void preSetter(boolean intercept, int propertyIndex, int oldValue, int newValue) {
    base.preSetter(intercept, propertyIndex + offset, oldValue, newValue);
  }

  @Override
  public void preSetter(boolean intercept, int propertyIndex, long oldValue, long newValue) {
    base.preSetter(intercept, propertyIndex + offset, oldValue, newValue);
  }

  @Override
  public void preSetter(boolean intercept, int propertyIndex, double oldValue, double newValue) {
    base.preSetter(intercept, propertyIndex + offset, oldValue, newValue);
  }

  @Override
  public void preSetter(boolean intercept, int propertyIndex, float oldValue, float newValue) {
    base.preSetter(intercept, propertyIndex + offset, oldValue, newValue);
  }

  @Override
  public void preSetter(boolean intercept, int propertyIndex, short oldValue, short newValue) {
    base.preSetter(intercept, propertyIndex + offset, oldValue, newValue);
  }

  @Override
  public void preSetter(boolean intercept, int propertyIndex, char oldValue, char newValue) {
    base.preSetter(intercept, propertyIndex + offset, oldValue, newValue);
  }

  @Override
  public void preSetter(boolean intercept, int propertyIndex, byte oldValue, byte newValue) {
    base.preSetter(intercept, propertyIndex + offset, oldValue, newValue);
  }

  @Override
  public void preSetter(boolean intercept, int propertyIndex, char[] oldValue, char[] newValue) {
    base.preSetter(intercept, propertyIndex + offset, oldValue, newValue);
  }

  @Override
  public void preSetter(boolean intercept, int propertyIndex, byte[] oldValue, byte[] newValue) {
    base.preSetter(intercept, propertyIndex + offset, oldValue, newValue);
  }

  @Override
  public void setOldValue(int propertyIndex, Object oldValue) {
    throw new UnsupportedOperationException();
  }

  @Override
  public int sortOrder() {
    throw new UnsupportedOperationException();
  }

  @Override
  public void setSortOrder(int sortOrder) {
    throw new UnsupportedOperationException();
  }

  @Override
  public void setDeletedFromCollection(boolean deletedFromCollection) {
    throw new UnsupportedOperationException();
  }

  @Override
  public boolean isOrphanDelete() {
    throw new UnsupportedOperationException();
  }

  @Override
  public void setLoadError(int propertyIndex, Exception t) {
    throw new UnsupportedOperationException();
  }

  @Override
  public Map<String, Exception> loadErrors() {
    throw new UnsupportedOperationException();
  }

  @Override
  public boolean isChangedProp(int propertyIndex) {
    throw new UnsupportedOperationException();
  }

  @Override
  public MutableValueInfo mutableInfo(int propertyIndex) {
    throw new UnsupportedOperationException();
  }

  @Override
  public void mutableInfo(int propertyIndex, MutableValueInfo info) {
    throw new UnsupportedOperationException();
  }

  @Override
  public void mutableNext(int propertyIndex, MutableValueNext next) {
    throw new UnsupportedOperationException();
  }

  @Override
  public String mutableNext(int propertyIndex) {
    throw new UnsupportedOperationException();
  }

  @Override
  public Object value(int propertyIndex) {
    return base.value(propertyIndex + offset);
  }

  @Override
  public Object valueIntercept(int propertyIndex) {
    return base.valueIntercept(propertyIndex + offset);
  }

  @Override
  public void setValue(int propertyIndex, Object value) {
    base.setValue(propertyIndex + offset, value);
  }

  @Override
  public void setValueIntercept(int propertyIndex, Object value) {
    base.setValueIntercept(propertyIndex + offset, value);
  }

  @Override
  public boolean freeze() {
    throw new UnsupportedOperationException();
  }
}
