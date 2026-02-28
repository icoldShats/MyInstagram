package com.example.demo.mapper;

import com.example.demo.dto.PostDTO;
import com.example.demo.entity.Post;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PostMapper {
    PostDTO toDTO(Post post);
}
