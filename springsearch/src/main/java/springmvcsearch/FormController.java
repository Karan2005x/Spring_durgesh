package springmvcsearch;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.beans.propertyeditors.CustomDateEditor;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.InitBinder;

import java.text.SimpleDateFormat;
import java.util.Date;


@Controller
public class FormController {


/*    @InitBinder
    public void initBinder(WebDataBinder binder) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy"); // Matches HTML input
        dateFormat.setLenient(false);
        binder.registerCustomEditor(Date.class, new CustomDateEditor(dateFormat, true));
    }*/

    @InitBinder
    public void initBinder(WebDataBinder binder) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd"); // Match HTML input format
        dateFormat.setLenient(false);
        binder.registerCustomEditor(Date.class, new CustomDateEditor(dateFormat, true));
    }

    @RequestMapping("/complex")
    public String showForm() {
        return "complex_form"; // Should match your HTML/JSP filename
    }

    @RequestMapping(path = "/handleform", method = RequestMethod.POST)
    public String formHandler(@ModelAttribute("student") Student student, Model model, BindingResult result) {
        if(result.hasErrors()) {return "complex_form";}


        System.out.println(student);

        // Pass both student and formatted DOB to the view
        model.addAttribute("student", student);

        model.addAttribute("student", student);
        System.out.println(student.getAddress());
        return "success"; // Should point to a view named 'success.jsp'
    }
}
