package dao;

import entity.Currency;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class CurrencyDao {

    public double getRateByAbbreviation(String abbreviation) {
        EntityManager em = null;
        try {
            em = datasource.JPAUtil.getEntityManager();
            TypedQuery<Double> query = em.createQuery(
                    "SELECT c.rateToUsd FROM Currency c WHERE c.abbreviation = :abbr", Double.class);
            query.setParameter("abbr", abbreviation);
            return query.getSingleResult();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        } finally {
            if (em != null) em.close();
        }
    }

    public List<Currency> getAllCurrencies() {
        EntityManager em = null;
        try {
            em = datasource.JPAUtil.getEntityManager();
            TypedQuery<Currency> query = em.createQuery("SELECT c FROM Currency c", Currency.class);
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            if (em != null) em.close();
        }
    }

    public void insertCurrency(Currency currency) {
        EntityManager em = null;
        try {
            em = datasource.JPAUtil.getEntityManager();
            em.getTransaction().begin();
            em.persist(currency);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em != null && em.getTransaction().isActive())
                em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            if (em != null) em.close();
        }
    }
}
