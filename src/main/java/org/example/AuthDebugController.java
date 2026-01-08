package org.example;

import io.quarkus.security.Authenticated;
import io.quarkus.security.identity.SecurityIdentity;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.Map;

@Path("/auth")
@Produces(MediaType.APPLICATION_JSON)
public class AuthDebugController {

    @Inject
    SecurityIdentity identity;

    @GET
    @Path("/me")
    @Authenticated
    public Object me() {
        return Map.of(
                "username", identity.getPrincipal().getName(),
                "roles", identity.getRoles(),
                "isAnonymous", identity.isAnonymous()
        );
    }
}
