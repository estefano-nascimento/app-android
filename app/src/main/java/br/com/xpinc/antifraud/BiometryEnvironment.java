package br.com.xpinc.antifraud;

import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsAnalyticsConfig;
import com.google.android.gms.internal.measurement.zzbd;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "A configuração dessa classe é essencial no momento, porém, essa classe será descontinuada após o desligamento da Oiti, não criar dependencia forte com esse objeto.")
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001B\u007f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010 \u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b!\u0010\u001dR\u001a\u0010$\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010\u001dR\u001a\u0010&\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b%\u0010\u001dR\u001a\u0010!\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010\u001f\u001a\u0004\b(\u0010\u001dR\u001a\u0010(\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010)\u001a\u0004\b'\u0010*R\u001a\u0010'\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010\u001f\u001a\u0004\b+\u0010\u001dR \u0010#\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010,\u001a\u0004\b \u0010-R\u001c\u0010+\u001a\u0004\u0018\u00010\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010.\u001a\u0004\b&\u0010/R\u001c\u0010%\u001a\u0004\u0018\u00010\u00108\u0007X\u0087\u0004¢\u0006\f\n\u0004\b \u00100\u001a\u0004\b$\u00101R\u001a\u00103\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b2\u0010\u001f\u001a\u0004\b3\u0010\u001dR\u0014\u0010\"\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b(\u0010\u001f"}, d2 = {"Lbr/com/xpinc/antifraud/BiometryEnvironment;", "", "", "p0", "p1", "p2", "p3", "p4", "Lbr/com/xpinc/antifraud/OtpProvider;", "p5", "p6", "", "Lokhttp3/Interceptor;", "p7", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsAnalyticsConfig;", "p8", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p9", "p10", "p11", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/antifraud/OtpProvider;Ljava/lang/String;Ljava/util/List;Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsAnalyticsConfig;Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;Ljava/lang/String;Ljava/lang/String;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/lang/String;", "FlutterError", "ColorUtils", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCompanion", "ColorUtilsCompanion", "WakelockPlusApi", "IsEnabledMessage", "ToggleMessage", "Messages_gKt", "Lbr/com/xpinc/antifraud/OtpProvider;", "()Lbr/com/xpinc/antifraud/OtpProvider;", "ToggleMessageCompanion", "Ljava/util/List;", "()Ljava/util/List;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsAnalyticsConfig;", "()Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsAnalyticsConfig;", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "()Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "ArtificialStackFrames", "WakelockPlusApiCodec"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BiometryEnvironment {
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final String WakelockPlusApiCodec;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final List<Interceptor> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Analytics WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final FacialBiometricsAnalyticsConfig ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String FlutterError;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final String WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final String ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final String ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final OtpProvider Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final String IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i;
        int i9 = (~(i7 | i8)) | (~(i7 | i5)) | (~(i8 | i5));
        int i10 = ~(i | i7);
        int i11 = i5 | i10 | (~(i8 | i2));
        int i12 = i5 + i2 + i6 + ((-393945980) * i4) + (1728320405 * i3);
        int i13 = i12 * i12;
        int i14 = ((-1552544754) * i5) + 1566572544 + ((-1100352524) * i2) + (i9 * (-226096115)) + ((-226096115) * i10) + (226096115 * i11) + ((-1326448640) * i6) + (2076180480 * i4) + ((-877658112) * i3) + (214302720 * i13);
        int i15 = ((i5 * (-252835662)) - 192251156) + (i2 * (-252834676)) + (i9 * (-493)) + (i10 * (-493)) + (i11 * 493) + (i6 * (-252835169)) + (i4 * 1574575612) + (i3 * 147979147) + (i13 * (-1426456576));
        return i14 + ((i15 * i15) * 2075787264) != 1 ? IsEnabledMessageCompanion(objArr) : ColorUtilsCompanion(objArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private BiometryEnvironment(String str, String str2, String str3, String str4, String str5, OtpProvider otpProvider, String str6, List<? extends Interceptor> list, FacialBiometricsAnalyticsConfig facialBiometricsAnalyticsConfig, Analytics analytics, String str7, String str8) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        Intrinsics.checkNotNullParameter(otpProvider, "");
        Intrinsics.checkNotNullParameter(str6, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(str7, "");
        Intrinsics.checkNotNullParameter(str8, "");
        this.FlutterError = str;
        this.IsEnabledMessageCompanion = str2;
        this.ColorUtilsCompanion = str3;
        this.IsEnabledMessage = str4;
        this.ColorUtils = str5;
        this.Messages_gKt = otpProvider;
        this.ToggleMessage = str6;
        this.WakelockPlusApiCompanion = list;
        this.ToggleMessageCompanion = facialBiometricsAnalyticsConfig;
        this.WakelockPlusApi = analytics;
        this.WakelockPlusApiCodec = str7;
        this.WakelockPlusApiCompanioncodec2 = str8;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ BiometryEnvironment(String str, String str2, String str3, String str4, String str5, OtpProvider otpProvider, String str6, List list, FacialBiometricsAnalyticsConfig facialBiometricsAnalyticsConfig, Analytics analytics, String str7, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str9;
        String str10;
        FacialBiometricsAnalyticsConfig facialBiometricsAnalyticsConfig2;
        Analytics analytics2;
        if ((i & 8) != 0) {
            int i2 = 2 % 2;
            str9 = "";
        } else {
            str9 = str4;
        }
        if ((i & 16) != 0) {
            int i3 = WakelockPlusApiCodec + 57;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
            int i4 = i3 % 2;
            str10 = "";
        } else {
            str10 = str5;
        }
        List listEmptyList = (i & 128) != 0 ? CollectionsKt.emptyList() : list;
        if ((i & 256) != 0) {
            int i5 = 2 % 2;
            facialBiometricsAnalyticsConfig2 = null;
        } else {
            facialBiometricsAnalyticsConfig2 = facialBiometricsAnalyticsConfig;
        }
        if ((i & 512) != 0) {
            int i6 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 79;
            WakelockPlusApiCodec = i6 % 128;
            int i7 = i6 % 2;
            int i8 = 2 % 2;
            analytics2 = null;
        } else {
            analytics2 = analytics;
        }
        this(str, str2, str3, str9, str10, otpProvider, str6, listEmptyList, facialBiometricsAnalyticsConfig2, analytics2, (i & 1024) != 0 ? "" : str7, (i & 2048) != 0 ? "" : str8);
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        BiometryEnvironment biometryEnvironment = (BiometryEnvironment) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 67;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        String str = biometryEnvironment.FlutterError;
        if (i3 != 0) {
            return str;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        BiometryEnvironment biometryEnvironment = (BiometryEnvironment) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Analytics analytics = biometryEnvironment.WakelockPlusApi;
        if (i3 != 0) {
            int i4 = 30 / 0;
        }
        return analytics;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.FlutterError;
        String str2 = this.IsEnabledMessageCompanion;
        String str3 = this.ColorUtilsCompanion;
        String str4 = this.IsEnabledMessage;
        String str5 = this.ColorUtils;
        OtpProvider otpProvider = this.Messages_gKt;
        String str6 = this.ToggleMessage;
        List<Interceptor> list = this.WakelockPlusApiCompanion;
        FacialBiometricsAnalyticsConfig facialBiometricsAnalyticsConfig = this.ToggleMessageCompanion;
        Analytics analytics = this.WakelockPlusApi;
        String str7 = this.WakelockPlusApiCodec;
        String str8 = this.WakelockPlusApiCompanioncodec2;
        StringBuilder sb = new StringBuilder("BiometryEnvironment(FlutterError=");
        sb.append(str);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(str2);
        sb.append(", ColorUtilsCompanion=");
        sb.append(str3);
        sb.append(", IsEnabledMessage=");
        sb.append(str4);
        sb.append(", ColorUtils=");
        sb.append(str5);
        sb.append(", Messages_gKt=");
        sb.append(otpProvider);
        sb.append(", ToggleMessage=");
        sb.append(str6);
        sb.append(", WakelockPlusApiCompanion=");
        sb.append(list);
        sb.append(", ToggleMessageCompanion=");
        sb.append(facialBiometricsAnalyticsConfig);
        sb.append(", WakelockPlusApi=");
        sb.append(analytics);
        sb.append(", WakelockPlusApiCodec=");
        sb.append(str7);
        sb.append(", WakelockPlusApiCompanioncodec2=");
        sb.append(str8);
        sb.append(")");
        String string = sb.toString();
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 29;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 121;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.FlutterError.hashCode();
        int iHashCode2 = this.IsEnabledMessageCompanion.hashCode();
        int iHashCode3 = this.ColorUtilsCompanion.hashCode();
        int iHashCode4 = this.IsEnabledMessage.hashCode();
        int iHashCode5 = this.ColorUtils.hashCode();
        int iHashCode6 = this.Messages_gKt.hashCode();
        int iHashCode7 = this.ToggleMessage.hashCode();
        int iHashCode8 = this.WakelockPlusApiCompanion.hashCode();
        FacialBiometricsAnalyticsConfig facialBiometricsAnalyticsConfig = this.ToggleMessageCompanion;
        int iHashCode9 = 0;
        int iHashCode10 = facialBiometricsAnalyticsConfig == null ? 0 : facialBiometricsAnalyticsConfig.hashCode();
        Analytics analytics = this.WakelockPlusApi;
        if (analytics != null) {
            int i4 = WakelockPlusApiCodec + 65;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            if (i4 % 2 != 0) {
                analytics.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            iHashCode9 = analytics.hashCode();
        }
        int iHashCode11 = (((((((((((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode10) * 31) + iHashCode9) * 31) + this.WakelockPlusApiCodec.hashCode()) * 31) + this.WakelockPlusApiCompanioncodec2.hashCode();
        int i5 = WakelockPlusApiCodec + 85;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
        return iHashCode11;
    }

    public final String WakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 3;
        int i3 = i2 % 128;
        WakelockPlusApiCodec = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.WakelockPlusApiCodec;
        int i4 = i3 + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 1;
        int i3 = i2 % 128;
        WakelockPlusApiCodec = i3;
        int i4 = i2 % 2;
        String str = this.ColorUtilsCompanion;
        int i5 = i3 + 75;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 88 / 0;
        }
        return str;
    }

    public final String Messages_gKt() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec;
        int i3 = i2 + 21;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.ColorUtils;
        int i4 = i2 + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final OtpProvider ToggleMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 97;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        int i4 = i2 % 2;
        OtpProvider otpProvider = this.Messages_gKt;
        int i5 = i3 + 83;
        WakelockPlusApiCodec = i5 % 128;
        int i6 = i5 % 2;
        return otpProvider;
    }

    public final String WakelockPlusApi() {
        String str;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 95;
        int i3 = i2 % 128;
        WakelockPlusApiCodec = i3;
        if (i2 % 2 == 0) {
            str = this.IsEnabledMessage;
            int i4 = 63 / 0;
        } else {
            str = this.IsEnabledMessage;
        }
        int i5 = i3 + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 77;
        int i3 = i2 % 128;
        WakelockPlusApiCodec = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.ToggleMessage;
        int i4 = i3 + 33;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 10 / 0;
        }
        return str;
    }

    public final FacialBiometricsAnalyticsConfig IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 83;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        int i4 = i2 % 2;
        FacialBiometricsAnalyticsConfig facialBiometricsAnalyticsConfig = this.ToggleMessageCompanion;
        int i5 = i3 + 53;
        WakelockPlusApiCodec = i5 % 128;
        if (i5 % 2 != 0) {
            return facialBiometricsAnalyticsConfig;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<Interceptor> FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 41;
        int i3 = i2 % 128;
        WakelockPlusApiCodec = i3;
        int i4 = i2 % 2;
        List<Interceptor> list = this.WakelockPlusApiCompanion;
        int i5 = i3 + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String IsEnabledMessageCompanion() {
        Object[] objArr = {this};
        return (String) IsEnabledMessage(zzbd.IsEnabledMessageCompanion(), -61869049, zzbd.IsEnabledMessageCompanion(), objArr, zzbd.IsEnabledMessageCompanion(), 61869050, zzbd.IsEnabledMessageCompanion());
    }

    public final String ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 65;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.IsEnabledMessageCompanion;
        int i4 = i3 + 31;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final Analytics ColorUtilsCompanion() {
        Object[] objArr = {this};
        return (Analytics) IsEnabledMessage(zzbd.IsEnabledMessageCompanion(), 1315943246, zzbd.IsEnabledMessageCompanion(), objArr, zzbd.IsEnabledMessageCompanion(), -1315943246, zzbd.IsEnabledMessageCompanion());
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x00a2, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x00ab, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.WakelockPlusApi, r6.WakelockPlusApi) != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x00ad, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x00b6, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.WakelockPlusApiCodec, r6.WakelockPlusApiCodec) != false) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x00b8, code lost:
    
        r6 = br.com.xpinc.antifraud.BiometryEnvironment.WakelockPlusApiCompanionExternalSyntheticLambda0 + 93;
        br.com.xpinc.antifraud.BiometryEnvironment.WakelockPlusApiCodec = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x00c1, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x00ca, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.WakelockPlusApiCompanioncodec2, r6.WakelockPlusApiCompanioncodec2) == false) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x00cc, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x00cd, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0013, code lost:
    
        if (r5 == r6) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0016, code lost:
    
        if (r5 == r6) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0018, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x001b, code lost:
    
        if ((r6 instanceof br.com.xpinc.antifraud.BiometryEnvironment) != false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x001d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x001e, code lost:
    
        r6 = (br.com.xpinc.antifraud.BiometryEnvironment) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0028, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.FlutterError, r6.FlutterError) != false) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x002a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0033, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.IsEnabledMessageCompanion, r6.IsEnabledMessageCompanion) != false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0035, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x003e, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.ColorUtilsCompanion, r6.ColorUtilsCompanion) == false) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0048, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.IsEnabledMessage, r6.IsEnabledMessage) != false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x004a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0053, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.ColorUtils, r6.ColorUtils) != false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0055, code lost:
    
        r6 = br.com.xpinc.antifraud.BiometryEnvironment.WakelockPlusApiCompanionExternalSyntheticLambda0 + 71;
        br.com.xpinc.antifraud.BiometryEnvironment.WakelockPlusApiCodec = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x005e, code lost:
    
        if ((r6 % 2) != 0) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0060, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0061, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x006a, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.Messages_gKt, r6.Messages_gKt) != false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x006c, code lost:
    
        r6 = br.com.xpinc.antifraud.BiometryEnvironment.WakelockPlusApiCompanionExternalSyntheticLambda0 + 101;
        br.com.xpinc.antifraud.BiometryEnvironment.WakelockPlusApiCodec = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0075, code lost:
    
        if ((r6 % 2) != 0) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0077, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0078, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0081, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.ToggleMessage, r6.ToggleMessage) != false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0083, code lost:
    
        r6 = br.com.xpinc.antifraud.BiometryEnvironment.WakelockPlusApiCodec + 63;
        br.com.xpinc.antifraud.BiometryEnvironment.WakelockPlusApiCompanionExternalSyntheticLambda0 = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x008c, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0095, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.WakelockPlusApiCompanion, r6.WakelockPlusApiCompanion) != false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0097, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x00a0, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.ToggleMessageCompanion, r6.ToggleMessageCompanion) != false) goto L101;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.antifraud.BiometryEnvironment.equals(java.lang.Object):boolean");
    }
}
