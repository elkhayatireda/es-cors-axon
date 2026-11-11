package reda.elkhayati.demoescqrsaxon.commande.commands;

import reda.elkhayati.demoescqrsaxon.enums.AccountStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter @AllArgsConstructor
public class UpdateAccountStatusCommand {

    @TargetAggregateIdentifier
    private String id;
    private AccountStatus status;
}
