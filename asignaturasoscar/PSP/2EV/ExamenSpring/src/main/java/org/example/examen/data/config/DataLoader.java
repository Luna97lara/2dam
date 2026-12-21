package org.example.examen.data.config;


import org.example.examen.data.CasaRepository;
import org.example.examen.data.UserRepository;
import org.example.examen.data.modelo.CasaEntity;
import org.example.examen.data.modelo.DireccionEntity;
import org.example.examen.data.modelo.UserEntity;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataLoader {

    @Bean
    ApplicationRunner cargarUsuarios(UserRepository userRepository, CasaRepository casaRepository, PasswordEncoder encoder) {
        return args -> {
            if (userRepository.count() == 0) {
                UserEntity admin = userRepository.save(UserEntity.builder()
                        .name("admin")
                        .password(encoder.encode("admin123"))
                        .nombre("Administrador")
                        .email("admin@example.com")
                        .activado(true)
                        .build());

                UserEntity oscar = userRepository.save(UserEntity.builder()
                        .name("oscar")
                        .password(encoder.encode("oscar"))
                        .nombre("Óscar")
                        .email("oscar@example.com")
                        .activado(true)
                        .build());

                UserEntity ana = userRepository.save(UserEntity.builder()
                        .name("ana")
                        .password(encoder.encode("ana123"))
                        .nombre("Ana García")
                        .email("ana@example.com")
                        .activado(true)
                        .build());

                UserEntity luis = userRepository.save(UserEntity.builder()
                        .name("luis")
                        .password(encoder.encode("luis123"))
                        .nombre("Luis Martín")
                        .email("luis@example.com")
                        .activado(true)
                        .build());

                if (casaRepository.count() == 0) {
                    casaRepository.save(crearCasa("Piso de Óscar", "Vivienda principal", oscar,
                            "Calle Mayor", "10", "Madrid", "Madrid", "28013", "España"));
                    casaRepository.save(crearCasa("Casa de Ana", "Casa con jardín", ana,
                            "Avenida del Prado", "25", "Valencia", "Valencia", "46010", "España"));
                    casaRepository.save(crearCasa("Apartamento de Luis", "Segunda residencia", luis,
                            "Calle del Puerto", "7", "Málaga", "Málaga", "29001", "España"));
                    casaRepository.save(crearCasa("Casa rural", "Casa de vacaciones", oscar,
                            "Camino de la Sierra", "3", "Segovia", "Segovia", "40001", "España"));
                }
            }
        };
    }


    private CasaEntity crearCasa(String nombre, String descripcion, UserEntity usuario,
                                 String calle, String numero, String ciudad, String provincia,
                                 String codigoPostal, String pais) {
        return CasaEntity.builder()
                .nombre(nombre)
                .descripcion(descripcion)
                .usuario(usuario)
                .direccion(DireccionEntity.builder()
                        .calle(calle)
                        .numero(numero)
                        .ciudad(ciudad)
                        .provincia(provincia)
                        .codigoPostal(codigoPostal)
                        .pais(pais)
                        .build())
                .build();
    }
}
