package io.tiagoiwamoto.enquete.mapper;

import io.tiagoiwamoto.enquete.entity.Enquete;
import io.tiagoiwamoto.enquete.entrypoint.dto.EnqueteRecordResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EnqueteMappers {

    EnqueteRecordResponse toEnqueteRecordResponse(final Enquete enquete);

}