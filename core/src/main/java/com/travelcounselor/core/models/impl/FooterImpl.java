package com.travelcounselor.core.models.impl;

import com.adobe.cq.export.json.ComponentExporter;
import com.adobe.cq.export.json.ExporterConstants;
import com.travelcounselor.core.models.Footer;
import com.travelcounselor.core.models.LinkItem;
import com.travelcounselor.core.models.NetworkLinkItem;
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
        adapters = {Footer.class, ComponentExporter.class},
        resourceType = FooterImpl.RESOURCE_TYPE,
        defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)

@Exporter(
    name = ExporterConstants.SLING_MODEL_EXPORTER_NAME,
    extensions = ExporterConstants.SLING_MODEL_EXTENSION
)

public class FooterImpl implements Footer, ComponentExporter {
    static final String RESOURCE_TYPE = "travelcounselor/components/footer";

    @SlingObject
    Resource resource;

    @ValueMapValue
    private String footerImg;

    @ValueMapValue
    private String copyrightDisclaimer;

    @ChildResource
    private List<LinkItem> links;

    @ChildResource
    private List<NetworkLinkItem> networkLinks;

    @Override
    public String getFooterImg() {
        return footerImg;
    }

    @Override
    public String getCopyrightDisclaimer() {
        return copyrightDisclaimer;
    }

    @Override
    public List<LinkItem> getLinks() {
        return links;
    }

    @Override
    public List<NetworkLinkItem> getNetworkLinks() {
        return networkLinks;
    }

    @Override
    public String getExportedType() {
        return RESOURCE_TYPE;
    }
}