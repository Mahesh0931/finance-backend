package finance.Controllers;

import finance.Entity.Role;
import finance.Utility.AccessService;
import finance.Service.DashboardService;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    private final DashboardService service;
    private final AccessService accessService;

    public DashboardController(DashboardService service, AccessService accessService) {
        this.service = service;
        this.accessService = accessService;
    }

    // 🔐 ANALYST + ADMIN
    @GetMapping("/summary")
    public Map<String, Double> getSummary(@RequestHeader("role") Role role) {

        accessService.checkAnalystOrAdmin(role);

        Map<String, Double> result = Map.of(
                "totalIncome", service.getTotalIncome(),
                "totalExpense", service.getTotalExpense(),
                "balance", service.getBalance()
        );

        return result;
    }

    // 📂 CATEGORY
    @GetMapping("/category")
    public Map<String, Double> category(@RequestHeader("role") Role role) {

        accessService.checkAnalystOrAdmin(role);

        return service.getCategorySummary();
    }

    // 📅 MONTHLY
    @GetMapping("/monthly")
    public Map<String, Double> monthly(@RequestHeader("role") Role role) {

        accessService.checkAnalystOrAdmin(role);

        return service.getMonthlySummary();
    }
}