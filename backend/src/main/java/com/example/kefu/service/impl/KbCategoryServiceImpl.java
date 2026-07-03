package com.example.kefu.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.kefu.entity.KbCategory;
import com.example.kefu.mapper.KbCategoryMapper;
import com.example.kefu.service.KbCategoryService;
import org.springframework.stereotype.Service;

@Service
public class KbCategoryServiceImpl
        extends ServiceImpl<KbCategoryMapper, KbCategory>
        implements KbCategoryService{

}
