package com.claseafe.proymvc01.model;
import java.util.LinkedList;
import java.util.List;

import org.hibernate.annotations.ManyToAny;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.Table;
import jakarta.persistence.GenerationType;

@Entity
@Table(name = "usuario")
public class usuario {
    
     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nombre;
    private String email;
    private String username;
    private String password;
    private String Status;

    @ManyToAny (fetch = FetchType.EAGER)
    @JoinTable(name = "usuario_perfil",
       joinColumns = @JoinColumn(name = "usuario_id"),
         inverseJoinColumns = @JoinColumn(name = "perfil_id"))

         private List<perfil> perfiles;

    
    public void agregarPerfil(perfil temPerfil) {
        if (perfiles == null) {
            perfiles = new LinkedList<perfil>();
        perfiles.add(temPerfil);
        }
    }


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }


    public void setNombre(String string) {
       
        throw new UnsupportedOperationException("Unimplemented method 'setNombre'");
    }


    public void setEmail(String string) {
        
        throw new UnsupportedOperationException("Unimplemented method 'setEmail'");
    }


    public void setUsename(String string) {
        
        throw new UnsupportedOperationException("Unimplemented method 'setUsename'");
    }


    public void setPassword(String string) {
        
        throw new UnsupportedOperationException("Unimplemented method 'setPassword'");
    }


    public void setStatus(String string) {
        
        throw new UnsupportedOperationException("Unimplemented method 'setStatus'");
    }


    public String getNombre() {
        
        throw new UnsupportedOperationException("Unimplemented method 'getNombre'");
    }


    public String getEmail() {
       
        throw new UnsupportedOperationException("Unimplemented method 'getEmail'");
    }


    public String getUsename() {
        
        throw new UnsupportedOperationException("Unimplemented method 'getUsename'");
    }


    public String getStatus() {
       
        throw new UnsupportedOperationException("Unimplemented method 'getStatus'");
    }


    public perfil[] getPerfiles() {
        
        throw new UnsupportedOperationException("Unimplemented method 'getPerfiles'");
    }

}
