package com.example.cryptotracker.data.local;

import androidx.room.TypeConverter;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.Collections;
import java.util.Date;
import java.util.List;

public class Converters {
    private static final Gson GSON = new Gson();
    private static final Type DOUBLE_LIST = new TypeToken<List<Double>>() {
    }.getType();

    @TypeConverter
    public static Date toDate(Long value) {
        return value == null ? null : new Date(value);
    }

    @TypeConverter
    public static Long fromDate(Date date) {
        return date == null ? null : date.getTime();
    }

    @TypeConverter
    public static List<Double> toDoubleList(String value) {
        if (value == null || value.isEmpty()) {
            return Collections.emptyList();
        }
        return GSON.fromJson(value, DOUBLE_LIST);
    }

    @TypeConverter
    public static String fromDoubleList(List<Double> values) {
        return values == null ? "[]" : GSON.toJson(values, DOUBLE_LIST);
    }
}
