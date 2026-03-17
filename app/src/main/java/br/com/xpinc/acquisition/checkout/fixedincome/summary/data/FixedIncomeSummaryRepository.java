package br.com.xpinc.acquisition.checkout.fixedincome.summary.data;

import br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/summary/data/FixedIncomeSummaryRepository;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/summary/data/IFixedIncomeSummaryRepository;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/summary/data/FixedIncomeSummaryService;", "p0", "<init>", "(Lbr/com/xpinc/acquisition/checkout/fixedincome/summary/data/FixedIncomeSummaryService;)V", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionConfigResponse;", "FlutterError", "(Ljava/lang/String;)Lio/reactivex/Single;", "ColorUtils", "Lbr/com/xpinc/acquisition/checkout/fixedincome/summary/data/FixedIncomeSummaryService;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FixedIncomeSummaryRepository implements IFixedIncomeSummaryRepository {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final FixedIncomeSummaryService IsEnabledMessage;

    @Inject
    public FixedIncomeSummaryRepository(FixedIncomeSummaryService fixedIncomeSummaryService) {
        Intrinsics.checkNotNullParameter(fixedIncomeSummaryService, "");
        this.IsEnabledMessage = fixedIncomeSummaryService;
    }

    public final Single<AcquisitionConfigResponse> FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<AcquisitionConfigResponse> singleFlutterError = this.IsEnabledMessage.FlutterError(p0);
        int i4 = IsEnabledMessageCompanion + 69;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return singleFlutterError;
    }
}
