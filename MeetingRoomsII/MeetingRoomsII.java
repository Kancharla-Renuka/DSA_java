import java.util.*;
public class MeetingRoomsII {
    public int minMeetingRooms(int[][] intervals){
        Arrays.sort(intervals,(a,b)->a[0]-b[0]);
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        for(int[] in:intervals){
            if(!pq.isEmpty() && pq.peek()<=in[0]) pq.poll();
            pq.offer(in[1]);
        }
        return pq.size();
    }
}
