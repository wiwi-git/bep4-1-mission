package com.back.boundedContext.member.event;

import com.back.boundedContext.member.service.MemberService;
import com.back.boundedContext.member.type.ActivityScore;
import com.back.boundedContext.post.event.WroteCommentEvent;
import com.back.boundedContext.post.event.WrotePostEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MemberEventListener {
    private final MemberService memberService;

    @EventListener
    public void WrotePostEventHandle(WrotePostEvent event) {
        memberService.increaseActivityScore(event.userId(), ActivityScore.WRITE_POST);
    }

    @EventListener
    public void WroteCommentEventHandle(WroteCommentEvent event) {
        memberService.increaseActivityScore(event.memberId(), ActivityScore.WRITE_COMMENT);
    }
}
