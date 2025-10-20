package org.example.simplewebapp.controller;

import org.example.simplewebapp.model.Product;
import org.example.simplewebapp.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
public class ProductController {

    @Autowired
    ProductService productService;

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts() {
        return new ResponseEntity<>(productService.getAllProducts(), HttpStatus.OK);
    }
    @PostMapping("/products")
    public ResponseEntity<Product> addProduct(@RequestPart Product product,
                                              @RequestPart MultipartFile imageFile) {


        try{
            System.out.println(product);
            Product product1=productService.addProducts(product,imageFile);
            return new ResponseEntity<>(product1,HttpStatus.CREATED);
        }
        catch(Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }


    }

    @GetMapping("/products/{id}")
    public ResponseEntity< Product> getProductById(@PathVariable int id) {

        Product product=productService.getById(id);

        if(product!=null){
            return new ResponseEntity<>( product, HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("/products/{id}/image")
    public ResponseEntity<byte[]> getProductImageById(@PathVariable int id) {
        Product product=productService.getById(id);
        byte[] imageData=product.getImageData();

        return  ResponseEntity.ok()
                .contentType(MediaType.valueOf(product.getImageType()))
                .body(imageData);
    }

    @PutMapping("/products/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable int id, @RequestPart Product product,@RequestPart MultipartFile  imageFile ) {

        Product product1=null;
        try {
            product1 = productService.updateProduct(id, product, imageFile);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }



        if(product1!=null){
            return new ResponseEntity<>(product1,HttpStatus.OK);
        }
        else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }


    }

    @DeleteMapping("products/{id}")
    public ResponseEntity<String> deleteProductById(@PathVariable int id) {
        Product product=productService.getById(id);
        if(product!=null){
            productService.deleteProduct(id);
            return new ResponseEntity<>("Deleted",HttpStatus.OK);
        }

        return new ResponseEntity<>("Not Deleted",HttpStatus.NOT_FOUND);
    }

    @GetMapping("/products/search")
    public ResponseEntity<List<Product>> searchProducts(@RequestParam String keyword) {

        List<Product> productsList=productService.searchProduct(keyword);

        return new ResponseEntity<>(productsList,HttpStatus.OK);
    }

}

