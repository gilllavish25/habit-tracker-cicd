package com.example.habittracker;

import com.example.habittracker.dto.HabitRequest;
import com.example.habittracker.model.Habit;
import com.example.habittracker.repository.HabitRepository;
import com.example.habittracker.service.HabitNotFoundException;
import com.example.habittracker.service.HabitService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class HabitServiceIntegrationTests {

    @Autowired
    private HabitService habitService;

    @Autowired
    private HabitRepository habitRepository;

    @BeforeEach
    void cleanDatabase() {
        habitRepository.deleteAll();
    }

    private HabitRequest request(String name, String description,
                                 Habit.Frequency frequency) {
        HabitRequest request = new HabitRequest();
        request.setName(name);
        request.setDescription(description);
        request.setFrequency(frequency);
        return request;
    }

    @Test
    void shouldCreateAndPersistHabit() {
        Habit created = habitService.create(
                request("Daily Reading", "Read for 20 minutes",
                        Habit.Frequency.DAILY));

        assertNotNull(created.getId());

        Habit saved = habitRepository.findById(created.getId()).orElseThrow();
        assertEquals("Daily Reading", saved.getName());
        assertEquals("Read for 20 minutes", saved.getDescription());
        assertEquals(Habit.Frequency.DAILY, saved.getFrequency());
        assertTrue(saved.isActive());
    }

    @Test
    void shouldUpdateHabitDetails() {
        Habit created = habitService.create(
                request("Old Name", "Old description",
                        Habit.Frequency.DAILY));

        Habit updated = habitService.update(
                created.getId(),
                request("Updated Name", "Updated description",
                        Habit.Frequency.WEEKLY));

        assertEquals("Updated Name", updated.getName());
        assertEquals("Updated description", updated.getDescription());
        assertEquals(Habit.Frequency.WEEKLY, updated.getFrequency());
    }

    @Test
    void shouldDeleteHabit() {
        Habit created = habitService.create(
                request("Temporary Habit", "Delete this habit",
                        Habit.Frequency.DAILY));

        habitService.delete(created.getId());

        assertFalse(habitRepository.existsById(created.getId()));
    }

    @Test
    void shouldTrackCompletionsAndCalculateStreaks() {
        Habit created = habitService.create(
                request("Exercise", "Daily exercise",
                        Habit.Frequency.DAILY));

        LocalDate yesterday = LocalDate.now().minusDays(1);
        LocalDate today = LocalDate.now();

        habitService.markComplete(created.getId(), yesterday);
        habitService.markComplete(created.getId(), today);

        Habit saved = habitRepository.findById(created.getId()).orElseThrow();

        assertEquals(2, saved.getCompletedDates().size());
        assertEquals(2, saved.getCurrentStreak());
        assertEquals(2, saved.getLongestStreak());

        habitService.unmarkComplete(created.getId(), today);

        Habit afterUnmark = habitRepository.findById(created.getId()).orElseThrow();

        assertFalse(afterUnmark.getCompletedDates().contains(today));
        assertEquals(1, afterUnmark.getCompletedDates().size());
        assertEquals(1, afterUnmark.getCurrentStreak());
        assertEquals(1, afterUnmark.getLongestStreak());
    }

    @Test
    void shouldUpdateActiveStatus() {
        Habit created = habitService.create(
                request("Meditation", "Daily meditation",
                        Habit.Frequency.DAILY));

        Habit updated = habitService.setActive(created.getId(), false);

        assertFalse(updated.isActive());
    }

    @Test
    void shouldCalculateHabitStatistics() {
        Habit created = habitService.create(
                request("Walking", "Daily walk",
                        Habit.Frequency.DAILY));

        habitService.markComplete(created.getId(), LocalDate.now().minusDays(1));
        habitService.markComplete(created.getId(), LocalDate.now());

        var stats = habitService.getStats(created.getId());

        assertEquals(created.getId(), stats.getHabitId());
        assertEquals("Walking", stats.getName());
        assertEquals(2, stats.getTotalCompletions());
        assertEquals(2, stats.getCurrentStreak());
        assertEquals(2, stats.getLongestStreak());
        assertEquals(28.6, stats.getLast7DaysCompletionRate(), 0.1);
    }

    @Test
    void shouldThrowExceptionWhenHabitDoesNotExist() {
        assertThrows(
                HabitNotFoundException.class,
                () -> habitService.getById(999999L)
        );
    }
}
