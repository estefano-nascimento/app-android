package androidx.camera.core;

import android.graphics.Rect;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public interface ImageProxy extends AutoCloseable {

    public interface PlaneProxy {
        int ColorUtils();

        int FlutterError();

        ByteBuffer IsEnabledMessage();
    }

    Rect ColorUtils();

    void ColorUtils(Rect rect);

    int ColorUtilsCompanion();

    PlaneProxy[] FlutterError();

    ImageInfo IsEnabledMessage();

    int IsEnabledMessageCompanion();

    int ToggleMessage();

    @Override // java.lang.AutoCloseable
    void close();
}
