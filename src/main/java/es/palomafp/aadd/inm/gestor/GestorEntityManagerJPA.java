package es.palomafp.aadd.inm.gestor;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 *
 * GestorEntityManagerJPA: Clase que realiza la gestión de EntityManagers de JPA.
 * 
 * @author Isidoro Nevares Martín - IES Virgen de la Paloma
 * @date 4 dic 2025
 * 
 * 
 */

public class GestorEntityManagerJPA {
	private static EntityManagerFactory entityManagerFactory = null;

	private GestorEntityManagerJPA() { // Constructor privado para evitar instanciación
	}

	// Carga la configuración desde META-INF/persistence.xml
	static {
		try {
			entityManagerFactory = Persistence.createEntityManagerFactory("UP_MAPAMUNDI_ODB");
		} catch (Throwable ex) {
			System.err.println("Error en EntityManagerFactory: " + ex);
			throw new ExceptionInInitializerError(ex);
		}
	}

	public static EntityManager getEntityManager() {
		return entityManagerFactory.createEntityManager();
	}


	public static void closeEntityManagerFactory() {
		entityManagerFactory.close();
	}
}
