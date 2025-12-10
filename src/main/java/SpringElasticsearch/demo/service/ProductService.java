package SpringElasticsearch.demo.service;

import SpringElasticsearch.demo.entity.Product;
import SpringElasticsearch.demo.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepo ProductRepo;
    public Iterable<Product> getProducts(){
        return  ProductRepo.findAll();
    }

    public Product insertProduct(Product product){
        return  ProductRepo.save(product);
    }

    public Iterable<Product> updateProduct(Product product, int id){
        Product product1=ProductRepo.findById(id).get();
        product1.setPrice(product.getPrice());
        return  product1;
    }

    public void deleteProduct(int id){
        ProductRepo.deleteById(id);
    }
}
