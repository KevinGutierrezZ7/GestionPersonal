package com.centroequinoterapias.api.service.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.centroequinoterapias.api.model.dto.DatosAcademicosDTO;
import com.centroequinoterapias.api.model.dto.PersonaDTO;
import com.centroequinoterapias.api.model.dto.UsuarioDTO;
import com.centroequinoterapias.api.model.entity.Persona;
import com.centroequinoterapias.api.model.entity.Rol;
import com.centroequinoterapias.api.model.entity.Usuario;
import com.centroequinoterapias.api.repository.CarreraRepository;
import com.centroequinoterapias.api.repository.PersonaRepository;
import com.centroequinoterapias.api.repository.RolRepository;
import com.centroequinoterapias.api.repository.UsuarioRepository;
import com.centroequinoterapias.api.service.UsuarioService;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken.Payload;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdTokenVerifier;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PersonaRepository personaRepository;

    @Autowired
    private RolRepository rolRepository;

    @Autowired
    private ModelMapper modelMapper;
    @Autowired
    private CarreraRepository carreraRepository;
   @Autowired
    private BCryptPasswordEncoder passwordEncoder;
    @Override
    public UsuarioDTO guardar(UsuarioDTO dto) {
        
        String emailNormalizado = dto.getEmail().toLowerCase().trim();
        if (usuarioRepository.existsByEmail(emailNormalizado)) {
            // Esto evitará que se guarde el duplicado.
            throw new RuntimeException("El email ya está registrado");
        }
        // Si no existe, seguimos con el guardado normal
        Usuario usuario = new Usuario();
        usuario.setEmail(emailNormalizado);
       
        String cifrada = passwordEncoder.encode(dto.getContrasena());
        usuario.setContrasena(cifrada); 
        // Asignamos el rol por defecto (ID 2)
        Rol rolPorDefecto = rolRepository.findById(2L).orElse(null);
        usuario.agregarRol(rolPorDefecto);
        //fin rol por defecto
        usuario.setEstado(dto.getEstado());
        // usuario.setIdPersona(dto.getIdPersona());
        if (dto.getIdPersona() != null) {
            Persona persona = personaRepository.findById(dto.getIdPersona())
                    .orElseThrow(() -> new RuntimeException("La persona no existe"));
            usuario.setPersona(persona);
        }
        usuario.setVerificado(false);
        usuario = usuarioRepository.save(usuario);
        return dto;
    }

    @Override
    public List<UsuarioDTO> listarTodos() {
        List<Usuario> usuarios = usuarioRepository.findAll();
        List<UsuarioDTO> dtos = new ArrayList<>();
        for (Usuario u : usuarios) {
            UsuarioDTO dto = new UsuarioDTO();
            dto.setId(u.getId());
            dto.setEmail(u.getEmail());
            dto.setContrasena(u.getContrasena());
            dto.setEstado(u.getEstado());
            // dto.setIdPersona(u.getIdPersona());
            if (u.getPersona() != null) {
                dto.setIdPersona(u.getPersona().getId());
            }
            if (u.getCarrera() != null) {
                dto.setIdCarrera(u.getCarrera().getId());
            }
            dto.setVerificado(u.isVerificado());
            dtos.add(dto);
        }
        return dtos;
    }

    @Override
    public UsuarioDTO buscarPorId(Long id) {
        Usuario u = usuarioRepository.findById(id).orElse(null);
        if (u == null)
            return null;
        UsuarioDTO dto = new UsuarioDTO();
        dto.setId(u.getId());
        dto.setEmail(u.getEmail());
        dto.setContrasena(u.getContrasena());
        dto.setEstado(u.getEstado());
        // dto.setIdPersona(u.getIdPersona());
        if (u.getPersona() != null) {
            dto.setIdPersona(u.getPersona().getId());
        }
        if (u.getCarrera() != null) {
            dto.setIdCarrera(u.getCarrera().getId());
        }
        dto.setVerificado(u.isVerificado());
        return dto;
    }

    @Override
    public UsuarioDTO editar(Long id, UsuarioDTO dto) {
        // 1. Buscar el usuario actual en la BD
        Usuario u = usuarioRepository.findById(id).orElse(null);
        
        if (u != null) {
            // 2. ACTUALIZACIÓN PARCIAL: Solo si el DTO trae el dato, lo cambiamos.
            // Si el DTO trae null, dejamos el valor que ya tenía el objeto 'u'.
            
            if (dto.getEmail() != null) {
                u.setEmail(dto.getEmail());
            }

            if (dto.getEstado() != null) {
                u.setEstado(dto.getEstado());
            }

            // 3. Contraseña (Solo si no está vacía)
            if (dto.getContrasena() != null && !dto.getContrasena().isBlank()) {
                u.setContrasena(passwordEncoder.encode(dto.getContrasena()));
            }

            // 4. Relación Persona (Solo si se envía ID)
            if (dto.getIdPersona() != null) {
                personaRepository.findById(dto.getIdPersona()).ifPresent(u::setPersona);
            }

            // 5. Relación Carrera (Solo si se envía ID)
            if (dto.getIdCarrera() != null) {
                carreraRepository.findById(dto.getIdCarrera()).ifPresent(u::setCarrera);
            }

            // 6. Guardar los cambios
            Usuario actualizado = usuarioRepository.save(u);

            // 7. Retornar el resultado mapeado
            return modelMapper.map(actualizado, UsuarioDTO.class); 
        }
        return null;
    }

    @Override
    public void eliminar(Long id) {
        usuarioRepository.deleteById(id);
    }

    

    @Override
    public UsuarioDTO login(String email, String contrasena) {
        // 1. Buscamos el usuario
        Optional<Usuario> usuarioOpt = usuarioRepository.findByEmail(email);

        // 2. Verificamos si existe y si la contraseña coincide
        if (usuarioOpt.isPresent()) {
            Usuario usuario = usuarioOpt.get();
            if (passwordEncoder.matches(contrasena, usuario.getContrasena())) {
                // 2. IF de Verificación: Si 'verificado' es false, lanzamos aviso
                // if (!usuario.isVerificado()) {
                //     throw new RuntimeException("CUENTA_NO_VERIFICADA");
                // }
                return modelMapper.map(usuario, UsuarioDTO.class);
            }
        }

        // Si algo falla, retornamos null
        return null;
    }
    @Override
    public UsuarioDTO loginConGoogle(String idTokenString) {
        try {
            GoogleIdTokenVerifier verifier = new GoogleIdTokenVerifier.Builder(new NetHttpTransport(), new GsonFactory())
                    .setAudience(Collections.singletonList("223564164141-e653d9fhch89p07au5gb03va2l9ml6r7.apps.googleusercontent.com"))
                    .build();

            GoogleIdToken idToken = verifier.verify(idTokenString);
            if (idToken == null) return null;

            Payload payload = idToken.getPayload();
            String email = payload.getEmail();
            
            Optional<Usuario> usuarioOpt = usuarioRepository.findByEmail(email);
            Usuario usuario;

            if (usuarioOpt.isPresent()) {
                usuario = usuarioOpt.get();
            } else {
                // 1. EXTRAER DATOS DE GOOGLE
                String nombreGoogle = (String) payload.get("given_name"); 
                String apellidoGoogle = (String) payload.get("family_name"); 

                Persona nuevaPersona = new Persona();
                nuevaPersona.setNombre(nombreGoogle != null ? nombreGoogle.toUpperCase() : "USUARIO GOOGLE");

                // 2. LÓGICA DE SEPARACIÓN
                if (apellidoGoogle != null && !apellidoGoogle.trim().isEmpty()) {
                    // Dividimos por el espacio
                    String[] partes = apellidoGoogle.trim().split("\\s+");

                    // El primer elemento siempre será el Apellido Paterno
                    nuevaPersona.setApellidoPaterno(partes[0].toUpperCase());

                    // Solo si existen 2 o más palabras, guardamos la segunda en Materno
                    if (partes.length >= 2) {
                        nuevaPersona.setApellidoMaterno(partes[1].toUpperCase());
                    } 
                    // Si no hay segunda parte, el campo apellido_materno se quedará NULL 
                    // por defecto en la base de datos, que es lo correcto.
                } else {
                    nuevaPersona.setApellidoPaterno("SIN APELLIDO");
                }
                // 3. GUARDAR
                nuevaPersona = personaRepository.save(nuevaPersona);

                // 3. CREAR EL USUARIO VINCULADO A LA PERSONA
                usuario = new Usuario();
                usuario.setEmail(email);
                usuario.setContrasena(""); 
                usuario.setVerificado(true); 
                usuario.setEstado("ACTIVO");
                usuario.setPersona(nuevaPersona); // Vinculamos la persona recién creada
                
                Rol rolPorDefecto = rolRepository.findById(2L).orElse(null);
                usuario.agregarRol(rolPorDefecto);

                usuario = usuarioRepository.save(usuario);
            }

            return modelMapper.map(usuario, UsuarioDTO.class);

        } catch (Exception e) {
            return null;
        }
    }
            

    @Override
    public PersonaDTO obtenerPersonaPorUsuarioId(Long usuarioId) {
        Persona persona = personaRepository.findByUsuarioId(usuarioId)
            .orElseThrow(() -> new RuntimeException("No se encontraron datos personales para el usuario: " + usuarioId));
        
        // 3. Usas la función de abajo para convertir y enviar al front
        return convertirAPersonaDTO(persona);
    }

    // Opción rápida con ModelMapper
    private PersonaDTO convertirAPersonaDTO(Persona p) {
        return modelMapper.map(p, PersonaDTO.class);
    }

    @Override
    public PersonaDTO actualizarPersonaPorUsuarioId(Long usuarioId, PersonaDTO personaDto) {
        
        // 1. Usamos tu SQL actual para encontrar la persona
        Persona persona = personaRepository.findByUsuarioId(usuarioId)
                .orElseThrow(() -> new RuntimeException("No se encontraron datos personales para el usuario: " + usuarioId));

        // 2. Actualizamos los datos de la ENTIDAD con lo que viene del DTO
        // Aquí "trasvasamos" la información del JSON al objeto de la BD
        persona.setNombre(normalizarDato(personaDto.getNombre()));
        persona.setApellidoPaterno(normalizarDato(personaDto.getApellidoPaterno()));
        persona.setApellidoMaterno(normalizarDato(personaDto.getApellidoMaterno()));
        persona.setCedula(normalizarDato(personaDto.getCedula()));
        persona.setCelular(normalizarDato(personaDto.getCelular()));
        persona.setFechaNacimiento(personaDto.getFechaNacimiento());

        // 3. Guardamos los cambios
        Persona personaActualizada = personaRepository.save(persona);

        // 4. Reutilizamos tu función de conversión para responder al front
        return convertirAPersonaDTO(personaActualizada);
    }

    private String normalizarDato(String dato) {
        if (dato == null || dato.trim().isEmpty()) {
            return null; // Si viene vacío o solo espacios, guardamos NULL
        }
        return dato.trim().toUpperCase();
    }

    @Override
    public String obtenerNombreRol(Long idUsuario) {
        String rol = usuarioRepository.findRolByUsuarioId(idUsuario);
        return (rol != null) ? rol : "Rol no encontrado";
    }

    @Override
    public DatosAcademicosDTO obtenerDatosAcademicosPorUsuarioId(Long id) {
        // 1. Buscamos el usuario o lanzamos error si no existe
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con ID: " + id));

        DatosAcademicosDTO dto = new DatosAcademicosDTO();

        // 2. Verificamos si el usuario tiene una carrera asignada
        if (usuario.getCarrera() != null) {
            dto.setIdCarrera(usuario.getCarrera().getId());
            dto.setNombreCarrera(usuario.getCarrera().getNombre());
            
            // Obtenemos la universidad a través de la carrera
            if (usuario.getCarrera().getUniversidad() != null) {
                dto.setIdUniversidad(usuario.getCarrera().getUniversidad().getId());
                dto.setNombreUniversidad(usuario.getCarrera().getUniversidad().getNombre());
            }
        }

        return dto;
    }

}
