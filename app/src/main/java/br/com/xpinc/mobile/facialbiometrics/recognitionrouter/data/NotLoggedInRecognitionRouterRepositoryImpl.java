package br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data;

import br.com.xpinc.mobile.facialbiometrics.configuration.mapper.FacialBiometricsResultMapperKt;
import br.com.xpinc.mobile.facialbiometrics.network.datasource.PostUserActivityRemoteDataSource;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.request.VerifyRequest;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.InitializeDataResponse;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.UserStatusResponse;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.VerifyResponse;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.service.RecognitionRouterService;
import br.com.xpinc.mobile.facialbiometrics.signup.data.models.request.UserActivity;
import io.reactivex.Completable;
import io.reactivex.Single;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\t0\b2\u0006\u0010\u0003\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\t0\bH\u0016¢\u0006\u0004\b\u0012\u0010\fJ\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\bH\u0016¢\u0006\u0004\b\u0013\u0010\fJ\u0017\u0010\u0012\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0012\u0010\u0016R\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0017R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0018"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/NotLoggedInRecognitionRouterRepositoryImpl;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/RecognitionRouterRepository;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/service/RecognitionRouterService;", "p0", "Lbr/com/xpinc/mobile/facialbiometrics/network/datasource/PostUserActivityRemoteDataSource;", "p1", "<init>", "(Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/service/RecognitionRouterService;Lbr/com/xpinc/mobile/facialbiometrics/network/datasource/PostUserActivityRemoteDataSource;)V", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/response/InitializeDataResponse;", "IsEnabledMessage", "()Lio/reactivex/Single;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/request/VerifyRequest;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/response/VerifyResponse;", "FlutterError", "(Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/request/VerifyRequest;)Lio/reactivex/Single;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/response/UserStatusResponse;", "ColorUtilsCompanion", "ColorUtils", "Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/request/UserActivity;", "Lio/reactivex/Completable;", "(Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/request/UserActivity;)Lio/reactivex/Completable;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/service/RecognitionRouterService;", "Lbr/com/xpinc/mobile/facialbiometrics/network/datasource/PostUserActivityRemoteDataSource;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NotLoggedInRecognitionRouterRepositoryImpl implements RecognitionRouterRepository {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final PostUserActivityRemoteDataSource IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final RecognitionRouterService ColorUtils;

    public NotLoggedInRecognitionRouterRepositoryImpl(RecognitionRouterService recognitionRouterService, PostUserActivityRemoteDataSource postUserActivityRemoteDataSource) {
        Intrinsics.checkNotNullParameter(recognitionRouterService, "");
        Intrinsics.checkNotNullParameter(postUserActivityRemoteDataSource, "");
        this.ColorUtils = recognitionRouterService;
        this.IsEnabledMessage = postUserActivityRemoteDataSource;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.RecognitionRouterRepository
    public final Single<Response<InitializeDataResponse>> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtils.IsEnabledMessageCompanion();
            throw null;
        }
        Single<Response<InitializeDataResponse>> singleIsEnabledMessageCompanion = this.ColorUtils.IsEnabledMessageCompanion();
        int i3 = IsEnabledMessageCompanion + 33;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 91 / 0;
        }
        return singleIsEnabledMessageCompanion;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.RecognitionRouterRepository
    public final Single<Response<VerifyResponse>> FlutterError(VerifyRequest p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<Response<VerifyResponse>> singleColorUtils = this.ColorUtils.ColorUtils(p0);
        int i4 = IsEnabledMessage + 27;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return singleColorUtils;
        }
        throw null;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.RecognitionRouterRepository
    public final Single<Response<UserStatusResponse>> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Single<Response<UserStatusResponse>> singleColorUtilsCompanion = this.ColorUtils.ColorUtilsCompanion();
        int i4 = IsEnabledMessage + 49;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleColorUtilsCompanion;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.RecognitionRouterRepository
    public final Single<UserStatusResponse> ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            FacialBiometricsResultMapperKt.ColorUtilsCompanion(this.ColorUtils.ColorUtilsCompanion());
            throw null;
        }
        Single<UserStatusResponse> singleColorUtilsCompanion = FacialBiometricsResultMapperKt.ColorUtilsCompanion(this.ColorUtils.ColorUtilsCompanion());
        int i3 = IsEnabledMessage + 101;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 30 / 0;
        }
        return singleColorUtilsCompanion;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.RecognitionRouterRepository
    public final Completable ColorUtilsCompanion(UserActivity p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Completable completableIsEnabledMessage = this.IsEnabledMessage.IsEnabledMessage(p0);
        int i4 = IsEnabledMessage + 125;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 6 / 0;
        }
        return completableIsEnabledMessage;
    }
}
