package com.gpsproject.chizu.model;
import java.util.Objects;
public class MapNode {
    private double latitude;
    private double longitude;

    public MapNode(double latitude , double longitude){
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public double getLatitude(){
        return latitude;
    }

    public double getLongitude(){
        return longitude;
    }

    @Override
    public boolean equals (Object o){
        if(this ==  o) return true;
        
        if(!(o instanceof MapNode)) return false;
        MapNode other = (MapNode) o;
        return Double.compare(latitude , other.latitude) == 0 && Double.compare(longitude , other.longitude) == 0;

    }

    @Override
    public int hashCode(){
        return Objects.hash(latitude , longitude);
    }

    @Override
    public String toString(){
        return latitude+","+longitude;
    }

}
