package br.com.xp.productoperations.flow.digitalaccount.presentation;

import br.com.xp.productoperations.flow.digitalaccount.domain.DigitalAccountInteractor;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0007¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010"}, d2 = {"Lbr/com/xp/productoperations/flow/digitalaccount/presentation/DigitalAccountViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xp/productoperations/flow/digitalaccount/domain/DigitalAccountInteractor;", "p0", "<init>", "(Lbr/com/xp/productoperations/flow/digitalaccount/domain/DigitalAccountInteractor;)V", "", "IsEnabledMessageCompanion", "()V", "FlutterError", "Lbr/com/xp/productoperations/flow/digitalaccount/domain/DigitalAccountInteractor;", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "", "ColorUtils", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "()Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountViewModel extends BaseViewModel {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final SingleLiveEvent<String> ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final DigitalAccountInteractor ColorUtilsCompanion;

    @Inject
    public DigitalAccountViewModel(DigitalAccountInteractor digitalAccountInteractor) {
        Intrinsics.checkNotNullParameter(digitalAccountInteractor, "");
        this.ColorUtilsCompanion = digitalAccountInteractor;
        this.ColorUtils = new SingleLiveEvent<>();
    }

    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtils.setValue(this.ColorUtilsCompanion.ColorUtilsCompanion());
        } else {
            this.ColorUtils.setValue(this.ColorUtilsCompanion.ColorUtilsCompanion());
            throw null;
        }
    }

    public final SingleLiveEvent<String> ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        SingleLiveEvent<String> singleLiveEvent = this.ColorUtils;
        int i5 = i3 + 125;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return singleLiveEvent;
    }
}
