package com.travelcounselor.core.models.impl;

import com.travelcounselor.core.models.SearchInput;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;

@Model(
        adaptables = Resource.class,
        adapters = SearchInput.class,
        defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL,
        resourceType = {SeachInputImpl.RESOURCE_TYPE}
)

public class SeachInputImpl implements SearchInput {
    protected static final String RESOURCE_TYPE = "travelcounselor/components/searchinput";

    @Override
    public String getExportedType() {
        return RESOURCE_TYPE;
    }
}
