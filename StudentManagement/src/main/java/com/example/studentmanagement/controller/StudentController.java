package com.example.studentmanagement.controller;

import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class StudentController {
    @Autowired
    private StudentService studentService;

    // Thêm method này để xử lý root path "/"
    @GetMapping("/")
    public String index() {
        return "redirect:/students"; // Redirect đến danh sách sinh viên
    }

    @GetMapping("/students")
    public ModelAndView list(
            @RequestParam(defaultValue = "") String q,
            @RequestParam(defaultValue = "id") String sort,
            @RequestParam(defaultValue = "asc") String dir,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "5") int size) {
        List<Student> students = studentService.findAll(q, sort, dir, page, size);
        int totalPages = studentService.getTotalPages(q, size);

        Map<String, Object> model = new HashMap<>();
        model.put("students", students);
        model.put("q", q);
        model.put("sort", sort);
        model.put("dir", dir);
        model.put("page", page);
        model.put("size", size);
        model.put("totalPages", totalPages);

        return new ModelAndView("students/index", model);
    }

    @GetMapping("/students/{id}")
    public String detail(@PathVariable String id, Model model) {
        Student student = studentService.findById(id);
        if (student == null) {
            model.addAttribute("error", "Không tìm thấy sinh viên");
            return "students/index";
        }
        model.addAttribute("student", student);
        return "students/detail";
    }

    @GetMapping("/students/add")
    public String showAddForm(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("errors", new HashMap<String, String>());
        return "students/add";
    }

    @PostMapping("/students/add")
    public String doAdd(@ModelAttribute("student") Student student,
                        RedirectAttributes ra,
                        Model model) {
        Map<String, String> errors = new HashMap<>();
        studentService.create(student, errors);

        if (!errors.isEmpty()) {
            model.addAttribute("student", student);
            model.addAttribute("errors", errors);
            return "students/add";
        }

        ra.addFlashAttribute("message", "Thêm sinh viên thành công!");
        return "redirect:/students";
    }

    @GetMapping("/students/{id}/edit")
    public String showEditForm(@PathVariable String id, Model model) {
        Student student = studentService.findById(id);
        if (student == null) {
            return "redirect:/students";
        }
        model.addAttribute("student", student);
        model.addAttribute("errors", new HashMap<String, String>());
        return "students/edit";
    }

    @PostMapping("/students/{id}/edit")
    public String doEdit(@PathVariable String id,
                         @ModelAttribute("student") Student student,
                         RedirectAttributes ra,
                         Model model) {
        student.setId(id); // Không đổi ID
        Map<String, String> errors = new HashMap<>();
        studentService.update(student, errors);

        if (!errors.isEmpty()) {
            model.addAttribute("student", student);
            model.addAttribute("errors", errors);
            return "students/edit";
        }

        ra.addFlashAttribute("message", "Sửa sinh viên thành công!");
        return "redirect:/students";
    }

    @PostMapping("/students/{id}/delete")
    public String delete(@PathVariable String id, RedirectAttributes ra) {
        studentService.delete(id);
        ra.addFlashAttribute("message", "Xóa sinh viên thành công!");
        return "redirect:/students";
    }
}