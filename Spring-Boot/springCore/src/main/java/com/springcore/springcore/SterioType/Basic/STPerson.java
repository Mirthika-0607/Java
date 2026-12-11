package com.springcore.springcore.SterioType.Basic;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("stPers") // if ("stPers") is used then the id for this is stPers if i doesnt used this the id name is STPerson
public class STPerson {
    @Value("101")
    private int id;
    @Value("Mirr")
    private String name;

    @Override
    public String toString() {
        return "STPerson{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
