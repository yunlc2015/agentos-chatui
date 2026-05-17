package com.yunlc.baas.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.yunlc.baas.model.Data;
import com.yunlc.baas.model.DataDownLog;

public interface DataMapper {

     void insertDataDownLog(DataDownLog downLog);

    int countDataList(
            @Param("category") String cate,
            @Param("keyword") String keyword);

    List<Data> selectDataList(
            @Param("category") String cate,
            @Param("keyword") String keyword,
            @Param("offset") int offset,
            @Param("limit") int limit);

    void insertData(Data data);

    Data selectDataByDataId(String dataId);

}
