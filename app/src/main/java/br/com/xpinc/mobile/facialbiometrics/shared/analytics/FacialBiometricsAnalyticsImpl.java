package br.com.xpinc.mobile.facialbiometrics.shared.analytics;

import br.com.xpinc.login.tokenlegacy.storage.di.LocalStorageInjector;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ErrorAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ScreenViewAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.SelectContentAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsAnalyticsConfig;
import com.dynatrace.android.agent.Global;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0002\u0010\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ3\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\n2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u001b\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u0013J\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0013R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0011\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017R\"\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0017R\u0016\u0010\u0016\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/shared/analytics/FacialBiometricsAnalyticsImpl;", "Lbr/com/xpinc/mobile/facialbiometrics/shared/analytics/FacialBiometricsAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p0", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsAnalyticsConfig;", "p1", "", "p2", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsAnalyticsConfig;Ljava/lang/Boolean;)V", "", "", "", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "IsEnabledMessageCompanion", "(Ljava/lang/String;Ljava/lang/String;)V", "FlutterError", "()Ljava/util/Map;", "(Ljava/lang/String;)Ljava/lang/String;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "Messages_gKt", "Ljava/lang/String;", "ColorUtilsCompanion", "Ljava/util/Map;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FacialBiometricsAnalyticsImpl implements FacialBiometricsAnalytics {
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;
    private String ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Map<String, String> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private String Messages_gKt;
    private final Analytics IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private String ColorUtilsCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private String FlutterError;

    public static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~i3;
        int i9 = ~(i7 | i8 | i4);
        int i10 = ~i4;
        int i11 = i9 | (~(i7 | i10 | i3));
        int i12 = (~(i4 | i8)) | i7 | (~(i10 | i3));
        int i13 = i5 + i3 + i + (1112421973 * i6) + ((-1897213938) * i2);
        int i14 = i13 * i13;
        int i15 = ((1216318437 * i5) - 781189120) + ((-1395624931) * i3) + (i11 * (-1305971684)) + ((-1305971684) * i8) + (1305971684 * i12) + ((-89653248) * i) + ((-1446510592) * i6) + (892338176 * i2) + ((-1657864192) * i14);
        int i16 = (i5 * 2010092721) + 1217064380 + (i3 * 2010090761) + (i11 * (-980)) + (i8 * (-980)) + (i12 * 980) + (i * 2010091741) + (i6 * (-1378896031)) + (i2 * 856652822) + (i14 * 563281920);
        return i15 + ((i16 * i16) * (-1077346304)) != 1 ? ColorUtils(objArr) : FlutterError(objArr);
    }

    public FacialBiometricsAnalyticsImpl(Analytics analytics, FacialBiometricsAnalyticsConfig facialBiometricsAnalyticsConfig, Boolean bool) {
        String str;
        this.IsEnabledMessage = analytics;
        this.FlutterError = "perfil - configuracao - seguranca";
        this.ColorUtilsCompanion = "perfil-configuracao-seguranca";
        this.IsEnabledMessageCompanion = MapsKt.emptyMap();
        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
            int i = WakelockPlusApiCompanion + 23;
            WakelockPlusApi = i % 128;
            if (i % 2 != 0) {
                int i2 = 3 % 3;
            } else {
                int i3 = 2 % 2;
            }
            str = "nl";
        } else {
            int i4 = WakelockPlusApiCompanion + 109;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            str = "lg";
        }
        this.ColorUtils = str;
        this.Messages_gKt = "xp";
        if (facialBiometricsAnalyticsConfig != null) {
            if (!facialBiometricsAnalyticsConfig.FlutterError().isEmpty()) {
                this.FlutterError = CollectionsKt.joinToString$default(facialBiometricsAnalyticsConfig.FlutterError(), " - ", null, null, 0, null, null, 62, null);
                this.ColorUtilsCompanion = CollectionsKt.joinToString$default(facialBiometricsAnalyticsConfig.FlutterError(), Global.HYPHEN, null, null, 0, null, null, 62, null);
            }
            String strColorUtilsCompanion = facialBiometricsAnalyticsConfig.ColorUtilsCompanion();
            if (strColorUtilsCompanion != null) {
                this.Messages_gKt = strColorUtilsCompanion;
            }
            this.IsEnabledMessageCompanion = facialBiometricsAnalyticsConfig.IsEnabledMessageCompanion();
        }
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.shared.analytics.FacialBiometricsAnalytics
    public final void ColorUtils(final String p0, final String p1, final Map<String, String> p2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 71;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        final Map<String, String> mapFlutterError = FlutterError();
        Analytics analytics = this.IsEnabledMessage;
        if (analytics != null) {
            analytics.WakelockPlusApiCompanionExternalSyntheticLambda1(new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.shared.analytics.FacialBiometricsAnalyticsImpl$$ExternalSyntheticLambda2
                private static int ToggleMessage = 0;
                private static int WakelockPlusApi = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = ToggleMessage + 101;
                    WakelockPlusApi = i5 % 128;
                    if (i5 % 2 != 0) {
                        return FacialBiometricsAnalyticsImpl.FlutterError(p0, this, p1, mapFlutterError, p2, (ScreenViewAnalyticsEventBuilder) obj);
                    }
                    FacialBiometricsAnalyticsImpl.FlutterError(p0, this, p1, mapFlutterError, p2, (ScreenViewAnalyticsEventBuilder) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            });
            int i4 = WakelockPlusApi + 49;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    private static final AnalyticsEventBuilder IsEnabledMessageCompanion(String str, FacialBiometricsAnalyticsImpl facialBiometricsAnalyticsImpl, String str2, Map map, Map map2, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(facialBiometricsAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(map, "");
        Intrinsics.checkNotNullParameter(map2, "");
        Intrinsics.checkNotNullParameter(screenViewAnalyticsEventBuilder, "");
        screenViewAnalyticsEventBuilder.FlutterError(str);
        screenViewAnalyticsEventBuilder.IsEnabledMessage(facialBiometricsAnalyticsImpl.FlutterError(str2));
        Set<Map.Entry> setEntrySet = map.entrySet();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10));
        for (Map.Entry entry : setEntrySet) {
            arrayList.add(screenViewAnalyticsEventBuilder.IsEnabledMessageCompanion((String) entry.getKey(), (String) entry.getValue()));
            int i2 = WakelockPlusApiCompanion + 37;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
        }
        Set<Map.Entry<String, String>> setEntrySet2 = facialBiometricsAnalyticsImpl.IsEnabledMessageCompanion.entrySet();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(setEntrySet2, 10));
        Iterator<T> it = setEntrySet2.iterator();
        while (it.hasNext()) {
            int i4 = WakelockPlusApiCompanion + 1;
            WakelockPlusApi = i4 % 128;
            if (i4 % 2 != 0) {
                Map.Entry entry2 = (Map.Entry) it.next();
                arrayList2.add(screenViewAnalyticsEventBuilder.IsEnabledMessageCompanion((String) entry2.getKey(), (String) entry2.getValue()));
                int i5 = 46 / 0;
            } else {
                Map.Entry entry3 = (Map.Entry) it.next();
                arrayList2.add(screenViewAnalyticsEventBuilder.IsEnabledMessageCompanion((String) entry3.getKey(), (String) entry3.getValue()));
            }
        }
        Set<Map.Entry> setEntrySet3 = map2.entrySet();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(setEntrySet3, 10));
        for (Map.Entry entry4 : setEntrySet3) {
            arrayList3.add(screenViewAnalyticsEventBuilder.IsEnabledMessageCompanion((String) entry4.getKey(), (String) entry4.getValue()));
        }
        return screenViewAnalyticsEventBuilder.WakelockPlusApi("v2");
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.shared.analytics.FacialBiometricsAnalytics
    public final void IsEnabledMessageCompanion(final String p0, final String p1) {
        Analytics analytics;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 55;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            analytics = this.IsEnabledMessage;
            int i3 = 35 / 0;
            if (analytics == null) {
                return;
            }
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            analytics = this.IsEnabledMessage;
            if (analytics == null) {
                return;
            }
        }
        analytics.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.shared.analytics.FacialBiometricsAnalyticsImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = FlutterError + 33;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                AnalyticsEventBuilder analyticsEventBuilderColorUtils = FacialBiometricsAnalyticsImpl.ColorUtils(p0, p1, (ErrorAnalyticsEventBuilder) obj);
                int i7 = ColorUtilsCompanion + 61;
                FlutterError = i7 % 128;
                if (i7 % 2 != 0) {
                    return analyticsEventBuilderColorUtils;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i4 = WakelockPlusApiCompanion + 27;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final AnalyticsEventBuilder IsEnabledMessageCompanion(String str, String str2, ErrorAnalyticsEventBuilder errorAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 71;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(errorAnalyticsEventBuilder, "");
        errorAnalyticsEventBuilder.ColorUtils(str);
        errorAnalyticsEventBuilder.FlutterError(str2);
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = errorAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i4 = WakelockPlusApiCompanion + 5;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderWakelockPlusApi;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        final FacialBiometricsAnalyticsImpl facialBiometricsAnalyticsImpl = (FacialBiometricsAnalyticsImpl) objArr[0];
        final String str = (String) objArr[1];
        final String str2 = (String) objArr[2];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 83;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Analytics analytics = facialBiometricsAnalyticsImpl.IsEnabledMessage;
        if (analytics != null) {
            analytics.ToggleMessage(new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.shared.analytics.FacialBiometricsAnalyticsImpl$$ExternalSyntheticLambda1
                private static int IsEnabledMessage = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessage + 17;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    AnalyticsEventBuilder analyticsEventBuilder = (AnalyticsEventBuilder) FacialBiometricsAnalyticsImpl.ColorUtilsCompanion(new Object[]{this.FlutterError, str, str2, (SelectContentAnalyticsEventBuilder) obj}, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion(), -636356529, LocalStorageInjector.ColorUtilsCompanion(), 636356530, LocalStorageInjector.ColorUtilsCompanion());
                    int i7 = IsEnabledMessageCompanion + 15;
                    IsEnabledMessage = i7 % 128;
                    int i8 = i7 % 2;
                    return analyticsEventBuilder;
                }
            });
        }
        int i4 = WakelockPlusApiCompanion + 87;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static final AnalyticsEventBuilder ColorUtilsCompanion(FacialBiometricsAnalyticsImpl facialBiometricsAnalyticsImpl, String str, String str2, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 69;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(facialBiometricsAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
        selectContentAnalyticsEventBuilder.ColorUtilsCompanion("button");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion(facialBiometricsAnalyticsImpl.ColorUtils(str));
        selectContentAnalyticsEventBuilder.IsEnabledMessage(str2);
        AnalyticsEventBuilder analyticsEventBuilderWakelockPlusApi = selectContentAnalyticsEventBuilder.WakelockPlusApi("v2");
        int i4 = WakelockPlusApi + 13;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsEventBuilderWakelockPlusApi;
        }
        throw null;
    }

    private final Map<String, String> FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 47;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return MapsKt.mapOf(TuplesKt.to("tipo_fluxo_cliente", "PF"), TuplesKt.to("dominio", this.Messages_gKt), TuplesKt.to("bu_plataforma", "Plataforma Prevenção a Fraudes"));
        }
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("tipo_fluxo_cliente", "PF");
        pairArr[1] = TuplesKt.to("dominio", this.Messages_gKt);
        pairArr[4] = TuplesKt.to("bu_plataforma", "Plataforma Prevenção a Fraudes");
        return MapsKt.mapOf(pairArr);
    }

    private final String ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 109;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessage = IsEnabledMessage(StringsKt.replace$default(p0, "[path]", this.ColorUtilsCompanion, false, 4, (Object) null));
        int i4 = WakelockPlusApi + 83;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return strIsEnabledMessage;
        }
        throw null;
    }

    private final String FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 91;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessage = IsEnabledMessage(StringsKt.replace$default(p0, "[path]", this.FlutterError, false, 4, (Object) null));
        int i4 = WakelockPlusApi + 15;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return strIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final String IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 119;
        WakelockPlusApi = i2 % 128;
        return i2 % 2 != 0 ? StringsKt.replace$default(StringsKt.replace$default(p0, "[is_logged]", this.ColorUtils, true, 4, (Object) null), "[brand]", this.Messages_gKt, false, 4, (Object) null) : StringsKt.replace$default(StringsKt.replace$default(p0, "[is_logged]", this.ColorUtils, false, 4, (Object) null), "[brand]", this.Messages_gKt, false, 4, (Object) null);
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        FacialBiometricsAnalyticsImpl facialBiometricsAnalyticsImpl = (FacialBiometricsAnalyticsImpl) objArr[0];
        String str = (String) objArr[1];
        String str2 = (String) objArr[2];
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder = (SelectContentAnalyticsEventBuilder) objArr[3];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 103;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = ColorUtilsCompanion(facialBiometricsAnalyticsImpl, str, str2, selectContentAnalyticsEventBuilder);
        if (i3 == 0) {
            int i4 = 35 / 0;
        }
        return analyticsEventBuilderColorUtilsCompanion;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.shared.analytics.FacialBiometricsAnalytics
    public final void FlutterError(String p0, String p1) {
        ColorUtilsCompanion(new Object[]{this, p0, p1}, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion(), 120538738, LocalStorageInjector.ColorUtilsCompanion(), -120538738, LocalStorageInjector.ColorUtilsCompanion());
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessage(FacialBiometricsAnalyticsImpl facialBiometricsAnalyticsImpl, String str, String str2, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        return (AnalyticsEventBuilder) ColorUtilsCompanion(new Object[]{facialBiometricsAnalyticsImpl, str, str2, selectContentAnalyticsEventBuilder}, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion(), -636356529, LocalStorageInjector.ColorUtilsCompanion(), 636356530, LocalStorageInjector.ColorUtilsCompanion());
    }

    public static /* synthetic */ AnalyticsEventBuilder FlutterError(String str, FacialBiometricsAnalyticsImpl facialBiometricsAnalyticsImpl, String str2, Map map, Map map2, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 45;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = IsEnabledMessageCompanion(str, facialBiometricsAnalyticsImpl, str2, map, map2, screenViewAnalyticsEventBuilder);
        int i4 = WakelockPlusApiCompanion + 57;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtils(String str, String str2, ErrorAnalyticsEventBuilder errorAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 33;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = IsEnabledMessageCompanion(str, str2, errorAnalyticsEventBuilder);
        if (i3 != 0) {
            int i4 = 70 / 0;
        }
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }
}
