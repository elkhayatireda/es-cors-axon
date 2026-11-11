package reda.elkhayati.demoescqrsaxon.commande.dtos;

import reda.elkhayati.demoescqrsaxon.enums.AccountStatus;

public record UpdateAccountStatusDTO(String accountId, AccountStatus status) {
}
