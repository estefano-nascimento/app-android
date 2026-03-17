package br.com.xpinc.pix.pix_charge.steps.summary.presentation;

import androidx.view.MutableLiveData;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.pix.pix_charge.steps.summary.domain.model.PixChargeSummaryVO;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR!\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\f8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/pix/pix_charge/steps/summary/presentation/PixChargeSummaryViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/pix/pix_charge/steps/summary/presentation/IPixChargeSummaryUIModel;", "p0", "<init>", "(Lbr/com/xpinc/pix/pix_charge/steps/summary/presentation/IPixChargeSummaryUIModel;)V", "", "onCreate", "()V", "IsEnabledMessage", "Lbr/com/xpinc/pix/pix_charge/steps/summary/presentation/IPixChargeSummaryUIModel;", "ColorUtilsCompanion", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/pix/pix_charge/steps/summary/domain/model/PixChargeSummaryVO;", "Lkotlin/Lazy;", "ColorUtils", "()Landroidx/lifecycle/MutableLiveData;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixChargeSummaryViewModel extends BaseViewModel {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IPixChargeSummaryUIModel ColorUtilsCompanion;

    @Inject
    public PixChargeSummaryViewModel(IPixChargeSummaryUIModel iPixChargeSummaryUIModel) {
        Intrinsics.checkNotNullParameter(iPixChargeSummaryUIModel, "");
        this.ColorUtilsCompanion = iPixChargeSummaryUIModel;
        this.ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.pix.pix_charge.steps.summary.presentation.PixChargeSummaryViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 75;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                MutableLiveData mutableLiveDataColorUtilsCompanion = PixChargeSummaryViewModel.ColorUtilsCompanion();
                int i4 = ColorUtils + 39;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return mutableLiveDataColorUtilsCompanion;
            }
        });
    }

    private static final MutableLiveData IsEnabledMessage() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = FlutterError + 109;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return mutableLiveData;
        }
        throw null;
    }

    public final MutableLiveData<PixChargeSummaryVO> ColorUtils() {
        MutableLiveData<PixChargeSummaryVO> mutableLiveData;
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            mutableLiveData = (MutableLiveData) this.ColorUtils.getValue();
            int i3 = 25 / 0;
        } else {
            mutableLiveData = (MutableLiveData) this.ColorUtils.getValue();
        }
        int i4 = FlutterError + 111;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils().setValue(this.ColorUtilsCompanion.ColorUtils());
        int i4 = FlutterError + 11;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ MutableLiveData ColorUtilsCompanion() {
        MutableLiveData mutableLiveDataIsEnabledMessage;
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            mutableLiveDataIsEnabledMessage = IsEnabledMessage();
            int i3 = 24 / 0;
        } else {
            mutableLiveDataIsEnabledMessage = IsEnabledMessage();
        }
        int i4 = ColorUtils + 7;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 20 / 0;
        }
        return mutableLiveDataIsEnabledMessage;
    }
}
