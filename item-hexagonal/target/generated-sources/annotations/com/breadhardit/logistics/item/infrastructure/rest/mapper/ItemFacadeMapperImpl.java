package com.breadhardit.logistics.item.infrastructure.rest.mapper;

import com.breadhardit.logistics.item.domain.Item;
import com.breadhardit.logistics.item.infrastructure.rest.dto.request.PostItemRequestDTO;
import com.breadhardit.logistics.item.infrastructure.rest.dto.response.GetItemResponseDTO;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-14T16:47:51+0200",
    comments = "version: 1.6.3, compiler: javac, environment: Java 21.0.8 (Microsoft)"
)
@Component
public class ItemFacadeMapperImpl implements ItemFacadeMapper {

    @Override
    public GetItemResponseDTO fromDomain(Item in) {
        if ( in == null ) {
            return null;
        }

        GetItemResponseDTO.GetItemResponseDTOBuilder<?, ?> getItemResponseDTO = GetItemResponseDTO.builder();

        getItemResponseDTO.id( in.getId() );
        getItemResponseDTO.name( in.getName() );

        return getItemResponseDTO.build();
    }

    @Override
    public Item fromPostItemRequestDTO(PostItemRequestDTO itemDto) {
        if ( itemDto == null ) {
            return null;
        }

        Item.ItemBuilder<?, ?> item = Item.builder();

        item.name( itemDto.getName() );

        return item.build();
    }
}
