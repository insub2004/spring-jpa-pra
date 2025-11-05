package com.nhnacademy.springbootjpa.repository;

import com.nhnacademy.springbootjpa.entity.Member;
import com.nhnacademy.springbootjpa.entity.MemberGreetingView;
import com.nhnacademy.springbootjpa.entity.MemberNameOnlyView;
import com.nhnacademy.springbootjpa.entity.MemberView;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MemberRepository extends JpaRepository<Member, Long> {
    // TODO #2: 닫힌 프로젝션 인터페이스를 반환하는 쿼리 메소드
    MemberNameOnlyView queryById(long id);

    // TODO #5: 열린 프로젝션 인터페이스를 반환하는 쿼리 메소드
    MemberGreetingView readById(long id);

    // TODO #8: 중첩 구조를 갖는 프로젝션 인터페이스를 반환하는 쿼리 메소드
    List<MemberView> findAllByName(String name);

    // Pageable 쿼리 메소드
    //Page<MemberNameOnlyView> readAll(Pageable pageable);  <--- 이렇게 하면 에러남, 네이밍 규칙에 안맞는듯
    Page<MemberNameOnlyView> readAllBy(Pageable pageable);
}
