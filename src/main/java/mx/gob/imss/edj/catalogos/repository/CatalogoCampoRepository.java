package mx.gob.imss.edj.catalogos.repository;

import mx.gob.imss.edj.catalogos.entity.CatalogoCampo;

public interface CatalogoCampoRepository extends CatalogoRepository<CatalogoCampo> {

    java.util.List<CatalogoCampo> findByIdCatalogoAndIndActivoTrue(Long idCatalogo);
}
