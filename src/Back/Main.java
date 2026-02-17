package Back;

import Back.Graph;
import Back.GeoPoint;
import Back.EuclideanPoint;
import Map.EucliMap;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Scanner;


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author alexy
 */
public class Main {
    public static void main(String[] args) {
        //EucliMap m = new EucliMap();
        MyFile file = new MyFile("points1000.txt",null);
        Graph g = new Graph(file);
        long t1;
        long t2;
        /*// Random
        System.out.println("Début algorithme Random");
        t1 = System.nanoTime();
        ArrayList<MyPoint> tourRandom = g.algorithmRandomCircuit();
        t2 = System.nanoTime();
        
        System.out.println("Fin Random | Temps : " + (t2 - t1)/1_000_000_000.0 + " s"+" / Distance: "+MyPoint.calcDistancePath(tourRandom));

        // Greedy
        System.out.println("Début algorithme Greedy");
        t1 = System.nanoTime();
        ArrayList<MyPoint> tourGreedy = g.algorithmGreedyCircuit();
        t2 = System.nanoTime();
        System.out.println("Fin Greedy | Temps : " + (t2 - t1)/1_000_000_000.0 + " s"+" / Distance: "+MyPoint.calcDistancePath(tourGreedy));

        // Insertion
        System.out.println("Début algorithme Insertion");
        t1 = System.nanoTime();
        ArrayList<MyPoint> tourInsertion = g.algorithmInsertionCircuit();
        t2 = System.nanoTime();
        System.out.println("Fin Insertion | Temps : " + (t2 - t1)/1_000_000_000.0 + " s"+" / Distance: "+MyPoint.calcDistancePath(tourInsertion));
*/
        // Lin-Kernighan Heuristic
        System.out.println("Début algorithme Lin-Kernighan Heuristic: ");
        t1 = System.nanoTime();
        ArrayList<MyPoint> tourLK = g.algorithm2Opt(g.algorithmGreedyCircuit());
        t2 = System.nanoTime();
        System.out.println("Fin Lin-Kernighan | Temps : " + (t2 - t1)/1_000_000_000.0 + " s"+" / Distance: "+MyPoint.calcDistancePath(tourLK));
        
        
    }
        //test point
        /*MyPoint p1 = new EuclideanPoint(3600, 2300,0);
        MyPoint p4 = new EuclideanPoint(3100, 3300,1);
        MyPoint p2 = new GeoPoint(45.45, 4.49,2);
        MyPoint p3 = new GeoPoint(45.46, 4.51,3);
        System.out.println(p1);
        System.out.println(p2);
        System.out.println("Distance entre les points: " + p3.calcDistance(p2) + " km");
        System.out.println("Distance entre les points: " + p1.calcDistance(p4) + " km");
        System.out.println("distance entre les point(38.24,20.42) et (39.57,26.15)"+new GeoPoint(38.24,20.42,4).calcDistance(new GeoPoint(39.57,26.15,5)));
        
        //test graphe
        Graph g = new Graph();
        g.addPoint(EuclideanPoint.randomPoint(15));
        System.out.println(g);
        ArrayList<MyPoint> points = g.algorithmInsertionCircuit();
        System.out.println(points);
        
        //test graphe+fichier
        MyFile file = new MyFile("DataTest/test8.txt");
        System.out.println(file);
       // System.out.println(file.getGraph());
        //ArrayList<MyPoint> points2 = file.getGraph().algorithmInsertionCircuit();
        //System.out.println("la distance du circuit est de "+file.getGraph().circuitDistance(points2)+"km");
    }*/
    

}
