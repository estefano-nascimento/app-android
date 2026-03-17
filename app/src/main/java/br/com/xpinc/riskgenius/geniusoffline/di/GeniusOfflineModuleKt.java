package br.com.xpinc.riskgenius.geniusoffline.di;

import kotlin.Metadata;
import org.koin.core.qualifier.QualifierKt;
import org.koin.core.qualifier.StringQualifier;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0007\"\u001a\u0010\u0005\u001a\u00020\u00008\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\"\u001a\u0010\u0007\u001a\u00020\u00008\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0002\u001a\u0004\b\u0001\u0010\u0004"}, d2 = {"Lorg/koin/core/qualifier/StringQualifier;", "IsEnabledMessageCompanion", "Lorg/koin/core/qualifier/StringQualifier;", "IsEnabledMessage", "()Lorg/koin/core/qualifier/StringQualifier;", "ColorUtils", "FlutterError", "ColorUtilsCompanion"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class GeniusOfflineModuleKt {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 0;
    private static int WakelockPlusApiCompanion = 1;
    private static final StringQualifier IsEnabledMessageCompanion = QualifierKt.IsEnabledMessage("riskGeniusOfflineRemote");
    private static final StringQualifier FlutterError = QualifierKt.IsEnabledMessage("riskGeniusOfflineLocal");

    static {
        int i = ColorUtilsCompanion + 39;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final StringQualifier IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 49;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        StringQualifier stringQualifier = IsEnabledMessageCompanion;
        if (i3 != 0) {
            int i4 = 20 / 0;
        }
        return stringQualifier;
    }

    public static final StringQualifier IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 53;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        StringQualifier stringQualifier = FlutterError;
        int i5 = i3 + 77;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return stringQualifier;
    }
}
