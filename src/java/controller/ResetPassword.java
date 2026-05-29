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

@WebServlet(name = "ResetPassword", urlPatterns = {"/ResetPassword"})
public class ResetPassword extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Gson gson = new Gson();
        JsonObject resetpasswordjson = gson.fromJson(request.getReader(), JsonObject.class);
        String Newpassword = resetpasswordjson.get("password").getAsString();
        String confirmPassword = resetpasswordjson.get("confirmPassword").getAsString();

        JsonObject responseObject = new JsonObject();
        responseObject.addProperty("status", false);

        HttpSession ses = request.getSession(false); //session ekk dntm tiyenwnm

        //validation part
        if (ses == null) {
            responseObject.addProperty("message", "Session Expired");
        } else {
            if (Newpassword.isEmpty()) {
                responseObject.addProperty("message", "Password Can Not Be Empty");
            } else if (!Util.isPasswordValid(Newpassword)) {
                responseObject.addProperty("message", "Password must contain at least uppercase, lowercase, number, special character and to be minimum 8 characters long.");
            } else if (confirmPassword.isEmpty()) {
                responseObject.addProperty("message", "This Field Can Not Be Empty");
            } else if (!confirmPassword.equals(Newpassword)) {
                responseObject.addProperty("message", "Passwords do not match.");
            } else {
                //database ekat search ekk ghnw
                String email = ses.getAttribute("email").toString(); //ses eke email eka gatta

                //e email ekt adala user kenek innwd blnw db eke
                Session s = HibernateUtil.getSessionFactory().openSession();

                Criteria c1 = s.createCriteria(User.class);
                c1.add(Restrictions.eq("email", email));

                User user = (User) c1.list().get(0);

                user.setPassword(Newpassword);

                s.update(user);
                s.beginTransaction().commit();
                s.close();
                
                ses.setAttribute("user", user); // *meka session eke tiygttm home cart one tnk user ge details gnn puluwn*
                
                responseObject.addProperty("status", true);
                responseObject.addProperty("message", "Reset Password is Successful");
            }
        }
        
        String responseText = gson.toJson(responseObject);
        response.setContentType("application/json");
        response.getWriter().write(responseText);
    }

}
