package com.claseafe.proymvc01.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.claseafe.proymvc01.model.perfil;



public interface IUsuarioRepository extends JpaRepository<perfil, Long> {
    

}
