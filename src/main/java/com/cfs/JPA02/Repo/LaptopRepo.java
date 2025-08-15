package com.cfs.JPA02.Repo;

import com.cfs.JPA02.Entity.Laptop;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface LaptopRepo extends JpaRepository<Laptop,Long> {
}
