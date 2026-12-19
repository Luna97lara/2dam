package org.example.mispringcito.data.config;

import org.example.mispringcito.data.model.CharacterEntity;
import org.example.mispringcito.data.model.UserEntity;
import org.example.mispringcito.data.repositories.CharacterRepository;
import org.example.mispringcito.data.repositories.UserRepository;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
//@Profile("dev")

public class DataLoader {

    @Bean
    ApplicationRunner prefabList(CharacterRepository characterRepository) {
        return args -> {
            characterRepository.save(CharacterEntity.builder()
                    .name("Jin")
                    .country("Japan")
                    .build()
            );
            characterRepository.save(CharacterEntity.builder()
                    .name("Nina")
                    .country("Ireland")
                    .build()
            );
            characterRepository.save(CharacterEntity.builder()
                    .name("Xiaoyu")
                    .country("China")
                    .build()
            );
            characterRepository.save(CharacterEntity.builder()
                    .name("Hwoarang")
                    .country("South Korea")
                    .build()
            );
            characterRepository.save(CharacterEntity.builder()
                    .name("Leroy")
                    .country("USA")
                    .build()
            );
        };

    }

    @Bean
    ApplicationRunner userList(UserRepository userRepository) {
        return args -> {
            userRepository.save(UserEntity.builder()
                    .username("Dani")
                    .password("1234")
                    .name("Daniel")
                    .activated(true).
                    build()
            );
            userRepository.save(UserEntity.builder()
                    .username("Luni")
                    .password("1234")
                    .name("Luna")
                    .activated(true).
                    build()
            );
            userRepository.save(UserEntity.builder()
                    .username("Alehandro")
                    .password("1234")
                    .name("Alejandro")
                    .activated(true).
                    build()
            );
            userRepository.save(UserEntity.builder()
                    .username("Mike")
                    .password("1234")
                    .name("Miguel")
                    .activated(true).
                    build()
            );
            userRepository.save(UserEntity.builder()
                    .username("Yeibi")
                    .password("1234")
                    .name("Javier")
                    .activated(true).
                    build()
            );
        };
    }
}
