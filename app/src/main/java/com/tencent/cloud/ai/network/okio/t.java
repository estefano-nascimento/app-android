package com.tencent.cloud.ai.network.okio;

import android.support.v4.media.session.PlaybackStateCompat;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class t {

    @Nullable
    public static s ColorUtils;
    public static long ColorUtilsCompanion;

    public static s FlutterError() {
        synchronized (t.class) {
            s sVar = ColorUtils;
            if (sVar == null) {
                return new s();
            }
            ColorUtils = sVar.Messages_gKt;
            sVar.Messages_gKt = null;
            ColorUtilsCompanion -= PlaybackStateCompat.ACTION_PLAY_FROM_URI;
            return sVar;
        }
    }

    public static void ColorUtils(s sVar) {
        if (sVar.Messages_gKt == null && sVar.WakelockPlusApiCompanion == null) {
            if (sVar.IsEnabledMessage) {
                return;
            }
            synchronized (t.class) {
                long j = ColorUtilsCompanion + PlaybackStateCompat.ACTION_PLAY_FROM_URI;
                if (j > PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
                    return;
                }
                ColorUtilsCompanion = j;
                sVar.Messages_gKt = ColorUtils;
                sVar.ColorUtils = 0;
                sVar.FlutterError = 0;
                ColorUtils = sVar;
                return;
            }
        }
        throw new IllegalArgumentException();
    }
}
