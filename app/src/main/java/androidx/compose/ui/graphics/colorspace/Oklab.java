package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.colorspace.Adaptation;
import androidx.compose.ui.graphics.colorspace.ColorModel;
import io.flutter.embedding.android.KeyboardMap;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\rJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\nJ'\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0010¢\u0006\u0004\b\u000e\u0010\u0013J:\u0010\u000e\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0001H\u0010ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u0017\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/Oklab;", "Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "", "p0", "", "p1", "<init>", "(Ljava/lang/String;)V", "", "ColorUtilsCompanion", "([F)[F", "", "FlutterError", "(I)F", "IsEnabledMessage", "p2", "", "IsEnabledMessageCompanion", "(FFF)J", "(FFF)F", "p3", "p4", "Landroidx/compose/ui/graphics/Color;", "(FFFFLandroidx/compose/ui/graphics/colorspace/ColorSpace;)J", "Companion_"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Oklab extends ColorSpace {
    private static final float[] ColorUtilsCompanion;
    private static final float[] FlutterError;
    private static final float[] IsEnabledMessage;
    private static final float[] IsEnabledMessageCompanion;

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float FlutterError(int p0) {
        return p0 == 0 ? 1.0f : 0.5f;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float IsEnabledMessage(int p0) {
        return p0 == 0 ? 0.0f : -0.5f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Oklab(String str) {
        super(str, ColorModel.Companion.IsEnabledMessage(), 17, null);
        ColorModel.Companion companion = ColorModel.INSTANCE;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float[] IsEnabledMessage(float[] p0) {
        p0[0] = RangesKt.coerceIn(p0[0], 0.0f, 1.0f);
        p0[1] = RangesKt.coerceIn(p0[1], -0.5f, 0.5f);
        p0[2] = RangesKt.coerceIn(p0[2], -0.5f, 0.5f);
        ColorSpaceKt.ColorUtilsCompanion(ColorUtilsCompanion, p0);
        float f = p0[0];
        p0[0] = f * f * f;
        float f2 = p0[1];
        p0[1] = f2 * f2 * f2;
        float f3 = p0[2];
        p0[2] = f3 * f3 * f3;
        ColorSpaceKt.ColorUtilsCompanion(IsEnabledMessage, p0);
        return p0;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final long IsEnabledMessageCompanion(float p0, float p1, float p2) {
        float fCoerceIn = RangesKt.coerceIn(p0, 0.0f, 1.0f);
        float fCoerceIn2 = RangesKt.coerceIn(p1, -0.5f, 0.5f);
        float fCoerceIn3 = RangesKt.coerceIn(p2, -0.5f, 0.5f);
        float[] fArr = ColorUtilsCompanion;
        float fIsEnabledMessageCompanion = ColorSpaceKt.IsEnabledMessageCompanion(fArr, fCoerceIn, fCoerceIn2, fCoerceIn3);
        float fColorUtils = ColorSpaceKt.ColorUtils(fArr, fCoerceIn, fCoerceIn2, fCoerceIn3);
        float fColorUtilsCompanion = ColorSpaceKt.ColorUtilsCompanion(fArr, fCoerceIn, fCoerceIn2, fCoerceIn3);
        float f = fIsEnabledMessageCompanion * fIsEnabledMessageCompanion * fIsEnabledMessageCompanion;
        float f2 = fColorUtils * fColorUtils * fColorUtils;
        float f3 = fColorUtilsCompanion * fColorUtilsCompanion * fColorUtilsCompanion;
        float[] fArr2 = IsEnabledMessage;
        return (((long) Float.floatToRawIntBits(ColorSpaceKt.IsEnabledMessageCompanion(fArr2, f, f2, f3))) << 32) | (((long) Float.floatToRawIntBits(ColorSpaceKt.ColorUtils(fArr2, f, f2, f3))) & KeyboardMap.kValueMask);
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float IsEnabledMessage(float p0, float p1, float p2) {
        float fCoerceIn = RangesKt.coerceIn(p0, 0.0f, 1.0f);
        float fCoerceIn2 = RangesKt.coerceIn(p1, -0.5f, 0.5f);
        float fCoerceIn3 = RangesKt.coerceIn(p2, -0.5f, 0.5f);
        float[] fArr = ColorUtilsCompanion;
        float fIsEnabledMessageCompanion = ColorSpaceKt.IsEnabledMessageCompanion(fArr, fCoerceIn, fCoerceIn2, fCoerceIn3);
        float fColorUtils = ColorSpaceKt.ColorUtils(fArr, fCoerceIn, fCoerceIn2, fCoerceIn3);
        float fColorUtilsCompanion = ColorSpaceKt.ColorUtilsCompanion(fArr, fCoerceIn, fCoerceIn2, fCoerceIn3);
        return ColorSpaceKt.ColorUtilsCompanion(IsEnabledMessage, fIsEnabledMessageCompanion * fIsEnabledMessageCompanion * fIsEnabledMessageCompanion, fColorUtils * fColorUtils * fColorUtils, fColorUtilsCompanion * fColorUtilsCompanion * fColorUtilsCompanion);
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final long IsEnabledMessage(float p0, float p1, float p2, float p3, ColorSpace p4) {
        float[] fArr = IsEnabledMessageCompanion;
        float fIsEnabledMessageCompanion = ColorSpaceKt.IsEnabledMessageCompanion(fArr, p0, p1, p2);
        float fColorUtils = ColorSpaceKt.ColorUtils(fArr, p0, p1, p2);
        float fColorUtilsCompanion = ColorSpaceKt.ColorUtilsCompanion(fArr, p0, p1, p2);
        float fSignum = Math.signum(fIsEnabledMessageCompanion) * ((float) Math.pow(Math.abs(fIsEnabledMessageCompanion), 0.3333333432674408d));
        float fSignum2 = Math.signum(fColorUtils) * ((float) Math.pow(Math.abs(fColorUtils), 0.3333333432674408d));
        float fSignum3 = Math.signum(fColorUtilsCompanion) * ((float) Math.pow(Math.abs(fColorUtilsCompanion), 0.3333333432674408d));
        float[] fArr2 = FlutterError;
        return ColorKt.IsEnabledMessage(ColorSpaceKt.IsEnabledMessageCompanion(fArr2, fSignum, fSignum2, fSignum3), ColorSpaceKt.ColorUtils(fArr2, fSignum, fSignum2, fSignum3), ColorSpaceKt.ColorUtilsCompanion(fArr2, fSignum, fSignum2, fSignum3), p3, p4);
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float[] ColorUtilsCompanion(float[] p0) {
        ColorSpaceKt.ColorUtilsCompanion(IsEnabledMessageCompanion, p0);
        p0[0] = Math.signum(p0[0]) * ((float) Math.pow(Math.abs(p0[0]), 0.3333333432674408d));
        p0[1] = Math.signum(p0[1]) * ((float) Math.pow(Math.abs(p0[1]), 0.3333333432674408d));
        p0[2] = Math.signum(p0[2]) * ((float) Math.pow(Math.abs(p0[2]), 0.3333333432674408d));
        ColorSpaceKt.ColorUtilsCompanion(FlutterError, p0);
        return p0;
    }

    static {
        Adaptation.Companion companion = Adaptation.INSTANCE;
        float[] isEnabledMessage = Adaptation.Companion.ColorUtils().getIsEnabledMessage();
        Illuminant illuminant = Illuminant.INSTANCE;
        float[] fArrIsEnabledMessage = Illuminant.ColorUtilsCompanion().IsEnabledMessage();
        Illuminant illuminant2 = Illuminant.INSTANCE;
        float[] fArrIsEnabledMessage2 = ColorSpaceKt.IsEnabledMessage(new float[]{0.818933f, 0.032984544f, 0.0482003f, 0.36186674f, 0.9293119f, 0.26436627f, -0.12885971f, 0.03614564f, 0.6338517f}, ColorSpaceKt.ColorUtilsCompanion(isEnabledMessage, fArrIsEnabledMessage, Illuminant.FlutterError().IsEnabledMessage()));
        IsEnabledMessageCompanion = fArrIsEnabledMessage2;
        float[] fArr = {0.21045426f, 1.9779985f, 0.025904037f, 0.7936178f, -2.4285922f, 0.78277177f, -0.004072047f, 0.4505937f, -0.80867577f};
        FlutterError = fArr;
        IsEnabledMessage = ColorSpaceKt.FlutterError(fArrIsEnabledMessage2);
        ColorUtilsCompanion = ColorSpaceKt.FlutterError(fArr);
    }
}
