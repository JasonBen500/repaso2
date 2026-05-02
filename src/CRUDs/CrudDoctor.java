/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CRUDs;

import Clase.Conexion;
import POJOs.Doctor;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;


public class CrudDoctor {
    
    
    //GUARDAR DATOS//
    public void GuardarDatos(Doctor doctor){
    String sql = "INSERT INTO doctor (ID_DOCTOR_10,NOMBRE_DOCTOR_10,NO_COLEGIADO_10,CLINICA_10,ESTADO) values (?,?,?,?,?)";
    try (Connection c=Conexion.getConexion();
            PreparedStatement ps=c.prepareStatement(sql);
            ){
        ps.setInt(1, doctor.getIdDoctor());
        ps.setString(2, doctor.getNombreDoctor());
        ps.setString(3, doctor.getNoColegiado());
        ps.setString(4, doctor.getClinica());
        ps.setBoolean(5,true);
        ps.execute();
        System.out.println("----REGISTRO INGRESADO----");
        
    }catch(SQLException e){
            System.out.println("ERROR AL INSERTAR "+e);
        }
}
    
    //MODIFICAR DATOS//
    public void ModificarDatos(Doctor doctor){
    String sql = "UPDATE doctor SET NOMBRE_DOCTOR_10=?,NO_COLEGIADO_10=?,CLINICA_10=? WHERE ID_DOCTOR_10=?";
    try (Connection c=Conexion.getConexion();
            PreparedStatement ps=c.prepareStatement(sql);
            ){
        ps.setString(1, doctor.getNombreDoctor());
        ps.setString(2, doctor.getNoColegiado());
        ps.setString(3, doctor.getClinica());
        ps.setInt(4, doctor.getIdDoctor());
//        ps.setBoolean(4,true);
        ps.execute();
        System.out.println("----REGISTRO MODIFICADO----");
        
    }catch(SQLException e){
            System.out.println("ERROR AL MODIFICAR "+e);
        }
}
     
    //ANULAR DATOS//
    public void AnularDatos(Doctor doctor){
        String sql="UPDATE doctor SET estado=0 WHERE ID_DOCTOR_10=?";
        try (Connection c=Conexion.getConexion();
                PreparedStatement ps=c.prepareStatement(sql);
                ){
            ps.setInt(1, doctor.getIdDoctor());
            ps.execute();
            System.out.println("--REGISTRO ANULADO--");
            
        }catch(SQLException e){
            System.out.println("ERROR AL ANULAR "+e);
        }
    }
     
    //ELIMINAR DATOS//
    public void EliminarDatos (Doctor doctor){
        String sql="DELETE FROM doctor WHERE ID_DOCTOR_10=?";
        try(Connection c=Conexion.getConexion();
                PreparedStatement ps=c.prepareStatement(sql);
                ){
            ps.setInt(1, doctor.getIdDoctor());
            ps.execute();
            System.out.println("---REGISTRO ELIMINADO---");
        }catch(SQLException e){
            System.out.println("--ERROR AL ELIMINAR--");
        }
    }
     
    //MOSTRAR TODO//
    public List<Doctor>mostrarDoctor(){
        List<Doctor>lista=new ArrayList<>();
        String sql="SELECT * FROM doctor ORDER BY ID_DOCTOR_10 desc";
        try(Connection c=Conexion.getConexion();
                PreparedStatement ps=c.prepareStatement(sql);
                ResultSet rs=ps.executeQuery();
                ){
            while(rs.next()){
                Doctor doctor=new Doctor();
                doctor.setIdDoctor(rs.getInt("ID_DOCTOR_10"));
                doctor.setNombreDoctor(rs.getString("NOMBRE_DOCTOR_10"));
                doctor.setNoColegiado(rs.getString("NO_COLEGIADO_10"));
                doctor.setClinica(rs.getString("CLINICA_10"));
                lista.add(doctor);
            }
            System.out.println("MOSTRANDO DATOS...");
        }catch(SQLException e){
            System.out.println("--ERROR AL MOSTRAR--"+e);
        }
        return lista;
    }
}
