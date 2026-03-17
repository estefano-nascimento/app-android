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
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\t0\b2\u0006\u0010\u0003\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\t0\bH\u0016¢\u0006\u0004\b\u0012\u0010\fJ\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\bH\u0016¢\u0006\u0004\b\u0013\u0010\fJ\u0017\u0010\u0012\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0012\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0017R\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/RecognitionRouterRepositoryImpl;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/RecognitionRouterRepository;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/service/RecognitionRouterService;", "p0", "Lbr/com/xpinc/mobile/facialbiometrics/network/datasource/PostUserActivityRemoteDataSource;", "p1", "<init>", "(Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/service/RecognitionRouterService;Lbr/com/xpinc/mobile/facialbiometrics/network/datasource/PostUserActivityRemoteDataSource;)V", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/response/InitializeDataResponse;", "IsEnabledMessage", "()Lio/reactivex/Single;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/request/VerifyRequest;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/response/VerifyResponse;", "FlutterError", "(Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/request/VerifyRequest;)Lio/reactivex/Single;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/response/UserStatusResponse;", "ColorUtilsCompanion", "ColorUtils", "Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/request/UserActivity;", "Lio/reactivex/Completable;", "(Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/request/UserActivity;)Lio/reactivex/Completable;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/service/RecognitionRouterService;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/facialbiometrics/network/datasource/PostUserActivityRemoteDataSource;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RecognitionRouterRepositoryImpl implements RecognitionRouterRepository {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final RecognitionRouterService IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final PostUserActivityRemoteDataSource FlutterError;

    public RecognitionRouterRepositoryImpl(RecognitionRouterService recognitionRouterService, PostUserActivityRemoteDataSource postUserActivityRemoteDataSource) {
        Intrinsics.checkNotNullParameter(recognitionRouterService, "");
        Intrinsics.checkNotNullParameter(postUserActivityRemoteDataSource, "");
        this.IsEnabledMessageCompanion = recognitionRouterService;
        this.FlutterError = postUserActivityRemoteDataSource;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.RecognitionRouterRepository
    public final Single<Response<InitializeDataResponse>> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Single<Response<InitializeDataResponse>> singleColorUtils = this.IsEnabledMessageCompanion.ColorUtils();
        int i4 = ColorUtilsCompanion + 109;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return singleColorUtils;
        }
        throw null;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.RecognitionRouterRepository
    public final Single<Response<VerifyResponse>> FlutterError(VerifyRequest p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<Response<VerifyResponse>> singleFlutterError = this.IsEnabledMessageCompanion.FlutterError(p0);
        int i4 = IsEnabledMessageCompanion + 75;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleFlutterError;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.RecognitionRouterRepository
    public final Single<Response<UserStatusResponse>> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Single<Response<UserStatusResponse>> singleIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 119;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleIsEnabledMessage;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.RecognitionRouterRepository
    public final Single<UserStatusResponse> ColorUtils() {
        Single<UserStatusResponse> singleColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            singleColorUtilsCompanion = FacialBiometricsResultMapperKt.ColorUtilsCompanion(this.IsEnabledMessageCompanion.IsEnabledMessage());
            int i3 = 40 / 0;
        } else {
            singleColorUtilsCompanion = FacialBiometricsResultMapperKt.ColorUtilsCompanion(this.IsEnabledMessageCompanion.IsEnabledMessage());
        }
        int i4 = ColorUtilsCompanion + 79;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleColorUtilsCompanion;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.RecognitionRouterRepository
    public final Completable ColorUtilsCompanion(UserActivity p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.FlutterError.IsEnabledMessage(p0);
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Completable completableIsEnabledMessage = this.FlutterError.IsEnabledMessage(p0);
        int i3 = ColorUtilsCompanion + 71;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 91 / 0;
        }
        return completableIsEnabledMessage;
    }
}
