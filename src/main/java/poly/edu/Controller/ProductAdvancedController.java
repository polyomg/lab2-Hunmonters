package poly.edu.Controller;

import poly.edu.model.Product;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@Controller
public class ProductAdvancedController {

    @GetMapping("/product/form")
    public String form(Model model) {
        Product p = new Product();
        p.setName("iPhone 30");
        p.setPrice(5000.0);
        /*?1*/ model.addAttribute("p1", p);
        return "product/form-adv";
    }

    @PostMapping("/product/save")
    public String save(@ModelAttribute("p2") Product p) { /*?2*/
        return "product/form-adv";
    }

    /*?3*/
    @ModelAttribute("items")
    public List<Product> getItems() {
        return Arrays.asList(
                new Product("A", 1.0),
                new Product("B", 12.0)
        );
    }
}
