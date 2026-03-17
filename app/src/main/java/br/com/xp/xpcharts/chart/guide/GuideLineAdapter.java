package br.com.xp.xpcharts.chart.guide;

import android.graphics.RectF;
import br.com.xp.xpcharts.chart.adapter.ChartAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0013\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015R\u0014\u0010\u000e\u001a\u00020\u00168WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\r"}, d2 = {"Lbr/com/xp/xpcharts/chart/guide/GuideLineAdapter;", "Lbr/com/xp/xpcharts/chart/adapter/ChartAdapter;", "<init>", "()V", "", "p0", "", "", "p1", "", "IsEnabledMessage", "(ILjava/util/List;)V", "WakelockPlusApi", "()I", "ColorUtils", "(I)Ljava/lang/String;", "", "ColorUtilsCompanion", "(I)F", "FlutterError", "I", "Ljava/util/List;", "Landroid/graphics/RectF;", "()Landroid/graphics/RectF;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GuideLineAdapter extends ChartAdapter {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private List<String> IsEnabledMessage = new ArrayList();
    private int FlutterError;

    @Override // br.com.xp.xpcharts.chart.adapter.ChartAdapter
    public final RectF ColorUtilsCompanion() {
        int i = 2 % 2;
        RectF rectF = new RectF(0.0f, 0.0f, this.FlutterError, this.IsEnabledMessage.size());
        int i2 = IsEnabledMessage + 19;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return rectF;
        }
        throw null;
    }

    public final void IsEnabledMessage(int p0, List<String> p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        this.FlutterError = p0;
        this.IsEnabledMessage = p1;
        ColorUtils();
        int i4 = ColorUtilsCompanion + 121;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int size = this.IsEnabledMessage.size();
        int i4 = ColorUtilsCompanion + 27;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return size;
        }
        throw null;
    }

    public final String ColorUtils(int p0) {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            str = this.IsEnabledMessage.get(p0);
            int i3 = 70 / 0;
        } else {
            str = this.IsEnabledMessage.get(p0);
        }
        int i4 = IsEnabledMessage + 25;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.xpcharts.chart.adapter.ChartAdapter
    public final float ColorUtilsCompanion(int p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return p0;
        }
        throw null;
    }

    @Override // br.com.xp.xpcharts.chart.adapter.ChartAdapter
    public final int IsEnabledMessageCompanion() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 81;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            i = this.FlutterError;
            int i5 = 68 / 0;
        } else {
            i = this.FlutterError;
        }
        int i6 = i3 + 95;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            return i;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
