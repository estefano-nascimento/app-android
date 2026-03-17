package br.com.xpinc.login.tokenlegacy.registration.dinamo.domain;

import br.com.xpinc.login.tokenlegacy.core.data.model.ApiRequestKt;
import br.com.xpinc.login.tokenlegacy.core.data.model.TokenActivationRequestKt;
import br.com.xpinc.login.tokenlegacy.core.domain.XpClientAuthorizationCache;
import br.com.xpinc.login.tokenlegacy.core.library.retrofit.StatusCodeHandlerKt;
import br.com.xpinc.login.tokenlegacy.registration.dinamo.data.model.EnrollResponse;
import br.com.xpinc.login.tokenlegacy.registration.dinamo.data.model.SeedDinamoResponse;
import br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.EnrollResult;
import br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.EnrollResultKt;
import br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.SeedDinamo;
import br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.SeedDinamoKt;
import br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.TokenEnabledStatusKt;
import br.com.xpinc.login.tokenlegacy.registration.model.ApiResult;
import br.com.xpinc.login.tokenlegacy.registration.model.ApiResultKt;
import br.com.xpinc.login.tokenlegacy.registration.model.EnrollDataException;
import br.com.xpinc.login.tokenlegacy.registration.model.InvalidAccountNumberException;
import br.com.xpinc.login.tokenlegacy.registration.model.RegistrationExceptionsKt;
import br.com.xpinc.login.tokenlegacy.registration.model.TokenNotCreatedException;
import br.com.xpinc.login.tokenlegacy.registration.model.TokenNotFoundOrPjException;
import br.com.xpinc.login.tokenlegacy.registration.model.WrongAutoActivateException;
import br.com.xpinc.login.tokenlegacy.registration.model.WrongSmsCodeException;
import br.com.xpinc.mobile.commons.environment.Environments;
import com.google.android.material.internal.NavigationMenuPresenter;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ=\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\n0\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\u0012J#\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\rJ+\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\n0\t2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\u0015J#\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\n0\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\rR\u0014\u0010\u0018\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0019R\u0016\u0010\u0016\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u001a"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/DinamoRegistrationInteractorImpl;", "Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/DinamoRegistrationInteractor;", "Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/DinamoRegistrationRepository;", "p0", "Lbr/com/xpinc/login/tokenlegacy/core/domain/XpClientAuthorizationCache;", "p1", "<init>", "(Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/DinamoRegistrationRepository;Lbr/com/xpinc/login/tokenlegacy/core/domain/XpClientAuthorizationCache;)V", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/login/tokenlegacy/registration/model/ApiResult;", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/mobile/commons/environment/Environments;", "p2", "p3", "Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/EnrollResult;", "(Ljava/lang/String;Lbr/com/xpinc/mobile/commons/environment/Environments;Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "ColorUtils", "Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/SeedDinamo;", "(Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "ColorUtilsCompanion", "Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/DinamoRegistrationRepository;", "FlutterError", "Lbr/com/xpinc/login/tokenlegacy/core/domain/XpClientAuthorizationCache;", "I"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DinamoRegistrationInteractorImpl implements DinamoRegistrationInteractor {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final XpClientAuthorizationCache ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final DinamoRegistrationRepository FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private int ColorUtilsCompanion;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~i;
        int i9 = ~(i7 | i8);
        int i10 = ~((~i4) | i5);
        int i11 = i9 | i10 | (~(i5 | i));
        int i12 = (~(i | i4)) | (~(i7 | i4));
        int i13 = i8 | i10;
        int i14 = i4 + i5 + i2 + (793188503 * i6) + (2090109681 * i3);
        int i15 = i14 * i14;
        int i16 = (837707615 * i4) + 1286602752 + ((-1676358574) * i5) + (i11 * (-838022063)) + (1676044126 * i12) + ((-838022063) * i13) + ((-838336512) * i2) + (1186463744 * i6) + (1166540800 * i3) + ((-1956446208) * i15);
        int i17 = ((i4 * 1389925299) - 652765764) + (i5 * 1389927018) + (i11 * 573) + (i12 * (-1146)) + (i13 * 573) + (i2 * 1389926445) + (i6 * (-1551828341)) + (i3 * (-2047638435)) + (i15 * 1214709760);
        switch (i16 + (i17 * i17 * 445972480)) {
            case 1:
                return IsEnabledMessage(objArr);
            case 2:
                return IsEnabledMessageCompanion(objArr);
            case 3:
                Function1 function1 = (Function1) objArr[0];
                Object obj = objArr[1];
                int i18 = 2 % 2;
                int i19 = IsEnabledMessage + 71;
                IsEnabledMessageCompanion = i19 % 128;
                int i20 = i19 % 2;
                ApiResult apiResultWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
                int i21 = IsEnabledMessage + 109;
                IsEnabledMessageCompanion = i21 % 128;
                int i22 = i21 % 2;
                return apiResultWakelockPlusApiCompanionExternalSyntheticLambda0;
            case 4:
                Response response = (Response) objArr[0];
                int i23 = 2 % 2;
                int i24 = IsEnabledMessage + 79;
                IsEnabledMessageCompanion = i24 % 128;
                int i25 = i24 % 2;
                Intrinsics.checkNotNullParameter(response, "");
                ApiResult apiResultColorUtilsCompanion = ApiResultKt.ColorUtilsCompanion(response, EnrollResultKt.IsEnabledMessageCompanion(response));
                int i26 = IsEnabledMessage + 25;
                IsEnabledMessageCompanion = i26 % 128;
                int i27 = i26 % 2;
                return apiResultColorUtilsCompanion;
            case 5:
                return ColorUtils(objArr);
            case 6:
                return ColorUtilsCompanion(objArr);
            case 7:
                return WakelockPlusApiCompanion(objArr);
            case 8:
                final DinamoRegistrationInteractorImpl dinamoRegistrationInteractorImpl = (DinamoRegistrationInteractorImpl) objArr[0];
                String str = (String) objArr[1];
                int i28 = 2 % 2;
                Intrinsics.checkNotNullParameter(str, "");
                dinamoRegistrationInteractorImpl.ColorUtils.ColorUtilsCompanion(str);
                Single<Response<SeedDinamoResponse>> singleColorUtils = dinamoRegistrationInteractorImpl.FlutterError.ColorUtils(ApiRequestKt.FlutterError());
                final Function1 function12 = new Function1() { // from class: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractorImpl$$ExternalSyntheticLambda5
                    private static int FlutterError = 0;
                    private static int IsEnabledMessage = 1;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) throws Throwable {
                        int i29 = 2 % 2;
                        int i30 = IsEnabledMessage + 101;
                        FlutterError = i30 % 128;
                        int i31 = i30 % 2;
                        ApiResult apiResultColorUtils = DinamoRegistrationInteractorImpl.ColorUtils(this.ColorUtils, (Response) obj2);
                        int i32 = FlutterError + 23;
                        IsEnabledMessage = i32 % 128;
                        int i33 = i32 % 2;
                        return apiResultColorUtils;
                    }
                };
                SingleSource map = singleColorUtils.map(new Function() { // from class: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractorImpl$$ExternalSyntheticLambda6
                    private static int ColorUtils = 0;
                    private static int IsEnabledMessage = 1;

                    @Override // io.reactivex.functions.Function
                    public final Object apply(Object obj2) {
                        int i29 = 2 % 2;
                        int i30 = IsEnabledMessage + 117;
                        ColorUtils = i30 % 128;
                        int i31 = i30 % 2;
                        ApiResult apiResultWakelockPlusApiCompanion = DinamoRegistrationInteractorImpl.WakelockPlusApiCompanion(function12, obj2);
                        int i32 = ColorUtils + 43;
                        IsEnabledMessage = i32 % 128;
                        if (i32 % 2 == 0) {
                            int i33 = 65 / 0;
                        }
                        return apiResultWakelockPlusApiCompanion;
                    }
                });
                Intrinsics.checkNotNullExpressionValue(map, "");
                int i29 = IsEnabledMessageCompanion + 29;
                IsEnabledMessage = i29 % 128;
                int i30 = i29 % 2;
                return map;
            case 9:
                return ToggleMessage(objArr);
            default:
                return FlutterError(objArr);
        }
    }

    @Inject
    public DinamoRegistrationInteractorImpl(DinamoRegistrationRepository dinamoRegistrationRepository, XpClientAuthorizationCache xpClientAuthorizationCache) {
        Intrinsics.checkNotNullParameter(dinamoRegistrationRepository, "");
        Intrinsics.checkNotNullParameter(xpClientAuthorizationCache, "");
        this.FlutterError = dinamoRegistrationRepository;
        this.ColorUtils = xpClientAuthorizationCache;
    }

    private static final ApiResult ICustomTabsCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ApiResult apiResult = (ApiResult) function1.invoke(obj);
        int i3 = IsEnabledMessageCompanion + 43;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return apiResult;
        }
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractor
    public final Single<ApiResult<Integer>> IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils.ColorUtilsCompanion(p0);
        Single<Response<ResponseBody>> singleIsEnabledMessage = this.FlutterError.IsEnabledMessage(ApiRequestKt.FlutterError());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractorImpl$$ExternalSyntheticLambda20
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws Throwable {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 107;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                ApiResult apiResultColorUtils = DinamoRegistrationInteractorImpl.ColorUtils((Response) obj);
                int i5 = IsEnabledMessage + 37;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return apiResultColorUtils;
            }
        };
        Single map = singleIsEnabledMessage.map(new Function() { // from class: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractorImpl$$ExternalSyntheticLambda21
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 99;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                ApiResult apiResult = (ApiResult) DinamoRegistrationInteractorImpl.ColorUtilsCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 604298939, new Object[]{function1, obj}, -604298934, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
                int i5 = ColorUtilsCompanion + 21;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return apiResult;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessage + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final ApiResult WakelockPlusApi(Response response) throws Throwable {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(response, "");
            StatusCodeHandlerKt.ColorUtilsCompanion(response.rawResponse.code());
            throw null;
        }
        Intrinsics.checkNotNullParameter(response, "");
        if (StatusCodeHandlerKt.ColorUtilsCompanion(response.rawResponse.code()) || StatusCodeHandlerKt.IsEnabledMessage(response.rawResponse.code())) {
            ApiResult apiResultColorUtilsCompanion = ApiResultKt.ColorUtilsCompanion(response, Integer.valueOf(response.rawResponse.code()));
            int i3 = IsEnabledMessage + 105;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 40 / 0;
            }
            return apiResultColorUtilsCompanion;
        }
        int i5 = IsEnabledMessage + 115;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        if (StatusCodeHandlerKt.IsEnabledMessageCompanion(response.rawResponse.code())) {
            throw new TokenNotFoundOrPjException(response.rawResponse.code());
        }
        throw RegistrationExceptionsKt.FlutterError(response.rawResponse.code());
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        int iIntValue = ((Number) objArr[0]).intValue();
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            StatusCodeHandlerKt.FlutterError(iIntValue);
            throw null;
        }
        if (StatusCodeHandlerKt.FlutterError(iIntValue)) {
            return new EnrollDataException(iIntValue);
        }
        if (StatusCodeHandlerKt.IsEnabledMessageCompanion(iIntValue)) {
            return new TokenNotFoundOrPjException(iIntValue);
        }
        Throwable thFlutterError = RegistrationExceptionsKt.FlutterError(iIntValue);
        int i3 = IsEnabledMessageCompanion + 77;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return thFlutterError;
    }

    private static final ApiResult ICustomTabsServiceDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ApiResult apiResult = (ApiResult) function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 67;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return apiResult;
    }

    private static final SingleSource ICustomTabsCallback_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i3 = IsEnabledMessage + 43;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 82 / 0;
        }
        return singleSource;
    }

    @Override // br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractor
    public final Single<ApiResult<EnrollResult>> IsEnabledMessageCompanion(final String p0, final Environments p1, final String p2, final String p3) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Intrinsics.checkNotNullParameter(p3, "");
        this.ColorUtils.ColorUtilsCompanion(p2);
        Single<Response<EnrollResponse>> singleColorUtils = this.FlutterError.ColorUtils(p0, ApiRequestKt.FlutterError(), p3);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractorImpl$$ExternalSyntheticLambda7
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 33;
                IsEnabledMessageCompanion = i3 % 128;
                Response response = (Response) obj;
                if (i3 % 2 == 0) {
                    return DinamoRegistrationInteractorImpl.FlutterError(response);
                }
                DinamoRegistrationInteractorImpl.FlutterError(response);
                throw null;
            }
        };
        Single<R> map = singleColorUtils.map(new Function() { // from class: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractorImpl$$ExternalSyntheticLambda8
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 103;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                ApiResult apiResultWakelockPlusApi = DinamoRegistrationInteractorImpl.WakelockPlusApi(function1, obj);
                int i5 = ColorUtils + 27;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return apiResultWakelockPlusApi;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractorImpl$$ExternalSyntheticLambda9
            private static int Messages_gKt = 1;
            private static int ToggleMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ToggleMessageCompanion + 113;
                Messages_gKt = i3 % 128;
                if (i3 % 2 != 0) {
                    return DinamoRegistrationInteractorImpl.ColorUtilsCompanion(this.ColorUtils, p2, p0, p1, p3, (ApiResult) obj);
                }
                DinamoRegistrationInteractorImpl.ColorUtilsCompanion(this.ColorUtils, p2, p0, p1, p3, (ApiResult) obj);
                throw null;
            }
        };
        Single<ApiResult<EnrollResult>> singleFlatMap = map.flatMap(new Function() { // from class: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractorImpl$$ExternalSyntheticLambda10
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 101;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceWakelockPlusApiCodec = DinamoRegistrationInteractorImpl.WakelockPlusApiCodec(function12, obj);
                int i5 = ColorUtilsCompanion + 15;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 65 / 0;
                }
                return singleSourceWakelockPlusApiCodec;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap, "");
        int i2 = IsEnabledMessage + 19;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return singleFlatMap;
        }
        throw null;
    }

    private static final SingleSource ICustomTabsCallbackStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i3 = IsEnabledMessageCompanion + 5;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return singleSource;
        }
        throw null;
    }

    private static final SingleSource ColorUtils(DinamoRegistrationInteractorImpl dinamoRegistrationInteractorImpl, String str, ApiResult apiResult) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dinamoRegistrationInteractorImpl, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(apiResult, "");
        Single<ApiResult<Integer>> singleIsEnabledMessageCompanion = dinamoRegistrationInteractorImpl.IsEnabledMessageCompanion(str);
        int i4 = IsEnabledMessage + 59;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleIsEnabledMessageCompanion;
    }

    private static final SingleSource ICustomTabsCallbackStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = IsEnabledMessage + 93;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleSource;
    }

    private static final SingleSource FlutterError(DinamoRegistrationInteractorImpl dinamoRegistrationInteractorImpl, String str, Environments environments, String str2, String str3, ApiResult apiResult) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(dinamoRegistrationInteractorImpl, "");
            Intrinsics.checkNotNullParameter(environments, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(str3, "");
            Intrinsics.checkNotNullParameter(apiResult, "");
            return dinamoRegistrationInteractorImpl.IsEnabledMessageCompanion(str, environments, str2, str3);
        }
        Intrinsics.checkNotNullParameter(dinamoRegistrationInteractorImpl, "");
        Intrinsics.checkNotNullParameter(environments, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(apiResult, "");
        dinamoRegistrationInteractorImpl.IsEnabledMessageCompanion(str, environments, str2, str3);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final SingleSource FlutterError(final DinamoRegistrationInteractorImpl dinamoRegistrationInteractorImpl, final String str, final String str2, final Environments environments, final String str3, ApiResult apiResult) {
        Single singleError;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dinamoRegistrationInteractorImpl, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(environments, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(apiResult, "");
        if (StatusCodeHandlerKt.ColorUtilsCompanion(apiResult.getStatusCode())) {
            dinamoRegistrationInteractorImpl.ColorUtilsCompanion = 0;
            singleError = Single.just(apiResult);
        } else {
            Throwable th = (Throwable) ColorUtilsCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -2106463038, new Object[]{Integer.valueOf(apiResult.getStatusCode())}, 2106463040, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
            if (!(th instanceof EnrollDataException)) {
                singleError = Single.error(th);
            } else {
                int i4 = dinamoRegistrationInteractorImpl.ColorUtilsCompanion;
                if (i4 <= 0) {
                    dinamoRegistrationInteractorImpl.ColorUtilsCompanion = i4 + 1;
                    Single<ApiResult<Integer>> singleColorUtils = dinamoRegistrationInteractorImpl.ColorUtils(str);
                    final Function1 function1 = new Function1() { // from class: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractorImpl$$ExternalSyntheticLambda16
                        private static int ColorUtils = 0;
                        private static int ColorUtilsCompanion = 1;

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            int i5 = 2 % 2;
                            int i6 = ColorUtils + 51;
                            ColorUtilsCompanion = i6 % 128;
                            if (i6 % 2 == 0) {
                                DinamoRegistrationInteractorImpl.ColorUtilsCompanion(this.IsEnabledMessageCompanion, str, (ApiResult) obj);
                                Object obj2 = null;
                                obj2.hashCode();
                                throw null;
                            }
                            SingleSource singleSourceColorUtilsCompanion = DinamoRegistrationInteractorImpl.ColorUtilsCompanion(this.IsEnabledMessageCompanion, str, (ApiResult) obj);
                            int i7 = ColorUtilsCompanion + 11;
                            ColorUtils = i7 % 128;
                            if (i7 % 2 != 0) {
                                int i8 = 42 / 0;
                            }
                            return singleSourceColorUtilsCompanion;
                        }
                    };
                    Single<R> singleFlatMap = singleColorUtils.flatMap(new Function() { // from class: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractorImpl$$ExternalSyntheticLambda17
                        private static int FlutterError = 0;
                        private static int IsEnabledMessageCompanion = 1;

                        @Override // io.reactivex.functions.Function
                        public final Object apply(Object obj) {
                            SingleSource singleSourceColorUtilsCompanion;
                            int i5 = 2 % 2;
                            int i6 = FlutterError + 109;
                            IsEnabledMessageCompanion = i6 % 128;
                            if (i6 % 2 == 0) {
                                singleSourceColorUtilsCompanion = DinamoRegistrationInteractorImpl.ColorUtilsCompanion(function1, obj);
                                int i7 = 53 / 0;
                            } else {
                                singleSourceColorUtilsCompanion = DinamoRegistrationInteractorImpl.ColorUtilsCompanion(function1, obj);
                            }
                            int i8 = IsEnabledMessageCompanion + 83;
                            FlutterError = i8 % 128;
                            if (i8 % 2 == 0) {
                                return singleSourceColorUtilsCompanion;
                            }
                            throw null;
                        }
                    });
                    final Function1 function12 = new Function1() { // from class: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractorImpl$$ExternalSyntheticLambda18
                        private static int Messages_gKt = 1;
                        private static int WakelockPlusApiCompanion;

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            int i5 = 2 % 2;
                            int i6 = WakelockPlusApiCompanion + 87;
                            Messages_gKt = i6 % 128;
                            if (i6 % 2 != 0) {
                                return DinamoRegistrationInteractorImpl.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, str2, environments, str, str3, (ApiResult) obj);
                            }
                            DinamoRegistrationInteractorImpl.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, str2, environments, str, str3, (ApiResult) obj);
                            throw null;
                        }
                    };
                    singleError = singleFlatMap.flatMap(new Function() { // from class: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractorImpl$$ExternalSyntheticLambda19
                        private static int ColorUtils = 0;
                        private static int FlutterError = 1;

                        @Override // io.reactivex.functions.Function
                        public final Object apply(Object obj) {
                            int i5 = 2 % 2;
                            int i6 = FlutterError + 85;
                            ColorUtils = i6 % 128;
                            int i7 = i6 % 2;
                            SingleSource singleSourceIsEnabledMessageCompanion = DinamoRegistrationInteractorImpl.IsEnabledMessageCompanion(function12, obj);
                            int i8 = FlutterError + 23;
                            ColorUtils = i8 % 128;
                            int i9 = i8 % 2;
                            return singleSourceIsEnabledMessageCompanion;
                        }
                    });
                } else {
                    singleError = Single.error(th);
                    int i5 = IsEnabledMessage + 5;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                }
            }
        }
        return singleError;
    }

    private static final ApiResult ICustomTabsCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ApiResult apiResult = (ApiResult) function1.invoke(obj);
        int i3 = IsEnabledMessage + 51;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return apiResult;
    }

    private static final ApiResult ToggleMessageCompanion(DinamoRegistrationInteractorImpl dinamoRegistrationInteractorImpl, Response response) throws Throwable {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(dinamoRegistrationInteractorImpl, "");
            Intrinsics.checkNotNullParameter(response, "");
            StatusCodeHandlerKt.ColorUtilsCompanion(response.rawResponse.code());
            throw null;
        }
        Intrinsics.checkNotNullParameter(dinamoRegistrationInteractorImpl, "");
        Intrinsics.checkNotNullParameter(response, "");
        if (!StatusCodeHandlerKt.ColorUtilsCompanion(response.rawResponse.code())) {
            if (StatusCodeHandlerKt.FlutterError(response.rawResponse.code())) {
                throw new WrongSmsCodeException();
            }
            throw RegistrationExceptionsKt.FlutterError(response.rawResponse.code());
        }
        int i3 = IsEnabledMessageCompanion + 111;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        dinamoRegistrationInteractorImpl.ColorUtils.FlutterError();
        return ApiResultKt.ColorUtilsCompanion(response, SeedDinamoKt.IsEnabledMessageCompanion(response));
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ApiResult apiResult = (ApiResult) function1.invoke(obj);
        int i3 = IsEnabledMessage + 9;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return apiResult;
    }

    private static final ApiResult Messages_gKt(DinamoRegistrationInteractorImpl dinamoRegistrationInteractorImpl, Response response) throws Throwable {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dinamoRegistrationInteractorImpl, "");
        Intrinsics.checkNotNullParameter(response, "");
        if (!StatusCodeHandlerKt.ColorUtilsCompanion(response.rawResponse.code())) {
            if (StatusCodeHandlerKt.FlutterError(response.rawResponse.code())) {
                throw new WrongAutoActivateException(response.rawResponse.code());
            }
            throw RegistrationExceptionsKt.FlutterError(response.rawResponse.code());
        }
        int i4 = IsEnabledMessageCompanion + 81;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        dinamoRegistrationInteractorImpl.ColorUtils.FlutterError();
        ApiResult apiResultColorUtilsCompanion = ApiResultKt.ColorUtilsCompanion(response, SeedDinamoKt.IsEnabledMessageCompanion(response));
        int i6 = IsEnabledMessage + 29;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return apiResultColorUtilsCompanion;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        ApiResult apiResult;
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            apiResult = (ApiResult) function1.invoke(obj);
            int i3 = 87 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            apiResult = (ApiResult) function1.invoke(obj);
        }
        int i4 = IsEnabledMessage + 13;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 39 / 0;
        }
        return apiResult;
    }

    @Override // br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractor
    public final Single<ApiResult<Integer>> ColorUtils(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils.ColorUtilsCompanion(p0);
        Single<Response<ResponseBody>> singleColorUtilsCompanion = this.FlutterError.ColorUtilsCompanion(ApiRequestKt.FlutterError());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractorImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws Throwable {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 31;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                ApiResult apiResultIsEnabledMessage = DinamoRegistrationInteractorImpl.IsEnabledMessage((Response) obj);
                int i5 = IsEnabledMessage + 19;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 9 / 0;
                }
                return apiResultIsEnabledMessage;
            }
        };
        Single map = singleColorUtilsCompanion.map(new Function() { // from class: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractorImpl$$ExternalSyntheticLambda11
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 27;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                ApiResult apiResultToggleMessageCompanion = DinamoRegistrationInteractorImpl.ToggleMessageCompanion(function1, obj);
                if (i4 == 0) {
                    int i5 = 59 / 0;
                }
                return apiResultToggleMessageCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessage + 47;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x004a, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0055, code lost:
    
        if (br.com.xpinc.login.tokenlegacy.core.library.retrofit.StatusCodeHandlerKt.FlutterError(r3.rawResponse.code()) == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0062, code lost:
    
        throw new br.com.xpinc.login.tokenlegacy.registration.model.SendRemoveUserException(r3.rawResponse.code());
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x006d, code lost:
    
        throw br.com.xpinc.login.tokenlegacy.registration.model.RegistrationExceptionsKt.FlutterError(r3.rawResponse.code());
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0021, code lost:
    
        if (br.com.xpinc.login.tokenlegacy.core.library.retrofit.StatusCodeHandlerKt.ColorUtilsCompanion(r3.rawResponse.code()) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0031, code lost:
    
        if (br.com.xpinc.login.tokenlegacy.core.library.retrofit.StatusCodeHandlerKt.ColorUtilsCompanion(r3.rawResponse.code()) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0033, code lost:
    
        r3 = br.com.xpinc.login.tokenlegacy.registration.model.ApiResultKt.ColorUtilsCompanion(r3, java.lang.Integer.valueOf(r3.rawResponse.code()));
        r1 = br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractorImpl.IsEnabledMessageCompanion + 91;
        br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractorImpl.IsEnabledMessage = r1 % 128;
        r1 = r1 % 2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final br.com.xpinc.login.tokenlegacy.registration.model.ApiResult ToggleMessage(retrofit2.Response r3) throws java.lang.Throwable {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractorImpl.IsEnabledMessage
            int r1 = r1 + 55
            int r2 = r1 % 128
            br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractorImpl.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L24
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            okhttp3.Response r1 = r3.rawResponse
            int r1 = r1.code()
            boolean r1 = br.com.xpinc.login.tokenlegacy.core.library.retrofit.StatusCodeHandlerKt.ColorUtilsCompanion(r1)
            r2 = 9
            int r2 = r2 / 0
            if (r1 == 0) goto L4b
            goto L33
        L24:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            okhttp3.Response r1 = r3.rawResponse
            int r1 = r1.code()
            boolean r1 = br.com.xpinc.login.tokenlegacy.core.library.retrofit.StatusCodeHandlerKt.ColorUtilsCompanion(r1)
            if (r1 == 0) goto L4b
        L33:
            okhttp3.Response r1 = r3.rawResponse
            int r1 = r1.code()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            br.com.xpinc.login.tokenlegacy.registration.model.ApiResult r3 = br.com.xpinc.login.tokenlegacy.registration.model.ApiResultKt.ColorUtilsCompanion(r3, r1)
            int r1 = br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractorImpl.IsEnabledMessageCompanion
            int r1 = r1 + 91
            int r2 = r1 % 128
            br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractorImpl.IsEnabledMessage = r2
            int r1 = r1 % r0
            return r3
        L4b:
            okhttp3.Response r0 = r3.rawResponse
            int r0 = r0.code()
            boolean r0 = br.com.xpinc.login.tokenlegacy.core.library.retrofit.StatusCodeHandlerKt.FlutterError(r0)
            if (r0 == 0) goto L63
            br.com.xpinc.login.tokenlegacy.registration.model.SendRemoveUserException r0 = new br.com.xpinc.login.tokenlegacy.registration.model.SendRemoveUserException
            okhttp3.Response r3 = r3.rawResponse
            int r3 = r3.code()
            r0.<init>(r3)
            throw r0
        L63:
            okhttp3.Response r3 = r3.rawResponse
            int r3 = r3.code()
            java.lang.Throwable r3 = br.com.xpinc.login.tokenlegacy.registration.model.RegistrationExceptionsKt.FlutterError(r3)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractorImpl.ToggleMessage(retrofit2.Response):br.com.xpinc.login.tokenlegacy.registration.model.ApiResult");
    }

    private static final ApiResult WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ApiResult apiResult = (ApiResult) function1.invoke(obj);
        int i3 = IsEnabledMessageCompanion + 79;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return apiResult;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0044, code lost:
    
        if ((r1 % 2) == 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0046, code lost:
    
        r0 = 68 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x004a, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0055, code lost:
    
        throw br.com.xpinc.login.tokenlegacy.registration.model.RegistrationExceptionsKt.FlutterError(r3.rawResponse.code());
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0021, code lost:
    
        if (br.com.xpinc.login.tokenlegacy.core.library.retrofit.StatusCodeHandlerKt.ColorUtilsCompanion(r3.rawResponse.code()) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0031, code lost:
    
        if (br.com.xpinc.login.tokenlegacy.core.library.retrofit.StatusCodeHandlerKt.ColorUtilsCompanion(r3.rawResponse.code()) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0033, code lost:
    
        r3 = br.com.xpinc.login.tokenlegacy.registration.model.ApiResultKt.ColorUtilsCompanion(r3, br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.MigrateStatusKt.ColorUtilsCompanion(r3));
        r1 = br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractorImpl.IsEnabledMessage + 9;
        br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractorImpl.IsEnabledMessageCompanion = r1 % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final br.com.xpinc.login.tokenlegacy.registration.model.ApiResult ToggleMessageCompanion(retrofit2.Response r3) throws java.lang.Throwable {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractorImpl.IsEnabledMessage
            int r1 = r1 + 31
            int r2 = r1 % 128
            br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractorImpl.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L24
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            okhttp3.Response r1 = r3.rawResponse
            int r1 = r1.code()
            boolean r1 = br.com.xpinc.login.tokenlegacy.core.library.retrofit.StatusCodeHandlerKt.ColorUtilsCompanion(r1)
            r2 = 39
            int r2 = r2 / 0
            if (r1 == 0) goto L4b
            goto L33
        L24:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            okhttp3.Response r1 = r3.rawResponse
            int r1 = r1.code()
            boolean r1 = br.com.xpinc.login.tokenlegacy.core.library.retrofit.StatusCodeHandlerKt.ColorUtilsCompanion(r1)
            if (r1 == 0) goto L4b
        L33:
            br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.MigrateStatus r1 = br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.MigrateStatusKt.ColorUtilsCompanion(r3)
            br.com.xpinc.login.tokenlegacy.registration.model.ApiResult r3 = br.com.xpinc.login.tokenlegacy.registration.model.ApiResultKt.ColorUtilsCompanion(r3, r1)
            int r1 = br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractorImpl.IsEnabledMessage
            int r1 = r1 + 9
            int r2 = r1 % 128
            br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractorImpl.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L4a
            r0 = 68
            int r0 = r0 / 0
        L4a:
            return r3
        L4b:
            okhttp3.Response r3 = r3.rawResponse
            int r3 = r3.code()
            java.lang.Throwable r3 = br.com.xpinc.login.tokenlegacy.registration.model.RegistrationExceptionsKt.FlutterError(r3)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractorImpl.ToggleMessageCompanion(retrofit2.Response):br.com.xpinc.login.tokenlegacy.registration.model.ApiResult");
    }

    private static final ApiResult CoroutineDebuggingKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (ApiResult) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ApiResult apiResult = (ApiResult) function1.invoke(obj);
        int i3 = 90 / 0;
        return apiResult;
    }

    private static final ApiResult WakelockPlusApiCompanion(Response response) throws Throwable {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        if (!StatusCodeHandlerKt.ColorUtilsCompanion(response.rawResponse.code())) {
            if (StatusCodeHandlerKt.FlutterError(response.rawResponse.code())) {
                throw new InvalidAccountNumberException(response.rawResponse.code());
            }
            throw RegistrationExceptionsKt.FlutterError(response.rawResponse.code());
        }
        ApiResult apiResultColorUtilsCompanion = ApiResultKt.ColorUtilsCompanion(response, TokenEnabledStatusKt.IsEnabledMessage(response));
        int i4 = IsEnabledMessage + 17;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return apiResultColorUtilsCompanion;
    }

    private static final ApiResult WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        ApiResult apiResult;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            apiResult = (ApiResult) function1.invoke(obj);
            int i3 = 38 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            apiResult = (ApiResult) function1.invoke(obj);
        }
        int i4 = IsEnabledMessageCompanion + 119;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return apiResult;
    }

    @Override // br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractor
    public final Single<ApiResult<SeedDinamo>> IsEnabledMessageCompanion(String p0, String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        this.ColorUtils.ColorUtilsCompanion(p0);
        Single<Response<SeedDinamoResponse>> singleIsEnabledMessageCompanion = this.FlutterError.IsEnabledMessageCompanion(TokenActivationRequestKt.IsEnabledMessage(p1));
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractorImpl$$ExternalSyntheticLambda12
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws Throwable {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 77;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                DinamoRegistrationInteractorImpl dinamoRegistrationInteractorImpl = this.FlutterError;
                Response response = (Response) obj;
                if (i4 == 0) {
                    return DinamoRegistrationInteractorImpl.IsEnabledMessageCompanion(dinamoRegistrationInteractorImpl, response);
                }
                DinamoRegistrationInteractorImpl.IsEnabledMessageCompanion(dinamoRegistrationInteractorImpl, response);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single map = singleIsEnabledMessageCompanion.map(new Function() { // from class: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractorImpl$$ExternalSyntheticLambda13
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                ApiResult apiResult;
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 55;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    apiResult = (ApiResult) DinamoRegistrationInteractorImpl.ColorUtilsCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -84521758, new Object[]{function1, obj}, 84521761, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
                    int i4 = 90 / 0;
                } else {
                    apiResult = (ApiResult) DinamoRegistrationInteractorImpl.ColorUtilsCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -84521758, new Object[]{function1, obj}, 84521761, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
                }
                int i5 = ColorUtilsCompanion + 3;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return apiResult;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessageCompanion + 37;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x004f, code lost:
    
        return br.com.xpinc.login.tokenlegacy.registration.model.ApiResultKt.ColorUtilsCompanion(r4, br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.SeedDinamoKt.IsEnabledMessageCompanion(r4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x005a, code lost:
    
        if (br.com.xpinc.login.tokenlegacy.core.library.retrofit.StatusCodeHandlerKt.IsEnabledMessageCompanion(r4.rawResponse.code()) == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0067, code lost:
    
        throw new br.com.xpinc.login.tokenlegacy.registration.model.TokenNotFoundOrPjException(r4.rawResponse.code());
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0072, code lost:
    
        throw br.com.xpinc.login.tokenlegacy.registration.model.RegistrationExceptionsKt.FlutterError(r4.rawResponse.code());
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0024, code lost:
    
        if (br.com.xpinc.login.tokenlegacy.core.library.retrofit.StatusCodeHandlerKt.ColorUtilsCompanion(r4.rawResponse.code()) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0037, code lost:
    
        if (br.com.xpinc.login.tokenlegacy.core.library.retrofit.StatusCodeHandlerKt.ColorUtilsCompanion(r4.rawResponse.code()) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0039, code lost:
    
        r1 = br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractorImpl.IsEnabledMessage + 125;
        br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractorImpl.IsEnabledMessageCompanion = r1 % 128;
        r1 = r1 % 2;
        r3.ColorUtils.FlutterError();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final br.com.xpinc.login.tokenlegacy.registration.model.ApiResult WakelockPlusApi(br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractorImpl r3, retrofit2.Response r4) throws java.lang.Throwable {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractorImpl.IsEnabledMessageCompanion
            int r1 = r1 + 83
            int r2 = r1 % 128
            br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractorImpl.IsEnabledMessage = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L27
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            okhttp3.Response r1 = r4.rawResponse
            int r1 = r1.code()
            boolean r1 = br.com.xpinc.login.tokenlegacy.core.library.retrofit.StatusCodeHandlerKt.ColorUtilsCompanion(r1)
            r2 = 55
            int r2 = r2 / 0
            if (r1 == 0) goto L50
            goto L39
        L27:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            okhttp3.Response r1 = r4.rawResponse
            int r1 = r1.code()
            boolean r1 = br.com.xpinc.login.tokenlegacy.core.library.retrofit.StatusCodeHandlerKt.ColorUtilsCompanion(r1)
            if (r1 == 0) goto L50
        L39:
            int r1 = br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractorImpl.IsEnabledMessage
            int r1 = r1 + 125
            int r2 = r1 % 128
            br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractorImpl.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            br.com.xpinc.login.tokenlegacy.core.domain.XpClientAuthorizationCache r3 = r3.ColorUtils
            r3.FlutterError()
            br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.SeedDinamo r3 = br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.SeedDinamoKt.IsEnabledMessageCompanion(r4)
            br.com.xpinc.login.tokenlegacy.registration.model.ApiResult r3 = br.com.xpinc.login.tokenlegacy.registration.model.ApiResultKt.ColorUtilsCompanion(r4, r3)
            return r3
        L50:
            okhttp3.Response r3 = r4.rawResponse
            int r3 = r3.code()
            boolean r3 = br.com.xpinc.login.tokenlegacy.core.library.retrofit.StatusCodeHandlerKt.IsEnabledMessageCompanion(r3)
            if (r3 == 0) goto L68
            br.com.xpinc.login.tokenlegacy.registration.model.TokenNotFoundOrPjException r3 = new br.com.xpinc.login.tokenlegacy.registration.model.TokenNotFoundOrPjException
            okhttp3.Response r4 = r4.rawResponse
            int r4 = r4.code()
            r3.<init>(r4)
            throw r3
        L68:
            okhttp3.Response r3 = r4.rawResponse
            int r3 = r3.code()
            java.lang.Throwable r3 = br.com.xpinc.login.tokenlegacy.registration.model.RegistrationExceptionsKt.FlutterError(r3)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractorImpl.WakelockPlusApi(br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractorImpl, retrofit2.Response):br.com.xpinc.login.tokenlegacy.registration.model.ApiResult");
    }

    private static final ApiResult WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ApiResult apiResult = (ApiResult) function1.invoke(obj);
        int i4 = IsEnabledMessage + 29;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return apiResult;
        }
        throw null;
    }

    private static final ApiResult IsEnabledMessage(DinamoRegistrationInteractorImpl dinamoRegistrationInteractorImpl, Response response) throws Throwable {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dinamoRegistrationInteractorImpl, "");
        Intrinsics.checkNotNullParameter(response, "");
        if (!StatusCodeHandlerKt.ColorUtilsCompanion(response.rawResponse.code())) {
            if (StatusCodeHandlerKt.ColorUtils(response.rawResponse.code())) {
                throw new TokenNotCreatedException(response.rawResponse.code());
            }
            throw RegistrationExceptionsKt.FlutterError(response.rawResponse.code());
        }
        int i4 = IsEnabledMessage + 3;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        dinamoRegistrationInteractorImpl.ColorUtils.FlutterError();
        ApiResult apiResultColorUtilsCompanion = ApiResultKt.ColorUtilsCompanion(response, SeedDinamoKt.IsEnabledMessageCompanion(response));
        int i6 = IsEnabledMessageCompanion + 87;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 44 / 0;
        }
        return apiResultColorUtilsCompanion;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ApiResult apiResultCoroutineDebuggingKt = CoroutineDebuggingKt(function1, obj);
        int i4 = IsEnabledMessageCompanion + 107;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return apiResultCoroutineDebuggingKt;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ApiResult apiResultICustomTabsCallback = ICustomTabsCallback(function1, obj);
        int i4 = IsEnabledMessageCompanion + 85;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return apiResultICustomTabsCallback;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            WakelockPlusApiCompanionExternalSyntheticLambda1(function1, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        ApiResult apiResultWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1(function1, obj);
        int i3 = IsEnabledMessage + 59;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 84 / 0;
        }
        return apiResultWakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) throws Throwable {
        Response response = (Response) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ApiResult apiResultWakelockPlusApiCompanion = WakelockPlusApiCompanion(response);
        int i4 = IsEnabledMessage + 61;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return apiResultWakelockPlusApiCompanion;
    }

    @Override // br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractor
    public final Single<ApiResult<SeedDinamo>> ColorUtilsCompanion(String p0) {
        return (Single) ColorUtilsCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 1656646105, new Object[]{this, p0}, -1656646097, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
    }

    private static final ApiResult Messages_gKt(Response response) {
        return (ApiResult) ColorUtilsCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 1787420648, new Object[]{response}, -1787420644, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
    }

    private static final Throwable ColorUtilsCompanion(int i) {
        return (Throwable) ColorUtilsCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -2106463038, new Object[]{Integer.valueOf(i)}, 2106463040, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
    }

    private static final ApiResult _BOUNDARY(Function1 function1, Object obj) {
        return (ApiResult) ColorUtilsCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -1181888364, new Object[]{function1, obj}, 1181888371, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
    }

    private static final ApiResult _CREATION(Function1 function1, Object obj) {
        return (ApiResult) ColorUtilsCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 1709819091, new Object[]{function1, obj}, -1709819082, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
    }

    public static /* synthetic */ SingleSource WakelockPlusApiCodec(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceICustomTabsCallback_Parcel = ICustomTabsCallback_Parcel(function1, obj);
        int i4 = IsEnabledMessageCompanion + 13;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceICustomTabsCallback_Parcel;
    }

    public static /* synthetic */ ApiResult ArtificialStackFrames(Function1 function1, Object obj) {
        return (ApiResult) ColorUtilsCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -524098146, new Object[]{function1, obj}, 524098147, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
    }

    public static /* synthetic */ ApiResult ColorUtils(Response response) throws Throwable {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ApiResult apiResultWakelockPlusApi = WakelockPlusApi(response);
        int i4 = IsEnabledMessageCompanion + 41;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return apiResultWakelockPlusApi;
    }

    public static /* synthetic */ ApiResult FlutterError(DinamoRegistrationInteractorImpl dinamoRegistrationInteractorImpl, Response response) throws Throwable {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Messages_gKt(dinamoRegistrationInteractorImpl, response);
            throw null;
        }
        ApiResult apiResultMessages_gKt = Messages_gKt(dinamoRegistrationInteractorImpl, response);
        int i3 = IsEnabledMessage + 119;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 67 / 0;
        }
        return apiResultMessages_gKt;
    }

    public static /* synthetic */ ApiResult ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        ApiResult apiResult = (ApiResult) ColorUtilsCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 1709819091, new Object[]{function1, obj}, -1709819082, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
        int i3 = IsEnabledMessage + 91;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return apiResult;
    }

    public static /* synthetic */ ApiResult Messages_gKt(Function1 function1, Object obj) {
        return (ApiResult) ColorUtilsCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 604298939, new Object[]{function1, obj}, -604298934, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(DinamoRegistrationInteractorImpl dinamoRegistrationInteractorImpl, String str, ApiResult apiResult) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(dinamoRegistrationInteractorImpl, str, apiResult);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SingleSource singleSourceColorUtils = ColorUtils(dinamoRegistrationInteractorImpl, str, apiResult);
        int i3 = IsEnabledMessageCompanion + 83;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return singleSourceColorUtils;
    }

    public static /* synthetic */ ApiResult ToggleMessage(Function1 function1, Object obj) {
        return (ApiResult) ColorUtilsCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -386445938, new Object[]{function1, obj}, 386445944, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
    }

    public static /* synthetic */ ApiResult WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return WakelockPlusApiCompanioncodec2(function1, obj);
        }
        WakelockPlusApiCompanioncodec2(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ ApiResult ColorUtilsCompanion(DinamoRegistrationInteractorImpl dinamoRegistrationInteractorImpl, Response response) throws Throwable {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ApiResult apiResultToggleMessageCompanion = ToggleMessageCompanion(dinamoRegistrationInteractorImpl, response);
        int i4 = IsEnabledMessage + 33;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return apiResultToggleMessageCompanion;
        }
        throw null;
    }

    public static /* synthetic */ ApiResult WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return ICustomTabsServiceDefault(function1, obj);
        }
        ICustomTabsServiceDefault(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ ApiResult ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ApiResult apiResult = (ApiResult) ColorUtilsCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -1181888364, new Object[]{function1, obj}, 1181888371, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
        int i4 = IsEnabledMessageCompanion + 39;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return apiResult;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(DinamoRegistrationInteractorImpl dinamoRegistrationInteractorImpl, String str, String str2, Environments environments, String str3, ApiResult apiResult) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(dinamoRegistrationInteractorImpl, str, str2, environments, str3, apiResult);
            throw null;
        }
        SingleSource singleSourceFlutterError = FlutterError(dinamoRegistrationInteractorImpl, str, str2, environments, str3, apiResult);
        int i3 = IsEnabledMessageCompanion + 27;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return singleSourceFlutterError;
    }

    public static /* synthetic */ ApiResult ColorUtils(DinamoRegistrationInteractorImpl dinamoRegistrationInteractorImpl, Response response) throws Throwable {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ApiResult apiResultIsEnabledMessage = IsEnabledMessage(dinamoRegistrationInteractorImpl, response);
        int i4 = IsEnabledMessage + 85;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return apiResultIsEnabledMessage;
    }

    public static /* synthetic */ SingleSource IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceICustomTabsCallbackStub = ICustomTabsCallbackStub(function1, obj);
        int i4 = IsEnabledMessageCompanion + 83;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 92 / 0;
        }
        return singleSourceICustomTabsCallbackStub;
    }

    public static /* synthetic */ SingleSource IsEnabledMessageCompanion(DinamoRegistrationInteractorImpl dinamoRegistrationInteractorImpl, String str, Environments environments, String str2, String str3, ApiResult apiResult) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceFlutterError = FlutterError(dinamoRegistrationInteractorImpl, str, environments, str2, str3, apiResult);
        int i4 = IsEnabledMessage + 83;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceFlutterError;
    }

    public static /* synthetic */ ApiResult IsEnabledMessage(Response response) throws Throwable {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ApiResult apiResultToggleMessage = ToggleMessage(response);
        int i4 = IsEnabledMessage + 45;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return apiResultToggleMessage;
    }

    public static /* synthetic */ ApiResult IsEnabledMessageCompanion(DinamoRegistrationInteractorImpl dinamoRegistrationInteractorImpl, Response response) throws Throwable {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ApiResult apiResultWakelockPlusApi = WakelockPlusApi(dinamoRegistrationInteractorImpl, response);
        int i4 = IsEnabledMessage + 9;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return apiResultWakelockPlusApi;
    }

    public static /* synthetic */ ApiResult IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ApiResult apiResultICustomTabsCallbackDefault = ICustomTabsCallbackDefault(function1, obj);
        if (i3 == 0) {
            int i4 = 95 / 0;
        }
        return apiResultICustomTabsCallbackDefault;
    }

    public static /* synthetic */ ApiResult ColorUtilsCompanion(Response response) throws Throwable {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ToggleMessageCompanion(response);
            throw null;
        }
        ApiResult apiResultToggleMessageCompanion = ToggleMessageCompanion(response);
        int i3 = IsEnabledMessageCompanion + 103;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return apiResultToggleMessageCompanion;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceICustomTabsCallbackStubProxy = ICustomTabsCallbackStubProxy(function1, obj);
        int i4 = IsEnabledMessageCompanion + 17;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 3 / 0;
        }
        return singleSourceICustomTabsCallbackStubProxy;
    }

    public static /* synthetic */ ApiResult IsEnabledMessageCompanion(Response response) {
        return (ApiResult) ColorUtilsCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 2064047459, new Object[]{response}, -2064047459, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
    }

    public static /* synthetic */ ApiResult FlutterError(Response response) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ApiResult apiResult = (ApiResult) ColorUtilsCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 1787420648, new Object[]{response}, -1787420644, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
        int i4 = IsEnabledMessageCompanion + 111;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 71 / 0;
        }
        return apiResult;
    }

    public static /* synthetic */ ApiResult FlutterError(Function1 function1, Object obj) {
        return (ApiResult) ColorUtilsCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -84521758, new Object[]{function1, obj}, 84521761, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
    }
}
