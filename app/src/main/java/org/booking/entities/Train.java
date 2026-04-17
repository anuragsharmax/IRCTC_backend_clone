package org.booking.entities;
import java.util.*;
import javax.swing.*;
import java.sql.Time;

public class Train {
    private String trainId;
    private String trainNo;
    private List<List<Integer>>seats;
    private Map<String, Time>stationTimes;
    private List<String>stations;
}
