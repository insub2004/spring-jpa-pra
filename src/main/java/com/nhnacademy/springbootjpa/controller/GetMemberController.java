package com.nhnacademy.springbootjpa.controller;

import com.nhnacademy.springbootjpa.entity.Member;
import com.nhnacademy.springbootjpa.entity.MemberNameOnlyView;
import com.nhnacademy.springbootjpa.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GetMemberController {

    @Autowired
    private MemberRepository memberRepository;

    // TODO #1: `GET /members?page=2&size=3` 와 같은 요청을 처리하도록 아래 코드를 완성하세요.
    @GetMapping("/members")
    public Page<MemberNameOnlyView> findAll(Pageable pageable) {
        return memberRepository.readAllBy(pageable);
    }

    // 일부러 예외 발생 유발 코드임
    // (500에러 발생 -> failed to lazily initialize a collection)
    //  http.converter.HttpMessageNotWritableException <- 제일 가까운 에러
    //  .jackson.databind.JsonMappingException
    //  failed to lazily initialize a collection <- 예외 원인
    //  [lazy 로딩은 같은 트렌잭션 안에서만 동작한다!] <- 이걸 위반해서 문제가 남
    @GetMapping("/members2")
    public Page<Member> findAll2(Pageable pageable) {
        //return memberRepository.findAll(pageable);  // 여기, findAll호출과 cont반환이 한줄에 있음

        // 트랜잭션 시작
        Page<Member> members = memberRepository.findAll(pageable);  // 보통 쿼리메서드 하나당 트랜잭션 하나
        // 트랜잭션 끝

        // 이게 에러가 됨
        members.getContent().getFirst().getPosts().getFirst();

        //rest controller라서 json으로 변환하려고 하는데 그러려면
        //members.getContent().getFirst().getPosts().getFirst(); 이것처럼 조회를 하게됨
        //그때 lazy 로딩으로 설정된 것을 하려고 해서 예외가 발생
        return members;
    }
}
