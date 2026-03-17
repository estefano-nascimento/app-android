package br.com.xpinc.riskgenius.simulate.di;

import kotlin.Metadata;
import org.koin.core.qualifier.QualifierKt;
import org.koin.core.qualifier.StringQualifier;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u0017\u0010\u0003\u001a\u00020\u00008\u0007¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\"\u001a\u0010\u0005\u001a\u00020\u00008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0001\u0010\u0004"}, d2 = {"Lorg/koin/core/qualifier/StringQualifier;", "ColorUtilsCompanion", "Lorg/koin/core/qualifier/StringQualifier;", "ColorUtils", "()Lorg/koin/core/qualifier/StringQualifier;", "IsEnabledMessageCompanion"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class RiskGeniusSimulateModuleKt {
    private static int ColorUtils = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int ToggleMessage = 1;
    private static final StringQualifier ColorUtilsCompanion = QualifierKt.IsEnabledMessage("RiskGeniusSimulateRequestDispatcher");
    private static final StringQualifier IsEnabledMessageCompanion = QualifierKt.IsEnabledMessage("RiskGeniusSimulateRequestEventListener");

    static {
        int i = ColorUtils + 59;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    public static final StringQualifier ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 75;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        StringQualifier stringQualifier = IsEnabledMessageCompanion;
        int i5 = i2 + 107;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return stringQualifier;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final StringQualifier ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion;
        }
        throw null;
    }
}
