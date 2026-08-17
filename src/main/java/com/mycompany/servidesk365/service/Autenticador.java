/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.servidesk365.service;

/**
 *
 * @author Carias
 */
import java.util.Optional;
import com.mycompany.servidesk365.model.Usuario;

public interface Autenticador {
 Optional<Usuario> autenticar(String correo, String clave);
}

