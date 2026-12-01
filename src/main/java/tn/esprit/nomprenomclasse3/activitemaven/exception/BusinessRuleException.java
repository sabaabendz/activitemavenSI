package tn.esprit.nomprenomclasse3.activitemaven.exception;

/**
 * Exception levée lorsqu'une règle métier est violée (HTTP 400 / 409).
 */
public class BusinessRuleException extends RuntimeException {

    public BusinessRuleException(String message) {
        super(message);
    }
}
