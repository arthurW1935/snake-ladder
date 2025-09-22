package com.sst.lld.board;

public class Ladder implements IBoardEntity {
    private final int start;
    private final int end;

    public Ladder(int head, int tail) {
        this.start = head;
        this.end = tail;
    }

    @Override
    public int from() { return start; }

    @Override
    public int to() { return end; }

    @Override
    public String getMessage() {
        return "Hooray! Found a ladder! Going forward to "+this.end;
    }
}
