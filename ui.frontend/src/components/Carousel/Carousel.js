import React, { useEffect, useState } from "react";
import Slide from "../Slide/Slide";
require('./Carousel.css')

const Carousel = (props) => {
    const {
      appliedCssClassNames,
      autoplay,
      delay,
      title,
      text
    } = props

    const [items, setItems] = useState([]);
    const [activeIndex, setActiveIndex] = useState(0);

    const GRAPHQL_SERVICE = '/graphql/execute.json/travelcounselor/'
    const ATTRACTIONS_PAGE = '/content/travelcounselor/us/en/homepage/attractions.html'

    useEffect(() => {
      const endpointsMap = {
        "activities": "getAllActiviesImages",
        "restaurants": "getAllRestaurantsImages"
      }

      const getAllAttrations = (appliedCssClassNames.includes("activities") && appliedCssClassNames.includes("restaurants")) || 
        (!appliedCssClassNames.includes("activities") && !appliedCssClassNames.includes("restaurants"))

      const url = `${GRAPHQL_SERVICE}${getAllAttrations ? "getAllImagesAttrations" : endpointsMap[appliedCssClassNames]}`;

      fetch(url)
        .then(res => res.json())
        .then(data => {
          const activities = data?.data?.atividadeList?.items || [];
          const restaurants = data?.data?.restauranteList?.items || [];
          const allAttrations = [...activities, ...restaurants];

          const attrationsWithImages = allAttrations.flatMap((item) => {
            return item.images.map((img) => ({
              imgPath: img._path,
              targetLink: `${ATTRACTIONS_PAGE}?id=${item._id.replace(/[^\w-]/g, "-")}`,
            }));
          });

          setItems(attrationsWithImages);
        })
    }, []);

    useEffect(() => {
      if (autoplay) {
        const interval = setInterval(() => {
          setActiveIndex(prev => (prev + 1) % items.length);
        }, delay);

        return () => clearInterval(interval);
      }
    }, [items]);

  return (
    <div className={`carousel slide ${props.appliedCssClassNames} my-5`} data-bs-ride="carousel" data-bs-interval={delay}>
      <div className="carousel-inner"> 
          {items.map((item, index) => {
              return (
                  <div key={index} className={`carousel-item ${index === activeIndex ? "active" : ""}`}>
                    <Slide slideInfo={item} title={title} text={text} />
                  </div>
              );
          })}
      </div>
    </div>
  );
};

export default Carousel