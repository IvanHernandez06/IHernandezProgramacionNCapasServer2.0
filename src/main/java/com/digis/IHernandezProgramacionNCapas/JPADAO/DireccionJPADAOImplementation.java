package com.digis.IHernandezProgramacionNCapas.JPADAO;

import com.digis.IHernandezProgramacionNCapas.JPA.ColoniaJPA;
import com.digis.IHernandezProgramacionNCapas.JPA.DireccionJPA;
import com.digis.IHernandezProgramacionNCapas.JPA.UsuariosJPA;
import com.digis.IHernandezProgramacionNCapas.JPA.Result;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;
import org.springframework.beans.factory.annotation.Autowired;

@Repository
public class DireccionJPADAOImplementation implements IDireccionJPADAO {

    @Autowired
    private EntityManager entityManager;

    @Override
    public Result GetById(int IdDireccion) {
        Result result = new Result();
        try {
            DireccionJPA direccionJPA = entityManager.find(DireccionJPA.class, IdDireccion);
            if (direccionJPA != null) {
                result.object = direccionJPA;
                result.correct = true;
                result.status = 200;
            } else {
                result.status = 400;
                result.errorMessage = "Direccion no existe";
            }
        } catch (Exception e) {
            result.status = 500;
            result.correct = false;
            result.errorMessage = e.getLocalizedMessage();
            result.e = e;
        }
        return result;
    }

    @Transactional
    @Override
    public Result Delete(int IdDireccion) {
        Result result = new Result();
        try {
            DireccionJPA direccion = entityManager.find(DireccionJPA.class, IdDireccion);
            if (direccion != null) {
                entityManager.remove(direccion);
                result.correct = true;
                result.status = 200;
            } else {
                result.status = 400;
                result.errorMessage = "Dirección no existe";
            }

        } catch (Exception e) {
            result.e = e;
            result.errorMessage = e.getLocalizedMessage();
            result.correct = false;
        }
        return result;
    }

    @Transactional
    @Override
    public Result Add(UsuariosJPA usuario) {

        Result result = new Result();
        try {
            DireccionJPA direccion = usuario.Direccion.get(0);

            UsuariosJPA usuarioRef = entityManager.getReference(UsuariosJPA.class, usuario.getIdUsuario());
            ColoniaJPA coloniaRef = entityManager.getReference(ColoniaJPA.class, direccion.Colonia.getIdColonia());

            DireccionJPA direccionJPA = new DireccionJPA();
            direccionJPA.setCalle(direccion.getCalle());
            direccionJPA.setNumInterior(direccion.getNumInterior());
            direccionJPA.setNumExterior(direccion.getNumExterior());
            direccionJPA.setUsuario(usuarioRef);
            direccionJPA.setColonia(coloniaRef);

            entityManager.persist(direccionJPA);
            result.correct = true;
            result.status = 200;
        } catch (Exception e) {
            result.status = 500;
            result.correct = false;
            result.e = e;
            result.errorMessage = e.getLocalizedMessage();
        }
        return result;
    }

    @Transactional
    @Override
    public Result Update(UsuariosJPA usuario) {
        Result result = new Result();

        try {
            DireccionJPA direccionBD = entityManager.find(DireccionJPA.class, usuario.Direccion.get(0).getIdDireccion());
            if (direccionBD != null) {
                DireccionJPA direccion = usuario.Direccion.get(0);

                UsuariosJPA usuarioRef = entityManager.getReference(UsuariosJPA.class, usuario.getIdUsuario());
                ColoniaJPA coloniaRef = entityManager.getReference(ColoniaJPA.class, direccion.Colonia.getIdColonia());

                direccionBD.setCalle(direccion.getCalle());
                direccionBD.setNumInterior(direccion.getNumInterior());
                direccionBD.setNumExterior(direccion.getNumExterior());
                direccionBD.setUsuario(usuarioRef);
                direccionBD.setColonia(coloniaRef);
                entityManager.merge(direccionBD);
                result.correct = true;
                result.status = 200;
            } else {
                result.status = 400;
                result.errorMessage = "Direccion no existe";
            }

        } catch (Exception e) {
            result.correct = false;
            result.errorMessage = e.getLocalizedMessage();
            result.e = e;
            result.status = 500;

        }
        return result;
    }
}
