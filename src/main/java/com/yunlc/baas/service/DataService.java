package com.yunlc.baas.service;

import com.yunlc.PageList;
import com.yunlc.baas.model.Data;
import com.yunlc.baas.model.DataDownLog;

public interface DataService {

    PageList<Data> selectDataList(
            String cate, String keyword, int state, int pageNo, int pageSize);

    void insertData(Data data);

    Data selectDataByDataId(String dataId);

    void insertDataDownLog(DataDownLog downLog);
}
