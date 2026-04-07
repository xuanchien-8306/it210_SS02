package re.mvc.controller;

import javax.servlet.http.HttpSession;
import javax.servlet.ServletContext;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import re.mvc.Bai_03.model.Order;

import java.util.*;

@Controller
public class OrderController {

    @GetMapping("/orders")
    public String orders(HttpSession session, Model model) {

        // check login
        if (session.getAttribute("loggedUser") == null) {
            return "redirect:/login";
        }

        // fake data
        List<Order> list = new ArrayList<>();
        list.add(new Order("OD01", "Laptop", 15000000, new Date()));
        list.add(new Order("OD02", "Chuột", 200000, new Date()));
        list.add(new Order("OD03", "Bàn phím", 500000, new Date()));

        model.addAttribute("orders", list);

        // lấy application scope đúng cách
        ServletContext application = session.getServletContext();

        synchronized (application) {
            Integer count = (Integer) application.getAttribute("totalViewCount");
            if (count == null) count = 0;
            application.setAttribute("totalViewCount", count + 1);
        }

        return "orders";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}