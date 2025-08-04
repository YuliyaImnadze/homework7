package org.example.productservice.mapper;

import org.example.productservice.dto.response.UserDtoResponse;
import org.example.productservice.entity.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.ERROR, componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserMapper {

    UserDtoResponse toUserDtoResponse(UserEntity entity);
}
