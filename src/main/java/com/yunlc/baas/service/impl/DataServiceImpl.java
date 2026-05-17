package com.yunlc.baas.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.yunlc.PageList;
import com.yunlc.baas.dao.DataMapper;
import com.yunlc.baas.model.Data;
import com.yunlc.baas.model.DataDownLog;
import com.yunlc.baas.service.DataService;

@Service
public class DataServiceImpl implements DataService {

    @Autowired
    private DataMapper mapper;

    @Override
    public PageList<Data> selectDataList(String cate, String keyword, int state, int pageNo, int pageSize) {
        PageList<Data> pglist = new PageList<>(pageNo, pageSize);
        pglist.setTotal(mapper.countDataList(cate, keyword));
        if (pglist.getTotal() > 0) {
            pglist.setList(mapper.selectDataList(cate, keyword, pglist.getOffset(), pageSize));
        }
        return pglist;
    }

    @Override
    public void insertData(Data data) {
        mapper.insertData(data);
    }

    @Override
    public Data selectDataByDataId(String dataId) {
        return mapper.selectDataByDataId(dataId);
    }

    @Override
    public void insertDataDownLog(DataDownLog downLog) {
        mapper.insertDataDownLog(downLog);
    }

}
