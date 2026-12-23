package org.intervals;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/*
    A company has multiple employees working on different tasks.
    Each employee provides their working schedule as a pair of timestamps representing
    when they start and finish their work.
    The manager wants to schedule a team meeting that all employees can attend.
    Given the schedules of all employees, determine whether there is any time when everyone is available simultaneously.
 */
public class EmployeeAvailability {

    public static void main(String[] args) {

        int[][] schedules = {{9, 11},{12, 14},{14, 17}};
        System.out.println(canAllEmployeesAttendTheMeet(schedules));
    }

    private static boolean canAllEmployeesAttendTheMeet(int[][] schedules) {

        // edge case
        if(schedules == null || schedules.length <= 1) return true;

        List<int[]> events = new ArrayList<>();
        for(int[] schedule : schedules){
            events.add(new int[]{schedule[0], -1});
            events.add(new int[]{schedule[1], 1});
        }
        events.sort(Comparator.comparingInt((int[] a) -> a[0]).thenComparing(a -> a[1]));
        int availableEmployees = schedules.length;

        for(int i = 0; i < events.size() - 1; i++){
            int[] event = events.get(i);
            availableEmployees += event[1];
            if(availableEmployees == schedules.length){
                return true;
            }
        }

        return false;
    }
}
