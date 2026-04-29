package web.handler;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.servlet.view.RedirectView;

import web.service.LoginService;
import web.service.MathQuestionService;

@Controller
@RequestMapping("/")
public class RoutingServlet {

    @GetMapping("/")
    public String welcome() {
        return "view-welcome";
    }

    @GetMapping("/login")
    public String loginView() {
        return "view-login";
    }

    @PostMapping("/login")
    public RedirectView login(HttpServletRequest request, RedirectAttributes redirectAttributes) {
        String username = request.getParameter("username");
        String password = request.getParameter("passwd");
        String dob = request.getParameter("dob");

        if (LoginService.login(username, password, dob)) {
            return new RedirectView("/q1", true);
        }
        redirectAttributes.addFlashAttribute("message", "Incorrect credentials.");
        return new RedirectView("/login", true);
    }

    // ---------- Q1 ----------
    @GetMapping("/q1")
    public String q1View() {
        return "view-q1";
    }

    @PostMapping("/q1")
    public RedirectView q1(HttpServletRequest request, RedirectAttributes redirectAttributes) {
        String number1 = request.getParameter("number1");
        String number2 = request.getParameter("number2");
        String resultUser = request.getParameter("result");

        double calculated = MathQuestionService.q1Addition(number1, number2);

        if (Double.isNaN(calculated)) {
            redirectAttributes.addFlashAttribute("message", "Please enter valid numbers.");
            return new RedirectView("/q1", true);
        }
        if (!isValidNumber(resultUser)) {
            redirectAttributes.addFlashAttribute("message", "Please enter your answer.");
            return new RedirectView("/q1", true);
        }
        if (calculated == Double.valueOf(resultUser)) {
            return new RedirectView("/q2", true);
        }
        redirectAttributes.addFlashAttribute("message", "Wrong answer, try again.");
        return new RedirectView("/q1", true);
    }

    // ---------- Q2 ----------
    @GetMapping("/q2")
    public String q2View() {
        return "view-q2";
    }

    @PostMapping("/q2")
    public RedirectView q2(HttpServletRequest request, RedirectAttributes redirectAttributes) {
        String number1 = request.getParameter("number1");
        String number2 = request.getParameter("number2");
        String resultUser = request.getParameter("result");

        double calculated = MathQuestionService.q2Subtraction(number1, number2);

        if (Double.isNaN(calculated)) {
            redirectAttributes.addFlashAttribute("message", "Please enter valid numbers.");
            return new RedirectView("/q2", true);
        }
        if (!isValidNumber(resultUser)) {
            redirectAttributes.addFlashAttribute("message", "Please enter your answer.");
            return new RedirectView("/q2", true);
        }
        if (calculated == Double.valueOf(resultUser)) {
            return new RedirectView("/q3", true);
        }
        redirectAttributes.addFlashAttribute("message", "Wrong answer, try again.");
        return new RedirectView("/q2", true);
    }

    // ---------- Q3 ----------
    @GetMapping("/q3")
    public String q3View() {
        return "view-q3";
    }

    @PostMapping("/q3")
    public RedirectView q3(HttpServletRequest request, RedirectAttributes redirectAttributes) {
        String number1 = request.getParameter("number1");
        String number2 = request.getParameter("number2");
        String resultUser = request.getParameter("result");

        double calculated = MathQuestionService.q3Multiplication(number1, number2);

        if (Double.isNaN(calculated)) {
            redirectAttributes.addFlashAttribute("message", "Please enter valid numbers.");
            return new RedirectView("/q3", true);
        }
        if (!isValidNumber(resultUser)) {
            redirectAttributes.addFlashAttribute("message", "Please enter your answer.");
            return new RedirectView("/q3", true);
        }
        if (calculated == Double.valueOf(resultUser)) {
            redirectAttributes.addFlashAttribute("message", "Well done! All questions complete.");
            return new RedirectView("/", true);
        }
        redirectAttributes.addFlashAttribute("message", "Wrong answer, try again.");
        return new RedirectView("/q3", true);
    }

    private boolean isValidNumber(String s) {
        if (s == null || s.trim().isEmpty()) return false;
        try {
            Double.valueOf(s);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}