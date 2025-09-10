/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.digis.IHernandezProgramacionNCapas.RestController;

import com.digis.IHernandezProgramacionNCapas.JPA.Result;
import com.digis.IHernandezProgramacionNCapas.JPADAO.ColoniaJPADAOImplementation;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "RestController de la Colonia", description = "Controlador enfocado a metodos de la Colonia")
@RestController
@RequestMapping("coloniaApi")
public class ColoniaRestController {

    @Autowired
    private ColoniaJPADAOImplementation coloniaDAOJPAImplementation;

    @GetMapping()
    @Operation(description = "Metodo que retonar todas las Colonias")
    public ResponseEntity GetAll() {
        Result result = coloniaDAOJPAImplementation.GetAll();
        return ResponseEntity.status(result.status).body(result);
    }

    @GetMapping("byMunicipio/{IdMunicipio}")
    @Operation(description = "Metodo que retonar a un Colonia depende del IdMunicipio seleccionado")
    public ResponseEntity GetByMunicipio(@PathVariable int IdMunicipio) {
        Result result = coloniaDAOJPAImplementation.GetByIdMunicipio(IdMunicipio);
        return ResponseEntity.status(result.status).body(result);
    }
}
