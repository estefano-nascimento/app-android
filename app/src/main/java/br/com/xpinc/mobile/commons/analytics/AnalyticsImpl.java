package br.com.xpinc.mobile.commons.analytics;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import br.com.xpinc.mobile.commons.extensions.BundleExtensionsKt;
import com.dynatrace.android.agent.Global;
import com.google.android.recaptcha.internal.zzmp;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\b\t\b\u0016\u0018\u0000 )2\u00020\u0001:\u0002)*B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J0\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\r2\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0002\b\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J2\u0010\u0019\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\r2\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000e0\u0011¢\u0006\u0002\b\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u0015J\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u001cJO\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\r2.\u0010\u0007\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001e0\u001d\"\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001eH\u0016¢\u0006\u0004\b\u0014\u0010 J!\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJW\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0018\u00010!2\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0018\u00010!2\u001e\u0010\u0005\u001a\u001a\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001e\u0018\u00010\u001dH\u0000¢\u0006\u0004\b\u0014\u0010\"J%\u0010\u0017\u001a\u0004\u0018\u00010\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b\u0017\u0010#R\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010$R\u0014\u0010\u001b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010%R\u0014\u0010\u0019\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010&R\u0014\u0010\u000f\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010'R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010("}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/AnalyticsImpl;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "p0", "Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;", "p1", "Lbr/com/xpinc/mobile/commons/analytics/AnalyticsRemoteConfig;", "p2", "Lbr/com/xpinc/mobile/commons/analytics/LogAnalytics;", "p3", "<init>", "(Lcom/google/firebase/analytics/FirebaseAnalytics;Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;Lbr/com/xpinc/mobile/commons/analytics/AnalyticsRemoteConfig;Lbr/com/xpinc/mobile/commons/analytics/LogAnalytics;)V", "Landroid/app/Activity;", "", "", "IsEnabledMessage", "(Landroid/app/Activity;Ljava/lang/String;)V", "Lkotlin/Function1;", "Lbr/com/xpinc/mobile/commons/analytics/AnalyticsImpl$AnalyticsParams;", "Lkotlin/ExtensionFunctionType;", "ColorUtilsCompanion", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Landroid/os/Bundle;", "IsEnabledMessageCompanion", "(Ljava/lang/String;Landroid/os/Bundle;)V", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;)V", "ColorUtils", "(Ljava/lang/String;)V", "", "Lkotlin/Pair;", "", "(Ljava/lang/String;Ljava/lang/String;[Lkotlin/Pair;)V", "", "(Ljava/util/Map;[Lkotlin/Pair;)Ljava/util/Map;", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;", "Lbr/com/xpinc/mobile/commons/analytics/AnalyticsRemoteConfig;", "Lbr/com/xpinc/mobile/commons/analytics/LogAnalytics;", "Ljava/lang/String;", "Companion", "AnalyticsParams"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class AnalyticsImpl implements IAnalytics {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;
    private static int WakelockPlusApi;
    private final SelectedEnvironment ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final LogAnalytics IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private String IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final FirebaseAnalytics ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final AnalyticsRemoteConfig FlutterError;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i;
        int i8 = ~(i7 | i6);
        int i9 = (~(i7 | i3)) | i8;
        int i10 = ~i6;
        int i11 = ~(i10 | i);
        int i12 = i8 | i11 | (~(i10 | i3));
        int i13 = (~((~i3) | i10)) | i8 | i11;
        int i14 = i + i6 + i4 + ((-369695973) * i5) + (1794320298 * i2);
        int i15 = i14 * i14;
        int i16 = ((-1820121865) * i) + 1478230016 + (776760710 * i6) + ((-1698084721) * i9) + ((-1731255050) * i12) + (865627525 * i13) + ((-88866816) * i4) + (217841664 * i5) + ((-410517504) * i2) + ((-175177728) * i15);
        int i17 = ((i * 1872133577) - 2052485254) + (i6 * 1872135674) + (i9 * 2097) + (i12 * (-1398)) + (i13 * 699) + (i4 * 1872134975) + (i5 * (-1328892763)) + (i2 * (-1296121642)) + (i15 * (-1691287552));
        int i18 = i16 + (i17 * i17 * (-1729036288));
        if (i18 == 1) {
            return IsEnabledMessageCompanion(objArr);
        }
        if (i18 != 2) {
            return i18 != 3 ? ColorUtils(objArr) : IsEnabledMessage(objArr);
        }
        String str = (String) objArr[0];
        Function1 function1 = (Function1) objArr[1];
        AnalyticsParams analyticsParams = (AnalyticsParams) objArr[2];
        int i19 = 2 % 2;
        int i20 = ToggleMessage + 81;
        WakelockPlusApi = i20 % 128;
        int i21 = i20 % 2;
        AnalyticsParams analyticsParamsColorUtilsCompanion = ColorUtilsCompanion(str, function1, analyticsParams);
        int i22 = WakelockPlusApi + 119;
        ToggleMessage = i22 % 128;
        int i23 = i22 % 2;
        return analyticsParamsColorUtilsCompanion;
    }

    @Inject
    public AnalyticsImpl(FirebaseAnalytics firebaseAnalytics, SelectedEnvironment selectedEnvironment, AnalyticsRemoteConfig analyticsRemoteConfig, LogAnalytics logAnalytics) {
        Intrinsics.checkNotNullParameter(firebaseAnalytics, "");
        Intrinsics.checkNotNullParameter(selectedEnvironment, "");
        Intrinsics.checkNotNullParameter(analyticsRemoteConfig, "");
        Intrinsics.checkNotNullParameter(logAnalytics, "");
        this.ColorUtilsCompanion = firebaseAnalytics;
        this.ColorUtils = selectedEnvironment;
        this.FlutterError = analyticsRemoteConfig;
        this.IsEnabledMessage = logAnalytics;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/AnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.mobile.commons.analytics.IAnalytics
    public final void IsEnabledMessage(Activity p0, final String p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 45;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p1 != null) {
            this.IsEnabledMessageCompanion = p1;
            this.ColorUtilsCompanion.setCurrentScreen(p0, p1, null);
            ColorUtilsCompanion("Screen_view", new Function1() { // from class: br.com.xpinc.mobile.commons.analytics.AnalyticsImpl$$ExternalSyntheticLambda3
                private static int ColorUtils = 1;
                private static int IsEnabledMessage;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessage + 75;
                    ColorUtils = i5 % 128;
                    int i6 = i5 % 2;
                    AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessageCompanion = AnalyticsImpl.IsEnabledMessageCompanion(p1, (AnalyticsImpl.AnalyticsParams) obj);
                    int i7 = IsEnabledMessage + 1;
                    ColorUtils = i7 % 128;
                    int i8 = i7 % 2;
                    return analyticsParamsIsEnabledMessageCompanion;
                }
            });
            int i4 = ToggleMessage + 47;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    private static final AnalyticsParams ColorUtils(String str, AnalyticsParams analyticsParams) {
        AnalyticsParams analyticsParamsColorUtils;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 27;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(analyticsParams, "");
            analyticsParamsColorUtils = analyticsParams.ColorUtils("Screen_name", str);
            int i3 = 38 / 0;
        } else {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(analyticsParams, "");
            analyticsParamsColorUtils = analyticsParams.ColorUtils("Screen_name", str);
        }
        int i4 = WakelockPlusApi + 41;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsParamsColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final AnalyticsParams ColorUtilsCompanion(String str, Function1 function1, AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 67;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils("Screen_name", str);
        AnalyticsParams analyticsParams2 = (AnalyticsParams) function1.invoke(analyticsParams);
        int i4 = WakelockPlusApi + 125;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return analyticsParams2;
    }

    @Override // br.com.xpinc.mobile.commons.analytics.IAnalytics
    public final void ColorUtilsCompanion(String p0, Function1<? super AnalyticsParams, AnalyticsParams> p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        FirebaseAnalytics firebaseAnalytics = this.ColorUtilsCompanion;
        AnalyticsParams analyticsParams = new AnalyticsParams();
        p1.invoke(analyticsParams);
        Unit unit = Unit.INSTANCE;
        firebaseAnalytics.logEvent(p0, analyticsParams.IsEnabledMessageCompanion());
        AnalyticsParams analyticsParams2 = new AnalyticsParams();
        p1.invoke(analyticsParams2);
        IsEnabledMessageCompanion(p0, analyticsParams2.getBundle());
        int i2 = WakelockPlusApi + 125;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void IsEnabledMessageCompanion(String p0, Bundle p1) {
        int i = 2 % 2;
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder("Event: ");
        sb2.append(p0);
        sb.append(sb2.toString());
        Intrinsics.checkNotNullExpressionValue(sb, "");
        sb.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb, "");
        if (p1 != null) {
            int i2 = ToggleMessage + 7;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            Set<String> setKeySet = p1.keySet();
            if (setKeySet != null) {
                if (!setKeySet.isEmpty()) {
                    sb.append('\n');
                    Intrinsics.checkNotNullExpressionValue(sb, "");
                    sb.append("Params:");
                    Intrinsics.checkNotNullExpressionValue(sb, "");
                    sb.append('\n');
                    Intrinsics.checkNotNullExpressionValue(sb, "");
                }
                int i4 = WakelockPlusApi + 13;
                ToggleMessage = i4 % 128;
                int i5 = i4 % 2;
                for (String str : setKeySet) {
                    Object obj = p1.get(str);
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(str);
                    sb3.append(": ");
                    sb3.append(obj);
                    sb.append(sb3.toString());
                    Intrinsics.checkNotNullExpressionValue(sb, "");
                    sb.append('\n');
                    Intrinsics.checkNotNullExpressionValue(sb, "");
                }
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        FlutterError(StringsKt.trim((CharSequence) string).toString());
    }

    @Override // br.com.xpinc.mobile.commons.analytics.IAnalytics
    public final void FlutterError(String p0, Function1<? super Bundle, Unit> p1) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 85;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p1, "");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p1, "");
        if (p0 == null) {
            p0 = this.IsEnabledMessageCompanion;
            int i3 = ToggleMessage + 55;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
        }
        if (p0 != null) {
            Bundle bundle = new Bundle();
            p1.invoke(bundle);
            this.ColorUtilsCompanion.logEvent(p0, bundle);
            IsEnabledMessageCompanion(p0, bundle);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\u0007J\u001d\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u000bJ\u000f\u0010\u0006\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\r8\u0007¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000f"}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/AnalyticsImpl$AnalyticsParams;", "Landroid/os/Parcelable;", "<init>", "()V", "", "p0", "ColorUtils", "(Ljava/lang/String;)Lbr/com/xpinc/mobile/commons/analytics/AnalyticsImpl$AnalyticsParams;", "FlutterError", "IsEnabledMessage", "p1", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/mobile/commons/analytics/AnalyticsImpl$AnalyticsParams;", "", "Landroid/os/Bundle;", "IsEnabledMessageCompanion", "()Landroid/os/Bundle;", "", "describeContents", "()I", "Landroid/os/Parcel;", "writeToParcel", "(Landroid/os/Parcel;I)V", "bundle", "Landroid/os/Bundle;", "getBundle"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class AnalyticsParams implements Parcelable {
        public static final Parcelable.Creator<AnalyticsParams> CREATOR = new Creator();
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final Bundle bundle = new Bundle();

        public final AnalyticsParams ColorUtils(String p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 9;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            Bundle bundle = this.bundle;
            if (bundle != null) {
                int i5 = i3 + 7;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                bundle.putString("Category", p0);
            }
            return this;
        }

        public final AnalyticsParams FlutterError(String p0) {
            Bundle bundle;
            int i = 2 % 2;
            if (p0 != null && (bundle = this.bundle) != null) {
                int i2 = FlutterError + 55;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                bundle.putString("Action", p0);
                if (i3 == 0) {
                    int i4 = 82 / 0;
                }
            }
            int i5 = ColorUtilsCompanion + 5;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return this;
            }
            throw null;
        }

        public final AnalyticsParams IsEnabledMessage(String p0) {
            int i = 2 % 2;
            if (p0 != null) {
                int i2 = ColorUtilsCompanion + 47;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    throw null;
                }
                Bundle bundle = this.bundle;
                if (bundle != null) {
                    bundle.putString("Label", p0);
                    int i3 = FlutterError + 121;
                    ColorUtilsCompanion = i3 % 128;
                    if (i3 % 2 == 0) {
                        int i4 = 2 % 5;
                    }
                }
            }
            return this;
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x0029 A[PHI: r1
          0x0029: PHI (r1v5 android.os.Bundle) = (r1v4 android.os.Bundle), (r1v6 android.os.Bundle) binds: [B:23:0x0027, B:20:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final br.com.xpinc.mobile.commons.analytics.AnalyticsImpl.AnalyticsParams ColorUtils(java.lang.String r4, java.lang.String r5) {
            /*
                r3 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.mobile.commons.analytics.AnalyticsImpl.AnalyticsParams.FlutterError
                int r1 = r1 + 67
                int r2 = r1 % 128
                br.com.xpinc.mobile.commons.analytics.AnalyticsImpl.AnalyticsParams.ColorUtilsCompanion = r2
                int r1 = r1 % r0
                java.lang.String r2 = ""
                if (r1 != 0) goto L1f
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
                android.os.Bundle r1 = r3.bundle
                r2 = 60
                int r2 = r2 / 0
                if (r1 == 0) goto L2c
                goto L29
            L1f:
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
                android.os.Bundle r1 = r3.bundle
                if (r1 == 0) goto L2c
            L29:
                r1.putString(r4, r5)
            L2c:
                int r4 = br.com.xpinc.mobile.commons.analytics.AnalyticsImpl.AnalyticsParams.ColorUtilsCompanion
                int r4 = r4 + 97
                int r5 = r4 % 128
                br.com.xpinc.mobile.commons.analytics.AnalyticsImpl.AnalyticsParams.FlutterError = r5
                int r4 = r4 % r0
                if (r4 != 0) goto L38
                return r3
            L38:
                r4 = 0
                r4.hashCode()
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.analytics.AnalyticsImpl.AnalyticsParams.ColorUtils(java.lang.String, java.lang.String):br.com.xpinc.mobile.commons.analytics.AnalyticsImpl$AnalyticsParams");
        }

        private final void ColorUtils() {
            String string;
            String string2;
            Bundle bundle;
            String string3;
            int i = 2 % 2;
            Bundle bundle2 = this.bundle;
            if (bundle2 != null) {
                int i2 = ColorUtilsCompanion + 39;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                string = bundle2.getString("Category");
            } else {
                string = null;
            }
            String str = string;
            String string4 = "";
            if (str != null) {
                if (str.length() == 0) {
                    int i4 = ColorUtilsCompanion + 83;
                    FlutterError = i4 % 128;
                    int i5 = i4 % 2;
                } else {
                    Bundle bundle3 = this.bundle;
                    if (bundle3 != null) {
                        string3 = bundle3.getString("Category");
                    } else {
                        int i6 = ColorUtilsCompanion + 39;
                        FlutterError = i6 % 128;
                        int i7 = i6 % 2;
                        string3 = null;
                    }
                    StringBuilder sb = new StringBuilder("");
                    sb.append(string3);
                    string4 = sb.toString();
                }
            }
            Bundle bundle4 = this.bundle;
            String string5 = bundle4 != null ? bundle4.getString("Action") : null;
            if (string5 != null && string5.length() != 0) {
                Bundle bundle5 = this.bundle;
                String string6 = bundle5 != null ? bundle5.getString("Action") : null;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(string4);
                sb2.append(Global.UNDERSCORE);
                sb2.append(string6);
                string4 = sb2.toString();
            }
            Bundle bundle6 = this.bundle;
            if (bundle6 != null) {
                string2 = bundle6.getString("Label");
            } else {
                int i8 = FlutterError + 45;
                ColorUtilsCompanion = i8 % 128;
                int i9 = i8 % 2;
                string2 = null;
            }
            String str2 = string2;
            if (str2 != null) {
                if (str2.length() == 0) {
                    int i10 = FlutterError + 103;
                    ColorUtilsCompanion = i10 % 128;
                    int i11 = i10 % 2;
                } else {
                    Bundle bundle7 = this.bundle;
                    String string7 = bundle7 != null ? bundle7.getString("Label") : null;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(string4);
                    sb3.append(Global.UNDERSCORE);
                    sb3.append(string7);
                    string4 = sb3.toString();
                }
            }
            if (string4.length() == 0 || (bundle = this.bundle) == null) {
                return;
            }
            bundle.putString("pagename", string4);
        }

        public final Bundle IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = FlutterError + 59;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            ColorUtils();
            Bundle bundle = this.bundle;
            int i4 = FlutterError + 111;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return bundle;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        /* JADX INFO: loaded from: classes3.dex */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<AnalyticsParams> {
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ AnalyticsParams[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 61;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    IsEnabledMessage(i);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                AnalyticsParams[] analyticsParamsArrIsEnabledMessage = IsEnabledMessage(i);
                int i4 = ColorUtils + 45;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return analyticsParamsArrIsEnabledMessage;
            }

            private static AnalyticsParams[] IsEnabledMessage(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 121;
                FlutterError = i3 % 128;
                AnalyticsParams[] analyticsParamsArr = new AnalyticsParams[i];
                if (i3 % 2 == 0) {
                    return analyticsParamsArr;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ AnalyticsParams createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = FlutterError + 77;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                AnalyticsParams analyticsParamsFlutterError = FlutterError(parcel);
                int i4 = ColorUtils + 57;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    return analyticsParamsFlutterError;
                }
                throw null;
            }

            private static AnalyticsParams FlutterError(Parcel parcel) {
                int i = 2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                AnalyticsParams analyticsParams = new AnalyticsParams();
                int i2 = ColorUtils + 61;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                return analyticsParams;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel p0, int p1) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 25;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            p0.writeInt(1);
            int i4 = ColorUtilsCompanion + 123;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final Bundle getBundle() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 87;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            Bundle bundle = this.bundle;
            int i5 = i3 + 43;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return bundle;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = FlutterError + 61;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return 0;
        }

        static {
            int i = ColorUtils + 97;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Override // br.com.xpinc.mobile.commons.analytics.IAnalytics
    public final void IsEnabledMessage(String p0, String p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 121;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        this.ColorUtilsCompanion.setUserProperty(p0, p1);
        int i4 = WakelockPlusApi + 113;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        final String str;
        final String str2;
        AnalyticsImpl analyticsImpl = (AnalyticsImpl) objArr[0];
        String str3 = (String) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str3, "");
        Uri uri = Uri.parse(str3);
        final String queryParameter = uri.getQueryParameter("utm_source");
        final String queryParameter2 = uri.getQueryParameter("utm_medium");
        final String queryParameter3 = uri.getQueryParameter("utm_campaign");
        String queryParameter4 = uri.getQueryParameter("utm_term");
        if (queryParameter4 == null) {
            int i2 = ToggleMessage + 121;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            str = "";
        } else {
            str = queryParameter4;
        }
        String queryParameter5 = uri.getQueryParameter("utm_content");
        if (queryParameter5 == null) {
            int i4 = ToggleMessage + 105;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            str2 = "";
        } else {
            str2 = queryParameter5;
        }
        analyticsImpl.FlutterError(FirebaseAnalytics.Event.CAMPAIGN_DETAILS, new Function1() { // from class: br.com.xpinc.mobile.commons.analytics.AnalyticsImpl$$ExternalSyntheticLambda4
            private static int WakelockPlusApi = 1;
            private static int WakelockPlusApiCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = WakelockPlusApi + 119;
                WakelockPlusApiCompanion = i7 % 128;
                int i8 = i7 % 2;
                Unit unit = (Unit) AnalyticsImpl.IsEnabledMessageCompanion(960556674, zzmp.IsEnabledMessage(), zzmp.IsEnabledMessage(), zzmp.IsEnabledMessage(), zzmp.IsEnabledMessage(), new Object[]{queryParameter, queryParameter2, queryParameter3, str, str2, (Bundle) obj}, -960556674);
                int i9 = WakelockPlusApi + 11;
                WakelockPlusApiCompanion = i9 % 128;
                int i10 = i9 % 2;
                return unit;
            }
        });
        return null;
    }

    private static final Unit IsEnabledMessage(String str, String str2, String str3, String str4, String str5, Bundle bundle) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 45;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("source", str);
        bundle.putString("medium", str2);
        bundle.putString("campaign", str3);
        bundle.putString(FirebaseAnalytics.Param.TERM, str4);
        bundle.putString("content", str5);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApi + 55;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 97 / 0;
        }
        return unit;
    }

    private final void FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 99;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessage.IsEnabledMessage("*** Analytics Deprecated ***", p0);
            this.ColorUtils.IsEnabledMessageCompanion().WakelockPlusApiCompanion();
        } else {
            this.IsEnabledMessage.IsEnabledMessage("*** Analytics Deprecated ***", p0);
            this.ColorUtils.IsEnabledMessageCompanion().WakelockPlusApiCompanion();
            throw null;
        }
    }

    @Override // br.com.xpinc.mobile.commons.analytics.IAnalytics
    public final void ColorUtilsCompanion(String p0, String p1, final Pair<String, ? extends Object>... p2) {
        final AnalyticsItemModel analyticsItemModel;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 17;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            this.FlutterError.ColorUtilsCompanion(p0);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        AnalyticsDataModel analyticsDataModelColorUtilsCompanion = this.FlutterError.ColorUtilsCompanion(p0);
        if (analyticsDataModelColorUtilsCompanion != null) {
            int i3 = ToggleMessage + 125;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
            Map<String, AnalyticsItemModel> items = analyticsDataModelColorUtilsCompanion.getItems();
            if (items == null || (analyticsItemModel = items.get(p1)) == null) {
                return;
            }
            FlutterError(analyticsItemModel.getEventName(), new Function1() { // from class: br.com.xpinc.mobile.commons.analytics.AnalyticsImpl$$ExternalSyntheticLambda2
                private static int ColorUtils = 1;
                private static int IsEnabledMessageCompanion;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    int i5 = 2 % 2;
                    int i6 = ColorUtils + 29;
                    IsEnabledMessageCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    Unit unitIsEnabledMessage = AnalyticsImpl.IsEnabledMessage(this.ColorUtilsCompanion, analyticsItemModel, p2, (Bundle) obj2);
                    int i8 = ColorUtils + 91;
                    IsEnabledMessageCompanion = i8 % 128;
                    if (i8 % 2 != 0) {
                        int i9 = 62 / 0;
                    }
                    return unitIsEnabledMessage;
                }
            });
        }
    }

    private static final Unit IsEnabledMessageCompanion(AnalyticsImpl analyticsImpl, AnalyticsItemModel analyticsItemModel, Pair[] pairArr, Bundle bundle) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 75;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(analyticsImpl, "");
        Intrinsics.checkNotNullParameter(analyticsItemModel, "");
        Intrinsics.checkNotNullParameter(pairArr, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        Map<String, Object> mapColorUtilsCompanion = ColorUtilsCompanion((Map<String, ? extends Object>) analyticsItemModel.getParameters(), (Pair<String, ? extends Object>[]) pairArr);
        if (mapColorUtilsCompanion != null) {
            BundleExtensionsKt.IsEnabledMessage(bundle, mapColorUtilsCompanion);
        }
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessage + 33;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    @Override // br.com.xpinc.mobile.commons.analytics.IAnalytics
    public final void FlutterError(String p0, String p1) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 37;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        final AnalyticsDataModel analyticsDataModelColorUtilsCompanion = this.FlutterError.ColorUtilsCompanion(p0);
        if (analyticsDataModelColorUtilsCompanion != null) {
            final String str = null;
            FlutterError("Screen_view", new Function1() { // from class: br.com.xpinc.mobile.commons.analytics.AnalyticsImpl$$ExternalSyntheticLambda1
                private static int FlutterError = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessageCompanion + 13;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                    Unit unit = (Unit) AnalyticsImpl.IsEnabledMessageCompanion(1365350836, zzmp.IsEnabledMessage(), zzmp.IsEnabledMessage(), zzmp.IsEnabledMessage(), zzmp.IsEnabledMessage(), new Object[]{this.IsEnabledMessage, analyticsDataModelColorUtilsCompanion, str, (Bundle) obj}, -1365350835);
                    int i7 = IsEnabledMessageCompanion + 121;
                    FlutterError = i7 % 128;
                    if (i7 % 2 == 0) {
                        return unit;
                    }
                    throw null;
                }
            });
        }
        int i4 = WakelockPlusApi + 109;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ColorUtilsCompanion(AnalyticsImpl analyticsImpl, AnalyticsDataModel analyticsDataModel, String str, Bundle bundle) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 43;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(analyticsImpl, "");
        Intrinsics.checkNotNullParameter(analyticsDataModel, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        bundle.putString("Screen_name", IsEnabledMessageCompanion(analyticsDataModel.getScreenView(), str));
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApi + 81;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x001b, code lost:
    
        if (r11 == null) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x001e, code lost:
    
        if (r11 == null) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0020, code lost:
    
        return r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0021, code lost:
    
        r2 = new java.util.LinkedHashMap();
        r10 = r10.entrySet().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0034, code lost:
    
        if (r10.hasNext() == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0036, code lost:
    
        r4 = r10.next();
        r5 = r11.length;
        r6 = br.com.xpinc.mobile.commons.analytics.AnalyticsImpl.ToggleMessage + 125;
        br.com.xpinc.mobile.commons.analytics.AnalyticsImpl.WakelockPlusApi = r6 % 128;
        r6 = r6 % 2;
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0047, code lost:
    
        if (r6 >= r5) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0049, code lost:
    
        r7 = br.com.xpinc.mobile.commons.analytics.AnalyticsImpl.ToggleMessage + 87;
        br.com.xpinc.mobile.commons.analytics.AnalyticsImpl.WakelockPlusApi = r7 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0052, code lost:
    
        if ((r7 % 2) == 0) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0054, code lost:
    
        r7 = r11[r6];
        r9 = 27 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0066, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r7.getFirst(), r4.getKey()) == true) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0069, code lost:
    
        r7 = r11[r6];
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0077, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r7.getFirst(), r4.getKey()) != false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0079, code lost:
    
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x007c, code lost:
    
        r7 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x007d, code lost:
    
        if (r7 == null) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x007f, code lost:
    
        r2.put(java.lang.String.valueOf(r4.getValue()), r7.getSecond());
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x008f, code lost:
    
        r2.put(r4.getKey(), r4.getValue());
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x009b, code lost:
    
        return r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.util.Map<java.lang.String, java.lang.Object> ColorUtilsCompanion(java.util.Map<java.lang.String, ? extends java.lang.Object> r10, kotlin.Pair<java.lang.String, ? extends java.lang.Object>[] r11) {
        /*
            r0 = 2
            int r1 = r0 % r0
            r1 = 0
            if (r10 == 0) goto L9c
            boolean r2 = r10.isEmpty()
            if (r2 != 0) goto L9c
            int r2 = br.com.xpinc.mobile.commons.analytics.AnalyticsImpl.WakelockPlusApi
            int r2 = r2 + 83
            int r3 = r2 % 128
            br.com.xpinc.mobile.commons.analytics.AnalyticsImpl.ToggleMessage = r3
            int r2 = r2 % r0
            r3 = 0
            if (r2 != 0) goto L1e
            r2 = 40
            int r2 = r2 / r3
            if (r11 != 0) goto L21
            goto L20
        L1e:
            if (r11 != 0) goto L21
        L20:
            return r10
        L21:
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            java.util.Map r2 = (java.util.Map) r2
            java.util.Set r10 = r10.entrySet()
            java.util.Iterator r10 = r10.iterator()
        L30:
            boolean r4 = r10.hasNext()
            if (r4 == 0) goto L9b
            java.lang.Object r4 = r10.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            int r5 = r11.length
            int r6 = br.com.xpinc.mobile.commons.analytics.AnalyticsImpl.ToggleMessage
            int r6 = r6 + 125
            int r7 = r6 % 128
            br.com.xpinc.mobile.commons.analytics.AnalyticsImpl.WakelockPlusApi = r7
            int r6 = r6 % r0
            r6 = r3
        L47:
            if (r6 >= r5) goto L7c
            int r7 = br.com.xpinc.mobile.commons.analytics.AnalyticsImpl.ToggleMessage
            int r7 = r7 + 87
            int r8 = r7 % 128
            br.com.xpinc.mobile.commons.analytics.AnalyticsImpl.WakelockPlusApi = r8
            int r7 = r7 % r0
            if (r7 == 0) goto L69
            r7 = r11[r6]
            java.lang.Object r8 = r7.getFirst()
            java.lang.Object r9 = r4.getKey()
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r9)
            r9 = 27
            int r9 = r9 / r3
            r9 = 1
            if (r8 == r9) goto L7d
            goto L79
        L69:
            r7 = r11[r6]
            java.lang.Object r8 = r7.getFirst()
            java.lang.Object r9 = r4.getKey()
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r9)
            if (r8 != 0) goto L7d
        L79:
            int r6 = r6 + 1
            goto L47
        L7c:
            r7 = r1
        L7d:
            if (r7 == 0) goto L8f
            java.lang.Object r4 = r4.getValue()
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.Object r5 = r7.getSecond()
            r2.put(r4, r5)
            goto L30
        L8f:
            java.lang.Object r5 = r4.getKey()
            java.lang.Object r4 = r4.getValue()
            r2.put(r5, r4)
            goto L30
        L9b:
            return r2
        L9c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.analytics.AnalyticsImpl.ColorUtilsCompanion(java.util.Map, kotlin.Pair[]):java.util.Map");
    }

    private static String IsEnabledMessageCompanion(String p0, String p1) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 51;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        String str = p1;
        if (str == null) {
            return p0;
        }
        if (StringsKt.isBlank(str)) {
            int i4 = ToggleMessage + 121;
            WakelockPlusApi = i4 % 128;
            if (i4 % 2 == 0) {
                return p0;
            }
            int i5 = 8 / 0;
            return p0;
        }
        if (p0 == null) {
            int i6 = ToggleMessage + 75;
            WakelockPlusApi = i6 % 128;
            if (i6 % 2 != 0) {
                throw null;
            }
            p0 = "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(p0);
        sb.append(" ");
        sb.append(p1);
        String string = sb.toString();
        int i7 = ToggleMessage + 99;
        WakelockPlusApi = i7 % 128;
        int i8 = i7 % 2;
        return string;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        AnalyticsImpl analyticsImpl = (AnalyticsImpl) objArr[0];
        AnalyticsDataModel analyticsDataModel = (AnalyticsDataModel) objArr[1];
        String str = (String) objArr[2];
        Bundle bundle = (Bundle) objArr[3];
        int i = 2 % 2;
        int i2 = ToggleMessage + 79;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(analyticsImpl, analyticsDataModel, str, bundle);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(analyticsImpl, analyticsDataModel, str, bundle);
        int i3 = ToggleMessage + 95;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 10 / 0;
        }
        return unitColorUtilsCompanion;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        String str = (String) objArr[0];
        String str2 = (String) objArr[1];
        String str3 = (String) objArr[2];
        String str4 = (String) objArr[3];
        String str5 = (String) objArr[4];
        Bundle bundle = (Bundle) objArr[5];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 33;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(str, str2, str3, str4, str5, bundle);
        int i4 = WakelockPlusApi + 1;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    @Override // br.com.xpinc.mobile.commons.analytics.IAnalytics
    public final void ColorUtils(String p0) {
        IsEnabledMessageCompanion(-1217246705, zzmp.IsEnabledMessage(), zzmp.IsEnabledMessage(), zzmp.IsEnabledMessage(), zzmp.IsEnabledMessage(), new Object[]{this, p0}, 1217246708);
    }

    static {
        Object obj = null;
        int i = Messages_gKt + 97;
        ToggleMessageCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AnalyticsParams IsEnabledMessageCompanion(String str, AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 125;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsParams analyticsParamsColorUtils = ColorUtils(str, analyticsParams);
        int i4 = WakelockPlusApi + 9;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return analyticsParamsColorUtils;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(String str, String str2, String str3, String str4, String str5, Bundle bundle) {
        return (Unit) IsEnabledMessageCompanion(960556674, zzmp.IsEnabledMessage(), zzmp.IsEnabledMessage(), zzmp.IsEnabledMessage(), zzmp.IsEnabledMessage(), new Object[]{str, str2, str3, str4, str5, bundle}, -960556674);
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(AnalyticsImpl analyticsImpl, AnalyticsDataModel analyticsDataModel, String str, Bundle bundle) {
        return (Unit) IsEnabledMessageCompanion(1365350836, zzmp.IsEnabledMessage(), zzmp.IsEnabledMessage(), zzmp.IsEnabledMessage(), zzmp.IsEnabledMessage(), new Object[]{analyticsImpl, analyticsDataModel, str, bundle}, -1365350835);
    }

    public static /* synthetic */ AnalyticsParams FlutterError(String str, Function1 function1, AnalyticsParams analyticsParams) {
        return (AnalyticsParams) IsEnabledMessageCompanion(-800817889, zzmp.IsEnabledMessage(), zzmp.IsEnabledMessage(), zzmp.IsEnabledMessage(), zzmp.IsEnabledMessage(), new Object[]{str, function1, analyticsParams}, 800817891);
    }

    public static /* synthetic */ Unit IsEnabledMessage(AnalyticsImpl analyticsImpl, AnalyticsItemModel analyticsItemModel, Pair[] pairArr, Bundle bundle) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 27;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(analyticsImpl, analyticsItemModel, pairArr, bundle);
        int i4 = ToggleMessage + 125;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }
}
