
package com.digis.IHernandezProgramacionNCapas.JPADAO;

import com.digis.IHernandezProgramacionNCapas.JPA.Result;



public interface IEstadoJPADAO {
    
    Result GetAll();
    
    Result GetByIdPais(int idPais);
    
}
