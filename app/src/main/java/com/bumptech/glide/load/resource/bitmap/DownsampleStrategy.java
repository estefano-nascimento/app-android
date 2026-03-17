package com.bumptech.glide.load.resource.bitmap;

import com.bumptech.glide.load.Option;

/* JADX INFO: loaded from: classes4.dex */
public abstract class DownsampleStrategy {
    public static final DownsampleStrategy FlutterError;
    public static final DownsampleStrategy IsEnabledMessageCompanion;
    static final boolean Messages_gKt;
    public static final DownsampleStrategy ToggleMessageCompanion;
    public static final Option<DownsampleStrategy> WakelockPlusApi;
    public static final DownsampleStrategy ColorUtils = new AtLeast();
    public static final DownsampleStrategy IsEnabledMessage = new AtMost();
    public static final DownsampleStrategy ToggleMessage = new FitCenter();
    public static final DownsampleStrategy ColorUtilsCompanion = new CenterInside();

    public enum SampleSizeRounding {
        MEMORY,
        QUALITY
    }

    public abstract SampleSizeRounding ColorUtilsCompanion(int i, int i2, int i3, int i4);

    public abstract float FlutterError(int i, int i2, int i3, int i4);

    static {
        CenterOutside centerOutside = new CenterOutside();
        FlutterError = centerOutside;
        ToggleMessageCompanion = new None();
        IsEnabledMessageCompanion = centerOutside;
        WakelockPlusApi = Option.IsEnabledMessageCompanion("com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy", centerOutside);
        Messages_gKt = true;
    }

    static class FitCenter extends DownsampleStrategy {
        FitCenter() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public final float FlutterError(int i, int i2, int i3, int i4) {
            if (Messages_gKt) {
                return Math.min(i3 / i, i4 / i2);
            }
            if (Math.max(i2 / i4, i / i3) != 0) {
                return 1.0f / Integer.highestOneBit(r2);
            }
            return 1.0f;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public final SampleSizeRounding ColorUtilsCompanion(int i, int i2, int i3, int i4) {
            if (Messages_gKt) {
                return SampleSizeRounding.QUALITY;
            }
            return SampleSizeRounding.MEMORY;
        }
    }

    static class CenterOutside extends DownsampleStrategy {
        CenterOutside() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public final float FlutterError(int i, int i2, int i3, int i4) {
            return Math.max(i3 / i, i4 / i2);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public final SampleSizeRounding ColorUtilsCompanion(int i, int i2, int i3, int i4) {
            return SampleSizeRounding.QUALITY;
        }
    }

    static class AtLeast extends DownsampleStrategy {
        AtLeast() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public final float FlutterError(int i, int i2, int i3, int i4) {
            if (Math.min(i2 / i4, i / i3) != 0) {
                return 1.0f / Integer.highestOneBit(r1);
            }
            return 1.0f;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public final SampleSizeRounding ColorUtilsCompanion(int i, int i2, int i3, int i4) {
            return SampleSizeRounding.QUALITY;
        }
    }

    static class AtMost extends DownsampleStrategy {
        AtMost() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public final float FlutterError(int i, int i2, int i3, int i4) {
            int iCeil = (int) Math.ceil(Math.max(i2 / i4, i / i3));
            return 1.0f / (r2 << (Math.max(1, Integer.highestOneBit(iCeil)) >= iCeil ? 0 : 1));
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public final SampleSizeRounding ColorUtilsCompanion(int i, int i2, int i3, int i4) {
            return SampleSizeRounding.MEMORY;
        }
    }

    static class None extends DownsampleStrategy {
        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public final float FlutterError(int i, int i2, int i3, int i4) {
            return 1.0f;
        }

        None() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public final SampleSizeRounding ColorUtilsCompanion(int i, int i2, int i3, int i4) {
            return SampleSizeRounding.QUALITY;
        }
    }

    static class CenterInside extends DownsampleStrategy {
        CenterInside() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public final float FlutterError(int i, int i2, int i3, int i4) {
            return Math.min(1.0f, ToggleMessage.FlutterError(i, i2, i3, i4));
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public final SampleSizeRounding ColorUtilsCompanion(int i, int i2, int i3, int i4) {
            if (Math.min(1.0f, ToggleMessage.FlutterError(i, i2, i3, i4)) == 1.0f) {
                return SampleSizeRounding.QUALITY;
            }
            return ToggleMessage.ColorUtilsCompanion(i, i2, i3, i4);
        }
    }
}
