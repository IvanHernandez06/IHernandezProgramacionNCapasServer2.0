
package com.digis.IHernandezProgramacionNCapas.JPA;

import java.util.List;

public class ResultadoArc {
    private boolean archivoCorrecto;
    private List<ErrorCM> listaErrores;

    public ResultadoArc() {
    }

    
    public ResultadoArc(boolean archivoCorrecto, List<ErrorCM> listaErrores) {
        this.archivoCorrecto = archivoCorrecto;
        this.listaErrores = listaErrores;
    }

    public boolean isArchivoCorrecto() {
        return archivoCorrecto;
    }

    public void setArchivoCorrecto(boolean archivoCorrecto) {
        this.archivoCorrecto = archivoCorrecto;
    }

    public List<ErrorCM> getListaErrores() {
        return listaErrores;
    }

    public void setListaErrores(List<ErrorCM> listaErrores) {
        this.listaErrores = listaErrores;
    }
    
    
    
}
