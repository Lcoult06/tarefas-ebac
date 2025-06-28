package br.com.lcoutinho.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;

import br.com.lcoutinho.domain.Acessorio;

public class AcessorioDao {

    private static final String PERSISTENCE_UNIT = "ExemploJPA";

    public Acessorio cadastrar(Acessorio acessorio) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();
        em.persist(acessorio);
        em.getTransaction().commit();

        em.close();
        emf.close();

        return acessorio;
    }

    public Acessorio buscarPorId(Long id) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
        EntityManager em = emf.createEntityManager();

        Acessorio acessorio = em.find(Acessorio.class, id);

        em.close();
        emf.close();

        return acessorio;
    }

    public List<Acessorio> buscarPorNome(String nome) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
        EntityManager em = emf.createEntityManager();

        TypedQuery<Acessorio> query = em.createQuery(
            "SELECT a FROM Acessorio a WHERE a.nome LIKE :nome", Acessorio.class);
        query.setParameter("nome", "%" + nome + "%");

        List<Acessorio> lista = query.getResultList();

        em.close();
        emf.close();

        return lista;
    }
}

