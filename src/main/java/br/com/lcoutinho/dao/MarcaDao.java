package br.com.lcoutinho.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;

import br.com.lcoutinho.domain.Marca;
import java.util.List;

public class MarcaDao {

    private static final String PERSISTENCE_UNIT = "ExemploJPA";

    public Marca cadastrar(Marca marca) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();
        em.persist(marca);
        em.getTransaction().commit();

        em.close();
        emf.close();

        return marca;
    }

    public Marca buscarPorCodigo(String codigo) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
        EntityManager em = emf.createEntityManager();

        TypedQuery<Marca> query = em.createQuery(
            "SELECT m FROM Marca m WHERE m.codigo = :codigo", Marca.class);
        query.setParameter("codigo", codigo);

        Marca marca = null;
        try {
            marca = query.getSingleResult();
        } catch (Exception e) {
            // Tratamento simples para quando não encontrar registro
        }

        em.close();
        emf.close();

        return marca;
    }

    public List<Marca> buscarPorNome(String nome) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
        EntityManager em = emf.createEntityManager();

        TypedQuery<Marca> query = em.createQuery(
            "SELECT m FROM Marca m WHERE m.nome LIKE :nome", Marca.class);
        query.setParameter("nome", "%" + nome + "%");

        List<Marca> marcas = query.getResultList();

        em.close();
        emf.close();

        return marcas;
    }
}
