package ru.yandex.practicum.gym;

public class CounterOfTrainings implements Comparable<CounterOfTrainings> {
    private final Coach coach;
    private final Integer countOfTrainings;

    public CounterOfTrainings(Coach coach, Integer countOfTrainings ) {
        this.coach = coach;
        this.countOfTrainings = countOfTrainings;
    }

    @Override
    public int compareTo(CounterOfTrainings other) {
        return other.countOfTrainings - this.countOfTrainings;
    }

    @Override
    public String toString() {
        return coach.getName() + " "
                + coach.getMiddleName() + " "
                + coach.getSurname() + " - "
                + this.countOfTrainings;
    }

    public Coach getCoach() {
        return coach;
    }

    public Integer getCountOfTrainings() {
        return countOfTrainings;
    }
}
