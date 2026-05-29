
package model;

import java.io.IOException;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebFilter(urlPatterns = {"/myProfile.html"})
public class SignInFilter implements Filter{

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        
    }

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain) throws IOException, ServletException {
        
        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;  // me downcasting krnw mkd servletresponse kiyn super type eken apit session eka gnna ba
        
        HttpSession ses = request.getSession(false);
        
        if(ses != null && ses.getAttribute("user") != null){ // mekedi blnne session eke user kiyn ses eka null wennattn adala wade krnn nattn login ekat redirect krnw
            chain.doFilter(req, res);
        }else{
            response.sendRedirect("login.html");
        }
        
    }

    @Override
    public void destroy() {
       
    }
    
}
