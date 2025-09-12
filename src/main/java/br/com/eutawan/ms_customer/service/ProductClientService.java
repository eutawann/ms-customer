package br.com.eutawan.ms_customer.service;

import br.com.eutawan.ms_customer.client.dto.ProductClient;
import br.com.eutawan.ms_customer.client.dto.ProductDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductClientService {

    private final ProductClient productClient;

    public ProductDTO getProductById(Long id) {

        return productClient.getProductById(id);
    }

}
