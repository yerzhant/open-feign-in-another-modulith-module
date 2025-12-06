package com.example.demo.warehouse.infra;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient("abc")
public interface SomCoolClient {
    @PostMapping("some-url")
    void someUrl(String body);
}
