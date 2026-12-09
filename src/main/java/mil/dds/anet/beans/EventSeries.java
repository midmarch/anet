package mil.dds.anet.beans;

import graphql.GraphQLContext;
import io.leangen.graphql.annotations.GraphQLInputField;
import io.leangen.graphql.annotations.GraphQLQuery;
import io.leangen.graphql.annotations.GraphQLRootContext;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import mil.dds.anet.utils.IdDataLoaderKey;
import mil.dds.anet.views.UuidFetcher;

public class EventSeries extends AbstractCommonEvent
    implements WithOwnerTenant, RelatableObject, SubscribableObject {

  // non-GraphQL input; assigned by the server
  private String ownerTenantUuid;

  @Override
  public String getOwnerTenantUuid() {
    return ownerTenantUuid;
  }

  @Override
  public void setOwnerTenantUuid(String ownerTenantUuid) {
    this.ownerTenantUuid = ownerTenantUuid;
  }

  @GraphQLQuery(name = "ownerTenant")
  public CompletableFuture<Tenant> loadOwnerTenant(@GraphQLRootContext GraphQLContext context) {
    return new UuidFetcher<Tenant>().load(context, IdDataLoaderKey.TENANTS, ownerTenantUuid);
  }

  // annotated below
  private List<GenericRelatedObject> hostRelatedObjects;

  @GraphQLQuery(name = "hostRelatedObjects")
  public CompletableFuture<List<GenericRelatedObject>> loadHostRelatedObjects(
      @GraphQLRootContext GraphQLContext context) {
    if (hostRelatedObjects != null) {
      return CompletableFuture.completedFuture(hostRelatedObjects);
    }
    return engine().getEventSeriesDao().getRelatedObjects(context, this).thenApply(o -> {
      hostRelatedObjects = o;
      return o;
    });
  }

  @GraphQLInputField(name = "hostRelatedObjects")
  public void setHostRelatedObjects(List<GenericRelatedObject> relatedObjects) {
    this.hostRelatedObjects = relatedObjects;
  }

  public List<GenericRelatedObject> getHostRelatedObjects() {
    return hostRelatedObjects;
  }

  @Override
  public String getObjectLabel() {
    return getName();
  }
}
