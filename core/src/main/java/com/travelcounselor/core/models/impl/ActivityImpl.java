package com.travelcounselor.core.models.impl;

import com.travelcounselor.core.models.Activity;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

@Model(
        adaptables = Resource.class,
        adapters = Activity.class,
        defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)

public class ActivityImpl implements Activity {
    @ValueMapValue
    private String title;

    @ValueMapValue
    private String city;

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public String getCity() {
        return city;
    }
}
