package com.digis.IHernandezProgramacionNCapas.JPADAO;

import com.digis.IHernandezProgramacionNCapas.JPA.ColoniaJPA;
import com.digis.IHernandezProgramacionNCapas.JPA.DireccionJPA;
import com.digis.IHernandezProgramacionNCapas.JPA.ErrorCM;
import com.digis.IHernandezProgramacionNCapas.JPA.UsuariosJPA;
import com.digis.IHernandezProgramacionNCapas.JPA.Result;
import com.digis.IHernandezProgramacionNCapas.JPA.ResultadoArc;
import com.digis.IHernandezProgramacionNCapas.JPA.RolJPA;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.ui.Model;
import org.springframework.web.multipart.MultipartFile;

@Repository
public class UsuarioJPADAOImplementation implements IUsuarioJPADAO {

    @Autowired
    private EntityManager entityManager;

    @Override
    public Result GetAll() {
        Result result = new Result();

        try {

            TypedQuery<UsuariosJPA> queryUsuarios
                    = entityManager.createQuery("FROM Usuarios ORDER BY IdUsuario",
                            UsuariosJPA.class);

            result.object = queryUsuarios.getResultList();
            result.correct = true;
            result.status = 200;
        } catch (Exception e) {
            result.correct = false;
            result.errorMessage = e.getLocalizedMessage();
            result.e = e;
            result.status = 500;

        }

        return result;
    }

    @Override
    public Result GetDetail(int idUsuario) {
        Result result = new Result();
        try {
            UsuariosJPA usuarioJPA = entityManager.find(UsuariosJPA.class, idUsuario);
            result.object = usuarioJPA;
            result.correct = true;
            result.status = 200;
        } catch (Exception e) {
            result.correct = false;
            result.errorMessage = e.getLocalizedMessage();
            result.e = e;
            result.status = 500;
        }
        return result;
    }

    @Transactional
    @Override
    public Result Delete(int IdUsuario) {
        Result result = new Result();
        try {

            UsuariosJPA usuarioJPA = entityManager.find(UsuariosJPA.class, IdUsuario);
            entityManager.remove(usuarioJPA);
            result.correct = true;
            result.status = 200;
        } catch (Exception e) {
            result.correct = false;
            result.errorMessage = e.getLocalizedMessage();
            result.e = e;
            result.status = 500;
        }

        return result;
    }

    @Transactional
    @Override
    public Result Update(UsuariosJPA usuarioML) {

        Result result = new Result();
        try {
            UsuariosJPA usuarioBD = entityManager.find(UsuariosJPA.class, usuarioML.getIdUsuario());
            if (usuarioBD != null) {
                usuarioBD.setNombre(usuarioML.getNombre());
                usuarioBD.setApellidoPaterno(usuarioML.getApellidoPaterno());
                usuarioBD.setApellidoMaterno(usuarioML.getApellidoMaterno());
                usuarioBD.setCelular(usuarioML.getCelular());
                usuarioBD.setTelefono(usuarioML.getTelefono());
                usuarioBD.setEmail(usuarioML.getEmail());
                usuarioBD.setCurp(usuarioML.getCurp());
                usuarioBD.setFechaNacimiento(usuarioML.getFechaNacimiento());
                usuarioBD.setSexo(usuarioML.getSexo());
                usuarioBD.setPassword(usuarioML.getPassword());
                usuarioBD.setUsername(usuarioML.getUsername());
                usuarioBD.Rol = new RolJPA();
                usuarioBD.Rol.setIdRol(usuarioML.Rol.getIdRol());

                entityManager.merge(usuarioBD);
                result.status = 200;
            } else {
                result.status = 400;
                result.errorMessage = "Usuario no existe";
            }
        } catch (Exception e) {
            result.correct = false;
            result.errorMessage = e.getLocalizedMessage();
            result.e = e;
            result.status = 500;
        }
        return result;
    }

//    Actualiza datos personales del Usuario
    @Transactional
    @Override
    public Result Add(UsuariosJPA usuarioML) {
        Result result = new Result();
        try {
            entityManager.persist(usuarioML);
            result.correct = true;
            result.status = 200;

        } catch (Exception e) {
            result.correct = false;
            result.e = e;
            result.errorMessage = e.getLocalizedMessage();
            result.status = 500;
        }

        return result;
    }

