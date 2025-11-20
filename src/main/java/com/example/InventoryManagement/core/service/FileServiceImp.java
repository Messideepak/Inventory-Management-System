package com.example.InventoryManagement.core.service;

import com.example.InventoryManagement.service.SupplierInventory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@Service
    public class FileServiceImp implements FileService {
        private static final Logger logger= LoggerFactory.getLogger(FileServiceImp.class);
        private final String uploadDirectory="uploads/";

        @Override
        public String uploadFile(MultipartFile file)
        {
            try{
                File folder=new File(uploadDirectory);
                if(!folder.exists()){
                    folder.mkdir();
                }
                String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();

                Path path = Paths.get(uploadDirectory + fileName);

                Files.copy(file.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);

                return fileName;
            }
            catch (Exception e)
                {
                logger.error("Error occured while uploading file",e);
                throw new RuntimeException("Error occured while uploading file");
                }
        }
    }

