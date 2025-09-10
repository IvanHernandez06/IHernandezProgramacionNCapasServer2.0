package com.digis.IHernandezProgramacionNCapas.RestController;

import com.digis.IHernandezProgramacionNCapas.JPA.Result;
import com.digis.IHernandezProgramacionNCapas.JPADAO.MunicipioJPADAOImplementation;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "RestController de Municipio", description = "Controlador enfocado a metodos de Municipio")
@RestController
@RequestMapping("municipioApi")
public class MunicipioRestController {

    @Autowired
    private MunicipioJPADAOImplementation municipioJPADAOImplementation;

    @GetMapping()
    @Operation(description = "Metodo que retonar todos los Municipios")
    public ResponseEntity GetAll() {
        Result result = municipioJPADAOImplementation.GetAll();
        return ResponseEntity.status(result.status).body(result);
    }

    @GetMapping("/byEstado/{IdEstado}")
    @Operation(description = "Metodo que retonar a un Municipio depende del IdEstado seleccionado")
    public ResponseEntity GetByEstado(@PathVariable int IdEstado) {
        Result result = municipioJPADAOImplementation.GetByIdEstado(IdEstado);
        return ResponseEntity.status(result.status).body(result);
    }
}
