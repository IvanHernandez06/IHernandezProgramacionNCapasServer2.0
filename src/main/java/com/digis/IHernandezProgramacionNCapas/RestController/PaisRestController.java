package com.digis.IHernandezProgramacionNCapas.RestController;

import com.digis.IHernandezProgramacionNCapas.JPA.Result;
import com.digis.IHernandezProgramacionNCapas.JPADAO.PaisJPADAOImplementation;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "RestController de Pais", description = "Controlador enfocado a metodos de Pais")
@RestController
@RequestMapping("paisApi")
public class PaisRestController {

    @Autowired
    private PaisJPADAOImplementation paisJPADAOImplementation;

    @GetMapping()
    @Operation(description = "Metodo que retonar todos los Paises")
    public ResponseEntity GetAll() {
        Result result = paisJPADAOImplementation.GetAll();
        return ResponseEntity.status(result.status).body(result);
    }
}
