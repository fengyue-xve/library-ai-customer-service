package com.example.kefu.controller;


import com.example.kefu.dto.KbDocumentDTO;
import com.example.kefu.service.KbDocumentService;
import com.example.kefu.vo.ResultVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/kb/document")
public class KbDocumentController {

    @Autowired
    private KbDocumentService documentService;

    @PostMapping
    public ResultVO<?> add(@RequestBody KbDocumentDTO dto) {
        return documentService.saveDocument(dto);
    }

    @GetMapping("/list")
    public ResultVO<?> list() {
        return ResultVO.success(documentService.list());
    }

    @GetMapping("/{id}")
    public ResultVO<?> detail(@PathVariable Long id) {
        return ResultVO.success(documentService.getById(id));
    }

    @PutMapping("/{id}")
    public ResultVO<?> update(@PathVariable Long id, @RequestBody KbDocumentDTO dto) {
        return documentService.updateDocument(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResultVO<?> delete(@PathVariable Long id) {
        documentService.removeById(id);
        return ResultVO.success("删除成功", null);
    }
}