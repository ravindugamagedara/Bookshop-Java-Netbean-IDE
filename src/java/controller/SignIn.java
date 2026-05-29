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
import model.Util;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;

@WebServlet(name = "SignIn", urlPatterns = {"/SignIn"})
public class SignIn extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Gson gson = new Gson();
        JsonObject signIn = gson.fromJson(request.getReader(), JsonObject.class);

        JsonObject responseObject = new JsonObject();
        responseObject.addProperty("status", false);

        String email = signIn.get("email").getAsString();
        String password = signIn.get("password").getAsString();

        if (email.isEmpty()) {
            responseObject.addProperty("message", "Email Can Not Be Empty.");
        } else if (!Util.isEmailValid(email)) {
            responseObject.addProperty("message", "Not a Valid Email.");
        } else if (password.isEmpty()) {
            responseObject.addProperty("message", "Password Can Not Be Empty.");
        } else {

            Session s = HibernateUtil.getSessionFactory().openSession();

            Criteria c1 = s.createCriteria(User.class);

            c1.add(Restrictions.eq("email", email));
            c1.add(Restrictions.eq("password", password));

            if (c1.list().isEmpty()) {
                responseObject.addProperty("message", "Wrong Credentials.");
            } else {

                User user = (User) c1.list().get(0);
                responseObject.addProperty("status", true);
                HttpSession ses = request.getSession(); //session ekt dagnnw
                
                if (!user.getVerification().equals("Verified")) {
                   
                    ses.setAttribute("email", email);
                    responseObject.addProperty("message", "1");
                    
                } else {
                    
                    ses.setAttribute("user", user);
                    responseObject.addProperty("message", "2");
                }
            }

        }

        String responseText = gson.toJson(responseObject);
        response.setContentType("application/json");
        response.getWriter().write(responseText);
    }

}
