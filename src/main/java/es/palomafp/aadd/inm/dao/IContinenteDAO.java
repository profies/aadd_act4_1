package es.palomafp.aadd.inm.dao;

import java.util.List;

import es.palomafp.aadd.inm.vo.Continente;

/**
 *
 * IContinenteDAO: Interfaz que define las operaciones de acceso a datos para
 * Continente.
 * 
 * @author Isidoro Nevares Martín - IES Virgen de la Paloma
 * @date 31 oct 2025
 */
public interface IContinenteDAO {
	Continente obtenerContinentePorID(String codigo);

	List<Continente> obtenerListaContientes();

	void crearContinente(Continente continente);

	void actualizarContinente(Continente continente);
}
