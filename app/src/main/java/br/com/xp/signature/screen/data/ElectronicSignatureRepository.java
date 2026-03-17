package br.com.xp.signature.screen.data;

import br.com.xp.components.keyboard.model.KeyResponse;
import br.com.xp.signature.forget.data.request.ResetSignatureRequest;
import br.com.xp.signature.screen.data.service.ElectronicSignatureService;
import br.com.xp.signature.screen.domain.ElectronicSignatureContract;
import io.reactivex.Single;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\n0\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0012"}, d2 = {"Lbr/com/xp/signature/screen/data/ElectronicSignatureRepository;", "Lbr/com/xp/signature/screen/domain/ElectronicSignatureContract$IRepository;", "Lbr/com/xp/signature/screen/data/service/ElectronicSignatureService;", "p0", "<init>", "(Lbr/com/xp/signature/screen/data/service/ElectronicSignatureService;)V", "", "", "p1", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lokhttp3/ResponseBody;", "IsEnabledMessage", "(ZLjava/lang/String;)Lio/reactivex/Single;", "", "Lbr/com/xp/components/keyboard/model/KeyResponse;", "ColorUtils", "()Lio/reactivex/Single;", "Lbr/com/xp/signature/screen/data/service/ElectronicSignatureService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ElectronicSignatureRepository implements ElectronicSignatureContract.IRepository {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final ElectronicSignatureService IsEnabledMessage;

    @Inject
    public ElectronicSignatureRepository(ElectronicSignatureService electronicSignatureService) {
        Intrinsics.checkNotNullParameter(electronicSignatureService, "");
        this.IsEnabledMessage = electronicSignatureService;
    }

    @Override // br.com.xp.signature.screen.domain.ElectronicSignatureContract.IRepository
    public final Single<Response<ResponseBody>> IsEnabledMessage(boolean p0, String p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        if (!p0) {
            return this.IsEnabledMessage.ColorUtils();
        }
        Single<Response<ResponseBody>> singleIsEnabledMessageCompanion = this.IsEnabledMessage.IsEnabledMessageCompanion(new ResetSignatureRequest(p1));
        int i4 = ColorUtilsCompanion + 27;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return singleIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.signature.screen.domain.ElectronicSignatureContract.IRepository
    public final Single<Response<List<KeyResponse>>> ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessage.IsEnabledMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Single<Response<List<KeyResponse>>> singleIsEnabledMessage = this.IsEnabledMessage.IsEnabledMessage();
        int i3 = FlutterError + 25;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 87 / 0;
        }
        return singleIsEnabledMessage;
    }
}
