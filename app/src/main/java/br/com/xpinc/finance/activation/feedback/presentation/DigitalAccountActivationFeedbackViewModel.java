package br.com.xpinc.finance.activation.feedback.presentation;

import androidx.view.MutableLiveData;
import br.com.xpinc.finance.activation.feedback.presentation.analytics.IDigitalAccountActivationFeedbackAnalytics;
import br.com.xpinc.finance.navigations.model.activation.DigitalAccountActivationFeedbackVO;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR!\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00108GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R!\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\f\u0010\u0017"}, d2 = {"Lbr/com/xpinc/finance/activation/feedback/presentation/DigitalAccountActivationFeedbackViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/finance/activation/feedback/presentation/analytics/IDigitalAccountActivationFeedbackAnalytics;", "p0", "Lbr/com/xpinc/finance/navigations/model/activation/DigitalAccountActivationFeedbackVO;", "p1", "<init>", "(Lbr/com/xpinc/finance/activation/feedback/presentation/analytics/IDigitalAccountActivationFeedbackAnalytics;Lbr/com/xpinc/finance/navigations/model/activation/DigitalAccountActivationFeedbackVO;)V", "", "onCreate", "()V", "IsEnabledMessage", "ColorUtils", "Lbr/com/xpinc/finance/activation/feedback/presentation/analytics/IDigitalAccountActivationFeedbackAnalytics;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/finance/navigations/model/activation/DigitalAccountActivationFeedbackVO;", "Landroidx/lifecycle/MutableLiveData;", "ColorUtilsCompanion", "Lkotlin/Lazy;", "()Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "", "FlutterError", "()Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountActivationFeedbackViewModel extends BaseViewModel {
    private static int IsEnabledMessage = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IDigitalAccountActivationFeedbackAnalytics IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion;
    private final DigitalAccountActivationFeedbackVO IsEnabledMessageCompanion;

    @Inject
    public DigitalAccountActivationFeedbackViewModel(IDigitalAccountActivationFeedbackAnalytics iDigitalAccountActivationFeedbackAnalytics, DigitalAccountActivationFeedbackVO digitalAccountActivationFeedbackVO) {
        Intrinsics.checkNotNullParameter(iDigitalAccountActivationFeedbackAnalytics, "");
        Intrinsics.checkNotNullParameter(digitalAccountActivationFeedbackVO, "");
        this.IsEnabledMessage = iDigitalAccountActivationFeedbackAnalytics;
        this.IsEnabledMessageCompanion = digitalAccountActivationFeedbackVO;
        this.ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.activation.feedback.presentation.DigitalAccountActivationFeedbackViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 67;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                MutableLiveData mutableLiveDataFlutterError = DigitalAccountActivationFeedbackViewModel.FlutterError();
                int i4 = IsEnabledMessage + 37;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    return mutableLiveDataFlutterError;
                }
                throw null;
            }
        });
        this.ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.activation.feedback.presentation.DigitalAccountActivationFeedbackViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 25;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventIsEnabledMessageCompanion = DigitalAccountActivationFeedbackViewModel.IsEnabledMessageCompanion();
                int i4 = ColorUtils + 79;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return singleLiveEventIsEnabledMessageCompanion;
            }
        });
    }

    private static final MutableLiveData ToggleMessage() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = IsEnabledMessage + 89;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 93 / 0;
        }
        return mutableLiveData;
    }

    public final MutableLiveData<DigitalAccountActivationFeedbackVO> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 47;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        MutableLiveData<DigitalAccountActivationFeedbackVO> mutableLiveData = (MutableLiveData) this.ColorUtils.getValue();
        int i3 = ToggleMessageCompanion + 119;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return mutableLiveData;
    }

    private static final SingleLiveEvent ToggleMessageCompanion() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = ToggleMessageCompanion + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    public final SingleLiveEvent<Boolean> ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return (SingleLiveEvent) this.ColorUtilsCompanion.getValue();
        }
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 123;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            super.onCreate();
            ColorUtilsCompanion().setValue(this.IsEnabledMessageCompanion);
            this.IsEnabledMessage.IsEnabledMessage(this.IsEnabledMessageCompanion.isSuccess());
        } else {
            super.onCreate();
            ColorUtilsCompanion().setValue(this.IsEnabledMessageCompanion);
            this.IsEnabledMessage.IsEnabledMessage(this.IsEnabledMessageCompanion.isSuccess());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessage.FlutterError(this.IsEnabledMessageCompanion.isSuccess());
            ColorUtils().setValue(Boolean.valueOf(this.IsEnabledMessageCompanion.isSuccess()));
            int i3 = 82 / 0;
        } else {
            this.IsEnabledMessage.FlutterError(this.IsEnabledMessageCompanion.isSuccess());
            ColorUtils().setValue(Boolean.valueOf(this.IsEnabledMessageCompanion.isSuccess()));
        }
        int i4 = IsEnabledMessage + 37;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 13 / 0;
        }
    }

    public static /* synthetic */ MutableLiveData FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 65;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData mutableLiveDataToggleMessage = ToggleMessage();
        int i4 = IsEnabledMessage + 77;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveDataToggleMessage;
    }

    public static /* synthetic */ SingleLiveEvent IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventToggleMessageCompanion = ToggleMessageCompanion();
        int i4 = IsEnabledMessage + 99;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEventToggleMessageCompanion;
    }
}
