package br.com.xp.xpcharts.chart.adapter;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.graphics.RectF;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\fH&¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0003J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0015¢\u0006\u0004\b\u0014\u0010\u0016J\u0015\u0010\u000f\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0015¢\u0006\u0004\b\u000f\u0010\u0016R\u0014\u0010\r\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0018R\u001a\u0010\n\u001a\u00020\u00048\u0017X\u0096D¢\u0006\f\n\u0004\b\r\u0010\u0019\u001a\u0004\b\n\u0010\u001aR\u0014\u0010\u0014\u001a\u00020\t8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u001bR\u0014\u0010\u000f\u001a\u00020\f8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u001c"}, d2 = {"Lbr/com/xp/xpcharts/chart/adapter/ChartAdapter;", "", "<init>", "()V", "", "p0", "p1", "p2", "p3", "Landroid/graphics/RectF;", "FlutterError", "(FFFF)Landroid/graphics/RectF;", "", "ColorUtilsCompanion", "(I)F", "IsEnabledMessageCompanion", "", "IsEnabledMessage", "()Z", "", "ColorUtils", "Landroid/database/DataSetObserver;", "(Landroid/database/DataSetObserver;)V", "Landroid/database/DataSetObservable;", "Landroid/database/DataSetObservable;", CoreConstants.Wrapper.Type.FLUTTER, "()F", "()Landroid/graphics/RectF;", "()I"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ChartAdapter {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final float FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final DataSetObservable ColorUtilsCompanion = new DataSetObservable();

    public abstract float ColorUtilsCompanion(int p0);

    public abstract int IsEnabledMessageCompanion();

    public RectF ColorUtilsCompanion() {
        int i = 2 % 2;
        int iIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        boolean zIsEnabledMessage = IsEnabledMessage();
        float fCoerceAtMost = Float.MAX_VALUE;
        float fFlutterError = zIsEnabledMessage ? FlutterError() : Float.MAX_VALUE;
        float fCoerceAtLeast = -3.4028235E38f;
        float fCoerceAtLeast2 = !zIsEnabledMessage ? -3.4028235E38f : fFlutterError;
        int i2 = 0;
        while (i2 < iIsEnabledMessageCompanion) {
            int i3 = IsEnabledMessage + 23;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                float fIsEnabledMessageCompanion = IsEnabledMessageCompanion(i2);
                fCoerceAtMost = RangesKt.coerceAtMost(fCoerceAtMost, fIsEnabledMessageCompanion);
                fCoerceAtLeast = RangesKt.coerceAtLeast(fCoerceAtLeast, fIsEnabledMessageCompanion);
                float fColorUtilsCompanion = ColorUtilsCompanion(i2);
                fFlutterError = RangesKt.coerceAtMost(fFlutterError, fColorUtilsCompanion);
                fCoerceAtLeast2 = RangesKt.coerceAtLeast(fCoerceAtLeast2, fColorUtilsCompanion);
                i2 += 74;
            } else {
                float fIsEnabledMessageCompanion2 = IsEnabledMessageCompanion(i2);
                fCoerceAtMost = RangesKt.coerceAtMost(fCoerceAtMost, fIsEnabledMessageCompanion2);
                fCoerceAtLeast = RangesKt.coerceAtLeast(fCoerceAtLeast, fIsEnabledMessageCompanion2);
                float fColorUtilsCompanion2 = ColorUtilsCompanion(i2);
                fFlutterError = RangesKt.coerceAtMost(fFlutterError, fColorUtilsCompanion2);
                fCoerceAtLeast2 = RangesKt.coerceAtLeast(fCoerceAtLeast2, fColorUtilsCompanion2);
                i2++;
            }
        }
        RectF rectFFlutterError = FlutterError(fCoerceAtMost, fFlutterError, fCoerceAtLeast, fCoerceAtLeast2);
        int i4 = ColorUtils + 103;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return rectFFlutterError;
    }

    protected static RectF FlutterError(float p0, float p1, float p2, float p3) {
        int i = 2 % 2;
        RectF rectF = new RectF(p0, p1, p2, p3);
        int i2 = IsEnabledMessage + 83;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return rectF;
    }

    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtilsCompanion.notifyChanged();
        int i4 = ColorUtils + 23;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 57 / 0;
        }
    }

    public final void ColorUtils(DataSetObserver p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtilsCompanion.registerObserver(p0);
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtilsCompanion.registerObserver(p0);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void IsEnabledMessageCompanion(DataSetObserver p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion.unregisterObserver(p0);
        int i4 = IsEnabledMessage + 7;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public boolean IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 63;
        IsEnabledMessage = i3 % 128;
        boolean z = i3 % 2 == 0;
        int i4 = i2 + 77;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public static float IsEnabledMessageCompanion(int p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return p0;
        }
        throw null;
    }

    public float FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.FlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
