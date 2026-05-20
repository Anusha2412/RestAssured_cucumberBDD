package com.osnet.api.tests.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;


@JsonIgnoreProperties(ignoreUnknown = true)
public class Station {

    @JsonProperty("stationId")
    private String stationId;

    @JsonProperty("stationName")
    private String stationName;

    @JsonProperty("ETRS89_X")
    private Double etrs89X;

    @JsonProperty("ETRS89_Y")
    private Double etrs89Y;

    @JsonProperty("ETRS89_Z")
    private Double etrs89Z;

    @JsonProperty("ETRS89_Lat")
    private String etrs89Lat;

    @JsonProperty("ETRS89_Long")
    private String etrs89Long;

    @JsonProperty("ETRS89_H")
    private Double etrs89H;

    @JsonProperty("OSGB36_E")
    private Double osgb36E;

    @JsonProperty("OSGB36_N")
    private Double osgb36N;

    @JsonProperty("ortho_h")
    private Double orthoH;

    @JsonProperty("ortho_Datum")
    private String orthoDatum;

    @JsonProperty("tranModel")
    private String tranModel;

    @JsonProperty("percentageComplete")
    private Integer percentageComplete;

    @JsonProperty("distance")
    private Double distance;

    @JsonProperty("links")
    private List<Link> links;

    //Getters

    public String getStationId()           { return stationId; }
    public String getStationName()         { return stationName; }
    public Double getEtrs89X()             { return etrs89X; }
    public Double getEtrs89Y()             { return etrs89Y; }
    public Double getEtrs89Z()             { return etrs89Z; }
    public String getEtrs89Lat()           { return etrs89Lat; }
    public String getEtrs89Long()          { return etrs89Long; }
    public Double getEtrs89H()             { return etrs89H; }
    public Double getOsgb36E()             { return osgb36E; }
    public Double getOsgb36N()             { return osgb36N; }
    public Double getOrthoH()              { return orthoH; }
    public String getOrthoDatum()          { return orthoDatum; }
    public String getTranModel()           { return tranModel; }
    public Integer getPercentageComplete() { return percentageComplete; }
    public Double getDistance()            { return distance; }
    public List<Link> getLinks()           { return links; }

    @Override
    public String toString() {
        return "Station{stationId='" + stationId + "', stationName='" + stationName + "'}";
    }
}
