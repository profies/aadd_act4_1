package es.palomafp.aadd.inm.dao.jpa;

import java.util.List;

import es.palomafp.aadd.inm.dao.IContinenteDAO;
import es.palomafp.aadd.inm.gestor.GestorEntityManagerJPA;
import es.palomafp.aadd.inm.vo.Continente;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

/**
 *
 * ContinenteDaoJDBC: Clase que implementa el interfaz IContinenteDAO
 * 
 * @author Isidoro Nevares Martín - IES Virgen de la Paloma
 * @date 31 oct 2025
 */
public class ContinenteDaoJPA implements IContinenteDAO {

	@Override
	public Continente obtenerContinentePorID(String codigo) {
		Continente continente = null;

		// try con recursos "cerrables": Session
		try (EntityManager gestorEntidades = GestorEntityManagerJPA.getEntityManager()) {
			continente = gestorEntidades.find(Continente.class, codigo);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return continente;
	}

	@Override
	public void crearContinente(Continente continente) {
		EntityManager gestorEntidades= null;
		EntityTransaction transaccion = null;
		
		try {
			gestorEntidades = GestorEntityManagerJPA.getEntityManager();
			transaccion = gestorEntidades.getTransaction();
			transaccion .begin();
			
			gestorEntidades.persist(continente);

			transaccion.commit();
		} catch (Exception e) {
			if (transaccion != null && transaccion.isActive()) {
				transaccion.rollback();
			}
			e.printStackTrace();
		} finally {
			if (gestorEntidades != null) {
				gestorEntidades.close();
			}
		}		
	}

	@Override
	public void actualizarContinente(Continente continente) {
		EntityManager gestorEntidades= null;
		EntityTransaction transaccion = null;

		try {
			gestorEntidades = GestorEntityManagerJPA.getEntityManager();
			transaccion = gestorEntidades.getTransaction();
			transaccion .begin();

			if (!gestorEntidades.contains(continente))
				gestorEntidades.merge(continente);

			transaccion.commit();
		} catch (Exception e) {
			if (transaccion != null && transaccion.isActive()) {
				transaccion.rollback();
			}
			e.printStackTrace();
		} finally {
			if (gestorEntidades != null) {
				gestorEntidades.close();
			}
		}		
	}
	
	@Override
	public List<Continente> obtenerListaContientes() {
		// TODO Auto-generated method stub
		return null;
	}

}
