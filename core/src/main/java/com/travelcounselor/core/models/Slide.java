package com.travelcounselor.core.models;

import com.adobe.cq.export.json.ComponentExporter;

public interface Slide extends ComponentExporter {
    String getTitle();
    String getFileReference();
}
