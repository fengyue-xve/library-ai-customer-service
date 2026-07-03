package com.example.kefu.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.kefu.entity.AiConversation;
import com.example.kefu.mapper.AiConversationMapper;
import com.example.kefu.service.AiConversationService;
import org.springframework.stereotype.Service;

@Service
public class AiConversationServiceImpl
        extends ServiceImpl<AiConversationMapper, AiConversation>
        implements AiConversationService {
}
