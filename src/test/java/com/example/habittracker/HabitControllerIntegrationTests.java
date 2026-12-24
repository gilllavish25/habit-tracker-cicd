package com.example.habittracker;

import com.example.habittracker.model.Habit;
import com.example.habittracker.repository.HabitRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class HabitControllerIntegrationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private HabitRepository repository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void cleanDatabase() {
        repository.deleteAll();
    }

    private Habit createHabit() {
        return repository.save(new Habit(
                null,
                "Reading",
                "Read every day",
                Habit.Frequency.DAILY
        ));
    }

    @Test
    void shouldReturnAllHabits() throws Exception {
        createHabit();

        mockMvc.perform(get("/api/habits"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Reading"));
    }

    @Test
    void shouldReturnSingleHabit() throws Exception {
        Habit habit = createHabit();

        mockMvc.perform(get("/api/habits/{id}", habit.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(habit.getId()))
                .andExpect(jsonPath("$.name").value("Reading"));
    }

    @Test
    void shouldCreateHabit() throws Exception {
        String body = """
                {
                  "name": "Exercise",
                  "description": "Daily workout",
                  "frequency": "DAILY"
                }
                """;

        mockMvc.perform(post("/api/habits")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.name").value("Exercise"));
    }

    @Test
    void shouldRejectInvalidHabitRequest() throws Exception {
        String body = """
                {
                  "name": "",
                  "description": "Invalid habit",
                  "frequency": "DAILY"
                }
                """;

        mockMvc.perform(post("/api/habits")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.detail").exists());
    }

    @Test
    void shouldReturnNotFoundForMissingHabit() throws Exception {
        mockMvc.perform(get("/api/habits/999999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.message").exists());
    }

    @Test
    void shouldUpdateHabit() throws Exception {
        Habit habit = createHabit();

        String body = """
                {
                  "name": "Updated Reading",
                  "description": "Read two chapters",
                  "frequency": "WEEKLY"
                }
                """;

        mockMvc.perform(put("/api/habits/{id}", habit.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Updated Reading"))
                .andExpect(jsonPath("$.frequency").value("WEEKLY"));
    }

    @Test
    void shouldDeleteHabit() throws Exception {
        Habit habit = createHabit();

        mockMvc.perform(delete("/api/habits/{id}", habit.getId()))
                .andExpect(status().isNoContent());

        org.junit.jupiter.api.Assertions.assertFalse(
                repository.existsById(habit.getId())
        );
    }

    @Test
    void shouldChangeHabitActiveStatus() throws Exception {
        Habit habit = createHabit();

        mockMvc.perform(patch("/api/habits/{id}/active", habit.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"active\":false}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.active").value(false));
    }

    @Test
    void shouldMarkHabitComplete() throws Exception {
        Habit habit = createHabit();
        LocalDate today = LocalDate.now();

        mockMvc.perform(post("/api/habits/{id}/complete", habit.getId())
                        .param("date", today.toString()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.completedDates").isArray());
    }

    @Test
    void shouldUnmarkHabitComplete() throws Exception {
        Habit habit = createHabit();
        LocalDate today = LocalDate.now();

        mockMvc.perform(post("/api/habits/{id}/complete", habit.getId())
                        .param("date", today.toString()))
                .andExpect(status().isOk());

        mockMvc.perform(delete("/api/habits/{id}/complete", habit.getId())
                        .param("date", today.toString()))
                .andExpect(status().isOk());
    }

    @Test
    void shouldReturnHabitStatistics() throws Exception {
        Habit habit = createHabit();

        mockMvc.perform(post("/api/habits/{id}/complete", habit.getId())
                        .param("date", LocalDate.now().toString()))
                .andExpect(status().isOk());

        mockMvc.perform(get("/api/habits/{id}/stats", habit.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Reading"))
                .andExpect(jsonPath("$.totalCompletions").value(1));
    }
}
