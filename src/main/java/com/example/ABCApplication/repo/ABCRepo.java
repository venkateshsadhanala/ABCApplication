package com.example.ABCApplication.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.ABCApplication.dao.ABC;

@Repository
public interface ABCRepo  extends JpaRepository<ABC, Integer> {

}