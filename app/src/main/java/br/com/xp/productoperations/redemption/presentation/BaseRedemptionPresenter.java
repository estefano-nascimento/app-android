package br.com.xp.productoperations.redemption.presentation;

import br.com.xp.components.keyboard.model.Key;
import br.com.xp.productoperations.acquisition.domain.model.FixedIncomeOrderRequest;
import br.com.xp.productoperations.acquisition.domain.model.FundsOrderRequest;
import br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation;
import br.com.xp.productoperations.acquisition.domain.model.TreasuryOrderRequest;
import br.com.xp.productoperations.flow.dateSelector.presentation.DateValidatorCallback;
import br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerListener;
import br.com.xp.productoperations.redemption.data.model.BankAccount;
import br.com.xp.productoperations.redemption.domain.RedemptionFlowContract;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0004\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u000b\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\fJ\u000f\u0010\u0012\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\fJ\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0011\u0010\u0017J\u001f\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0014\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\fJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u000b\u0010\u001cJ\u001d\u0010\u0011\u001a\u00020\n2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0016¢\u0006\u0004\b\u0011\u0010\u001fJ\u001d\u0010\u000b\u001a\u00020\n2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0016¢\u0006\u0004\b\u000b\u0010\u001fJ/\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020 2\u0006\u0010\u0005\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\u0012\u0010#J/\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020$2\u0006\u0010\u0005\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\u001a\u0010%J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020&2\u0006\u0010\u0005\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\u000b\u0010'J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u000b\u0010)R\u001a\u0010\u001a\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010*\u001a\u0004\b+\u0010,R\u001a\u0010\u0014\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u001a\u0010-\u001a\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\u00068\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0012\u0010.\u001a\u0004\b/\u00100"}, d2 = {"Lbr/com/xp/productoperations/redemption/presentation/BaseRedemptionPresenter;", "Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IProductPresenter;", "Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IView;", "p0", "", "p1", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "p2", "<init>", "(Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IView;Ljava/lang/String;Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;)V", "", "ColorUtilsCompanion", "()V", "Messages_gKt", "()Ljava/lang/String;", "Lbr/com/xp/productoperations/flow/dateSelector/presentation/DateValidatorCallback;", "(Ljava/lang/String;Lbr/com/xp/productoperations/flow/dateSelector/presentation/DateValidatorCallback;)V", "FlutterError", "IsEnabledMessageCompanion", "", "IsEnabledMessage", "(D)V", "Lbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerListener;", "(DLbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerListener;)V", "", "(Ljava/lang/String;Z)V", "ColorUtils", "Lbr/com/xp/productoperations/redemption/data/model/BankAccount;", "(Lbr/com/xp/productoperations/redemption/data/model/BankAccount;)V", "Ljava/util/ArrayList;", "Lbr/com/xp/components/keyboard/model/Key;", "(Ljava/util/ArrayList;)V", "Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;", "", "p3", "(Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;ZLjava/lang/String;I)V", "Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;", "(Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;ZLjava/lang/String;I)V", "Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;", "(Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;ZLjava/lang/String;I)V", "", "(Ljava/lang/Number;D)V", "Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IView;", "ToggleMessage", "()Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IView;", "Ljava/lang/String;", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "WakelockPlusApi", "()Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class BaseRedemptionPresenter implements RedemptionFlowContract.IProductPresenter {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final RedemptionFlowContract.IView ColorUtils;
    private final OrderProductValidation IsEnabledMessageCompanion;

    public BaseRedemptionPresenter(RedemptionFlowContract.IView iView, String str, OrderProductValidation orderProductValidation) {
        Intrinsics.checkNotNullParameter(iView, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(orderProductValidation, "");
        this.ColorUtils = iView;
        this.IsEnabledMessage = str;
        this.IsEnabledMessageCompanion = orderProductValidation;
    }

    public String Messages_gKt() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 3;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = i2 + 89;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return "";
        }
        throw null;
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IProductPresenter
    public void FlutterError(double p0, ValuePickerListener p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        int i4 = FlutterError + 3;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IProductPresenter
    public void IsEnabledMessage(double p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IProductPresenter
    public void ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IProductPresenter
    public void FlutterError(ArrayList<Key> p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (i3 != 0) {
            throw null;
        }
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IProductPresenter
    public void ColorUtilsCompanion(Number p0, double p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int i4 = IsEnabledMessage + 87;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IProductPresenter
    public void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IProductPresenter
    public void IsEnabledMessage(String p0, boolean p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = FlutterError + 9;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 73 / 0;
        }
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IProductPresenter
    public void ColorUtilsCompanion(String p0, DateValidatorCallback p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (i3 == 0) {
            throw null;
        }
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IProductPresenter
    public void ColorUtilsCompanion(BankAccount p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int i4 = FlutterError + 1;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IProductPresenter
    public void FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IProductPresenter
    public void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    public RedemptionFlowContract.IView ToggleMessage() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 13;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        RedemptionFlowContract.IView iView = this.ColorUtils;
        int i5 = i2 + 81;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return iView;
    }

    public final OrderProductValidation WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 121;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        OrderProductValidation orderProductValidation = this.IsEnabledMessageCompanion;
        int i4 = i2 + 107;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 5 / 0;
        }
        return orderProductValidation;
    }

    public String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 69;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.IsEnabledMessage;
        int i5 = i2 + 5;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IProductPresenter
    public void ColorUtils(TreasuryOrderRequest p0, boolean p1, String p2, int p3) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        int i4 = IsEnabledMessage + 27;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IProductPresenter
    public void IsEnabledMessageCompanion(FundsOrderRequest p0, boolean p1, String p2, int p3) {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IProductPresenter
    public void ColorUtilsCompanion(FixedIncomeOrderRequest p0, boolean p1, String p2, int p3) {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        int i4 = FlutterError + 49;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public void ColorUtilsCompanion(ArrayList<Key> p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (i3 != 0) {
            throw null;
        }
        int i4 = FlutterError + 67;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }
}
