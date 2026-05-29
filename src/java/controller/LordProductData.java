package controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import hibernate.Category;
import hibernate.HibernateUtil;
import hibernate.Quality;
import hibernate.Type;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.hibernate.Criteria;
import org.hibernate.Session;

@WebServlet(name = "LordProductData", urlPatterns = {"/LordProductData"})
public class LordProductData extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        JsonObject responseObject = new JsonObject();
        responseObject.addProperty("status", false);

        Session s = HibernateUtil.getSessionFactory().openSession();
        Criteria c1 = s.createCriteria(Category.class);
        List<Category> categoryList = c1.list();  //category data tika gnnw

        Criteria c2 = s.createCriteria(Quality.class);
        List<Quality> qualityList = c2.list();

        Criteria c3 = s.createCriteria(Type.class);
        List<Type> typeList = c3.list();

        Gson gson = new Gson();
        responseObject.addProperty("status", true);

        responseObject.add("categoryList", gson.toJsonTree(categoryList)); // list ekak response eke ywn widiy
        responseObject.add("qualityList", gson.toJsonTree(qualityList));
        responseObject.add("typeList", gson.toJsonTree(typeList));

        String tojson = gson.toJson(responseObject);
        response.setContentType("application/json");
        response.getWriter().write(tojson);
    }

}
