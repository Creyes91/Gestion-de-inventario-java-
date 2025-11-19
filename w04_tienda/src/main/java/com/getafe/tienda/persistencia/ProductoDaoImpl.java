package com.getafe.tienda.persistencia;

import java.util.List;

import com.getafe.tienda.modelo.Producto;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.TypedQuery;

public class ProductoDaoImpl implements ProductoDao {
	
	private EntityManagerFactory emf;
	private EntityManager em;

	@Override
	public Producto findById(int idProducto) {
		em = emf.createEntityManager();
		String jpql = "select p from Productos where p.idProducto = :id";
		TypedQuery<Producto> q = em.createQuery(jpql,Producto.class);
		q.setParameter("id",idProducto );
		return q.getSingleResultOrNull();
	}

	@Override
	public List<Producto> findByDescripcion(String descripcion) {
		em = emf.createEntityManager();
		String jpql = "select p from Productos p where p.producto like :desc ";
		TypedQuery<Producto> q = em.createQuery(jpql,Producto.class);
		q.setParameter("des", "%"+descripcion+"%");
		List<Producto> resu = q.getResultList();
		return resu;
	}

	@Override
	public List<Producto> findAll() {
		// TODO Auto-generated method stub
		em = emf.createEntityManager();
		String jpql = "select p from Productos p";
		TypedQuery<Producto> q = em.createQuery(jpql, Producto.class);
		List<Producto> prodResu =  q.getResultList();
		em.close();
		return prodResu;
	}

	@Override
	public void save(Producto p) {
		EntityManager em = emf.createEntityManager();
		try(em){
			em.getTransaction().begin();
			em.merge(p);
			em.getTransaction().commit();
		}catch (Exception e) {
			em.getTransaction().rollback();
			e.printStackTrace();
		}
		
	}

}
