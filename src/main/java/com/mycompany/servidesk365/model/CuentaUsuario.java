/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.servidesk365.model;

/**
 *
 * @author Carias
 */

import java.util.Objects;
public class CuentaUsuario {
 private final Usuario usuario;
 private final String hashClave;
 public CuentaUsuario(Usuario usuario, String hashClave) {
 this.usuario = Objects.requireNonNull(
 usuario, "El usuario es obligatorio.");
 if (hashClave == null || hashClave.trim().isEmpty()) {
 throw new IllegalArgumentException("El hash es obligatorio.");
 }
 this.hashClave = hashClave;
 }
 public Usuario getUsuario() {
 return usuario;
 }
 public String getHashClave() {
 return hashClave;
 }
}

//public class CuentaUsuario {
    
//}
