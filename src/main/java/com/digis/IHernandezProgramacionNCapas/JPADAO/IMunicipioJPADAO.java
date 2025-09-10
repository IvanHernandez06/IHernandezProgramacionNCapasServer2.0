
package com.digis.IHernandezProgramacionNCapas.JPADAO;

import com.digis.IHernandezProgramacionNCapas.JPA.Result;



public interface IMunicipioJPADAO {
    
    Result GetAll();
    Result GetByIdEstado(int IdEstado);
}
