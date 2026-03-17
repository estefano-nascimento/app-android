package br.com.xpinc.acquisition.base.presentation;

import androidx.view.MutableLiveData;
import br.com.xpinc.acquisition.commons.state.AcquisitionSaveStateHandle;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR!\u0010\u000b\u001a\f\u0012\b\u0012\u0006*\u00020\u00030\u00030\r8\u0007¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/acquisition/base/presentation/AcquisitionBaseStateHandleViewModel;", "Lbr/com/xpinc/acquisition/base/presentation/AcquisitionBaseViewModel;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionScreenVO;", "Lbr/com/xpinc/acquisition/commons/state/AcquisitionSaveStateHandle;", "p0", "<init>", "(Lbr/com/xpinc/acquisition/commons/state/AcquisitionSaveStateHandle;)V", "", "", "p1", "", "FlutterError", "(Ljava/lang/String;Ljava/lang/Object;)V", "Landroidx/lifecycle/MutableLiveData;", "ColorUtils", "Landroidx/lifecycle/MutableLiveData;", "IsEnabledMessageCompanion", "()Landroidx/lifecycle/MutableLiveData;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class AcquisitionBaseStateHandleViewModel extends AcquisitionBaseViewModel<AcquisitionScreenVO> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final MutableLiveData<AcquisitionSaveStateHandle> FlutterError;

    public AcquisitionBaseStateHandleViewModel(AcquisitionSaveStateHandle acquisitionSaveStateHandle) {
        Intrinsics.checkNotNullParameter(acquisitionSaveStateHandle, "");
        this.FlutterError = new MutableLiveData<>(acquisitionSaveStateHandle);
    }

    public final void FlutterError(String p0, Object p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            this.FlutterError.getValue();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        AcquisitionSaveStateHandle value = this.FlutterError.getValue();
        if (value != null) {
            int i3 = IsEnabledMessageCompanion + 73;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            value.FlutterError(p0, p1);
        }
        int i5 = FlutterError + 115;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 89 / 0;
        }
    }

    public final MutableLiveData<AcquisitionSaveStateHandle> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<AcquisitionSaveStateHandle> mutableLiveData = this.FlutterError;
        if (i3 != 0) {
            int i4 = 64 / 0;
        }
        return mutableLiveData;
    }
}
