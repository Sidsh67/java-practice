package com.example.demo.serviceImpl;

import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import com.example.demo.entity.User1;

@Service
public class UserServiceImpl {
	
	@Autowired
	private RedisTemplate< String, Object> template;
	
	private final static String KEY="User1";

	public User1 save(User1 user) {
		String userId=UUID.randomUUID().toString();
		user.setId(userId);
		template.opsForHash().put(KEY, userId, user);
		return user;
	}
	
	public Map<Object, Object> getUser() {
		return template.opsForHash().entries(KEY);
	}
	
}
