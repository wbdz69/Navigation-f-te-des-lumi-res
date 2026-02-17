package Back;

import Map.Map;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.Stack;
import org.jxmapviewer.viewer.GeoPosition;


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author p2405282
 */
public class Graph {

    private final ArrayList<MyPoint> points;
    private double[][] matrix;

    public Graph() {
        points = new ArrayList<>();
        matrix = new double[0][0];
    }

    public Graph(ArrayList<MyPoint> points) {
        this.points = new ArrayList<>(points);
        updateMatrix();
    }

    public Graph(MyFile f) {
        points = new ArrayList<>();
        matrix = new double[0][0];
        this.addPoint(f.getListePoints());
    }

    public ArrayList<MyPoint> getPoints() {
        return points;
    }

    public double[][] getMatrix() {
        return matrix;
    }

    public void addPoint(MyPoint p) {
        points.add(p);
        updateMatrix();
    }

    public void addPoint(ArrayList<MyPoint> p) {
        for (MyPoint i : p) {
            points.add(i);
        }
        updateMatrix();
    }

    public void removePoint(int index) {
        if (index >= 0 && index < points.size()) {
            points.remove(index);
            updateMatrix();

        } else {
            System.out.println("Index invalide !");
        }
    }

    private void updateMatrix() {
        int n = this.points.size();
        double[][] newMatrix = new double[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j) {
                    newMatrix[i][j] = 0;
                } else {
                    newMatrix[i][j] = this.points.get(i).calcDistance(this.points.get(j));
                }
            }
        }

        this.matrix = newMatrix;
    }

    @Override
    public String toString() {
        String chaine = "";

        for (int i = 0; i < this.points.size(); i++) {
            for (int j = 0; j < this.points.size(); j++) {
                chaine += this.matrix[i][j] + "\t|";
            }
            chaine += "\n";
        }

        return chaine;
    }

    public ArrayList<MyPoint> algorithmRandomCircuit() {
        ArrayList<MyPoint> pointsNotVisited = new ArrayList<MyPoint>();
        ArrayList<MyPoint> circuit = new ArrayList<MyPoint>();

        for (MyPoint p : this.points) {
            pointsNotVisited.add(p);
        }

        while (!pointsNotVisited.isEmpty()) {
            int nbRandom = (int) (Math.random() * pointsNotVisited.size());
            circuit.add(pointsNotVisited.remove(nbRandom));
        }

        circuit.add(circuit.get(0));
        return circuit;
    }

    public ArrayList<MyPoint> algorithmGreedyCircuit() {
        ArrayList<MyPoint> circuitMin = algorithmGreedyCircuit(0);
        double minDistance = MyPoint.calcDistancePath(circuitMin);
        long t1 = System.nanoTime();
        long t2 = System.nanoTime();
        int i = 1;
        while (i < this.points.size() && (t2 - t1) / 1_000_000_000.0 < 10) {
            ArrayList<MyPoint> circuit = algorithmGreedyCircuit(i);
            double curentDistance = MyPoint.calcDistancePath(circuit);

            if (curentDistance < minDistance) {
                circuitMin = circuit;
                minDistance = curentDistance;
            }
            t2 = System.nanoTime();
            i++;
        }

        return circuitMin;
    }

    public ArrayList<MyPoint> algorithmGreedyCircuit(int indexFirst) {
        if (indexFirst >= this.points.size()) {
            return null;
        }

        ArrayList<MyPoint> pointsNotVisited = new ArrayList<MyPoint>(this.points);
        ArrayList<MyPoint> circuit = new ArrayList<MyPoint>();

        circuit.add(pointsNotVisited.remove(indexFirst));

        while (!pointsNotVisited.isEmpty()) {
            MyPoint last = circuit.get(circuit.size() - 1);
            MyPoint closest = pointsNotVisited.get(0);
            double minDist = last.calcDistance(closest);

            for (int i = 1; i < pointsNotVisited.size(); i++) {
                MyPoint candidate = pointsNotVisited.get(i);
                double dist = last.calcDistance(candidate);

                if (dist < minDist) {
                    closest = candidate;
                    minDist = dist;
                }
            }

            circuit.add(closest);
            pointsNotVisited.remove(closest);
        }

        circuit.add(circuit.get(0));
        return circuit;
    }

    public ArrayList<MyPoint> algorithmInsertionCircuit() {
        ArrayList<MyPoint> circuitMin = algorithmInsertionCircuit(0);
        double distance = MyPoint.calcDistancePath(circuitMin);
        long t1 = System.nanoTime();
        long t2 = System.nanoTime();
        int i = 1;
        while (i < this.points.size() && (t2 - t1) / 1_000_000_000.0 < 10) {
            ArrayList<MyPoint> circuit = algorithmInsertionCircuit(i);
            double curentDistance = MyPoint.calcDistancePath(circuit);

            if (curentDistance < distance) {
                circuitMin = circuit;
                distance = curentDistance;
            }
            t2 = System.nanoTime();
            i++;
        }

        return circuitMin;
    }

    public ArrayList<MyPoint> algorithmInsertionCircuit(int indexFirst) {
        if (indexFirst >= this.points.size()) {
            return null;
        }

        ArrayList<MyPoint> pointsNotVisited = new ArrayList<MyPoint>(this.points);
        ArrayList<MyPoint> circuit = new ArrayList<MyPoint>();

        circuit.add(pointsNotVisited.remove(indexFirst));
        circuit.add(circuit.get(0));

        while (!pointsNotVisited.isEmpty()) {
            MyPoint next = pointsNotVisited.get(0);
            int bestIndex = 1;
            double distanceMin = Double.MAX_VALUE;

            for (int i = 0; i < circuit.size() - 1; i++) {
                MyPoint a = circuit.get(i);
                MyPoint b = circuit.get(i + 1);
                double curentDistance = a.calcDistance(next) + next.calcDistance(b) - a.calcDistance(b);

                if (curentDistance < distanceMin) {
                    distanceMin = curentDistance;
                    bestIndex = i + 1;
                }
            }

            circuit.add(bestIndex, pointsNotVisited.remove(0));
        }

        return circuit;
    }

