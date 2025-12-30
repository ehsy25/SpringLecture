package com.example.springstudy.tools.controller;


import com.example.springstudy.tools.objects.Product;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class GetController {


    /*가장 기초적인 api 엔드포인트 그냥 단순 글을 반환함*/
    @GetMapping("/string")
    public String hello(){
        return "hello world";
    }

    /*객체를 json으로 반환하기
    * 클래스를 만들고 getter와 setter를 포함해서 api에서 설정할 있게하고, getter로 값을 가져올 있게 하기*/
    @GetMapping("/json")
    public Product getProduct() {
        Product p = new Product();
        p.setId(1L);
        p.setName("M4 air");
        p.setPrice(171);
        return p;
    }

/*객체 배열들 반환하기, 당연히 Spring 내부에 있는 jackson 모듈이 json으로 반환해준다*/
    @GetMapping("/multiple")
    public List<Product> getProducts(){
        List<Product> ps = new ArrayList<>();

        Product p1 = new Product();
        Product p2 = new Product();


        p1.setId(1L);
        p1.setName("티셔츠");
        p1.setPrice(29000);

        p2.setId(2L);
        p2.setName("청바지");
        p2.setPrice(79000);

        ps.add(p1);
        ps.add(p2);

        return ps;
    }

    /*PathVariable 사용
    * PathVariable이란 이름 그대로 Path(URL주소)에 있는 값을 인자(Parameter)로 사용하겠다는 의미다
    * 아래 예시에서는 인자값으로 받은 숫자를 새로운 상품의 id값으로 사용한다*/
    @GetMapping("/products/{id}")
    public Product getProductById(@PathVariable Long id){
        Product product = new Product();
        product.setId(id);
        product.setName("Product " + id);
        product.setPrice(29000);
        return product;
    }

    /*query parameter 사용
    * query parameter란 데이테 베이스에서 정보를 불러올 때, path variable처럼 주소에서 주어진 값을 사용해
    * 필터링을 한다
    * 아래 예시에서는 키워드로 주어진 단어를 키워드로 이름값을 만들어서 불러온다*/
    @GetMapping ("/products/search")
    public List<Product> searchProducts(@RequestParam String keyword) {

        List<Product> results = new ArrayList<>();
        // Fake search results
        Product product = new Product();
        product.setId(1L);
        product.setName("Search result for: " + keyword);
        product.setPrice(29000);

        results.add(product);
        return results;
    }
}