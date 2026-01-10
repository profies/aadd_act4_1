package es.palomafp.aadd.inm.dao.hbm;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.SelectionQuery;

import es.palomafp.aadd.inm.dao.IContinenteDAO;
import es.palomafp.aadd.inm.gestor.GestorSesionesHibernate;
import es.palomafp.aadd.inm.vo.Continente;

/**
 *
 * ContinenteDaoJDBC: Clase que implementa el interfaz IContinenteDAO
 * 
 * @author Isidoro Nevares Martín - IES Virgen de la Paloma
 * @date 31 oct 2025
 */
public class ContinenteDaoHibernate implements IContinenteDAO {

	@Override
	public List<Continente> obtenerListaContientes() {
		List<Continente> listaContinentes = null;
		String sentenciaHQL = """
				SELECT c
				FROM Continente c
				""";
		// try con recursos "cerrables": Session
		try (Session sesion = GestorSesionesHibernate.getSession();) {
			SelectionQuery<Continente> sentenciaConsulta = sesion.createSelectionQuery(sentenciaHQL, Continente.class);
			listaContinentes = sentenciaConsulta.getResultList();

		} catch (Exception e) {
			e.printStackTrace();
		}
		return listaContinentes;

	}

	@Override
	public void crearContinente(Continente continente) {
	}

	@Override
	public Continente obtenerContinentePorID(String codigo) {
		return null;
	}

	@Override
	public void actualizarContinente(Continente continente) {
	}
}
