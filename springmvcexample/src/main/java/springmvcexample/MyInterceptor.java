package springmvcexample;

import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class MyInterceptor extends HandlerInterceptorAdapter  {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        System.out.println("This is preHandle");
        String name = request.getParameter("user");
        if(name.startsWith("k")){
            response.setContentType("text/html");
            response.getWriter().println("<h1>Invalid name...should not starts with 'k'</h1>");
            return false;
        }

        return true; //true mean the request is accepted and goes further
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {
        System.out.println("This is postHandle");
        super.postHandle(request, response, handler, modelAndView);
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        System.out.println("This is afterCompletion");
        super.afterCompletion(request, response, handler, ex);
    }
}
