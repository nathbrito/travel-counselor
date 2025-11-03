import React from "react";
import { MapTo } from '@adobe/aem-react-editable-components';
import { useState, useEffect } from 'react';
import './InfoCard.css'

const InfoCardEditConfig = {
  emptyLabel: 'InfoCard',
  isEmpty: false
}

const InfoCard = (props) => {
  const {
    appliedCssClassNames,
    title,
    subtitle
  } = props

  const [items, setItems] = useState([])

  useEffect(() => {
    if (!appliedCssClassNames) return

    const endpoints = {
      atividade: "getAllActivities",
      restaurante: "getAllRestaurants"
    }

    const endpoint = endpoints[appliedCssClassNames]
    const dataType = `${appliedCssClassNames}List`

    fetch(`/graphql/execute.json/travelcounselor/${endpoint}`)
      .then(res => res.json())
      .then(data => {
        const list = data?.data?.[dataType]?.items || []
        console.log(list)
        setItems(list)
      })
  }, [appliedCssClassNames])

  const handleRedirect = (id) => {
    window.location.href = `/content/travelcounselor/us/en/homepage/attractions.html?id=${id}`
  }

  return (
    <div className={`${appliedCssClassNames} d-flex justify-content-center flex-column info-card mt-5`}>
      <div className="mb-2">
        <h2 className="fw-bold text-brand h5">{title}</h2>
        <h3 className="subtext-brand h6">{subtitle}</h3>
      </div>

      <div className="d-flex flex-row gap-3">
        {
          items.map((item, index) => {
            const formattedPrice = new Intl.NumberFormat("pt-BR", {
              style: "currency", 
              currency: "BRL",
            }).format(item.price)

            return (
              <div key={item._id} className="card" role="button" onClick={() => handleRedirect(item._id)}>
                <img src={item.images[0]._path} class="rounded object-fit-cover" width="270px" height="190px" alt={item.name} />
                <div class="card-body text-start">
                  <div className="card-badge mb-2">{item.city}</div>
                  <h5 class="fs-6 fw-bold text-brand">{item.name}</h5>
                  {item.price && (
                    <p class="fs-7 fw-bold text-brand">a partir de {formattedPrice} por pessoa</p>
                  )}
                </div>
              </div>
            )
          })
        }
      </div>
    </div>
  )
}

export default MapTo('travelcounselor/components/infocard')(InfoCard, InfoCardEditConfig)
