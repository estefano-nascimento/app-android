package br.com.xp.productoperations.suitability.domain;

import br.com.xp.productoperations.acquisition.data.AcquisitionFlowValidationCache;
import br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfo;
import br.com.xp.productoperations.suitability.data.service.model.SuitabilityInfoResponse;
import br.com.xp.productoperations.suitability.domain.SuitabilityChangeContract;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.riskgenius.availability.IsRiskGeniusEnabledUseCase;
import com.qualtrics.digital.SamplingUtil;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJK\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00110\u00102\u0006\u0010\u0003\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u00102\u0006\u0010\u0003\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001cR\u0014\u0010\u0018\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001eR\u0014\u0010\u0014\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001fR\u0014\u0010\u0016\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010 "}, d2 = {"Lbr/com/xp/productoperations/suitability/domain/SuitabilityChangeIteractor;", "Lbr/com/xp/productoperations/suitability/domain/SuitabilityChangeContract$IInteractor;", "Lbr/com/xp/productoperations/suitability/domain/SuitabilityChangeContract$IRepository;", "p0", "Lbr/com/xpinc/riskgenius/availability/IsRiskGeniusEnabledUseCase;", "p1", "", "p2", "Lbr/com/xp/productoperations/acquisition/data/AcquisitionFlowValidationCache;", "p3", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p4", "<init>", "(Lbr/com/xp/productoperations/suitability/domain/SuitabilityChangeContract$IRepository;Lbr/com/xpinc/riskgenius/availability/IsRiskGeniusEnabledUseCase;ZLbr/com/xp/productoperations/acquisition/data/AcquisitionFlowValidationCache;Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "", "", "Lio/reactivex/Single;", "Lkotlin/Pair;", "", "Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityInfo;", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Lio/reactivex/Single;", "ColorUtilsCompanion", "()Lkotlin/Pair;", "Lbr/com/xp/productoperations/suitability/domain/SuitabilityChangeContract$IRepository;", "IsEnabledMessage", "Lbr/com/xpinc/riskgenius/availability/IsRiskGeniusEnabledUseCase;", "ColorUtils", "Z", "Lbr/com/xp/productoperations/acquisition/data/AcquisitionFlowValidationCache;", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SuitabilityChangeIteractor implements SuitabilityChangeContract.IInteractor {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final AcquisitionFlowValidationCache FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SuitabilityChangeContract.IRepository IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IReporter IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IsRiskGeniusEnabledUseCase ColorUtils;

    public static /* synthetic */ Object IsEnabledMessage(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~((~i6) | i2);
        int i8 = (~((~i2) | (~i5))) | i7;
        int i9 = i2 | i5;
        int i10 = i2 + i5 + i4 + ((-39394691) * i3) + ((-2104995841) * i);
        int i11 = i10 * i10;
        int i12 = (i2 * (-1880913482)) + 198443008 + ((-1880913482) * i5) + ((-1126725195) * i7) + (i8 * 1126725195) + (1126725195 * i9) + ((-754188288) * i4) + ((-1529085952) * i3) + ((-319553536) * i) + ((-289079296) * i11);
        int i13 = ((i2 * 1773844906) - 1404835566) + (i5 * 1773844906) + (i7 * (-613)) + (i8 * 613) + (i9 * 613) + (i4 * 1773845519) + (i3 * 1055723859) + (i * 1996616689) + (i11 * (-1450508288));
        return i12 + ((i13 * i13) * (-778371072)) != 1 ? ColorUtils(objArr) : IsEnabledMessage(objArr);
    }

    @Inject
    public SuitabilityChangeIteractor(SuitabilityChangeContract.IRepository iRepository, IsRiskGeniusEnabledUseCase isRiskGeniusEnabledUseCase, boolean z, AcquisitionFlowValidationCache acquisitionFlowValidationCache, IReporter iReporter) {
        Intrinsics.checkNotNullParameter(iRepository, "");
        Intrinsics.checkNotNullParameter(isRiskGeniusEnabledUseCase, "");
        Intrinsics.checkNotNullParameter(acquisitionFlowValidationCache, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.IsEnabledMessage = iRepository;
        this.ColorUtils = isRiskGeniusEnabledUseCase;
        this.ColorUtilsCompanion = z;
        this.FlutterError = acquisitionFlowValidationCache;
        this.IsEnabledMessageCompanion = iReporter;
    }

    private static final Boolean FlutterError(Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 47;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(th, "");
            return Boolean.FALSE;
        }
        Intrinsics.checkNotNullParameter(th, "");
        int i3 = 21 / 0;
        return Boolean.FALSE;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        final SuitabilityChangeIteractor suitabilityChangeIteractor = (SuitabilityChangeIteractor) objArr[0];
        final String str = (String) objArr[1];
        final String str2 = (String) objArr[2];
        final double dDoubleValue = ((Number) objArr[3]).doubleValue();
        final String str3 = (String) objArr[4];
        final String str4 = (String) objArr[5];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Single<Boolean> singleOnErrorReturn = suitabilityChangeIteractor.IsEnabledMessage.ColorUtilsCompanion().onErrorReturn(new Function() { // from class: br.com.xp.productoperations.suitability.domain.SuitabilityChangeIteractor$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 109;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Boolean bool$r8$lambda$_WyF6eA7uv0itW3w3VgcwC2g7os = SuitabilityChangeIteractor.$r8$lambda$_WyF6eA7uv0itW3w3VgcwC2g7os((Throwable) obj);
                int i5 = ColorUtilsCompanion + 57;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 23 / 0;
                }
                return bool$r8$lambda$_WyF6eA7uv0itW3w3VgcwC2g7os;
            }
        });
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.suitability.domain.SuitabilityChangeIteractor$$ExternalSyntheticLambda1
            private static int ToggleMessageCompanion = 1;
            private static int WakelockPlusApiCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ToggleMessageCompanion + 119;
                WakelockPlusApiCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    SuitabilityChangeIteractor.m336$r8$lambda$aJhgQVjIe01ZC4g0aIWQhbxsw(str2, str, suitabilityChangeIteractor, dDoubleValue, str3, str4, (Boolean) obj);
                    throw null;
                }
                SingleSource singleSourceM336$r8$lambda$aJhgQVjIe01ZC4g0aIWQhbxsw = SuitabilityChangeIteractor.m336$r8$lambda$aJhgQVjIe01ZC4g0aIWQhbxsw(str2, str, suitabilityChangeIteractor, dDoubleValue, str3, str4, (Boolean) obj);
                int i4 = WakelockPlusApiCompanion + 115;
                ToggleMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 26 / 0;
                }
                return singleSourceM336$r8$lambda$aJhgQVjIe01ZC4g0aIWQhbxsw;
            }
        };
        SingleSource singleSourceFlatMap = singleOnErrorReturn.flatMap(new Function() { // from class: br.com.xp.productoperations.suitability.domain.SuitabilityChangeIteractor$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 73;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    SuitabilityChangeIteractor.m335$r8$lambda$DYlsNyAcwqRpnFHnHjKeMxvp8(function1, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                SingleSource singleSourceM335$r8$lambda$DYlsNyAcwqRpnFHnHjKeMxvp8 = SuitabilityChangeIteractor.m335$r8$lambda$DYlsNyAcwqRpnFHnHjKeMxvp8(function1, obj);
                int i4 = IsEnabledMessage + 17;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 39 / 0;
                }
                return singleSourceM335$r8$lambda$DYlsNyAcwqRpnFHnHjKeMxvp8;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleSourceFlatMap, "");
        int i2 = WakelockPlusApiCompanion + 85;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 72 / 0;
        }
        return singleSourceFlatMap;
    }

    private static final SingleSource IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 21;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (SingleSource) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i3 = 23 / 0;
        return singleSource;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final io.reactivex.SingleSource ColorUtilsCompanion(java.lang.String r12, java.lang.String r13, final br.com.xp.productoperations.suitability.domain.SuitabilityChangeIteractor r14, final double r15, final java.lang.String r17, final java.lang.String r18, java.lang.Boolean r19) {
        /*
            r2 = r12
            r6 = r13
            r7 = r14
            r8 = r17
            r0 = r19
            r1 = 2
            int r3 = r1 % r1
            int r3 = br.com.xp.productoperations.suitability.domain.SuitabilityChangeIteractor.Messages_gKt
            int r3 = r3 + 43
            int r4 = r3 % 128
            br.com.xp.productoperations.suitability.domain.SuitabilityChangeIteractor.WakelockPlusApiCompanion = r4
            int r3 = r3 % r1
            java.lang.String r4 = ""
            if (r3 != 0) goto L31
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r4)
            boolean r0 = r19.booleanValue()
            r3 = 89
            int r3 = r3 / 0
            if (r0 == 0) goto L52
            goto L46
        L31:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r4)
            boolean r0 = r19.booleanValue()
            if (r0 == 0) goto L52
        L46:
            int r0 = br.com.xp.productoperations.suitability.domain.SuitabilityChangeIteractor.Messages_gKt
            int r0 = r0 + 21
            int r3 = r0 % 128
            br.com.xp.productoperations.suitability.domain.SuitabilityChangeIteractor.WakelockPlusApiCompanion = r3
            int r0 = r0 % r1
            java.lang.String r0 = "portfolio/suitability/v1/productType/{productType}/product/{product}"
            goto L62
        L52:
            int r0 = br.com.xp.productoperations.suitability.domain.SuitabilityChangeIteractor.WakelockPlusApiCompanion
            int r0 = r0 + 11
            int r3 = r0 % 128
            br.com.xp.productoperations.suitability.domain.SuitabilityChangeIteractor.Messages_gKt = r3
            int r0 = r0 % r1
            if (r0 == 0) goto L60
            r0 = 3
            int r0 = r0 % 4
        L60:
            java.lang.String r0 = "mobile-center/v1/products/{productType}/suitability/{product}"
        L62:
            java.lang.String r1 = "{product}"
            r3 = 0
            r4 = 4
            r5 = 0
            r2 = r12
            java.lang.String r0 = kotlin.text.StringsKt.replace$default(r0, r1, r2, r3, r4, r5)
            java.lang.String r1 = "{productType}"
            r2 = r13
            java.lang.String r2 = kotlin.text.StringsKt.replace$default(r0, r1, r2, r3, r4, r5)
            io.reactivex.Single r9 = r14.IsEnabledMessageCompanion(r13)
            br.com.xp.productoperations.suitability.domain.SuitabilityChangeIteractor$$ExternalSyntheticLambda7 r10 = new br.com.xp.productoperations.suitability.domain.SuitabilityChangeIteractor$$ExternalSyntheticLambda7
            br.com.xp.productoperations.suitability.domain.SuitabilityChangeIteractor$$ExternalSyntheticLambda6 r11 = new br.com.xp.productoperations.suitability.domain.SuitabilityChangeIteractor$$ExternalSyntheticLambda6
            r0 = r11
            r1 = r14
            r3 = r15
            r5 = r17
            r6 = r18
            r0.<init>()
            r10.<init>()
            io.reactivex.Single r0 = r9.flatMap(r10)
            io.reactivex.SingleSource r0 = (io.reactivex.SingleSource) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.suitability.domain.SuitabilityChangeIteractor.ColorUtilsCompanion(java.lang.String, java.lang.String, br.com.xp.productoperations.suitability.domain.SuitabilityChangeIteractor, double, java.lang.String, java.lang.String, java.lang.Boolean):io.reactivex.SingleSource");
    }

    private static final SingleSource IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 55;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (SingleSource) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final SingleSource ColorUtilsCompanion(SuitabilityChangeIteractor suitabilityChangeIteractor, String str, double d, String str2, String str3, Boolean bool) {
        SingleSource map;
        int i;
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(suitabilityChangeIteractor, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(bool, "");
        if (bool.booleanValue()) {
            map = Single.just(ColorUtilsCompanion());
            i = Messages_gKt + 25;
            WakelockPlusApiCompanion = i % 128;
        } else {
            Single<Response<SuitabilityInfoResponse>> singleIsEnabledMessageCompanion = suitabilityChangeIteractor.IsEnabledMessage.IsEnabledMessageCompanion(str, d, str2, str3);
            final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.suitability.domain.SuitabilityChangeIteractor$$ExternalSyntheticLambda3
                private static int ColorUtils = 1;
                private static int ColorUtilsCompanion;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i3 = 2 % 2;
                    int i4 = ColorUtilsCompanion + 47;
                    ColorUtils = i4 % 128;
                    int i5 = i4 % 2;
                    Pair pair$r8$lambda$Xz7Qz9Mva8Cy5crDALk8BkzZy0s = SuitabilityChangeIteractor.$r8$lambda$Xz7Qz9Mva8Cy5crDALk8BkzZy0s((Response) obj);
                    int i6 = ColorUtilsCompanion + 19;
                    ColorUtils = i6 % 128;
                    int i7 = i6 % 2;
                    return pair$r8$lambda$Xz7Qz9Mva8Cy5crDALk8BkzZy0s;
                }
            };
            map = singleIsEnabledMessageCompanion.map(new Function() { // from class: br.com.xp.productoperations.suitability.domain.SuitabilityChangeIteractor$$ExternalSyntheticLambda4
                private static int ColorUtils = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    int i3 = 2 % 2;
                    int i4 = IsEnabledMessageCompanion + 71;
                    ColorUtils = i4 % 128;
                    int i5 = i4 % 2;
                    Pair pair$r8$lambda$anJ40GNMsHo_RfiyvoO4eOa7K38 = SuitabilityChangeIteractor.$r8$lambda$anJ40GNMsHo_RfiyvoO4eOa7K38(function1, obj);
                    int i6 = ColorUtils + 109;
                    IsEnabledMessageCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    return pair$r8$lambda$anJ40GNMsHo_RfiyvoO4eOa7K38;
                }
            });
            i = WakelockPlusApiCompanion + 87;
            Messages_gKt = i % 128;
        }
        int i3 = i % 2;
        return map;
    }

    private static final Pair FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 65;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Pair) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Pair IsEnabledMessage(Response response) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 115;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        Pair<Integer, SuitabilityInfo> pairColorUtils = SuitabilityFragmentIteractorKt.ColorUtils((Response<SuitabilityInfoResponse>) response);
        int i4 = Messages_gKt + 113;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pairColorUtils;
    }

    private final Single<Boolean> IsEnabledMessageCompanion(String p0) {
        boolean z;
        int i = 2 % 2;
        int i2 = Messages_gKt + 85;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Boolean[] boolArr = new Boolean[2];
        if (!Intrinsics.areEqual(p0, "1")) {
            z = this.ColorUtilsCompanion;
            int i4 = WakelockPlusApiCompanion + 113;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
        } else {
            z = true;
        }
        boolArr[0] = Boolean.valueOf(z);
        boolArr[1] = Boolean.valueOf(this.FlutterError.FlutterError());
        Single<Boolean> singleOnErrorReturn = this.ColorUtils.ColorUtils(CollectionsKt.listOf((Object[]) boolArr)).onErrorReturn(new Function() { // from class: br.com.xp.productoperations.suitability.domain.SuitabilityChangeIteractor$$ExternalSyntheticLambda5
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessageCompanion + 17;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                Boolean boolM337$r8$lambda$waiFjX9ePImKmhzB6xU7aSlJE = SuitabilityChangeIteractor.m337$r8$lambda$waiFjX9ePImKmhzB6xU7aSlJE(this.FlutterError, (Throwable) obj);
                int i9 = IsEnabledMessage + 39;
                IsEnabledMessageCompanion = i9 % 128;
                if (i9 % 2 == 0) {
                    return boolM337$r8$lambda$waiFjX9ePImKmhzB6xU7aSlJE;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleOnErrorReturn, "");
        return singleOnErrorReturn;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        SuitabilityChangeIteractor suitabilityChangeIteractor = (SuitabilityChangeIteractor) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 57;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(suitabilityChangeIteractor, "");
            Intrinsics.checkNotNullParameter(th, "");
            suitabilityChangeIteractor.IsEnabledMessageCompanion.FlutterError(th);
            Boolean bool = Boolean.FALSE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(suitabilityChangeIteractor, "");
        Intrinsics.checkNotNullParameter(th, "");
        suitabilityChangeIteractor.IsEnabledMessageCompanion.FlutterError(th);
        Boolean bool2 = Boolean.FALSE;
        int i3 = WakelockPlusApiCompanion + 107;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 97 / 0;
        }
        return bool2;
    }

    private static Pair<Integer, SuitabilityInfo> ColorUtilsCompanion() {
        int i = 2 % 2;
        Pair<Integer, SuitabilityInfo> pair = TuplesKt.to(200, new SuitabilityInfo("", "", CollectionsKt.emptyList()));
        int i2 = Messages_gKt + 37;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 96 / 0;
        }
        return pair;
    }

    @Override // br.com.xp.productoperations.suitability.domain.SuitabilityChangeContract.IInteractor
    public final Single<Pair<Integer, SuitabilityInfo>> FlutterError(String p0, String p1, double p2, String p3, String p4) {
        Object[] objArr = {this, p0, p1, Double.valueOf(p2), p3, p4};
        int iIsEnabledMessage = SamplingUtil.IsEnabledMessage();
        return (Single) IsEnabledMessage(SamplingUtil.IsEnabledMessage(), objArr, -133084769, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), 133084770, iIsEnabledMessage);
    }

    private static final Boolean ColorUtilsCompanion(SuitabilityChangeIteractor suitabilityChangeIteractor, Throwable th) {
        Object[] objArr = {suitabilityChangeIteractor, th};
        int iIsEnabledMessage = SamplingUtil.IsEnabledMessage();
        return (Boolean) IsEnabledMessage(SamplingUtil.IsEnabledMessage(), objArr, 1482008020, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), -1482008020, iIsEnabledMessage);
    }

    /* JADX INFO: renamed from: $r8$lambda$waiFjX9ePI-mKmhzB6x-U7aSlJE, reason: not valid java name */
    public static /* synthetic */ Boolean m337$r8$lambda$waiFjX9ePImKmhzB6xU7aSlJE(SuitabilityChangeIteractor suitabilityChangeIteractor, Throwable th) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 111;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        Object[] objArr = new Object[2];
        if (i2 % 2 == 0) {
            objArr[0] = suitabilityChangeIteractor;
            objArr[1] = th;
            int iIsEnabledMessage = SamplingUtil.IsEnabledMessage();
            int iIsEnabledMessage2 = SamplingUtil.IsEnabledMessage();
            obj.hashCode();
            throw null;
        }
        objArr[0] = suitabilityChangeIteractor;
        objArr[1] = th;
        int iIsEnabledMessage3 = SamplingUtil.IsEnabledMessage();
        int iIsEnabledMessage4 = SamplingUtil.IsEnabledMessage();
        Boolean bool = (Boolean) IsEnabledMessage(SamplingUtil.IsEnabledMessage(), objArr, 1482008020, SamplingUtil.IsEnabledMessage(), iIsEnabledMessage4, -1482008020, iIsEnabledMessage3);
        int i3 = Messages_gKt + 61;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return bool;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Pair $r8$lambda$anJ40GNMsHo_RfiyvoO4eOa7K38(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 5;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(function1, obj);
            throw null;
        }
        Pair pairFlutterError = FlutterError(function1, obj);
        int i3 = Messages_gKt + 107;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return pairFlutterError;
    }

    /* JADX INFO: renamed from: $r8$lambda$aJh-gQVjIe01ZC4g-0aIWQhbxsw, reason: not valid java name */
    public static /* synthetic */ SingleSource m336$r8$lambda$aJhgQVjIe01ZC4g0aIWQhbxsw(String str, String str2, SuitabilityChangeIteractor suitabilityChangeIteractor, double d, String str3, String str4, Boolean bool) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 113;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceColorUtilsCompanion = ColorUtilsCompanion(str, str2, suitabilityChangeIteractor, d, str3, str4, bool);
        int i4 = Messages_gKt + 47;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceColorUtilsCompanion;
    }

    public static /* synthetic */ Boolean $r8$lambda$_WyF6eA7uv0itW3w3VgcwC2g7os(Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 27;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(th);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Boolean boolFlutterError = FlutterError(th);
        int i3 = WakelockPlusApiCompanion + 57;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return boolFlutterError;
    }

    public static /* synthetic */ Pair $r8$lambda$Xz7Qz9Mva8Cy5crDALk8BkzZy0s(Response response) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 43;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(response);
            throw null;
        }
        Pair pairIsEnabledMessage = IsEnabledMessage(response);
        int i3 = WakelockPlusApiCompanion + 73;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return pairIsEnabledMessage;
    }

    /* JADX INFO: renamed from: $r8$lambda$DY-lsNyAcwqRpnFHnHjKe-Mxvp8, reason: not valid java name */
    public static /* synthetic */ SingleSource m335$r8$lambda$DYlsNyAcwqRpnFHnHjKeMxvp8(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 1;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, obj);
        if (i3 != 0) {
            int i4 = 2 / 0;
        }
        int i5 = WakelockPlusApiCompanion + 1;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            return singleSourceIsEnabledMessageCompanion;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleSource $r8$lambda$DTrTHz14xSGg0G0xOpQj80WZIEs(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 55;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(function1, obj);
            throw null;
        }
        SingleSource singleSourceIsEnabledMessage = IsEnabledMessage(function1, obj);
        int i3 = Messages_gKt + 21;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return singleSourceIsEnabledMessage;
    }

    /* JADX INFO: renamed from: $r8$lambda$9clui_-Cu-ORW6H-1AuFJZ9sxkk, reason: not valid java name */
    public static /* synthetic */ SingleSource m334$r8$lambda$9clui_CuORW6H1AuFJZ9sxkk(SuitabilityChangeIteractor suitabilityChangeIteractor, String str, double d, String str2, String str3, Boolean bool) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 35;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceColorUtilsCompanion = ColorUtilsCompanion(suitabilityChangeIteractor, str, d, str2, str3, bool);
        if (i3 == 0) {
            int i4 = 67 / 0;
        }
        return singleSourceColorUtilsCompanion;
    }
}
