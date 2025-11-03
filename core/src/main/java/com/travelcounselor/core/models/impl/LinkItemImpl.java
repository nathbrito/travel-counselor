package com.travelcounselor.core.models.impl;

import com.travelcounselor.core.models.LinkItem;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

@Model(
        adaptables = Resource.class,
        adapters = LinkItem.class,
        defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
public class LinkItemImpl implements LinkItem {
    @ValueMapValue
    private String title;

    @ValueMapValue
    private String path;

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public String getPath() {
        return path;
    }
}
