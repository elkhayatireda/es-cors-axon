package reda.elkhayati.demoescqrsaxon.query.dtos;

import reda.elkhayati.demoescqrsaxon.query.entities.Account;
import reda.elkhayati.demoescqrsaxon.query.entities.AccountOperation;

import java.util.List;

public record AccountStatementResponseDTO(
        Account account, List<AccountOperation> operations){}
