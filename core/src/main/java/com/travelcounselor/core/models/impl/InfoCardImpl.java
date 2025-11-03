package com.travelcounselor.core.models.impl;

import com.adobe.cq.export.json.ComponentExporter;
import com.adobe.cq.export.json.ExporterConstants;
import com.adobe.cq.wcm.style.ComponentStyleInfo;
import com.travelcounselor.core.models.InfoCard;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Exporter;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.SlingObject;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

import static java.util.Objects.requireNonNull;

@Model(
        adaptables = SlingHttpServletRequest.class,
        adapters = {InfoCard.class, ComponentExporter.class},
        resourceType = InfoCardImpl.RESOURCE_TYPE,
        defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)

@Exporter(
        name = ExporterConstants.SLING_MODEL_EXPORTER_NAME,
        extensions = ExporterConstants.SLING_MODEL_EXTENSION
)

public class InfoCardImpl implements InfoCard, ComponentExporter {
    static final String RESOURCE_TYPE = "travelcounselor/components/infocard";

    @ValueMapValue
    private String title;

    @ValueMapValue
    private String subtitle;

    @SlingObject
    Resource resource;

    public String getAppliedCssClassNames() {
        ComponentStyleInfo styleInfo = requireNonNull(this.resource.adaptTo(ComponentStyleInfo.class));
        return styleInfo.getAppliedCssClasses();
    }

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public String getSubtitle() {
        return subtitle;
    }

    @Override
    public String getExportedType() {
        return RESOURCE_TYPE;
    }
}
