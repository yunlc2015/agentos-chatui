package com.yunlc.baas.service;

import com.yunlc.baas.model.Product;
import com.yunlc.baas.model.ProductSerialno;

public interface ProductService {
    
    Product selectProductByModel(int appId, String model);

    ProductSerialno selectProductSerialnoByNo(int productId, String serialno);

    int updateProductSerialno(ProductSerialno prodSerialno);

    
}
