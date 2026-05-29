
package controller;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@MultipartConfig
@WebServlet(name = "SaveProduct", urlPatterns = {"/SaveProduct"})
public class SaveProduct extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String productName = request.getParameter("productName");
        String author = request.getParameter("author");
        String categorySelect = request.getParameter("categorySelect");
        String price = request.getParameter("price");
        String qty = request.getParameter("qty");
        String typeSelect = request.getParameter("typeSelect");
        String conditionSelect = request.getParameter("conditionSelect");
        String img1 = request.getParameter("img1");
        String description = request.getParameter("description");
        
    }

}
