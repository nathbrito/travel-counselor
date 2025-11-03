package com.travelcounselor.core.models.impl;

import com.adobe.cq.export.json.ComponentExporter;
import com.adobe.cq.export.json.ExporterConstants;
import com.adobe.cq.wcm.core.components.models.ListItem;
import com.adobe.cq.wcm.style.ComponentStyleInfo;
import com.travelcounselor.core.models.LinksList;
import com.adobe.cq.wcm.core.components.models.List;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Exporter;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.Via;
import org.apache.sling.models.annotations.injectorspecific.Self;
import org.apache.sling.models.annotations.injectorspecific.SlingObject;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;
import org.apache.sling.models.annotations.via.ResourceSuperType;

import java.util.Collection;

import static java.util.Objects.requireNonNull;

@Model(
        adaptables = SlingHttpServletRequest.class,
        adapters = {LinksList.class, ComponentExporter.class},
        resourceType = LinksListImpl.RESOURCE_TYPE,
        defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)

@Exporter(name = ExporterConstants.SLING_MODEL_EXPORTER_NAME,
        extensions = ExporterConstants.SLING_MODEL_EXTENSION)

public class LinksListImpl implements LinksList {
    static final String RESOURCE_TYPE = "travelcounselor/components/linkslist";

    @Self
    @Via(type = ResourceSuperType.class)
    private List delegate;

    @SlingObject
    private Resource resource;

    public String getAppliedCssClassNames() {
        ComponentStyleInfo styleInfo = requireNonNull(this.resource.adaptTo(ComponentStyleInfo.class));
        return styleInfo.getAppliedCssClasses();
    }

    @ValueMapValue
    private String linksCategory;

    @Override
    public String getLinksCategory() {
        return linksCategory;
    }

    // Core component method to get the links authored
    @Override
    public Collection<ListItem> getListItems() {
        return delegate != null ? delegate.getListItems() : null;
    }

    @Override
    public String getExportedType() {
        return RESOURCE_TYPE;
    }
}
