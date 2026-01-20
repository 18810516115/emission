package org.jeecg.modules.wmhb.service.impl;

import org.apache.commons.lang.StringUtils;
import org.jeecg.modules.wmhb.DTO.EmissionProperties;
import org.jeecg.modules.wmhb.DTO.res.FactoryGroupResDTO;
import org.jeecg.modules.wmhb.entity.Historian;
import org.jeecg.modules.wmhb.entity.TagsSecond;
import org.jeecg.modules.wmhb.repository.HistorianRepository;
import org.jeecg.modules.wmhb.repository.TagsFirstRepository;
import org.jeecg.modules.wmhb.repository.TagsSecondRepository;
import org.jeecg.modules.wmhb.service.IHistorianService;
import org.jeecg.modules.wmhb.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.jeecg.modules.wmhb.entity.TagsFirst;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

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
            startTime = DateUtils.getStartOfDay(historian.getDatetime());
            endTime = DateUtils.getEndOfDay(historian.getDatetime());
            historianPage = historianRepository.findByDatetimeBetween(startTime, endTime, pageable);
        }
        else if(historian.getTagName() != null && historian.getDatetime() == null){
            historianPage = historianRepository.findByTagName(historian.getTagName(), pageable);
        }
        else{
            startTime = DateUtils.getStartOfDay(historian.getDatetime());
            endTime = DateUtils.getEndOfDay(historian.getDatetime());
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
            if(!StringUtils.isEmpty(historianItem.getTagName())) {
                if (historianItem.getTagName().equals(emissionProperties.getNox())) {
                    historianItem.setCnName("氮氧化物");
                } else if (historianItem.getTagName().equals(emissionProperties.getSo2())) {
                    historianItem.setCnName("二氧化硫");
                } else if (historianItem.getTagName().equals(emissionProperties.getCo())) {
                    historianItem.setCnName("一氧化碳");
                } else if (historianItem.getTagName().equals(emissionProperties.getDust())) {
                    historianItem.setCnName("烟尘");
                } else if (historianItem.getTagName().equals(emissionProperties.getHcl())) {
                    historianItem.setCnName("氯化氢");
                } else if (historianItem.getTagName().equals(emissionProperties.getScr())) {
                    historianItem.setCnName("SCR蒸氨");
                } else if (historianItem.getTagName().equals(emissionProperties.getSoda())) {
                    historianItem.setCnName("小苏打");
                } else if (historianItem.getTagName().equals(emissionProperties.getCao1())) {
                    historianItem.setCnName("石灰1");
                } else if (historianItem.getTagName().equals(emissionProperties.getCao2())) {
                    historianItem.setCnName("石灰2");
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
