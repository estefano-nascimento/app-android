package br.com.xpinc.financecomponenents.success.base;

import androidx.view.MutableLiveData;
import br.com.xpinc.financecomponenents.success.base.BaseCollapsedReceiptState;
import br.com.xpinc.financecomponenents.success.model.ReceiptVO;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.soma.sheetaction.ActionViewData;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\u0003R!\u0010\b\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\r\u001a\u0004\b\u000e\u0010\u000fR!\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u000fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00148\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0011\u0010\u0018"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/base/BaseCollapsedReceiptViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "<init>", "()V", "T", "Lbr/com/xpinc/mobile/soma/sheetaction/ActionViewData;", "p0", "", "ColorUtils", "(Lbr/com/xpinc/mobile/soma/sheetaction/ActionViewData;)V", "FlutterError", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/financecomponenents/success/base/BaseCollapsedReceiptState;", "Lkotlin/Lazy;", "ToggleMessageCompanion", "()Landroidx/lifecycle/MutableLiveData;", "", "ColorUtilsCompanion", "IsEnabledMessage", "IsEnabledMessageCompanion", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "ToggleMessage", "()Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class BaseCollapsedReceiptViewModel extends BaseViewModel {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private ReceiptVO ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.financecomponenents.success.base.BaseCollapsedReceiptViewModel$$ExternalSyntheticLambda0
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            MutableLiveData mutableLiveDataIsEnabledMessageCompanion;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 125;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                mutableLiveDataIsEnabledMessageCompanion = BaseCollapsedReceiptViewModel.IsEnabledMessageCompanion();
                int i3 = 69 / 0;
            } else {
                mutableLiveDataIsEnabledMessageCompanion = BaseCollapsedReceiptViewModel.IsEnabledMessageCompanion();
            }
            int i4 = FlutterError + 25;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return mutableLiveDataIsEnabledMessageCompanion;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    });

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy IsEnabledMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.financecomponenents.success.base.BaseCollapsedReceiptViewModel$$ExternalSyntheticLambda1
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = FlutterError + 37;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            MutableLiveData mutableLiveDataColorUtilsCompanion = BaseCollapsedReceiptViewModel.ColorUtilsCompanion();
            int i4 = IsEnabledMessageCompanion + 87;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return mutableLiveDataColorUtilsCompanion;
        }
    });

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/base/BaseCollapsedReceiptViewModel$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final MutableLiveData WakelockPlusApiCompanion() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = ColorUtils + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<BaseCollapsedReceiptState> ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return (MutableLiveData) this.ColorUtils.getValue();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final MutableLiveData WakelockPlusApi() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = ColorUtils + 37;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<Integer> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return (MutableLiveData) this.IsEnabledMessageCompanion.getValue();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public void FlutterError() {
        BaseCollapsedReceiptState.OpenReceipt openReceipt;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<BaseCollapsedReceiptState> mutableLiveDataToggleMessageCompanion = ToggleMessageCompanion();
        ReceiptVO receiptVO = this.ColorUtilsCompanion;
        if (receiptVO != null) {
            openReceipt = new BaseCollapsedReceiptState.OpenReceipt(receiptVO, false);
            int i4 = IsEnabledMessage + 117;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 5 / 4;
            }
        } else {
            openReceipt = null;
        }
        mutableLiveDataToggleMessageCompanion.setValue(openReceipt);
    }

    public void ColorUtils() {
        BaseCollapsedReceiptState.OpenReceipt openReceipt;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<BaseCollapsedReceiptState> mutableLiveDataToggleMessageCompanion = ToggleMessageCompanion();
        ReceiptVO receiptVO = this.ColorUtilsCompanion;
        if (receiptVO == null) {
            int i4 = ColorUtils + 39;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            openReceipt = null;
        } else {
            openReceipt = new BaseCollapsedReceiptState.OpenReceipt(receiptVO, true);
        }
        mutableLiveDataToggleMessageCompanion.setValue(openReceipt);
    }

    public final void ColorUtilsCompanion(ReceiptVO receiptVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtilsCompanion = receiptVO;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public <T> void ColorUtils(ActionViewData<T> p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (i3 == 0) {
            throw null;
        }
        int i4 = ColorUtils + 49;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final ReceiptVO ToggleMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 19;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        ReceiptVO receiptVO = this.ColorUtilsCompanion;
        int i5 = i2 + 21;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return receiptVO;
    }

    static {
        int i = ToggleMessageCompanion + 3;
        WakelockPlusApiCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 50 / 0;
        }
    }

    public static /* synthetic */ MutableLiveData IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            WakelockPlusApiCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        MutableLiveData mutableLiveDataWakelockPlusApiCompanion = WakelockPlusApiCompanion();
        int i3 = IsEnabledMessage + 85;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return mutableLiveDataWakelockPlusApiCompanion;
    }

    public static /* synthetic */ MutableLiveData ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData mutableLiveDataWakelockPlusApi = WakelockPlusApi();
        int i4 = ColorUtils + 81;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return mutableLiveDataWakelockPlusApi;
        }
        throw null;
    }
}
