package springmvcsearch;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.commons.CommonsMultipartFile;

import javax.servlet.http.HttpSession;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

@Controller
public class FIleUploadController {

    @RequestMapping("/fileform")
    public String showUploadForm(){
       String str=null;
        System.out.println(str.charAt(0));
        return "fileform";
    }

    @RequestMapping(value = "/uploadimage", method = RequestMethod.POST)
    public String fileUpload(@RequestParam("profile")CommonsMultipartFile file, HttpSession s, Model m) {
        System.out.println("fileUpload");
        System.out.println(file.getSize());
        System.out.println(file.getContentType());
        System.out.println(file.getName());
        System.out.println(file.getOriginalFilename());
        System.out.println(file.getStorageDescription());
        byte[] data = file.getBytes();
        String path= s.getServletContext().getRealPath("/")+file.getOriginalFilename();
        System.out.println(path);
        try {
            FileOutputStream fos = new FileOutputStream(path);
            fos.write(data);
            fos.close();
            System.out.println("file uploaded");
            m.addAttribute("msg", "uploaded successfully");
            m.addAttribute("filename", file.getOriginalFilename());
        }
        catch (IOException e) {
            e.printStackTrace();
            System.out.println("file upload failed");
            m.addAttribute("msg", "uploading error!!!");
        }

        return "filesuccess";
    }


}
