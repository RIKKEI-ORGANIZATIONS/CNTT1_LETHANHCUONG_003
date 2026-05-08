package com.edupath.controller;
import com.edupath.model.Course;
import com.edupath.repository.CourseRepository;
import com.edupath.service.FileUploadService;
import jakarta.servlet.ServletContext;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
@Controller
@RequestMapping("/course")
public class CourseController{
    @Autowired
    private ServletContext servletContext;
    @GetMapping("")
    public String home(){
        return "redirect:/course/list";
    }
    @GetMapping("/list")
    public String list(@RequestParam(required = false) String keyword, Model model){
        model.addAttribute("courses",CourseRepository.search(keyword));
        model.addAttribute("keyword", keyword);
        return "course-list";
    }
    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute(
                "course",
                new Course()
        );
        return "course-form";
    }
    @PostMapping("/save")
    public String save(
            @Valid
            @ModelAttribute("course")
            Course course,
            BindingResult result,
            @RequestParam("file")
            MultipartFile file
    )throws Exception{
        if(result.hasErrors()){
            return "course-form";
        }
        String uploadPath=servletContext.getRealPath("/uploads");
        String fileName=FileUploadService.uploadFile(file,uploadPath);
        if(fileName!=null){course.setThumbnail(fileName);
        }
        if(course.getId()==null){
            CourseRepository.add(course);
        }else{
            CourseRepository.update(course);
        }
        return "redirect:/course/list";
    }
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id,Model model){
        model.addAttribute("course",CourseRepository.findById(id));
        return "course-form";
    }
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id){
        CourseRepository.delete(id);
        return "redirect:/course/list";
    }
}