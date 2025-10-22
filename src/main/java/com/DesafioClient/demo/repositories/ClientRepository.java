package com.DesafioClient.demo.repositories;

import com.DesafioClient.demo.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long > {
}
