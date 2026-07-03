package com.example.kefu.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.kefu.dto.KbDocumentDTO;
import com.example.kefu.entity.KbDocument;
import com.example.kefu.vo.ResultVO;

public interface KbDocumentService extends IService<KbDocument> {

    ResultVO<?> saveDocument(KbDocumentDTO dto);

    ResultVO<?> updateDocument(Long id,KbDocumentDTO dto);

}
