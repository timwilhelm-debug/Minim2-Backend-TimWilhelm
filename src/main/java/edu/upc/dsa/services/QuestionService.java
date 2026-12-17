package edu.upc.dsa.services;

import edu.upc.dsa.models.Question;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Path("/question")
public class QuestionService {

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response newQuestion(Question question) {
        if (question == null || question.getMessage() == null || question.getMessage().equals("")) {
            return Response.status(400).entity("{\"error\":\"Falta el missatge\"}").build();
        }
        System.out.println("Consulta rebuda: " + question);
        return Response.status(201).entity(question).build();
    }
}
