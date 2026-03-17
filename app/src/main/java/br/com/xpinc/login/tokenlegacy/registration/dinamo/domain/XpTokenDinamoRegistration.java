package br.com.xpinc.login.tokenlegacy.registration.dinamo.domain;

import br.com.xpinc.login.tokenlegacy.core.domain.XpTokenClientConfig;
import br.com.xpinc.login.tokenlegacy.core.library.retrofit.StatusCodeHandlerKt;
import br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.AutoActivation;
import br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.AutoMigration;
import br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.EnrollResult;
import br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.FacialBiometric;
import br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.Manual;
import br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.MigrateStatus;
import br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.MigrationFlow;
import br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.MigrationFlowKt;
import br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.None;
import br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.SeedDinamo;
import br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.TokenEnabledStatus;
import br.com.xpinc.login.tokenlegacy.registration.model.ApiResult;
import br.com.xpinc.login.tokenlegacy.registration.model.SeedResultKt;
import br.com.xpinc.login.tokenlegacy.storage.data.model.StoreAccountDevice;
import br.com.xpinc.login.tokenlegacy.storage.domain.XpTokenStorageInteractor;
import br.com.xpinc.login.tokenlegacy.visualization.domain.OtpGenerator;
import br.com.xpinc.login.tokenlegacy.visualization.domain.model.CustomerOtp;
import com.qualtrics.digital.SamplingUtil;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r2\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u000e0\r2\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0011J+\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u000e0\r2\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0011J=\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u000e0\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J1\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u000e0\r2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00180\u000e2\u0006\u0010\u0005\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001bR\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001dR\u0014\u0010\u0013\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001f"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/XpTokenDinamoRegistration;", "", "Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/DinamoRegistrationInteractor;", "p0", "Lbr/com/xpinc/login/tokenlegacy/storage/domain/XpTokenStorageInteractor;", "p1", "Lbr/com/xpinc/login/tokenlegacy/visualization/domain/OtpGenerator;", "p2", "Lbr/com/xpinc/login/tokenlegacy/core/domain/XpTokenClientConfig;", "p3", "<init>", "(Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/DinamoRegistrationInteractor;Lbr/com/xpinc/login/tokenlegacy/storage/domain/XpTokenStorageInteractor;Lbr/com/xpinc/login/tokenlegacy/visualization/domain/OtpGenerator;Lbr/com/xpinc/login/tokenlegacy/core/domain/XpTokenClientConfig;)V", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/login/tokenlegacy/registration/model/ApiResult;", "", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/MigrationFlow;", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/EnrollResult;", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/SeedDinamo;", "ToggleMessageCompanion", "(Lbr/com/xpinc/login/tokenlegacy/registration/model/ApiResult;Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/DinamoRegistrationInteractor;", "Lbr/com/xpinc/login/tokenlegacy/storage/domain/XpTokenStorageInteractor;", "Lbr/com/xpinc/login/tokenlegacy/visualization/domain/OtpGenerator;", "IsEnabledMessage", "Lbr/com/xpinc/login/tokenlegacy/core/domain/XpTokenClientConfig;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XpTokenDinamoRegistration {
    private static int IsEnabledMessage = 0;
    private static int Messages_gKt = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final OtpGenerator IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final DinamoRegistrationInteractor FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final XpTokenStorageInteractor IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final XpTokenClientConfig ColorUtilsCompanion;

    public static /* synthetic */ Object FlutterError(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~(i7 | i3);
        int i9 = ~i;
        int i10 = (~(i9 | i2)) | i8;
        int i11 = ~i3;
        int i12 = i11 | i2;
        int i13 = i10 | (~i12);
        int i14 = i7 | i;
        int i15 = i8 | (~i14);
        int i16 = (~(i3 | i14)) | (~(i7 | i9 | i11)) | (~(i12 | i));
        int i17 = i2 + i + i4 + ((-1254723898) * i5) + ((-1667789834) * i6);
        int i18 = i17 * i17;
        int i19 = ((-534547663) * i2) + 1379663872 + ((-481802647) * i) + ((-17581672) * i13) + (35163344 * i15) + (17581672 * i16) + ((-499384320) * i4) + ((-1033371648) * i5) + ((-106430464) * i6) + (1552875520 * i18);
        int i20 = ((i2 * (-402395399)) - 1316031342) + (i * (-402392591)) + (i13 * (-936)) + (i15 * 1872) + (i16 * 936) + (i4 * (-402393527)) + (i5 * (-1219896714)) + (i6 * (-610841306)) + (i18 * (-825819136));
        switch (i19 + (i20 * i20 * (-1063190528))) {
            case 1:
                return FlutterError(objArr);
            case 2:
                final XpTokenDinamoRegistration xpTokenDinamoRegistration = (XpTokenDinamoRegistration) objArr[0];
                final String str = (String) objArr[1];
                final String str2 = (String) objArr[2];
                final String str3 = (String) objArr[3];
                final String str4 = (String) objArr[4];
                int i21 = 2 % 2;
                Single<ApiResult<Integer>> singleIsEnabledMessageCompanion = xpTokenDinamoRegistration.FlutterError.IsEnabledMessageCompanion(str3);
                final Function1 function1 = new Function1() { // from class: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.XpTokenDinamoRegistration$$ExternalSyntheticLambda26
                    private static int Messages_gKt = 1;
                    private static int WakelockPlusApiCompanion;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i22 = 2 % 2;
                        int i23 = Messages_gKt + 21;
                        WakelockPlusApiCompanion = i23 % 128;
                        if (i23 % 2 == 0) {
                            return XpTokenDinamoRegistration.FlutterError(this.IsEnabledMessageCompanion, str2, str3, str, str4, (ApiResult) obj);
                        }
                        int i24 = 62 / 0;
                        return XpTokenDinamoRegistration.FlutterError(this.IsEnabledMessageCompanion, str2, str3, str, str4, (ApiResult) obj);
                    }
                };
                SingleSource singleSourceFlatMap = singleIsEnabledMessageCompanion.flatMap(new Function() { // from class: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.XpTokenDinamoRegistration$$ExternalSyntheticLambda27
                    private static int ColorUtils = 0;
                    private static int IsEnabledMessageCompanion = 1;

                    @Override // io.reactivex.functions.Function
                    public final Object apply(Object obj) {
                        int i22 = 2 % 2;
                        int i23 = IsEnabledMessageCompanion + 75;
                        ColorUtils = i23 % 128;
                        int i24 = i23 % 2;
                        SingleSource singleSource = (SingleSource) XpTokenDinamoRegistration.FlutterError(-645388723, new Object[]{function1, obj}, 645388734, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage());
                        int i25 = IsEnabledMessageCompanion + 93;
                        ColorUtils = i25 % 128;
                        if (i25 % 2 == 0) {
                            return singleSource;
                        }
                        Object obj2 = null;
                        obj2.hashCode();
                        throw null;
                    }
                });
                Intrinsics.checkNotNullExpressionValue(singleSourceFlatMap, "");
                int i22 = IsEnabledMessage + 57;
                Messages_gKt = i22 % 128;
                int i23 = i22 % 2;
                return singleSourceFlatMap;
            case 3:
                return IsEnabledMessageCompanion(objArr);
            case 4:
                ApiResult apiResult = (ApiResult) objArr[0];
                int i24 = 2 % 2;
                int i25 = Messages_gKt + 29;
                IsEnabledMessage = i25 % 128;
                int i26 = i25 % 2;
                SingleSource singleSourceColorUtilsCompanion = ColorUtilsCompanion(apiResult);
                int i27 = Messages_gKt + 125;
                IsEnabledMessage = i27 % 128;
                int i28 = i27 % 2;
                return singleSourceColorUtilsCompanion;
            case 5:
                return IsEnabledMessage(objArr);
            case 6:
                return ColorUtils(objArr);
            case 7:
                return WakelockPlusApi(objArr);
            case 8:
                return ToggleMessage(objArr);
            case 9:
                XpTokenDinamoRegistration xpTokenDinamoRegistration2 = (XpTokenDinamoRegistration) objArr[0];
                String str5 = (String) objArr[1];
                final ApiResult apiResult2 = (ApiResult) objArr[2];
                int i29 = 2 % 2;
                Intrinsics.checkNotNullParameter(xpTokenDinamoRegistration2, "");
                Intrinsics.checkNotNullParameter(str5, "");
                Intrinsics.checkNotNullParameter(apiResult2, "");
                Single single = xpTokenDinamoRegistration2.IsEnabledMessageCompanion.FlutterError(str5).toSingle(new Callable() { // from class: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.XpTokenDinamoRegistration$$ExternalSyntheticLambda28
                    private static int FlutterError = 1;
                    private static int IsEnabledMessageCompanion;

                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        int i30 = 2 % 2;
                        int i31 = FlutterError + 23;
                        IsEnabledMessageCompanion = i31 % 128;
                        int i32 = i31 % 2;
                        ApiResult apiResultColorUtils = XpTokenDinamoRegistration.ColorUtils(apiResult2);
                        int i33 = IsEnabledMessageCompanion + 15;
                        FlutterError = i33 % 128;
                        int i34 = i33 % 2;
                        return apiResultColorUtils;
                    }
                });
                int i30 = IsEnabledMessage + 81;
                Messages_gKt = i30 % 128;
                int i31 = i30 % 2;
                return single;
            case 10:
                return Messages_gKt(objArr);
            case 11:
                return WakelockPlusApiCompanion(objArr);
            case 12:
                return ToggleMessageCompanion(objArr);
            case 13:
                return WakelockPlusApiCompanioncodec2(objArr);
            case 14:
                return ArtificialStackFrames(objArr);
            case 15:
                return WakelockPlusApiCodec(objArr);
            case 16:
                return WakelockPlusApiCompanionExternalSyntheticLambda1(objArr);
            default:
                return ColorUtilsCompanion(objArr);
        }
    }

    @Inject
    public XpTokenDinamoRegistration(DinamoRegistrationInteractor dinamoRegistrationInteractor, XpTokenStorageInteractor xpTokenStorageInteractor, OtpGenerator otpGenerator, XpTokenClientConfig xpTokenClientConfig) {
        Intrinsics.checkNotNullParameter(dinamoRegistrationInteractor, "");
        Intrinsics.checkNotNullParameter(xpTokenStorageInteractor, "");
        Intrinsics.checkNotNullParameter(otpGenerator, "");
        Intrinsics.checkNotNullParameter(xpTokenClientConfig, "");
        this.FlutterError = dinamoRegistrationInteractor;
        this.IsEnabledMessageCompanion = xpTokenStorageInteractor;
        this.IsEnabledMessage = otpGenerator;
        this.ColorUtilsCompanion = xpTokenClientConfig;
    }

    private static final SingleSource ICustomTabsCallbackStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = Messages_gKt + 31;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return singleSource;
        }
        throw null;
    }

    private static final SingleSource ColorUtilsCompanion(ApiResult apiResult) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(apiResult, "");
        Single singleJust = Single.just(new Pair(apiResult.getResult(), new ApiResult(apiResult.getStatusCode(), apiResult.getAuthorization(), new TokenEnabledStatus(false, false, false))));
        int i2 = Messages_gKt + 41;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return singleJust;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final SingleSource ICustomTabsService(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = IsEnabledMessage + 51;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return singleSource;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final ApiResult IsEnabledMessageCompanion(String str, ApiResult apiResult, MigrateStatus migrateStatus) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(apiResult, "");
        Intrinsics.checkNotNullParameter(migrateStatus, "");
        ApiResult apiResultIsEnabledMessage = MigrationFlowKt.IsEnabledMessage(str, apiResult.getStatusCode(), migrateStatus);
        int i4 = Messages_gKt + 97;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 50 / 0;
        }
        return apiResultIsEnabledMessage;
    }

    private static final ApiResult FlutterError(String str, ApiResult apiResult) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(apiResult, "");
        ApiResult apiResultIsEnabledMessage = MigrationFlowKt.IsEnabledMessage(str, apiResult.getStatusCode(), FacialBiometric.INSTANCE);
        int i4 = Messages_gKt + 89;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return apiResultIsEnabledMessage;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Single<ApiResult<MigrationFlow>> singleFromCallable;
        XpTokenDinamoRegistration xpTokenDinamoRegistration = (XpTokenDinamoRegistration) objArr[0];
        String str = (String) objArr[1];
        final String str2 = (String) objArr[2];
        Pair pair = (Pair) objArr[3];
        int i = 2 % 2;
        int i2 = Messages_gKt + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xpTokenDinamoRegistration, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(pair, "");
        final MigrateStatus migrateStatus = (MigrateStatus) pair.component1();
        final ApiResult apiResult = (ApiResult) pair.component2();
        if (migrateStatus instanceof AutoActivation) {
            int i4 = IsEnabledMessage + 95;
            Messages_gKt = i4 % 128;
            if (i4 % 2 == 0) {
                xpTokenDinamoRegistration.IsEnabledMessageCompanion(str, str2);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            singleFromCallable = xpTokenDinamoRegistration.IsEnabledMessageCompanion(str, str2);
        } else if (migrateStatus instanceof AutoMigration) {
            int i5 = Messages_gKt + 65;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            singleFromCallable = (Single) FlutterError(-1044925404, new Object[]{xpTokenDinamoRegistration, str, str2}, 1044925412, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage());
        } else if (migrateStatus instanceof None) {
            singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.XpTokenDinamoRegistration$$ExternalSyntheticLambda32
                private static int ColorUtils = 1;
                private static int IsEnabledMessage;

                @Override // java.util.concurrent.Callable
                public final Object call() {
                    int i7 = 2 % 2;
                    int i8 = IsEnabledMessage + 83;
                    ColorUtils = i8 % 128;
                    int i9 = i8 % 2;
                    ApiResult apiResultFlutterError = XpTokenDinamoRegistration.FlutterError(str2, apiResult, migrateStatus);
                    int i10 = IsEnabledMessage + 123;
                    ColorUtils = i10 % 128;
                    if (i10 % 2 != 0) {
                        return apiResultFlutterError;
                    }
                    throw null;
                }
            });
            Intrinsics.checkNotNullExpressionValue(singleFromCallable, "");
        } else if (migrateStatus instanceof FacialBiometric) {
            singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.XpTokenDinamoRegistration$$ExternalSyntheticLambda34
                private static int IsEnabledMessage = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // java.util.concurrent.Callable
                public final Object call() {
                    int i7 = 2 % 2;
                    int i8 = IsEnabledMessageCompanion + 75;
                    IsEnabledMessage = i8 % 128;
                    if (i8 % 2 == 0) {
                        return (ApiResult) XpTokenDinamoRegistration.FlutterError(1522466078, new Object[]{str2, apiResult}, -1522466068, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage());
                    }
                    throw null;
                }
            });
            Intrinsics.checkNotNullExpressionValue(singleFromCallable, "");
        } else {
            singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.XpTokenDinamoRegistration$$ExternalSyntheticLambda35
                private static int FlutterError = 1;
                private static int IsEnabledMessage;

                @Override // java.util.concurrent.Callable
                public final Object call() {
                    ApiResult apiResultColorUtils;
                    int i7 = 2 % 2;
                    int i8 = FlutterError + 15;
                    IsEnabledMessage = i8 % 128;
                    if (i8 % 2 != 0) {
                        apiResultColorUtils = XpTokenDinamoRegistration.ColorUtils(str2, apiResult);
                        int i9 = 86 / 0;
                    } else {
                        apiResultColorUtils = XpTokenDinamoRegistration.ColorUtils(str2, apiResult);
                    }
                    int i10 = IsEnabledMessage + 7;
                    FlutterError = i10 % 128;
                    if (i10 % 2 == 0) {
                        int i11 = 50 / 0;
                    }
                    return apiResultColorUtils;
                }
            });
            Intrinsics.checkNotNullExpressionValue(singleFromCallable, "");
        }
        return singleFromCallable;
    }

    private static final ApiResult IsEnabledMessage(String str, ApiResult apiResult) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 43;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(apiResult, "");
        ApiResult apiResultIsEnabledMessage = MigrationFlowKt.IsEnabledMessage(str, apiResult.getStatusCode(), Manual.INSTANCE);
        int i4 = Messages_gKt + 79;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 51 / 0;
        }
        return apiResultIsEnabledMessage;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = Messages_gKt + 39;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return singleSource;
    }

    private static final SingleSource WakelockPlusApi(XpTokenDinamoRegistration xpTokenDinamoRegistration, String str, ApiResult apiResult) {
        Single<ApiResult<SeedDinamo>> singleToggleMessageCompanion;
        int i = 2 % 2;
        int i2 = Messages_gKt + 123;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(xpTokenDinamoRegistration, "");
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(apiResult, "");
            singleToggleMessageCompanion = xpTokenDinamoRegistration.ToggleMessageCompanion((ApiResult<SeedDinamo>) apiResult, str);
            int i3 = 57 / 0;
        } else {
            Intrinsics.checkNotNullParameter(xpTokenDinamoRegistration, "");
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(apiResult, "");
            singleToggleMessageCompanion = xpTokenDinamoRegistration.ToggleMessageCompanion((ApiResult<SeedDinamo>) apiResult, str);
        }
        int i4 = IsEnabledMessage + 91;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return singleToggleMessageCompanion;
    }

    private static final SingleSource ICustomTabsCallback_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 101;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = Messages_gKt + 125;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return singleSource;
        }
        throw null;
    }

    private static final SingleSource ToggleMessage(final String str, XpTokenDinamoRegistration xpTokenDinamoRegistration, final ApiResult apiResult) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(xpTokenDinamoRegistration, "");
        Intrinsics.checkNotNullParameter(apiResult, "");
        Single single = xpTokenDinamoRegistration.IsEnabledMessageCompanion.ColorUtilsCompanion(new StoreAccountDevice(str, ((SeedDinamo) apiResult.getResult()).getDeviceId(), ((SeedDinamo) apiResult.getResult()).getSeed())).toSingle(new Callable() { // from class: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.XpTokenDinamoRegistration$$ExternalSyntheticLambda30
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 7;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                ApiResult apiResult2 = apiResult;
                if (i4 != 0) {
                    return XpTokenDinamoRegistration.ColorUtilsCompanion(apiResult2, str);
                }
                XpTokenDinamoRegistration.ColorUtilsCompanion(apiResult2, str);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i2 = IsEnabledMessage + 25;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return single;
    }

    private static final ApiResult WakelockPlusApi(ApiResult apiResult, String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(apiResult, "");
        Intrinsics.checkNotNullParameter(str, "");
        ApiResult apiResult2 = new ApiResult(apiResult.getStatusCode(), apiResult.getAuthorization(), SeedResultKt.IsEnabledMessageCompanion((SeedDinamo) apiResult.getResult(), str));
        int i2 = IsEnabledMessage + 31;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return apiResult2;
    }

    private static final SingleSource ICustomTabsCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = IsEnabledMessage + 101;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return singleSource;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda1(Object[] objArr) {
        XpTokenDinamoRegistration xpTokenDinamoRegistration = (XpTokenDinamoRegistration) objArr[0];
        String str = (String) objArr[1];
        ApiResult<SeedDinamo> apiResult = (ApiResult) objArr[2];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xpTokenDinamoRegistration, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(apiResult, "");
        Single<ApiResult<SeedDinamo>> singleToggleMessageCompanion = xpTokenDinamoRegistration.ToggleMessageCompanion(apiResult, str);
        int i4 = IsEnabledMessage + 111;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 64 / 0;
        }
        return singleToggleMessageCompanion;
    }

    private static final SingleSource ICustomTabsCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 9;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = IsEnabledMessage + 35;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return singleSource;
    }

    private static final SingleSource Messages_gKt(final String str, XpTokenDinamoRegistration xpTokenDinamoRegistration, final ApiResult apiResult) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(xpTokenDinamoRegistration, "");
        Intrinsics.checkNotNullParameter(apiResult, "");
        Single single = xpTokenDinamoRegistration.IsEnabledMessageCompanion.ColorUtilsCompanion(new StoreAccountDevice(str, ((SeedDinamo) apiResult.getResult()).getDeviceId(), ((SeedDinamo) apiResult.getResult()).getSeed())).toSingle(new Callable() { // from class: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.XpTokenDinamoRegistration$$ExternalSyntheticLambda20
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 97;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    XpTokenDinamoRegistration.ColorUtils(apiResult, str);
                    throw null;
                }
                ApiResult apiResultColorUtils = XpTokenDinamoRegistration.ColorUtils(apiResult, str);
                int i4 = ColorUtilsCompanion + 49;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return apiResultColorUtils;
            }
        });
        int i2 = IsEnabledMessage + 83;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return single;
    }

    private static final ApiResult WakelockPlusApiCompanion(ApiResult apiResult, String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(apiResult, "");
        Intrinsics.checkNotNullParameter(str, "");
        ApiResult apiResult2 = new ApiResult(apiResult.getStatusCode(), apiResult.getAuthorization(), SeedResultKt.IsEnabledMessageCompanion((SeedDinamo) apiResult.getResult(), str));
        int i2 = Messages_gKt + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return apiResult2;
    }

    private Single<ApiResult<Integer>> ColorUtils(final String p0, String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Single<ApiResult<Integer>> singleColorUtils = this.FlutterError.ColorUtils(p1);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.XpTokenDinamoRegistration$$ExternalSyntheticLambda23
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 75;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceToggleMessageCompanion = XpTokenDinamoRegistration.ToggleMessageCompanion(this.ColorUtilsCompanion, p0, (ApiResult) obj);
                int i5 = FlutterError + 11;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return singleSourceToggleMessageCompanion;
            }
        };
        Single singleFlatMap = singleColorUtils.flatMap(new Function() { // from class: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.XpTokenDinamoRegistration$$ExternalSyntheticLambda24
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 121;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 != 0) {
                    return XpTokenDinamoRegistration.CoroutineDebuggingKt(function12, obj);
                }
                XpTokenDinamoRegistration.CoroutineDebuggingKt(function12, obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap, "");
        int i2 = IsEnabledMessage + 43;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return singleFlatMap;
    }

    private static final SingleSource IEngagementSignalsCallbackStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 61;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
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

    private static final Boolean ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 119;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Boolean bool = Boolean.TRUE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Boolean bool2 = Boolean.TRUE;
        int i3 = Messages_gKt + 25;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return bool2;
    }

    private static final SingleSource ICustomTabsCallbackStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 113;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = IsEnabledMessage + 19;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return singleSource;
    }

    private static final SingleSource ColorUtils(XpTokenDinamoRegistration xpTokenDinamoRegistration, String str, CustomerOtp customerOtp) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 63;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xpTokenDinamoRegistration, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(customerOtp, "");
        Single<ApiResult<SeedDinamo>> singleIsEnabledMessageCompanion = xpTokenDinamoRegistration.FlutterError.IsEnabledMessageCompanion(str, customerOtp.getOtp());
        int i4 = IsEnabledMessage + 105;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return singleIsEnabledMessageCompanion;
    }

    private static final SingleSource ICustomTabsServiceStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = Messages_gKt + 25;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return singleSource;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final SingleSource Messages_gKt(XpTokenDinamoRegistration xpTokenDinamoRegistration, String str, ApiResult apiResult) {
        Single<ApiResult<SeedDinamo>> singleToggleMessageCompanion;
        int i = 2 % 2;
        int i2 = Messages_gKt + 83;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(xpTokenDinamoRegistration, "");
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(apiResult, "");
            singleToggleMessageCompanion = xpTokenDinamoRegistration.ToggleMessageCompanion((ApiResult<SeedDinamo>) apiResult, str);
            int i3 = 50 / 0;
        } else {
            Intrinsics.checkNotNullParameter(xpTokenDinamoRegistration, "");
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(apiResult, "");
            singleToggleMessageCompanion = xpTokenDinamoRegistration.ToggleMessageCompanion((ApiResult<SeedDinamo>) apiResult, str);
        }
        int i4 = Messages_gKt + 39;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return singleToggleMessageCompanion;
    }

    private static /* synthetic */ Object ArtificialStackFrames(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i3 = Messages_gKt + 77;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return singleSource;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        final XpTokenDinamoRegistration xpTokenDinamoRegistration = (XpTokenDinamoRegistration) objArr[0];
        final String str = (String) objArr[1];
        final String str2 = (String) objArr[2];
        int i = 2 % 2;
        Single singleColorUtils = OtpGenerator.DefaultImpls.ColorUtils(xpTokenDinamoRegistration.IsEnabledMessage, str);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.XpTokenDinamoRegistration$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 109;
                ColorUtils = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    XpTokenDinamoRegistration.ColorUtilsCompanion(this.IsEnabledMessageCompanion, str2, (CustomerOtp) obj);
                    throw null;
                }
                SingleSource singleSourceColorUtilsCompanion = XpTokenDinamoRegistration.ColorUtilsCompanion(this.IsEnabledMessageCompanion, str2, (CustomerOtp) obj);
                int i4 = ColorUtils + 101;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    return singleSourceColorUtilsCompanion;
                }
                obj2.hashCode();
                throw null;
            }
        };
        Single singleFlatMap = singleColorUtils.flatMap(new Function() { // from class: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.XpTokenDinamoRegistration$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 79;
                FlutterError = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    XpTokenDinamoRegistration.IsEnabledMessage(function1, obj);
                    obj2.hashCode();
                    throw null;
                }
                SingleSource singleSourceIsEnabledMessage = XpTokenDinamoRegistration.IsEnabledMessage(function1, obj);
                int i4 = FlutterError + 39;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return singleSourceIsEnabledMessage;
                }
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.XpTokenDinamoRegistration$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 103;
                ColorUtilsCompanion = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    obj2.hashCode();
                    throw null;
                }
                SingleSource singleSource = (SingleSource) XpTokenDinamoRegistration.FlutterError(-323926207, new Object[]{this.FlutterError, str, (ApiResult) obj}, 323926210, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage());
                int i4 = IsEnabledMessage + 117;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return singleSource;
                }
                throw null;
            }
        };
        Single singleFlatMap2 = singleFlatMap.flatMap(new Function() { // from class: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.XpTokenDinamoRegistration$$ExternalSyntheticLambda6
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 7;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceColorUtilsCompanion = XpTokenDinamoRegistration.ColorUtilsCompanion(function12, obj);
                int i5 = FlutterError + 101;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return singleSourceColorUtilsCompanion;
                }
                throw null;
            }
        });
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.XpTokenDinamoRegistration$$ExternalSyntheticLambda7
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 59;
                ColorUtilsCompanion = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    obj2.hashCode();
                    throw null;
                }
                SingleSource singleSource = (SingleSource) XpTokenDinamoRegistration.FlutterError(-1411961961, new Object[]{str, xpTokenDinamoRegistration, (ApiResult) obj}, 1411961961, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage());
                int i4 = ColorUtilsCompanion + 23;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return singleSource;
                }
                throw null;
            }
        };
        Single singleFlatMap3 = singleFlatMap2.flatMap(new Function() { // from class: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.XpTokenDinamoRegistration$$ExternalSyntheticLambda8
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 75;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceWakelockPlusApiCompanioncodec2 = XpTokenDinamoRegistration.WakelockPlusApiCompanioncodec2(function13, obj);
                int i5 = FlutterError + 37;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return singleSourceWakelockPlusApiCompanioncodec2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap3, "");
        int i2 = IsEnabledMessage + 89;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return singleFlatMap3;
        }
        throw null;
    }

    private static final SingleSource WakelockPlusApi(final String str, XpTokenDinamoRegistration xpTokenDinamoRegistration, final ApiResult apiResult) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(xpTokenDinamoRegistration, "");
        Intrinsics.checkNotNullParameter(apiResult, "");
        Single single = xpTokenDinamoRegistration.IsEnabledMessageCompanion.ColorUtilsCompanion(new StoreAccountDevice(str, ((SeedDinamo) apiResult.getResult()).getDeviceId(), ((SeedDinamo) apiResult.getResult()).getSeed())).toSingle(new Callable() { // from class: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.XpTokenDinamoRegistration$$ExternalSyntheticLambda21
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 35;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                ApiResult apiResult2 = (ApiResult) XpTokenDinamoRegistration.FlutterError(-1256534632, new Object[]{apiResult, str}, 1256534644, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage());
                int i5 = FlutterError + 97;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return apiResult2;
            }
        });
        int i2 = IsEnabledMessage + 85;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return single;
    }

    private static final ApiResult Messages_gKt(ApiResult apiResult, String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(apiResult, "");
        Intrinsics.checkNotNullParameter(str, "");
        ApiResult<MigrationFlow> apiResultColorUtilsCompanion = MigrationFlowKt.ColorUtilsCompanion(apiResult.getAuthorization(), apiResult.getStatusCode(), AutoMigration.INSTANCE, SeedResultKt.IsEnabledMessageCompanion((SeedDinamo) apiResult.getResult(), str));
        int i4 = Messages_gKt + 69;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return apiResultColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final SingleSource _BOUNDARY(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = IsEnabledMessage + 7;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 51 / 0;
        }
        return singleSource;
    }

    private static final SingleSource WakelockPlusApiCompanion(XpTokenDinamoRegistration xpTokenDinamoRegistration, String str, ApiResult apiResult) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xpTokenDinamoRegistration, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(apiResult, "");
        Single<ApiResult<SeedDinamo>> singleToggleMessageCompanion = xpTokenDinamoRegistration.ToggleMessageCompanion((ApiResult<SeedDinamo>) apiResult, str);
        int i4 = Messages_gKt + 81;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return singleToggleMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final Single<ApiResult<MigrationFlow>> IsEnabledMessageCompanion(final String p0, String p1) {
        int i = 2 % 2;
        Single<ApiResult<SeedDinamo>> singleColorUtilsCompanion = this.FlutterError.ColorUtilsCompanion(p1);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.XpTokenDinamoRegistration$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                SingleSource singleSourceColorUtilsCompanion;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 59;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    singleSourceColorUtilsCompanion = XpTokenDinamoRegistration.ColorUtilsCompanion(this.IsEnabledMessage, p0, (ApiResult) obj);
                    int i4 = 10 / 0;
                } else {
                    singleSourceColorUtilsCompanion = XpTokenDinamoRegistration.ColorUtilsCompanion(this.IsEnabledMessage, p0, (ApiResult) obj);
                }
                int i5 = IsEnabledMessageCompanion + 123;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return singleSourceColorUtilsCompanion;
            }
        };
        Single<R> singleFlatMap = singleColorUtilsCompanion.flatMap(new Function() { // from class: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.XpTokenDinamoRegistration$$ExternalSyntheticLambda11
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 105;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceWakelockPlusApiCompanion = XpTokenDinamoRegistration.WakelockPlusApiCompanion(function1, obj);
                int i5 = IsEnabledMessage + 43;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return singleSourceWakelockPlusApiCompanion;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.XpTokenDinamoRegistration$$ExternalSyntheticLambda22
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 79;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                String str = p0;
                if (i4 != 0) {
                    return XpTokenDinamoRegistration.ColorUtilsCompanion(str, this, (ApiResult) obj);
                }
                XpTokenDinamoRegistration.ColorUtilsCompanion(str, this, (ApiResult) obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single<ApiResult<MigrationFlow>> singleFlatMap2 = singleFlatMap.flatMap(new Function() { // from class: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.XpTokenDinamoRegistration$$ExternalSyntheticLambda33
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 5;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceToggleMessage = XpTokenDinamoRegistration.ToggleMessage(function12, obj);
                int i5 = ColorUtilsCompanion + 27;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return singleSourceToggleMessage;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap2, "");
        int i2 = IsEnabledMessage + 99;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return singleFlatMap2;
        }
        throw null;
    }

    private static final SingleSource _CREATION(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 27;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = Messages_gKt + 121;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return singleSource;
        }
        throw null;
    }

    private static final SingleSource FlutterError(final String str, XpTokenDinamoRegistration xpTokenDinamoRegistration, final ApiResult apiResult) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(xpTokenDinamoRegistration, "");
        Intrinsics.checkNotNullParameter(apiResult, "");
        Single single = xpTokenDinamoRegistration.IsEnabledMessageCompanion.ColorUtilsCompanion(new StoreAccountDevice(str, ((SeedDinamo) apiResult.getResult()).getDeviceId(), ((SeedDinamo) apiResult.getResult()).getSeed())).toSingle(new Callable() { // from class: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.XpTokenDinamoRegistration$$ExternalSyntheticLambda29
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 123;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                ApiResult apiResultFlutterError = XpTokenDinamoRegistration.FlutterError(apiResult, str);
                int i5 = ColorUtilsCompanion + 3;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 46 / 0;
                }
                return apiResultFlutterError;
            }
        });
        int i2 = IsEnabledMessage + 71;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return single;
    }

    private static final ApiResult IsEnabledMessage(ApiResult apiResult, String str) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 81;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(apiResult, "");
        Intrinsics.checkNotNullParameter(str, "");
        ApiResult<MigrationFlow> apiResultColorUtilsCompanion = MigrationFlowKt.ColorUtilsCompanion(apiResult.getAuthorization(), apiResult.getStatusCode(), AutoActivation.INSTANCE, SeedResultKt.IsEnabledMessageCompanion((SeedDinamo) apiResult.getResult(), str));
        int i4 = Messages_gKt + 55;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return apiResultColorUtilsCompanion;
        }
        throw null;
    }

    private static final SingleSource IEngagementSignalsCallback_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = IsEnabledMessage + 83;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return singleSource;
        }
        throw null;
    }

    private static final SingleSource IsEnabledMessage(XpTokenDinamoRegistration xpTokenDinamoRegistration, String str, String str2, String str3, String str4, ApiResult apiResult) {
        Single single;
        int i = 2 % 2;
        int i2 = Messages_gKt + 109;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(xpTokenDinamoRegistration, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(str3, "");
            Intrinsics.checkNotNullParameter(str4, "");
            Intrinsics.checkNotNullParameter(apiResult, "");
            single = (Single) FlutterError(-966643996, new Object[]{xpTokenDinamoRegistration, str, str2, str3, str4}, 966643998, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage());
            int i3 = 68 / 0;
        } else {
            Intrinsics.checkNotNullParameter(xpTokenDinamoRegistration, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(str3, "");
            Intrinsics.checkNotNullParameter(str4, "");
            Intrinsics.checkNotNullParameter(apiResult, "");
            single = (Single) FlutterError(-966643996, new Object[]{xpTokenDinamoRegistration, str, str2, str3, str4}, 966643998, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage());
        }
        int i4 = Messages_gKt + 119;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return single;
    }

    private static final SingleSource ICustomTabsServiceStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = Messages_gKt + 25;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return singleSource;
        }
        throw null;
    }

    private static final SingleSource IEngagementSignalsCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = IsEnabledMessage + 105;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return singleSource;
    }

    private static final SingleSource WakelockPlusApiCompanioncodec2(XpTokenDinamoRegistration xpTokenDinamoRegistration, String str, ApiResult apiResult) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(xpTokenDinamoRegistration, "");
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(apiResult, "");
            xpTokenDinamoRegistration.FlutterError.IsEnabledMessageCompanion(str);
            throw null;
        }
        Intrinsics.checkNotNullParameter(xpTokenDinamoRegistration, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(apiResult, "");
        Single<ApiResult<Integer>> singleIsEnabledMessageCompanion = xpTokenDinamoRegistration.FlutterError.IsEnabledMessageCompanion(str);
        int i3 = IsEnabledMessage + 51;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return singleIsEnabledMessageCompanion;
    }

    private static /* synthetic */ Object WakelockPlusApiCodec(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (SingleSource) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i3 = 54 / 0;
        return singleSource;
    }

    private static final SingleSource FlutterError(XpTokenDinamoRegistration xpTokenDinamoRegistration, String str, String str2, String str3, ApiResult apiResult) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xpTokenDinamoRegistration, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(apiResult, "");
        Single<ApiResult<EnrollResult>> singleIsEnabledMessageCompanion = xpTokenDinamoRegistration.FlutterError.IsEnabledMessageCompanion(str, xpTokenDinamoRegistration.ColorUtilsCompanion.ColorUtils(), str2, str3);
        int i4 = Messages_gKt + 125;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return singleIsEnabledMessageCompanion;
    }

    private static final SingleSource IsEnabledMessageCompanion(final XpTokenDinamoRegistration xpTokenDinamoRegistration, String str, final String str2, final String str3, final String str4, ApiResult apiResult) {
        Single<ApiResult<EnrollResult>> singleIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xpTokenDinamoRegistration, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(apiResult, "");
        if (StatusCodeHandlerKt.IsEnabledMessage(apiResult.getStatusCode())) {
            Single<ApiResult<Integer>> singleColorUtils = xpTokenDinamoRegistration.ColorUtils(str, str2);
            final Function1 function1 = new Function1() { // from class: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.XpTokenDinamoRegistration$$ExternalSyntheticLambda40
                private static int FlutterError = 1;
                private static int IsEnabledMessage;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = FlutterError + 113;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                    XpTokenDinamoRegistration xpTokenDinamoRegistration2 = this.ColorUtils;
                    if (i6 == 0) {
                        return XpTokenDinamoRegistration.IsEnabledMessageCompanion(xpTokenDinamoRegistration2, str2, (ApiResult) obj);
                    }
                    SingleSource singleSourceIsEnabledMessageCompanion = XpTokenDinamoRegistration.IsEnabledMessageCompanion(xpTokenDinamoRegistration2, str2, (ApiResult) obj);
                    int i7 = 13 / 0;
                    return singleSourceIsEnabledMessageCompanion;
                }
            };
            Single<R> singleFlatMap = singleColorUtils.flatMap(new Function() { // from class: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.XpTokenDinamoRegistration$$ExternalSyntheticLambda41
                private static int ColorUtils = 1;
                private static int FlutterError;

                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtils + 75;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                    SingleSource singleSourceWakelockPlusApiCodec = XpTokenDinamoRegistration.WakelockPlusApiCodec(function1, obj);
                    int i7 = ColorUtils + 119;
                    FlutterError = i7 % 128;
                    int i8 = i7 % 2;
                    return singleSourceWakelockPlusApiCodec;
                }
            });
            final Function1 function12 = new Function1() { // from class: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.XpTokenDinamoRegistration$$ExternalSyntheticLambda1
                private static int ColorUtils = 0;
                private static int WakelockPlusApi = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = WakelockPlusApi + 7;
                    ColorUtils = i5 % 128;
                    int i6 = i5 % 2;
                    XpTokenDinamoRegistration xpTokenDinamoRegistration2 = this.FlutterError;
                    if (i6 == 0) {
                        return XpTokenDinamoRegistration.IsEnabledMessage(xpTokenDinamoRegistration2, str3, str2, str4, (ApiResult) obj);
                    }
                    SingleSource singleSourceIsEnabledMessage = XpTokenDinamoRegistration.IsEnabledMessage(xpTokenDinamoRegistration2, str3, str2, str4, (ApiResult) obj);
                    int i7 = 78 / 0;
                    return singleSourceIsEnabledMessage;
                }
            };
            singleIsEnabledMessageCompanion = singleFlatMap.flatMap(new Function() { // from class: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.XpTokenDinamoRegistration$$ExternalSyntheticLambda2
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessage;

                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtilsCompanion + 25;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                    Function1 function13 = function12;
                    if (i6 == 0) {
                        return XpTokenDinamoRegistration.Messages_gKt(function13, obj);
                    }
                    XpTokenDinamoRegistration.Messages_gKt(function13, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            });
            Intrinsics.checkNotNull(singleIsEnabledMessageCompanion);
        } else {
            singleIsEnabledMessageCompanion = xpTokenDinamoRegistration.FlutterError.IsEnabledMessageCompanion(str3, xpTokenDinamoRegistration.ColorUtilsCompanion.ColorUtils(), str2, str4);
        }
        Single<ApiResult<EnrollResult>> single = singleIsEnabledMessageCompanion;
        int i4 = Messages_gKt + 89;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return single;
    }

    private final Single<ApiResult<SeedDinamo>> ToggleMessageCompanion(final ApiResult<SeedDinamo> p0, String p1) {
        int i = 2 % 2;
        Single<ApiResult<SeedDinamo>> single = this.IsEnabledMessageCompanion.FlutterError(p1).toSingle(new Callable() { // from class: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.XpTokenDinamoRegistration$$ExternalSyntheticLambda31
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 89;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                ApiResult apiResult = p0;
                if (i4 != 0) {
                    return XpTokenDinamoRegistration.IsEnabledMessage(apiResult);
                }
                XpTokenDinamoRegistration.IsEnabledMessage(apiResult);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(single, "");
        int i2 = Messages_gKt + 115;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return single;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanioncodec2(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 81;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceICustomTabsService = ICustomTabsService(function1, obj);
        if (i3 != 0) {
            int i4 = 90 / 0;
        }
        return singleSourceICustomTabsService;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        ApiResult apiResult = (ApiResult) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ApiResult apiResultMessages_gKt = Messages_gKt(apiResult, str);
        int i4 = Messages_gKt + 45;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return apiResultMessages_gKt;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 117;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceICustomTabsServiceStubProxy = ICustomTabsServiceStubProxy(function1, obj);
        if (i3 != 0) {
            int i4 = 41 / 0;
        }
        return singleSourceICustomTabsServiceStubProxy;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        String str = (String) objArr[0];
        ApiResult apiResult = (ApiResult) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(str, apiResult);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ApiResult apiResultFlutterError = FlutterError(str, apiResult);
        int i3 = IsEnabledMessage + 13;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return apiResultFlutterError;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        String str = (String) objArr[0];
        XpTokenDinamoRegistration xpTokenDinamoRegistration = (XpTokenDinamoRegistration) objArr[1];
        ApiResult apiResult = (ApiResult) objArr[2];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return ToggleMessage(str, xpTokenDinamoRegistration, apiResult);
        }
        ToggleMessage(str, xpTokenDinamoRegistration, apiResult);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        String str = (String) objArr[0];
        XpTokenDinamoRegistration xpTokenDinamoRegistration = (XpTokenDinamoRegistration) objArr[1];
        ApiResult apiResult = (ApiResult) objArr[2];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceMessages_gKt = Messages_gKt(str, xpTokenDinamoRegistration, apiResult);
        int i4 = IsEnabledMessage + 29;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 57 / 0;
        }
        return singleSourceMessages_gKt;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        XpTokenDinamoRegistration xpTokenDinamoRegistration = (XpTokenDinamoRegistration) objArr[0];
        String str = (String) objArr[1];
        ApiResult apiResult = (ApiResult) objArr[2];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return Messages_gKt(xpTokenDinamoRegistration, str, apiResult);
        }
        Messages_gKt(xpTokenDinamoRegistration, str, apiResult);
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        String str = (String) objArr[0];
        XpTokenDinamoRegistration xpTokenDinamoRegistration = (XpTokenDinamoRegistration) objArr[1];
        ApiResult apiResult = (ApiResult) objArr[2];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            WakelockPlusApi(str, xpTokenDinamoRegistration, apiResult);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SingleSource singleSourceWakelockPlusApi = WakelockPlusApi(str, xpTokenDinamoRegistration, apiResult);
        int i3 = IsEnabledMessage + 71;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return singleSourceWakelockPlusApi;
    }

    private static final ApiResult WakelockPlusApi(ApiResult apiResult) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(apiResult, "");
        int i4 = IsEnabledMessage + 55;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return apiResult;
    }

    private static final ApiResult FlutterError(ApiResult apiResult) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(apiResult, "");
        int i4 = IsEnabledMessage + 43;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return apiResult;
    }

    private static final SingleSource WakelockPlusApiCompanionExternalSyntheticLambda1(XpTokenDinamoRegistration xpTokenDinamoRegistration, String str, ApiResult apiResult) {
        return (SingleSource) FlutterError(-1056311098, new Object[]{xpTokenDinamoRegistration, str, apiResult}, 1056311107, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage());
    }

    private static final SingleSource IEngagementSignalsCallbackDefault(Function1 function1, Object obj) {
        return (SingleSource) FlutterError(923405331, new Object[]{function1, obj}, -923405316, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage());
    }

    private final Single<ApiResult<EnrollResult>> FlutterError(String p0, String p1, String p2, String p3) {
        return (Single) FlutterError(-966643996, new Object[]{this, p0, p1, p2, p3}, 966643998, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage());
    }

    private static final SingleSource ICustomTabsService_Parcel(Function1 function1, Object obj) {
        return (SingleSource) FlutterError(-817726941, new Object[]{function1, obj}, 817726955, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage());
    }

    private final Single<ApiResult<MigrationFlow>> ColorUtilsCompanion(String p0, String p1) {
        return (Single) FlutterError(-1044925404, new Object[]{this, p0, p1}, 1044925412, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage());
    }

    private static final SingleSource ICustomTabsServiceDefault(Function1 function1, Object obj) {
        return (SingleSource) FlutterError(855078077, new Object[]{function1, obj}, -855078076, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage());
    }

    private static final SingleSource ColorUtils(XpTokenDinamoRegistration xpTokenDinamoRegistration, String str, String str2, Pair pair) {
        return (SingleSource) FlutterError(1509681301, new Object[]{xpTokenDinamoRegistration, str, str2, pair}, -1509681296, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage());
    }

    private static final SingleSource ToggleMessage(XpTokenDinamoRegistration xpTokenDinamoRegistration, String str, ApiResult apiResult) {
        return (SingleSource) FlutterError(352114213, new Object[]{xpTokenDinamoRegistration, str, apiResult}, -352114197, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage());
    }

    public static /* synthetic */ SingleSource CoroutineDebuggingKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIEngagementSignalsCallbackStubProxy = IEngagementSignalsCallbackStubProxy(function1, obj);
        int i4 = IsEnabledMessage + 65;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 21 / 0;
        }
        return singleSourceIEngagementSignalsCallbackStubProxy;
    }

    public static /* synthetic */ SingleSource WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSource = (SingleSource) FlutterError(-817726941, new Object[]{function1, obj}, 817726955, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage());
        int i4 = Messages_gKt + 103;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return singleSource;
    }

    public static /* synthetic */ ApiResult IsEnabledMessage(ApiResult apiResult) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ApiResult apiResultWakelockPlusApi = WakelockPlusApi(apiResult);
        int i4 = Messages_gKt + 5;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return apiResultWakelockPlusApi;
        }
        throw null;
    }

    public static /* synthetic */ SingleSource IsEnabledMessageCompanion(String str, XpTokenDinamoRegistration xpTokenDinamoRegistration, ApiResult apiResult) {
        return (SingleSource) FlutterError(-1184312624, new Object[]{str, xpTokenDinamoRegistration, apiResult}, 1184312631, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage());
    }

    public static /* synthetic */ SingleSource ToggleMessageCompanion(XpTokenDinamoRegistration xpTokenDinamoRegistration, String str, ApiResult apiResult) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 105;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return (SingleSource) FlutterError(-1056311098, new Object[]{xpTokenDinamoRegistration, str, apiResult}, 1056311107, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage());
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(XpTokenDinamoRegistration xpTokenDinamoRegistration, String str, String str2, String str3, ApiResult apiResult) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 65;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceFlutterError = FlutterError(xpTokenDinamoRegistration, str, str2, str3, apiResult);
        int i4 = IsEnabledMessage + 119;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceFlutterError;
    }

    public static /* synthetic */ SingleSource WakelockPlusApiCodec(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIEngagementSignalsCallback = IEngagementSignalsCallback(function1, obj);
        if (i3 != 0) {
            int i4 = 33 / 0;
        }
        return singleSourceIEngagementSignalsCallback;
    }

    public static /* synthetic */ ApiResult IsEnabledMessageCompanion(String str, ApiResult apiResult) {
        return (ApiResult) FlutterError(1522466078, new Object[]{str, apiResult}, -1522466068, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage());
    }

    public static /* synthetic */ ApiResult FlutterError(String str, ApiResult apiResult, MigrateStatus migrateStatus) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ApiResult apiResultIsEnabledMessageCompanion = IsEnabledMessageCompanion(str, apiResult, migrateStatus);
        if (i3 != 0) {
            int i4 = 93 / 0;
        }
        int i5 = IsEnabledMessage + 97;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return apiResultIsEnabledMessageCompanion;
    }

    public static /* synthetic */ ApiResult IsEnabledMessageCompanion(ApiResult apiResult, String str) {
        return (ApiResult) FlutterError(-1256534632, new Object[]{apiResult, str}, 1256534644, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage());
    }

    public static /* synthetic */ SingleSource WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        return (SingleSource) FlutterError(-645388723, new Object[]{function1, obj}, 645388734, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage());
    }

    public static /* synthetic */ ApiResult FlutterError(ApiResult apiResult, String str) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 41;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ApiResult apiResultIsEnabledMessage = IsEnabledMessage(apiResult, str);
        if (i3 != 0) {
            int i4 = 90 / 0;
        }
        return apiResultIsEnabledMessage;
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(XpTokenDinamoRegistration xpTokenDinamoRegistration, String str, String str2, Pair pair) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        SingleSource singleSource = (SingleSource) FlutterError(1509681301, new Object[]{xpTokenDinamoRegistration, str, str2, pair}, -1509681296, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage());
        int i3 = IsEnabledMessage + 5;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return singleSource;
    }

    public static /* synthetic */ SingleSource ArtificialStackFrames(Function1 function1, Object obj) {
        return (SingleSource) FlutterError(-1122730569, new Object[]{function1, obj}, 1122730582, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage());
    }

    public static /* synthetic */ Boolean IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolColorUtils = ColorUtils();
        int i4 = Messages_gKt + 71;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 92 / 0;
        }
        return boolColorUtils;
    }

    public static /* synthetic */ ApiResult ColorUtilsCompanion(ApiResult apiResult, String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ApiResult apiResultWakelockPlusApi = WakelockPlusApi(apiResult, str);
        int i4 = IsEnabledMessage + 23;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 7 / 0;
        }
        return apiResultWakelockPlusApi;
    }

    public static /* synthetic */ SingleSource ColorUtils(String str, XpTokenDinamoRegistration xpTokenDinamoRegistration, ApiResult apiResult) {
        return (SingleSource) FlutterError(-595865794, new Object[]{str, xpTokenDinamoRegistration, apiResult}, 595865800, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage());
    }

    public static /* synthetic */ SingleSource WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 65;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return (SingleSource) FlutterError(855078077, new Object[]{function1, obj}, -855078076, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage());
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(String str, XpTokenDinamoRegistration xpTokenDinamoRegistration, ApiResult apiResult) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceFlutterError = FlutterError(str, xpTokenDinamoRegistration, apiResult);
        int i4 = Messages_gKt + 71;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceFlutterError;
    }

    public static /* synthetic */ SingleSource WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceICustomTabsCallbackDefault = ICustomTabsCallbackDefault(function1, obj);
        if (i3 == 0) {
            int i4 = 89 / 0;
        }
        return singleSourceICustomTabsCallbackDefault;
    }

    public static /* synthetic */ SingleSource ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 101;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceICustomTabsCallbackStub = ICustomTabsCallbackStub(function1, obj);
        int i4 = IsEnabledMessage + 59;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return singleSourceICustomTabsCallbackStub;
        }
        throw null;
    }

    public static /* synthetic */ SingleSource WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSource_BOUNDARY = _BOUNDARY(function1, obj);
        int i4 = IsEnabledMessage + 63;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 55 / 0;
        }
        return singleSource_BOUNDARY;
    }

    public static /* synthetic */ SingleSource FlutterError(XpTokenDinamoRegistration xpTokenDinamoRegistration, String str, ApiResult apiResult) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSource = (SingleSource) FlutterError(352114213, new Object[]{xpTokenDinamoRegistration, str, apiResult}, -352114197, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage());
        int i4 = Messages_gKt + 117;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return singleSource;
    }

    public static /* synthetic */ SingleSource ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            _CREATION(function1, obj);
            throw null;
        }
        SingleSource singleSource_CREATION = _CREATION(function1, obj);
        int i3 = IsEnabledMessage + 125;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            return singleSource_CREATION;
        }
        throw null;
    }

    public static /* synthetic */ SingleSource Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        SingleSource singleSource = (SingleSource) FlutterError(923405331, new Object[]{function1, obj}, -923405316, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage());
        int i3 = Messages_gKt + 37;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return singleSource;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return ICustomTabsServiceStub(function1, obj);
        }
        ICustomTabsServiceStub(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleSource IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 55;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            ICustomTabsCallback_Parcel(function1, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        SingleSource singleSourceICustomTabsCallback_Parcel = ICustomTabsCallback_Parcel(function1, obj);
        int i3 = IsEnabledMessage + 125;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 60 / 0;
        }
        return singleSourceICustomTabsCallback_Parcel;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(XpTokenDinamoRegistration xpTokenDinamoRegistration, String str, CustomerOtp customerOtp) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 65;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(xpTokenDinamoRegistration, str, customerOtp);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SingleSource singleSourceColorUtils = ColorUtils(xpTokenDinamoRegistration, str, customerOtp);
        int i3 = IsEnabledMessage + 55;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return singleSourceColorUtils;
    }

    public static /* synthetic */ SingleSource ColorUtils(XpTokenDinamoRegistration xpTokenDinamoRegistration, String str, ApiResult apiResult) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceWakelockPlusApi = WakelockPlusApi(xpTokenDinamoRegistration, str, apiResult);
        int i4 = IsEnabledMessage + 27;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceWakelockPlusApi;
    }

    public static /* synthetic */ SingleSource ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 81;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIEngagementSignalsCallback_Parcel = IEngagementSignalsCallback_Parcel(function1, obj);
        int i4 = Messages_gKt + 77;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return singleSourceIEngagementSignalsCallback_Parcel;
        }
        throw null;
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(String str, XpTokenDinamoRegistration xpTokenDinamoRegistration, ApiResult apiResult) {
        return (SingleSource) FlutterError(-1411961961, new Object[]{str, xpTokenDinamoRegistration, apiResult}, 1411961961, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage());
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 7;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceICustomTabsCallbackStubProxy = ICustomTabsCallbackStubProxy(function1, obj);
        if (i3 != 0) {
            int i4 = 16 / 0;
        }
        return singleSourceICustomTabsCallbackStubProxy;
    }

    public static /* synthetic */ ApiResult ColorUtils(String str, ApiResult apiResult) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ApiResult apiResultIsEnabledMessage = IsEnabledMessage(str, apiResult);
        if (i3 != 0) {
            int i4 = 41 / 0;
        }
        int i5 = IsEnabledMessage + 81;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            return apiResultIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleSource IsEnabledMessageCompanion(ApiResult apiResult) {
        return (SingleSource) FlutterError(-1114398453, new Object[]{apiResult}, 1114398457, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage());
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(XpTokenDinamoRegistration xpTokenDinamoRegistration, String str, ApiResult apiResult) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceWakelockPlusApiCompanion = WakelockPlusApiCompanion(xpTokenDinamoRegistration, str, apiResult);
        int i4 = IsEnabledMessage + 9;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return singleSourceWakelockPlusApiCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleSource FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 87;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return ICustomTabsCallback(function1, obj);
        }
        ICustomTabsCallback(function1, obj);
        throw null;
    }

    public static /* synthetic */ SingleSource IsEnabledMessageCompanion(XpTokenDinamoRegistration xpTokenDinamoRegistration, String str, ApiResult apiResult) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2(xpTokenDinamoRegistration, str, apiResult);
        int i4 = Messages_gKt + 117;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return singleSourceWakelockPlusApiCompanioncodec2;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(XpTokenDinamoRegistration xpTokenDinamoRegistration, String str, String str2, String str3, String str4, ApiResult apiResult) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessage = IsEnabledMessage(xpTokenDinamoRegistration, str, str2, str3, str4, apiResult);
        int i4 = Messages_gKt + 119;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceIsEnabledMessage;
    }

    public static /* synthetic */ SingleSource FlutterError(XpTokenDinamoRegistration xpTokenDinamoRegistration, String str, String str2, String str3, String str4, ApiResult apiResult) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(xpTokenDinamoRegistration, str, str2, str3, str4, apiResult);
        }
        IsEnabledMessageCompanion(xpTokenDinamoRegistration, str, str2, str3, str4, apiResult);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ ApiResult ColorUtils(ApiResult apiResult, String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ApiResult apiResultWakelockPlusApiCompanion = WakelockPlusApiCompanion(apiResult, str);
        int i4 = IsEnabledMessage + 67;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return apiResultWakelockPlusApiCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(XpTokenDinamoRegistration xpTokenDinamoRegistration, String str, ApiResult apiResult) {
        return (SingleSource) FlutterError(-323926207, new Object[]{xpTokenDinamoRegistration, str, apiResult}, 323926210, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage());
    }

    public static /* synthetic */ ApiResult ColorUtils(ApiResult apiResult) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 97;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(apiResult);
        }
        FlutterError(apiResult);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
