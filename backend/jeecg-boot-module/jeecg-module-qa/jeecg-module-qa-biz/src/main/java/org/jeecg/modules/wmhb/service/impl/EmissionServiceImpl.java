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
    public JSONObject trend(String startTime, String endTime, String interval){
        String url = apiUrl + "/dashboard/emission_trend_by_param?start_time=" + startTime + "&end_time=" + endTime + "&interval=" + interval;
        JSONObject jsonData = restTemplate.getForObject(url, JSONObject.class);
        return jsonData;
    };

    @Override
    public JSONObject average(String period){
        String url = apiUrl + "/dashboard/emission_average?period=" + period;
        JSONObject jsonData = restTemplate.getForObject(url, JSONObject.class);
        return jsonData;
    };
}
