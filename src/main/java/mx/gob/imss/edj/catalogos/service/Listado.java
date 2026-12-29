package mx.gob.imss.edj.catalogos.service;

import org.springframework.data.domain.Sort;

import java.util.List;
import java.util.Map;

/**
 * Como se lista un catalogo.
 *
 * @param filtros  parametro de la URL (nombre de columna) a atributo de la entidad
 * @param busqueda atributos de texto que revisa el parametro «buscar»
 * @param orden    orden por omision
 */
public record Listado(Map<String, String> filtros, List<String> busqueda, Sort orden) {
}
