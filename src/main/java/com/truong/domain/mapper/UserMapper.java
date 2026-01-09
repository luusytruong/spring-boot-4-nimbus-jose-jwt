package com.truong.domain.mapper;

import com.truong.domain.dto.response.UserResponse;
import com.truong.domain.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
// import org.mapstruct.Mapping;
// import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", uses = { User.class })
public interface UserMapper {
    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

    UserResponse toDto(User user);
}
