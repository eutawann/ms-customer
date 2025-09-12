package br.com.eutawan.ms_customer.client.dto;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ms-product", url = "${feign.product.url}")
public interface ProductClient {

    @GetMapping("/{id}")
    ProductDTO getProductById(
            @PathVariable Long id);
}
