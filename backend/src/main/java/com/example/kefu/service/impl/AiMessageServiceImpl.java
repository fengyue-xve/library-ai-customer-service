package com.example.kefu.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.kefu.entity.AiMessage;
import com.example.kefu.mapper.AiMessageMapper;
import com.example.kefu.service.AiMessageService;
import org.springframework.stereotype.Service;

@Service
public class AiMessageServiceImpl
        extends ServiceImpl<AiMessageMapper, AiMessage>
        implements AiMessageService {
}
