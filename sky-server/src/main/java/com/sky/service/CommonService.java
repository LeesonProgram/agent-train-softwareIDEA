package com.sky.service;

import org.springframework.web.multipart.MultipartFile;

public interface CommonService {
    Object upload(MultipartFile file);
}
