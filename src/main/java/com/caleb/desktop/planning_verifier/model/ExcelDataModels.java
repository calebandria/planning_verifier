package com.caleb.desktop.planning_verifier.model;

import javafx.beans.property.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Setter
@Getter
public class ExcelDataModels {
    private final StringProperty activityName = new SimpleStringProperty(); // the same as the name of the sheet in the excel file
    private final IntegerProperty agentId = new SimpleIntegerProperty(); // the same as the id of the agent in the csv file
    private final ObjectProperty<LocalDate> dayOfWork = new SimpleObjectProperty<>();
    private final ObjectProperty<LocalTime> startTime = new SimpleObjectProperty<>();
    private final ObjectProperty<LocalTime> endTime = new SimpleObjectProperty<>();
    private final ObjectProperty<OffWork> offWorkStatus = new SimpleObjectProperty<>();

    public ExcelDataModels(String activityName, int agentId, LocalDate dayOfWork, LocalTime startTime, LocalTime endTime, OffWork offWorkStatus) {
        this.activityName.set(activityName);
        this.agentId.set(agentId);
        this.dayOfWork.set(dayOfWork);
        this.startTime.set(startTime);
        this.endTime.set(endTime);
        this.offWorkStatus.set(offWorkStatus);
    }

}
