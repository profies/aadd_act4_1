package es.palomafp.aadd.inm.dao.hbm;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.SelectionQuery;

import es.palomafp.aadd.inm.dao.IPaisDAO;
import es.palomafp.aadd.inm.gestor.GestorSesionesHibernate;
import es.palomafp.aadd.inm.vo.Pais;

/**
 *
 * PaisDaoJDBC: Clase que implementa el interfaz IPaisDAO
 * 
 * @author Isidoro Nevares Martín - IES Virgen de la Paloma
 * @date 31 oct 2025
 */
public class PaisDaoHibernate implements IPaisDAO {

	@Override
	public List<Pais> obtenerListaPaises() {
		List<Pais> listaPaises = null;
		String sentenciaHQL = """
				SELECT p
				FROM Pais p
				""";

		// try con recursos "cerrables": Session
		try (Session sesion = GestorSesionesHibernate.getSession();) {

			SelectionQuery<Pais> sentenciaConsulta = sesion.createSelectionQuery(sentenciaHQL, Pais.class);
			listaPaises = sentenciaConsulta.getResultList();

		} catch (Exception e) {
			e.printStackTrace();
		}
		return listaPaises;
	}

	@Override
	public void actualizarPais(Pais pais) {
	}

	@Override
	public Pais obtenerPaisPorID(int identificador) {
		return null;
	}

	@Override
	public void crearPais(Pais pais) {
		// TODO Auto-generated method stub

	}

}
