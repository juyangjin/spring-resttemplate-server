package com.sparta.springresttemplateserver.dto;

import com.sparta.springresttemplateserver.entity.Item;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class ItemResponseDto {
    private final List<Item> items = new ArrayList<>();

    /*
    리스트가 json 형태로 변환되어 저장됨
     */
    public void setItems(Item item) {
        items.add(item);
    }
}