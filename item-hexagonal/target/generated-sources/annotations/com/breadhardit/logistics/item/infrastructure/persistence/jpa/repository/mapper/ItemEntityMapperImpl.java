package com.breadhardit.logistics.item.infrastructure.persistence.jpa.repository.mapper;

import com.breadhardit.logistics.item.domain.Item;
import com.breadhardit.logistics.item.infrastructure.persistence.jpa.repository.entity.ItemEntity;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-14T16:47:52+0200",
    comments = "version: 1.6.3, compiler: javac, environment: Java 21.0.8 (Microsoft)"
)
@Component
public class ItemEntityMapperImpl implements ItemEntityMapper {

    @Override
    public ItemEntity fromDomain(Item in) {
        if ( in == null ) {
            return null;
        }

        ItemEntity.ItemEntityBuilder<?, ?> itemEntity = ItemEntity.builder();

        itemEntity.id( in.getId() );
        itemEntity.name( in.getName() );

        return itemEntity.build();
    }

    @Override
    public Item toDomain(ItemEntity in) {
        if ( in == null ) {
            return null;
        }

        Item.ItemBuilder<?, ?> item = Item.builder();

        item.id( in.getId() );
        item.name( in.getName() );

        return item.build();
    }
}
