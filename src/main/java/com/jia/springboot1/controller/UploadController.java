package com.jia.springboot1.controller;

import com.jia.springboot1.util.Result;
import org.apache.commons.io.FilenameUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;

@Controller
@RequestMapping("/upload")
public class UploadController {

    //允许上传的图片扩展名白名单
    private static final Set<String> ALLOWED_EXTENSIONS =
            new HashSet<>(Arrays.asList("jpg", "jpeg", "png", "gif"));

    //上传保存目录，来自 application.properties 的 app.upload.path（可用环境变量 UPLOAD_PATH 覆盖）
    @Value("${app.upload.path}")
    private String uploadPath;

    //MultipartFile file 封装了前端传递过来的图片信息
    @RequestMapping("/uploadImage")
    @ResponseBody
    public Result uploadImage(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            return Result.error("请选择要上传的文件");
        }
        // 1.jpg
        String filename = file.getOriginalFilename();
        // png
        String extension = FilenameUtils.getExtension(filename == null ? "" : filename)
                .toLowerCase(Locale.ROOT);
        //扩展名白名单校验，拦截脚本等危险文件
        if (!ALLOWED_EXTENSIONS.contains(extension)) {
            return Result.error("只允许上传 jpg、jpeg、png、gif 格式的图片");
        }
        //e710da3725db4f3d8fd796a329aabfa0
        String uuid = UUID.randomUUID().toString().replace("-", "");
        // e710da3725db4f3d8fd796a329aabfa0.png
        String newFilename = uuid + "." + extension;
        File dir = new File(uploadPath).getAbsoluteFile();
        //目录不存在时自动创建
        if (!dir.exists() && !dir.mkdirs()) {
            return Result.error("上传目录创建失败");
        }
        try {
            file.transferTo(new File(dir, newFilename));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        //把新的图片的名字返回给前台
        return Result.ok("上传成功", newFilename);
    }
}
