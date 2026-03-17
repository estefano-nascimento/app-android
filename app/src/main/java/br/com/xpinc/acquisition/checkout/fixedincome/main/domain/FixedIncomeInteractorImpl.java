package br.com.xpinc.acquisition.checkout.fixedincome.main.domain;

import br.com.xpinc.acquisition.checkout.fixedincome.main.data.FixedIncomeRemoteConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/main/domain/FixedIncomeInteractorImpl;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/main/domain/FixedIncomeInteractor;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/main/data/FixedIncomeRemoteConfig;", "p0", "<init>", "(Lbr/com/xpinc/acquisition/checkout/fixedincome/main/data/FixedIncomeRemoteConfig;)V", "FlutterError", "Lbr/com/xpinc/acquisition/checkout/fixedincome/main/data/FixedIncomeRemoteConfig;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FixedIncomeInteractorImpl implements FixedIncomeInteractor {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final FixedIncomeRemoteConfig ColorUtils;

    @Inject
    public FixedIncomeInteractorImpl(FixedIncomeRemoteConfig fixedIncomeRemoteConfig) {
        Intrinsics.checkNotNullParameter(fixedIncomeRemoteConfig, "");
        this.ColorUtils = fixedIncomeRemoteConfig;
    }
}
