package br.com.xpinc.mobile.facialbiometrics.signup.data;

import br.com.xpinc.mobile.facialbiometrics.network.datasource.PostUserActivityRemoteDataSource;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.InitializeDataResponse;
import br.com.xpinc.mobile.facialbiometrics.signup.data.models.request.SignupRequest;
import br.com.xpinc.mobile.facialbiometrics.signup.data.models.request.UserActivity;
import br.com.xpinc.mobile.facialbiometrics.signup.data.models.response.SignupResponse;
import br.com.xpinc.mobile.facialbiometrics.signup.data.service.SignupService;
import io.reactivex.Completable;
import io.reactivex.Single;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\n0\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/signup/data/SignupRepositoryImpl;", "Lbr/com/xpinc/mobile/facialbiometrics/signup/data/SignupRepository;", "Lbr/com/xpinc/mobile/facialbiometrics/signup/data/service/SignupService;", "p0", "Lbr/com/xpinc/mobile/facialbiometrics/network/datasource/PostUserActivityRemoteDataSource;", "p1", "<init>", "(Lbr/com/xpinc/mobile/facialbiometrics/signup/data/service/SignupService;Lbr/com/xpinc/mobile/facialbiometrics/network/datasource/PostUserActivityRemoteDataSource;)V", "Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/request/SignupRequest;", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/response/SignupResponse;", "ColorUtils", "(Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/request/SignupRequest;)Lio/reactivex/Single;", "Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/request/UserActivity;", "Lio/reactivex/Completable;", "FlutterError", "(Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/request/UserActivity;)Lio/reactivex/Completable;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/response/InitializeDataResponse;", "ColorUtilsCompanion", "()Lio/reactivex/Single;", "Lbr/com/xpinc/mobile/facialbiometrics/signup/data/service/SignupService;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/facialbiometrics/network/datasource/PostUserActivityRemoteDataSource;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SignupRepositoryImpl implements SignupRepository {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SignupService FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final PostUserActivityRemoteDataSource IsEnabledMessageCompanion;

    public SignupRepositoryImpl(SignupService signupService, PostUserActivityRemoteDataSource postUserActivityRemoteDataSource) {
        Intrinsics.checkNotNullParameter(signupService, "");
        Intrinsics.checkNotNullParameter(postUserActivityRemoteDataSource, "");
        this.FlutterError = signupService;
        this.IsEnabledMessageCompanion = postUserActivityRemoteDataSource;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.signup.data.SignupRepository
    public final Single<Response<SignupResponse>> ColorUtils(SignupRequest p0) {
        Single<Response<SignupResponse>> singleIsEnabledMessage;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            singleIsEnabledMessage = this.FlutterError.IsEnabledMessage(p0);
            int i3 = 48 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            singleIsEnabledMessage = this.FlutterError.IsEnabledMessage(p0);
        }
        int i4 = IsEnabledMessageCompanion + 23;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return singleIsEnabledMessage;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.signup.data.SignupRepository
    public final Completable FlutterError(UserActivity p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Completable completableIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage(p0);
        int i4 = FlutterError + 1;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 86 / 0;
        }
        return completableIsEnabledMessage;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.signup.data.SignupRepository
    public final Single<Response<InitializeDataResponse>> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.FlutterError.ColorUtilsCompanion();
        }
        this.FlutterError.ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
