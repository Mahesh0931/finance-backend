package finance.Controllers;

import finance.Entity.*;
import finance.Service.*;

import finance.Utility.AccessService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/records")
public class FinancialController {

    private final FinancialService service;
    private final AccessService accessService;

    public FinancialController(FinancialService service, AccessService accessService) {
        this.service = service;
        this.accessService = accessService;
    }

    // 🔐 CREATE (ADMIN ONLY)
    @PostMapping
    public FinancialRecord create(
            @Valid @RequestBody FinancialRecord record,
            @RequestHeader("role") Role role) {

        accessService.checkAdmin(role);

        return service.create(record);
    }

    // 🔐 VIEW (ANALYST + ADMIN)
    @GetMapping
    public List<FinancialRecord> getAll(@RequestHeader("role") Role role) {

        accessService.checkAnalystOrAdmin(role);

        return service.getAll();
    }

    // 🔐 FILTER
    @GetMapping("/filter")
    public List<FinancialRecord> filter(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String type,
            @RequestHeader("role") Role role) {

        accessService.checkAnalystOrAdmin(role);

        return service.filter(category, type);
    }
}