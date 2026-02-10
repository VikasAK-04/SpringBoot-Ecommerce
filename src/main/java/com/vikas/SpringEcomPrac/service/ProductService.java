package com.vikas.SpringEcomPrac.service;


import com.vikas.SpringEcomPrac.model.Product;
import com.vikas.SpringEcomPrac.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ProductService
{
    @Autowired
    private ProductRepo productRepo;

    public  Product getProductById(int id)
    {
      return productRepo.findById(id).orElse(null);
    }

    public List<Product> getAllProducts()
    {
        return productRepo.findAll();
    }

    public Product addOrUpdateProduct(Product product, MultipartFile imageFile) throws IOException {
        product.setImageName(imageFile.getOriginalFilename());
        product.setImageType(imageFile.getContentType());
        product.setImageData(imageFile.getBytes());
        return productRepo.save(product);
    }

    public void deleteProductById(int id)
    {
        productRepo.deleteById(id);
    }

    public List<Product> search(String keyword)
    {
       return productRepo.searchProducts(keyword);
    }
}
