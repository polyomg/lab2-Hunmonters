package poly.edu;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/ctrl")
public class OkController {

    @GetMapping("/ok")
    public String ok() {          // trang load form
        return "ok";
    }

    // OK 1: POST /ctrl/ok
    @PostMapping("/ok")
    public String m1(Model model) {
        model.addAttribute("who", "m1");
        return "ok";
    }

    // OK 2: GET /ctrl/ok (nút 2 override thành GET)
    @GetMapping(value="/ok", params="!x")
    public String m2(Model model) {
        model.addAttribute("who", "m2");
        return "ok";
    }

    // OK 3: POST /ctrl/ok?x (nút 3 thêm param x)
    @PostMapping(value="/ok", params="x")
    public String m3(Model model) {
        model.addAttribute("who", "m3");
        return "ok";
    }
}
