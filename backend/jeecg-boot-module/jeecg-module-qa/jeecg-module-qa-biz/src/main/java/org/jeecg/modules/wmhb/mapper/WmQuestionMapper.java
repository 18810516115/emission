package org.jeecg.modules.wmhb.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;
import org.jeecg.modules.wmhb.DTO.req.QuestionSubmitReqDTO;
import org.jeecg.modules.wmhb.entity.WmQuestion;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * @Description: 问题
 * @Author: jeecg-boot
 * @Date:   2025-11-05
 * @Version: V1.0
 */
public interface WmQuestionMapper extends BaseMapper<WmQuestion> {
    /**
     * 更新状态
     * @param questionSubmitReqDTO
     */
    public void updateStatus(@Param("questionSubmitReqDTO") QuestionSubmitReqDTO questionSubmitReqDTO);

}
