package com.practice;

import java.util.*;

// Enum representing actions
enum ActionEnum {
    LOGIN,
    LOGOUT,
    CLICK,
    VIEW,
    PURCHASE
}

// Analytics Store Interface
interface IAnalyticsStore {
    void storeActions(Queue<ActionEnum> q);
}

// Concrete Analytics Store
class AnalyticsStore implements IAnalyticsStore {

    @Override
    public void storeActions(Queue<ActionEnum> q) {
        System.out.println("Sending batch to Analytics Store: " + q);
    }
}

// Analytics Class
class Analytics {

    private IAnalyticsStore analyticsStore;
    private int K;
    private Queue<ActionEnum> actionQueue;
    private int totalLoggedActions;

    public Analytics(IAnalyticsStore analyticsStore, int K) {
        this.analyticsStore = analyticsStore;
        this.K = K;
        this.actionQueue = new LinkedList<>();
        this.totalLoggedActions = 0;
    }

    public void RegisterAction(ActionEnum action) {

        actionQueue.add(action);
        totalLoggedActions++;

        if (actionQueue.size() == K) {

            Queue<ActionEnum> batch = new LinkedList<>(actionQueue);
            analyticsStore.storeActions(batch);

            actionQueue.clear();
        }
    }

    public int getNumberOfActionRegisteredButNotSenttoAnalyticsStore() {
        return actionQueue.size();
    }

    public int getTotalNumberofLoggedActions() {
        return totalLoggedActions;
    }
}

// Test Class
public class AnalyticsSystem {

    public static void main(String[] args) {

        IAnalyticsStore store = new AnalyticsStore();
        Analytics analytics = new Analytics(store, 3);

        analytics.RegisterAction(ActionEnum.LOGIN);
        analytics.RegisterAction(ActionEnum.CLICK);
        analytics.RegisterAction(ActionEnum.VIEW);

        analytics.RegisterAction(ActionEnum.PURCHASE);

        System.out.println("Pending actions: " +
                analytics.getNumberOfActionRegisteredButNotSenttoAnalyticsStore());

        System.out.println("Total logged actions: " +
                analytics.getTotalNumberofLoggedActions());
    }
}
