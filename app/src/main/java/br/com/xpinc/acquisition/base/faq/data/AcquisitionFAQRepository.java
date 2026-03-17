package br.com.xpinc.acquisition.base.faq.data;

import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/acquisition/base/faq/data/AcquisitionFAQRepository;", "Lbr/com/xpinc/acquisition/base/faq/data/IAcquisitionFAQRepository;", "Lbr/com/xpinc/acquisition/base/faq/data/AcquisitionFAQService;", "p0", "<init>", "(Lbr/com/xpinc/acquisition/base/faq/data/AcquisitionFAQService;)V", "FlutterError", "Lbr/com/xpinc/acquisition/base/faq/data/AcquisitionFAQService;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionFAQRepository implements IAcquisitionFAQRepository {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final AcquisitionFAQService IsEnabledMessageCompanion;

    @Inject
    public AcquisitionFAQRepository(AcquisitionFAQService acquisitionFAQService) {
        Intrinsics.checkNotNullParameter(acquisitionFAQService, "");
        this.IsEnabledMessageCompanion = acquisitionFAQService;
    }
}
