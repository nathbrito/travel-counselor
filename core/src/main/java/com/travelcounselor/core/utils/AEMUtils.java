package com.travelcounselor.core.utils;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.api.resource.ValueMap;
import org.json.JSONArray;
import org.json.JSONObject;
import java.util.*;

public class AEMUtils {
    /**
     * Gets the hierarchical property from a parent when the page doesnt have the property.
     *
     * @param currentPage
     * @param propertyName
     * @param propertyClass Type of the property
     * @return The value of the property
     */

    public static String getAllMultifieldPropertiesAsJsonString(String parentProperty) {
        return "aaaaaaa";
        //JSONArray array = new JSONArray();

        //if (resource != null && resource.getChild(parentProperty) != null) {
          //  Iterator<Resource> pathIterator = resource.getChild(parentProperty).getChildren().iterator();

            //while (pathIterator.hasNext()) {
              //  ValueMap props = pathIterator.next().getValueMap();
                //HashMap<String, Object> propsForItem = new HashMap<>();

                //for (Map.Entry<String, Object> prop : props.entrySet()) {
                  //  propsForItem.put(prop.getKey(), prop.getValue());
                //}

                //array.put(new JSONObject(propsForItem));
            //}

            //return array.toString();
        //}

        //return null;
    }
}

