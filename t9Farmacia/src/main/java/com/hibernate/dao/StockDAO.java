package com.hibernate.dao;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.hibernate.model.Medicamento;
import com.hibernate.model.Stock;
import com.hibernate.util.HibernateUtil;

public class StockDAO {

	public List<Stock> selectAllStock() { // Cambiado a List<Stock>
	    Transaction transaction = null;
	    List<Stock> lista = null;
	    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
	        transaction = session.beginTransaction();
	        lista = session.createQuery("FROM Stock", Stock.class).getResultList();
	        transaction.commit();
	    } catch (Exception e) {
	        if (transaction != null) transaction.rollback();
	    }
	    return lista;
	}

	public Stock selectStockById(int id) {
		Transaction transaction = null;
		Stock p= null;
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			transaction = session.beginTransaction();
			p = session.get(Stock.class, id);
			transaction.commit();
		} catch (Exception e) {
			if (transaction != null) {
				transaction.rollback();
			}
		}
		return p;
	}
}
