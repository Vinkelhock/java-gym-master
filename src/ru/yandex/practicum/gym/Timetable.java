package ru.yandex.practicum.gym;

import java.util.*;

public class Timetable {

    private final HashMap<DayOfWeek, TreeMap<TimeOfDay, ArrayList<TrainingSession>>> timetable;

    public Timetable() {
         timetable = new HashMap<>();
         timetable.put(DayOfWeek.MONDAY, new TreeMap<>());
         timetable.put(DayOfWeek.TUESDAY, new TreeMap<>());
         timetable.put(DayOfWeek.WEDNESDAY, new TreeMap<>());
         timetable.put(DayOfWeek.THURSDAY, new TreeMap<>());
         timetable.put(DayOfWeek.FRIDAY, new TreeMap<>());
         timetable.put(DayOfWeek.SATURDAY, new TreeMap<>());
         timetable.put(DayOfWeek.SUNDAY, new TreeMap<>());
    }

    public void addNewTrainingSession(TrainingSession trainingSession) {
        //сохраняем занятие в расписании
        TimeOfDay timeOfDay = trainingSession.getTimeOfDay();
        DayOfWeek dayOfWeek = trainingSession.getDayOfWeek();
        ArrayList<TrainingSession> trainingSessionExist = getTrainingSessionsForDayAndTime(dayOfWeek,timeOfDay);

        if (trainingSessionExist == null || trainingSessionExist.isEmpty()) {
            ArrayList<TrainingSession> list = new ArrayList<>();
            list.add(trainingSession);
            TreeMap<TimeOfDay, ArrayList<TrainingSession>> treeMap = timetable.get(dayOfWeek);
            treeMap.put(timeOfDay, list);
        } else {
            trainingSessionExist.add(trainingSession);
        }

    }

    public TreeMap<TimeOfDay, ArrayList<TrainingSession>> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        //как реализовать, тоже непонятно, но сложность должна быть О(1)
        TreeMap<TimeOfDay, ArrayList<TrainingSession>> trainingSessionsByDay =  timetable.get(dayOfWeek);
        return trainingSessionsByDay;
    }

    public ArrayList<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        //как реализовать, тоже непонятно, но сложность должна быть О(1)
        TreeMap<TimeOfDay, ArrayList<TrainingSession>> trainingSessionsByDay =  getTrainingSessionsForDay(dayOfWeek);
        ArrayList<TrainingSession> trainingSessionsByDayAndTime = trainingSessionsByDay.get(timeOfDay);
        return trainingSessionsByDayAndTime;
    }

    public ArrayList<CounterOfTrainings> getCountByCoaches() {
        HashMap<Coach, Integer> coachMap = new HashMap<>();

        //Заполним хеш-таблицу тренеров и их занятий
        for(DayOfWeek day : timetable.keySet()) {
            //Набор тренировок за день
            TreeMap<TimeOfDay, ArrayList<TrainingSession>> treeMapByDay = timetable.get(day);
            Set<TimeOfDay> timesSet = treeMapByDay.keySet();
            for(TimeOfDay time : timesSet) {
                //Список тренировок в конкретное время дня
                ArrayList<TrainingSession> list = treeMapByDay.get(time);
                for(TrainingSession trainingSession : list) {
                    //Определяем встречался ли тренер раньше и увеличиваем счетчик
                    Coach coach = trainingSession.getCoach();
                    Integer countTrainings = 0;
                    if (coachMap.containsKey(coach)) {
                        countTrainings = coachMap.get(coach);
                    }
                    coachMap.put(coach,++countTrainings);
                }
            }
        }

        //Создаем список тренеров и количества их тренировок по таблице coachMap
        ArrayList<CounterOfTrainings> listCounterOfTrainings = new ArrayList<>();

        for(Map.Entry<Coach, Integer> entry : coachMap.entrySet()) {
            Coach coach = entry.getKey();
            Integer countOfTrainings = entry.getValue();
            CounterOfTrainings counterOfTrainings = new CounterOfTrainings(coach, countOfTrainings);
            listCounterOfTrainings.add(counterOfTrainings);
        }

        Collections.sort(listCounterOfTrainings);
        return listCounterOfTrainings;
    }

    public static void main(String[] args) {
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
    }
}
