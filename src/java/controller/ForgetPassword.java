
package controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import hibernate.HibernateUtil;
import hibernate.User;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;


@WebServlet(name = "ForgetPassword", urlPatterns = {"/ForgetPassword"})
public class ForgetPassword extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        Gson gson =  new Gson();
        JsonObject emailJson = gson.fromJson(request.getReader(), JsonObject.class);
        String email = emailJson.get("email").getAsString();
        
        JsonObject responseObject = new JsonObject();
        responseObject.addProperty("status", false);

            //db eke e type krn email eka tiyenwd blnw 
            Session s = HibernateUtil.getSessionFactory().openSession();
           
            Criteria c = s.createCriteria(User.class);
            c.add(Restrictions.eq("email" , email));
            
            if(c.list().isEmpty()){
                responseObject.addProperty("message", "Wrong Email");
            }else{
                
                HttpSession ses = request.getSession();
                ses.setAttribute("email",email);
                responseObject.addProperty("status", true);
            }
            
            String responseText = gson.toJson(responseObject);
            response.setContentType("application/json");
            response.getWriter().write(responseText);
            
        }
        
             
    }

