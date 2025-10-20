package org.example.simplewebapp.service;

import org.example.simplewebapp.model.Product;
import org.example.simplewebapp.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


@Service
public class ProductService {

    @Autowired
    ProductRepo productRepo;


    public Product addProducts(Product product, MultipartFile productImage) throws Exception{
        product.setImageName(productImage.getOriginalFilename());
        product.setImageType(productImage.getContentType());
        product.setImageData(productImage.getBytes());

       return productRepo.save(product);
    }


    public List<Product> getAllProducts() {
       return  productRepo.findAll();
    }

    public Product getById(int id) {
        return productRepo.findById(id).orElse(null);
    }

    public Product updateProduct(int id, Product product, MultipartFile imageFile) throws Exception{

        if(productRepo.findById(id).isPresent()) {
            product.setImageData(imageFile.getBytes());
            product.setImageName(imageFile.getOriginalFilename());
            product.setImageType(imageFile.getContentType());

        }
        return  productRepo.save(product);

    }

    public void deleteProduct(int id) {
            productRepo.deleteById(id);
    }

    public List<Product> searchProduct(String keyword) {
        List<Product> products=productRepo.searchProduct(keyword);

        return products;

    }
}
