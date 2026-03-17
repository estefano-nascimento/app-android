package com.llfbandit.record;

import android.content.Context;
import android.graphics.drawable.AdaptiveIconDrawable;
import java.nio.file.attribute.AclEntryPermission;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaRecorder$$ExternalSyntheticApiModelOutline0 {
    public static /* synthetic */ void WakelockPlusApiCompanionExternalSyntheticLambda1() {
    }

    public static /* bridge */ /* synthetic */ boolean IsEnabledMessageCompanion(Object obj) {
        return obj instanceof AdaptiveIconDrawable;
    }

    public static /* bridge */ /* synthetic */ Stream pP_(Object obj) {
        return (Stream) obj;
    }

    public static /* bridge */ /* synthetic */ Class ColorUtils() {
        return AclEntryPermission.class;
    }

    public static /* synthetic */ android.media.MediaRecorder ColorUtils(Context context) {
        return new android.media.MediaRecorder(context);
    }
}
