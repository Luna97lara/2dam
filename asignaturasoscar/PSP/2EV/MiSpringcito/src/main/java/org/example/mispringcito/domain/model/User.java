package org.example.mispringcito.domain.model;

import lombok.With;

@With
public record User(
        Long id,
        String username,
        String password,
        String email,
        String name,
        Boolean activated,
        String activateCode
) {



}
