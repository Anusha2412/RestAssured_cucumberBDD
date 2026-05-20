package com.osnet.api.tests.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;


@JsonIgnoreProperties(ignoreUnknown = true)
public class Link {

    @JsonProperty("href")
    private String href;

    @JsonProperty("rel")
    private String rel;

    @JsonProperty("type")
    private String type;

    @JsonProperty("title")
    private String title;

    @JsonProperty("description")
    private String description;

    public String getHref()        { return href; }
    public String getRel()         { return rel; }
    public String getType()        { return type; }
    public String getTitle()       { return title; }
    public String getDescription() { return description; }
}
