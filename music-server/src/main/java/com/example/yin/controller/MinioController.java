package com.example.yin.controller;

import io.minio.GetObjectArgs;
import io.minio.MinioClient;
import org.apache.commons.io.IOUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.MediaTypeFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.io.InputStream;

@Controller
public class MinioController {
    @Value("${minio.bucket-name}")
    private String bucketName;
    @Autowired
    private MinioClient minioClient;

    @GetMapping("/img/backgroundImg/{fileName:.+}")
    public ResponseEntity<byte[]> getBackgroundImage(@PathVariable String fileName) throws Exception {
        return getObjectResponse("img/backgroundImg/" + fileName, fileName);
    }

    @GetMapping("/song/{fileName:.+}")
    public ResponseEntity<byte[]> getMusic(@PathVariable String fileName) throws Exception {
        return getObjectResponse("song/" + fileName, fileName);
    }

    @GetMapping("/img/singerPic/{fileName:.+}")
    public ResponseEntity<byte[]> getSingerImage(@PathVariable String fileName) throws Exception {
        return getObjectResponse("img/singerPic/" + fileName, fileName);
    }

    @GetMapping("/img/songListPic/{fileName:.+}")
    public ResponseEntity<byte[]> getSongListImage(@PathVariable String fileName) throws Exception {
        return getObjectResponse("img/songListPic/" + fileName, fileName);
    }

    @GetMapping("/img/songPic/{fileName:.+}")
    public ResponseEntity<byte[]> getSongImage(@PathVariable String fileName) throws Exception {
        return getObjectResponse("img/songPic/" + fileName, fileName);
    }

    @GetMapping("/img/avatorImages/{fileName:.+}")
    public ResponseEntity<byte[]> getAvatarImage(@PathVariable String fileName) throws Exception {
        return getObjectResponse("img/avatorImages/" + fileName, fileName);
    }

    @GetMapping("/img/swiper/{fileName:.+}")
    public ResponseEntity<byte[]> getSwiperImage(@PathVariable String fileName) throws Exception {
        return getObjectResponse("img/swiper/" + fileName, fileName);
    }

    @GetMapping("/UploadFile/{fileName:.+}")
    public ResponseEntity<byte[]> getUploadFile(@PathVariable String fileName) throws Exception {
        return getObjectResponse("UploadFile/" + fileName, fileName);
    }

    private ResponseEntity<byte[]> getObjectResponse(String objectName, String fileName) throws Exception {
        InputStream stream = minioClient.getObject(
                GetObjectArgs.builder()
                        .bucket(bucketName)
                        .object(objectName)
                        .build()
        );
        try {
            byte[] bytes = IOUtils.toByteArray(stream);
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaTypeFactory.getMediaType(fileName).orElse(MediaType.APPLICATION_OCTET_STREAM));
            return new ResponseEntity<>(bytes, headers, HttpStatus.OK);
        } finally {
            stream.close();
        }
    }
}
