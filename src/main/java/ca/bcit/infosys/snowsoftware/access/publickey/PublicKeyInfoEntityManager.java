package ca.bcit.infosys.snowsoftware.access.publickey;

import ca.bcit.infosys.snowsoftware.model.publickey.PublicKeyInfo;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * Manages the persistence of PublicKeyInfo entities.
 *
 * @author Amedeo Romano
 * @version 1.0
 */
@Stateless
public class PublicKeyInfoEntityManager implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * The EntityManager used for managing the persistence of PublicKeyInfo
     * entities.
     * It is responsible for retrieving, persisting, merging, and removing
     * PublicKeyInfo entities from the database.
     */
    @PersistenceContext(unitName = "snow-software-solutions")
    private EntityManager entityManager;

    /**
     * Retrieves the PublicKeyInfo entity with the specified employeeId.
     *
     * @param employeeId the employee ID associated with the PublicKeyInfo
     *                   entity
     * @return the PublicKeyInfo entity with the specified employeeId,
     *      or null if no entity is found
     */
    public PublicKeyInfo find(int employeeId) {
        return entityManager.find(PublicKeyInfo.class, employeeId);
    }

    /**
     * Persists the given PublicKeyInfo entity into the database.
     *
     * @param publicKeyEntity the PublicKeyInfo entity to be persisted
     */
    public void persist(PublicKeyInfo publicKeyEntity) {
        entityManager.persist(publicKeyEntity);

        // Ensure changes are synchronized with the database immediately
        entityManager.flush();
    }

    /**
     * Merges the provided PublicKeyInfo entity into the database.
     * If the entity does not exist, it will be inserted as a new record.
     * If the entity already exists, it will be updated with the provided
     * values.
     *
     * @param publicKeyEntity the PublicKeyInfo entity to be merged
     */
    public void merge(PublicKeyInfo publicKeyEntity) {
        entityManager.merge(publicKeyEntity);
    }

    /**
     * Removes the PublicKeyInfo entity with the specified employeeId from
     * the database.
     * If no entity is found with the provided employeeId, no action will be
     * taken.
     *
     * @param employeeId the employee ID associated with the PublicKeyInfo
     *                   entity to be removed
     */
    public void remove(int employeeId) {
        PublicKeyInfo publicKeyEntity = find(employeeId);
        if (publicKeyEntity != null) {
            entityManager.remove(publicKeyEntity);
        }
    }

    /**
     * Retrieves all public keys stored in the database.
     *
     * @return a list of PublicKeyInfo objects representing the public keys,
     *         or an empty list if no keys are found
     */
    public List<PublicKeyInfo> getAllPublicKeys() {
        String queryString = "SELECT p FROM PublicKeyInfo p";
        TypedQuery<PublicKeyInfo> query =
                entityManager.createQuery(queryString, PublicKeyInfo.class);
        return query.getResultList();
    }
}
