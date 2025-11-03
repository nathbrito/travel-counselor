import React from 'react';
import {
  MapTo
} from '@adobe/aem-react-editable-components';
import LinksList from '../LinksList/LinksList';

const LinksListGroup = (props) => {
  const { appliedCssClassNames = "" } = props;

  return (
    <div className={`links-list-group ${appliedCssClassNames || ''}`}>
      <LinksList />
    </div>
  );
};

const LinksListGroupConfig = {
  emptyLabel: 'Links List Group',
  isEmpty: function (props) {
    return false;
  }
};

export default MapTo('travelcounselor/components/linkslistgroup')(
  LinksListGroup,
  LinksListGroupConfig
);
