package com.example.kefu.service;

import com.example.kefu.entity.KbDocument;
import java.util.List;

public interface KnowledgeToolService{
    List<KbDocument> searchKnowledge(String question);
}
