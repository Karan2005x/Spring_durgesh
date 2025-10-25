package springmvc.controller;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import springmvc.model.User;
import springmvc.service.UserService;

@Controller
public class ContactController {

    @Autowired
    private UserService userService;

    @ModelAttribute
    public void commonDataForModel(Model m){
        m.addAttribute("Header","This is Registration Form");
        m.addAttribute("Desc","Registration Home Page");
        System.out.println("Adding common data to model");
    }
    @RequestMapping("/contact")
    public String showForm(Model m){
        System.out.println("Creating form");
        return "contact";
    }

    @RequestMapping(path = "/processform", method = RequestMethod.POST)
    public String handleForm(@ModelAttribute User user, Model m){
        System.out.println(user);
        if(user.getUserName().isBlank()){
            return "redirect:/contact";
        }
        int createdUser =this.userService.createUser(user);
        m.addAttribute("msg", "User created with id : " + createdUser);
        return "success";
    }

}


//@RequestMapping(path = "/processform", method = RequestMethod.POST)
//public String handleForm(@RequestParam("email") String userEmail,
//                         @RequestParam("userName") String userName,
//                         @RequestParam("password") String userPassword,
//                         Model model){
//
//    User user = new User();
//    user.setEmail(userEmail);
//    user.setUserName(userName);
//    user.setPassword(userPassword);
//
//    System.out.println(user);
//    //process
//        model.addAttribute("name", userName);
//          model.addAttribute("email", userEmail);
//        model.addAttribute("password", userPassword);
//
//    model.addAttribute("user",user);
//
//    return "success";
//}