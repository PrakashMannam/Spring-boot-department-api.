package com.prakash.springboottutorial.config;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.boot.actuate.endpoint.annotation.Endpoint;
import org.springframework.boot.actuate.endpoint.annotation.ReadOperation;
import org.springframework.boot.actuate.endpoint.annotation.Selector;
import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// Custom actuator endpoint:
// /actuator/features
@Component
@Endpoint(id = "features")
public class FeatureEndpoint {

  // Stores application features
  private final Map<String, Feature> featureMap = new ConcurrentHashMap<>();

  // Initialize sample features
  public FeatureEndpoint() {

    featureMap.put("Department", new Feature(true));
    featureMap.put("User", new Feature(false));
    featureMap.put("Authentication", new Feature(false));
  }

  // Returns all features
  @ReadOperation
  public Map<String, Feature> features() {
    return featureMap;
  }

  // Returns single feature by name
  // Example:
  // /actuator/features/User
  @ReadOperation
  public Feature feature(@Selector String featureName) {
    return featureMap.get(featureName);
  }

  // Helper model for feature status
  @Data
  @AllArgsConstructor
  @NoArgsConstructor
  public static class Feature {

    private boolean enabled;

  }
}

/*
 * |--------------------------------------------------------------------------
 * | CUSTOM ACTUATOR ENDPOINT
 * |--------------------------------------------------------------------------
 * |
 * | Creates:
 * | /actuator/features
 * |
 * | Used to expose application feature information.
 * |
 * | Example:
 * | Department -> enabled
 * | User -> disabled
 * |
 * |--------------------------------------------------------------------------
 * | FLOW
 * |--------------------------------------------------------------------------
 * |
 * | Spring Boot Starts
 * | ↓
 * | Spring creates FeatureEndpoint Bean
 * | ↓
 * | featureMap gets initialized
 * | ↓
 * | @Endpoint registers:
 * | /actuator/features
 * | ↓
 * | Browser sends request
 * | ↓
 * | @ReadOperation method executes
 * | ↓
 * | Spring converts Java object into JSON
 * | ↓
 * | JSON response returned
 * |
 */