package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.model;

import br.com.xpinc.financecomponenents.dateoption.model.OperationWindow;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J8\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b%\u0010\u0011R\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010&\u001a\u0004\b'\u0010\u0013"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/InputValue;", "", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/Account;", Constants.MessagePayloadKeys.FROM, "Lbr/com/xpinc/financecomponenents/dateoption/model/OperationWindow;", "operationWindow", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/OverdraftTransaction;", "overdraft", "", "amountWithOverdraft", "<init>", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/Account;Lbr/com/xpinc/financecomponenents/dateoption/model/OperationWindow;Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/OverdraftTransaction;D)V", "component1", "()Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/Account;", "component2", "()Lbr/com/xpinc/financecomponenents/dateoption/model/OperationWindow;", "component3", "()Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/OverdraftTransaction;", "component4", "()D", "copy", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/Account;Lbr/com/xpinc/financecomponenents/dateoption/model/OperationWindow;Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/OverdraftTransaction;D)Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/InputValue;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/Account;", "getFrom", "Lbr/com/xpinc/financecomponenents/dateoption/model/OperationWindow;", "getOperationWindow", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/OverdraftTransaction;", "getOverdraft", "D", "getAmountWithOverdraft"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InputValue {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final double amountWithOverdraft;
    private final Account from;
    private final OperationWindow operationWindow;
    private final OverdraftTransaction overdraft;

    public InputValue(Account account, OperationWindow operationWindow, OverdraftTransaction overdraftTransaction, double d) {
        Intrinsics.checkNotNullParameter(account, "");
        Intrinsics.checkNotNullParameter(operationWindow, "");
        Intrinsics.checkNotNullParameter(overdraftTransaction, "");
        this.from = account;
        this.operationWindow = operationWindow;
        this.overdraft = overdraftTransaction;
        this.amountWithOverdraft = d;
    }

    public final String toString() {
        int i = 2 % 2;
        Account account = this.from;
        OperationWindow operationWindow = this.operationWindow;
        OverdraftTransaction overdraftTransaction = this.overdraft;
        double d = this.amountWithOverdraft;
        StringBuilder sb = new StringBuilder("InputValue(from=");
        sb.append(account);
        sb.append(", operationWindow=");
        sb.append(operationWindow);
        sb.append(", overdraft=");
        sb.append(overdraftTransaction);
        sb.append(", amountWithOverdraft=");
        sb.append(d);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 79;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((this.from.hashCode() * 31) + this.operationWindow.hashCode()) * 31) + this.overdraft.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.amountWithOverdraft);
        int i4 = FlutterError + 75;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final OverdraftTransaction getOverdraft() {
        OverdraftTransaction overdraftTransaction;
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            overdraftTransaction = this.overdraft;
            int i4 = 93 / 0;
        } else {
            overdraftTransaction = this.overdraft;
        }
        int i5 = i3 + 11;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 39 / 0;
        }
        return overdraftTransaction;
    }

    public final OperationWindow getOperationWindow() {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        OperationWindow operationWindow = this.operationWindow;
        int i5 = i3 + 29;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return operationWindow;
    }

    public final Account getFrom() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Account account = this.from;
        int i5 = i3 + 69;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return account;
    }

    public final double getAmountWithOverdraft() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        double d = this.amountWithOverdraft;
        int i4 = i3 + 93;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 59;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof InputValue)) {
            int i4 = ColorUtils + 71;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        InputValue inputValue = (InputValue) other;
        if (!Intrinsics.areEqual(this.from, inputValue.from)) {
            int i6 = FlutterError + 123;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.operationWindow, inputValue.operationWindow) || !Intrinsics.areEqual(this.overdraft, inputValue.overdraft)) {
            return false;
        }
        if (Double.compare(this.amountWithOverdraft, inputValue.amountWithOverdraft) != 0) {
            int i8 = ColorUtils + 125;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        int i10 = ColorUtils + 11;
        FlutterError = i10 % 128;
        int i11 = i10 % 2;
        return true;
    }

    public final InputValue copy(Account from, OperationWindow operationWindow, OverdraftTransaction overdraft, double amountWithOverdraft) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(from, "");
        Intrinsics.checkNotNullParameter(operationWindow, "");
        Intrinsics.checkNotNullParameter(overdraft, "");
        InputValue inputValue = new InputValue(from, operationWindow, overdraft, amountWithOverdraft);
        int i2 = ColorUtils + 19;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return inputValue;
    }

    public final double component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        double d = this.amountWithOverdraft;
        int i5 = i3 + 71;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final OverdraftTransaction component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        OverdraftTransaction overdraftTransaction = this.overdraft;
        int i5 = i3 + 55;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return overdraftTransaction;
    }

    public final OperationWindow component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        OperationWindow operationWindow = this.operationWindow;
        if (i3 == 0) {
            int i4 = 80 / 0;
        }
        return operationWindow;
    }

    public final Account component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 51;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Account account = this.from;
        int i5 = i2 + 73;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return account;
    }

    public static /* synthetic */ InputValue copy$default(InputValue inputValue, Account account, OperationWindow operationWindow, OverdraftTransaction overdraftTransaction, double d, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 93;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            account = inputValue.from;
        }
        Account account2 = account;
        if ((i & 2) != 0) {
            int i5 = FlutterError + 53;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                OperationWindow operationWindow2 = inputValue.operationWindow;
                throw null;
            }
            operationWindow = inputValue.operationWindow;
        }
        OperationWindow operationWindow3 = operationWindow;
        if ((i & 4) != 0) {
            int i6 = FlutterError + 71;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            overdraftTransaction = inputValue.overdraft;
        }
        OverdraftTransaction overdraftTransaction2 = overdraftTransaction;
        if ((i & 8) != 0) {
            int i8 = FlutterError + 21;
            ColorUtils = i8 % 128;
            if (i8 % 2 != 0) {
                double d2 = inputValue.amountWithOverdraft;
                throw null;
            }
            d = inputValue.amountWithOverdraft;
        }
        InputValue inputValueCopy = inputValue.copy(account2, operationWindow3, overdraftTransaction2, d);
        int i9 = FlutterError + 19;
        ColorUtils = i9 % 128;
        if (i9 % 2 == 0) {
            return inputValueCopy;
        }
        throw null;
    }
}
