/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.servidesk365.config;

/**
 *
 * @author Carias
 */
import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
import com.mycompany.servidesk365.service.Autenticador;
import com.mycompany.servidesk365.service.ServicioAutenticacion;
import com.mycompany.servidesk365.service.ServicioRegistro;
import com.mycompany.servidesk365.service.ValidadorRegistro;
import com.mycompany.servidesk365.storage.DirectorioCuentasEnMemoria;

@WebListener
public class AplicacionListener implements ServletContextListener {
 @Override
 public void contextInitialized(ServletContextEvent evento) {
 DirectorioCuentasEnMemoria directorio =
 new DirectorioCuentasEnMemoria();
 ServicioRegistro registro = new ServicioRegistro(
 directorio, directorio, new ValidadorRegistro());
 Autenticador autenticador =
 new ServicioAutenticacion(directorio);
 ServletContext contexto = evento.getServletContext();
 contexto.setAttribute("servicioRegistro", registro);
 contexto.setAttribute("autenticador", autenticador);
 }
}
