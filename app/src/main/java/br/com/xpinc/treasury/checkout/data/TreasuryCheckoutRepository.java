package br.com.xpinc.treasury.checkout.data;

import br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/treasury/checkout/data/TreasuryCheckoutRepository;", "Lbr/com/xpinc/treasury/checkout/data/ITreasuryCheckoutRepository;", "Lbr/com/xpinc/treasury/checkout/data/TreasuryCheckoutService;", "p0", "<init>", "(Lbr/com/xpinc/treasury/checkout/data/TreasuryCheckoutService;)V", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionConfigResponse;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lio/reactivex/Single;", "FlutterError", "Lbr/com/xpinc/treasury/checkout/data/TreasuryCheckoutService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TreasuryCheckoutRepository implements ITreasuryCheckoutRepository {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final TreasuryCheckoutService FlutterError;

    @Inject
    public TreasuryCheckoutRepository(TreasuryCheckoutService treasuryCheckoutService) {
        Intrinsics.checkNotNullParameter(treasuryCheckoutService, "");
        this.FlutterError = treasuryCheckoutService;
    }

    @Override // br.com.xpinc.treasury.checkout.data.ITreasuryCheckoutRepository
    public final Single<AcquisitionConfigResponse> ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<AcquisitionConfigResponse> singleColorUtils = this.FlutterError.ColorUtils(p0);
        int i4 = IsEnabledMessageCompanion + 57;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return singleColorUtils;
        }
        throw null;
    }
}
