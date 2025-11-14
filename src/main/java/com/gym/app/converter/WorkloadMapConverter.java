package com.gym.app.converter;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.gym.app.entity.Workload;
import software.amazon.awssdk.enhanced.dynamodb.AttributeConverter;
import software.amazon.awssdk.enhanced.dynamodb.AttributeValueType;
import software.amazon.awssdk.enhanced.dynamodb.EnhancedType;
import software.amazon.awssdk.services.dynamodb.model.AttributeValue;

import java.util.List;
import java.util.Map;

public class WorkloadMapConverter implements AttributeConverter<Map<String, List<Workload>>> {
    private static final ObjectMapper mapper = new ObjectMapper();

    @Override
    public AttributeValue transformFrom(Map<String, List<Workload>> workloads) {
        try {
            return AttributeValue.builder()
                    .s(mapper.writeValueAsString(workloads))
                    .build();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Map<String, List<Workload>> transformTo(AttributeValue attributeValue) {
        try {
            return mapper.readValue(
                    attributeValue.s(),
                    new TypeReference<Map<String, List<Workload>>>() {}
            );
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public EnhancedType<Map<String, List<Workload>>> type() {
        return (EnhancedType<Map<String, List<Workload>>>) (EnhancedType<?>) EnhancedType.of(Map.class);
    }

    @Override
    public AttributeValueType attributeValueType() {
        return AttributeValueType.S;
    }
}
