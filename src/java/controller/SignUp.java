package controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import hibernate.HibernateUtil;
import hibernate.User;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.Mail;
import model.Util;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.Restrictions;

@WebServlet(name = "SignUp", urlPatterns = {"/SignUp"})
public class SignUp extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        //js eken ena json obj eke data tika servlet eke gnn widiya
        Gson gson = new Gson();
        JsonObject user = gson.fromJson(request.getReader(), JsonObject.class);

        Session s = HibernateUtil.getSessionFactory().openSession();
        //data tika ekin eka gnnw

        String firstname = user.get("firstname").getAsString();
        String lastname = user.get("lastname").getAsString();
        final String email = user.get("email").getAsString();
        String password = user.get("password").getAsString();
        String confirmpassword = user.get("confirmpassword").getAsString();

        //response eka ywn object eka
        JsonObject responseObject = new JsonObject();
        responseObject.addProperty("Status", false); //false kiynne insert eka wela na hriyt

        //validation
        if (firstname.isEmpty()) {
            responseObject.addProperty("message", "First Name cannot be empty!");
        } else if (lastname.isEmpty()) {
            responseObject.addProperty("message", "Last Name cannot be empty!");
        } else if (email.isEmpty()) {
            responseObject.addProperty("message", "Email cannot be empty!");
        } else if (!Util.isEmailValid(email)) {
            responseObject.addProperty("message", "Please Enter a valid Email!");
        } else if (password.isEmpty()) {
            responseObject.addProperty("message", "Password cannot be empty!");
        } else if (!Util.isPasswordValid(password)) {
            responseObject.addProperty("message", "Password must contain at least uppercase, lowercase, number, special character and to be minimum 8 characters long");
        } else if (confirmpassword.isEmpty()) {
            responseObject.addProperty("message", "This cannot be empty!");
        } else if (!confirmpassword.equals(password)) {
            responseObject.addProperty("message", "Please Enter the Same Password");
        } else {

            //already user kenek e email ekt innwd blnw
            Criteria c = s.createCriteria(User.class);
            c.add(Restrictions.eq("email", email));

            if (!c.list().isEmpty()) {
                responseObject.addProperty("message", "User with same Email already exists!");
            } else {

                //db ekt insert krgnnw
                final String verificationCode = Util.generateCode();

                User u = new User();
                u.setFirst_name(firstname);
                u.setLast_name(lastname);
                u.setEmail(email);
                u.setPassword(password);
                u.setVerification(verificationCode);
                u.setJoined_date(new Date());

                s.save(u);
                s.beginTransaction().commit();

                //db ekt save 
                //send email
                new Thread(new Runnable() {
                    @Override
                    public void run() {
                        Mail.sendMail(email, "Verification code of Bookshop", "<h1>" + verificationCode + "</h1>");
                    }

                }).start();

                //create session
                HttpSession ses = request.getSession();
                ses.setAttribute("email", email);

                responseObject.addProperty("status", true); //insert eka hriyt una kiyn eka
                responseObject.addProperty("message", "Registration Success. Please check your email for the verification code");

            }
            s.close();
        }
        
        //response eka js ekt ywnn one ekt gson eka json wlt cnvrt krnw
        String responseText = gson.toJson(responseObject); //json text ekak
        response.setContentType("application/json");
        response.getWriter().write(responseText);
    }

}
