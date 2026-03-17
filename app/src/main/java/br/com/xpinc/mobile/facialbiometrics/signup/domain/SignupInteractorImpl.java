package br.com.xpinc.mobile.facialbiometrics.signup.domain;

import br.com.xpinc.mobile.commons.extensions.MoshiUtilsKt;
import br.com.xpinc.mobile.facialbiometrics.configuration.response.FacialBiometricsResult;
import br.com.xpinc.mobile.facialbiometrics.network.RequestResult;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.InitializeDataResponse;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.domain.models.InitializeDetailsVO;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.domain.models.mapper.InitializeDetailsResponseMapperKt;
import br.com.xpinc.mobile.facialbiometrics.shared.extensions.ResponseExtensionsKt;
import br.com.xpinc.mobile.facialbiometrics.shared.log.FacialBiometricLogKt;
import br.com.xpinc.mobile.facialbiometrics.signup.data.SignupRepository;
import br.com.xpinc.mobile.facialbiometrics.signup.data.models.request.SignupRequest;
import br.com.xpinc.mobile.facialbiometrics.signup.data.models.request.UserActivity;
import br.com.xpinc.mobile.facialbiometrics.signup.data.models.response.SignupResponse;
import br.com.xpinc.mobile.facialbiometrics.signup.domain.models.SignupResponseVO;
import br.com.xpinc.mobile.facialbiometrics.signup.domain.models.mapper.SignupResponseMapperKt;
import com.google.android.gms.internal.gtm.zznx;
import io.reactivex.Completable;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJC\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0017"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/signup/domain/SignupInteractorImpl;", "Lbr/com/xpinc/mobile/facialbiometrics/signup/domain/SignupInteractor;", "Lbr/com/xpinc/mobile/facialbiometrics/signup/data/SignupRepository;", "p0", "<init>", "(Lbr/com/xpinc/mobile/facialbiometrics/signup/data/SignupRepository;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/mobile/facialbiometrics/network/RequestResult;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/domain/models/InitializeDetailsVO;", "ColorUtils", "()Lio/reactivex/Single;", "Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/request/UserActivity;", "Lio/reactivex/Completable;", "ColorUtilsCompanion", "(Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/request/UserActivity;)Lio/reactivex/Completable;", "", "p1", "p2", "p3", "p4", "Lbr/com/xpinc/mobile/facialbiometrics/signup/domain/models/SignupResponseVO;", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/mobile/facialbiometrics/signup/data/SignupRepository;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SignupInteractorImpl implements SignupInteractor {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SignupRepository ColorUtils;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i5;
        int i9 = (~(i7 | i8)) | (~(i7 | i3));
        int i10 = ~(i | i3);
        int i11 = ~i3;
        int i12 = (~(i5 | i7 | i11)) | i10;
        int i13 = i7 | (~(i8 | i11));
        int i14 = i + i3 + i4 + ((-1570926368) * i6) + ((-1409401439) * i2);
        int i15 = i14 * i14;
        int i16 = (((-543990125) * i) - 657981440) + (821186744 * i3) + ((-1953193618) * i9) + ((-976596809) * i12) + (976596809 * i13) + (1797783552 * i4) + (1124073472 * i6) + ((-332922880) * i2) + ((-1182662656) * i15);
        int i17 = (i * 1410161459) + 847508490 + (i3 * 1410159032) + (i9 * (-1618)) + (i12 * (-809)) + (i13 * 809) + (i4 * 1410159841) + (i6 * 1126552800) + (i2 * (-1948647807)) + (i15 * (-1287520256));
        int i18 = i16 + (i17 * i17 * (-1577189376));
        return i18 != 1 ? i18 != 2 ? IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr) : FlutterError(objArr);
    }

    public SignupInteractorImpl(SignupRepository signupRepository) {
        Intrinsics.checkNotNullParameter(signupRepository, "");
        this.ColorUtils = signupRepository;
    }

    private static final RequestResult ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        RequestResult requestResult = (RequestResult) function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 97;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return requestResult;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.signup.domain.SignupInteractor
    public final Single<RequestResult<InitializeDetailsVO>> ColorUtils() {
        int i = 2 % 2;
        Single<Response<InitializeDataResponse>> singleColorUtilsCompanion = this.ColorUtils.ColorUtilsCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.domain.SignupInteractorImpl$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 119;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                RequestResult requestResultFlutterError = SignupInteractorImpl.FlutterError((Response) obj);
                int i5 = IsEnabledMessage + 53;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return requestResultFlutterError;
            }
        };
        Single<RequestResult<InitializeDetailsVO>> singleOnErrorReturn = singleColorUtilsCompanion.map(new Function() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.domain.SignupInteractorImpl$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 109;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                RequestResult requestResultFlutterError = SignupInteractorImpl.FlutterError(function1, obj);
                int i5 = IsEnabledMessage + 35;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return requestResultFlutterError;
            }
        }).onErrorReturn(new Function() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.domain.SignupInteractorImpl$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 109;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                RequestResult requestResultIsEnabledMessage = SignupInteractorImpl.IsEnabledMessage((Throwable) obj);
                int i5 = ColorUtils + 107;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return requestResultIsEnabledMessage;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleOnErrorReturn, "");
        int i2 = IsEnabledMessageCompanion + 87;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return singleOnErrorReturn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final RequestResult ColorUtilsCompanion(Response response) {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        IsEnabledMessageCompanion = i2 % 128;
        String json = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(response, "");
            ResponseExtensionsKt.FlutterError(response);
            throw null;
        }
        Intrinsics.checkNotNullParameter(response, "");
        if (ResponseExtensionsKt.FlutterError(response)) {
            T t = response.body;
            Intrinsics.checkNotNull(t, "");
            return new RequestResult.Success(InitializeDetailsResponseMapperKt.FlutterError((InitializeDataResponse) t));
        }
        int iCode = response.rawResponse.code();
        InitializeDataResponse initializeDataResponse = (InitializeDataResponse) response.body;
        if (initializeDataResponse != null) {
            json = MoshiUtilsKt.FlutterError().adapter(InitializeDataResponse.class).lenient().toJson(initializeDataResponse);
            Intrinsics.checkNotNullExpressionValue(json, "");
        } else {
            int i3 = IsEnabledMessageCompanion + 89;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
        }
        return new RequestResult.Error(new FacialBiometricsResult.BiometryException(Integer.valueOf(iCode), json));
    }

    private static final RequestResult IsEnabledMessageCompanion(Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        RequestResult.Error error = new RequestResult.Error(new FacialBiometricsResult.BiometryException(null, th.getMessage(), 1, null));
        int i2 = IsEnabledMessageCompanion + 45;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return error;
        }
        throw null;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.signup.domain.SignupInteractor
    public final Completable ColorUtilsCompanion(UserActivity p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Completable completableFlutterError = this.ColorUtils.FlutterError(p0);
        int i4 = ColorUtils + 3;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return completableFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final RequestResult IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (RequestResult) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.signup.domain.SignupInteractor
    public final Single<RequestResult<SignupResponseVO>> FlutterError(String p0, String p1, String p2, String p3, String p4) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Intrinsics.checkNotNullParameter(p3, "");
        Intrinsics.checkNotNullParameter(p4, "");
        FacialBiometricLogKt.ColorUtilsCompanion("[SignupInteractorImpl][postSignupUser]");
        Single<Response<SignupResponse>> singleColorUtils = this.ColorUtils.ColorUtils(new SignupRequest(p0, p1, p2, p3, p4));
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.domain.SignupInteractorImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 73;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                RequestResult requestResult = (RequestResult) SignupInteractorImpl.IsEnabledMessageCompanion(1783964458, zznx.ColorUtils(), new Object[]{(Response) obj}, -1783964458, zznx.ColorUtils(), zznx.ColorUtils(), zznx.ColorUtils());
                int i5 = ColorUtilsCompanion + 103;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return requestResult;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single<RequestResult<SignupResponseVO>> singleOnErrorReturn = singleColorUtils.map(new Function() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.domain.SignupInteractorImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 119;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                RequestResult requestResult = (RequestResult) SignupInteractorImpl.IsEnabledMessageCompanion(1877142929, zznx.ColorUtils(), new Object[]{function1, obj}, -1877142927, zznx.ColorUtils(), zznx.ColorUtils(), zznx.ColorUtils());
                int i4 = FlutterError + 11;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return requestResult;
            }
        }).onErrorReturn(new Function() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.domain.SignupInteractorImpl$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 13;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                RequestResult requestResultColorUtilsCompanion = SignupInteractorImpl.ColorUtilsCompanion((Throwable) obj);
                int i5 = ColorUtils + 73;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return requestResultColorUtilsCompanion;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleOnErrorReturn, "");
        int i2 = ColorUtils + 67;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return singleOnErrorReturn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        RequestResult.Error error;
        Response response = (Response) objArr[0];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        StringBuilder sb = new StringBuilder("[SignupInteractorImpl][postSignupUser] Sucesso ");
        sb.append(response);
        FacialBiometricLogKt.ColorUtilsCompanion(sb.toString());
        if (response.rawResponse.code() == 201) {
            T t = response.body;
            Intrinsics.checkNotNull(t, "");
            error = new RequestResult.Success(SignupResponseMapperKt.IsEnabledMessage((SignupResponse) t));
        } else {
            int iCode = response.rawResponse.code();
            error = new RequestResult.Error(new FacialBiometricsResult.BiometryException(Integer.valueOf(iCode), response.rawResponse.message()));
        }
        int i2 = IsEnabledMessageCompanion + 103;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return error;
        }
        throw null;
    }

    private static final RequestResult ColorUtils(Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        FacialBiometricLogKt.ColorUtilsCompanion("[SignupInteractorImpl][postSignupUser] Erro");
        RequestResult.Error error = new RequestResult.Error(new FacialBiometricsResult.BiometryException(null, th.getMessage(), 1, null));
        int i2 = ColorUtils + 27;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 30 / 0;
        }
        return error;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/signup/domain/SignupInteractorImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(function1, obj);
        }
        IsEnabledMessageCompanion(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Response response = (Response) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        RequestResult requestResult = (RequestResult) IsEnabledMessageCompanion(-830471550, zznx.ColorUtils(), new Object[]{response}, 830471551, zznx.ColorUtils(), zznx.ColorUtils(), zznx.ColorUtils());
        int i3 = ColorUtils + 101;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return requestResult;
    }

    private static final RequestResult IsEnabledMessage(Response response) {
        return (RequestResult) IsEnabledMessageCompanion(-830471550, zznx.ColorUtils(), new Object[]{response}, 830471551, zznx.ColorUtils(), zznx.ColorUtils(), zznx.ColorUtils());
    }

    static {
        int i = FlutterError + 67;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ RequestResult FlutterError(Response response) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(response);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        RequestResult requestResultColorUtilsCompanion = ColorUtilsCompanion(response);
        int i3 = ColorUtils + 121;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return requestResultColorUtilsCompanion;
    }

    public static /* synthetic */ RequestResult IsEnabledMessage(Function1 function1, Object obj) {
        return (RequestResult) IsEnabledMessageCompanion(1877142929, zznx.ColorUtils(), new Object[]{function1, obj}, -1877142927, zznx.ColorUtils(), zznx.ColorUtils(), zznx.ColorUtils());
    }

    public static /* synthetic */ RequestResult IsEnabledMessage(Throwable th) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        RequestResult requestResultIsEnabledMessageCompanion = IsEnabledMessageCompanion(th);
        int i4 = ColorUtils + 75;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return requestResultIsEnabledMessageCompanion;
        }
        throw null;
    }

    public static /* synthetic */ RequestResult ColorUtilsCompanion(Throwable th) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        RequestResult requestResultColorUtils = ColorUtils(th);
        int i4 = ColorUtils + 37;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return requestResultColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ RequestResult IsEnabledMessageCompanion(Response response) {
        return (RequestResult) IsEnabledMessageCompanion(1783964458, zznx.ColorUtils(), new Object[]{response}, -1783964458, zznx.ColorUtils(), zznx.ColorUtils(), zznx.ColorUtils());
    }

    public static /* synthetic */ RequestResult FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(function1, obj);
        }
        ColorUtilsCompanion(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
