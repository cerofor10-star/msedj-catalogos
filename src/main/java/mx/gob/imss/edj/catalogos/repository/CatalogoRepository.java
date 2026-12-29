package mx.gob.imss.edj.catalogos.repository;

import mx.gob.imss.edj.catalogos.entity.EntidadCatalogo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.repository.NoRepositoryBean;

@NoRepositoryBean
public interface CatalogoRepository<E extends EntidadCatalogo>
        extends JpaRepository<E, Long>, JpaSpecificationExecutor<E> {
}
