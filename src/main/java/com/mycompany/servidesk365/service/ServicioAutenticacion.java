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
import com.mycompany.servidesk365.model.CuentaUsuario;
import com.mycompany.servidesk365.model.Usuario;
import com.mycompany.servidesk365.storage.BuscadorCuentas;

public class ServicioAutenticacion implements Autenticador {
 private final BuscadorCuentas buscador;
 public ServicioAutenticacion(BuscadorCuentas buscador) {
 this.buscador = buscador;
}
 @Override
 public Optional<Usuario> autenticar(String correo, String clave) {
 String hashRecibido = SeguridadClave.generarHash(
 clave == null ? "" : clave);
 Optional<CuentaUsuario> cuenta =
 buscador.buscarPorCorreo(correo);
 if (!cuenta.isPresent()) {
 return Optional.empty();
 }
 CuentaUsuario encontrada = cuenta.get();
 boolean coincide = encontrada.getHashClave().equals(hashRecibido);
 boolean activa = encontrada.getUsuario().isActivo();
 return coincide && activa
 ? Optional.of(encontrada.getUsuario())
 : Optional.empty();
 }
}
