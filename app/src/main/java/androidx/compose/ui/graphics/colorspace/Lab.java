package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.colorspace.ColorModel;
import io.flutter.embedding.android.KeyboardMap;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\rJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\nJ'\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0010¢\u0006\u0004\b\u000e\u0010\u0013J:\u0010\u000e\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0001H\u0010ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u0017\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/Lab;", "Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "", "p0", "", "p1", "<init>", "(Ljava/lang/String;)V", "", "ColorUtilsCompanion", "([F)[F", "", "FlutterError", "(I)F", "IsEnabledMessage", "p2", "", "IsEnabledMessageCompanion", "(FFF)J", "(FFF)F", "p3", "p4", "Landroidx/compose/ui/graphics/Color;", "(FFFFLandroidx/compose/ui/graphics/colorspace/ColorSpace;)J", "Companion_"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Lab extends ColorSpace {
    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float FlutterError(int p0) {
        return p0 == 0 ? 100.0f : 128.0f;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float IsEnabledMessage(int p0) {
        return p0 == 0 ? 0.0f : -128.0f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Lab(String str) {
        super(str, ColorModel.Companion.IsEnabledMessage(), 15, null);
        ColorModel.Companion companion = ColorModel.INSTANCE;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float[] IsEnabledMessage(float[] p0) {
        p0[0] = RangesKt.coerceIn(p0[0], 0.0f, 100.0f);
        p0[1] = RangesKt.coerceIn(p0[1], -128.0f, 128.0f);
        float fCoerceIn = RangesKt.coerceIn(p0[2], -128.0f, 128.0f);
        p0[2] = fCoerceIn;
        float f = (p0[0] + 16.0f) / 116.0f;
        float f2 = (p0[1] * 0.002f) + f;
        float f3 = f - (fCoerceIn * 0.005f);
        float f4 = f2 > 0.20689656f ? f2 * f2 * f2 : (f2 - 0.13793103f) * 0.12841855f;
        float f5 = f > 0.20689656f ? f * f * f : (f - 0.13793103f) * 0.12841855f;
        float f6 = f3 > 0.20689656f ? f3 * f3 * f3 : (f3 - 0.13793103f) * 0.12841855f;
        Illuminant illuminant = Illuminant.INSTANCE;
        p0[0] = f4 * Illuminant.ColorUtils()[0];
        Illuminant illuminant2 = Illuminant.INSTANCE;
        p0[1] = f5 * Illuminant.ColorUtils()[1];
        Illuminant illuminant3 = Illuminant.INSTANCE;
        p0[2] = f6 * Illuminant.ColorUtils()[2];
        return p0;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final long IsEnabledMessageCompanion(float p0, float p1, float p2) {
        float fCoerceIn = (RangesKt.coerceIn(p0, 0.0f, 100.0f) + 16.0f) / 116.0f;
        float fCoerceIn2 = (RangesKt.coerceIn(p1, -128.0f, 128.0f) * 0.002f) + fCoerceIn;
        float f = fCoerceIn2 > 0.20689656f ? fCoerceIn2 * fCoerceIn2 * fCoerceIn2 : (fCoerceIn2 - 0.13793103f) * 0.12841855f;
        float f2 = fCoerceIn > 0.20689656f ? fCoerceIn * fCoerceIn * fCoerceIn : (fCoerceIn - 0.13793103f) * 0.12841855f;
        Illuminant illuminant = Illuminant.INSTANCE;
        float f3 = Illuminant.ColorUtils()[0];
        Illuminant illuminant2 = Illuminant.INSTANCE;
        return (((long) Float.floatToRawIntBits(f2 * Illuminant.ColorUtils()[1])) & KeyboardMap.kValueMask) | (((long) Float.floatToRawIntBits(f * f3)) << 32);
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float IsEnabledMessage(float p0, float p1, float p2) {
        float fCoerceIn = ((RangesKt.coerceIn(p0, 0.0f, 100.0f) + 16.0f) / 116.0f) - (RangesKt.coerceIn(p2, -128.0f, 128.0f) * 0.005f);
        float f = fCoerceIn > 0.20689656f ? fCoerceIn * fCoerceIn * fCoerceIn : 0.12841855f * (fCoerceIn - 0.13793103f);
        Illuminant illuminant = Illuminant.INSTANCE;
        return f * Illuminant.ColorUtils()[2];
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final long IsEnabledMessage(float p0, float p1, float p2, float p3, ColorSpace p4) {
        Illuminant illuminant = Illuminant.INSTANCE;
        float f = p0 / Illuminant.ColorUtils()[0];
        Illuminant illuminant2 = Illuminant.INSTANCE;
        float f2 = p1 / Illuminant.ColorUtils()[1];
        Illuminant illuminant3 = Illuminant.INSTANCE;
        float f3 = p2 / Illuminant.ColorUtils()[2];
        float fPow = f > 0.008856452f ? (float) Math.pow(f, 0.3333333432674408d) : (f * 7.787037f) + 0.13793103f;
        float fPow2 = f2 > 0.008856452f ? (float) Math.pow(f2, 0.3333333432674408d) : (f2 * 7.787037f) + 0.13793103f;
        return ColorKt.IsEnabledMessage(RangesKt.coerceIn((116.0f * fPow2) - 16.0f, 0.0f, 100.0f), RangesKt.coerceIn((fPow - fPow2) * 500.0f, -128.0f, 128.0f), RangesKt.coerceIn((fPow2 - (f3 > 0.008856452f ? (float) Math.pow(f3, 0.3333333432674408d) : (f3 * 7.787037f) + 0.13793103f)) * 200.0f, -128.0f, 128.0f), p3, p4);
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float[] ColorUtilsCompanion(float[] p0) {
        float f = p0[0];
        Illuminant illuminant = Illuminant.INSTANCE;
        float f2 = f / Illuminant.ColorUtils()[0];
        float f3 = p0[1];
        Illuminant illuminant2 = Illuminant.INSTANCE;
        float f4 = f3 / Illuminant.ColorUtils()[1];
        float f5 = p0[2];
        Illuminant illuminant3 = Illuminant.INSTANCE;
        float f6 = f5 / Illuminant.ColorUtils()[2];
        float fPow = f2 > 0.008856452f ? (float) Math.pow(f2, 0.3333333432674408d) : (f2 * 7.787037f) + 0.13793103f;
        float fPow2 = f4 > 0.008856452f ? (float) Math.pow(f4, 0.3333333432674408d) : (f4 * 7.787037f) + 0.13793103f;
        float fPow3 = f6 > 0.008856452f ? (float) Math.pow(f6, 0.3333333432674408d) : (f6 * 7.787037f) + 0.13793103f;
        p0[0] = RangesKt.coerceIn((116.0f * fPow2) - 16.0f, 0.0f, 100.0f);
        p0[1] = RangesKt.coerceIn((fPow - fPow2) * 500.0f, -128.0f, 128.0f);
        p0[2] = RangesKt.coerceIn((fPow2 - fPow3) * 200.0f, -128.0f, 128.0f);
        return p0;
    }
}
