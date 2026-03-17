package br.com.xpinc.mobile.facialbiometrics.core.domain;

import br.com.xpinc.mobile.commons.extensions.MoshiUtilsKt;
import br.com.xpinc.mobile.facialbiometrics.configuration.models.OtpToken;
import br.com.xpinc.mobile.facialbiometrics.configuration.response.FacialBiometricsResult;
import br.com.xpinc.mobile.facialbiometrics.core.data.FacialBiometricsRepository;
import br.com.xpinc.mobile.facialbiometrics.core.data.models.request.ChallengeDataRequest;
import br.com.xpinc.mobile.facialbiometrics.core.data.models.request.SendChallengeRequest;
import br.com.xpinc.mobile.facialbiometrics.core.data.models.response.ChallengeDataResponse;
import br.com.xpinc.mobile.facialbiometrics.core.data.models.response.TransactionResultResponse;
import br.com.xpinc.mobile.facialbiometrics.network.RequestResult;
import br.com.xpinc.mobile.facialbiometrics.shared.extensions.ResponseExtensionsKt;
import io.flutter.plugins.pathprovider.Messages$PathProviderApi$$ExternalSyntheticLambda6;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\n0\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0012"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/core/domain/FacialBiometricsLegacyInteractorImpl;", "Lbr/com/xpinc/mobile/facialbiometrics/core/domain/FacialBiometricsLegacyInteractor;", "Lbr/com/xpinc/mobile/facialbiometrics/core/data/FacialBiometricsRepository;", "p0", "<init>", "(Lbr/com/xpinc/mobile/facialbiometrics/core/data/FacialBiometricsRepository;)V", "", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/models/OtpToken;", "p1", "Lio/reactivex/Single;", "Lbr/com/xpinc/mobile/facialbiometrics/network/RequestResult;", "Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/response/ChallengeDataResponse;", "FlutterError", "(Ljava/lang/String;Lbr/com/xpinc/mobile/facialbiometrics/configuration/models/OtpToken;)Lio/reactivex/Single;", "Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/request/SendChallengeRequest;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$BiometrySuccess;", "ColorUtils", "(Ljava/lang/String;Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/request/SendChallengeRequest;)Lio/reactivex/Single;", "Lbr/com/xpinc/mobile/facialbiometrics/core/data/FacialBiometricsRepository;", "ColorUtilsCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FacialBiometricsLegacyInteractorImpl implements FacialBiometricsLegacyInteractor {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final FacialBiometricsRepository ColorUtilsCompanion;

    public static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = (~(i7 | i4)) | i2;
        int i9 = ~i2;
        int i10 = ~(i7 | i9);
        int i11 = ~i4;
        int i12 = i10 | (~(i9 | i11));
        int i13 = (~(i4 | i9)) | (~(i7 | i11));
        int i14 = i3 + i2 + i + (417615942 * i5) + (566850886 * i6);
        int i15 = i14 * i14;
        int i16 = ((-370608051) * i3) + 147849216 + ((-2147356519) * i2) + (i8 * 1776748468) + (i12 * 1776748468) + (1776748468 * i13) + (1406140416 * i) + ((-354418688) * i5) + ((-85983232) * i6) + ((-608960512) * i15);
        int i17 = (i3 * (-1357469509)) + 140661806 + (i2 * (-1357469617)) + (i8 * 108) + (i12 * 108) + (i13 * 108) + (i * (-1357469401)) + (i5 * 1137340586) + (i6 * 304092074) + (i15 * 1282146304);
        if (i16 + (i17 * i17 * 1158414336) != 1) {
            return IsEnabledMessage(objArr);
        }
        Throwable th = (Throwable) objArr[0];
        int i18 = 2 % 2;
        int i19 = ColorUtils + 19;
        ColorUtilsCompanion = i19 % 128;
        int i20 = i19 % 2;
        RequestResult requestResultIsEnabledMessageCompanion = IsEnabledMessageCompanion(th);
        int i21 = ColorUtils + 119;
        ColorUtilsCompanion = i21 % 128;
        int i22 = i21 % 2;
        return requestResultIsEnabledMessageCompanion;
    }

    public FacialBiometricsLegacyInteractorImpl(FacialBiometricsRepository facialBiometricsRepository) {
        Intrinsics.checkNotNullParameter(facialBiometricsRepository, "");
        this.ColorUtilsCompanion = facialBiometricsRepository;
    }

    private static final RequestResult ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        RequestResult requestResult = (RequestResult) function1.invoke(obj);
        int i4 = ColorUtils + 109;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return requestResult;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.core.domain.FacialBiometricsLegacyInteractor
    public final Single<RequestResult<ChallengeDataResponse>> FlutterError(String p0, OtpToken p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Single<Response<ChallengeDataResponse>> singleIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion(p0, new ChallengeDataRequest(p1.getOtpToken()));
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.core.domain.FacialBiometricsLegacyInteractorImpl$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 59;
                FlutterError = i3 % 128;
                Response response = (Response) obj;
                if (i3 % 2 != 0) {
                    return FacialBiometricsLegacyInteractorImpl.FlutterError(response);
                }
                FacialBiometricsLegacyInteractorImpl.FlutterError(response);
                throw null;
            }
        };
        Single<RequestResult<ChallengeDataResponse>> singleOnErrorReturn = singleIsEnabledMessageCompanion.map(new Function() { // from class: br.com.xpinc.mobile.facialbiometrics.core.domain.FacialBiometricsLegacyInteractorImpl$$ExternalSyntheticLambda4
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 9;
                IsEnabledMessageCompanion = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    FacialBiometricsLegacyInteractorImpl.FlutterError(function1, obj);
                    throw null;
                }
                RequestResult requestResultFlutterError = FacialBiometricsLegacyInteractorImpl.FlutterError(function1, obj);
                int i4 = IsEnabledMessageCompanion + 27;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return requestResultFlutterError;
                }
                obj2.hashCode();
                throw null;
            }
        }).onErrorReturn(new Function() { // from class: br.com.xpinc.mobile.facialbiometrics.core.domain.FacialBiometricsLegacyInteractorImpl$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 33;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                RequestResult requestResult = (RequestResult) FacialBiometricsLegacyInteractorImpl.ColorUtilsCompanion(new Object[]{(Throwable) obj}, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), 1609878213, -1609878213, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion());
                int i5 = ColorUtils + 91;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return requestResult;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleOnErrorReturn, "");
        int i2 = ColorUtils + 39;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return singleOnErrorReturn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final RequestResult IsEnabledMessage(Response response) {
        String json;
        RequestResult.Error error;
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(response, "");
            ResponseExtensionsKt.FlutterError(response);
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(response, "");
        if (ResponseExtensionsKt.FlutterError(response)) {
            T t = response.body;
            Intrinsics.checkNotNull(t, "");
            error = new RequestResult.Success((ChallengeDataResponse) t);
            int i3 = ColorUtils + 7;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 4 / 3;
            }
        } else {
            int iCode = response.rawResponse.code();
            ChallengeDataResponse challengeDataResponse = (ChallengeDataResponse) response.body;
            if (challengeDataResponse != null) {
                int i5 = ColorUtils + 115;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                json = MoshiUtilsKt.FlutterError().adapter(ChallengeDataResponse.class).lenient().toJson(challengeDataResponse);
                Intrinsics.checkNotNullExpressionValue(json, "");
            } else {
                json = null;
            }
            error = new RequestResult.Error(new FacialBiometricsResult.BiometryException(Integer.valueOf(iCode), json));
        }
        int i7 = ColorUtils + 43;
        ColorUtilsCompanion = i7 % 128;
        if (i7 % 2 != 0) {
            return error;
        }
        throw null;
    }

    private static final RequestResult IsEnabledMessage(Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        RequestResult.Error error = new RequestResult.Error(new FacialBiometricsResult.BiometryException(null, th.getMessage(), 1, null));
        int i2 = ColorUtilsCompanion + 63;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return error;
        }
        throw null;
    }

    private static final RequestResult IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        RequestResult requestResult = (RequestResult) function1.invoke(obj);
        int i3 = ColorUtilsCompanion + 119;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return requestResult;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.core.domain.FacialBiometricsLegacyInteractor
    public final Single<RequestResult<FacialBiometricsResult.BiometrySuccess>> ColorUtils(String p0, final SendChallengeRequest p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Single<Response<TransactionResultResponse>> singleFlutterError = this.ColorUtilsCompanion.FlutterError(p0, p1);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.core.domain.FacialBiometricsLegacyInteractorImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 7;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                RequestResult requestResultIsEnabledMessageCompanion = FacialBiometricsLegacyInteractorImpl.IsEnabledMessageCompanion(p1, (Response) obj);
                int i5 = ColorUtils + 53;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return requestResultIsEnabledMessageCompanion;
                }
                throw null;
            }
        };
        Single<RequestResult<FacialBiometricsResult.BiometrySuccess>> singleOnErrorReturn = singleFlutterError.map(new Function() { // from class: br.com.xpinc.mobile.facialbiometrics.core.domain.FacialBiometricsLegacyInteractorImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 23;
                IsEnabledMessageCompanion = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    FacialBiometricsLegacyInteractorImpl.IsEnabledMessageCompanion(function1, obj);
                    obj2.hashCode();
                    throw null;
                }
                RequestResult requestResultIsEnabledMessageCompanion = FacialBiometricsLegacyInteractorImpl.IsEnabledMessageCompanion(function1, obj);
                int i4 = IsEnabledMessageCompanion + 11;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    return requestResultIsEnabledMessageCompanion;
                }
                obj2.hashCode();
                throw null;
            }
        }).onErrorReturn(new Function() { // from class: br.com.xpinc.mobile.facialbiometrics.core.domain.FacialBiometricsLegacyInteractorImpl$$ExternalSyntheticLambda2
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 111;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                RequestResult requestResult = (RequestResult) FacialBiometricsLegacyInteractorImpl.ColorUtilsCompanion(new Object[]{(Throwable) obj}, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), -241348149, 241348150, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion());
                int i5 = IsEnabledMessageCompanion + 73;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return requestResult;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleOnErrorReturn, "");
        int i2 = ColorUtils + 9;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 44 / 0;
        }
        return singleOnErrorReturn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final RequestResult ColorUtils(SendChallengeRequest sendChallengeRequest, Response response) {
        String json;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(sendChallengeRequest, "");
        Intrinsics.checkNotNullParameter(response, "");
        if (ResponseExtensionsKt.FlutterError(response)) {
            TransactionResultResponse transactionResultResponse = (TransactionResultResponse) response.body;
            return transactionResultResponse != null ? transactionResultResponse.getValid() ? new RequestResult.Success(new FacialBiometricsResult.BiometrySuccess(transactionResultResponse.getCodId(), sendChallengeRequest.getTransactionId())) : transactionResultResponse.getCodId() == 300.1d ? new RequestResult.Error(new FacialBiometricsResult.ChallengeError.Failed(transactionResultResponse.getCodId(), sendChallengeRequest.getTransactionId())) : new RequestResult.Error(new FacialBiometricsResult.ChallengeError.Blocked(transactionResultResponse.getCodId(), sendChallengeRequest.getTransactionId())) : new RequestResult.Error(new FacialBiometricsResult.ChallengeError.Blocked(Double.NaN, sendChallengeRequest.getTransactionId()));
        }
        int iCode = response.rawResponse.code();
        TransactionResultResponse transactionResultResponse2 = (TransactionResultResponse) response.body;
        if (transactionResultResponse2 != null) {
            json = MoshiUtilsKt.FlutterError().adapter(TransactionResultResponse.class).lenient().toJson(transactionResultResponse2);
            Intrinsics.checkNotNullExpressionValue(json, "");
        } else {
            json = null;
        }
        RequestResult.Error error = new RequestResult.Error(new FacialBiometricsResult.BiometryException(Integer.valueOf(iCode), json));
        int i4 = ColorUtils + 47;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return error;
    }

    private static final RequestResult IsEnabledMessageCompanion(Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        RequestResult.Error error = new RequestResult.Error(new FacialBiometricsResult.BiometryException(null, th.getMessage(), 1, null));
        int i2 = ColorUtils + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return error;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/core/domain/FacialBiometricsLegacyInteractorImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Throwable th = (Throwable) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            IsEnabledMessage(th);
            obj.hashCode();
            throw null;
        }
        RequestResult requestResultIsEnabledMessage = IsEnabledMessage(th);
        int i3 = ColorUtilsCompanion + 117;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return requestResultIsEnabledMessage;
        }
        throw null;
    }

    static {
        int i = IsEnabledMessageCompanion + 63;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ RequestResult IsEnabledMessageCompanion(SendChallengeRequest sendChallengeRequest, Response response) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        RequestResult requestResultColorUtils = ColorUtils(sendChallengeRequest, response);
        if (i3 != 0) {
            int i4 = 42 / 0;
        }
        return requestResultColorUtils;
    }

    public static /* synthetic */ RequestResult FlutterError(Response response) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        RequestResult requestResultIsEnabledMessage = IsEnabledMessage(response);
        int i4 = ColorUtilsCompanion + 91;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return requestResultIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ RequestResult ColorUtils(Throwable th) {
        return (RequestResult) ColorUtilsCompanion(new Object[]{th}, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), 1609878213, -1609878213, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ RequestResult FlutterError(Throwable th) {
        return (RequestResult) ColorUtilsCompanion(new Object[]{th}, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), -241348149, 241348150, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ RequestResult IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        RequestResult requestResultIsEnabledMessage = IsEnabledMessage(function1, obj);
        int i4 = ColorUtils + 7;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return requestResultIsEnabledMessage;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ RequestResult FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        RequestResult requestResultColorUtilsCompanion = ColorUtilsCompanion(function1, obj);
        int i4 = ColorUtilsCompanion + 31;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return requestResultColorUtilsCompanion;
    }
}
