package com.itheima.controller;

import com.itheima.pojo.Dept;
import com.itheima.pojo.Result;
import com.itheima.service.DeptService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.aop.scope.ScopedProxyUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RequestMapping("/depts")
@RestController
public class DeptController {

@Autowired
    private DeptService deptService;
@GetMapping
//    @RequestMapping(value = "/depts",method= RequestMethod.GET)
    public Result list(){
        System.out.println("查询全部的部门数据");
        List <Dept> deptList=deptService.findAll();
        return Result.success(deptList);
    }

    //删除部门
//    @DeleteMapping("/depts")
//    public Result delete(HttpServletRequest request){
//        String idStr = request.getParameter("id");
//         int id=Integer.parseInt(idStr);
//        System.out.println("根据ID删除部门数据： "+id);
//        return Result.success();
@DeleteMapping
    public Result delete(Integer id){
    System.out.println("根据ID删除部门"+id);
    deptService.deleteById(id);
    return Result.success();
    }

@PostMapping
    public Result add(@RequestBody Dept dept){
    System.out.println("添加部门："+dept);
    deptService.add(dept);
    return Result.success();
}
@GetMapping("/{id}")
public Result getInfo(@PathVariable("id")Integer depthId){
    System.out.println("查询部门ID："+depthId);
    Dept dept=deptService.getById(depthId);
    return Result.success(dept);
}

//修改部门
    @PutMapping
    public Result update(@RequestBody Dept dept){
        System.out.println("修改部门"+dept);
        deptService.update(dept);
        return Result.success();

    }
}


