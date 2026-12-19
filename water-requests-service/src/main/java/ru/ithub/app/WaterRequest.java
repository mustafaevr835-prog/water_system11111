package ru.ithub.app;

import jakarta.persistence.*;

@Entity
@Table(name = "water_requests")
public class WaterRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "client_id", nullable = false)
    private Long clientId;

    @Column(nullable = false)
    private String address;

    @Column(name = "water_type")
    private String waterType;

    private Double volume;

    private Boolean done;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getClientId() { return clientId; }
    public void setClientId(Long clientId) { this.clientId = clientId; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getWaterType() { return waterType; }
    public void setWaterType(String waterType) { this.waterType = waterType; }

    public Double getVolume() { return volume; }
    public void setVolume(Double volume) { this.volume = volume; }

    public Boolean getDone() { return done; }
    public void setDone(Boolean done) { this.done = done; }
}
