package com.digis.IHernandezProgramacionNCapas.RestController;

import com.digis.IHernandezProgramacionNCapas.JPA.Result;
import com.digis.IHernandezProgramacionNCapas.JPA.UsuariosJPA;
import com.digis.IHernandezProgramacionNCapas.JPADAO.DireccionJPADAOImplementation;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "RestController de la Direccion", description = "Controlador enfocado a metodos de la Direccion")
@RestController
@RequestMapping("direccionApi")
public class DireccionRestController {

    @Autowired
    private DireccionJPADAOImplementation direccionJPADAOImplementation;

    @GetMapping("/{IdDireccion}")
    @Operation(description = "Metodo que retonar una Direccion por medio del ID mandada")
    public ResponseEntity GetOne(@PathVariable int IdDireccion) {
        Result result = direccionJPADAOImplementation.GetById(IdDireccion);
        return ResponseEntity.status(result.status).body(result);
    }

    // @CrossOrigin(origins = "http://localhost:8081")
    @DeleteMapping("/{IdDireccion}")
    @Operation(description = "Metodo que elimina a un Usuario")
    public ResponseEntity Delete(@PathVariable() int IdDireccion) {
        Result result = direccionJPADAOImplementation.Delete(IdDireccion);
        return ResponseEntity.status(result.status).body(result);
    }

    @PostMapping()
    public ResponseEntity Add(@RequestBody UsuariosJPA usuario) {
        Result result = direccionJPADAOImplementation.Add(usuario);
        return ResponseEntity.status(result.status).body(result);

    }

    @PutMapping("{IdDireccion}")
    public ResponseEntity Update(@PathVariable int IdDireccion,
            @RequestBody UsuariosJPA usuario) {
        usuario.Direccion.get(0).setIdDireccion(IdDireccion);
        Result result = direccionJPADAOImplementation.Update(usuario);
        return ResponseEntity.status(result.status).body(result);
    }

}
