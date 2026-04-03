package com.transporte.controller;

import com.transporte.model.dao.UsuarioDAO;
import com.transporte.model.entities.Usuario;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;

@Named
@SessionScoped
public class LoginBean implements Serializable {
    private String username;
    private String password;
    private Usuario usuarioLogueado;
    private UsuarioDAO dao = new UsuarioDAO();

    public String autenticar() {
        usuarioLogueado = dao.login(username, password);
        if (usuarioLogueado != null) {
            // Si es correcto, redirigimos al menú o dashboard
            return "menu?faces-redirect=true";
        } else {
            // Si es incorrecto, enviamos un mensaje de error a PrimeFaces
            FacesContext.getCurrentInstance().addMessage(null, 
                new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "Usuario o clave incorrectos"));
            return null;
        }
    }
    
    public String cerrarSesion() {
    FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
    return "login?faces-redirect=true";
}

    // Getters y Setters para username y password
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}