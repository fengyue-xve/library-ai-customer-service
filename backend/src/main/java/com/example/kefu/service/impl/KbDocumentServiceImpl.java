package com.example.kefu.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.kefu.dto.KbDocumentDTO;
import com.example.kefu.entity.KbDocument;
import com.example.kefu.mapper.KbDocumentMapper;
import com.example.kefu.service.KbDocumentService;
import com.example.kefu.vo.ResultVO;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class KbDocumentServiceImpl
        extends ServiceImpl<KbDocumentMapper, KbDocument>
        implements KbDocumentService {

    @Override
    public ResultVO<?> saveDocument(KbDocumentDTO dto){
        if(dto == null){
            return ResultVO.fail("文档信息不能为空");
        }
        if(dto.getTitle() == null||dto.getTitle().isBlank()){
            return ResultVO.fail("文档标题不能为空");
        }
        if (dto.getContent()==null||dto.getContent().isBlank()){
            return ResultVO.fail("文档内容不能为空");
        }

        KbDocument document = new KbDocument();
        document.setCategoryId(dto.getCategoryId()==null?0L:dto.getCategoryId());
        document.setTitle(dto.getTitle());
        document.setContent(dto.getContent());
        document.setKeywords(dto.getKeywords());
        document.setStatus(dto.getStatus()==null?1:dto.getStatus());
        document.setCreateTime(LocalDateTime.now());
        document.setUpdateTime(LocalDateTime.now());

        save(document);
        return ResultVO.success("新增成功",document);
    }

    @Override
    public ResultVO<?> updateDocument(Long id,KbDocumentDTO dto){
        if(id==null){
            return ResultVO.fail("文档ID不能为空");
        }

        KbDocument old = getById(id);
        if(old == null){
            return ResultVO.fail("文档不存在");
        }
        if (dto.getCategoryId() != null) {
            old.setCategoryId(dto.getCategoryId());
        }
        if (dto.getTitle() != null && !dto.getTitle().isBlank()) {
            old.setTitle(dto.getTitle());
        }
        if (dto.getContent() != null && !dto.getContent().isBlank()) {
            old.setContent(dto.getContent());
        }
        if (dto.getKeywords() != null) {
            old.setKeywords(dto.getKeywords());
        }
        if (dto.getStatus() != null) {
            old.setStatus(dto.getStatus());
        }

        old.setUpdateTime(LocalDateTime.now());
        updateById(old);

        return ResultVO.success("修改成功",old);
    }
}
