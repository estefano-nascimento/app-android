package br.com.xp.push.shoppingCart.presentation.fragment.order.presentation;

import androidx.view.MutableLiveData;
import br.com.xp.push.shoppingCart.data.model.XPDynamicPushOrder;
import br.com.xp.push.shoppingCart.data.model.XPDynamicPushRolloutOrder;
import br.com.xp.push.shoppingCart.presentation.fragment.order.domain.PushOrderInteractor;
import br.com.xp.push.shoppingCart.presentation.fragment.order.presentation.PushOrderViewModelState;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0007¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0014\u0010\u001bR \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00178\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001a\u001a\u0004\b\u000f\u0010\u001bR \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00178\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u0013\u0010\u001bR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00178\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u001a\u001a\u0004\b\u0016\u0010\u001bR \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00178\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u001a\u001a\u0004\b\u0011\u0010\u001b"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/fragment/order/presentation/PushOrderViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xp/push/shoppingCart/presentation/fragment/order/domain/PushOrderInteractor;", "p0", "Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushRolloutOrder;", "p1", "Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushOrder;", "p2", "<init>", "(Lbr/com/xp/push/shoppingCart/presentation/fragment/order/domain/PushOrderInteractor;Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushRolloutOrder;Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushOrder;)V", "", "onCreate", "()V", "WakelockPlusApiCompanion", "ToggleMessageCompanion", "ColorUtilsCompanion", "Lbr/com/xp/push/shoppingCart/presentation/fragment/order/domain/PushOrderInteractor;", "ColorUtils", "Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushRolloutOrder;", "IsEnabledMessageCompanion", "IsEnabledMessage", "Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushOrder;", "FlutterError", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xp/push/shoppingCart/presentation/fragment/order/presentation/PushOrderViewModelState;", "Messages_gKt", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "", "ToggleMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PushOrderViewModel extends BaseViewModel {
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final XPDynamicPushRolloutOrder IsEnabledMessageCompanion;
    private final PushOrderInteractor ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final MutableLiveData<String> ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final XPDynamicPushOrder FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final MutableLiveData<String> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final MutableLiveData<PushOrderViewModelState> ColorUtils;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final MutableLiveData<String> Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final MutableLiveData<String> IsEnabledMessage;

    @Inject
    public PushOrderViewModel(PushOrderInteractor pushOrderInteractor, XPDynamicPushRolloutOrder xPDynamicPushRolloutOrder, XPDynamicPushOrder xPDynamicPushOrder) {
        Intrinsics.checkNotNullParameter(pushOrderInteractor, "");
        this.ColorUtilsCompanion = pushOrderInteractor;
        this.IsEnabledMessageCompanion = xPDynamicPushRolloutOrder;
        this.FlutterError = xPDynamicPushOrder;
        this.ColorUtils = new MutableLiveData<>();
        this.IsEnabledMessage = new MutableLiveData<>();
        this.Messages_gKt = new MutableLiveData<>();
        this.ToggleMessageCompanion = new MutableLiveData<>();
        this.WakelockPlusApiCompanion = new MutableLiveData<>();
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 47;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate();
        WakelockPlusApiCompanion();
        ToggleMessageCompanion();
        int i4 = WakelockPlusApi + 103;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        XPDynamicPushOrder xPDynamicPushOrder = this.FlutterError;
        Object obj = null;
        if (xPDynamicPushOrder != null) {
            int i2 = WakelockPlusApiCompanion + 97;
            int i3 = i2 % 128;
            WakelockPlusApi = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            if (this.IsEnabledMessageCompanion == null) {
                int i4 = i3 + 15;
                WakelockPlusApiCompanion = i4 % 128;
                int i5 = i4 % 2;
                MutableLiveData<String> mutableLiveData = this.IsEnabledMessage;
                String title = xPDynamicPushOrder.getTitle();
                String str = "";
                if (title == null) {
                    int i6 = WakelockPlusApiCompanion + 119;
                    WakelockPlusApi = i6 % 128;
                    if (i6 % 2 != 0) {
                        obj.hashCode();
                        throw null;
                    }
                    title = "";
                }
                mutableLiveData.setValue(title);
                MutableLiveData<String> mutableLiveData2 = this.Messages_gKt;
                String header = this.FlutterError.getHeader();
                if (header == null) {
                    int i7 = WakelockPlusApi + 59;
                    WakelockPlusApiCompanion = i7 % 128;
                    if (i7 % 2 == 0) {
                        throw null;
                    }
                } else {
                    str = header;
                }
                mutableLiveData2.setValue(str);
                this.ColorUtils.setValue(new PushOrderViewModelState.InflateAdapter(this.ColorUtilsCompanion.FlutterError(this.FlutterError)));
                return;
            }
        }
        XPDynamicPushRolloutOrder xPDynamicPushRolloutOrder = this.IsEnabledMessageCompanion;
        if (xPDynamicPushRolloutOrder != null && xPDynamicPushOrder == null) {
            this.IsEnabledMessage.setValue(xPDynamicPushRolloutOrder.getTitle());
            this.Messages_gKt.setValue(this.IsEnabledMessageCompanion.getHeader());
            this.ColorUtils.setValue(new PushOrderViewModelState.InflateAdapter(this.ColorUtilsCompanion.FlutterError(this.IsEnabledMessageCompanion)));
        }
        int i8 = WakelockPlusApiCompanion + 73;
        WakelockPlusApi = i8 % 128;
        if (i8 % 2 != 0) {
            throw null;
        }
    }

    private final void ToggleMessageCompanion() {
        int i = 2 % 2;
        XPDynamicPushOrder xPDynamicPushOrder = this.FlutterError;
        if (xPDynamicPushOrder != null && this.IsEnabledMessageCompanion == null) {
            int i2 = WakelockPlusApi + 121;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            this.ToggleMessageCompanion.setValue("");
            this.WakelockPlusApiCompanion.setValue("");
            return;
        }
        XPDynamicPushRolloutOrder xPDynamicPushRolloutOrder = this.IsEnabledMessageCompanion;
        if (xPDynamicPushRolloutOrder == null || xPDynamicPushOrder != null) {
            return;
        }
        this.ToggleMessageCompanion.setValue(xPDynamicPushRolloutOrder.getDescription());
        this.WakelockPlusApiCompanion.setValue(this.IsEnabledMessageCompanion.getDisclaimer());
        int i4 = WakelockPlusApiCompanion + 1;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public final MutableLiveData<String> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 45;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        MutableLiveData<String> mutableLiveData = this.IsEnabledMessage;
        int i4 = i2 + 81;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<String> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 105;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        MutableLiveData<String> mutableLiveData = this.Messages_gKt;
        int i5 = i3 + 39;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            return mutableLiveData;
        }
        throw null;
    }

    public final MutableLiveData<PushOrderViewModelState> IsEnabledMessage() {
        MutableLiveData<PushOrderViewModelState> mutableLiveData;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 109;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        if (i2 % 2 != 0) {
            mutableLiveData = this.ColorUtils;
            int i4 = 10 / 0;
        } else {
            mutableLiveData = this.ColorUtils;
        }
        int i5 = i3 + 71;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 14 / 0;
        }
        return mutableLiveData;
    }

    public final MutableLiveData<String> ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 27;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        MutableLiveData<String> mutableLiveData = this.WakelockPlusApiCompanion;
        int i5 = i3 + 79;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<String> FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 23;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<String> mutableLiveData = this.ToggleMessageCompanion;
        int i5 = i2 + 21;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return mutableLiveData;
        }
        throw null;
    }
}
