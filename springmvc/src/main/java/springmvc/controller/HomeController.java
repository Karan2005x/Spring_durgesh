package springmvc.controller;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/first")
public class HomeController {

    @RequestMapping(path = "/home", method = RequestMethod.GET)
    public String home(Model model)
    {
        model.addAttribute("name","Karan Meghwal");
        model.addAttribute("id",2311);

        List<String> friends = new ArrayList<String>();
        friends.add("Karan");
        friends.add("Vicky");
        friends.add("Chandu");
        friends.add("Shubham");

        model.addAttribute("f",friends);
        System.out.println("This is home URL");
        return "index";
    }
    @RequestMapping("/about")
    public String about(){
        System.out.println("This is about controller");
        return "about";
    }
    @RequestMapping("/help")
    public ModelAndView help(){
        System.out.println("This is Help Page");
        //creating model and view object
        ModelAndView modelAndView = new ModelAndView();

        //setting the data
        modelAndView.addObject("name","Karan");
        modelAndView.addObject("rollno",Integer.valueOf(123));

        //marks
        List<Integer> list = new ArrayList<Integer>();
        list.add(12);
        list.add(13);
        list.add(15);
        list.add(17);
        list.add(7878);

        modelAndView.addObject("marks", list);

        //setting the view name
       modelAndView.setViewName("help");
        return modelAndView;
    }
    @RequestMapping("/services")
    public String services(){
        System.out.println("This is Service Page");
        return "services";
    }

}
