package com.travelcounselor.core.models.impl;

import com.adobe.cq.export.json.ComponentExporter;
import com.adobe.cq.export.json.ExporterConstants;
import com.adobe.cq.wcm.style.ComponentStyleInfo;
import com.travelcounselor.core.models.Carousel;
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
        adapters = {Carousel.class, ComponentExporter.class},
        resourceType = CarouselImpl.RESOURCE_TYPE,
        defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)

@Exporter(name = ExporterConstants.SLING_MODEL_EXPORTER_NAME,
        extensions = ExporterConstants.SLING_MODEL_EXTENSION)

public class CarouselImpl implements Carousel, ComponentExporter {
    static final String RESOURCE_TYPE = "travelcounselor/components/carousel";

    @SlingObject
    Resource resource;

    public String getAppliedCssClassNames() {
        ComponentStyleInfo styleInfo = requireNonNull(this.resource.adaptTo(ComponentStyleInfo.class));
        return styleInfo.getAppliedCssClasses();
    }

    @ValueMapValue
    private String title;

    @ValueMapValue
    private String text;

    @ValueMapValue
    private Boolean autoplay;

    @ValueMapValue
    private Integer delay;

    @ValueMapValue
    private String contentType;

    @Override
    public String getExportedType() {
        return RESOURCE_TYPE;
    }

    @Override
    public String getContentType() {
        return contentType;
    }

    @Override
    public Boolean getAutoplay() {
        return autoplay;
    }

    @Override
    public Integer getDelay() {
        return delay;
    }

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public String getText() {
        return text;
    }
}
