package com.spring.Econstat.Service;

import com.spring.Econstat.Entities.Croquis;
import com.spring.Econstat.Entities.File;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface FileServiceInterface {

    File saveFile(File files);
}
