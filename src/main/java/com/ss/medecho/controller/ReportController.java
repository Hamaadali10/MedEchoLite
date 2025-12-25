package com.ss.medecho.controller;

import com.ss.medecho.config.ReferenceValues;
import com.ss.medecho.model.ReportRequest;
import com.ss.medecho.model.ReportResult;
import com.ss.medecho.service.ReportService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ReportController {

    private final ReportService service;
    private final ReferenceValues refs;

    public ReportController(ReportService service, ReferenceValues refs) {
        this.service = service;
        this.refs = refs;
    }

    @GetMapping("/")
    public String form(Model model) {
        ReportRequest r = new ReportRequest();
        r.getRight().setSide("Right");
        r.getLeft().setSide("Left");

        model.addAttribute("req", r);
        model.addAttribute("refs", refs); // ✅ for showing reference ranges on form

        return "index";
    }

    @PostMapping("/report")
    public String create(@Valid @ModelAttribute("req") ReportRequest req,
                         BindingResult br,
                         Model model) {

        // ✅ Always provide refs so index.html doesn't crash on validation error
        model.addAttribute("refs", refs);

        if (br.hasErrors()) {
            return "index";
        }

        ReportResult result = service.evaluate(req);
        model.addAttribute("result", result);

        // ✅ optional: show refs on report page too (if you want)
        model.addAttribute("refs", refs);

        return "report";
    }
}
