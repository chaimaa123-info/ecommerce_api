package com.myFullstack;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.data.domain.PageImpl;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import com.myFullstack.ecommerce_api.controller.ProductController;
import com.myFullstack.ecommerce_api.dto.response.ProductResponse;
import com.myFullstack.ecommerce_api.service.ProductService;

import java.util.List;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
@WebMvcTest(ProductController.class)

class ProductControllerTest {
        
@Autowired
private MockMvc mockMvc;

@MockitoBean
private ProductService productService;

@Test
@WithMockUser
void getAllProducts_ShouldReturn200() throws Exception {
    ProductResponse product = new ProductResponse(1L, "Laptop", "A laptop", 999.0, 10, "Electronics", null);
    when(productService.getAllProducts(any(), any(), anyInt(), anyInt(), anyString()))
            .thenReturn(new PageImpl<>(List.of(product)));

    mockMvc.perform(get("/api/products"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.content[0].name").value("Laptop"))
            .andExpect(jsonPath("$.content[0].price").value(999.0));
}

@Test
@WithMockUser
void getProductById_ShouldReturn200() throws Exception {
    ProductResponse product = new ProductResponse(1L, "Laptop", "A laptop", 999.0, 10, "Electronics", null);
    when(productService.getById(1L)).thenReturn(product);

    mockMvc.perform(get("/api/products/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(1))
            .andExpect(jsonPath("$.name").value("Laptop"));
}
}