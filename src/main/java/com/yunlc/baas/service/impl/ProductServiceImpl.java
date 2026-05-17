package com.yunlc.baas.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.yunlc.baas.dao.ProductMapper;
import com.yunlc.baas.model.Product;
import com.yunlc.baas.model.ProductSerialno;
import com.yunlc.baas.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductMapper mapper;

    @Override
    public Product selectProductByModel(int appId, String model) {
        return mapper.selectProductByModel(appId, model);
    }

    @Override
    public ProductSerialno selectProductSerialnoByNo(int productId, String serialno) {
        return mapper.selectProductSerialnoByNo(productId, serialno);
    }

    @Override
    public int updateProductSerialno(ProductSerialno serialno) {
        return mapper.updateProductSerialno(serialno);
    }
    
}
