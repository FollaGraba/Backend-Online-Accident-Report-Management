package com.spring.Econstat.Service;

import com.spring.Econstat.Entities.File;
import com.spring.Econstat.Reposotories.FileRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;
@Service
public class FileServiceImpl implements  FileServiceInterface{

    private final FileRepository fileRepository;
    @Autowired
    public FileServiceImpl(FileRepository fileRepository) {
        this.fileRepository = fileRepository;
    }
    @Override
    public File saveFile(File files) {

        File file = new File(files.getFileName(),files.getFileType(),files.getData());

        return fileRepository.save(file);
    }
}
