package ru.yandex.practicum.board;

import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import ru.yandex.practicum.models.*;


public class TimetableTest {

    @Test
    void testGetTrainingSessionsForDaySingleSession() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);

        List<TrainingSession> mondaySessions = timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);
        List<TrainingSession> tuesdaySessions = timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY);

        assertEquals(1, mondaySessions.size());
        assertEquals(singleTrainingSession, mondaySessions.getFirst());
        assertEquals(0, tuesdaySessions.size());
    }

    @Test
    void testGetTrainingSessionsForDayMultipleSessions() {
        Timetable timetable = new Timetable();

        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");

        Group groupAdult = new Group("Акробатика для взрослых", Age.ADULT, 90);
        TrainingSession thursdayAdultTrainingSession = new TrainingSession(groupAdult, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(20, 0));

        timetable.addNewTrainingSession(thursdayAdultTrainingSession);

        Group groupChild = new Group("Акробатика для детей", Age.CHILD, 60);
        TrainingSession mondayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        TrainingSession thursdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(13, 0));
        TrainingSession saturdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.SATURDAY, new TimeOfDay(10, 0));

        timetable.addNewTrainingSession(mondayChildTrainingSession);
        timetable.addNewTrainingSession(thursdayChildTrainingSession);
        timetable.addNewTrainingSession(saturdayChildTrainingSession);

        assertEquals(1, timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY).size());
        assertEquals(0, timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY).size());

        List<TrainingSession> thursdaySessions = timetable.getTrainingSessionsForDay(DayOfWeek.THURSDAY);
        assertEquals(2, thursdaySessions.size());

        assertEquals(new TimeOfDay(13, 0), thursdaySessions.get(0).getTimeOfDay());
        assertEquals(new TimeOfDay(20, 0), thursdaySessions.get(1).getTimeOfDay());
    }

    @Test
    void testGetTrainingSessionsForDayAndTime() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);

        List<TrainingSession> MondaySessionIn13 = timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        assertEquals(1, MondaySessionIn13.size());
        assertEquals(singleTrainingSession, MondaySessionIn13.getFirst());

        List<TrainingSession> sessions14 = timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(14, 0));
        assertEquals(0, sessions14.size());
    }

    @Test
    void testMultipleSessionsSameTime() {
        Timetable timetable = new Timetable();

        Group firstGroup = new Group("Группа 1", Age.CHILD, 60);
        Group secondGroup = new Group("Группа 2", Age.ADULT, 60);
        Group thirdGroup = new Group("Группа 3", Age.ADULT, 120);
        Coach firstCoach = new Coach("Иванов", "Иван", "Иванович");
        Coach secondCoach = new Coach("Петров", "Пётр", "Петрович");
        Coach thirdCoach = new Coach("Сидоров", "Алексей", "Алексеевич");

        TrainingSession firstWednesdaySession = new TrainingSession(firstGroup, firstCoach, DayOfWeek.WEDNESDAY, new TimeOfDay(18, 0));
        TrainingSession secondWednesdaySession = new TrainingSession(secondGroup, secondCoach, DayOfWeek.WEDNESDAY, new TimeOfDay(18, 0));
        TrainingSession thirdWednesdaySession = new TrainingSession(thirdGroup, thirdCoach, DayOfWeek.WEDNESDAY, new TimeOfDay(18, 0));

        timetable.addNewTrainingSession(firstWednesdaySession);
        timetable.addNewTrainingSession(secondWednesdaySession);
        timetable.addNewTrainingSession(thirdWednesdaySession);

        List<TrainingSession> wednesdaySessionsIn18 = timetable.getTrainingSessionsForDayAndTime(DayOfWeek.WEDNESDAY, new TimeOfDay(18, 0));
        assertEquals(3, wednesdaySessionsIn18.size());
        assertTrue(wednesdaySessionsIn18.contains(firstWednesdaySession));
        assertTrue(wednesdaySessionsIn18.contains(secondWednesdaySession));
        assertTrue(wednesdaySessionsIn18.contains(thirdWednesdaySession));
    }

    @Test
    void testCounterByCoaches() {
        Timetable timetable = new Timetable();

        Group firstGroup = new Group("Группа 1", Age.CHILD, 60);

        Coach firstCoach = new Coach("Иванов", "Иван", "Иванович");
        Coach secondCoach = new Coach("Петров", "Пётр", "Петрович");

        TrainingSession wednesdaySession = new TrainingSession(firstGroup, firstCoach, DayOfWeek.WEDNESDAY, new TimeOfDay(18, 0));
        TrainingSession firstMondaySession = new TrainingSession(firstGroup, firstCoach, DayOfWeek.MONDAY, new TimeOfDay(18, 0));
        TrainingSession fridaySession = new TrainingSession(firstGroup, firstCoach, DayOfWeek.FRIDAY, new TimeOfDay(18, 0));
        TrainingSession secondMondaySession = new TrainingSession(firstGroup, secondCoach, DayOfWeek.MONDAY, new TimeOfDay(18, 0));

        timetable.addNewTrainingSession(wednesdaySession);
        timetable.addNewTrainingSession(firstMondaySession);
        timetable.addNewTrainingSession(fridaySession);
        timetable.addNewTrainingSession(secondMondaySession);

        List<CounterOfTrainings> result = timetable.getCountByCoaches();
        assertEquals(2, result.size());
        assertEquals(3, result.getFirst().getCount());
        assertEquals(1, result.get(1).getCount());
    }

    @Test
    void testGetCountByCoachesEmpty() {
        Timetable timetable = new Timetable();
        List<CounterOfTrainings> counts = timetable.getCountByCoaches();
        assertTrue(counts.isEmpty());
    }

    @Test
    void testGetCountByCoachesSingleCoachManySessions() {
        Timetable timetable = new Timetable();
        Coach coach = new Coach("Супертренер", "Алексей", "Сергеевич");
        Group group = new Group("Общая", Age.ADULT, 60);

        int sessionCount = 50;
        DayOfWeek[] days = DayOfWeek.values();
        for (int i = 0; i < sessionCount; i++) {
            timetable.addNewTrainingSession(
                new TrainingSession(group, coach, DayOfWeek.MONDAY, new TimeOfDay(10, 0))
            );
        }

        List<CounterOfTrainings> result = timetable.getCountByCoaches();
        assertEquals(1, result.size());
        assertEquals(50, result.getFirst().getCount());
    }

    @Test
    void testMultipleCoachesSameTime() {
        Timetable timetable = new Timetable();
        Group firstGroup = new Group("Дети", Age.CHILD, 60);
        Group secondGroup = new Group("Взрослые", Age.ADULT, 60);
        Group thirdGroup = new Group("Подростки", Age.CHILD, 60);

        Coach firstCoach = new Coach("А", "Б", "В");
        Coach secondCoach = new Coach("Г", "Д", "Е");
        Coach thirdCoach = new Coach("Ж", "З", "И");

        TimeOfDay time = new TimeOfDay(18, 0);
        DayOfWeek day = DayOfWeek.MONDAY;

        timetable.addNewTrainingSession(new TrainingSession(firstGroup, firstCoach, day, time));
        timetable.addNewTrainingSession(new TrainingSession(secondGroup,secondCoach , day, time));
        timetable.addNewTrainingSession(new TrainingSession(thirdGroup, thirdCoach, day, time));

        List<CounterOfTrainings> result = timetable.getCountByCoaches();
        assertEquals(3, result.size());
        assertTrue(result.stream().allMatch(item -> item.getCount() == 1));
    }
}
