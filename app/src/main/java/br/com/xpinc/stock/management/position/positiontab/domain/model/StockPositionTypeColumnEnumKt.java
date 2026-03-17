package br.com.xpinc.stock.management.position.positiontab.domain.model;

import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import com.dynatrace.android.agent.Global;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0010\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0015\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "", "IsEnabledMessageCompanion", "(Ljava/lang/Double;)Ljava/lang/String;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class StockPositionTypeColumnEnumKt {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    public static final /* synthetic */ String ColorUtilsCompanion(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(d);
        }
        IsEnabledMessageCompanion(d);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final String IsEnabledMessageCompanion(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        if (d != null) {
            double dFlutterError = KotlinExtensionsKt.FlutterError(d.doubleValue() * 100.0d, 2);
            StringBuilder sb = new StringBuilder();
            sb.append(dFlutterError);
            sb.append("%");
            String string = sb.toString();
            if (string != null) {
                return string;
            }
        }
        int i4 = ColorUtilsCompanion + 121;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return Global.HYPHEN;
    }
}
