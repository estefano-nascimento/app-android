package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.colorspace.ColorModel;
import io.flutter.embedding.android.KeyboardMap;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\rJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\nJ'\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0010¢\u0006\u0004\b\u000e\u0010\u0013J:\u0010\u000e\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0001H\u0010ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u0017\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/Xyz;", "Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "", "p0", "", "p1", "<init>", "(Ljava/lang/String;)V", "", "ColorUtilsCompanion", "([F)[F", "", "FlutterError", "(I)F", "IsEnabledMessage", "p2", "", "IsEnabledMessageCompanion", "(FFF)J", "(FFF)F", "p3", "p4", "Landroidx/compose/ui/graphics/Color;", "(FFFFLandroidx/compose/ui/graphics/colorspace/ColorSpace;)J"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Xyz extends ColorSpace {
    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float FlutterError(int p0) {
        return 2.0f;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float IsEnabledMessage(int p0) {
        return -2.0f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Xyz(String str) {
        super(str, ColorModel.Companion.FlutterError(), 14, null);
        ColorModel.Companion companion = ColorModel.INSTANCE;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float[] IsEnabledMessage(float[] p0) {
        p0[0] = RangesKt.coerceIn(p0[0], -2.0f, 2.0f);
        p0[1] = RangesKt.coerceIn(p0[1], -2.0f, 2.0f);
        p0[2] = RangesKt.coerceIn(p0[2], -2.0f, 2.0f);
        return p0;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float[] ColorUtilsCompanion(float[] p0) {
        p0[0] = RangesKt.coerceIn(p0[0], -2.0f, 2.0f);
        p0[1] = RangesKt.coerceIn(p0[1], -2.0f, 2.0f);
        p0[2] = RangesKt.coerceIn(p0[2], -2.0f, 2.0f);
        return p0;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final long IsEnabledMessageCompanion(float p0, float p1, float p2) {
        float fCoerceIn = RangesKt.coerceIn(p0, -2.0f, 2.0f);
        return (((long) Float.floatToRawIntBits(RangesKt.coerceIn(p1, -2.0f, 2.0f))) & KeyboardMap.kValueMask) | (((long) Float.floatToRawIntBits(fCoerceIn)) << 32);
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float IsEnabledMessage(float p0, float p1, float p2) {
        return RangesKt.coerceIn(p2, -2.0f, 2.0f);
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final long IsEnabledMessage(float p0, float p1, float p2, float p3, ColorSpace p4) {
        return ColorKt.IsEnabledMessage(RangesKt.coerceIn(p0, -2.0f, 2.0f), RangesKt.coerceIn(p1, -2.0f, 2.0f), RangesKt.coerceIn(p2, -2.0f, 2.0f), p3, p4);
    }
}
