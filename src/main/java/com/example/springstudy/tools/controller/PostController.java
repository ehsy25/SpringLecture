package com.example.springstudy.tools.controller;


import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PostController {


    /**
     * POJO 객체 (plain old java object, 즉 자바 클래스)
     * 해당 객체는 Request Body로 보내지는 정보 구조를 의미한다
     */
    class User {
        private String username;
        private String email;
        private int age;

        public User() {}

        public User(String username, String email, int age) {
            this.username = username;
            this.email = email;
            this.age = age;
        }

        // 해당 getter,setter로 spring이 자동으로 JSON을 변환해준다
        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }

        public int getAge() { return age; }
        public void setAge(int age) { this.age = age; }
    }

    /*RequestBody 사용
     * 일반적인 POJO  가 있고, getter,setter 가 있다면
     * Spring이 자동으로 JSON request body를 변경해줄 수 있다
     * parameter로 RequestyBody를 받는데 해당 request body에는 유저 데이터가 JSON형식으로 있고, 그걸 Spring이 알아서 변환해준다*/
    @PostMapping("/users")
    public String createUser(@RequestBody User user) {
        // 실제 서비스에서는 반환이 아니라 DB에 저장하거나 한다
        return "Created user: " + user.getUsername() +
                " (" + user.getEmail() + ")";
    }



}
