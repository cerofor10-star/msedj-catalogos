package mx.gob.imss.edj.catalogos.dto.response;

import org.springframework.data.domain.Page;

import java.util.List;
import java.util.function.Function;

public record PageResponseDto<T>(List<T> data, int pageNumber, int pageSize, long totalElements, int totalPages,
                                 boolean last) {

    public static <E, T> PageResponseDto<T> de(Page<E> pagina, Function<E, T> mapper) {
        return new PageResponseDto<>(pagina.getContent().stream().map(mapper).toList(), pagina.getNumber(),
                pagina.getSize(), pagina.getTotalElements(), pagina.getTotalPages(), pagina.isLast());
    }
}
