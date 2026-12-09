package mil.dds.anet.beans;

/**
 * An entity with exactly one owning tenant.
 *
 * <p>
 * The owner is assigned by the server when the entity is created (from the validated acting tenant,
 * or derived from a related entity) and is never accepted from client input. Ordinary updates do
 * not change it.
 */
public interface WithOwnerTenant {

  String getOwnerTenantUuid();

  void setOwnerTenantUuid(String ownerTenantUuid);

  /**
   * @return whether this entity may (still) be persisted without an owning tenant; only pending
   *         self-onboarding users qualify
   */
  default boolean allowsUnassignedOwnerTenant() {
    return false;
  }
}
