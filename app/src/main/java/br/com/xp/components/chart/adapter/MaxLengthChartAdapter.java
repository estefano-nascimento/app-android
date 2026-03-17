package br.com.xp.components.chart.adapter;

import android.graphics.RectF;
import br.com.xp.components.chart.line.LineChartAdapter;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u00128\u0006@\u0007X\u0086\u000e¢\u0006\f\n\u0004\b\r\u0010\u0013\"\u0004\b\u0010\u0010\u0014R(\u0010\u0017\u001a\u0004\u0018\u00010\f2\b\u0010\b\u001a\u0004\u0018\u00010\f8\u0006@GX\u0087\u000e¢\u0006\f\n\u0004\b\u0010\u0010\u0015\"\u0004\b\n\u0010\u0016"}, d2 = {"Lbr/com/xp/components/chart/adapter/MaxLengthChartAdapter;", "Lbr/com/xp/components/chart/line/LineChartAdapter;", "<init>", "()V", "Landroid/graphics/RectF;", "ColorUtils", "()Landroid/graphics/RectF;", "", "p0", "", "IsEnabledMessage", "([F)V", "", "IsEnabledMessageCompanion", "()F", "", "FlutterError", "()Z", "", "Ljava/lang/Integer;", "(Ljava/lang/Integer;)V", "Ljava/lang/Float;", "(Ljava/lang/Float;)V", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class MaxLengthChartAdapter extends LineChartAdapter {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private Float ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private Integer FlutterError;

    public final void IsEnabledMessage(Float f) {
        boolean z;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.areEqual(this.ColorUtilsCompanion, f);
            throw null;
        }
        if (!Intrinsics.areEqual(this.ColorUtilsCompanion, f)) {
            this.ColorUtilsCompanion = f;
            if (WakelockPlusApi().length == 0) {
                int i3 = ColorUtils + 125;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                IsEnabledMessage();
                int i5 = IsEnabledMessage + 35;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        }
        int i7 = ColorUtils + 45;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
    }

    @Override // br.com.xp.components.chart.adapter.SimpleChartAdapter
    public final RectF ColorUtils() {
        float fCoerceAtMost;
        int i = 2 % 2;
        int iColorUtilsCompanion = ColorUtilsCompanion();
        boolean zFlutterError = FlutterError();
        float fCoerceAtMost2 = Float.MAX_VALUE;
        if (zFlutterError) {
            int i2 = ColorUtils + 97;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                IsEnabledMessageCompanion();
                throw null;
            }
            fCoerceAtMost = IsEnabledMessageCompanion();
        } else {
            fCoerceAtMost = Float.MAX_VALUE;
        }
        float fIntValue = -3.4028235E38f;
        float fCoerceAtLeast = !(zFlutterError ^ true) ? fCoerceAtMost : -3.4028235E38f;
        for (int i3 = 0; i3 < iColorUtilsCompanion; i3++) {
            int i4 = ColorUtils + 95;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            float fColorUtils = ColorUtils(i3);
            fCoerceAtMost2 = RangesKt.coerceAtMost(fCoerceAtMost2, fColorUtils);
            fIntValue = RangesKt.coerceAtLeast(fIntValue, fColorUtils);
            float fIsEnabledMessage = IsEnabledMessage(i3);
            fCoerceAtMost = RangesKt.coerceAtMost(fCoerceAtMost, fIsEnabledMessage);
            fCoerceAtLeast = RangesKt.coerceAtLeast(fCoerceAtLeast, fIsEnabledMessage);
        }
        Integer num = this.FlutterError;
        if (num != null) {
            fIntValue = num.intValue();
        }
        RectF rectFIsEnabledMessage = IsEnabledMessage(fCoerceAtMost2, fCoerceAtMost, fIntValue, fCoerceAtLeast);
        Intrinsics.checkNotNullExpressionValue(rectFIsEnabledMessage, "");
        return rectFIsEnabledMessage;
    }

    @Override // br.com.xp.components.chart.line.LineChartAdapter
    public final void IsEnabledMessage(float[] p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (!Arrays.equals(WakelockPlusApi(), p0)) {
            int i2 = IsEnabledMessage + 97;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            super.IsEnabledMessage(p0);
        }
        int i4 = IsEnabledMessage + 41;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.components.chart.adapter.SimpleChartAdapter
    public final float IsEnabledMessageCompanion() {
        float fIsEnabledMessageCompanion;
        int i = 2 % 2;
        Float f = this.ColorUtilsCompanion;
        if (f != null) {
            int i2 = ColorUtils + 77;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            fIsEnabledMessageCompanion = f.floatValue();
        } else {
            fIsEnabledMessageCompanion = super.IsEnabledMessageCompanion();
        }
        int i4 = IsEnabledMessage + 11;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 41 / 0;
        }
        return fIsEnabledMessageCompanion;
    }

    @Override // br.com.xp.components.chart.line.LineChartAdapter, br.com.xp.components.chart.adapter.SimpleChartAdapter
    public final boolean FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this.ColorUtilsCompanion != null) {
            return true;
        }
        boolean zFlutterError = super.FlutterError();
        int i3 = ColorUtils + 121;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return zFlutterError;
    }

    public final void FlutterError(Integer num) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 55;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.FlutterError = num;
        if (i4 != 0) {
            int i5 = 59 / 0;
        }
        int i6 = i2 + 57;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
    }
}
