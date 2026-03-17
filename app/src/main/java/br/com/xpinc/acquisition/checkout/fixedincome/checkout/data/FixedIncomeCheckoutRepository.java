package br.com.xpinc.acquisition.checkout.fixedincome.checkout.data;

import br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/checkout/data/FixedIncomeCheckoutRepository;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/checkout/data/IFixedIncomeCheckoutRepository;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/checkout/data/FixedIncomeCheckoutService;", "p0", "<init>", "(Lbr/com/xpinc/acquisition/checkout/fixedincome/checkout/data/FixedIncomeCheckoutService;)V", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionConfigResponse;", "IsEnabledMessage", "(Ljava/lang/String;)Lio/reactivex/Single;", "ColorUtils", "Lbr/com/xpinc/acquisition/checkout/fixedincome/checkout/data/FixedIncomeCheckoutService;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FixedIncomeCheckoutRepository implements IFixedIncomeCheckoutRepository {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final FixedIncomeCheckoutService IsEnabledMessageCompanion;

    @Inject
    public FixedIncomeCheckoutRepository(FixedIncomeCheckoutService fixedIncomeCheckoutService) {
        Intrinsics.checkNotNullParameter(fixedIncomeCheckoutService, "");
        this.IsEnabledMessageCompanion = fixedIncomeCheckoutService;
    }

    public final Single<AcquisitionConfigResponse> IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.IsEnabledMessageCompanion.FlutterError(p0);
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Single<AcquisitionConfigResponse> singleFlutterError = this.IsEnabledMessageCompanion.FlutterError(p0);
        int i3 = FlutterError + 85;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return singleFlutterError;
    }
}
