package com.travelcounselor.core.models.impl;

import com.travelcounselor.core.models.NetworkLinkItem;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

@Model(
        adaptables = Resource.class,
        adapters = NetworkLinkItem.class,
        defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
public class NetworkLinkItemImpl implements NetworkLinkItem {
    @ValueMapValue
    private String networkIcon;

    @ValueMapValue
    private String networkPath;


    @Override
    public String getNetworkIcon() {
        return networkIcon;
    }

    @Override
    public String getNetworkPath() {
        return networkPath;
    }
}
