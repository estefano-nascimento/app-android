package br.com.xpinc.login.tokenlegacy.registration.dinamo.data;

import br.com.xp.shared.repositories.model.WhitelabelConfig;
import br.com.xpinc.login.tokenlegacy.core.data.model.ApiRequest;
import br.com.xpinc.login.tokenlegacy.core.data.model.TokenStamp;
import br.com.xpinc.login.tokenlegacy.registration.dinamo.data.model.EnrollResponse;
import br.com.xpinc.login.tokenlegacy.registration.dinamo.data.model.SeedDinamoResponse;
import br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationRepository;
import br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.service.DinamoRegistrationService;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ;\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u000b0\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000f2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\u0014\u0010\u000eJ)\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u000b0\n2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00150\bH\u0016¢\u0006\u0004\b\u0017\u0010\u000eJ)\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u000b0\n2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\u0012\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001a"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/data/DinamoRegistrationRepositoryImpl;", "Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/DinamoRegistrationRepository;", "Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/service/DinamoRegistrationService;", "p0", "Lbr/com/xp/shared/repositories/model/WhitelabelConfig;", "p1", "<init>", "(Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/service/DinamoRegistrationService;Lbr/com/xp/shared/repositories/model/WhitelabelConfig;)V", "Lbr/com/xpinc/login/tokenlegacy/core/data/model/ApiRequest;", "", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lokhttp3/ResponseBody;", "IsEnabledMessage", "(Lbr/com/xpinc/login/tokenlegacy/core/data/model/ApiRequest;)Lio/reactivex/Single;", "", "p2", "Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/data/model/EnrollResponse;", "ColorUtils", "(Ljava/lang/String;Lbr/com/xpinc/login/tokenlegacy/core/data/model/ApiRequest;Ljava/lang/String;)Lio/reactivex/Single;", "ColorUtilsCompanion", "Lbr/com/xpinc/login/tokenlegacy/core/data/model/TokenActivationRequest;", "Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/data/model/SeedDinamoResponse;", "IsEnabledMessageCompanion", "FlutterError", "Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/service/DinamoRegistrationService;", "Lbr/com/xp/shared/repositories/model/WhitelabelConfig;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DinamoRegistrationRepositoryImpl implements DinamoRegistrationRepository {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final WhitelabelConfig IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final DinamoRegistrationService ColorUtils;

    @Inject
    public DinamoRegistrationRepositoryImpl(DinamoRegistrationService dinamoRegistrationService, WhitelabelConfig whitelabelConfig) {
        Intrinsics.checkNotNullParameter(dinamoRegistrationService, "");
        Intrinsics.checkNotNullParameter(whitelabelConfig, "");
        this.ColorUtils = dinamoRegistrationService;
        this.IsEnabledMessageCompanion = whitelabelConfig;
    }

    @Override // br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationRepository
    public final Single<Response<ResponseBody>> IsEnabledMessage(ApiRequest p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<Response<ResponseBody>> singleFlutterError = this.ColorUtils.FlutterError();
        int i4 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 41 / 0;
        }
        return singleFlutterError;
    }

    @Override // br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationRepository
    public final Single<Response<EnrollResponse>> ColorUtils(String p0, ApiRequest p1, String p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Single<Response<EnrollResponse>> singleColorUtils = this.ColorUtils.ColorUtils(new TokenStamp(p0), p2, this.IsEnabledMessageCompanion.getServiceId());
        int i2 = IsEnabledMessage + 83;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return singleColorUtils;
        }
        throw null;
    }

    @Override // br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationRepository
    public final Single<Response<ResponseBody>> ColorUtilsCompanion(ApiRequest p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            return this.ColorUtils.ColorUtils();
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils.ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0040, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x004d, code lost:
    
        return r4.ColorUtils.ColorUtilsCompanion(r5.getRequest());
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001b, code lost:
    
        if (r5.getRequest() == null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0025, code lost:
    
        if (r5.getRequest() == null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
    
        r5 = io.reactivex.Single.error(new java.lang.IllegalArgumentException("Missing TokenActivationRequest parameter"));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, "");
        r1 = br.com.xpinc.login.tokenlegacy.registration.dinamo.data.DinamoRegistrationRepositoryImpl.IsEnabledMessage + 107;
        br.com.xpinc.login.tokenlegacy.registration.dinamo.data.DinamoRegistrationRepositoryImpl.IsEnabledMessageCompanion = r1 % 128;
        r1 = r1 % 2;
     */
    @Override // br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final io.reactivex.Single<retrofit2.Response<br.com.xpinc.login.tokenlegacy.registration.dinamo.data.model.SeedDinamoResponse>> IsEnabledMessageCompanion(br.com.xpinc.login.tokenlegacy.core.data.model.ApiRequest<br.com.xpinc.login.tokenlegacy.core.data.model.TokenActivationRequest> r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.login.tokenlegacy.registration.dinamo.data.DinamoRegistrationRepositoryImpl.IsEnabledMessageCompanion
            int r1 = r1 + 73
            int r2 = r1 % 128
            br.com.xpinc.login.tokenlegacy.registration.dinamo.data.DinamoRegistrationRepositoryImpl.IsEnabledMessage = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L1e
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            java.lang.Object r1 = r5.getRequest()
            r3 = 13
            int r3 = r3 / 0
            if (r1 != 0) goto L41
            goto L27
        L1e:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            java.lang.Object r1 = r5.getRequest()
            if (r1 != 0) goto L41
        L27:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Missing TokenActivationRequest parameter"
            r5.<init>(r1)
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            io.reactivex.Single r5 = io.reactivex.Single.error(r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r2)
            int r1 = br.com.xpinc.login.tokenlegacy.registration.dinamo.data.DinamoRegistrationRepositoryImpl.IsEnabledMessage
            int r1 = r1 + 107
            int r2 = r1 % 128
            br.com.xpinc.login.tokenlegacy.registration.dinamo.data.DinamoRegistrationRepositoryImpl.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            return r5
        L41:
            br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.service.DinamoRegistrationService r0 = r4.ColorUtils
            java.lang.Object r5 = r5.getRequest()
            br.com.xpinc.login.tokenlegacy.core.data.model.TokenActivationRequest r5 = (br.com.xpinc.login.tokenlegacy.core.data.model.TokenActivationRequest) r5
            io.reactivex.Single r5 = r0.ColorUtilsCompanion(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.login.tokenlegacy.registration.dinamo.data.DinamoRegistrationRepositoryImpl.IsEnabledMessageCompanion(br.com.xpinc.login.tokenlegacy.core.data.model.ApiRequest):io.reactivex.Single");
    }

    @Override // br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationRepository
    public final Single<Response<SeedDinamoResponse>> ColorUtils(ApiRequest p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            return this.ColorUtils.IsEnabledMessage();
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils.IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
