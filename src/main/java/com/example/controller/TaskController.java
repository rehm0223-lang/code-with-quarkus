package com.example.controller;


import com.example.DTO.TaskDTO;
import com.example.model.Task;
import com.example.service.TaskService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/task")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TaskController {

    @Inject
    TaskService taskService;

    @GET
    public List<Task> listAll(){
        return taskService.listAll();
    }

    @GET
    @Path("/{id}")
    public Task findById(@PathParam("id") String id){
        return taskService.findById(id);
    }

    @POST
    public Response create(TaskDTO taskDTO){
        Task task = taskService.create(taskDTO);
        return Response.status(Response.Status.CREATED).entity(task).build();
    }

    @PUT
    @Path("/{id}")
    public Task findById(@PathParam("id") String id, TaskDTO taskDTO){
        return taskService.update(id, taskDTO);
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") String id) {
        boolean removed = taskService.delete(id);
        return removed ? Response.noContent().build() : Response.status(404).build();
    }





}
