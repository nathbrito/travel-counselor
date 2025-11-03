import React from 'react';
import { MapTo } from '@adobe/aem-react-editable-components';
require('./Footer.css');

const FooterEditConfig = {
    emptyLabel: 'Footer',
    isEmpty: function (props) {
        return !props;
    }
};

const Footer = (props) => {
    const {
        footerImg,
        copyrightDisclaimer,
        links,
        networkLinks
    } = props;

    return (
        <footer className="footer">
            <div className="footer__section">
                {footerImg && (
                    <img
                        src={footerImg}
                        className='logo-img'
                        alt="logo"
                        height={'40px'}
                    />
                )}

                <div>
                    {copyrightDisclaimer && (
                        <p className="footer__copyright">{copyrightDisclaimer}</p>
                    )}

                    <div>
                        <nav className="footer-nav">
                            <ul>
                                {links.map((link, index) => {
                                    return (
                                        <li><a href={link.path}>{link.title}</a></li>
                                    );
                                })}
                            </ul>
                        </nav>
                    </div>
                </div>
            </div>

            <div className="social-network-links">
                {networkLinks.map((item, index) => {
                    return (
                        <a href={item.networkPath}>
                            <img
                                src={item.networkIcon}
                                alt="network"
                                height={'24px'}
                            />
                        </a>
                    )
                })}
            </div>
        </footer>
    );
};

export default MapTo('travelcounselor/components/footer')(Footer, FooterEditConfig);