    @Transactional
    @Override
    public Result BajaLogica(int IdUsuario) {
        Result result = new Result();

        try {

            UsuariosJPA usuarioJPA = entityManager.find(UsuariosJPA.class, IdUsuario);
            usuarioJPA.setEstatus(usuarioJPA.getEstatus() == 1 ? 0 : 1);
            entityManager.merge(usuarioJPA);
            result.status = 200;

        } catch (Exception e) {
            result.correct = false;
            result.errorMessage = e.getLocalizedMessage();
            result.e = e;
            result.status = 500;
        }

        return result;
    }

    public enum EstadoArchivo {
        ERROR,
        PROCESAR,
        PROCESADO
    }

    @Override
    public ResultadoArc VerificaArchivo(MultipartFile file) {
        ResultadoArc resultado = new ResultadoArc();  // Objeto de retorno

        // Ruta donde se guardará el archivo
        String root = System.getProperty("user.dir");
        String rutaArchivo = "/src/main/resources/archivos/";
        String fechaSubida = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        String rutaFinal = root + rutaArchivo + fechaSubida + file.getOriginalFilename();

        try {
            // Guardar el archivo en disco
            file.transferTo(new File(rutaFinal));

            // Verificar que sea .txt
            if (file.getOriginalFilename().toLowerCase().endsWith(".txt")) {
                // Procesar el archivo y obtener lista de usuarios
                List<UsuariosJPA> usuarios = ProcesarTXT(new File(rutaFinal));
                // Validar los datos de los usuarios
                List<ErrorCM> errores = ValidarDatos(usuarios);
                // Asignar resultados
                resultado.setArchivoCorrecto(errores.isEmpty());
                resultado.setListaErrores(errores);
            } else {
                //VA PARA EXCEL

            }

        } catch (Exception ex) {
            // Error al guardar o procesar
            resultado.setArchivoCorrecto(false);
            resultado.setListaErrores(List.of(new ErrorCM(0, file.getOriginalFilename(), "Error al procesar el archivo: " + ex.getMessage())));
        }

        return resultado;
    }

    private List<UsuariosJPA> ProcesarTXT(File file) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            String linea = "";
            List<UsuariosJPA> usuarios = new ArrayList<>();

