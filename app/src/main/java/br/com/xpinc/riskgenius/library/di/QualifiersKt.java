package br.com.xpinc.riskgenius.library.di;

import kotlin.Metadata;
import okhttp3.internal.ws.WebSocketReader;
import org.koin.core.qualifier.QualifierKt;
import org.koin.core.qualifier.StringQualifier;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0010\"\u001a\u0010\u0005\u001a\u00020\u00008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\"\u001a\u0010\u0007\u001a\u00020\u00008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0002\u001a\u0004\b\u0006\u0010\u0004\"\u001a\u0010\t\u001a\u00020\u00008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0002\u001a\u0004\b\u0001\u0010\u0004\"\u001a\u0010\n\u001a\u00020\u00008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0002\u001a\u0004\b\b\u0010\u0004\"\u001a\u0010\r\u001a\u00020\u00008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0002\u001a\u0004\b\f\u0010\u0004\"\u001a\u0010\u0001\u001a\u00020\u00008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0002\u001a\u0004\b\u000e\u0010\u0004\"\u001a\u0010\u0003\u001a\u00020\u00008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0002\u001a\u0004\b\t\u0010\u0004\"\u001a\u0010\u0006\u001a\u00020\u00008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0002\u001a\u0004\b\n\u0010\u0004\"\u001a\u0010\u000f\u001a\u00020\u00008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0002\u001a\u0004\b\u0007\u0010\u0004\"\u001a\u0010\b\u001a\u00020\u00008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0002\u001a\u0004\b\r\u0010\u0004\"\u001a\u0010\u000b\u001a\u00020\u00008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0002\u001a\u0004\b\u0005\u0010\u0004\"\u001a\u0010\u0010\u001a\u00020\u00008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0002\u001a\u0004\b\u000f\u0010\u0004"}, d2 = {"Lorg/koin/core/qualifier/StringQualifier;", "ToggleMessage", "Lorg/koin/core/qualifier/StringQualifier;", "WakelockPlusApi", "()Lorg/koin/core/qualifier/StringQualifier;", "ColorUtilsCompanion", "Messages_gKt", "IsEnabledMessage", "WakelockPlusApiCompanion", "ColorUtils", "FlutterError", "WakelockPlusApiCodec", "WakelockPlusApiCompanionExternalSyntheticLambda1", "IsEnabledMessageCompanion", "ArtificialStackFrames", "ToggleMessageCompanion", "WakelockPlusApiCompanionExternalSyntheticLambda0"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class QualifiersKt {
    private static int ArtificialStackFrames = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    private static int _CREATION = 1;
    private static final StringQualifier ToggleMessage = QualifierKt.IsEnabledMessage("clientGeniusSdkScope");
    private static final StringQualifier WakelockPlusApi = QualifierKt.IsEnabledMessage("riskGeniusRetrofit");
    private static final StringQualifier WakelockPlusApiCompanion = QualifierKt.IsEnabledMessage("networkEnvironmentQualifier");
    private static final StringQualifier Messages_gKt = QualifierKt.IsEnabledMessage("riskGeniusMoshi");
    private static final StringQualifier WakelockPlusApiCodec = QualifierKt.IsEnabledMessage("RiskGeniusSuitabilityTypeDescription");
    private static final StringQualifier WakelockPlusApiCompanionExternalSyntheticLambda1 = QualifierKt.IsEnabledMessage("RiskGeniusSuitabilityType");
    private static final StringQualifier ColorUtilsCompanion = QualifierKt.IsEnabledMessage("riskGeniusAnalytics");
    private static final StringQualifier ColorUtils = QualifierKt.IsEnabledMessage("riskGeniusReporter");
    private static final StringQualifier IsEnabledMessageCompanion = QualifierKt.IsEnabledMessage("riskGeniusCache");
    private static final StringQualifier FlutterError = QualifierKt.IsEnabledMessage("GENIUS_MAIN_SCHEDULER");
    private static final StringQualifier IsEnabledMessage = QualifierKt.IsEnabledMessage("GENIUS_IO_SCHEDULER");
    private static final StringQualifier ToggleMessageCompanion = QualifierKt.IsEnabledMessage("riskGeniusResources");

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~((~i) | i5);
        int i8 = (~((~i5) | (~i4))) | i7;
        int i9 = i5 | i4;
        int i10 = i5 + i4 + i6 + ((-39394691) * i2) + ((-2104995841) * i3);
        int i11 = i10 * i10;
        int i12 = (i5 * (-1880913482)) + 198443008 + ((-1880913482) * i4) + ((-1126725195) * i7) + (i8 * 1126725195) + (1126725195 * i9) + ((-754188288) * i6) + ((-1529085952) * i2) + ((-319553536) * i3) + ((-289079296) * i11);
        int i13 = ((i5 * 1773844906) - 1404835566) + (i4 * 1773844906) + (i7 * (-613)) + (i8 * 613) + (i9 * 613) + (i6 * 1773845519) + (i2 * 1055723859) + (i3 * 1996616689) + (i11 * (-1450508288));
        if (i12 + (i13 * i13 * (-778371072)) != 1) {
            return IsEnabledMessageCompanion(objArr);
        }
        int i14 = 2 % 2;
        int i15 = _CREATION + 61;
        int i16 = i15 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i16;
        int i17 = i15 % 2;
        StringQualifier stringQualifier = FlutterError;
        int i18 = i16 + 75;
        _CREATION = i18 % 128;
        int i19 = i18 % 2;
        return stringQualifier;
    }

    static {
        int i = ArtificialStackFrames + 71;
        WakelockPlusApiCompanioncodec2 = i % 128;
        int i2 = i % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 17;
        int i3 = i2 % 128;
        _CREATION = i3;
        int i4 = i2 % 2;
        StringQualifier stringQualifier = Messages_gKt;
        int i5 = i3 + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 == 0) {
            return stringQualifier;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final StringQualifier WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 37;
        _CREATION = i3 % 128;
        int i4 = i3 % 2;
        StringQualifier stringQualifier = WakelockPlusApiCodec;
        int i5 = i2 + 7;
        _CREATION = i5 % 128;
        int i6 = i5 % 2;
        return stringQualifier;
    }

    public static final StringQualifier ArtificialStackFrames() {
        int i = 2 % 2;
        int i2 = _CREATION;
        int i3 = i2 + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        StringQualifier stringQualifier = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i4 = i2 + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return stringQualifier;
    }

    public static final StringQualifier Messages_gKt() {
        StringQualifier stringQualifier;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 1;
        _CREATION = i3 % 128;
        if (i3 % 2 == 0) {
            stringQualifier = WakelockPlusApi;
            int i4 = 48 / 0;
        } else {
            stringQualifier = WakelockPlusApi;
        }
        int i5 = i2 + 109;
        _CREATION = i5 % 128;
        int i6 = i5 % 2;
        return stringQualifier;
    }

    public static final StringQualifier ToggleMessage() {
        int i = 2 % 2;
        int i2 = _CREATION + 113;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        int i4 = i2 % 2;
        StringQualifier stringQualifier = WakelockPlusApiCompanion;
        int i5 = i3 + 49;
        _CREATION = i5 % 128;
        int i6 = i5 % 2;
        return stringQualifier;
    }

    public static final StringQualifier WakelockPlusApiCompanion() {
        int iColorUtils = WebSocketReader.ColorUtils();
        int iColorUtils2 = WebSocketReader.ColorUtils();
        return (StringQualifier) IsEnabledMessageCompanion(iColorUtils, WebSocketReader.ColorUtils(), new Object[0], WebSocketReader.ColorUtils(), -1035976199, 1035976199, iColorUtils2);
    }

    public static final StringQualifier WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 93;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            return ToggleMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final StringQualifier ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = _CREATION + 29;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        int i4 = i2 % 2;
        StringQualifier stringQualifier = ToggleMessageCompanion;
        int i5 = i3 + 1;
        _CREATION = i5 % 128;
        int i6 = i5 % 2;
        return stringQualifier;
    }

    public static final StringQualifier FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 113;
        _CREATION = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        StringQualifier stringQualifier = ColorUtils;
        int i4 = i2 + 79;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return stringQualifier;
    }

    public static final StringQualifier IsEnabledMessageCompanion() {
        int iColorUtils = WebSocketReader.ColorUtils();
        int iColorUtils2 = WebSocketReader.ColorUtils();
        return (StringQualifier) IsEnabledMessageCompanion(iColorUtils, WebSocketReader.ColorUtils(), new Object[0], WebSocketReader.ColorUtils(), -1484898946, 1484898947, iColorUtils2);
    }

    public static final StringQualifier ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = _CREATION;
        int i3 = i2 + 95;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        StringQualifier stringQualifier = IsEnabledMessage;
        int i5 = i2 + 75;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 == 0) {
            return stringQualifier;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final StringQualifier IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 119;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final StringQualifier ColorUtils() {
        int i = 2 % 2;
        int i2 = _CREATION + 53;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        int i4 = i2 % 2;
        StringQualifier stringQualifier = ColorUtilsCompanion;
        int i5 = i3 + 123;
        _CREATION = i5 % 128;
        int i6 = i5 % 2;
        return stringQualifier;
    }
}
