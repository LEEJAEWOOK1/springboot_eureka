package com.example.api_gateway_basic.controller.member;

import com.example.api_gateway_basic.dto.member.MemberAllDto;
import com.example.api_gateway_basic.dto.member.MemberDto;
import com.example.api_gateway_basic.dto.member.MemberRegDto;
import com.example.api_gateway_basic.service.member.ApiService;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1")
public class ApiController {
    private final ApiService apiService;
    //test
    @GetMapping("basic")
    public ResponseEntity<String> basic(){
        String serverURL = "http://localhost:20000/server";
        WebClient webClient = WebClient.create(); //WebClient: 백엔드에서 백엔드로 날릴 때 사용

        String response = webClient.get().uri(serverURL)
                .retrieve()//서버에 요청 보내고 응답 받음
                .bodyToMono(String.class)//return 결과값을 String으로 받겠다, bodyToMono: 데이터를 어떤 형식으로 받겠다 설정
                .block();//동기방식으로 받아주겠다.
        return ResponseEntity.ok("받아온 데이터 : " + response);
    }
    //전체 목록 조회
    @GetMapping("/members")
    public ResponseEntity<List<MemberDto>> getList(){
        return ResponseEntity.ok(apiService.getList());
    }
    //특정 목록 조회
    @GetMapping("/members/{username}")
    public ResponseEntity<MemberDto> getOne(@PathVariable("username") String username){
        return ResponseEntity.ok(apiService.getOne(username));
    }
    //회원 추가
    @PostMapping("/members")
    public ResponseEntity<String> register(@ParameterObject @ModelAttribute MemberRegDto memberRegDto){
        apiService.register(memberRegDto);
        return ResponseEntity.ok("가입 성공");
    }
    //회원 삭제
    @DeleteMapping("/members/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id){
        apiService.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
    //회원 수정
    @PutMapping("/members/{id}")
    public ResponseEntity<MemberAllDto> modify(@PathVariable("id") Long id,
                                       @ParameterObject @ModelAttribute MemberAllDto memberAllDto){
        return ResponseEntity.ok(apiService.modify(id, memberAllDto));
    }
}
