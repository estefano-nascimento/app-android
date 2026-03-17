package com.bumptech.glide.load.engine.cache;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;

/* JADX INFO: loaded from: classes4.dex */
public final class MemorySizeCalculator {
    public final int ColorUtils;
    private final Context ColorUtilsCompanion;
    public final int FlutterError;
    public final int IsEnabledMessageCompanion;

    interface ScreenDimensions {
        int FlutterError();

        int IsEnabledMessageCompanion();
    }

    public MemorySizeCalculator(Builder builder) {
        int i;
        Context context = builder.ColorUtils;
        this.ColorUtilsCompanion = context;
        if (builder.FlutterError.isLowRamDevice()) {
            i = builder.IsEnabledMessage / 2;
        } else {
            i = builder.IsEnabledMessage;
        }
        this.FlutterError = i;
        int iRound = Math.round(r2.getMemoryClass() * 1048576 * (builder.FlutterError.isLowRamDevice() ? builder.WakelockPlusApiCompanion : builder.Messages_gKt));
        float fIsEnabledMessageCompanion = builder.ToggleMessageCompanion.IsEnabledMessageCompanion() * builder.ToggleMessageCompanion.FlutterError() * 4;
        int iRound2 = Math.round(builder.ColorUtilsCompanion * fIsEnabledMessageCompanion);
        int iRound3 = Math.round(fIsEnabledMessageCompanion * builder.ToggleMessage);
        int i2 = iRound - i;
        if (iRound3 + iRound2 <= i2) {
            this.ColorUtils = iRound3;
            this.IsEnabledMessageCompanion = iRound2;
        } else {
            float f = i2 / (builder.ColorUtilsCompanion + builder.ToggleMessage);
            this.ColorUtils = Math.round(builder.ToggleMessage * f);
            this.IsEnabledMessageCompanion = Math.round(f * builder.ColorUtilsCompanion);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            Formatter.formatFileSize(context, this.ColorUtils);
            Formatter.formatFileSize(context, this.IsEnabledMessageCompanion);
            Formatter.formatFileSize(context, i);
            Formatter.formatFileSize(context, iRound);
            builder.FlutterError.getMemoryClass();
            builder.FlutterError.isLowRamDevice();
        }
    }

    static boolean IsEnabledMessage(ActivityManager activityManager) {
        return activityManager.isLowRamDevice();
    }

    public static final class Builder {
        static final int IsEnabledMessageCompanion;
        final Context ColorUtils;
        float ColorUtilsCompanion;
        ActivityManager FlutterError;
        ScreenDimensions ToggleMessageCompanion;
        float ToggleMessage = 2.0f;
        float Messages_gKt = 0.4f;
        float WakelockPlusApiCompanion = 0.33f;
        int IsEnabledMessage = ErrorCode.YT_SDK_VERIFY_ERROR;

        public Builder(Context context) {
            this.ColorUtilsCompanion = IsEnabledMessageCompanion;
            this.ColorUtils = context;
            this.FlutterError = (ActivityManager) context.getSystemService("activity");
            this.ToggleMessageCompanion = new DisplayMetricsScreenDimensions(context.getResources().getDisplayMetrics());
            if (Build.VERSION.SDK_INT < 26 || !MemorySizeCalculator.IsEnabledMessage(this.FlutterError)) {
                return;
            }
            this.ColorUtilsCompanion = 0.0f;
        }

        static {
            IsEnabledMessageCompanion = Build.VERSION.SDK_INT < 26 ? 4 : 1;
        }
    }

    static final class DisplayMetricsScreenDimensions implements ScreenDimensions {
        private final DisplayMetrics IsEnabledMessage;

        DisplayMetricsScreenDimensions(DisplayMetrics displayMetrics) {
            this.IsEnabledMessage = displayMetrics;
        }

        @Override // com.bumptech.glide.load.engine.cache.MemorySizeCalculator.ScreenDimensions
        public final int IsEnabledMessageCompanion() {
            return this.IsEnabledMessage.widthPixels;
        }

        @Override // com.bumptech.glide.load.engine.cache.MemorySizeCalculator.ScreenDimensions
        public final int FlutterError() {
            return this.IsEnabledMessage.heightPixels;
        }
    }
}
