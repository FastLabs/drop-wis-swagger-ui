package simple.resources;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import simple.resources.model.OperationalMode;
import simple.resources.model.ResourceOperationMode;
import simple.resources.model.ServerSetOperationalMode;

import java.util.Arrays;
import java.util.List;

@Path("/opreationmode")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class OperationModeResource {

    @GET()
    public List<ResourceOperationMode> getStorageResourceModes() {
        return Arrays.asList(new ResourceOperationMode("x*", OperationalMode.BLOCKED));
    }

    @GET()
    @Path("/{dbRegEx}/{colRegEx}")
    public ResourceOperationMode getResourceOperationMode(@PathParam("dbRegEx") String dbRegEx
            , @PathParam("colRegEx") String collRegEx) {
        return new ResourceOperationMode(String.format("%s/%s", dbRegEx, collRegEx), OperationalMode.READ_WRITE);
    }

    @POST
    @Path("/{dbRegEx}/{colRegEx}/{operationalMode}")
    public ResourceOperationMode updateOperationalMode(
            @PathParam("dbRegEx") String dbRegEx,
            @PathParam("colRegEx") @DefaultValue("*") String collRegEx,
            @PathParam("operationalMode") OperationalMode resourceOperationMode) {
        //String coll = collRegEx.orElse("*");
        return new ResourceOperationMode(String.format("%s/%s", dbRegEx, collRegEx), resourceOperationMode);
    }

    @POST
    @Path("/{serverSet}/{operationalMode}")
    public ServerSetOperationalMode updateServerSetOperationalMode(
            @PathParam("serverSet") String serverSet,
            @PathParam("operationalMode") OperationalMode resourceOperationMode) {
        //String coll = collRegEx.orElse("*");
        return new ServerSetOperationalMode(serverSet, resourceOperationMode);
    }

    @DELETE
    @Path("/{serverSet}")
    public void resetServerSetOperationalMode(@PathParam("serverSet") String serverSet) {
        System.out.println("delete");
    }

    @DELETE
    @Path("/{dbRegEx}/{collRegEx}")
    public void resetResourceOperationalMode(@PathParam("dbRegEx") String dbRegEx,
                                             @PathParam("collRegEx") String collRegEx) {
        System.out.println("delete" + dbRegEx + "-" + collRegEx);
    }


}
