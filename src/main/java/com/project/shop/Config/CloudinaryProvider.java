package com.project.shop.Config;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class ConfigProvider {
    private final Cloudinary cloudinary;
    public Map upload(MultipartFile file) throws IOException {
        // "folder", "shop_products" -> Tùy chọn: gom ảnh vào thư mục shop_products trên cloud cho gọn
        return cloudinary.uploader().upload(file.getBytes(),
                ObjectUtils.asMap(
                        "resource_type", "auto",
                        "folder", "shop_products"
                ));
    }
    public void delete(String publicId) throws IOException {
        if (publicId != null) {
            cloudinary.uploader().destroy(publicId, ObjectUtils.emptyMap());
        }
    }
}
