package com.hmdp;

import redis.clients.jedis.Jedis;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class TokenFileToRedis {
    public static void main(String[] args) {
        // Redis连接配置
        String redisHost = "172.20.88.216";
        int redisPort = 6379;
        String redisPassword = "123456"; // 替换为实际密码
        int redisDb = 0;

        String tokenFilePath = "F:\\Users\\Desktop\\tokens.txt";
        String redisKeyPrefix = "login:token:";

        Jedis jedis = null;
        BufferedReader reader = null;

        try {
            // 创建Redis连接
            jedis = new Jedis(redisHost, redisPort);
            jedis.auth(redisPassword);
            jedis.select(redisDb);

            // 读取token文件
            reader = new BufferedReader(new FileReader(tokenFilePath));
            String token;
            int count = 0;

            while ((token = reader.readLine()) != null) {
                token = token.trim();
                if (!token.isEmpty()) {
                    // 构建键名: login:token:加上token值
                    String redisKey = redisKeyPrefix + token;
                    // 存储为hash类型，这里示例存储token本身和序号作为字段值
                    // 可以根据需要修改字段名和值
                    jedis.hset(redisKey, "id", String.valueOf(count));
                    count++;
                }
            }

            System.out.println("成功将 " + count + " 个token以hash类型写入Redis");

        } catch (IOException e) {
            System.err.println("文件读取错误: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("Redis操作错误: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // 手动关闭资源
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            if (jedis != null) {
                jedis.close();
            }
        }
    }
}
