package br.com.xpinc.mobile.facialbiometrics.configuration;

import br.com.xpinc.finance.loading.domain.usecase.NavigationUseCase$$ExternalSyntheticLambda6;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b$\b\u0086\b\u0018\u00002\u00020\u0001B\u0091\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001b\u001a\u00020\u00112\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010!R\u0017\u0010\"\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010!R\u001a\u0010%\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010#\u001a\u0004\b%\u0010!R\u001a\u0010$\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010#\u001a\u0004\b'\u0010!R\"\u0010)\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010#\u001a\u0004\b(\u0010!\"\u0004\b)\u0010*R\u001a\u0010.\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-R\u001a\u00101\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b)\u00100R\u001a\u00105\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b1\u00104R \u00102\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b1\u00106\u001a\u0004\b5\u00107R\"\u0010(\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b8\u0010#\u001a\u0004\b9\u0010!\"\u0004\b%\u0010*R\"\u0010+\u001a\u00020\u00118\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b5\u0010:\u001a\u0004\b8\u0010;\"\u0004\b\"\u0010<R\"\u0010'\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b9\u0010#\u001a\u0004\b2\u0010!\"\u0004\b\"\u0010*R\u001c\u00108\u001a\u00020\u00028\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b'\u0010#\u001a\u0004\b=\u0010!R\u001e\u0010=\u001a\u0004\u0018\u00010\u00158\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b$\u0010>\u001a\u0004\b\"\u0010?R\u001e\u00109\u001a\u0004\u0018\u00010\u00178\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b)\u0010@\u001a\u0004\b.\u0010A"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsEnvironment;", "", "", "p0", "p1", "p2", "p3", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FingerPrintSessionProvider;", "p4", "Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;", "p5", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/OtpTokenProvider;", "p6", "", "Lokhttp3/Interceptor;", "p7", "p8", "", "p9", "p10", "p11", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsAnalyticsConfig;", "p12", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p13", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/mobile/facialbiometrics/configuration/FingerPrintSessionProvider;Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;Lbr/com/xpinc/mobile/facialbiometrics/configuration/OtpTokenProvider;Ljava/util/List;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsAnalyticsConfig;Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;)V", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Ljava/lang/String;", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "WakelockPlusApiCompanioncodec2", "ArtificialStackFrames", "WakelockPlusApiCompanion", "FlutterError", "(Ljava/lang/String;)V", "ToggleMessageCompanion", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FingerPrintSessionProvider;", "()Lbr/com/xpinc/mobile/facialbiometrics/configuration/FingerPrintSessionProvider;", "ColorUtils", "Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;", "()Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;", "WakelockPlusApi", "Messages_gKt", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/OtpTokenProvider;", "()Lbr/com/xpinc/mobile/facialbiometrics/configuration/OtpTokenProvider;", "ToggleMessage", "Ljava/util/List;", "()Ljava/util/List;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Z", "()Z", "(Z)V", "WakelockPlusApiCodec", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsAnalyticsConfig;", "()Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsAnalyticsConfig;", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "()Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FacialBiometricsEnvironment {
    private static int ICustomTabsCallback = 1;
    private static int WakelockPlusApiCodec;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private String WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final BearerProviderSession WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private FacialBiometricsAnalyticsConfig WakelockPlusApiCodec;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private Analytics WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final String IsEnabledMessage;
    private final String IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final OtpTokenProvider ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private boolean ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final FingerPrintSessionProvider ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final List<Interceptor> Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private String FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private String ArtificialStackFrames;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private String WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i2;
        int i8 = (~(i7 | i)) | (~(i6 | i));
        int i9 = i6 | i2;
        int i10 = (~(i2 | (~i))) | (~(i7 | (~i6))) | (~i9);
        int i11 = i6 + i + i5 + (1350191703 * i4) + ((-44904237) * i3);
        int i12 = i11 * i11;
        int i13 = ((i6 * (-560584373)) - 948043776) + ((-560584373) * i) + ((-826660534) * i8) + (i9 * 826660534) + (826660534 * i10) + (266076160 * i5) + ((-71041024) * i4) + ((-766246912) * i3) + (1339949056 * i12);
        int i14 = (i6 * 1657715387) + 2046152777 + (i * 1657715387) + (i8 * (-918)) + (i9 * 918) + (i10 * 918) + (i5 * 1657716305) + (i4 * 1507858311) + (i3 * 1845144771) + (i12 * 155058176);
        int i15 = i13 + (i14 * i14 * 417464320);
        return i15 != 1 ? i15 != 2 ? i15 != 3 ? IsEnabledMessageCompanion(objArr) : ColorUtils(objArr) : FlutterError(objArr) : IsEnabledMessage(objArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private FacialBiometricsEnvironment(String str, String str2, String str3, String str4, FingerPrintSessionProvider fingerPrintSessionProvider, BearerProviderSession bearerProviderSession, OtpTokenProvider otpTokenProvider, List<? extends Interceptor> list, String str5, boolean z, String str6, String str7, FacialBiometricsAnalyticsConfig facialBiometricsAnalyticsConfig, Analytics analytics) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(fingerPrintSessionProvider, "");
        Intrinsics.checkNotNullParameter(bearerProviderSession, "");
        Intrinsics.checkNotNullParameter(otpTokenProvider, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(str5, "");
        Intrinsics.checkNotNullParameter(str6, "");
        Intrinsics.checkNotNullParameter(str7, "");
        this.IsEnabledMessage = str;
        this.IsEnabledMessageCompanion = str2;
        this.ColorUtilsCompanion = str3;
        this.FlutterError = str4;
        this.ColorUtils = fingerPrintSessionProvider;
        this.WakelockPlusApi = bearerProviderSession;
        this.ToggleMessage = otpTokenProvider;
        this.Messages_gKt = list;
        this.WakelockPlusApiCompanion = str5;
        this.ToggleMessageCompanion = z;
        this.ArtificialStackFrames = str6;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = str7;
        this.WakelockPlusApiCodec = facialBiometricsAnalyticsConfig;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = analytics;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ FacialBiometricsEnvironment(String str, String str2, String str3, String str4, FingerPrintSessionProvider fingerPrintSessionProvider, BearerProviderSession bearerProviderSession, OtpTokenProvider otpTokenProvider, List list, String str5, boolean z, String str6, String str7, FacialBiometricsAnalyticsConfig facialBiometricsAnalyticsConfig, Analytics analytics, int i, DefaultConstructorMarker defaultConstructorMarker) {
        List listEmptyList;
        String str8;
        boolean z2;
        String str9;
        FacialBiometricsAnalyticsConfig facialBiometricsAnalyticsConfig2;
        String str10 = (i & 8) != 0 ? "" : str4;
        if ((i & 128) != 0) {
            int i2 = 2 % 2;
            listEmptyList = CollectionsKt.emptyList();
        } else {
            listEmptyList = list;
        }
        if ((i & 256) != 0) {
            int i3 = ICustomTabsCallback + 103;
            WakelockPlusApiCodec = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 60 / 0;
            }
            int i5 = 2 % 2;
            str8 = "";
        } else {
            str8 = str5;
        }
        if ((i & 512) != 0) {
            int i6 = ICustomTabsCallback + 35;
            WakelockPlusApiCodec = i6 % 128;
            int i7 = i6 % 2;
            z2 = true;
        } else {
            z2 = z;
        }
        String str11 = (i & 1024) != 0 ? "" : str6;
        if ((i & 2048) != 0) {
            int i8 = ICustomTabsCallback + 43;
            WakelockPlusApiCodec = i8 % 128;
            int i9 = i8 % 2;
            int i10 = 2 % 2;
            str9 = "";
        } else {
            str9 = str7;
        }
        if ((i & 4096) != 0) {
            int i11 = ICustomTabsCallback + 111;
            WakelockPlusApiCodec = i11 % 128;
            if (i11 % 2 != 0) {
                int i12 = 73 / 0;
            }
            facialBiometricsAnalyticsConfig2 = null;
        } else {
            facialBiometricsAnalyticsConfig2 = facialBiometricsAnalyticsConfig;
        }
        this(str, str2, str3, str10, fingerPrintSessionProvider, bearerProviderSession, otpTokenProvider, listEmptyList, str8, z2, str11, str9, facialBiometricsAnalyticsConfig2, (i & 8192) != 0 ? null : analytics);
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        FacialBiometricsEnvironment facialBiometricsEnvironment = (FacialBiometricsEnvironment) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsCallback;
        int i3 = i2 + 75;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        String str = facialBiometricsEnvironment.ColorUtilsCompanion;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i2 + 5;
        WakelockPlusApiCodec = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        FacialBiometricsEnvironment facialBiometricsEnvironment = (FacialBiometricsEnvironment) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec;
        int i3 = i2 + 91;
        ICustomTabsCallback = i3 % 128;
        int i4 = i3 % 2;
        String str = facialBiometricsEnvironment.WakelockPlusApiCompanion;
        int i5 = i2 + 1;
        ICustomTabsCallback = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        FacialBiometricsEnvironment facialBiometricsEnvironment = (FacialBiometricsEnvironment) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec;
        int i3 = i2 + 5;
        ICustomTabsCallback = i3 % 128;
        int i4 = i3 % 2;
        Analytics analytics = facialBiometricsEnvironment.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (i4 == 0) {
            int i5 = 5 / 0;
        }
        int i6 = i2 + 65;
        ICustomTabsCallback = i6 % 128;
        if (i6 % 2 != 0) {
            return analytics;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        FacialBiometricsEnvironment facialBiometricsEnvironment = (FacialBiometricsEnvironment) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 77;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        facialBiometricsEnvironment.FlutterError = str;
        if (i3 != 0) {
            int i4 = 30 / 0;
        }
        int i5 = WakelockPlusApiCodec + 111;
        ICustomTabsCallback = i5 % 128;
        if (i5 % 2 != 0) {
            return null;
        }
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.IsEnabledMessage;
        String str2 = this.IsEnabledMessageCompanion;
        String str3 = this.ColorUtilsCompanion;
        String str4 = this.FlutterError;
        FingerPrintSessionProvider fingerPrintSessionProvider = this.ColorUtils;
        BearerProviderSession bearerProviderSession = this.WakelockPlusApi;
        OtpTokenProvider otpTokenProvider = this.ToggleMessage;
        List<Interceptor> list = this.Messages_gKt;
        String str5 = this.WakelockPlusApiCompanion;
        boolean z = this.ToggleMessageCompanion;
        String str6 = this.ArtificialStackFrames;
        String str7 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        FacialBiometricsAnalyticsConfig facialBiometricsAnalyticsConfig = this.WakelockPlusApiCodec;
        Analytics analytics = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        StringBuilder sb = new StringBuilder("FacialBiometricsEnvironment(IsEnabledMessage=");
        sb.append(str);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(str2);
        sb.append(", ColorUtilsCompanion=");
        sb.append(str3);
        sb.append(", FlutterError=");
        sb.append(str4);
        sb.append(", ColorUtils=");
        sb.append(fingerPrintSessionProvider);
        sb.append(", WakelockPlusApi=");
        sb.append(bearerProviderSession);
        sb.append(", ToggleMessage=");
        sb.append(otpTokenProvider);
        sb.append(", Messages_gKt=");
        sb.append(list);
        sb.append(", WakelockPlusApiCompanion=");
        sb.append(str5);
        sb.append(", ToggleMessageCompanion=");
        sb.append(z);
        sb.append(", ArtificialStackFrames=");
        sb.append(str6);
        sb.append(", WakelockPlusApiCompanionExternalSyntheticLambda1=");
        sb.append(str7);
        sb.append(", WakelockPlusApiCodec=");
        sb.append(facialBiometricsAnalyticsConfig);
        sb.append(", WakelockPlusApiCompanionExternalSyntheticLambda0=");
        sb.append(analytics);
        sb.append(")");
        String string = sb.toString();
        int i2 = ICustomTabsCallback + 95;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final void IsEnabledMessageCompanion(String str) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 5;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.WakelockPlusApiCompanion = str;
        int i4 = WakelockPlusApiCodec + 77;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void IsEnabledMessage(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 99;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.ArtificialStackFrames = str;
        if (i3 == 0) {
            throw null;
        }
    }

    public final void FlutterError(String str) {
        int iFlutterError = NavigationUseCase$$ExternalSyntheticLambda6.FlutterError();
        int iFlutterError2 = NavigationUseCase$$ExternalSyntheticLambda6.FlutterError();
        IsEnabledMessageCompanion(879553754, iFlutterError, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), new Object[]{this, str}, iFlutterError2, -879553754);
    }

    public final void IsEnabledMessage(boolean z) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 121;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        this.ToggleMessageCompanion = z;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback;
        int i3 = i2 + 51;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        boolean z = this.ToggleMessageCompanion;
        int i4 = i2 + 63;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 37 / 0;
        }
        return z;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int iHashCode = this.IsEnabledMessage.hashCode();
        int iHashCode2 = this.IsEnabledMessageCompanion.hashCode();
        int iHashCode3 = this.ColorUtilsCompanion.hashCode();
        int iHashCode4 = this.FlutterError.hashCode();
        int iHashCode5 = this.ColorUtils.hashCode();
        int iHashCode6 = this.WakelockPlusApi.hashCode();
        int iHashCode7 = this.ToggleMessage.hashCode();
        int iHashCode8 = this.Messages_gKt.hashCode();
        int iHashCode9 = this.WakelockPlusApiCompanion.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.ToggleMessageCompanion);
        int iHashCode10 = this.ArtificialStackFrames.hashCode();
        int iHashCode11 = this.WakelockPlusApiCompanionExternalSyntheticLambda1.hashCode();
        FacialBiometricsAnalyticsConfig facialBiometricsAnalyticsConfig = this.WakelockPlusApiCodec;
        if (facialBiometricsAnalyticsConfig == null) {
            int i3 = ICustomTabsCallback + 37;
            int i4 = i3 % 128;
            WakelockPlusApiCodec = i4;
            int i5 = i3 % 2;
            int i6 = i4 + 117;
            ICustomTabsCallback = i6 % 128;
            int i7 = i6 % 2;
            i = 0;
        } else {
            int iHashCode12 = facialBiometricsAnalyticsConfig.hashCode();
            int i8 = WakelockPlusApiCodec + 57;
            ICustomTabsCallback = i8 % 128;
            int i9 = i8 % 2;
            i = iHashCode12;
        }
        Analytics analytics = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        return (((((((((((((((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + iM) * 31) + iHashCode10) * 31) + iHashCode11) * 31) + i) * 31) + (analytics != null ? analytics.hashCode() : 0);
    }

    public final String WakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback;
        int i3 = i2 + 67;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        String str = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i5 = i2 + 1;
        WakelockPlusApiCodec = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String ArtificialStackFrames() {
        Object[] objArr = {this};
        return (String) IsEnabledMessageCompanion(-1043803930, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), objArr, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), 1043803933);
    }

    public final String WakelockPlusApiCompanionExternalSyntheticLambda0() {
        Object[] objArr = {this};
        return (String) IsEnabledMessageCompanion(-1407220573, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), objArr, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), 1407220575);
    }

    public final String Messages_gKt() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback;
        int i3 = i2 + 111;
        WakelockPlusApiCodec = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.ArtificialStackFrames;
        int i4 = i2 + 89;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final OtpTokenProvider WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback;
        int i3 = i2 + 89;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        OtpTokenProvider otpTokenProvider = this.ToggleMessage;
        int i5 = i2 + 81;
        WakelockPlusApiCodec = i5 % 128;
        int i6 = i5 % 2;
        return otpTokenProvider;
    }

    public final String WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 17;
        int i3 = i2 % 128;
        WakelockPlusApiCodec = i3;
        int i4 = i2 % 2;
        String str = this.FlutterError;
        int i5 = i3 + 119;
        ICustomTabsCallback = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final FingerPrintSessionProvider ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 99;
        int i3 = i2 % 128;
        ICustomTabsCallback = i3;
        int i4 = i2 % 2;
        FingerPrintSessionProvider fingerPrintSessionProvider = this.ColorUtils;
        int i5 = i3 + 71;
        WakelockPlusApiCodec = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 18 / 0;
        }
        return fingerPrintSessionProvider;
    }

    public final List<Interceptor> ToggleMessage() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 25;
        int i3 = i2 % 128;
        WakelockPlusApiCodec = i3;
        int i4 = i2 % 2;
        List<Interceptor> list = this.Messages_gKt;
        int i5 = i3 + 37;
        ICustomTabsCallback = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public final BearerProviderSession FlutterError() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 67;
        int i3 = i2 % 128;
        WakelockPlusApiCodec = i3;
        int i4 = i2 % 2;
        BearerProviderSession bearerProviderSession = this.WakelockPlusApi;
        int i5 = i3 + 19;
        ICustomTabsCallback = i5 % 128;
        int i6 = i5 % 2;
        return bearerProviderSession;
    }

    public final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 83;
        int i3 = i2 % 128;
        ICustomTabsCallback = i3;
        int i4 = i2 % 2;
        String str = this.IsEnabledMessage;
        int i5 = i3 + 91;
        WakelockPlusApiCodec = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 7;
        int i3 = i2 % 128;
        WakelockPlusApiCodec = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.IsEnabledMessageCompanion;
        int i4 = i3 + 65;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final FacialBiometricsAnalyticsConfig IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 119;
        int i3 = i2 % 128;
        ICustomTabsCallback = i3;
        int i4 = i2 % 2;
        FacialBiometricsAnalyticsConfig facialBiometricsAnalyticsConfig = this.WakelockPlusApiCodec;
        int i5 = i3 + 11;
        WakelockPlusApiCodec = i5 % 128;
        if (i5 % 2 == 0) {
            return facialBiometricsAnalyticsConfig;
        }
        throw null;
    }

    public final Analytics ColorUtils() {
        Object[] objArr = {this};
        return (Analytics) IsEnabledMessageCompanion(-1107918597, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), objArr, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), 1107918598);
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 83;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof FacialBiometricsEnvironment)) {
            return false;
        }
        FacialBiometricsEnvironment facialBiometricsEnvironment = (FacialBiometricsEnvironment) p0;
        if (!Intrinsics.areEqual(this.IsEnabledMessage, facialBiometricsEnvironment.IsEnabledMessage)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.IsEnabledMessageCompanion, facialBiometricsEnvironment.IsEnabledMessageCompanion)) {
            int i4 = ICustomTabsCallback + 11;
            WakelockPlusApiCodec = i4 % 128;
            return i4 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.ColorUtilsCompanion, facialBiometricsEnvironment.ColorUtilsCompanion) || !Intrinsics.areEqual(this.FlutterError, facialBiometricsEnvironment.FlutterError)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.ColorUtils, facialBiometricsEnvironment.ColorUtils)) {
            int i5 = WakelockPlusApiCodec + 109;
            ICustomTabsCallback = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.WakelockPlusApi, facialBiometricsEnvironment.WakelockPlusApi) || !Intrinsics.areEqual(this.ToggleMessage, facialBiometricsEnvironment.ToggleMessage) || !Intrinsics.areEqual(this.Messages_gKt, facialBiometricsEnvironment.Messages_gKt) || !Intrinsics.areEqual(this.WakelockPlusApiCompanion, facialBiometricsEnvironment.WakelockPlusApiCompanion)) {
            return false;
        }
        if (this.ToggleMessageCompanion != facialBiometricsEnvironment.ToggleMessageCompanion) {
            int i7 = ICustomTabsCallback + 13;
            WakelockPlusApiCodec = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.ArtificialStackFrames, facialBiometricsEnvironment.ArtificialStackFrames)) {
            int i9 = ICustomTabsCallback + 53;
            WakelockPlusApiCodec = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.WakelockPlusApiCompanionExternalSyntheticLambda1, facialBiometricsEnvironment.WakelockPlusApiCompanionExternalSyntheticLambda1) || !Intrinsics.areEqual(this.WakelockPlusApiCodec, facialBiometricsEnvironment.WakelockPlusApiCodec)) {
            return false;
        }
        if (Intrinsics.areEqual(this.WakelockPlusApiCompanionExternalSyntheticLambda0, facialBiometricsEnvironment.WakelockPlusApiCompanionExternalSyntheticLambda0)) {
            return true;
        }
        int i11 = ICustomTabsCallback + 9;
        WakelockPlusApiCodec = i11 % 128;
        if (i11 % 2 == 0) {
            return false;
        }
        throw null;
    }
}
