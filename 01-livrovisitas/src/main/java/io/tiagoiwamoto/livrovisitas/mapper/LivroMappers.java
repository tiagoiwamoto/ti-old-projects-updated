package io.tiagoiwamoto.livrovisitas.mapper;

import io.tiagoiwamoto.livrovisitas.entity.Livro;
import io.tiagoiwamoto.livrovisitas.entrypoint.dto.LivroRecordResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface LivroMappers {

    LivroRecordResponse toLivroRecordResponse(final Livro livro);

}
