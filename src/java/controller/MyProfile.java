
package controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import hibernate.Address;
import hibernate.City;
import hibernate.HibernateUtil;
import hibernate.User;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.Util;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Restrictions;

/**
 *
 * @author ravin
 */
@WebServlet(name = "MyProfile", urlPatterns = {"/MyProfile"})
public class MyProfile extends HttpServlet {


    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
     HttpSession ses = request.getSession(false);
     if(ses != null && ses.getAttribute("user") != null){
         Gson gson = new Gson();
         
         User user = (User)ses.getAttribute("user");
         JsonObject responseObject = new JsonObject();
         responseObject.addProperty("firstName", user.getFirst_name());
         responseObject.addProperty("lastName", user.getLast_name());
         responseObject.addProperty("email", user.getEmail());
         responseObject.addProperty("password", user.getPassword());
         
         SimpleDateFormat sdt = new SimpleDateFormat("yyyy-MM-dd");
         String jdate = sdt.format(user.getJoined_date());
         responseObject.addProperty("since", jdate);
         
         SessionFactory sf = HibernateUtil.getSessionFactory();
         Session s = sf.openSession();
         Criteria c = s.createCriteria(Address.class);
         c.add(Restrictions.eq("user" , user));
         if(!c.list().isEmpty()){
             List<Address> addressList = c.list();
             responseObject.add( "addressList", gson.toJsonTree(addressList));
         }
         
         
         String responseText = gson.toJson(responseObject);
         response.setContentType("apllication/json");
         response.getWriter().write(responseText);
     }
        
    }

    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
      
        Gson gson = new Gson();
        JsonObject userDataJson = gson.fromJson(request.getReader(), JsonObject.class);
        
        String firstName = userDataJson.get("firstName").getAsString();
        String lastName = userDataJson.get("lastName").getAsString();
        String email = userDataJson.get("email").getAsString();
        String lineone = userDataJson.get("lineone").getAsString();
        String linetwo = userDataJson.get("linetwo").getAsString();
        int citySelect = userDataJson.get("citySelect").getAsInt();
        String postalCode = userDataJson.get("postalCode").getAsString();
        String currentPassword = userDataJson.get("currentPassword").getAsString();
        String newPassword = userDataJson.get("newPassword").getAsString();
        String confirmPassword = userDataJson.get("confirmPassword").getAsString();
        
        JsonObject responseObject = new JsonObject();
        responseObject.addProperty("status", false);
        
        //validation krnw
        if (firstName.isEmpty()) {
            responseObject.addProperty("message", "First Name cannot be empty!");
        } else if (lastName.isEmpty()) {
            responseObject.addProperty("message", "Last Name cannot be empty!");
        } else if(lineone.isEmpty()) {
            responseObject.addProperty("message", "address cannot be empty!");
        } else if(linetwo.isEmpty()){
            responseObject.addProperty("message", "address cannot be empty!");
        } else if(citySelect == 0){
            responseObject.addProperty("message", "Please Select a City");
        } else if(postalCode.isEmpty()){
            responseObject.addProperty("message", "Postal Code cannot be empty!");
        } else if(!Util.isCodeValid(postalCode)){
            responseObject.addProperty("message", "Postal Code is Not Valid!");
        } else if(currentPassword.isEmpty()){
            responseObject.addProperty("message", "Password cannot be empty!");
        } else if(!Util.isPasswordValid(currentPassword)){
            responseObject.addProperty("message", "Password must contain at least uppercase, lowercase, number, special character and to be minimum 8 characters long");
        } else if(!newPassword.isEmpty() && !Util.isPasswordValid(newPassword)){
            responseObject.addProperty("message", "Password must contain at least uppercase, lowercase, number, special character and to be minimum 8 characters long");
        } else if(!newPassword.isEmpty() && !newPassword.equals(currentPassword)){
            responseObject.addProperty("message", "Can not Enter The Same password!");
        } else if(!confirmPassword.equals(newPassword)){
            responseObject.addProperty("message", "Password does not match");
        }else{
            
            HttpSession ses = request.getSession();
            if(ses.getAttribute("user") != null){
                User u =(User) ses.getAttribute("user");
                
                Session s = HibernateUtil.getSessionFactory().openSession();
                Criteria c = s.createCriteria(User.class);
                c.add(Restrictions.eq("email", u.getEmail()));
                
                if(!c.list().isEmpty()){
                    User u1 = (User) c.list().get(0); //userw gnnw
                    
                    u1.setFirst_name(firstName);
                    u1.setLast_name(lastName);
                    if(!confirmPassword.isEmpty()){
                        u1.setPassword(confirmPassword);
                    }else{
                        u1.setPassword(currentPassword);
                    }
                    City city = (City) s.load(City.class, citySelect); //primary key search
                    Address address = new Address();
                    address.setLineOne(lineone);
                    address.setLineTwo(linetwo);
                    address.setCity(city);
                    address.setPostalCode(postalCode);
                    address.setUser(u1);
                    
                    ses.setAttribute("user", u1);
                    
                    
                    s.merge(u1);
                    s.save(address);
                    s.beginTransaction().commit();
                    
                    responseObject.addProperty("status", true);
                    responseObject.addProperty("message", "User Profile Successfully Updated");
                }
                
                
            }
            
        }
        
        String toJson = gson.toJson(responseObject);
        response.setContentType("application/json");
        response.getWriter().write(toJson);
    }
   
}
