package tn.esprit.nomprenomclasse3.activitemaven.exception;

/**
 * Exception levée lorsqu'une ressource demandée est introuvable en base de données (HTTP 404).
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }

    public ResourceNotFoundException(String resourceName, Long id) {
        super(resourceName + " introuvable avec l'identifiant : " + id);
    }
}
