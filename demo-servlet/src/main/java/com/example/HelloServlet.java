package com.example;

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.example.model.Message;

import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class HelloServlet extends HttpServlet {

    @Override
    public void init() {
        System.out.println("Servlet initialized");
    }

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        List<Message> messageList = new ArrayList<>();
        messageList.add(new Message("First message"));
        messageList.add(new Message("That's one small step for a man, one giant leap for mankind"));
        messageList.add(new Message("I do not fear computers. I fear the lack of them"));
        req.setAttribute("messages", messageList);
        req.getRequestDispatcher("/hello.jsp").forward(req, resp);
    }

    @Override
    public void destroy() {
        System.out.println("Servlet destroyed");
    }

}