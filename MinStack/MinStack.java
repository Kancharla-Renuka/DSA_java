import java.util.*;
public class MinStack {
    Deque<Integer> s=new ArrayDeque<>(), min=new ArrayDeque<>();
    public void push(int x){ s.push(x); if(min.isEmpty()||x<=min.peek()) min.push(x); }
    public void pop(){ int v=s.pop(); if(v==min.peek()) min.pop(); }
    public int top(){ return s.peek(); }
    public int getMin(){ return min.peek(); }
}
