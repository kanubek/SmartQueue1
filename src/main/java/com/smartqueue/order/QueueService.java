package com.smartqueue.order;


import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QueueService {
    private int lastIssued = 0;
    private final List<Integer> waiting = new ArrayList<>();    // синяя зона
    private final List<Integer> serving = new ArrayList<>();    // зелёная зона

    public int getLastIssued() {
        return lastIssued;
    }

    public List<Integer> getWaiting() {
        return waiting;
    }

    public List<Integer> getServing() {
        return serving;
    }


    public int issueNext() {
        lastIssued++;
        waiting.add(lastIssued);
        return lastIssued;
    }


    public void moveToServing(int number) {
        if (waiting.remove((Integer) number)) {
            serving.add(number);
        }
    }


    public void removeFromServing(int number) {
        serving.remove((Integer) number);
    }


    public void reset() {
        lastIssued = 0;
        waiting.clear();
        serving.clear();
    }
}

