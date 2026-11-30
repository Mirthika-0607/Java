package org.example.MAPPING.OneToOne.Example1;

import org.hibernate.annotations.DynamicInsert;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
@DynamicInsert
public class Battery {
    @Id
    private int id;
    private int mah;
    private int duration;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getMah() {
        return mah;
    }

    public void setMah(int mah) {
        this.mah = mah;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }
}
