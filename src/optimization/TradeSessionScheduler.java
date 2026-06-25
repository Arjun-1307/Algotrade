package optimization;

import java.util.Arrays;
import java.util.Comparator;

public class TradeSessionScheduler {

    public static class TradeSession {

        int start;
        int finish;

        public TradeSession(int start,
                 int finish) {

            this.start = start;
            this.finish = finish;
        }
    }

    public void scheduleTradeSessions(
            TradeSession[] activities) {

        Arrays.sort(
                activities,
                Comparator.comparingInt(
                        a -> a.finish));

        System.out.println(
                "Selected Trade Sessions:");

        int lastFinish =
                activities[0].finish;

        System.out.println(
                activities[0].start
                        + " "
                        + activities[0].finish);

        for(int i=1;
            i<activities.length;
            i++) {

            if(activities[i].start
               >= lastFinish) {

                System.out.println(
                        activities[i].start
                                + " "
                                + activities[i].finish);

                lastFinish =
                        activities[i].finish;
            }
        }
    }
}
