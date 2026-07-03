package com.example.kefu.utils;

import com.example.kefu.entity.AiMessage;
import com.example.kefu.entity.KbDocument;

import java.util.List;

public class PromptBuilder {

    public  static String buildLibraryCustomerServicePrompt(String question,
                                                            List<AiMessage> history,
                                                            List<KbDocument> docs){
        StringBuilder sb = new StringBuilder();

        sb.append("你是图书馆智能客服助手，请根据用户问题提供准确、简洁的中文回答。\n");
        sb.append("你主要负责回答图书馆借阅规则、办证挂失、图书预约、逾期罚款、开放时间、馆藏检索和系统使用等问题。\n");
        sb.append("如果知识库中有相关内容，请优先依据知识库回答；如果知识库信息不足，请说明无法确认，并建议用户联系图书馆工作人员。\n");

        if(docs != null && !docs.isEmpty()){
            sb.append("\n【知识库内容】\n");
            for (int i = 0; i< docs.size();i++){
                KbDocument doc = docs.get(i);
                sb.append(i+1).append(". 标题：").append(nullToEmpty(doc.getTitle())).append("\n");
                sb.append("  关键词：").append(nullToEmpty(doc.getKeywords())).append("\n");
                sb.append("  内容：").append(truncate(nullToEmpty(doc.getContent()),300)).append("\n");
            }
        }

        if(history != null&& !history.isEmpty()){
            sb.append("\n【历史对话】\n");
            for(AiMessage msg : history){
                sb.append(nullToEmpty(msg.getRole()))
                        .append("：")
                        .append(nullToEmpty(msg.getContent()))
                        .append("\n");
            }
        }

        sb.append("\n【当前用户问题】\n");
        sb.append(question).append("\n");

        sb.append("\n请直接给出最终回答，不要编造知识库中的具体规则。");

        return sb.toString();
    }

    private static  String truncate(String text,int maxLen){
        return text.length() <= maxLen ? text : text.substring(0,maxLen) + "...";
    }

    private static String nullToEmpty(String s){
        return s == null ? "" : s;
    }
}
