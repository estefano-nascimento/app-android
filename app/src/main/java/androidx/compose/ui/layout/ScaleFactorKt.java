package androidx.compose.ui.layout;

import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import io.flutter.embedding.android.KeyboardMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001d\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\u0007\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u0003H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"", "p0", "p1", "Landroidx/compose/ui/layout/ScaleFactor;", "ColorUtilsCompanion", "(FF)J", "Landroidx/compose/ui/geometry/Size;", "IsEnabledMessageCompanion", "(JJ)J"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ScaleFactorKt {
    public static final /* synthetic */ float IsEnabledMessage(float f) {
        float f2 = f * 10.0f;
        int i = (int) f2;
        if (f2 - i >= 0.5f) {
            i++;
        }
        return i / 10.0f;
    }

    public static final long IsEnabledMessageCompanion(long j, long j2) {
        return SizeKt.ColorUtils(Size.IsEnabledMessage(j) * ScaleFactor.ColorUtilsCompanion(j2), Size.FlutterError(j) * ScaleFactor.IsEnabledMessage(j2));
    }

    public static final long ColorUtilsCompanion(float f, float f2) {
        return ScaleFactor.ColorUtils((((long) Float.floatToRawIntBits(f2)) & KeyboardMap.kValueMask) | (((long) Float.floatToRawIntBits(f)) << 32));
    }
}
