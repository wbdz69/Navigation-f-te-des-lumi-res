/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package InterfaceGraphique;

import Back.MyPoint;
import java.util.ArrayList;

/**
 *
 * @author alexy
 */
public class Alghorithme {
    private String name;
    private ArrayList<MyPoint> circuit;
    private double walkingTime;
    private long distance;
    private String hourFinal;
    private String duration;

    public Alghorithme(String name, ArrayList<MyPoint> circuit, double walkingTime, long distance, String hourFinal, String duration) {
        this.name = name;
        this.circuit = circuit;
        this.walkingTime = walkingTime;
        this.distance = distance;
        this.hourFinal = hourFinal;
        this.duration = duration;
    }

    public String getName() {
        return name;
    }

    public ArrayList<MyPoint> getCircuit() {
        return circuit;
    }

    public double getWalkingTime() {
        return walkingTime;
    }

    public long getDistance() {
        return distance;
    }

    public String getHourFinal() {
        return hourFinal;
    }

    public String getDuration() {
        return duration;
    }
    public int compareTo(Alghorithme other) {
        return Double.compare(this.distance, other.distance);
    }
    public String toString(){
        return "nom: "+name+"/distance: "+distance;
    }
}
