package br.com.xpinc.riskgenius.geniusenable.data.datasource;

import br.com.xp.repository.BuildConfig;
import br.com.xpinc.mobile.commons.extensions.MoshiUtilsKt;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.riskgenius.geniusenable.data.datasource.CustomerRiskGeniusDataSource;
import br.com.xpinc.riskgenius.geniusenable.data.model.GeniusValidationResponse;
import br.com.xpinc.riskgenius.geniusenable.data.service.GeniusValidationService;
import io.reactivex.Maybe;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0015\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0011R\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0015R\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0016R\u0014\u0010\u0012\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0017"}, d2 = {"Lbr/com/xpinc/riskgenius/geniusenable/data/datasource/RemoteCustomerRiskGeniusDataSource;", "Lbr/com/xpinc/riskgenius/geniusenable/data/datasource/CustomerRiskGeniusDataSource;", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "p0", "Lbr/com/xpinc/riskgenius/geniusenable/data/service/GeniusValidationService;", "p1", "", "p2", "<init>", "(Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;Lbr/com/xpinc/riskgenius/geniusenable/data/service/GeniusValidationService;Ljava/lang/String;)V", "Lio/reactivex/Maybe;", "", "FlutterError", "()Lio/reactivex/Maybe;", "ColorUtilsCompanion", "Lio/reactivex/Single;", "ColorUtils", "()Lio/reactivex/Single;", "IsEnabledMessage", "Lbr/com/xpinc/riskgenius/geniusenable/data/model/GeniusValidationResponse;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "Lbr/com/xpinc/riskgenius/geniusenable/data/service/GeniusValidationService;", "Ljava/lang/String;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RemoteCustomerRiskGeniusDataSource implements CustomerRiskGeniusDataSource {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final RemoteConfig FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final GeniusValidationService ColorUtils;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~((~i4) | i7);
        int i9 = (~i3) | (~(i7 | i4));
        int i10 = i4 | i3 | i7;
        int i11 = i3 + i6 + i + (1635157569 * i2) + ((-1141649966) * i5);
        int i12 = i11 * i11;
        int i13 = (((-1186836012) * i3) - 711983104) + (488484398 * i6) + (i8 * 1309823443) + (1309823443 * i9) + ((-1309823443) * i10) + (1798307840 * i) + (1462763520 * i2) + (1566572544 * i5) + (1631846400 * i12);
        int i14 = (i3 * 1521345644) + 2088555610 + (i6 * 1521346098) + (i8 * (-227)) + (i9 * (-227)) + (i10 * 227) + (i * 1521345871) + (i2 * (-1382509809)) + (i5 * 37969358) + (i12 * (-671350784));
        int i15 = i13 + (i14 * i14 * (-1069809664));
        return i15 != 1 ? i15 != 2 ? IsEnabledMessage(objArr) : ColorUtils(objArr) : FlutterError(objArr);
    }

    @Inject
    public RemoteCustomerRiskGeniusDataSource(RemoteConfig remoteConfig, GeniusValidationService geniusValidationService, String str) {
        Intrinsics.checkNotNullParameter(remoteConfig, "");
        Intrinsics.checkNotNullParameter(geniusValidationService, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.FlutterError = remoteConfig;
        this.ColorUtils = geniusValidationService;
        this.IsEnabledMessage = str;
    }

    @Override // br.com.xpinc.riskgenius.geniusenable.data.datasource.CustomerRiskGeniusDataSource
    public final void FlutterError(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        CustomerRiskGeniusDataSource.DefaultImpls.ColorUtils();
        int i4 = ColorUtils + 27;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 10 / 0;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Object objValueOf;
        RemoteCustomerRiskGeniusDataSource remoteCustomerRiskGeniusDataSource = (RemoteCustomerRiskGeniusDataSource) objArr[0];
        int i = 2 % 2;
        RemoteConfig remoteConfig = remoteCustomerRiskGeniusDataSource.FlutterError;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
            int i2 = ColorUtilsCompanion + 79;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            objValueOf = Boolean.valueOf(remoteConfig.IsEnabledMessageCompanion().getBoolean("should_verify_customer_risk_genius_helper"));
        } else {
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                remoteConfig.IsEnabledMessageCompanion().getLong("should_verify_customer_risk_genius_helper");
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                remoteConfig.IsEnabledMessageCompanion().getDouble("should_verify_customer_risk_genius_helper");
                int i4 = ColorUtilsCompanion + 73;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                remoteConfig.IsEnabledMessageCompanion().getString("should_verify_customer_risk_genius_helper");
            } else {
                try {
                    String string = remoteConfig.IsEnabledMessageCompanion().getString("should_verify_customer_risk_genius_helper");
                    Intrinsics.checkNotNullExpressionValue(string, "");
                    Object objFromJson = MoshiUtilsKt.FlutterError().adapter(Boolean.class).lenient().fromJson(string);
                    int i6 = ColorUtils + 69;
                    ColorUtilsCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    objValueOf = objFromJson;
                } catch (Exception unused) {
                    objValueOf = null;
                }
            }
            objValueOf = null;
        }
        if (!Intrinsics.areEqual(objValueOf, Boolean.FALSE)) {
            return remoteCustomerRiskGeniusDataSource.ColorUtilsCompanion();
        }
        Maybe maybeJust = Maybe.just(Boolean.TRUE);
        Intrinsics.checkNotNullExpressionValue(maybeJust, "");
        return maybeJust;
    }

    private final Maybe<Boolean> ColorUtilsCompanion() {
        int i = 2 % 2;
        Single single = (Single) IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), new Object[]{this}, -430165868, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), 430165870);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.riskgenius.geniusenable.data.datasource.RemoteCustomerRiskGeniusDataSource$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 121;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    RemoteCustomerRiskGeniusDataSource.ColorUtilsCompanion(this.IsEnabledMessageCompanion, (GeniusValidationResponse) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                SingleSource singleSourceColorUtilsCompanion = RemoteCustomerRiskGeniusDataSource.ColorUtilsCompanion(this.IsEnabledMessageCompanion, (GeniusValidationResponse) obj);
                int i4 = IsEnabledMessage + 99;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return singleSourceColorUtilsCompanion;
            }
        };
        Maybe<Boolean> maybe = single.flatMap(new Function() { // from class: br.com.xpinc.riskgenius.geniusenable.data.datasource.RemoteCustomerRiskGeniusDataSource$$ExternalSyntheticLambda3
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 107;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceColorUtilsCompanion = RemoteCustomerRiskGeniusDataSource.ColorUtilsCompanion(function1, obj);
                int i5 = IsEnabledMessageCompanion + 29;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return singleSourceColorUtilsCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }).toMaybe();
        Intrinsics.checkNotNullExpressionValue(maybe, "");
        int i2 = ColorUtils + 5;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return maybe;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final SingleSource ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = ColorUtils + 5;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return singleSource;
        }
        throw null;
    }

    private static final SingleSource FlutterError(RemoteCustomerRiskGeniusDataSource remoteCustomerRiskGeniusDataSource, final GeniusValidationResponse geniusValidationResponse) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(remoteCustomerRiskGeniusDataSource, "");
        Intrinsics.checkNotNullParameter(geniusValidationResponse, "");
        Single<Boolean> singleColorUtils = remoteCustomerRiskGeniusDataSource.ColorUtils();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.riskgenius.geniusenable.data.datasource.RemoteCustomerRiskGeniusDataSource$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 45;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolFlutterError = RemoteCustomerRiskGeniusDataSource.FlutterError(geniusValidationResponse, (Boolean) obj);
                int i5 = IsEnabledMessageCompanion + 115;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return boolFlutterError;
            }
        };
        SingleSource map = singleColorUtils.map(new Function() { // from class: br.com.xpinc.riskgenius.geniusenable.data.datasource.RemoteCustomerRiskGeniusDataSource$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 105;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    RemoteCustomerRiskGeniusDataSource.ColorUtils(function1, obj);
                    throw null;
                }
                Boolean boolColorUtils = RemoteCustomerRiskGeniusDataSource.ColorUtils(function1, obj);
                int i4 = IsEnabledMessageCompanion + 55;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return boolColorUtils;
            }
        });
        int i2 = ColorUtilsCompanion + 67;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 49 / 0;
        }
        return map;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Boolean bool = (Boolean) function1.invoke(obj);
        int i4 = ColorUtils + 79;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return bool;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final java.lang.Boolean IsEnabledMessage(br.com.xpinc.riskgenius.geniusenable.data.model.GeniusValidationResponse r5, java.lang.Boolean r6) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.riskgenius.geniusenable.data.datasource.RemoteCustomerRiskGeniusDataSource.ColorUtils
            int r1 = r1 + 51
            int r2 = r1 % 128
            br.com.xpinc.riskgenius.geniusenable.data.datasource.RemoteCustomerRiskGeniusDataSource.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r2 = 1
            r3 = 0
            java.lang.String r4 = ""
            if (r1 != 0) goto L22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r4)
            boolean r5 = r5.isActive()
            r1 = 61
            int r1 = r1 / r3
            if (r5 == 0) goto L40
            goto L30
        L22:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r4)
            boolean r5 = r5.isActive()
            r5 = r5 ^ r2
            if (r5 == 0) goto L30
            goto L40
        L30:
            boolean r5 = r6.booleanValue()
            if (r5 == 0) goto L40
            int r5 = br.com.xpinc.riskgenius.geniusenable.data.datasource.RemoteCustomerRiskGeniusDataSource.ColorUtils
            int r5 = r5 + 73
            int r6 = r5 % 128
            br.com.xpinc.riskgenius.geniusenable.data.datasource.RemoteCustomerRiskGeniusDataSource.ColorUtilsCompanion = r6
            int r5 = r5 % r0
            goto L4a
        L40:
            int r5 = br.com.xpinc.riskgenius.geniusenable.data.datasource.RemoteCustomerRiskGeniusDataSource.ColorUtilsCompanion
            int r5 = r5 + 121
            int r6 = r5 % 128
            br.com.xpinc.riskgenius.geniusenable.data.datasource.RemoteCustomerRiskGeniusDataSource.ColorUtils = r6
            int r5 = r5 % r0
            r2 = r3
        L4a:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.riskgenius.geniusenable.data.datasource.RemoteCustomerRiskGeniusDataSource.IsEnabledMessage(br.com.xpinc.riskgenius.geniusenable.data.model.GeniusValidationResponse, java.lang.Boolean):java.lang.Boolean");
    }

    private final Single<Boolean> ColorUtils() {
        int i = 2 % 2;
        final String strReplace$default = StringsKt.replace$default(this.IsEnabledMessage, ".", "", false, 4, (Object) null);
        Single<String> singleIsEnabledMessage = IsEnabledMessage();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.riskgenius.geniusenable.data.datasource.RemoteCustomerRiskGeniusDataSource$$ExternalSyntheticLambda4
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 83;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    RemoteCustomerRiskGeniusDataSource.FlutterError(strReplace$default, (String) obj);
                    throw null;
                }
                Boolean boolFlutterError = RemoteCustomerRiskGeniusDataSource.FlutterError(strReplace$default, (String) obj);
                int i4 = FlutterError + 31;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return boolFlutterError;
                }
                throw null;
            }
        };
        Single map = singleIsEnabledMessage.map(new Function() { // from class: br.com.xpinc.riskgenius.geniusenable.data.datasource.RemoteCustomerRiskGeniusDataSource$$ExternalSyntheticLambda5
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 17;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolIsEnabledMessageCompanion = RemoteCustomerRiskGeniusDataSource.IsEnabledMessageCompanion(function1, obj);
                int i5 = IsEnabledMessage + 63;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return boolIsEnabledMessageCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtils + 9;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return map;
        }
        throw null;
    }

    private static final Boolean IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Boolean) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Boolean ColorUtilsCompanion(String str, String str2) {
        boolean z;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        if (Integer.parseInt(str) >= Integer.parseInt(str2)) {
            int i2 = ColorUtils + 79;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        int i4 = ColorUtils + 71;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 66 / 0;
        }
        return boolValueOf;
    }

    private final Single<String> IsEnabledMessage() {
        int i;
        int i2;
        int i3 = 2 % 2;
        RemoteConfig remoteConfig = this.FlutterError;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
        Object objFromJson = null;
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
            remoteConfig.IsEnabledMessageCompanion().getBoolean("minimum_genius_version");
        } else {
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                remoteConfig.IsEnabledMessageCompanion().getLong("minimum_genius_version");
                i = ColorUtils + 9;
                i2 = i % 128;
            } else if (!(!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE)))) {
                int i4 = ColorUtils + 1;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                remoteConfig.IsEnabledMessageCompanion().getDouble("minimum_genius_version");
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                int i6 = ColorUtilsCompanion + 101;
                ColorUtils = i6 % 128;
                if (i6 % 2 != 0) {
                    boolean z = remoteConfig.IsEnabledMessageCompanion().getString("minimum_genius_version") instanceof String;
                    throw null;
                }
                String string = remoteConfig.IsEnabledMessageCompanion().getString("minimum_genius_version");
                if (string instanceof String) {
                    objFromJson = string;
                }
            } else {
                try {
                    String string2 = remoteConfig.IsEnabledMessageCompanion().getString("minimum_genius_version");
                    Intrinsics.checkNotNullExpressionValue(string2, "");
                    objFromJson = MoshiUtilsKt.FlutterError().adapter(String.class).lenient().fromJson(string2);
                    i = ColorUtils + 19;
                    i2 = i % 128;
                } catch (Exception unused) {
                }
            }
            ColorUtilsCompanion = i2;
            int i7 = i % 2;
        }
        Single<String> singleJust = Single.just((String) objFromJson);
        Intrinsics.checkNotNullExpressionValue(singleJust, "");
        return singleJust;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        RemoteCustomerRiskGeniusDataSource remoteCustomerRiskGeniusDataSource = (RemoteCustomerRiskGeniusDataSource) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            remoteCustomerRiskGeniusDataSource.ColorUtils.IsEnabledMessage();
            throw null;
        }
        Single<GeniusValidationResponse> singleIsEnabledMessage = remoteCustomerRiskGeniusDataSource.ColorUtils.IsEnabledMessage();
        int i3 = ColorUtilsCompanion + 65;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return singleIsEnabledMessage;
        }
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/riskgenius/geniusenable/data/datasource/RemoteCustomerRiskGeniusDataSource$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.riskgenius.geniusenable.data.datasource.CustomerRiskGeniusDataSource
    public final Maybe<Boolean> FlutterError() {
        return (Maybe) IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), new Object[]{this}, -805146407, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), 805146407);
    }

    private static final Boolean FlutterError(Function1 function1, Object obj) {
        return (Boolean) IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), new Object[]{function1, obj}, 516293818, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), -516293817);
    }

    private final Single<GeniusValidationResponse> IsEnabledMessageCompanion() {
        return (Single) IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), new Object[]{this}, -430165868, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), 430165870);
    }

    static {
        int i = WakelockPlusApiCompanion + 95;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ Boolean IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolIsEnabledMessage = IsEnabledMessage(function1, obj);
        int i4 = ColorUtilsCompanion + 37;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return boolIsEnabledMessage;
    }

    public static /* synthetic */ Boolean FlutterError(GeniusValidationResponse geniusValidationResponse, Boolean bool) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(geniusValidationResponse, bool);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Boolean boolIsEnabledMessage = IsEnabledMessage(geniusValidationResponse, bool);
        int i3 = ColorUtils + 101;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return boolIsEnabledMessage;
    }

    public static /* synthetic */ Boolean FlutterError(String str, String str2) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolColorUtilsCompanion = ColorUtilsCompanion(str, str2);
        int i4 = ColorUtilsCompanion + 73;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return boolColorUtilsCompanion;
        }
        throw null;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceToggleMessage = ToggleMessage(function1, obj);
        int i4 = ColorUtils + 13;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 1 / 0;
        }
        return singleSourceToggleMessage;
    }

    public static /* synthetic */ Boolean ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return (Boolean) IsEnabledMessageCompanion(BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), new Object[]{function1, obj}, 516293818, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), -516293817);
        }
        throw null;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(RemoteCustomerRiskGeniusDataSource remoteCustomerRiskGeniusDataSource, GeniusValidationResponse geniusValidationResponse) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceFlutterError = FlutterError(remoteCustomerRiskGeniusDataSource, geniusValidationResponse);
        int i4 = ColorUtils + 95;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return singleSourceFlutterError;
        }
        throw null;
    }
}
