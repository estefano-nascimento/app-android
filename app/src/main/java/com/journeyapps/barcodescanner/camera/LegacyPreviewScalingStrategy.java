package com.journeyapps.barcodescanner.camera;

import android.graphics.Rect;
import com.journeyapps.barcodescanner.Size;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class LegacyPreviewScalingStrategy extends PreviewScalingStrategy {
    @Override // com.journeyapps.barcodescanner.camera.PreviewScalingStrategy
    public final Size ColorUtils(List<Size> list, final Size size) {
        if (size == null) {
            return list.get(0);
        }
        Collections.sort(list, new Comparator<Size>() { // from class: com.journeyapps.barcodescanner.camera.LegacyPreviewScalingStrategy.1
            @Override // java.util.Comparator
            public /* synthetic */ int compare(Size size2, Size size3) {
                Size size4 = size2;
                Size size5 = size3;
                int i = LegacyPreviewScalingStrategy.ColorUtilsCompanion(size4, size).ColorUtilsCompanion - size4.ColorUtilsCompanion;
                int i2 = LegacyPreviewScalingStrategy.ColorUtilsCompanion(size5, size).ColorUtilsCompanion - size5.ColorUtilsCompanion;
                if (i == 0 && i2 == 0) {
                    return size4.compareTo(size5);
                }
                if (i == 0) {
                    return -1;
                }
                if (i2 == 0) {
                    return 1;
                }
                if (i < 0 && i2 < 0) {
                    return size4.compareTo(size5);
                }
                if (i <= 0 || i2 <= 0) {
                    return i < 0 ? -1 : 1;
                }
                return -size4.compareTo(size5);
            }
        });
        return list.get(0);
    }

    public static Size ColorUtilsCompanion(Size size, Size size2) {
        Size size3;
        if (size2.ColorUtilsCompanion <= size.ColorUtilsCompanion && size2.IsEnabledMessage <= size.IsEnabledMessage) {
            while (true) {
                size3 = new Size((size.ColorUtilsCompanion * 2) / 3, (size.IsEnabledMessage * 2) / 3);
                Size size4 = new Size(size.ColorUtilsCompanion / 2, size.IsEnabledMessage / 2);
                if (size2.ColorUtilsCompanion > size4.ColorUtilsCompanion || size2.IsEnabledMessage > size4.IsEnabledMessage) {
                    break;
                }
                size = size4;
            }
            return (size2.ColorUtilsCompanion > size3.ColorUtilsCompanion || size2.IsEnabledMessage > size3.IsEnabledMessage) ? size : size3;
        }
        while (true) {
            Size size5 = new Size((size.ColorUtilsCompanion * 3) / 2, (size.IsEnabledMessage * 3) / 2);
            Size size6 = new Size(size.ColorUtilsCompanion * 2, size.IsEnabledMessage * 2);
            if (size2.ColorUtilsCompanion <= size5.ColorUtilsCompanion && size2.IsEnabledMessage <= size5.IsEnabledMessage) {
                return size5;
            }
            if (size2.ColorUtilsCompanion <= size6.ColorUtilsCompanion && size2.IsEnabledMessage <= size6.IsEnabledMessage) {
                return size6;
            }
            size = size6;
        }
    }

    @Override // com.journeyapps.barcodescanner.camera.PreviewScalingStrategy
    public final Rect FlutterError(Size size, Size size2) {
        Size sizeColorUtilsCompanion = ColorUtilsCompanion(size, size2);
        int i = (sizeColorUtilsCompanion.ColorUtilsCompanion - size2.ColorUtilsCompanion) / 2;
        int i2 = (sizeColorUtilsCompanion.IsEnabledMessage - size2.IsEnabledMessage) / 2;
        return new Rect(-i, -i2, sizeColorUtilsCompanion.ColorUtilsCompanion - i, sizeColorUtilsCompanion.IsEnabledMessage - i2);
    }
}
