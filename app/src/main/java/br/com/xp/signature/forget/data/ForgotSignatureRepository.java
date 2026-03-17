package br.com.xp.signature.forget.data;

import br.com.xp.signature.forget.data.request.ResetSignatureRequest;
import br.com.xp.signature.forget.data.service.ForgotSignatureService;
import br.com.xp.signature.forget.domain.ForgotSignatureContract;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xp/signature/forget/data/ForgotSignatureRepository;", "Lbr/com/xp/signature/forget/domain/ForgotSignatureContract$IRepository;", "Lbr/com/xp/signature/forget/data/service/ForgotSignatureService;", "p0", "<init>", "(Lbr/com/xp/signature/forget/data/service/ForgotSignatureService;)V", "", "", "p1", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lokhttp3/ResponseBody;", "IsEnabledMessage", "(ZLjava/lang/String;)Lio/reactivex/Single;", "IsEnabledMessageCompanion", "Lbr/com/xp/signature/forget/data/service/ForgotSignatureService;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ForgotSignatureRepository implements ForgotSignatureContract.IRepository {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ForgotSignatureService FlutterError;

    @Inject
    public ForgotSignatureRepository(ForgotSignatureService forgotSignatureService) {
        Intrinsics.checkNotNullParameter(forgotSignatureService, "");
        this.FlutterError = forgotSignatureService;
    }

    @Override // br.com.xp.signature.forget.domain.ForgotSignatureContract.IRepository
    public final Single<Response<ResponseBody>> IsEnabledMessage(boolean p0, String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        if (p0) {
            Single<Response<ResponseBody>> singleColorUtilsCompanion = this.FlutterError.ColorUtilsCompanion(new ResetSignatureRequest(p1));
            int i2 = IsEnabledMessage + 53;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return singleColorUtilsCompanion;
            }
            throw null;
        }
        Single<Response<ResponseBody>> singleIsEnabledMessage = this.FlutterError.IsEnabledMessage();
        int i3 = IsEnabledMessage + 25;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return singleIsEnabledMessage;
        }
        throw null;
    }
}
