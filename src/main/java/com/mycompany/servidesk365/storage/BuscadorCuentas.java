/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.servidesk365.storage;

/**
 *
 * @author Carias
 */

import java.util.Optional;
import com.mycompany.servidesk365.model.CuentaUsuario;

public interface BuscadorCuentas {
 Optional<CuentaUsuario> buscarPorCorreo(String correo);
 boolean existeCorreo(String correo);
}


//public class BuscadorCuenta {
    
//}
