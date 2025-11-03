package com.travelcounselor.core.models.impl;

import com.adobe.cq.export.json.ComponentExporter;
import com.adobe.cq.export.json.ExporterConstants;
import com.travelcounselor.core.models.Header;
import com.travelcounselor.core.models.LinkItem;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Exporter;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ChildResource;
import org.apache.sling.models.annotations.injectorspecific.SlingObject;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

import java.util.List;

@Model(
        adaptables = SlingHttpServletRequest.class,
        adapters = {Header.class, ComponentExporter.class},
        resourceType = HeaderImpl.RESOURCE_TYPE,
        defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)

@Exporter(
    name = ExporterConstants.SLING_MODEL_EXPORTER_NAME,
    extensions = ExporterConstants.SLING_MODEL_EXTENSION
)

public class HeaderImpl implements Header, ComponentExporter {
    static final String RESOURCE_TYPE = "travelcounselor/components/header";

    @SlingObject
    Resource resource;

    @ValueMapValue
    private String headerImg;

    @ValueMapValue
    private String headerTitle;

    @ChildResource
    private List<LinkItem> links;

    @Override
    public String getHeaderImg() {
        return headerImg;
    }

    @Override
    public String getHeaderTitle() {
        return headerTitle;
    }

    @Override
    public List<LinkItem> getLinks() {
        return links;
    }

    @Override
    public String getExportedType() {
        return RESOURCE_TYPE;
    }
}