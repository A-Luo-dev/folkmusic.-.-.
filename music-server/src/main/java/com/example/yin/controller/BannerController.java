package com.example.yin.controller;

import com.example.yin.common.R;
import com.example.yin.model.domain.Banner;
import com.example.yin.service.BannerService;
import com.example.yin.utils.MediaUrlUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @Author 祝英台炸油条
 * @Time : 2022/6/13 13:16
 **/
@RestController
@RequestMapping("/banner")
public class BannerController {

    @Autowired
    private BannerService bannerService;

    @GetMapping("/getAllBanner")
    public R getAllBanner(){
        List<Banner> banners = bannerService.getAllBanner();
        for (Banner banner : banners) {
            banner.setPic(MediaUrlUtils.normalizeMediaUrl(banner.getPic()));
        }
        return R.success("成功获取轮播图与", banners);
    }
}
