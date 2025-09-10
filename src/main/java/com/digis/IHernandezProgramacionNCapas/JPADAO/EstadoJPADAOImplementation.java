
package com.digis.IHernandezProgramacionNCapas.JPADAO;

import com.digis.IHernandezProgramacionNCapas.JPA.EstadoJPA;
import com.digis.IHernandezProgramacionNCapas.JPA.Result;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class EstadoJPADAOImplementation implements IEstadoJPADAO{
    
    @Autowired
    EntityManager entityManager;
    


    @Override
    public Result GetAll() {
        Result result = new Result();

        try {
            TypedQuery<EstadoJPA> queryEstado
                    = entityManager.createQuery("FROM Estado", EstadoJPA.class);
            List<EstadoJPA> estados = queryEstado.getResultList();
            result.objects = new ArrayList<>();
            for (EstadoJPA estado : estados) {
                result.objects.add(estado);
            }
            result.status = 200;
            result.correct = true;
        } catch (Exception e) {
            result.e = e;
            result.errorMessage = e.getLocalizedMessage();
            result.correct = false;
            result.status = 500;

        }
        return result;
    }
    
        @Override
    public Result GetByIdPais(int idPais) {
        Result result = new Result();

        try {
            TypedQuery<EstadoJPA> queryEstado
                    = entityManager.createQuery("FROM Estado e WHERE e.Pais.IdPais = :idpais", EstadoJPA.class);
            queryEstado.setParameter("idpais", idPais);
            List<EstadoJPA> estados = queryEstado.getResultList();
            result.objects = new ArrayList<>();
            for (EstadoJPA estado : estados) {
                result.objects.add(estado);
            }
            result.correct = true;
            result.status = 200;

        } catch (Exception e) {
            result.e = e;
            result.status = 500;
            result.errorMessage = e.getLocalizedMessage();
            result.correct = false;
        }
        return result;
    }
  
}
