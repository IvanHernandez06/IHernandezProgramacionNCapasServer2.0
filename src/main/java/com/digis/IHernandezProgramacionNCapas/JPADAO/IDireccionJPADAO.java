
package com.digis.IHernandezProgramacionNCapas.JPADAO;

import com.digis.IHernandezProgramacionNCapas.JPA.Result;
import com.digis.IHernandezProgramacionNCapas.JPA.UsuariosJPA;

public interface IDireccionJPADAO {
    
    Result GetById(int idDireccion);
//    
    
    Result Update(UsuariosJPA usuario);
//    
    Result Add(UsuariosJPA usuario);
//    
//    Result Update(Direccion direccion, int IdDireccion);
//    
//
    Result Delete(int IdDireccion);
}
