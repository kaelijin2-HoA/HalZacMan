package com.halo.shop.common;

import com.halo.shop.product.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;
import java.math.BigDecimal;
import java.util.Arrays;

@Configuration public class DataInitializer {
 @Bean CommandLineRunner seed(ProductRepository repo){return args->{Arrays.asList(
  new Product("에어리 데일리 스니커즈","가볍고 편안한 데일리 스니커즈입니다.",new BigDecimal("89000"),24,"SHOES","https://images.unsplash.com/photo-1542291026-7eec264c27ff?auto=format&fit=crop&w=900&q=80"),
  new Product("클래식 오버핏 셔츠","탄탄한 코튼으로 완성한 여유로운 실루엣.",new BigDecimal("59000"),30,"CLOTHING","https://images.unsplash.com/photo-1603252109303-2751441dd157?auto=format&fit=crop&w=900&q=80"),
  new Product("미니멀 레더 백","매일 들기 좋은 컴팩트한 가죽 가방.",new BigDecimal("129000"),12,"BAG","https://images.unsplash.com/photo-1584917865442-de89df76afd3?auto=format&fit=crop&w=900&q=80"),
  new Product("스테인리스 텀블러","온도를 오래 유지하는 500ml 텀블러.",new BigDecimal("32000"),40,"LIVING","https://images.unsplash.com/photo-1570784332176-fdd73da66f03?auto=format&fit=crop&w=900&q=80"),
  new Product("모던 데스크 램프","공간을 정돈하는 따뜻한 조명의 램프.",new BigDecimal("74000"),18,"LIVING","https://images.unsplash.com/photo-1507473885765-e6ed057f782c?auto=format&fit=crop&w=900&q=80"),
  new Product("와이드 데님 팬츠","편안한 핏과 자연스러운 워싱의 데님.",new BigDecimal("79000"),21,"CLOTHING","https://images.unsplash.com/photo-1542272604-787c3835535d?auto=format&fit=crop&w=900&q=80"),
  new Product("컴포트 러닝화","쿠셔닝과 통기성을 갖춘 일상용 러닝화.",new BigDecimal("109000"),16,"SHOES","https://images.unsplash.com/photo-1460353581641-37baddab0fa2?auto=format&fit=crop&w=900&q=80"),
  new Product("캔버스 토트백","노트북과 일상 소지품을 넉넉히 담는 토트백.",new BigDecimal("45000"),28,"BAG","https://images.unsplash.com/photo-1594223274512-ad4803739b7c?auto=format&fit=crop&w=900&q=80")
  ).stream().filter(product -> !repo.existsByName(product.getName())).forEach(repo::save);};}
}
