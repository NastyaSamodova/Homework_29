package ru.samanas.university.model;

import jakarta.xml.bind.annotation.*;
import java.util.List;

@XmlRootElement(name = "Universities")
@XmlAccessorType(XmlAccessType.FIELD)
public class Universities {

    @XmlElement(name = "Universities")
    private List<Universities> Universities;

    public Universities() {
    }

    public Universities(List<Universities> Universities) {
        this.Universities = Universities;
    }

    public List<Universities> getUniversities() {
        return Universities;
    }

    public Universities setUniversities(List<Universities> Universities) {
        this.Universities = Universities;
        return this;
    }
}