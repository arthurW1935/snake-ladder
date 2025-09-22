package com.sst.lld.board;

public class Snake implements IBoardEntity {
    private final int head;
    private final int tail;

    public Snake(int head, int tail) {
        this.head = head;
        this.tail = tail;
    }

    @Override
    public int from() { return head; }

    @Override
    public int to() { return tail; }

    @Override
    public String getMessage() {
        return "Oops! Encountered a Snake! Going back to "+this.tail;
    }
}