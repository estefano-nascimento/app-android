package com.google.crypto.tink.streamingaead;

import android.content.Context;
import android.media.AudioManager;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import com.google.crypto.tink.KeyTemplate;
import com.google.crypto.tink.internal.TinkBugException;
import com.google.crypto.tink.streamingaead.AesGcmHkdfStreamingParameters;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class AesGcmHkdfStreamingKeyManager$$ExternalSyntheticLambda4 implements TinkBugException.ThrowingSupplier {
    public static int ColorUtilsCompanion;
    public static int IsEnabledMessageCompanion;

    public static int ColorUtils() {
        int i = ColorUtilsCompanion;
        int i2 = i % 5237514;
        ColorUtilsCompanion = i + 1;
        if (i2 != 0) {
            return IsEnabledMessageCompanion;
        }
        int mode = ((AudioManager) ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getSystemService(MimeTypes.BASE_TYPE_AUDIO)).getMode();
        IsEnabledMessageCompanion = mode;
        return mode;
    }

    @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
    public final Object get() {
        return KeyTemplate.createFrom(AesGcmHkdfStreamingParameters.builder().setKeySizeBytes(32).setDerivedAesGcmKeySizeBytes(32).setCiphertextSegmentSizeBytes(4096).setHkdfHashType(AesGcmHkdfStreamingParameters.HashType.SHA256).build());
    }
}
