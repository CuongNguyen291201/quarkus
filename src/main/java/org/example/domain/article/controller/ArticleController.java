package org.example.domain.article.controller;

import io.quarkus.security.Authenticated;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;
import org.example.domain.article.dto.ArticleCreateDTO;
import org.example.domain.article.dto.ArticleResponse;
import org.example.domain.article.dto.ArticleUpdateDTO;
import org.example.domain.article.service.IArticleService;

import java.util.List;

@Path("/articles")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "Article", description = "Article management APIs")
public class ArticleController {

    @Inject
    IArticleService articleService;

    @GET
    @Operation(summary = "List articles")
    public List<ArticleResponse> list() {
        return articleService.list();
    }

    @GET
    @Path("/{id}")
    @Operation(summary = "Get article by id")
    public ArticleResponse getById(@PathParam("id") Long id) {
        return articleService.getById(id);
    }

    @POST
    @Operation(summary = "Create article")
    @RolesAllowed({"ADMIN", "USER"})
    @Authenticated
    public Response create(@Valid ArticleCreateDTO request) {
        ArticleResponse response = articleService.create(request);
        return Response.status(Response.Status.CREATED)
                .entity(response)
                .build();
    }

    @PUT
    @Path("/{id}")
    @Operation(summary = "Update article (partial update supported)")
    @RolesAllowed({"ADMIN", "USER"})
    @Authenticated
    public ArticleResponse update(
            @PathParam("id") Long id,
            @Valid ArticleUpdateDTO request
    ) {
        return articleService.update(id, request);
    }

    @DELETE
    @Path("/{id}")
    @Operation(summary = "Delete article")
    @RolesAllowed({"ADMIN"})
    @Authenticated
    public Response delete(@PathParam("id") Long id) {
        articleService.delete(id);
        return Response.noContent().build();
    }
}
