package com.supervillain.hr.integration;

import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class BossIntelFallback implements BossIntelClient {
    @Override
    public List<String> getDefenseGuidelines() {
        return List.of(
                "Valorant"
        );
    }
}
