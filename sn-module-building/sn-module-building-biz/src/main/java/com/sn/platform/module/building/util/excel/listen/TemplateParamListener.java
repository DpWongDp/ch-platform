package com.sn.platform.module.building.util.excel.listen;//package com.sn.platform.module.property.util.excel.listen;
//
//import cn.hutool.core.util.ArrayUtil;
//import cn.hutool.core.util.StrUtil;
//import cn.hutool.json.JSONObject;
//import cn.hutool.json.JSONUtil;
//import com.alibaba.excel.context.AnalysisContext;
//import com.alibaba.excel.event.AnalysisEventListener;
//import com.sn.platform.module.assets.controller.admin.device.excel.vo.TemplateParamImportVo;
//import com.sn.platform.module.assets.service.product.ProductService;
//import lombok.SneakyThrows;
//import lombok.extern.slf4j.Slf4j;
//
//import java.util.ArrayList;
//import java.util.List;
//
///**
// * @author LLD
// * @date 2023/5/26
// */
//@Slf4j
//public class TemplateParamListener extends AnalysisEventListener<TemplateParamImportVo> {
//
//    private List<TemplateParamImportVo> list = new ArrayList<>();
//    private ProductService productService;
//    private String templateId;
//
//    public TemplateParamListener(String templateId, ProductService productService){
//        this.templateId = templateId;
//        this.productService = productService;
//    }
//
//    @SneakyThrows
//    @Override
//    public void invoke(TemplateParamImportVo templateParamImportVo, AnalysisContext analysisContext) {
//        //忽略第一行数据
//        if(1 != analysisContext.readRowHolder().getRowIndex()){
//            if(StrUtil.isEmpty(templateParamImportVo.getPropertyName()) || StrUtil.isEmpty(templateParamImportVo.getPropertyCode())){
//                throw new Exception("属性名称或者属性标识符存在空数据，请重新添加数据后导入！");
//            }
//            if(!"enum".equals(templateParamImportVo.getDataType()) && !"string".equals(templateParamImportVo.getDataType())){
//                throw new Exception("存在非'enum'和'string'，目前只支持'enum'和'string'类型，请重新导入！");
//            }
//            log.info("获得excel数据，返回数据：[{}]", templateParamImportVo);
//            list.add(templateParamImportVo);
//        }
//    }
//
//    @Override
//    public void doAfterAllAnalysed(AnalysisContext analysisContext) {
//        log.info("完成所有数据获取,开始解析入库...");
//        if(ArrayUtil.isNotEmpty(list)){
//            for(TemplateParamImportVo vo: list){
//                if(StrUtil.isNotEmpty(vo.getDataType()) && StrUtil.isNotEmpty(vo.getModuleValue())
//                        && StrUtil.isNotEmpty(vo.getModuleRemark()) && "enum".equals(vo.getDataType())){
//                    //拼装数据模型json串
//                    JSONObject json = JSONUtil.createObj();
//                    json.put("type", vo.getDataType());
//                    String[] value = vo.getModuleValue().split(",");
//                    String[] remarks = vo.getModuleRemark().split(",");
//
//                    JSONObject specs = JSONUtil.createObj();
//                    //挑选出长度最小的去遍历，防止越界
//                    Integer minLen = remarks.length > value.length ? value.length : remarks.length;
//                    for(int i = 0; i < minLen; i++){
//                        specs.put(value[i], remarks[i]);
//                    }
//                    json.put("specs", specs);
//                }
//            }
//        }
//        log.info("完成所有数据解析");
//    }
//}
