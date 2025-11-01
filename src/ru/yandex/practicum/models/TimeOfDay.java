package ru.yandex.practicum.models;

import java.util.Objects;

public class TimeOfDay implements Comparable<TimeOfDay>{
    private int hours;
    private int minutes;

    public TimeOfDay(int hours, int minutes) {
        if (hours < 0 || hours > 23 || minutes < 0 || minutes > 59) {
            throw new IllegalArgumentException("Invalid time!");
        }
        this.hours = hours;
        this.minutes = minutes;
    }

    @Override
    public int compareTo(TimeOfDay incomingTime) {
        if (incomingTime.hours != this.hours) {
            return Integer.compare(this.hours, incomingTime.hours);
        }
        return Integer.compare(this.minutes, incomingTime.minutes);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TimeOfDay other)) return false;
        return hours == other.hours && minutes == other.minutes;
    }

    @Override
    public int hashCode() {
        return Objects.hash(hours, minutes);
    }

    public int getHours() {
        return hours;
    }

    public int getMinutes() {
        return minutes;
    }
}
