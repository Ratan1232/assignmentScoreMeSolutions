import java.util.*;
public class Task1 {
    public List<LoanAccount> getOverdueLoans(List<LoanAccount> accounts) {
        // FIX: Initialize result list to avoid NullPointerException.
        List<LoanAccount> overdueLoans = new ArrayList<>();
        // FIX: Handle null input list.
        if (accounts == null) {
            return overdueLoans;
        }
        Date currentDate = new Date();
        for (LoanAccount account : accounts) {
            // FIX: Skip null account references.
            if (account == null) {
                continue;
            }
            // FIX: Ignore accounts with null due date and include only overdue accounts with positive balance.
            if (account.getDueDate() != null
                    && account.getDueDate().before(currentDate)
                    && account.getOutstandingBalance() > 0) {
                overdueLoans.add(account);
            }
        }
        return overdueLoans;
    }
}
