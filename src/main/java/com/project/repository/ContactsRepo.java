package com.project.repository;

import com.project.model.Contacts;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactsRepo  extends JpaRepository<Contacts,Integer> {
}
