package org.example.MAPPING.OneToOne.Example2;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Engine {
    @Id
    private int eid;
    private String eType;

    public String geteType() {
        return eType;
    }

    public void seteType(String eType) {
        this.eType = eType;
    }

    public int getEid() {
        return eid;
    }

    public void setEid(int eid) {
        this.eid = eid;
    }
}
