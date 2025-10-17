package com.todo;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import java.util.*;

public class ToDoServlet extends HttpServlet {

    // persist data in a simple text file under your Tomcat temp directory
    private static final String DATA_FILE = System.getProperty("java.io.tmpdir") + "/todo-data.txt";
    private final ToDoList todos = new ToDoList();

    @Override
    public void init() throws ServletException {
        // load existing items when servlet starts
        File file = new File(DATA_FILE);
        if (file.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    if (!line.isBlank()) todos.add(line);
                }
            } catch (IOException e) {
                throw new ServletException("Failed to load data", e);
            }
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        List<ToDoItem> items = todos.list();

        out.println("<html>");
        out.println("<head><title>My To-Do List</title>");
        out.println("<link rel='stylesheet' href='styles.css'>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h1>📝 My To-Do List</h1>");

        // add form
        out.println("<form method='post'>");
        out.println("<input type='text' name='text' placeholder='Add a new task...' required>");
        out.println("<input type='submit' name='action' value='Add'>");
        out.println("<input type='submit' name='action' value='Show List'>");
        out.println("</form><hr>");

        // print list
        if (items.isEmpty()) {
            out.println("<p class='empty'>(no items yet)</p>");
        } else {
            out.println("<ul>");
            for (ToDoItem it : items) {
                out.println("<li>");
                out.println("#" + it.id + " " + it.text);
                out.println("<form method='post' style='display:inline'>");
                out.println("<input type='hidden' name='deleteId' value='" + it.id + "'>");
                out.println("<input type='submit' name='action' value='Delete'>");
                out.println("</form>");
                out.println("</li>");
            }
            out.println("</ul>");
        }

        out.println("</body></html>");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("Add".equals(action)) {
            String text = request.getParameter("text");
            if (text != null && !text.isBlank()) {
                todos.add(text);
                saveToFile();
            }
        } else if ("Delete".equals(action)) {
            String idStr = request.getParameter("deleteId");
            if (idStr != null && !idStr.isBlank()) {
                int id = Integer.parseInt(idStr);
                todos.delete(id);
                saveToFile();
            }
        } else if ("Show List".equals(action)) {
            // no-op, just reloads the list
        }

        response.sendRedirect("todos");
    }

    private void saveToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(DATA_FILE, false))) {
            for (ToDoItem it : todos.list()) {
                writer.println(it.text);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
