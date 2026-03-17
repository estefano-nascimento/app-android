package br.com.oiti.certiface.data.util;

import android.graphics.Point;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Size;
import android.view.Display;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0011\u0010\u0003\u001a\u00020\u00008\u0006¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002"}, d2 = {"Lbr/com/oiti/certiface/data/util/SmartSize;", "ColorUtils", "Lbr/com/oiti/certiface/data/util/SmartSize;", "IsEnabledMessage"}, k = 2, mv = {1, 4, 2})
public final class CameraSizesKt {
    private static final SmartSize ColorUtils = new SmartSize(1920, 1080);

    public static /* synthetic */ Size FlutterError(Display display, CameraCharacteristics cameraCharacteristics, Class cls) {
        Intrinsics.checkNotNullParameter(display, "");
        Intrinsics.checkNotNullParameter(cameraCharacteristics, "");
        Intrinsics.checkNotNullParameter(cls, "");
        Intrinsics.checkNotNullParameter(display, "");
        Point point = new Point();
        display.getRealSize(point);
        SmartSize smartSize = new SmartSize(point.x, point.y);
        int i = smartSize.IsEnabledMessageCompanion;
        SmartSize smartSize2 = ColorUtils;
        if (i >= smartSize2.IsEnabledMessageCompanion || smartSize.IsEnabledMessage >= smartSize2.IsEnabledMessage) {
            smartSize = smartSize2;
        }
        Object obj = cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        Intrinsics.checkNotNull(obj);
        Intrinsics.checkNotNullExpressionValue(obj, "");
        StreamConfigurationMap.isOutputSupportedFor(cls);
        Size[] outputSizes = ((StreamConfigurationMap) obj).getOutputSizes(cls);
        Intrinsics.checkNotNullExpressionValue(outputSizes, "");
        List<Size> listSortedWith = ArraysKt.sortedWith(outputSizes, new Comparator<T>() { // from class: br.com.oiti.certiface.data.util.CameraSizesKt$getPreviewOutputSize$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Size size = (Size) t;
                Intrinsics.checkNotNullExpressionValue(size, "");
                Integer numValueOf = Integer.valueOf(size.getHeight() * size.getWidth());
                Size size2 = (Size) t2;
                Intrinsics.checkNotNullExpressionValue(size2, "");
                return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(size2.getHeight() * size2.getWidth()));
            }
        });
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
        for (Size size : listSortedWith) {
            Intrinsics.checkNotNullExpressionValue(size, "");
            arrayList.add(new SmartSize(size.getWidth(), size.getHeight()));
        }
        for (SmartSize smartSize3 : CollectionsKt.reversed(arrayList)) {
            if (smartSize3.IsEnabledMessageCompanion <= smartSize.IsEnabledMessageCompanion && smartSize3.IsEnabledMessage <= smartSize.IsEnabledMessage) {
                return smartSize3.ColorUtilsCompanion;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
