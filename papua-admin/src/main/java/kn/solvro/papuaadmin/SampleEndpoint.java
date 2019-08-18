package kn.solvro.papuaadmin;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/sample")
public class SampleEndpoint {

    @GetMapping
    public String index() {
        return "index";
    }
}
