package org.wujiaohuang;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class JwtTest {
    //生成jwt令牌
    @Test
    public void testGenerateJwt(){
        Map<String, Object> dataMap = new HashMap<>();
        dataMap.put("id",1);
        dataMap.put("username","admin");
        String jwt = Jwts.builder().signWith(SignatureAlgorithm.HS256,"d3VqaWFvaHVhbmc=")
                .addClaims(dataMap)
                .setExpiration(new Date(System.currentTimeMillis()+3600*1000))
                .compact();
        System.out.println(jwt);
    }
    //解析jwt令牌
    @Test
    public void testParseJWT(){
        String token = "eyJhbGciOiJIUzI1NiJ9.eyJpZCI6MSwidXNlcm5hbWUiOiJhZG1pbiIsImV4cCI6MTc2OTQxNzUwN30.2cgcB2Pp51BOSKtcwN8rSOzz63B02cqIdZhcfnQOSYo";
        Claims claims= Jwts.parser().setSigningKey("d3VqaWFvaHVhbmc=").parseClaimsJws(token).getBody();
        System.out.println(claims);
    }

}
