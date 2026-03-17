package br.com.xpinc.mobile.commons.rasp.presentation;

import androidx.view.LiveData;
import androidx.view.MutableLiveData;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.rasp.domain.RaspBlockInteractor;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\tR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f8\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/mobile/commons/rasp/presentation/RaspBlockViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/mobile/commons/rasp/domain/RaspBlockInteractor;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/rasp/domain/RaspBlockInteractor;)V", "", "ColorUtilsCompanion", "()V", "Lbr/com/xpinc/mobile/commons/rasp/domain/RaspBlockInteractor;", "Landroidx/lifecycle/MutableLiveData;", "", "IsEnabledMessageCompanion", "Landroidx/lifecycle/MutableLiveData;", "ColorUtils", "Landroidx/lifecycle/LiveData;", "IsEnabledMessage", "Landroidx/lifecycle/LiveData;", "FlutterError", "()Landroidx/lifecycle/LiveData;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RaspBlockViewModel extends BaseViewModel {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final RaspBlockInteractor ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final LiveData<String> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final MutableLiveData<String> ColorUtils;

    @Inject
    public RaspBlockViewModel(RaspBlockInteractor raspBlockInteractor) {
        Intrinsics.checkNotNullParameter(raspBlockInteractor, "");
        this.ColorUtilsCompanion = raspBlockInteractor;
        MutableLiveData<String> mutableLiveData = new MutableLiveData<>();
        this.ColorUtils = mutableLiveData;
        this.FlutterError = mutableLiveData;
    }

    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils.postValue(this.ColorUtilsCompanion.IsEnabledMessage());
        int i4 = ColorUtils + 39;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final LiveData<String> FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.FlutterError;
        }
        throw null;
    }
}
