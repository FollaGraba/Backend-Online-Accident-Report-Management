package com.spring.Econstat.Controllers;

import com.spring.Econstat.Entities.File;
import com.spring.Econstat.Service.FileServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;


@RestController
@RequestMapping("/api/files")

public class fileController {

    @Autowired
    private FileServiceInterface fileService;


    @PostMapping("/upload")
    public ResponseEntity<?> uploadFile(@RequestParam("file") MultipartFile file) throws IOException {
        File fileEntity = new File();
        fileEntity.setFileName(file.getOriginalFilename());
        fileEntity.setFileType(file.getContentType());
        fileEntity.setData(file.getBytes());

        File savedFile = fileService.saveFile(fileEntity);

        return new ResponseEntity<>(savedFile, HttpStatus.OK);
    }
}
