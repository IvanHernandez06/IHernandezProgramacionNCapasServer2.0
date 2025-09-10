package com.digis.IHernandezProgramacionNCapas.RestController;

import ch.qos.logback.core.model.Model;
import com.digis.IHernandezProgramacionNCapas.JPA.Result;
import com.digis.IHernandezProgramacionNCapas.JPA.ResultadoArc;
import com.digis.IHernandezProgramacionNCapas.JPA.UsuariosJPA;
import com.digis.IHernandezProgramacionNCapas.JPADAO.UsuarioJPADAOImplementation;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@Tag(name = "RestController del Usuario", description = "Controlador enfocado a metodos del Usuario")
@RestController
@RequestMapping("usuarioApi")
public class UsuarioRestController {

    @Autowired
    private UsuarioJPADAOImplementation usuarioJPADAOImplementation;

    @GetMapping()
    @Operation(description = "Metodo que retonar todos los Usuarios")
    public ResponseEntity GetAll() {
        Result result;
        result = usuarioJPADAOImplementation.GetAll();
        return ResponseEntity.status(result.status).body(result);

    }

    @GetMapping("/{idUsuario}")
    @Operation(description = "Metodo que retonar a un Usuario por su Id")
    public ResponseEntity Add(@PathVariable("idUsuario") int idUsuario) {
        Result result;
        result = usuarioJPADAOImplementation.GetDetail(idUsuario);
        return ResponseEntity.status(result.status).body(result);
    }

    @GetMapping("Delete/{idUsuario}")
    @Operation(description = "Metodo que elimina a un Usuario")
    public ResponseEntity Delete(@PathVariable("idUsuario") int idUsuario) {
        Result result;
        result = usuarioJPADAOImplementation.Delete(idUsuario);
        return ResponseEntity.status(result.status).body(result);
    }

    @PatchMapping("/estatus/{IdUsuario}")
    @Operation(description = "Metodo de baja logica cambia el estatutas al usuario")
    public ResponseEntity LogicalDelete(@PathVariable int IdUsuario) {
        Result result = usuarioJPADAOImplementation.BajaLogica(IdUsuario);
        return ResponseEntity.status(result.status).body(result);
    }

    @PostMapping()
    @Operation(description = "Metodo que agrega a un Usuario con Direccion")
    public ResponseEntity Add(@RequestBody UsuariosJPA usuario) {
        Result result;
        result = usuarioJPADAOImplementation.Add(usuario);
        return ResponseEntity.status(result.status).body(result);
    }

    @PutMapping("/{IdUsuario}")
    @Operation(description = "Metodo que edita unicamente los datos de un Usuario especificando por su id")
    public ResponseEntity Update(@PathVariable int IdUsuario,
            @RequestBody UsuariosJPA usuario) {
        usuario.setIdUsuario(IdUsuario);
        Result result = usuarioJPADAOImplementation.Update(usuario);
        return ResponseEntity.status(result.status).body(result);
    }

//    @PostMapping("/cargaMasiva")
//    @Operation(description = "Metodo que agrega a Usuarios mediante la carga de un documento")
//    public ResponseEntity<?> CargaMasiva(@RequestParam("file") MultipartFile  file) {
//        Result result = usuarioJPADAOImplementation.VerificaArchivo(file);
//        return ResponseEntity.status(result.status).body(result);
//    }
    @PostMapping("/cargaMasiva")
    public ResponseEntity CargaMasiva(@RequestParam("file") MultipartFile file) {
        ResultadoArc resultado = usuarioJPADAOImplementation.VerificaArchivo(file);

        if (!resultado.isArchivoCorrecto()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(resultado);
        }

        return ResponseEntity.ok(resultado);
    }

}
