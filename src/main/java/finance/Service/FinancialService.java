package finance.Service;

import finance.Entity.FinancialRecord;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class FinancialService {

    private final List<FinancialRecord> records = new ArrayList<>();
    private Long counter = 1L;

    public FinancialRecord create(FinancialRecord record) {

        record.setId(counter++);

        if (record.getDate() == null) {
            record.setDate(java.time.LocalDate.now());
        }

        records.add(record);
        return record;
    }

    public List<FinancialRecord> getAll() {
        return records;
    }

    // 🔍 FILTER
    public List<FinancialRecord> filter(String category, String type) {

        return records.stream()
                .filter(r -> category == null || r.getCategory().equalsIgnoreCase(category))
                .filter(r -> type == null || r.getType().name().equalsIgnoreCase(type))
                .collect(Collectors.toList());
    }
}