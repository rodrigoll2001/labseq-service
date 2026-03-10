package pt.altice.labseq.resource;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import pt.altice.labseq.service.LabseqService;

import java.math.BigInteger;

import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.parameters.Parameter;

@Path("/labseq")
@Produces(MediaType.TEXT_PLAIN)
public class LabseqResource {

    @Inject
    LabseqService labseqService;

    @GET
    @Path("/{n}")
    @Produces(MediaType.TEXT_PLAIN)
    @Operation(summary = "Returns the labseq sequence value for a given index")
    public BigInteger getLabseq(
            @Parameter(description = "Index of the sequence (must be non-negative)")
            @PathParam("n") int n) {

        if (n < 0) {
            throw new BadRequestException("n must be non-negative");
        }

        return labseqService.calculate(n);
    }
}