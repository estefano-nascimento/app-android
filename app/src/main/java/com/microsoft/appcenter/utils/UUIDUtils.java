package com.microsoft.appcenter.utils;

import android.support.v4.media.session.PlaybackStateCompat;
import java.util.Random;
import java.util.UUID;
import kotlin.time.DurationKt;

/* JADX INFO: loaded from: classes10.dex */
public class UUIDUtils {
    private static Random ColorUtilsCompanion;
    static Implementation IsEnabledMessageCompanion = new Implementation() { // from class: com.microsoft.appcenter.utils.UUIDUtils.1
        @Override // com.microsoft.appcenter.utils.UUIDUtils.Implementation
        public final UUID IsEnabledMessageCompanion() {
            return UUID.randomUUID();
        }
    };

    interface Implementation {
        UUID IsEnabledMessageCompanion();
    }

    UUIDUtils() {
    }

    public static UUID IsEnabledMessageCompanion() {
        try {
            return IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        } catch (SecurityException unused) {
            synchronized (UUIDUtils.class) {
                if (ColorUtilsCompanion == null) {
                    ColorUtilsCompanion = new Random();
                    AppCenterLog.ColorUtilsCompanion();
                }
                return new UUID((ColorUtilsCompanion.nextLong() & (-61441)) | PlaybackStateCompat.ACTION_PREPARE, (ColorUtilsCompanion.nextLong() & DurationKt.MAX_MILLIS) | Long.MIN_VALUE);
            }
        }
    }
}
