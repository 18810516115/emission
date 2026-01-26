package org.jeecg.modules.wmhb.service;

import com.alibaba.fastjson.JSONObject;

public interface IEmissionService {
    /**
     * 折算数据
     * @param startTime
     * @param endTime
     * @param interval
     * @return
     */
    public JSONObject trend(String startTime, String endTime, String interval);

    /**
     * 均值数据
     * @param period
     * @return
     */
    public JSONObject average(String period);
}
