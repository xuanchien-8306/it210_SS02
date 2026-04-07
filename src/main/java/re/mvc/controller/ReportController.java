package re.mvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import re.mvc.Bai_02.model.Students;

import java.util.ArrayList;
import java.util.List;

@Controller
public class ReportController {

    @GetMapping("/report")
    public String showReport(Model model) {

        List<Students> students = new ArrayList<>();
        students.add(new Students("Nguyễn Thị Bình", 92));
        students.add(new Students("Trần Minh Khoa", 75));
        students.add(new Students("Lê Thu Hà", 55));
        students.add(new Students("Phạm Duy An", 48));

        model.addAttribute("studentList", students);
        model.addAttribute("reportTitle", "Báo cáo điểm cuối kỳ");

        return "report";
    }
}