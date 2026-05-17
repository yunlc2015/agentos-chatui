package com.yunlc.baas.dao;

import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import com.yunlc.baas.model.Product;
import com.yunlc.baas.model.ProductSerialno;

@Repository
public interface ProductMapper {

    Product selectProductByModel(
        @Param("appId")int appId,
        @Param("model")String model);

    ProductSerialno selectProductSerialnoByNo(
        @Param("productId")int productId, 
        @Param("serialno")String serialno);

    int updateProductSerialno(ProductSerialno serialno);

}