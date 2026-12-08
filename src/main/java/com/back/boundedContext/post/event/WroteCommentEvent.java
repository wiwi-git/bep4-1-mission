package com.back.boundedContext.post.event;

public record WroteCommentEvent(long memberId, long postId, long commentId) {
}
