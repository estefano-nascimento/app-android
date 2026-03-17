package br.com.xpinc.mobile.facialbiometrics.recognitionrouter.domain;

import br.com.xpinc.mobile.commons.extensions.MoshiUtilsKt;
import br.com.xpinc.mobile.facialbiometrics.configuration.response.FacialBiometricsResult;
import br.com.xpinc.mobile.facialbiometrics.network.RequestResult;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.RecognitionRouterRepository;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.request.VerifyRequest;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.InitializeDataResponse;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.UserStatusResponse;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.VerifyResponse;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.domain.models.InitializeDetailsVO;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.domain.models.mapper.InitializeDetailsResponseMapperKt;
import br.com.xpinc.mobile.facialbiometrics.shared.enums.FacialBiometricsUserStatusEnum;
import br.com.xpinc.mobile.facialbiometrics.shared.extensions.ResponseExtensionsKt;
import br.com.xpinc.mobile.facialbiometrics.signup.data.models.request.UserActivity;
import io.reactivex.Completable;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.koin.androidx.scope.R;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00070\u0006H\u0016¢\u0006\u0004\b\f\u0010\nJC\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00070\u00062\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\t\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\t\u0010\u0018R\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/domain/RecognitionRouterInteractorImpl;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/domain/RecognitionRouterInteractor;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/RecognitionRouterRepository;", "p0", "<init>", "(Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/RecognitionRouterRepository;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/mobile/facialbiometrics/network/RequestResult;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/response/UserStatusResponse;", "IsEnabledMessageCompanion", "()Lio/reactivex/Single;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/domain/models/InitializeDetailsVO;", "ColorUtilsCompanion", "", "p1", "p2", "", "p3", "p4", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/response/VerifyResponse;", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/request/UserActivity;", "Lio/reactivex/Completable;", "(Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/request/UserActivity;)Lio/reactivex/Completable;", "ColorUtils", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/RecognitionRouterRepository;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RecognitionRouterInteractorImpl implements RecognitionRouterInteractor {
    private static int ColorUtilsCompanion = 1;
    private static final Companion Companion = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final RecognitionRouterRepository ColorUtilsCompanion;

    public static /* synthetic */ Object FlutterError(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = (~(i7 | i3)) | i4;
        int i9 = ~i3;
        int i10 = i7 | i4;
        int i11 = (~(i6 | i9 | i4)) | (~(i10 | i3));
        int i12 = (~i10) | (~(i9 | (~i4)));
        int i13 = i4 + i3 + i + (1353909401 * i5) + ((-1351514252) * i2);
        int i14 = i13 * i13;
        int i15 = (1883508457 * i4) + 799145984 + ((-1483212659) * i3) + (2050486552 * i8) + (i11 * 1122240372) + (1122240372 * i12) + ((-360972288) * i) + (337379328 * i5) + ((-1540358144) * i2) + (669122560 * i14);
        int i16 = ((i4 * 521834465) - 1171472169) + (i3 * 521833829) + (i8 * (-424)) + (i11 * 212) + (i12 * 212) + (i * 521834041) + (i5 * 1123214353) + (i2 * (-684621612)) + (i14 * 1028784128);
        int i17 = i15 + (i16 * i16 * 1635647488);
        return i17 != 1 ? i17 != 2 ? ColorUtils(objArr) : FlutterError(objArr) : IsEnabledMessageCompanion(objArr);
    }

    public RecognitionRouterInteractorImpl(RecognitionRouterRepository recognitionRouterRepository) {
        Intrinsics.checkNotNullParameter(recognitionRouterRepository, "");
        this.ColorUtilsCompanion = recognitionRouterRepository;
    }

    private static final RequestResult ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        RequestResult requestResult = (RequestResult) function1.invoke(obj);
        int i4 = ColorUtilsCompanion + 111;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return requestResult;
        }
        throw null;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.recognitionrouter.domain.RecognitionRouterInteractor
    public final Single<RequestResult<UserStatusResponse>> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        Single<Response<UserStatusResponse>> singleColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.domain.RecognitionRouterInteractorImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 93;
                ColorUtilsCompanion = i3 % 128;
                Response response = (Response) obj;
                if (i3 % 2 == 0) {
                    return RecognitionRouterInteractorImpl.IsEnabledMessage(response);
                }
                RecognitionRouterInteractorImpl.IsEnabledMessage(response);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single map = singleColorUtilsCompanion.map(new Function() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.domain.RecognitionRouterInteractorImpl$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                RequestResult requestResultFlutterError;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 35;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    requestResultFlutterError = RecognitionRouterInteractorImpl.FlutterError(function1, obj);
                    int i4 = 95 / 0;
                } else {
                    requestResultFlutterError = RecognitionRouterInteractorImpl.FlutterError(function1, obj);
                }
                int i5 = FlutterError + 27;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return requestResultFlutterError;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessageCompanion + 31;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Response response = (Response) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        ColorUtilsCompanion = i2 % 128;
        String json = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(response, "");
            ResponseExtensionsKt.FlutterError(response);
            json.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(response, "");
        if (ResponseExtensionsKt.FlutterError(response)) {
            T t = response.body;
            Intrinsics.checkNotNull(t, "");
            return new RequestResult.Success((UserStatusResponse) t);
        }
        int iCode = response.rawResponse.code();
        if (iCode == 403) {
            return new RequestResult.Success(new UserStatusResponse(FacialBiometricsUserStatusEnum.NOT_ELIGIBLE));
        }
        int i3 = ColorUtilsCompanion + 67;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (iCode == 404) {
            RequestResult.Success success = new RequestResult.Success(new UserStatusResponse(FacialBiometricsUserStatusEnum.INACTIVE));
            int i5 = IsEnabledMessageCompanion + 31;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return success;
        }
        UserStatusResponse userStatusResponse = (UserStatusResponse) response.body;
        if (userStatusResponse != null) {
            json = MoshiUtilsKt.FlutterError().adapter(UserStatusResponse.class).lenient().toJson(userStatusResponse);
            Intrinsics.checkNotNullExpressionValue(json, "");
            int i7 = IsEnabledMessageCompanion + 33;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
        }
        return new RequestResult.Error(new FacialBiometricsResult.DataError.UserStatus(json));
    }

    private static final RequestResult IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        RequestResult requestResult = (RequestResult) function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 109;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return requestResult;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.recognitionrouter.domain.RecognitionRouterInteractor
    public final Single<RequestResult<InitializeDetailsVO>> ColorUtilsCompanion() {
        int i = 2 % 2;
        Single<Response<InitializeDataResponse>> singleIsEnabledMessage = this.ColorUtilsCompanion.IsEnabledMessage();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.domain.RecognitionRouterInteractorImpl$$ExternalSyntheticLambda4
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 65;
                FlutterError = i3 % 128;
                Response response = (Response) obj;
                if (i3 % 2 == 0) {
                    RecognitionRouterInteractorImpl.ColorUtilsCompanion(response);
                    throw null;
                }
                RequestResult requestResultColorUtilsCompanion = RecognitionRouterInteractorImpl.ColorUtilsCompanion(response);
                int i4 = FlutterError + 87;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return requestResultColorUtilsCompanion;
            }
        };
        Single<RequestResult<InitializeDetailsVO>> singleOnErrorReturn = singleIsEnabledMessage.map(new Function() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.domain.RecognitionRouterInteractorImpl$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 75;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    throw null;
                }
                RequestResult requestResult = (RequestResult) RecognitionRouterInteractorImpl.FlutterError(R.dimen.IsEnabledMessage(), R.dimen.IsEnabledMessage(), new Object[]{function1, obj}, -1484080000, 1484080000, R.dimen.IsEnabledMessage(), R.dimen.IsEnabledMessage());
                int i4 = ColorUtilsCompanion + 37;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 44 / 0;
                }
                return requestResult;
            }
        }).onErrorReturn(new Function() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.domain.RecognitionRouterInteractorImpl$$ExternalSyntheticLambda6
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 113;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                RequestResult requestResultIsEnabledMessage = RecognitionRouterInteractorImpl.IsEnabledMessage((Throwable) obj);
                if (i4 != 0) {
                    int i5 = 99 / 0;
                }
                int i6 = IsEnabledMessageCompanion + 107;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                return requestResultIsEnabledMessage;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleOnErrorReturn, "");
        int i2 = ColorUtilsCompanion + 5;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return singleOnErrorReturn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final RequestResult ColorUtils(Response response) {
        String json;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        if (ResponseExtensionsKt.FlutterError(response)) {
            T t = response.body;
            Intrinsics.checkNotNull(t, "");
            RequestResult.Success success = new RequestResult.Success(InitializeDetailsResponseMapperKt.FlutterError((InitializeDataResponse) t));
            int i2 = ColorUtilsCompanion + 125;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return success;
        }
        InitializeDataResponse initializeDataResponse = (InitializeDataResponse) response.body;
        if (initializeDataResponse != null) {
            int i4 = ColorUtilsCompanion + 23;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                json = MoshiUtilsKt.FlutterError().adapter(InitializeDataResponse.class).lenient().toJson(initializeDataResponse);
                Intrinsics.checkNotNullExpressionValue(json, "");
                int i5 = 81 / 0;
            } else {
                json = MoshiUtilsKt.FlutterError().adapter(InitializeDataResponse.class).lenient().toJson(initializeDataResponse);
                Intrinsics.checkNotNullExpressionValue(json, "");
            }
        } else {
            json = null;
        }
        return new RequestResult.Error(new FacialBiometricsResult.DataError.Validate(json));
    }

    private static final RequestResult ColorUtils(Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        RequestResult.Error error = new RequestResult.Error(new FacialBiometricsResult.DataError.Validate(th.getMessage()));
        int i2 = ColorUtilsCompanion + 85;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return error;
    }

    private static final RequestResult WakelockPlusApi(Function1 function1, Object obj) {
        RequestResult requestResult;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            requestResult = (RequestResult) function1.invoke(obj);
            int i3 = 86 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            requestResult = (RequestResult) function1.invoke(obj);
        }
        int i4 = ColorUtilsCompanion + 95;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return requestResult;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.recognitionrouter.domain.RecognitionRouterInteractor
    public final Single<RequestResult<VerifyResponse>> FlutterError(String p0, String p1, String p2, long p3, String p4) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Intrinsics.checkNotNullParameter(p4, "");
        Single<Response<VerifyResponse>> singleFlutterError = this.ColorUtilsCompanion.FlutterError(new VerifyRequest(p0, p1, p2, p3, p4));
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.domain.RecognitionRouterInteractorImpl$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 83;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                RequestResult requestResultFlutterError = RecognitionRouterInteractorImpl.FlutterError((Response) obj);
                if (i4 == 0) {
                    int i5 = 21 / 0;
                }
                int i6 = ColorUtilsCompanion + 19;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                return requestResultFlutterError;
            }
        };
        Single map = singleFlutterError.map(new Function() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.domain.RecognitionRouterInteractorImpl$$ExternalSyntheticLambda3
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 53;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                RequestResult requestResultColorUtils = RecognitionRouterInteractorImpl.ColorUtils(function1, obj);
                int i5 = IsEnabledMessage + 105;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return requestResultColorUtils;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return map;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Response response = (Response) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        if (ResponseExtensionsKt.FlutterError(response)) {
            T t = response.body;
            Intrinsics.checkNotNull(t, "");
            return new RequestResult.Success((VerifyResponse) t);
        }
        RequestResult.Error error = new RequestResult.Error(new FacialBiometricsResult.DataError.VerifyUser(response.rawResponse.message()));
        int i4 = ColorUtilsCompanion + 29;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return error;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.recognitionrouter.domain.RecognitionRouterInteractor
    public final Completable IsEnabledMessageCompanion(UserActivity p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            return this.ColorUtilsCompanion.ColorUtilsCompanion(p0);
        }
        Intrinsics.checkNotNullParameter(p0, "");
        int i3 = 72 / 0;
        return this.ColorUtilsCompanion.ColorUtilsCompanion(p0);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/domain/RecognitionRouterInteractorImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(function1, obj);
        }
        IsEnabledMessage(function1, obj);
        throw null;
    }

    private static final RequestResult Messages_gKt(Response response) {
        return (RequestResult) FlutterError(R.dimen.IsEnabledMessage(), R.dimen.IsEnabledMessage(), new Object[]{response}, -246032725, 246032726, R.dimen.IsEnabledMessage(), R.dimen.IsEnabledMessage());
    }

    private static final RequestResult IsEnabledMessageCompanion(Response response) {
        return (RequestResult) FlutterError(R.dimen.IsEnabledMessage(), R.dimen.IsEnabledMessage(), new Object[]{response}, -312699686, 312699688, R.dimen.IsEnabledMessage(), R.dimen.IsEnabledMessage());
    }

    static {
        int i = FlutterError + 59;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ RequestResult IsEnabledMessageCompanion(Function1 function1, Object obj) {
        return (RequestResult) FlutterError(R.dimen.IsEnabledMessage(), R.dimen.IsEnabledMessage(), new Object[]{function1, obj}, -1484080000, 1484080000, R.dimen.IsEnabledMessage(), R.dimen.IsEnabledMessage());
    }

    public static /* synthetic */ RequestResult ColorUtilsCompanion(Response response) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        RequestResult requestResultColorUtils = ColorUtils(response);
        int i4 = ColorUtilsCompanion + 15;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return requestResultColorUtils;
    }

    public static /* synthetic */ RequestResult FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        RequestResult requestResultColorUtilsCompanion = ColorUtilsCompanion(function1, obj);
        if (i3 != 0) {
            int i4 = 36 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 7;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return requestResultColorUtilsCompanion;
        }
        throw null;
    }

    public static /* synthetic */ RequestResult FlutterError(Response response) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int iIsEnabledMessage = R.dimen.IsEnabledMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int iIsEnabledMessage2 = R.dimen.IsEnabledMessage();
        RequestResult requestResult = (RequestResult) FlutterError(R.dimen.IsEnabledMessage(), R.dimen.IsEnabledMessage(), new Object[]{response}, -246032725, 246032726, R.dimen.IsEnabledMessage(), iIsEnabledMessage2);
        int i3 = IsEnabledMessageCompanion + 51;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return requestResult;
    }

    public static /* synthetic */ RequestResult ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            WakelockPlusApi(function1, obj);
            throw null;
        }
        RequestResult requestResultWakelockPlusApi = WakelockPlusApi(function1, obj);
        int i3 = IsEnabledMessageCompanion + 13;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return requestResultWakelockPlusApi;
    }

    public static /* synthetic */ RequestResult IsEnabledMessage(Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtils(th);
            throw null;
        }
        RequestResult requestResultColorUtils = ColorUtils(th);
        int i3 = ColorUtilsCompanion + 61;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return requestResultColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ RequestResult IsEnabledMessage(Response response) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = R.dimen.IsEnabledMessage();
        RequestResult requestResult = (RequestResult) FlutterError(R.dimen.IsEnabledMessage(), R.dimen.IsEnabledMessage(), new Object[]{response}, -312699686, 312699688, R.dimen.IsEnabledMessage(), iIsEnabledMessage);
        int i4 = IsEnabledMessageCompanion + 41;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 35 / 0;
        }
        return requestResult;
    }
}
