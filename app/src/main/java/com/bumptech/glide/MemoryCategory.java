package com.bumptech.glide;

/* JADX INFO: loaded from: classes4.dex */
public enum MemoryCategory {
    LOW(0.5f),
    NORMAL(1.0f),
    HIGH(1.5f);

    private final float ColorUtils;

    MemoryCategory(float f) {
        this.ColorUtils = f;
    }
}
