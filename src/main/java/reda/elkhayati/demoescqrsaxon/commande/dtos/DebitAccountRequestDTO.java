package reda.elkhayati.demoescqrsaxon.commande.dtos;

public record DebitAccountRequestDTO(String accountId, double amount, String currency) {
}
