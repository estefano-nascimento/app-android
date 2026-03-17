package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model;

import br.com.xpinc.finance.transference.ui.components.vo.InfoSheetVO;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/model/InputValue;", "", "Lbr/com/xpinc/finance/transference/ui/components/vo/InfoSheetVO;", Constants.MessagePayloadKeys.FROM, "", "balance", "<init>", "(Lbr/com/xpinc/finance/transference/ui/components/vo/InfoSheetVO;D)V", "component1", "()Lbr/com/xpinc/finance/transference/ui/components/vo/InfoSheetVO;", "component2", "()D", "copy", "(Lbr/com/xpinc/finance/transference/ui/components/vo/InfoSheetVO;D)Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/model/InputValue;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/finance/transference/ui/components/vo/InfoSheetVO;", "getFrom", "D", "getBalance"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InputValue {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final double balance;
    private final InfoSheetVO from;

    public InputValue(InfoSheetVO infoSheetVO, double d) {
        Intrinsics.checkNotNullParameter(infoSheetVO, "");
        this.from = infoSheetVO;
        this.balance = d;
    }

    public final String toString() {
        int i = 2 % 2;
        InfoSheetVO infoSheetVO = this.from;
        double d = this.balance;
        StringBuilder sb = new StringBuilder("InputValue(from=");
        sb.append(infoSheetVO);
        sb.append(", balance=");
        sb.append(d);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 53;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.from.hashCode();
        return i3 != 0 ? (iHashCode >>> 61) - UByte$$ExternalSyntheticBackport0.m(this.balance) : (iHashCode * 31) + UByte$$ExternalSyntheticBackport0.m(this.balance);
    }

    public final InfoSheetVO getFrom() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 77;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        InfoSheetVO infoSheetVO = this.from;
        int i5 = i2 + 89;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return infoSheetVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double getBalance() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.balance;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils;
            int i3 = i2 + 101;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 123;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof InputValue)) {
            int i7 = ColorUtils + 105;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        InputValue inputValue = (InputValue) other;
        if (!Intrinsics.areEqual(this.from, inputValue.from)) {
            return false;
        }
        if (Double.compare(this.balance, inputValue.balance) == 0) {
            return true;
        }
        int i9 = ColorUtils + 97;
        ColorUtilsCompanion = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final InputValue copy(InfoSheetVO from, double balance) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(from, "");
        InputValue inputValue = new InputValue(from, balance);
        int i2 = ColorUtilsCompanion + 83;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return inputValue;
    }

    public final double component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        double d = this.balance;
        int i5 = i3 + 25;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final InfoSheetVO component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        InfoSheetVO infoSheetVO = this.from;
        if (i3 == 0) {
            int i4 = 80 / 0;
        }
        return infoSheetVO;
    }

    public static /* synthetic */ InputValue copy$default(InputValue inputValue, InfoSheetVO infoSheetVO, double d, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 101;
        int i4 = i3 % 128;
        ColorUtils = i4;
        if (i3 % 2 != 0 && (i & 1) != 0) {
            infoSheetVO = inputValue.from;
            int i5 = i4 + 109;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 2) != 0) {
            d = inputValue.balance;
        }
        return inputValue.copy(infoSheetVO, d);
    }
}
