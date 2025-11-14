package com.gym.app.entity;

import com.gym.app.converter.WorkloadMapConverter;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbBean;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbConvertedBy;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbPartitionKey;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@DynamoDbBean
public class Trainer {
    private String username;

    private String firstName;

    private String lastName;

    private boolean isActive;

    private Map<String, List<Workload>> workloads;

    public Trainer(
            String username,
            String firstName,
            String lastName,
            boolean isActive,
            Map<String, List<Workload>> workloads
    ) {
        this.username = username;
        this.firstName = firstName;
        this.lastName = lastName;
        this.isActive = isActive;
        this.workloads = workloads;
    }

    public Trainer() {
    }

    @DynamoDbPartitionKey
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    @DynamoDbConvertedBy(WorkloadMapConverter.class)
    public Map<String, List<Workload>> getWorkLoads() {
        if (workloads == null) {
            workloads = new HashMap<>();
        }

        return workloads;
    }

    public void setWorkLoads(Map<String, List<Workload>> workloads) {
        this.workloads = workloads;
    }
}
