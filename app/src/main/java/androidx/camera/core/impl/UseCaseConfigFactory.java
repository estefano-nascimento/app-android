package androidx.camera.core.impl;

import android.content.Context;
import androidx.camera.core.InitializationException;

/* JADX INFO: loaded from: classes6.dex */
public interface UseCaseConfigFactory {

    public enum CaptureType {
        IMAGE_CAPTURE,
        PREVIEW,
        IMAGE_ANALYSIS,
        VIDEO_CAPTURE
    }

    public interface Provider {
        UseCaseConfigFactory ColorUtilsCompanion(Context context) throws InitializationException;
    }

    Config ColorUtilsCompanion(CaptureType captureType);
}
