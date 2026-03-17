package com.journeyapps.barcodescanner.camera;

import android.graphics.Rect;
import com.journeyapps.barcodescanner.Size;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public abstract class PreviewScalingStrategy {
    public abstract Rect FlutterError(Size size, Size size2);

    protected float IsEnabledMessage(Size size, Size size2) {
        return 0.5f;
    }

    public Size ColorUtils(List<Size> list, final Size size) {
        if (size != null) {
            Collections.sort(list, new Comparator<Size>() { // from class: com.journeyapps.barcodescanner.camera.PreviewScalingStrategy.1
                @Override // java.util.Comparator
                public /* synthetic */ int compare(Size size2, Size size3) {
                    return Float.compare(PreviewScalingStrategy.this.IsEnabledMessage(size3, size), PreviewScalingStrategy.this.IsEnabledMessage(size2, size));
                }
            });
        }
        return list.get(0);
    }
}
