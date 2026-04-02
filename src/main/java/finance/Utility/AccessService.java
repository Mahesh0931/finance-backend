package finance.Utility;

import finance.Entity.Role;
import org.springframework.stereotype.Service;

@Service
public class AccessService {

    public void checkAdmin(Role role) {
        if (role != Role.ADMIN) {
            throw new RuntimeException("Access Denied: Admin only");
        }
    }

    public void checkAnalystOrAdmin(Role role) {
        if (role != Role.ADMIN && role != Role.ANALYST) {
            throw new RuntimeException("Access Denied: Analyst/Admin only");
        }
    }
}