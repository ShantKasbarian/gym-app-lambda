package com.gym.app.repository;

import com.gym.app.entity.Trainer;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.dynamodb.DynamoDbClient;

import java.util.ArrayList;
import java.util.List;

public class TrainerRepository {
    private static final String AWS_REGION = "eu-north-1";

    private static final String TABLE_NAME = "workload-summaries";

    private final DynamoDbClient dynamoDbClient;

    private final DynamoDbEnhancedClient dynamoDbEnhancedClient;

    public TrainerRepository() {
        this.dynamoDbClient = DynamoDbClient.builder()
                .region(Region.of(AWS_REGION))
                .build();

        this.dynamoDbEnhancedClient = DynamoDbEnhancedClient.builder()
                .dynamoDbClient(dynamoDbClient)
                .build();
    }

    public List<Trainer> getTrainers() {
        DynamoDbTable<Trainer> trainerTable = dynamoDbEnhancedClient.table(TABLE_NAME, TableSchema.fromBean(Trainer.class));

        List<Trainer> trainers = new ArrayList<>();

        trainerTable.scan().items().forEach(trainers::add);

        return trainers;
    }
}
