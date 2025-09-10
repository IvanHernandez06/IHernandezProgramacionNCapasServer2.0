package com.digis.IHernandezProgramacionNCapas.JPADAO;

import com.digis.IHernandezProgramacionNCapas.JPA.MunicipioJPA;
import com.digis.IHernandezProgramacionNCapas.JPA.Result;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class MunicipioJPADAOImplementation implements IMunicipioJPADAO {

    @Autowired
    EntityManager entityManager;

    @Override
    public Result GetAll() {
            Result result = new Result();

        try {
            TypedQuery<MunicipioJPA> queryMunicipio
                    = entityManager.createQuery("FROM Municipio", MunicipioJPA.class);
            List<MunicipioJPA> municipios = queryMunicipio.getResultList();
            result.objects = new ArrayList<>();
            for (MunicipioJPA municipio : municipios) {
                result.objects.add(municipio);
            }
            result.correct = true;
            result.status = 200;
        } catch (Exception e) {
            result.e = e;
            result.errorMessage = e.getLocalizedMessage();
            result.correct = false;
        }
        return result;

    }
    
    
    @Override
    public Result GetByIdEstado(int IdEstado) {
        Result result = new Result();

        try {
            TypedQuery<MunicipioJPA> queryMunicipio
                    = entityManager.createQuery("FROM Municipio m WHERE m.Estado.IdEstado = :idestado", MunicipioJPA.class);
            queryMunicipio.setParameter("idestado", IdEstado);
            List<MunicipioJPA> municipios = queryMunicipio.getResultList();
            result.objects = new ArrayList<>();
            for (MunicipioJPA municipio : municipios) {
                result.objects.add(municipio);
            }
            result.correct = true;
            result.status = 200;
        } catch (Exception e) {
            result.e = e;
            result.errorMessage = e.getLocalizedMessage();
            result.correct = false;
        }
        return result;
    }
    
   

}
