package com.travelcounselor.core.models;

import com.adobe.cq.export.json.ComponentExporter;

import java.util.List;

public interface Header extends ComponentExporter {
    String getHeaderImg();
    String getHeaderTitle();
    List<LinkItem> getLinks();
}