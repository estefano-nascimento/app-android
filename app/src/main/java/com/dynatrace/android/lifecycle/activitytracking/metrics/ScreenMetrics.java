package com.dynatrace.android.lifecycle.activitytracking.metrics;

/* JADX INFO: loaded from: classes.dex */
public class ScreenMetrics {
    private final int screenDensityDpi;
    private final float screenDensityFactor;
    private final int screenHeight;
    private final int screenWidth;

    public int getScreenDensityDpi() {
        return this.screenDensityDpi;
    }

    public float getScreenDensityFactor() {
        return this.screenDensityFactor;
    }

    public int getScreenHeight() {
        return this.screenHeight;
    }

    public int getScreenWidth() {
        return this.screenWidth;
    }

    private ScreenMetrics(Builder builder) {
        this.screenWidth = builder.screenWidth;
        this.screenHeight = builder.screenHeight;
        this.screenDensityFactor = builder.screenDensityFactor;
        this.screenDensityDpi = builder.screenDensityDpi;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ScreenMetrics screenMetrics = (ScreenMetrics) obj;
        return this.screenWidth == screenMetrics.screenWidth && this.screenHeight == screenMetrics.screenHeight && this.screenDensityDpi == screenMetrics.screenDensityDpi && Float.compare(screenMetrics.screenDensityFactor, this.screenDensityFactor) == 0;
    }

    public int hashCode() {
        int i = this.screenWidth;
        int i2 = this.screenHeight;
        int i3 = this.screenDensityDpi;
        float f = this.screenDensityFactor;
        return (((((i * 31) + i2) * 31) + i3) * 31) + (f != 0.0f ? Float.floatToIntBits(f) : 0);
    }

    public String toString() {
        return "ActivityMetrics{screenWidth=" + this.screenWidth + ", screenHeight=" + this.screenHeight + ", screenDensityDpi=" + this.screenDensityDpi + ", screenDensityFactor=" + this.screenDensityFactor + '}';
    }

    public static class Builder {
        private int screenDensityDpi;
        private float screenDensityFactor;
        private int screenHeight;
        private int screenWidth;

        public Builder withScreenDensityDpi(int i) {
            this.screenDensityDpi = i;
            return this;
        }

        public Builder withScreenDensityFactor(float f) {
            this.screenDensityFactor = f;
            return this;
        }

        public Builder withScreenHeight(int i) {
            this.screenHeight = i;
            return this;
        }

        public Builder withScreenWidth(int i) {
            this.screenWidth = i;
            return this;
        }

        public ScreenMetrics build() {
            return new ScreenMetrics(this);
        }
    }
}
