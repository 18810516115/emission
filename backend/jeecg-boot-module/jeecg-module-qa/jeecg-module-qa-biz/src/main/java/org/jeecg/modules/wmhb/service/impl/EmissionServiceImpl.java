package org.jeecg.modules.wmhb.service.impl;

import com.alibaba.fastjson.JSONObject;
import org.jeecg.modules.wmhb.service.IEmissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class EmissionServiceImpl implements IEmissionService {
    @Autowired
    private RestTemplate restTemplate;

    @Value("${my.emission.url}")
    private String apiUrl;

    @Override
    public JSONObject trend(String param, String start_time, String end_time, String interval){
        String url = apiUrl + "/dashboard/emission_trend_by_param";
        JSONObject jsonData = restTemplate.getForObject(url, JSONObject.class);
        return jsonData;
    };

    @Override
    public JSONObject average(String period){
        String url = apiUrl + "/dashboard2/get_average";
        JSONObject jsonData = restTemplate.getForObject(url, JSONObject.class);
        return jsonData;
    };
}
