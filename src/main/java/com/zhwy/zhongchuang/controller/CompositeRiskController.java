package com.zhwy.zhongchuang.controller;

import com.zhwy.zhongchuang.dto.CompositeRiskResult;
import com.zhwy.zhongchuang.request.CompositeRiskRequest;
import com.zhwy.zhongchuang.service.CompositeRiskService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/risk")
public class CompositeRiskController {

    private static final Logger logger = LoggerFactory.getLogger(CompositeRiskController.class);

    @Autowired
    private CompositeRiskService compositeRiskService;

    /**
     * 支持两种模式：
     * 1) 如果 request.rasterPaths 不为空 -> 执行基于栅格文件的叠加融合
     * 2) 否则 -> 采用标量 indexes/weights 计算（演示）
     */
    @PostMapping("/composite")
    public ResponseEntity<?> computeComposite(@RequestBody CompositeRiskRequest request) {
        logger.info("=== 开始处理综合风险计算请求 ===");
        logger.info("请求参数: {}", request);
        
        try {
            logger.info("模式判断: {}", 
                (request.getRasterPaths() != null && !request.getRasterPaths().isEmpty()) 
                ? "栅格叠加模式" : "标量计算模式");
            
            CompositeRiskResult result = compositeRiskService.calculate(request);
            
            logger.info("计算成功完成");
            logger.info("综合风险值: {}", result.getCompositeValue());
            logger.info("输出文件路径: {}", result.getRasterPath());
            logger.info("分类文件路径: {}", result.getClassifiedRasterPath());
            logger.info("=== 请求处理完成 ===\n");
            
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            logger.error("计算失败: {}", e.getMessage(), e);
            logger.error("=== 请求处理失败 ===\n");
            return ResponseEntity.badRequest().body("计算失败: " + e.getMessage());
        }
    }
}