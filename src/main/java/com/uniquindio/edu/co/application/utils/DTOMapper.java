package com.uniquindio.edu.co.application.utils;

import com.uniquindio.edu.co.application.dtos.ShipmentDTO;
import com.uniquindio.edu.co.application.models.Shipment;

public class DTOMapper {
    public ShipmentDTO toShipmentDTO(Shipment shipment) {
        ShipmentDTO dto = new ShipmentDTO();
        dto.setId(shipment.getId());
        if (shipment.getOrigin() != null) {
            dto.setOriginAddressId(shipment.getOrigin().getId());
        }
        if (shipment.getDestination() != null) {
            dto.setDestinationAddressId(shipment.getDestination().getId());
        }
        dto.setWeight(shipment.getWeight());
        dto.setDimensions(shipment.getDimensions());
        dto.setServices(shipment.getServices());
        return dto;
    }

    public Shipment toShipmentEntity(ShipmentDTO shipmentDTO) {
        // This would require repository lookups in a real implementation
        // For now, create a basic shipment with just the DTO data
        return null;
    }
}

