package org.jeecg.modules.wmhb.service;

import org.jeecg.modules.wmhb.DTO.req.QuestionSubmitReqDTO;
import org.jeecg.modules.wmhb.entity.WmQuestion;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * @Description: 问题
 * @Author: jeecg-boot
 * @Date:   2025-11-05
 * @Version: V1.0
 */
public interface IWmQuestionService extends IService<WmQuestion> {
    /**
     * 问答提交
     * @param questionSubmitReqDTO
     */
    void release(QuestionSubmitReqDTO questionSubmitReqDTO);

    /**
     * 问答撤回
     * @param questionSubmitReqDTO
     */
    void unRelease(QuestionSubmitReqDTO questionSubmitReqDTO);

    /**
     * 新增
     * @param wmQuestion
     */
    void insertRow(WmQuestion wmQuestion);

    /**
     * 编辑
     * @param wmQuestion
     */
    void updateByKey(WmQuestion wmQuestion);

    /**
     * 删除
     * @param id
     */
    void deleteByKey(String id);

    /**
     * 批量删除
     * @param idList
     */
    void deleteByKeys(List<String> idList);
}
