package com.example.demo.controller;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.model.Product;
import com.example.demo.service.ProductService;

import java.util.Optional;

@RestController
public class ApiController {
    private final ProductService productService;
    @Autowired
    public ApiController(ProductService productService) {
        this.productService = productService;
    }
    @GetMapping("/api/message")
    public List<Product> getMessage() {
        System.out.println("こんにちは、世界！");
        List<Product> listProducts = productService.getAllProducts();
        System.out.println("こんにちは、世界！");
        //model.addAttribute("listProducts", listProducts);
        return listProducts;
    }
    @GetMapping("/api/setgetdata")
    public String setgetData() {
        // Productクラスのインスタンスを生成
        Product product = new Product();

        // セッターを使って値を設定
        product.setName("サンプル商品");
        product.setDescription("これはテスト用の商品です。");
        product.setPrice(1000.0);

        // ゲッターを使って値を取得
        String name = product.getName();
        String description = product.getDescription();
        Double price = product.getPrice();

        // 商品情報を出力
        System.out.println("商品名: " + name);
        System.out.println("説明: " + description);
        System.out.println("価格: " + price);

        productService.saveProduct(product);
        return "getsetData";
    }
    @GetMapping("/api/delete/{id}")
    public String deleteData(@PathVariable(value = "id") long id) {
        this.productService.deleteProduct(id);
        return "delete";
    }
    @GetMapping("/api/DataUpdate/{id}")
    public String showFormForUpdate(@PathVariable(value = "id") long id, Model model) {
        // 商品情報を取得
        Optional<Product> optionalProduct = productService.getProductById(id);
        if (!optionalProduct.isPresent()) {
            // 商品が見つからない場合の処理
            return "error"; // エラーページにリダイレクト
        }
        Product product = optionalProduct.get();

        // 商品情報を更新
        product.setName("サンプル商品更新");
        product.setDescription("これはテスト用の商品です。更新");
        product.setPrice(3000.0);

        // 更新した商品を保存
        productService.saveProduct(product);

        // 更新完了ページやリダイレクト
        return "updateSuccess"; // 例：更新成功のビュー名
    }
}
