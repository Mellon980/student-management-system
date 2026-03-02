package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.mapper.EmpMapper;
import com.itheima.pojo.Emp;
import com.itheima.pojo.EmpQueryParam;
import com.itheima.pojo.PageResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class EmpServiceImpl implements EmpService{

@Autowired
    private EmpMapper empMapper;
    @Override
//    public PageResult<Emp> page(Integer page, Integer pageSize) {
//        //1.调用mapper接口查询总记录数
//        long total= empMapper.count();
//        //2.调用mapper接口查询结果列表
//        Integer start=(page-1)*pageSize;
//        List<Emp> rows = empMapper.list(start, pageSize);
//        //3.封装结果pageResult
//        return new PageResult<Emp>(total,rows);
//    }

    public PageResult<Emp> page(EmpQueryParam empQueryParam) {
        //设置分页参数（PageHelper）
        PageHelper.startPage(empQueryParam.getPage(),empQueryParam.getPageSize());
        //执行查询
        List<Emp> emplist = EmpMapper.list(empQueryParam);
        //解析查询结果并封装
        Page<Emp> p= (Page<Emp>)emplist;
        return new PageResult<Emp>(p.getTotal(),p.getResult());

    }

}
