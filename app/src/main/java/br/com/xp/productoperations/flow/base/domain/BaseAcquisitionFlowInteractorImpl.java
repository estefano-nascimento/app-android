package br.com.xp.productoperations.flow.base.domain;

import br.com.xp.productoperations.acquisition.data.AcquisitionFlowValidationCache;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xp/productoperations/flow/base/domain/BaseAcquisitionFlowInteractorImpl;", "Lbr/com/xp/productoperations/flow/base/domain/BaseAcquisitionFlowInteractor;", "Lbr/com/xp/productoperations/acquisition/data/AcquisitionFlowValidationCache;", "p0", "<init>", "(Lbr/com/xp/productoperations/acquisition/data/AcquisitionFlowValidationCache;)V", "", "IsEnabledMessage", "()Z", "ColorUtilsCompanion", "Lbr/com/xp/productoperations/acquisition/data/AcquisitionFlowValidationCache;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class BaseAcquisitionFlowInteractorImpl implements BaseAcquisitionFlowInteractor {
    private static int ColorUtils = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final AcquisitionFlowValidationCache FlutterError;

    public BaseAcquisitionFlowInteractorImpl(AcquisitionFlowValidationCache acquisitionFlowValidationCache) {
        Intrinsics.checkNotNullParameter(acquisitionFlowValidationCache, "");
        this.FlutterError = acquisitionFlowValidationCache;
    }

    @Override // br.com.xp.productoperations.flow.base.domain.BaseAcquisitionFlowInteractor
    public final boolean IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsEnabledMessage = this.FlutterError.IsEnabledMessage();
        int i4 = FlutterError + 83;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return zIsEnabledMessage;
    }
}
