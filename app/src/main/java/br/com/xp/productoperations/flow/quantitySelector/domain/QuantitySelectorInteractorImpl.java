package br.com.xp.productoperations.flow.quantitySelector.domain;

import br.com.xp.productoperations.acquisition.data.AcquisitionFlowValidationCache;
import br.com.xp.productoperations.flow.base.domain.BaseAcquisitionFlowInteractorImpl;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xp/productoperations/flow/quantitySelector/domain/QuantitySelectorInteractorImpl;", "Lbr/com/xp/productoperations/flow/base/domain/BaseAcquisitionFlowInteractorImpl;", "Lbr/com/xp/productoperations/flow/quantitySelector/domain/QuantitySelectorInteractor;", "Lbr/com/xp/productoperations/acquisition/data/AcquisitionFlowValidationCache;", "p0", "<init>", "(Lbr/com/xp/productoperations/acquisition/data/AcquisitionFlowValidationCache;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class QuantitySelectorInteractorImpl extends BaseAcquisitionFlowInteractorImpl implements QuantitySelectorInteractor {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public QuantitySelectorInteractorImpl(AcquisitionFlowValidationCache acquisitionFlowValidationCache) {
        super(acquisitionFlowValidationCache);
        Intrinsics.checkNotNullParameter(acquisitionFlowValidationCache, "");
    }
}
