package org.jeecg.modules.wmhb.service.impl;

import org.apache.commons.lang.StringUtils;
import org.apache.shiro.SecurityUtils;
import org.jeecg.common.system.api.ISysBaseAPI;
import org.jeecg.common.system.vo.LoginUser;
import org.jeecg.modules.wmhb.DTO.req.QuestionSubmitReqDTO;
import org.jeecg.modules.wmhb.constant.QaConstant;
import org.jeecg.modules.wmhb.entity.WmQuestion;
import org.jeecg.modules.wmhb.mapper.WmQuestionMapper;
import org.jeecg.modules.wmhb.service.IWmQuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

/**
 * @Description: 问题
 * @Author: jeecg-boot
 * @Date:   2025-11-05
 * @Version: V1.0
 */
@Service
public class WmQuestionServiceImpl extends ServiceImpl<WmQuestionMapper, WmQuestion> implements IWmQuestionService {
    @Autowired
    private ISysBaseAPI sysBaseAPI;

    @Override
    public void release(QuestionSubmitReqDTO questionSubmitReqDTO){
        if(!isAdminOrCreater(questionSubmitReqDTO.getId()).isEmpty()){
            questionSubmitReqDTO.setStatus(QaConstant.QA_STATUS_CONFIRMED);
            baseMapper.updateStatus(questionSubmitReqDTO);
        }
        else{
            throw new RuntimeException("只能发布自己创建的问题");
        }
    };

    //是否管理员或创建者
    private String isAdminOrCreater(String id){
        WmQuestion wmQuestion = baseMapper.selectById(id);
        LoginUser sysUser = (LoginUser) SecurityUtils.getSubject().getPrincipal();
        Set<String> roles = sysBaseAPI.getUserRoleSetById(sysUser.getId());
        if(!roles.isEmpty() && roles.contains(QaConstant.QA_OPERATE_ADMIN)){
            return QaConstant.QA_OPERATE_ADMIN;
        }
        else if(wmQuestion.getCreateBy().equals(sysUser.getUsername())){
            return QaConstant.QA_OPERATE_CREATER;
        }
        else{
            return "";
        }
    }

    @Override
    public void unRelease(QuestionSubmitReqDTO questionSubmitReqDTO){
        if(!isAdminOrCreater(questionSubmitReqDTO.getId()).isEmpty()){
            questionSubmitReqDTO.setStatus(QaConstant.QA_STATUS_PREPARE);
            baseMapper.updateStatus(questionSubmitReqDTO);
        }
        else{
            throw new RuntimeException("只能撤回自己创建的问题");
        }
    };

    @Override
    public void insertRow(WmQuestion wmQuestion){
        String title = getTitleWhenHasFile(wmQuestion);
        if(!StringUtils.isEmpty(title)){
            wmQuestion.setTitle(title);
        }
        baseMapper.insert(wmQuestion);
    };

    //如果有上传文件，且标题为空，则设置标题为文件路径
    private String getTitleWhenHasFile(WmQuestion wmQuestion){
        String originalFileName = "";
        if(!StringUtils.isEmpty(wmQuestion.getFile()) && StringUtils.isEmpty(wmQuestion.getTitle())){
            List<String> temp1List = Arrays.asList(wmQuestion.getFile().split("/"));
            String fileName = temp1List.get(temp1List.size()-1);
            List<String> temp2List = Arrays.asList(fileName.split("_"));
            int index = 0;
            for(String str: temp2List){
                if(index != temp2List.size() - 1) {
                    originalFileName += str;
                }
                else{
                    List<String> temp3List = Arrays.asList(str.split("\\."));
                    originalFileName += "." + temp3List.get(temp3List.size() - 1);
                }
                index++;
            }
        }

        return originalFileName;
    }

    @Override
    public void updateByKey(WmQuestion wmQuestion){
        //如果有上传文件，且标题为空，则设置标题为文件路径
        String title = getTitleWhenHasFile(wmQuestion);
        if(!StringUtils.isEmpty(title)){
            wmQuestion.setTitle(title);
        }

        if(isAdminOrCreater(wmQuestion.getId()).equals(QaConstant.QA_OPERATE_ADMIN)){
            baseMapper.updateById(wmQuestion);
        }
        else if(isAdminOrCreater(wmQuestion.getId()).equals(QaConstant.QA_OPERATE_CREATER)){
            WmQuestion wmQuestionExist = baseMapper.selectById(wmQuestion.getId());
            if(wmQuestionExist.getStatus().equals(QaConstant.QA_STATUS_PREPARE)) {
                baseMapper.updateById(wmQuestion);
            }
            else{
                throw new RuntimeException("当前状态不可编辑");
            }
        }
        else{
            throw new RuntimeException("只能编辑自己创建的问题");
        }
    };

    @Override
    public void deleteByKey(String id){
        if(isAdminOrCreater(id).equals(QaConstant.QA_OPERATE_ADMIN)){
            baseMapper.deleteById(id);
        }
        else if(isAdminOrCreater(id).equals(QaConstant.QA_OPERATE_CREATER)){
            WmQuestion wmQuestionExist = baseMapper.selectById(id);
            if(wmQuestionExist.getStatus().equals(QaConstant.QA_STATUS_PREPARE)) {
                baseMapper.deleteById(id);
            }
            else{
                throw new RuntimeException("当前状态不可删除");
            }
        }
        else{
            throw new RuntimeException("只能删除自己创建的问题");
        }
    };

    @Override
    @Transactional
    public void deleteByKeys(List<String> idList){
        for(String id: idList){
            if(isAdminOrCreater(id).equals(QaConstant.QA_OPERATE_ADMIN)){
                baseMapper.deleteById(id);
            }
            else if(isAdminOrCreater(id).equals(QaConstant.QA_OPERATE_CREATER)){
                WmQuestion wmQuestionExist = baseMapper.selectById(id);
                if(wmQuestionExist.getStatus().equals(QaConstant.QA_STATUS_PREPARE)) {
                    baseMapper.deleteById(id);
                }
                else{
                    throw new RuntimeException("当前状态不可删除");
                }
            }
            else{
                throw new RuntimeException("只能删除自己创建的问题");
            }
        }
    };
}
