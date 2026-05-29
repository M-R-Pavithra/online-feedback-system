package org.example;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;

import org.bson.Document;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/FeedbackServlet")

public class FeedbackServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String message = request.getParameter("message");
        String rating = request.getParameter("rating");

        try {

            MongoDatabase database =
                    MongoDBConnection.getDatabase();

            MongoCollection<Document> collection =
                    database.getCollection("feedback");

            Document doc = new Document("name", name)
                    .append("email", email)
                    .append("message", message)
                    .append("rating", rating);

            collection.insertOne(doc);

            out.println("<h1>Feedback Submitted Successfully!</h1>");

        } catch(Exception e) {

            out.println("<h2>Error:</h2>");
            out.println(e);

        }
    }
}