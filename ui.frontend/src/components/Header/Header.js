import React from 'react';
import { MapTo } from '@adobe/aem-react-editable-components';
require('./Header.css');

const HeaderEditConfig = {
    emptyLabel: 'Header',
    isEmpty: function () {
        return false;
    }
};

const Header = (props) => {
    const {
        headerImg,
        headerTitle,
        links
    } = props

    return (
        <header className="header">
            <div className="header-logo">
                {headerImg && (
                    <img 
                        src={headerImg}
                        className="logo-image"
                        alt={headerTitle}
                        height={'40px'}
                    />
                )}
                
                <span className="header-logo-text fw-bold text-brand">{ headerTitle }</span>
            </div>
            <nav className="site-navigation">
                <ul>
                    {links.map((link, index) => {
                        return (
                            <li className="text-brand fw-bold"><a href={link.path}>{link.title}</a></li>
                        );
                    })}
                </ul>
            </nav>
        </header>
    );
}

export default MapTo('travelcounselor/components/header')(Header, HeaderEditConfig);