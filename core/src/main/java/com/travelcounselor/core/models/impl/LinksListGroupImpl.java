package com.travelcounselor.core.models.impl;

import com.adobe.cq.export.json.ComponentExporter;
import com.adobe.cq.export.json.ExporterConstants;
import com.adobe.cq.wcm.style.ComponentStyleInfo;
import com.travelcounselor.core.models.LinksListGroup;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Exporter;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.SlingObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Model(
        adaptables = SlingHttpServletRequest.class,
        adapters = {LinksListGroup.class, ComponentExporter.class},
        resourceType = LinksListGroupImpl.RESOURCE_TYPE,
        defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
@Exporter(name = ExporterConstants.SLING_MODEL_EXPORTER_NAME,
        extensions = ExporterConstants.SLING_MODEL_EXTENSION)
public class LinksListGroupImpl implements LinksListGroup {

    static final String RESOURCE_TYPE = "travelcounselor/components/linkslistgroup";

    @SlingObject
    private Resource resource;

    public String getAppliedCssClassNames() {
        ComponentStyleInfo styleInfo = resource.adaptTo(ComponentStyleInfo.class);
        return styleInfo != null ? styleInfo.getAppliedCssClasses() : "";
    }

    public Map<String, Object> getItems() {
        Map<String, Object> items = new HashMap<>();
        if (resource.hasChildren()) {
            resource.getChildren().forEach(child -> items.put(child.getName(), child.getValueMap()));
        }
        return items;
    }

    public List<String> getItemsOrder() {
        List<String> order = new ArrayList<>();
        if (resource.hasChildren()) {
            resource.getChildren().forEach(child -> order.add(child.getName()));
        }
        return order;
    }

    @Override
    public String getExportedType() {
        return RESOURCE_TYPE;
    }
}
