package com.medichat.healthcarebot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChatService {

    @Autowired
    private AdviceRepository repo;

    public String getResponse(String input, int age) {

        // Convert input to lowercase for matching
        String disease = input.toLowerCase();

        List<Advice> list = repo
                .findByDiseaseContainingAndMinAgeLessThanEqualAndMaxAgeGreaterThanEqual(
                        disease, age, age);

        if (!list.isEmpty()) {
            Advice a = list.get(0);

            return "Disease: " + a.getDisease() +
                    "\nMedicine: " + a.getMedicine() +
                    "\nAdvice: " + a.getAdvice() +
                    "\n\n⚠️ Always consult a doctor before taking medicine.";
        }

        return "No matching data found. Please consult a doctor.";
    }
}