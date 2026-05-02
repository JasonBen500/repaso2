/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clase;
import CRUDs.CrudDoctor;
import POJOs.Doctor;

/**
 *
 * @author benny
 */
public class Procedimientos {
    public static void main(String[] args) {
        //++++++++++++CODIGO PARA GUARDAR+++++++++++++++
        Doctor doctor = new Doctor();
        doctor.setIdDoctor(1);
        doctor.setNombreDoctor("Luca");
        doctor.setNoColegiado("nais");
        doctor.setClinica("si");
        
        CrudDoctor crudDoctor=new CrudDoctor();
        crudDoctor.GuardarDatos(doctor);
//    
//    
    
    //++++++++++++++++MODIFICAR++++++++++++++++++++
//    Doctor doctor = new Doctor();
//        doctor.setNombreDoctor("BENNY");
//        doctor.setNoColegiado("JUAN");
//        doctor.setClinica("SABER");
//        doctor.setIdDoctor(1);
//        
//        CrudDoctor crudDoctor=new CrudDoctor();
//        crudDoctor.ModificarDatos(doctor);
    
    
//+++++++++++++++++ANULAR DATOS++++++++++++++++++
//    Doctor doctor = new Doctor();
//    doctor.setIdDoctor(1);
//    
//     CrudDoctor crudDoctor=new CrudDoctor();
//     crudDoctor.AnularDatos(doctor);


//++++++++++++++++ELIMNAR DATOS++++++++++++
//      Doctor doctor = new Doctor();
//      doctor.setIdDoctor(1);
//      
//     CrudDoctor crudDoctor=new CrudDoctor();
//     crudDoctor.EliminarDatos(doctor);    

//+++++++++++++++MOSTRAR TODO+++++++++++++
//        Doctor doctor = new Doctor();
//        
//        CrudDoctor crudDoctor=new CrudDoctor();
//        crudDoctor.mostrarDoctor();
}
    }
