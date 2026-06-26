package com.sparta.springauth;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.test.context.SpringBootTest;

import com.sparta.springauth.food.Food;

@SpringBootTest
public class BeanTest {

	@Autowired
	@Qualifier("pizza") // qualifer(지엽적) > primary(범용적)
	Food food;


	@Test
	@DisplayName("test")
	void test1() {
		food.eat();
	}

}
