package com.example.kefu.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.kefu.entity.AiCallLog;
import com.example.kefu.mapper.AiCallLogMapper;
import com.example.kefu.service.AiCallLogService;
import org.springframework.stereotype.Service;

@Service
public class AiCallLogServiceImpl
        extends ServiceImpl<AiCallLogMapper, AiCallLog>
        implements AiCallLogService {

}
