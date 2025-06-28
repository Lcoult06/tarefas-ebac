package br.com.lcoutinho.dao;

import java.util.List;
import javax.persistence.*;
import javax.persistence.criteria.*;

import br.com.lcoutinho.domain.Carro;
import br.com.lcoutinho.domain.Marca;

public class CarroDao implements ICarroDao {

    private static final String PERSISTENCE_UNIT = "ExemploJPA";

    @Override
    public Carro cadastrar(Carro carro) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();
        em.persist(carro);
        em.getTransaction().commit();

        em.close();
        emf.close();

        return carro;
    }

    @Override
    public Carro buscarPorCodigo(String codigo) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
        EntityManager em = emf.createEntityManager();

        TypedQuery<Carro> query = em.createQuery(
            "SELECT c FROM Carro c WHERE c.codigo = :codigo", Carro.class);
        query.setParameter("codigo", codigo);

        Carro carro = query.getSingleResult();

        em.close();
        emf.close();

        return carro;
    }

    @Override
    public List<Carro> buscarPorMarca(String codigoMarca) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
        EntityManager em = emf.createEntityManager();

        TypedQuery<Carro> query = em.createQuery(
            "SELECT c FROM Carro c JOIN c.marca m WHERE m.codigo = :codigoMarca", Carro.class);
        query.setParameter("codigoMarca", codigoMarca);

        List<Carro> carros = query.getResultList();

        em.close();
        emf.close();

        return carros;
    }

    @Override
    public List<Carro> buscarPorAcessorio(String nomeAcessorio) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
        EntityManager em = emf.createEntityManager();

        TypedQuery<Carro> query = em.createQuery(
            "SELECT DISTINCT c FROM Carro c JOIN c.acessorios a WHERE a.nome = :nome", Carro.class);
        query.setParameter("nome", nomeAcessorio);

        List<Carro> carros = query.getResultList();

        em.close();
        emf.close();

        return carros;
    }

    @Override
    public List<Carro> buscarPorMarcaCriteria(Marca marca) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
        EntityManager em = emf.createEntityManager();

        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Carro> query = cb.createQuery(Carro.class);
        Root<Carro> root = query.from(Carro.class);
        query.select(root).where(cb.equal(root.get("marca"), marca));

        List<Carro> carros = em.createQuery(query).getResultList();

        em.close();
        emf.close();

        return carros;
    }

    @Override
    public List<Carro> buscarPorAcessorioCriteria(String nomeAcessorio) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
        EntityManager em = emf.createEntityManager();

        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Carro> query = cb.createQuery(Carro.class);
        Root<Carro> root = query.from(Carro.class);
        Join<Object, Object> join = root.join("acessorios", JoinType.INNER);
        query.select(root).distinct(true).where(cb.equal(join.get("nome"), nomeAcessorio));

        List<Carro> carros = em.createQuery(query).getResultList();

        em.close();
        emf.close();

        return carros;
    }
}
