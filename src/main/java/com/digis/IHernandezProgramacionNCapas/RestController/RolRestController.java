package com.digis.IHernandezProgramacionNCapas.RestController;

import com.digis.IHernandezProgramacionNCapas.JPA.Result;
import com.digis.IHernandezProgramacionNCapas.JPADAO.RolJPADAOImplementation;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "RestController de los Roles", description = "Controlador enfocado a metodos de Rol")
@RestController
@RequestMapping("rolApi")
public class RolRestController {

    @Autowired
    private RolJPADAOImplementation rolDAOJPAImplementation;

    @GetMapping()
    @Operation(description = "Metodo que retonar todos los Roles")
    public ResponseEntity GetAll() {
        Result result = rolDAOJPAImplementation.GetAll();
        return ResponseEntity.status(result.status).body(result);
    }
}
