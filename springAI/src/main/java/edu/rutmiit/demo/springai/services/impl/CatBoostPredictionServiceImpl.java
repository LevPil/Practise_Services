package edu.rutmiit.demo.springai.services.impl;

import ai.catboost.CatBoostError;
import ai.catboost.CatBoostModel;
import ai.catboost.CatBoostPredictions;
import edu.rutmiit.demo.springai.dtos.PredictionRequestDto;
import edu.rutmiit.demo.springai.dtos.PredictionResponseDto;
import edu.rutmiit.demo.springai.services.PredictionService;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class CatBoostPredictionServiceImpl implements PredictionService {

    private static final Logger logger = LoggerFactory.getLogger(CatBoostPredictionServiceImpl.class);
    private CatBoostModel model;
    private final String modelPath = "/burnout-prediction.cbm";

    @PostConstruct
    public void init() {
        try {
            model = CatBoostModel.loadModel(getClass().getResourceAsStream(modelPath));
            logger.info("CatBoost model loaded successfully");
        } catch (IOException e) {
            logger.error("IO error loading model", e);
            throw new RuntimeException("Could not load CatBoost model from " + modelPath, e);
        } catch (CatBoostError e) {
            logger.error("CatBoost error loading model", e);
            throw new RuntimeException(e);
        } catch (Exception e) {
            logger.error("Unexpected error loading model", e);
            throw new RuntimeException("Failed to load model", e);
        }
    }

    @Override
    public PredictionResponseDto predict(PredictionRequestDto requestDto) {
        String[] catFeatures = new String[] {
                requestDto.getGender(),
                requestDto.getJobRole()
        };

        float[] numFeatures = new float[] {
                (float) requestDto.getAge(),
                (float) requestDto.getWorkHoursPerWeek(),
                (float) requestDto.getSatisfactionLevel()
        };

        try {
            logger.info("Processing prediction for: Gender={}, JobRole={}, Age={}, Hours={}, Satisfaction={}",
                    requestDto.getGender(), requestDto.getJobRole(), requestDto.getAge(),
                    requestDto.getWorkHoursPerWeek(), requestDto.getSatisfactionLevel());

            CatBoostPredictions prediction = model.predict(numFeatures, catFeatures);

            double rawValue = prediction.get(0, 0);
            logger.info("Raw prediction value: {}", rawValue);


            double probability = 1.0 / (1.0 + Math.exp(-rawValue));
            double adjustedProbability = probability * (0.5 / 0.0645);
            adjustedProbability = Math.min(adjustedProbability, 1.0);
            double visualScore = adjustedProbability;
            logger.info("Adjusted probability: {}%", visualScore);
            return new PredictionResponseDto(visualScore);
        } catch (Exception e) {
            logger.error("Failed to get prediction for input: " + requestDto, e);
            throw new RuntimeException("Failed to get prediction: " + e.getMessage(), e);
        }
    }
}