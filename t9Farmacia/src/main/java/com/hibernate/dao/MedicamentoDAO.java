package com.hibernate.dao;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.hibernate.model.Medicamento;
import com.hibernate.model.Stock;
import com.hibernate.util.HibernateUtil;

public class MedicamentoDAO {

	public List<Medicamento> selectAllMedicamento() {
		Transaction transaction = null;
		List<Medicamento> med = null;
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			transaction = session.beginTransaction();
			med = session.createQuery("FROM Medicamento", Medicamento.class).getResultList(); // nombre de clase "FROM Ciudad"
			transaction.commit();
		} catch (Exception e) {
			if (transaction != null) {
				transaction.rollback();
			}
		}
		return med;
	}

	public void insertMedicamento(Medicamento a) {
	    Transaction transaction = null;
	    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
	        transaction = session.beginTransaction();
	        
	        session.save(a); 
	        
	        if (!a.getStock()) {
	            Stock s = new Stock();
	            s.setId(a.getId()); 
	            session.save(s);
	        }
	        
	        transaction.commit();
	    } catch (Exception e) {
	        if (transaction != null && transaction.isActive()) {
	            transaction.rollback();
	        }
	        e.printStackTrace();
	    }
	}

	public void updateMedicamento(Medicamento a) {
		Transaction transaction = null;
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			transaction = session.beginTransaction();
			session.merge(a);
			Stock s = session.get(Stock.class, a.getId());

			if (!a.getStock() && s == null) {
			    // Si no tiene stock y no estaba en la tabla, lo añadimos
			    Stock nuevoStock = new Stock();
			    nuevoStock.setId(a.getId());
			    session.persist(nuevoStock);
			} else if (a.getStock() && s != null) {
			    // Si ahora tiene stock pero estaba en la tabla, lo borramos
			    session.remove(s);
			}
			transaction.commit();
		} catch (Exception e) {
			if (transaction != null) {
				System.out.println("Error al actualizar al medicamento");
				transaction.rollback();
			}
		}
	}

	public Medicamento selectMedicamentoById(int id) {
		Transaction transaction = null;
		Medicamento a = null;
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			transaction = session.beginTransaction();
			a = session.get(Medicamento.class, id);
			transaction.commit();
		} catch (Exception e) {
			if (transaction != null) {
				transaction.rollback();
			}
		}
		return a;
	}

	public void deleteMedicamento(int id) {
	    Transaction transaction = null;
	    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
	        transaction = session.beginTransaction();
	        
	        // Buscamos ambos objetos
	        Medicamento a = session.get(Medicamento.class, id);
	        Stock s = session.get(Stock.class, id);
	        
	        // Si existen, los borramos (primero stock por si hay claves foráneas)
	        if (s != null) {
	            session.remove(s); 
	        }
	        if (a != null) {
	            session.remove(a);
	        }
	        
	        transaction.commit();
	    } catch (Exception e) {
	        if (transaction != null) {
	            System.out.println("Error al borrar al medicamento");
	            transaction.rollback();
	        }
	    }
	}
}
