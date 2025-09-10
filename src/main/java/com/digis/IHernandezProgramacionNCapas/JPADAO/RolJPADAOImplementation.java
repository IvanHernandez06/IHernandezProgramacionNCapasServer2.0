package com.digis.IHernandezProgramacionNCapas.JPADAO;

import com.digis.IHernandezProgramacionNCapas.JPA.Result;
import com.digis.IHernandezProgramacionNCapas.JPA.RolJPA;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class RolJPADAOImplementation implements IRolJPADAO {

    @Autowired
    private EntityManager entityManager;

    @Override
    public Result GetAll() {
        Result result = new Result();
        try {
            TypedQuery<RolJPA> queryRol
                    = entityManager.createQuery("FROM Rol", RolJPA.class);
            List<RolJPA> roles = queryRol.getResultList();

            result.objects = new ArrayList<>();
            for (RolJPA rol : roles) {
                result.objects.add(rol);
            }
            result.status = 200;
            result.correct = true;
            
        }  catch (Exception e) {
            result.e = e;
            result.status = 500;
            result.correct = false;
            result.errorMessage = e.getLocalizedMessage();
        }
        return result;
    }
}
