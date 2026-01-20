package org.jeecg.modules.wmhb.service;

import com.alibaba.fastjson.JSONObject;

public interface IEmissionService {
    /**
     * 折算数据
     * @param param
     * @param start_time
     * @param end_time
     * @param interval
     * @return
     */
    public JSONObject trend(String param, String start_time, String end_time, String interval);

    /**
     * 均值数据
     * @param period
     * @return
     */
    public JSONObject average(String period);
}
