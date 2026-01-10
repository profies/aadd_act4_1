package es.palomafp.aadd.inm.dao.jpa;

import java.util.List;

import es.palomafp.aadd.inm.dao.IPaisDAO;
import es.palomafp.aadd.inm.gestor.GestorEntityManagerJPA;
import es.palomafp.aadd.inm.vo.Pais;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

/**
 *
 * PaisDaoJPA: Clase que implementa el interfaz IPaisDAO
 * 
 * @author Isidoro Nevares Martín - IES Virgen de la Paloma
 * @date 31 oct 2025
 */
public class PaisDaoJPA implements IPaisDAO {

	@Override
	public Pais obtenerPaisPorID(int identificador) {
		Pais pais = null;

		// try con recursos "cerrables": Session
		try (EntityManager gestorEntidades = GestorEntityManagerJPA.getEntityManager()) {
			pais = gestorEntidades.find(Pais.class, identificador);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return pais;

	}


	@Override
	public void crearPais(Pais pais) {
		EntityManager gestorEntidades = null;
		EntityTransaction transaccion = null;

		try {
			gestorEntidades = GestorEntityManagerJPA.getEntityManager();
			transaccion = gestorEntidades.getTransaction();
			transaccion.begin();

			gestorEntidades.persist(pais);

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
	public void actualizarPais(Pais pais) {
		EntityManager gestorEntidades = null;
		EntityTransaction transaccion = null;

		try {
			gestorEntidades = GestorEntityManagerJPA.getEntityManager();
			transaccion = gestorEntidades.getTransaction();
			transaccion.begin();

			if (!gestorEntidades.contains(pais))
				gestorEntidades.merge(pais);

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
	public List<Pais> obtenerListaPaises() {
		// TODO Auto-generated method stub
		return null;
	}

}
