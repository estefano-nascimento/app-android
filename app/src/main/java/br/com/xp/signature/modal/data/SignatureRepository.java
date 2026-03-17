package br.com.xp.signature.modal.data;

import br.com.xp.components.keyboard.model.KeyResponse;
import br.com.xp.signature.modal.data.service.SignatureService;
import br.com.xp.signature.modal.domain.SignatureContract;
import io.reactivex.Single;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\f"}, d2 = {"Lbr/com/xp/signature/modal/data/SignatureRepository;", "Lbr/com/xp/signature/modal/domain/SignatureContract$IRepository;", "Lbr/com/xp/signature/modal/data/service/SignatureService;", "p0", "<init>", "(Lbr/com/xp/signature/modal/data/service/SignatureService;)V", "Lio/reactivex/Single;", "Lretrofit2/Response;", "", "Lbr/com/xp/components/keyboard/model/KeyResponse;", "ColorUtilsCompanion", "()Lio/reactivex/Single;", "Lbr/com/xp/signature/modal/data/service/SignatureService;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SignatureRepository implements SignatureContract.IRepository {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SignatureService FlutterError;

    @Inject
    public SignatureRepository(SignatureService signatureService) {
        Intrinsics.checkNotNullParameter(signatureService, "");
        this.FlutterError = signatureService;
    }

    @Override // br.com.xp.signature.modal.domain.SignatureContract.IRepository
    public final Single<Response<List<KeyResponse>>> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Single<Response<List<KeyResponse>>> singleIsEnabledMessageCompanion = this.FlutterError.IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 29;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return singleIsEnabledMessageCompanion;
        }
        throw null;
    }
}
