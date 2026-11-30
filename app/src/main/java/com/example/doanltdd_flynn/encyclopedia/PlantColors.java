package com.example.doanltdd_flynn.encyclopedia;

import android.content.Context;
import android.graphics.Color;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.ColorUtils;

import com.example.doanltdd_flynn.R;

public final class PlantColors {

    private PlantColors() {
    }

    /** Màu loại cây từ Firestore (mau_chu_dao); thiếu hoặc sai thì dùng xanh nhóm. */
    public static int accent(@NonNull Context context, @Nullable String hex) {
        int fallback = ContextCompat.getColor(context, R.color.flynn_green);
        if (hex == null || hex.trim().isEmpty()) {
            return fallback;
        }
        String value = hex.trim();
        if (!value.startsWith("#")) {
            value = "#" + value;
        }
        try {
            return Color.parseColor(value);
        } catch (IllegalArgumentException e) {
            return fallback;
        }
    }

    /** Bản nhạt của màu loại, dùng cho tab chưa chọn. */
    public static int soft(int accent) {
        return ColorUtils.setAlphaComponent(accent, 40);
    }
}