            while ((linea = bufferedReader.readLine()) != null) {

                String[] campos = linea.split("\\|");

                UsuariosJPA usuario = new UsuariosJPA();

                usuario.setUsername(campos[0]);
                usuario.setNombre(campos[1]);
                usuario.setApellidoPaterno(campos[2]);
                usuario.setApellidoMaterno(campos[3]);
                usuario.setSexo(campos[4].charAt(0));
                usuario.setEmail(campos[5]);
                usuario.setPassword(campos[6]);

                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                LocalDate localDate = LocalDate.parse(campos[7], formatter);
                Date fechaNacimiento = Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
                usuario.setFechaNacimiento(fechaNacimiento);
                usuario.setCurp(campos[8]);
                usuario.setTelefono(campos[9]);
                usuario.setCelular(campos[10]);

                usuario.Rol = new RolJPA();
                usuario.Rol.setIdRol(Integer.parseInt(campos[11]));

                usuario.Direccion = new ArrayList<>(); //instancias lista de direcciones
                DireccionJPA direccion = new DireccionJPA(); //instancias un modelo direccion
                direccion.setCalle(campos[12]);
                direccion.setNumExterior(campos[13]);
                direccion.setNumInterior(campos[14]);
                direccion.Colonia = new ColoniaJPA();
                direccion.Colonia.setIdColonia(Integer.parseInt(campos[15]));
                usuario.Direccion.add(direccion); //agregar direccion a la lista de direcciones
                usuarios.add(usuario); // agregar usuario junto direcciones

            }
            return usuarios;
        } catch (Exception ex) {
            System.out.println("error");
            return null;
        }
    }

    private List<ErrorCM> ValidarDatos(List<UsuariosJPA> usuarios) {
        List<ErrorCM> errores = new ArrayList<>();
        Result result = new Result();
        int linea = 1;
        for (UsuariosJPA usuario : usuarios) {

            if (usuario.getUsername() == null || usuario.getUsername() == "" || !usuario.getUsername().matches("[a-zA-Z]+\\d*")) {
                errores.add(new ErrorCM(linea, usuario.getUsername(), "El Username tiene un campo erroneo, esta vacio o tiene un numero al principio"));
            }

            if (usuario.getNombre() == null || usuario.getNombre() == "" || usuario.getNombre().matches(".*\\d.*")) {
                ErrorCM errorCM = new ErrorCM(linea, usuario.getNombre(), "El nombre tiene un campo erroneo, esta vacio o contiene algun numero");
                errores.add(errorCM);
            }
//
            if (usuario.getApellidoPaterno() == null || usuario.getApellidoPaterno() == "" || usuario.getApellidoPaterno().matches(".*\\d.*")) {
                ErrorCM errorCM = new ErrorCM(linea, usuario.getApellidoPaterno(), "El apellido paterno ampo erroneo, esta vacio o contiene algun numero");
                errores.add(errorCM);
            }
//
            if (usuario.getApellidoMaterno() == null || usuario.getApellidoMaterno() == "" || usuario.getApellidoMaterno().matches(".*\\d.*")) {
                ErrorCM errorCM = new ErrorCM(linea, usuario.getApellidoMaterno(), "El apellido materno tiene un campo erroneo, esta vacio o contiene algun numero");
                errores.add(errorCM);
            }
//
//            //Faltaaaaa
//            if (String.valueOf(usuario.getSexo()) == null || String.valueOf(usuario.getSexo()) == "" || !String.valueOf(usuario.getSexo()).matches("[MF]")) {
//                // Si el sexo es vacío o no es 'M' ni 'F'
//                ErrorCM errorCM = new ErrorCM(linea, String.valueOf(usuario.getSexo()), "El sexo es un campo erroneo o esta vacio");
//                errores.add(errorCM);
//            }
//
//            //Formato de email
//            if (usuario.getEmail() == null || usuario.getEmail() == "") {
//                ErrorCM errorCM = new ErrorCM(linea, usuario.getEmail(), "El email tiene un campo erroneo, esta vacio o esta mal el formato");
//                errores.add(errorCM);
//            }
//
//            //Requisitos
////            if (usuario.getPassword() == null || usuario.getPassword() == "" || !usuario.getPassword().matches("^(?=.*[A-Z])(?=.*[@#$%^&+=!])(?=.{8,})")) {
////                ErrorCM errorCM = new ErrorCM(linea, usuario.getPassword(), "La password tiene un campo erroneo, esta vacio o no contiene los requisitos(minimo 8 caracteres,un especial,una mayuscula)");
////                errores.add(errorCM);
////            }
            String fechaStr = usuario.getFechaNacimiento() == null ? "" : new SimpleDateFormat("yyyy-MM-dd").format(usuario.getFechaNacimiento());
            //  Formato de fecha
//            if (usuario.getFechaNacimiento() == null) {
//                ErrorCM errorCM = new ErrorCM(linea, fechaStr, "La Fecha de Nacimiento tiene un campo erroneo, esta vacia o formato invalido");
//                errores.add(errorCM);
//            }
//
//            //Comparacion con Apellidos Nombre y Fecha
//            if (usuario.getCurp() == null || usuario.getCurp() == "") {
//                ErrorCM errorCM = new ErrorCM(linea, usuario.getCurp(), "La curp tiene un campo erroneo, esta vacio o no tiene relacion con sus datos ya registrados");
//                errores.add(errorCM);
//            }
//
            //Digitos 10
//            if (usuario.getTelefono() == null || usuario.getTelefono() == "" || usuario.getTelefono().length() <= 10 || !usuario.getTelefono().matches("\\d+")) {
//                ErrorCM errorCM = new ErrorCM(linea, usuario.getTelefono(), "La telefono tiene un campo erroneo, esta vacio o num minimo de 10 digitos");
//                errores.add(errorCM);
//            }
//
//            if (usuario.getCelular() == null || usuario.getCelular() == "" || usuario.getCelular().length() <= 10 || !usuario.getCelular().matches("\\d+")) {
//                ErrorCM errorCM = new ErrorCM(linea, usuario.getCelular(), "El celular tiene un campo erroneo, esta vacio o num minimo de 10 digitos");
//                errores.add(errorCM);
//            }
//
//            if (usuario.getRolML() == null || usuario.getRolML().getIdRol() == 0 || usuario.getRolML().getIdRol() > 4) {
//                ErrorCM errorCM = new ErrorCM(linea, usuario.getTelefono(), "La telefono tiene un campo erroneo, esta vacio o num minimo de 10 digitos");
//                errores.add(errorCM);
//            }
            linea++;
        }
        return errores;
    }
}
