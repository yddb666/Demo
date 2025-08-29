package com.meitu.controller;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
import java.io.IOException;
import java.util.UUID;

@WebServlet("/upload")
@MultipartConfig
public class UploadServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String path = request.getParameter("path");
        Part part = request.getPart("file");
        String name = part.getHeader("content-disposition");
        String root = "D:/imgTomcat/webapps/meitu/" + path;
        String str = name.substring(name.lastIndexOf("."), name.length() - 1);
        String fileName = UUID.randomUUID().toString() + str;
        String filename = root + "/" + fileName;
        part.write(filename);
        response.getWriter().write("/meitu/" + path+"/"+fileName);
    }

}