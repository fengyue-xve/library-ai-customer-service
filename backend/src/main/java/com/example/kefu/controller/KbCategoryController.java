package com.example.kefu.controller;

import com.example.kefu.entity.KbCategory;
import com.example.kefu.service.KbCategoryService;
import com.example.kefu.vo.ResultVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/kb/category")
public class KbCategoryController {
    @Autowired
    private KbCategoryService categoryService;

    @PostMapping
    public ResultVO<?> add(@RequestBody KbCategory category){
        categoryService.save(category);
        return ResultVO.success("新增成功",null);
    }

    @GetMapping("/list")
    public ResultVO<?> list(){
        return ResultVO.success(categoryService.list());
    }

    @PutMapping("/{id}")
    public ResultVO<?> update(@PathVariable Long id,
                              @RequestBody KbCategory category){
        category.setId(id);
        categoryService.updateById(category);
        return ResultVO.success("修改成功",null);
    }

    @DeleteMapping("/{id}")
    public ResultVO<?> delete(@PathVariable Long id){
        categoryService.removeById(id);
        return ResultVO.success("删除成功",null);
    }
}
