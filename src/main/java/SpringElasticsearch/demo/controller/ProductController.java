package SpringElasticsearch.demo.controller;

import SpringElasticsearch.demo.entity.Product;
import SpringElasticsearch.demo.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/apis")
public class ProductController {
    @Autowired
    private ProductService productService;
    @GetMapping("/findAll")
    Iterable<Product> findAll(){
      return   productService.getProducts();
    }
}
