package br.com.xp.productoperations.success.presentation;

import br.com.xp.productoperations.success.domain.SuccessFlowContract;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u000b\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xp/productoperations/success/presentation/SuccessFlowPresenter;", "Lbr/com/xp/productoperations/success/domain/SuccessFlowContract$IPresenter;", "Lbr/com/xp/productoperations/success/domain/SuccessFlowContract$IInteractor;", "p0", "Lbr/com/xp/productoperations/success/domain/SuccessFlowContract$IView;", "p1", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p2", "<init>", "(Lbr/com/xp/productoperations/success/domain/SuccessFlowContract$IInteractor;Lbr/com/xp/productoperations/success/domain/SuccessFlowContract$IView;Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "", "ColorUtils", "()V", "Lbr/com/xp/productoperations/success/domain/SuccessFlowContract$IInteractor;", "IsEnabledMessage", "Lbr/com/xp/productoperations/success/domain/SuccessFlowContract$IView;", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SuccessFlowPresenter implements SuccessFlowContract.IPresenter {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final SuccessFlowContract.IInteractor IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IReporter ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final SuccessFlowContract.IView ColorUtilsCompanion;

    @Inject
    public SuccessFlowPresenter(SuccessFlowContract.IInteractor iInteractor, SuccessFlowContract.IView iView, IReporter iReporter) {
        Intrinsics.checkNotNullParameter(iInteractor, "");
        Intrinsics.checkNotNullParameter(iView, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.IsEnabledMessage = iInteractor;
        this.ColorUtilsCompanion = iView;
        this.ColorUtils = iReporter;
    }

    @Override // br.com.xp.productoperations.success.domain.SuccessFlowContract.IPresenter
    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            this.IsEnabledMessage.ColorUtils();
            obj.hashCode();
            throw null;
        }
        this.IsEnabledMessage.ColorUtils();
        int i3 = IsEnabledMessageCompanion + 85;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }
}
