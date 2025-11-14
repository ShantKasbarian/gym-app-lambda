package com.gym.app.entity;

import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbBean;

@DynamoDbBean
public class Workload {
    private int month;

    private int totalHours;

    public Workload(int month, int totalHours) {
        this.month = month;
        this.totalHours = totalHours;
    }

    public Workload() {
    }

    public int getMonth() {
        return month;
    }

    public void setMonth(int month) {
        this.month = month;
    }

    public int getTotalHours() {
        return totalHours;
    }

    public void setTotalHours(int totalHours) {
        this.totalHours = totalHours;
    }
}
