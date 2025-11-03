import React from "react";
import { MapTo } from '@adobe/aem-react-editable-components';
require('./Slide.css');

const SlideEditConfig = {
    emptyLabel: 'Slide',
    isEmpty: function (props) {
        return !props;
    }
};


const Slide = (props) => {
    const {
        slideInfo,
        title,
        text
    } = props;

    return (
        <div className="slide">
                <a href={slideInfo.targetLink}>
                    <img
                        src={slideInfo.imgPath}
                        alt="alt"
                        className="slide-image"
                    />
                </a>

                <hr className="divider" />

                <div className="text-center p-6">
                    <h2 className="fs-1 fw-bolder text-brand">{title}</h2>
                    <p className="fs-6">{text}</p>
                </div>
        </div>
    );
}

export default MapTo('travelcounselor/components/slide')(Slide, SlideEditConfig);

