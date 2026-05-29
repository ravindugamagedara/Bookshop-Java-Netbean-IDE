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
import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.Restrictions;

/**
 *
 * @author ravin
 */
@WebServlet(name = "VerifyAccount", urlPatterns = {"/VerifyAccount"})
public class VerifyAccount extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Gson gson = new Gson();

        //response ywn eka hdgnnw
        JsonObject responseObject = new JsonObject();
        responseObject.addProperty("status", false);

        //response ywn eka hdgnnw
        //email eka session eke tiyenwd kiyl blnw empty nm mukut krnn ba
        HttpSession ses = request.getSession();

        if (ses.getAttribute("email") == null) {
            responseObject.addProperty("message", "Email Not Found");
        } else {

            String email = ses.getAttribute("email").toString(); //email eka gnnw
            JsonObject verification = gson.fromJson(request.getReader(), JsonObject.class);
            String verificationCode = verification.get("verificationCode").getAsString();

            //database ekt search ekk ghnw
            Session s = HibernateUtil.getSessionFactory().openSession();

            //user table ekt search ekk ghl email ekai verification ekai samand kiyl blnw
            Criteria c1 = s.createCriteria(User.class);
            Criterion crt1 = Restrictions.eq("email", email);
            Criterion crt2 = Restrictions.eq("verification", verificationCode);

            c1.add(crt1);
            c1.add(crt2);

            //ehem user kenek innwd nadd kiyl validate krnw
            if (verificationCode.isEmpty()) {
                responseObject.addProperty("message", "Please Enter Your Verification Code");
            } else if (c1.list().isEmpty()) {
                responseObject.addProperty("message", "Invalid Verification");
            } else {

                User user = (User) c1.list().get(0);
                user.setVerification("Verified");

                s.update(user);
                s.beginTransaction().commit();
                s.close();
                
                //store user in the session
                ses.setAttribute("user", user); // *meka session eke tiygttm home cart one tnk user ge details gnn puluwn*
                
                responseObject.addProperty("status", true);
                responseObject.addProperty("message", "Verification Successful.");

            }
            
        }
        String responseText = gson.toJson(responseObject);
        response.setContentType("applicaton/json");
        response.getWriter().write(responseText); //js ekt json obj eka ywnw
    }

}
