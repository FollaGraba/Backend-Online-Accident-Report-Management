package com.spring.Econstat.Reposotories;

import com.spring.Econstat.Entities.File;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FileRepository extends JpaRepository<File,Long> {
}
