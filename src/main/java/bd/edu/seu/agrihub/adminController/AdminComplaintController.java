package bd.edu.seu.agrihub.adminController;

import bd.edu.seu.agrihub.adminService.AdminComplaintService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/complaints")
public class AdminComplaintController {

    private final AdminComplaintService adminComplaintService;
    public AdminComplaintController(AdminComplaintService adminComplaintService) {
        this.adminComplaintService = adminComplaintService;
    }

    @GetMapping
    public String page(Model model) {
        model.addAttribute("complaints", adminComplaintService.getAll());
        return "admin-complaints";
    }

    @PostMapping("/approve/{id}")
    public String approve(@PathVariable Long id) {
        adminComplaintService.approve(id);
        return "redirect:/admin/complaints";
    }


    @PostMapping("/reject/{id}")
    public String reject(@PathVariable Long id) {
        adminComplaintService.reject(id);
        return "redirect:/admin/complaints";
    }


    @PostMapping("/resolve/{id}")
    public String resolve(@PathVariable Long id) {
        adminComplaintService.resolve(id);
        return "redirect:/admin/complaints";
    }

    @PostMapping("/reply")
    public String reply(@RequestParam Long complaintId, @RequestParam String message) {
        adminComplaintService.reply(complaintId, message);
        return "redirect:/admin/complaints";
    }
}
