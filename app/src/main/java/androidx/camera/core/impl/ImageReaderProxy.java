package androidx.camera.core.impl;

import android.view.Surface;
import androidx.camera.core.ImageProxy;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public interface ImageReaderProxy {

    public interface OnImageAvailableListener {
        void ColorUtilsCompanion(ImageReaderProxy imageReaderProxy);
    }

    int ColorUtils();

    ImageProxy ColorUtilsCompanion();

    void FlutterError();

    ImageProxy IsEnabledMessage();

    void IsEnabledMessage(OnImageAvailableListener onImageAvailableListener, Executor executor);

    void IsEnabledMessageCompanion();

    Surface Messages_gKt();

    int WakelockPlusApi();

    int WakelockPlusApiCompanion();
}
