package com.edupath.service;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.util.UUID;
public class FileUploadService{
    public static String uploadFile(MultipartFile file,String uploadPath
    )throws Exception{
        if(file==null||file.isEmpty()){
            return null;
        }
        File folder=new File(uploadPath);
        if(!folder.exists()){
            folder.mkdirs();
        }
        String fileName=UUID.randomUUID()+"_"+file.getOriginalFilename();
        file.transferTo(new File(uploadPath + "/" + fileName));
        return fileName;
    }
}