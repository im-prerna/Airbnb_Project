package com.prerna.airbnb.service;


import com.prerna.airbnb.dto.HotelPriceResponseDto;
import com.prerna.airbnb.dto.HotelSearchRequest;
import com.prerna.airbnb.dto.InventoryDto;
import com.prerna.airbnb.dto.UpdateInventoryRequestDto;
import com.prerna.airbnb.entity.Room;
import org.springframework.data.domain.Page;

import java.util.List;

public interface InventoryService {

    void initializeRoomForAYear(Room room);

    void deleteAllInventories(Room room);

    Page<HotelPriceResponseDto> searchHotels(HotelSearchRequest hotelSearchRequest);

    List<InventoryDto> getAllInventoryByRoom(Long roomId);

    void updateInventory(Long roomId, UpdateInventoryRequestDto updateInventoryRequestDto);
}
