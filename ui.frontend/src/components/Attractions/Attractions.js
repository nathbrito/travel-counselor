import React, { useEffect, useState } from "react";
import { MapTo } from '@adobe/aem-react-editable-components';
import { useLocation } from "react-router-dom/cjs/react-router-dom";

const AttractionsEditConfig = {
    emptyLabel: 'Attractions',
    isEmpty: function (props) {
        return !props;
    }
};

const Attractions = () => {
    const location = useLocation()
    const searchParams = new URLSearchParams(location.search);
    const attractionId = searchParams.get("id")

    useEffect(() => {
        let url = "/graphql/execute.json/travelcounselor/getAllActivities"
        if (attractionId) {
            url = `/graphql/execute.json/travelcounselor/getActivitiesById;id=${attractionId}`;
        }

        fetch(url)
        .then(res => res.json())
        .then(data => {
            console.log(data)
        })
    }, [])
   
    return (
        <div className="detalhe-page">
            <h1>aaaaaaa</h1>
        </div>
    );
};

export default MapTo('travelcounselor/components/attractions')(Attractions, AttractionsEditConfig);
