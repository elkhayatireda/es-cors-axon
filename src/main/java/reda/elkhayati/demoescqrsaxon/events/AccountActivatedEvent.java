package reda.elkhayati.demoescqrsaxon.events;

import reda.elkhayati.demoescqrsaxon.enums.AccountStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter @AllArgsConstructor @NoArgsConstructor
public class AccountActivatedEvent {
    private String accountId;
    private AccountStatus accountStatus;
}
