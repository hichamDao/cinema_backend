package org.sid.cinema.dao;

import org.sid.cinema.Entities.Categorie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.web.bind.annotation.CrossOrigin;

@RepositoryRestResource // ==>  toutes les méthodes d'héritage JpaRepository sont accessibles via API Rest
@CrossOrigin("*")
public interface CategorieRepository extends JpaRepository<Categorie, Long> {

}
