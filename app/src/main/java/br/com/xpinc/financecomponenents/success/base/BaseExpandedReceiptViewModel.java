package br.com.xpinc.financecomponenents.success.base;

import androidx.view.MutableLiveData;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\b&\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bR!\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR!\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\t8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u0011\u0010\u000eR!\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\t8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u0012\u0010\u000e"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/base/BaseExpandedReceiptViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "<init>", "()V", "", "p0", "", "IsEnabledMessageCompanion", "(Ljava/lang/Throwable;)V", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/financecomponenents/success/base/BaseExpandedReceiptState;", "ColorUtilsCompanion", "Lkotlin/Lazy;", "ToggleMessage", "()Landroidx/lifecycle/MutableLiveData;", "IsEnabledMessage", "", "WakelockPlusApi", "ColorUtils", "FlutterError", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class BaseExpandedReceiptViewModel extends BaseViewModel {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.financecomponenents.success.base.BaseExpandedReceiptViewModel$$ExternalSyntheticLambda0
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 95;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            MutableLiveData mutableLiveDataFlutterError = BaseExpandedReceiptViewModel.FlutterError();
            int i4 = ColorUtilsCompanion + 97;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return mutableLiveDataFlutterError;
        }
    });

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.financecomponenents.success.base.BaseExpandedReceiptViewModel$$ExternalSyntheticLambda1
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 71;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                BaseExpandedReceiptViewModel.IsEnabledMessageCompanion();
                throw null;
            }
            MutableLiveData mutableLiveDataIsEnabledMessageCompanion = BaseExpandedReceiptViewModel.IsEnabledMessageCompanion();
            int i3 = ColorUtils + 21;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                return mutableLiveDataIsEnabledMessageCompanion;
            }
            throw null;
        }
    });
    private final Lazy FlutterError = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.financecomponenents.success.base.BaseExpandedReceiptViewModel$$ExternalSyntheticLambda2
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 1;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            MutableLiveData mutableLiveDataColorUtilsCompanion = BaseExpandedReceiptViewModel.ColorUtilsCompanion();
            int i4 = IsEnabledMessage + 39;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 63 / 0;
            }
            return mutableLiveDataColorUtilsCompanion;
        }
    });

    public abstract void IsEnabledMessageCompanion(Throwable p0);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/base/BaseExpandedReceiptViewModel$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final MutableLiveData Messages_gKt() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = ColorUtils + 57;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return mutableLiveData;
        }
        throw null;
    }

    public final MutableLiveData<BaseExpandedReceiptState> ToggleMessage() {
        MutableLiveData<BaseExpandedReceiptState> mutableLiveData;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            mutableLiveData = (MutableLiveData) this.IsEnabledMessage.getValue();
            int i3 = 38 / 0;
        } else {
            mutableLiveData = (MutableLiveData) this.IsEnabledMessage.getValue();
        }
        int i4 = ColorUtils + 49;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final MutableLiveData ToggleMessageCompanion() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = ColorUtils + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<Integer> WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return (MutableLiveData) this.ColorUtils.getValue();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final MutableLiveData IsEnabledMessage() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = IsEnabledMessage + 63;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 4 / 0;
        }
        return mutableLiveData;
    }

    public final MutableLiveData<Integer> ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<Integer> mutableLiveData = (MutableLiveData) this.FlutterError.getValue();
        int i4 = IsEnabledMessage + 19;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveData;
    }

    static {
        int i = WakelockPlusApi + 115;
        ToggleMessage = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ MutableLiveData IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData mutableLiveDataToggleMessageCompanion = ToggleMessageCompanion();
        int i4 = IsEnabledMessage + 7;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return mutableLiveDataToggleMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ MutableLiveData ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData mutableLiveDataIsEnabledMessage = IsEnabledMessage();
        if (i3 == 0) {
            int i4 = 31 / 0;
        }
        return mutableLiveDataIsEnabledMessage;
    }

    public static /* synthetic */ MutableLiveData FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Messages_gKt();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        MutableLiveData mutableLiveDataMessages_gKt = Messages_gKt();
        int i3 = ColorUtils + 71;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 53 / 0;
        }
        return mutableLiveDataMessages_gKt;
    }
}
