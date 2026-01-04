package ru.yandex.practicum.gym;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.*;

public class TimetableTest {

    @Test
    void testGetTrainingSessionsForDaySingleSession() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);

        //Проверить, что за понедельник вернулось одно занятие
        int mondayCount = timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY).size();
        Assertions.assertEquals(mondayCount, 1);

        //Проверить, что за вторник не вернулось занятий
        int tuesdayCount = timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY).size();
        Assertions.assertEquals(tuesdayCount, 0);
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

        // Проверить, что за понедельник вернулось одно занятие
        int mondayCount = timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY).size();
        Assertions.assertEquals(mondayCount, 1);

        // Проверить, что за четверг вернулось два занятия в правильном порядке: сначала в 13:00, потом в 20:00
        TreeMap<TimeOfDay, ArrayList<TrainingSession>> thursday = timetable.getTrainingSessionsForDay(DayOfWeek.THURSDAY);
        Assertions.assertEquals(thursday.size(), 2);

        TimeOfDay firstTrainingSession = new TimeOfDay(13, 0);
        Assertions.assertEquals(thursday.firstKey(), firstTrainingSession);

        TimeOfDay secondTrainingSession = new TimeOfDay(20, 0);
        Assertions.assertEquals(thursday.lastKey(), secondTrainingSession);

        // Проверить, что за вторник не вернулось занятий
        int tuesdayCount = timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY).size();
        Assertions.assertEquals(tuesdayCount, 0);
    }

    @Test
    void testGetTrainingSessionsForDayAndTime() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);

        //Проверить, что за понедельник в 13:00 вернулось одно занятие
        TimeOfDay trainingSessionHour13 = new TimeOfDay(13, 0);
        ArrayList<TrainingSession> mondayHour13List = timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY,
                trainingSessionHour13);
        Assertions.assertEquals(mondayHour13List.size(), 1);

        //Проверить, что за понедельник в 14:00 не вернулось занятий
        TimeOfDay trainingSessionHour14 = new TimeOfDay(14, 0);
        ArrayList<TrainingSession> mondayHour14List = timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY,
                trainingSessionHour14);
        Assertions.assertEquals(mondayHour14List, null);
    }

    @Test
    void testGetTrainingSessionsForDayAndTimeMultipleSessions() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession childTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.TUESDAY, new TimeOfDay(15, 30));
        timetable.addNewTrainingSession(childTrainingSession);

        Group groupAdult = new Group("Акробатика для взрослых", Age.ADULT, 90);
        Coach newCoach = new Coach("Иванов", "Иван", "Иванович");
        TrainingSession adultTrainingSession = new TrainingSession(groupAdult, newCoach,
                DayOfWeek.TUESDAY, new TimeOfDay(15, 30));
        timetable.addNewTrainingSession(adultTrainingSession);

        //Проверить, что за вторник в 15:30 вернулось два занятия
        TimeOfDay trainingSessionTime1530 = new TimeOfDay(15, 30);
        ArrayList<TrainingSession> tuesdayTime1530List = timetable.getTrainingSessionsForDayAndTime(DayOfWeek.TUESDAY,
                trainingSessionTime1530);
        Assertions.assertEquals(tuesdayTime1530List.size(), 2);
    }

    @Test
    void getCountByCoaches() {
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

        Coach coachIvanov = new Coach("Иванов", "Иван", "Иванович");
        Group groupAdultIvanov = new Group("Акробатика для взрослых", Age.ADULT, 90);
        TrainingSession thursdayAdultTrainingSessionIvanov = new TrainingSession(groupAdultIvanov, coachIvanov,
                DayOfWeek.THURSDAY, new TimeOfDay(20, 0));
        timetable.addNewTrainingSession(thursdayAdultTrainingSessionIvanov);
        Group groupChildIvanov = new Group("Акробатика для детей", Age.CHILD, 60);
        TrainingSession mondayChildTrainingSessionIvanov = new TrainingSession(groupChildIvanov, coachIvanov,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        TrainingSession thursdayChildTrainingSessionIvanov = new TrainingSession(groupChildIvanov, coachIvanov,
                DayOfWeek.THURSDAY, new TimeOfDay(13, 0));
        timetable.addNewTrainingSession(mondayChildTrainingSessionIvanov);
        timetable.addNewTrainingSession(thursdayChildTrainingSessionIvanov);

        Coach coachPetrov = new Coach("Петров", "Петр", "Петрович");
        Group groupAdultPetrov = new Group("Акробатика для взрослых", Age.ADULT, 90);
        TrainingSession thursdayAdultTrainingSessionPetrov = new TrainingSession(groupAdultPetrov, coachPetrov,
                DayOfWeek.THURSDAY, new TimeOfDay(20, 0));
        timetable.addNewTrainingSession(thursdayAdultTrainingSessionPetrov);
        Group groupChildPetrov = new Group("Акробатика для детей", Age.CHILD, 60);
        TrainingSession mondayChildTrainingSessionPetrov = new TrainingSession(groupChildPetrov, coachPetrov,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        timetable.addNewTrainingSession(mondayChildTrainingSessionPetrov);

        ArrayList<CounterOfTrainings> countByCoaches = timetable.getCountByCoaches();
        System.out.println(countByCoaches);

        Assertions.assertEquals(countByCoaches.getFirst().getCountOfTrainings(), 4);
        Assertions.assertEquals(countByCoaches.getLast().getCountOfTrainings(), 2);
        Assertions.assertEquals(countByCoaches.get(1).getCountOfTrainings(), 3);

        Assertions.assertEquals(countByCoaches.getFirst().getCoach().getSurname(), "Васильев");
        Assertions.assertEquals(countByCoaches.get(1).getCoach().getSurname(), "Иванов");
        Assertions.assertEquals(countByCoaches.getLast().getCoach().getSurname(), "Петров");

    }
}
