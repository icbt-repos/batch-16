/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject3.resources;

import com.google.gson.Gson;
import data.DBUtils;
import data.MySQLUtils;
import data.Student;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

/**
 *
 * @author ICBT
 */
@Path("students")
public class StudentResource {
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getStudents(){ 
        DBUtils utils = new MySQLUtils();
        Student[] students = utils.getStudents();
        
        Gson gson = new Gson();
        return Response
            .status(Response.Status.OK)
            .entity(gson.toJson(students))
            .build();
    }
}
