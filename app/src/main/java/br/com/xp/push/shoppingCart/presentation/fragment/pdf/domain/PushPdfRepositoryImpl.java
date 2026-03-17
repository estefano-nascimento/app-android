package br.com.xp.push.shoppingCart.presentation.fragment.pdf.domain;

import br.com.xp.push.shoppingCart.presentation.fragment.pdf.data.PushPdfService;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/domain/PushPdfRepositoryImpl;", "Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/domain/PushPdfRepository;", "Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/data/PushPdfService;", "p0", "<init>", "(Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/data/PushPdfService;)V", "", "Lio/reactivex/Single;", "Lokhttp3/ResponseBody;", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Lio/reactivex/Single;", "ColorUtils", "Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/data/PushPdfService;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PushPdfRepositoryImpl implements PushPdfRepository {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final PushPdfService ColorUtilsCompanion;

    @Inject
    public PushPdfRepositoryImpl(PushPdfService pushPdfService) {
        Intrinsics.checkNotNullParameter(pushPdfService, "");
        this.ColorUtilsCompanion = pushPdfService;
    }

    @Override // br.com.xp.push.shoppingCart.presentation.fragment.pdf.domain.PushPdfRepository
    public final Single<ResponseBody> IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtilsCompanion.IsEnabledMessage(p0);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Single<ResponseBody> singleIsEnabledMessage = this.ColorUtilsCompanion.IsEnabledMessage(p0);
        int i3 = ColorUtilsCompanion + 61;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return singleIsEnabledMessage;
    }
}
