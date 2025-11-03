import React from "react";
import { MapTo } from "@adobe/aem-react-editable-components";

const SearchInputEditConfig = {
  emptyLabel: 'SearchInput',
  isEmpty: false
}

const SearchInput = () => {
  return (
    <div>
        search input aqui
    </div>
  );
};

export default MapTo('travelcounselor/components/searchinput')(SearchInput, SearchInputEditConfig);