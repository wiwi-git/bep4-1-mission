package com.back.boundedContext.post.event;

public record WrotePostEvent(long userId, long postId) { }
