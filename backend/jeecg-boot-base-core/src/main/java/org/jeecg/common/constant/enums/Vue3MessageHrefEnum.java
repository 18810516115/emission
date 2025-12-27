package org.jeecg.common.constant.enums;

import org.jeecg.common.system.annotation.EnumDict;
import org.jeecg.common.system.vo.DictModel;

import java.util.ArrayList;
import java.util.List;

/**
 * 消息跳转【vue3】
 * @Author taoYan
 * @Date 2022/8/19 20:41
 **/
@EnumDict("messageHref")
public enum Vue3MessageHrefEnum {

    /**
     * 流程催办
     */
    BPM("bpm", "/activiti/applyList"),
    
    /**
     * 系统消息通知
     */
    BPM_SYSTEM_MSG("bpm_msg_node", ""),
    
    /**
     * 流程抄送任务
     */
    BPM_VIEW("bpm_cc", "/activiti/doneManage"),

    /**
     * 节点通知
     */
    BPM_TASK("bpm_task", "/task/myHandleTaskInfo"),

    /**
     * 待办
     */
    BPM_TODO("bpm_todo", "/activiti/todoManage"),

    /**
     * 已办
     */
    BPM_DONE("bpm_done", "/task/myHandleTaskInfo"),

    /**
     *
     */
    BPM_QC_LIST("qc_list", "/bizQualityControl"),

    /**
     *
     */
    BPM_INBOUND("inbound_list", "/inbound"),

    /**
     *
     */
    BPM_DELIVER("deliver_list", "/bizDeliver"),

    /**
     *
     */
    BPM_RECEIVE("receive list", "/bizReceive"),

    /**
     * 邮件消息
     */
    EMAIL("email", "/eoa/email");
    
    String busType;
    
    String path;

    Vue3MessageHrefEnum(String busType, String path) {
        this.busType = busType;
        this.path = path;
    }

    public String getBusType() {
        return busType;
    }

    public String getPath() {
        return path;
    }

    /**
     * 获取字典数据
     * @return
     */
    public static List<DictModel> getDictList(){
        List<DictModel> list = new ArrayList<>();
        DictModel dictModel = null;
        for(Vue3MessageHrefEnum e: Vue3MessageHrefEnum.values()){
            dictModel = new DictModel();
            dictModel.setValue(e.getBusType());
            dictModel.setText(e.getPath());
            list.add(dictModel);
        }
        return list;
    }
    
}
