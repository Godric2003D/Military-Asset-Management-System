package com.military.assetmanagement.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "bases")
public class Base {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    private String location;
    private String commanderName;
    private Double distanceFromHQ;

    @OneToMany(mappedBy = "sourceBase", cascade = CascadeType.ALL)
    @JsonManagedReference(value = "request-source-base")
    private List<Request> outgoingRequests;

    @OneToMany(mappedBy = "destBase", cascade = CascadeType.ALL)
    @JsonManagedReference(value = "request-dest-base")
    private List<Request> incomingRequests;

    public Base() {}

    public Base(String name, String location, String commanderName, Double distanceFromHQ) {
        this.name = name;
        this.location = location;
        this.commanderName = commanderName;
        this.distanceFromHQ = distanceFromHQ;
    }


    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getCommanderName() {
        return commanderName;
    }

    public void setCommanderName(String commanderName) {
        this.commanderName = commanderName;
    }

    public Double getDistanceFromHQ() {
        return distanceFromHQ;
    }

    public void setDistanceFromHQ(Double distanceFromHQ) {
        this.distanceFromHQ = distanceFromHQ;
    }

    public List<Request> getOutgoingRequests() {
        return outgoingRequests;
    }

    public void setOutgoingRequests(List<Request> outgoingRequests) {
        this.outgoingRequests = outgoingRequests;
    }

    public List<Request> getIncomingRequests() {
        return incomingRequests;
    }

    public void setIncomingRequests(List<Request> incomingRequests) {
        this.incomingRequests = incomingRequests;
    }
}
