package org.jeecg.modules.wmhb.service.impl;

import cn.hutool.core.lang.Console;
import org.apache.commons.lang.StringUtils;
import org.jeecg.modules.wmhb.DTO.EmissionProperties;
import org.jeecg.modules.wmhb.entity.Historian;
import org.jeecg.modules.wmhb.repository.HistorianRepository;
import org.jeecg.modules.wmhb.repository.TagsFirstRepository;
import org.jeecg.modules.wmhb.repository.TagsSecondRepository;
import org.jeecg.modules.wmhb.service.IHistorianService;
import org.jeecg.modules.wmhb.utils.MyDateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class HistorianServiceImpl implements IHistorianService {
    @Autowired
    private HistorianRepository historianRepository;
    @Autowired
    private TagsFirstRepository tagsFirstRepository;
    @Autowired
    private TagsSecondRepository tagsSecondRepository;
    @Autowired
    private EmissionProperties emissionProperties;

    @Override
    public Page<Historian> getByPage(Historian historian, int pageNo, int pageSize) {
        Pageable pageable = PageRequest.of(pageNo-1, pageSize, Sort.by(Sort.Direction.DESC, "datetime"));
        return historianRepository.findAll(pageable);
    }

    @Override
    public Page<Historian> findPageByTagNameAndDatetimeBetween(Historian historian, int pageNo, int pageSize) {
        Page<Historian> historianPage = null;
        Pageable pageable = PageRequest.of(pageNo-1, pageSize, Sort.by(Sort.Direction.DESC, "datetime"));
        Date startTime = null;
        Date endTime = null;
        if(historian.getTagName() == null && historian.getDatetime() == null){
            historianPage = historianRepository.findAll(pageable);
        }
        else if(historian.getTagName() == null && historian.getDatetime() != null){
            startTime = MyDateUtils.getStartOfDay(historian.getDatetime());
            endTime = MyDateUtils.getEndOfDay(historian.getDatetime());
            historianPage = historianRepository.findByDatetimeBetween(startTime, endTime, pageable);
        }
        else if(historian.getTagName() != null && historian.getDatetime() == null){
            historianPage = historianRepository.findByTagName(historian.getTagName(), pageable);
        }
        else{
            startTime = MyDateUtils.getStartOfDay(historian.getDatetime());
            endTime = MyDateUtils.getEndOfDay(historian.getDatetime());
            // 使用自定义方法
            historianPage = historianRepository.findByTagNameAndDatetimeBetween(historian.getTagName(), startTime, endTime, pageable);
        }

        for(Historian historianItem: historianPage.getContent()){
//            if(historianItem.getDevname().equals("1")){
//                List<TagsFirst> tagsFirstList = tagsFirstRepository.findByValue(historianItem.getTagName());
//                if(!tagsFirstList.isEmpty()) {
//                    historianItem.setCnName(tagsFirstList.get(0).getName());
//                    historianItem.setGroupName(tagsFirstList.get(0).getGroupname());
//                }
//            }
//            else if(historianItem.getDevname().equals("2")){
//                List<TagsSecond> tagsSecondList = tagsSecondRepository.findByValue(historianItem.getTagName());
//                if(!tagsSecondList.isEmpty()) {
//                    historianItem.setCnName(tagsSecondList.get(0).getName());
//                    historianItem.setGroupName(tagsSecondList.get(0).getGroupname());
//                }
//            }

            Map<String, String> tags = emissionProperties.getTags();
            if(!StringUtils.isEmpty(historianItem.getTagName())) {
                for(Map.Entry<String, String> entry: tags.entrySet()){
                    //配置文件中两个点读取后变成了一个点
                    String tag = historianItem.getTagName().replace("..", ".");
                    if(entry.getKey().equals(tag)){
                        historianItem.setCnName(entry.getValue());
                        //保留两位有效数字
                        BigDecimal bd = new BigDecimal(historianItem.getValue()).setScale(2, RoundingMode.HALF_UP);
                        Double newValue = bd.doubleValue();
                        historianItem.setValue(newValue);
                    }
                }
            }
        }

        return historianPage;
    }

    @Override
    public Historian add(Historian historian) {
        return historianRepository.save(historian);
    }

    @Override
    public List<Historian> findByTagName(String tagName) {
        return historianRepository.findByTagName(tagName);
    }

    @Override
    public Page<Historian> findByTagNameWithPage(String tagName, Integer pageNo, Integer pageSize) {
        Pageable pageable = PageRequest.of(pageNo-1, pageSize, Sort.by(Sort.Direction.DESC, "datetime"));
        return historianRepository.findByTagName(tagName, pageable);
    }

    @Override
    public List<Historian> getByTagNameIn(List<String> tagNames) {
        return historianRepository.findByTagNameIn(tagNames);
    }

    @Override
    public Page<Historian> getByTagNameInWithPage(List<String> tagNames, Integer pageNo, Integer pageSize) {
        Pageable pageable = PageRequest.of(pageNo-1, pageSize, Sort.by(Sort.Direction.DESC, "datetime"));
        return historianRepository.findByTagNameIn(tagNames, pageable);
    }

    @Override
    public List<Historian> findByTagNameInAndValueGreaterThan() {
        List<String> tagNames = Arrays.asList("tagname1", "tagname2");
        Double valueThreshold = 100.0;
        return historianRepository.findByTagNameInAndValueGreaterThan(tagNames, valueThreshold);
    }

    @Override
    public Page<Historian> findByTagNameInAndValueGreaterThan(Integer pageNo, Integer pageSize) {
        List<String> tagNames = Arrays.asList("tagname1", "tagname2");
        Double valueThreshold = 100.0;
        Pageable pageable = PageRequest.of(pageNo-1, pageSize);
        return historianRepository.findByTagNameInAndValueGreaterThan(tagNames, valueThreshold, pageable);
    }

    @Override
    public Historian updateById(Historian historianNew) {
        Historian historian = historianRepository.findById(historianNew.getId()).orElseThrow(() -> new RuntimeException("数据不存在"));
        historian.setTagName(historianNew.getTagName());
        historian.setValue(historianNew.getValue());
        historian.setDevname(historianNew.getDevname());
        return historianRepository.save(historian);
    }

    @Override
    public void deleteById(String id) {
        historianRepository.deleteById(id);
    }

    @Override
    public List<Historian> getAll() {
        return historianRepository.findAll();
    }

    @Override
    public List<Historian> findByTagNameAndDatetimeBetween(String tagName, Date startTime, Date endTime) {
        // 使用自定义方法
        return historianRepository.findByTagNameAndDatetimeBetween(tagName, startTime, endTime);
    }

    @Override
    public List<Historian> findLatestByTagName(String devname) {
        return historianRepository.findLatestByTagNameWithCondition(devname);
    }

    @Override
    public List<Historian> findByDatetimeBefore(Date date){
        // 设置 limit = 5000
        Pageable pageable = PageRequest.of(0, 5000);
        return historianRepository.findByDatetimeBefore(date, pageable);
    };
}
