import React from 'react';
import { MapTo } from '@adobe/aem-react-editable-components';
require('./LinksList.css');

const LinksListEditConfig = {
    emptyLabel: 'LinksList',
    isEmpty: function () {
        return false;
    }
};

const LinksList = (props) => {
    const {
        linksCategory = "linkscategory",
        listItems = [],
    } = props

    return (
        <nav className="links-list-nav">
            <h3>{linksCategory}</h3>
            <ul>
                {listItems?.map((link, index) => {
                    return (
                        <li><a href={link.path}>{link.title}</a></li>
                    );
                })}
            </ul>
        </nav>
    );
}

export default MapTo('travelcounselor/components/linkslist')(LinksList, LinksListEditConfig);