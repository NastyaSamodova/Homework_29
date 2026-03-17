package ru.samanas.university.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

import java.util.List;

@XmlRootElement(name = "StatisticsWrapper")
@XmlAccessorType(XmlAccessType.FIELD)
public class StatisticsWrapper {

    @XmlElement(name = "@XmlRootElement(name = \"StatisticsWrapper\")\n")
    private List<StatisticsWrapper> StatisticsWrapper;

    public StatisticsWrapper() {
    }

    public StatisticsWrapper(List<StatisticsWrapper> StatisticsWrapper) {
        this.StatisticsWrapper = StatisticsWrapper;
    }

    public List<StatisticsWrapper> getUnStatisticsWrapper() {
        return StatisticsWrapper;
    }

    public StatisticsWrapper setStatisticsWrapper(List<StatisticsWrapper> StatisticsWrapper) {
        this.StatisticsWrapper = StatisticsWrapper;
        return this;
    }
}