package androidx.compose.foundation.relocation;

import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinates;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0000"}, d2 = {}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class BringIntoViewResponderKt {
    public static final /* synthetic */ Rect ColorUtilsCompanion(LayoutCoordinates layoutCoordinates, LayoutCoordinates layoutCoordinates2, Rect rect) {
        Rect rectColorUtilsCompanion = layoutCoordinates.ColorUtilsCompanion(layoutCoordinates2, false);
        return rect.ColorUtils(OffsetKt.ColorUtils(rectColorUtilsCompanion.ColorUtils, rectColorUtilsCompanion.FlutterError));
    }
}
