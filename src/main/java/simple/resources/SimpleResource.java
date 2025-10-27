package simple.resources;


import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/database")
@Produces(MediaType.APPLICATION_JSON)
public class SimpleResource {
    @GET
    public List<String> getCollections() {
        return List.of("coll-1", "coll-2");
    }
}
