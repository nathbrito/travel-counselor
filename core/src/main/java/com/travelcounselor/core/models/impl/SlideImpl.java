package com.travelcounselor.core.models.impl;

import com.adobe.cq.export.json.ComponentExporter;
import com.adobe.cq.wcm.core.components.models.ListItem;
import com.travelcounselor.core.models.Slide;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

import java.util.Collection;

@Model(
        adaptables = {SlingHttpServletRequest.class},
        adapters = {Slide.class, ComponentExporter.class},
        defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL,
        resourceType = {SlideImpl.RESOURCE_TYPE}
)

public class SlideImpl implements Slide {
    protected static final String RESOURCE_TYPE = "travelcounselor/components/slide";

    @ValueMapValue
    private String title;

    @ValueMapValue
    private String fileReference;

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public String getFileReference() {
        return fileReference;
    }

    @Override
    public String getExportedType() {
        return RESOURCE_TYPE;
    }
}