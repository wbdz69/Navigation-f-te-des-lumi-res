package Back;


import Back.Graph;
import Back.GeoPoint;
import Back.EuclideanPoint;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Scanner;
import waypoint.EventWaypoint;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author p2405282
 */
public class MyFile {
    private EventWaypoint event;
    private String path;
    private String name;
    private String type;
    private String comment;
    private String dimension;
    private String edge_weight_type;
    private String edge_weight_format;
    private String display_data_type;
    private ArrayList<MyPoint> listePoints;
    //private Graph graph;

    public MyFile(String path, EventWaypoint event) {
        this.path = path;
        this.name = "";
        this.type = "";
        this.comment = "";
        this.dimension = "";
        this.edge_weight_type = "";
        this.edge_weight_format = "";
        this.display_data_type = "";
        this.listePoints = new ArrayList<MyPoint>();
        this.event = event;
        this.load();
        //this.graph = new Graph(this);
    }

    public String getPath() {
        return path;
    }

    /*public Graph getGraph() {
        return graph;
    }*/
    public ArrayList<MyPoint> getListePoints() {
        return listePoints;
    }

    public void setListePoints(ArrayList<MyPoint> points) {
        this.listePoints = points;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public String getDimension() {
        return dimension;
    }

    public void setDimension(String dimension) {
        this.dimension = dimension;
    }

    public String getEdge_weight_type() {
        return edge_weight_type;
    }

    public void setEdge_weight_type(String edge_weight_type) {
        this.edge_weight_type = edge_weight_type;
    }

    public String getEdge_weight_format() {
        return edge_weight_format;
    }

    public void setEdge_weight_format(String edge_weight_format) {
        this.edge_weight_format = edge_weight_format;
    }

    public String getDisplay_data_type() {
        return display_data_type;
    }

    public void setDisplay_data_type(String display_data_type) {
        this.display_data_type = display_data_type;
    }
    public boolean isEUC_2D(){
        return this.edge_weight_type.equals("EUC_2D");
    }
    public boolean isGEO(){
        return this.edge_weight_type.equals("GEO");
    }
    public String toString() {
        String chaine = "the file data is:\nname: "+this.name+"\ntype: "+this.type+"\ncomment: "+this.comment+"\ndimension: "+this.dimension+"\nedge_weight_format: "+this.edge_weight_format+"\nedge_weight_type: "+this.edge_weight_type+"\ndisplay_data_type: "+this.display_data_type+"\nPoint:\n";
        chaine+= "coordinates (x,y)\n";
        for(int i=0;i<this.listePoints.size();i++)
            chaine+=this.listePoints.get(i)+"\n";
        return chaine;
    }
    
    public void load(){
        try {
            FileInputStream file = new FileInputStream("DataTest/" +this.path);
            Scanner scanner = new Scanner(file);  
            boolean text_data = true;
            String line;
            String[] words;
            while (scanner.hasNext()&& text_data){
                line = scanner.nextLine();
                if(!line.equals("NODE_COORD_SECTION")){
                    words = line.split(":");
                    words[0] = words[0].trim();
                    words[1] = words[1].trim();
                    switch(words[0].toLowerCase()){
                        case "name": 
                            this.setName(words[1]);
                            break;
                        case "type": 
                            this.setType(words[1]);
                            break;
                        case "comment": 
                            this.setComment(words[1]);
                            break;
                        case "dimension": 
                            this.setDimension(words[1]);
                            break;
                        case "edge_weight_type": 
                            this.setEdge_weight_type(words[1]);
                            break;
                        case "edge_weight_format": 
                            this.setEdge_weight_format(words[1]);
                            break;
                        case "display_data_type": 
                            this.setDisplay_data_type(words[1]);
                            break;
                    }
                }
                else{
                    text_data = false;
                }
            }
            ArrayList<MyPoint> points = new ArrayList<MyPoint>();
            text_data = true;
            while(scanner.hasNext()&&text_data){
                line = scanner.nextLine();
                if(!line.equals("EOF")){
                    words = line.split(" ");
                    if(words[0].equals("")){
                        if(this.isGEO())
                            points.add(new GeoPoint(Double.parseDouble(words[2]), Double.parseDouble(words[3]), words[1]+" : "+this.path,event));
                        else if (this.isEUC_2D())
                            points.add(new EuclideanPoint(Double.parseDouble(words[2]), Double.parseDouble(words[3]),words[1]+" : "+this.path,event));
                        else{
                            System.out.print("c'est quoi le type de donne c est pas specifier dans le fichier erreur methode load dans class File");
                        }
                    }
                    else{
                        if(this.isGEO())
                            points.add(new GeoPoint(Double.parseDouble(words[1]), Double.parseDouble(words[2]),words[0]+" : "+this.path,event));
                        else if (this.isEUC_2D())
                            points.add(new EuclideanPoint(Double.parseDouble(words[1]), Double.parseDouble(words[2]),words[0]+" : "+this.path,event));
                        else{
                            System.out.print("c'est quoi le type de donne c est pas specifier dans le fichier erreur methode load dans class File");
                        }
                    }
                }
                else{
                    text_data = false;
                }
            }
            scanner.close();    
            this.setListePoints(points);
        }
        catch(Exception e) {
            e.printStackTrace() ;
        }
    }
}
