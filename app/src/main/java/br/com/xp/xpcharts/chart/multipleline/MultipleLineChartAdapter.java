package br.com.xp.xpcharts.chart.multipleline;

import android.graphics.RectF;
import br.com.xp.xpcharts.chart.adapter.ChartAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0014\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u00020\n2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u000e\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u0017R\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0018R\u0016\u0010\u0014\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0019R\u0014\u0010\u0011\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u001aR\u0014\u0010\u000e\u001a\u00020\u001b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u001c"}, d2 = {"Lbr/com/xp/xpcharts/chart/multipleline/MultipleLineChartAdapter;", "Lbr/com/xp/xpcharts/chart/adapter/ChartAdapter;", "<init>", "()V", "", "p0", "FlutterError", "(I)I", "", "", "", "IsEnabledMessageCompanion", "(Ljava/util/List;)V", "", "IsEnabledMessage", "()Z", "ToggleMessage", "ColorUtils", "(I)[F", "", "ColorUtilsCompanion", "(I)F", "p1", "(II)F", "Ljava/util/List;", "Z", "()I", "Landroid/graphics/RectF;", "()Landroid/graphics/RectF;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MultipleLineChartAdapter extends ChartAdapter {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private List<float[]> IsEnabledMessageCompanion = new ArrayList();

    public final /* synthetic */ Object getItem(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 53;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return ColorUtils(i);
        }
        ColorUtils(i);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.xpcharts.chart.adapter.ChartAdapter
    public final int IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessageCompanion.size();
        }
        int i3 = 49 / 0;
        return this.IsEnabledMessageCompanion.size();
    }

    @Override // br.com.xp.xpcharts.chart.adapter.ChartAdapter
    public final RectF ColorUtilsCompanion() {
        float fMax;
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean zIsEnabledMessage = IsEnabledMessage();
        float fMin = Float.MAX_VALUE;
        float fFlutterError = zIsEnabledMessage ^ true ? Float.MAX_VALUE : FlutterError();
        float fMax2 = -3.4028235E38f;
        if (zIsEnabledMessage) {
            int i3 = IsEnabledMessageCompanion + 53;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i3 % 2;
            int i6 = i4 + 39;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            fMax = fFlutterError;
        } else {
            fMax = -3.4028235E38f;
        }
        Iterator<T> it = this.IsEnabledMessageCompanion.iterator();
        while (!(!it.hasNext())) {
            float[] fArr = (float[]) it.next();
            int length = fArr.length;
            int i8 = 0;
            int i9 = 0;
            while (i8 < length) {
                float f = fArr[i8];
                float f2 = i9;
                fMin = Math.min(fMin, f2);
                fMax2 = Math.max(fMax2, f2);
                fFlutterError = Math.min(fFlutterError, f);
                fMax = Math.max(fMax, f);
                i8++;
                i9++;
                int i10 = FlutterError + 17;
                IsEnabledMessageCompanion = i10 % 128;
                int i11 = i10 % 2;
            }
        }
        return FlutterError(fMin, fFlutterError, fMax2, fMax);
    }

    public final int FlutterError(int p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessageCompanion.get(p0).length;
        }
        int i3 = 25 / 0;
        return this.IsEnabledMessageCompanion.get(p0).length;
    }

    public final void IsEnabledMessageCompanion(List<float[]> p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion = p0;
        ColorUtils();
        int i4 = IsEnabledMessageCompanion + 87;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xp.xpcharts.chart.adapter.ChartAdapter
    public final boolean IsEnabledMessage() {
        int i = 2 % 2;
        if (!this.ColorUtilsCompanion) {
            return ToggleMessage();
        }
        int i2 = FlutterError;
        int i3 = i2 + 35;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 33;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return true;
    }

    private final boolean ToggleMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessageCompanion.iterator();
            throw null;
        }
        Iterator<T> it = this.IsEnabledMessageCompanion.iterator();
        while (true) {
            int i3 = 0;
            if (!it.hasNext()) {
                return false;
            }
            float[] fArr = (float[]) it.next();
            int length = fArr.length;
            while (i3 < length) {
                if (fArr[i3] < 0.0f) {
                    return true;
                }
                i3++;
                int i4 = IsEnabledMessageCompanion + 27;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
            }
        }
    }

    private float[] ColorUtils(int p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessageCompanion.get(p0);
        }
        this.IsEnabledMessageCompanion.get(p0);
        throw null;
    }

    public final float IsEnabledMessage(int p0, int p1) {
        float f;
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        try {
            f = this.IsEnabledMessageCompanion.get(p0)[p1];
        } catch (Exception unused) {
            f = 0.0f;
        }
        int i4 = IsEnabledMessageCompanion + 7;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return f;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.xpcharts.chart.adapter.ChartAdapter
    @Deprecated(message = "This method is deprecated for MultipleLineChartAdapter", replaceWith = @ReplaceWith(expression = "getYofIndex()", imports = {}))
    public final float ColorUtilsCompanion(int p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 21;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 3;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return 0.0f;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
