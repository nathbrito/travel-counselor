package com.travelcounselor.core.models;

import com.adobe.cq.export.json.ComponentExporter;

public interface Carousel extends ComponentExporter {
    String getContentType();
    Boolean getAutoplay();
    Integer getDelay();
    String getTitle();
    String getText();
}