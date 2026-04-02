package finance.Controllers;

import finance.Entity.FinancialRecord;
import finance.Entity.RecordType;
import finance.Repository.FinancialRecordRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/records")
public class FinancialRecordController {

    private final FinancialRecordRepository repo;

    public FinancialRecordController(FinancialRecordRepository repo) {
        this.repo = repo;
    }

    // ✅ POST API to save data
    @PostMapping
    public FinancialRecord addRecord(@RequestBody FinancialRecord record) {
        return repo.save(record);
    }

    @GetMapping("/all")
    public List<FinancialRecord> getAllRecords() {
        return repo.findAll();
    }

    @DeleteMapping("/{id}")
    public String deleteRecord(@PathVariable Long id) {
        repo.deleteById(id);
        return "Record deleted successfully";
    }

    @PutMapping("/{id}")
    public FinancialRecord updateRecord(@PathVariable Long id,
                                        @RequestBody FinancialRecord updatedRecord) {

        FinancialRecord record = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Record not found"));

        record.setAmount(updatedRecord.getAmount());
        record.setType(updatedRecord.getType());
        record.setCategory(updatedRecord.getCategory());
        record.setDate(updatedRecord.getDate());
        record.setNote(updatedRecord.getNote());

        return repo.save(record);
    }

    @GetMapping("/filter")
    public List<FinancialRecord> filterRecords(
            @RequestParam(required = false) RecordType type,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String date
    ) {

        if (type != null) {
            return repo.findByType(type);
        }

        if (category != null) {
            return repo.findByCategory(category);
        }

        if (date != null) {
            return repo.findByDate(LocalDate.parse(date));
        }

        return repo.findAll();
    }
}