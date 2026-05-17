package com.supervillain.hr.integration;

import java.util.List;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "boss-intel", url = "${boss.intel.url}", fallback = BossIntelFallback.class)
public interface BossIntelClient {
    @GetMapping("/api/public/defense-guidelines")
    List<String> getDefenseGuidelines();
}
