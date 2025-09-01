package com.gpsproject.chizu.model;

public class RoadSegment {
    private MapNode start;
    private MapNode end;
    private double length;

    public RoadSegment(MapNode start , MapNode  end , double length){
        this.start = start;
        this.end = end;
        this.length = length;
    }

    public MapNode getStart(){
        return start;
    }

    public MapNode getEnd(){
        return end;
    }

    public double getLength(){
        return length;
    }

    @Override
    public String toString(){
        return "Road from "+start+" to "+end+" of length "+length+".";
    }
}
