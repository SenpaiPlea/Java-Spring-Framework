package movieCheckout.controller;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import movieCheckout.service.CheckoutException;
import movieCheckout.service.CheckoutService;

//movieID sent to checkout controller, which updates to show messages to user
//grabs the active session/customer and sends to CheckoutService
@Controller
@RequestMapping("/checkout")
public class CheckoutController {

    @Autowired
    private CheckoutService checkoutService;

    @PostMapping("/checkout")
    public String checkoutMovie(@RequestParam("idmovie") int idmovie,
                                HttpSession session, RedirectAttributes redirectAttributes) {
        try {
            checkoutService.checkoutMovie(SessionUtil.getActiveCustomerId(session), idmovie);
            redirectAttributes.addFlashAttribute("message", "Movie checked out successfully.");
        } catch (CheckoutException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/movies/homepage";
    }

    @PostMapping("/return")
    public String returnMovie(@RequestParam("idmovie") int idmovie,
                              HttpSession session, RedirectAttributes redirectAttributes) {
        try {
            checkoutService.returnMovie(SessionUtil.getActiveCustomerId(session), idmovie);
            redirectAttributes.addFlashAttribute("message", "Movie returned. Thank you!");
        } catch (CheckoutException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/movies/homepage";
    }

    @GetMapping("/history")
    public String showCheckoutHistory(Model model, HttpSession session) {
        int activeCustomerId = SessionUtil.getActiveCustomerId(session);
        model.addAttribute("checkouts", checkoutService.getCheckoutHistory(activeCustomerId));
        return "checkoutHistory";
    }
}