/*    public ArrayList<MyPoint> nearestNeighbor(int initialPoint) {
        int n = points.size();
        if (n <= 2) {                         // cas trivial
            ArrayList<MyPoint> trivial = new ArrayList<>(points);
            if (n == 2) {
                trivial.add(points.get(0)); // fermer le circuit
            }
            return trivial;
        }

        // ----- paramètres dynamiques -----
        //int K = Math.min(50, n - 1);
        int K = n-1;
        // ----- distances déjà dans this.matrix -----
        double[][] dist = this.matrix;

        // ----- liste de candidats -----
        int[][] candidates = new int[n][K];
        for (int i = 0; i < n; i++) {
            final int finalI = i;             // i capturé dans la lambda
            Integer[] idx = new Integer[n];
            for (int j = 0; j < n; j++) {
                idx[j] = j;
            }
            Arrays.sort(idx, Comparator.comparingDouble(j -> dist[finalI][j]));//explique ces methode
            for (int k = 0; k < K; k++) {
                candidates[i][k] = idx[k + 1]; // +1 pour sauter lui-même
            }
        }
        //pour chaque sommet on prend les k plus proche voisin
        // ----- tour initial nearest-neighbor -----
        int[] tour = new int[n + 1];
        boolean[] visited = new boolean[n];
        int current = 0;
        tour[0] = 0;
        visited[0] = true;
        for (int step = 1; step < n; step++) {
            int next = -1;
            double best = Double.MAX_VALUE;
            // candidats rapides
            for (int k = 0; k < K && next == -1; k++) {
                int cand = candidates[current][k];
                if (!visited[cand] && dist[current][cand] < best) {
                    best = dist[current][cand];
                    next = cand;
                }
            }
            // au cas où tous déjà visités
            if (next == -1) {
                for (int j = 0; j < n; j++) {
                    if (!visited[j] && dist[current][j] < best) {
                        best = dist[current][j];
                        next = j;
                    }
                }
            }
            tour[step] = next;
            visited[next] = true;
            current = next;
        }
        tour[n] = tour[0];                    // fermer le circuit
        ArrayList<MyPoint> res = new ArrayList<>(n + 1);
        for (int idx : tour) {
            res.add(points.get(idx));
        }
        return res;

    }*/
    
    public ArrayList<MyPoint> algorithm2Opt(ArrayList<MyPoint> initialTour) {
        int n = initialTour.size();
        if (n <= 2) return new ArrayList<>(initialTour);

        // Crée une copie du tour initial en indices
        int[] tour = new int[n + 1];
        for (int i = 0; i < n; i++) {
            tour[i] = points.indexOf(initialTour.get(i));
        }
        tour[n] = tour[0];  // fermer le circuit

        // Distance matrix
        double[][] dist = this.matrix;

        int maxNoImprove = 20, noImprove = 0, nbiteration = 0;
        int maxIterations = 10000;

        while (noImprove < maxNoImprove && nbiteration < maxIterations) {
            nbiteration++;
            boolean improved = false;

            for (int i = 0; i < n - 1 && !improved; i++) {
                for (int j = i + 2; j < n && !improved; j++) {
                    if (j == i + 1 || (i == 0 && j == n - 1)) continue;

                    int a = tour[i], b = tour[i + 1];
                    int c = tour[j], d = tour[j + 1];

                    double delta = (dist[a][c] + dist[b][d]) - (dist[a][b] + dist[c][d]);
                    if (delta < 0) {
                        reverseSegment(tour, i + 1, j);
                        improved = true;
                    }
                }
            }
            if (improved) 
                noImprove = 0;
            else 
                noImprove++;
        }

        // Convert back to MyPoint
        ArrayList<MyPoint> result = new ArrayList<>(n + 1);
        for (int idx : tour) {
            result.add(points.get(idx));
        }

        return result;
    }

    private static void reverseSegment(int[] tour, int i, int j) {
        if(i>j){
            int a=i;
            i=j;
            j=a;
        }
        while (i < j) {
            int tmp = tour[i];
            tour[i] = tour[j];
            tour[j] = tmp;
            i++;
            j--;
        }
    }
}
