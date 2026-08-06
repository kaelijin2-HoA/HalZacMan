package com.halo.shop.common;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController public class HealthController { @GetMapping("/api/health") public Map<String,String> health(){return Collections.singletonMap("status","ok");} }
