package com.travelcounselor.core.models;

import com.adobe.cq.export.json.ComponentExporter;

public interface InfoCard extends ComponentExporter {
    String getTitle();
    String getSubtitle();
}
