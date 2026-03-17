package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.model;

import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.model.Account;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.model.OverdraftTransaction;
import br.com.xpinc.financecomponenents.dateoption.model.OperationWindow;
import com.google.firebase.messaging.Constants;
import com.xpinc.soma.inputs.SomaTransactionsVO;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JB\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b'\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b)\u0010\u0013R\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010*\u001a\u0004\b+\u0010\u0015R\u001a\u0010\u000b\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010,\u001a\u0004\b-\u0010\u0017"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/InputValueVO;", "", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/Account;", Constants.MessagePayloadKeys.FROM, "Lbr/com/xpinc/financecomponenents/dateoption/model/OperationWindow;", "operationWindow", "Lcom/xpinc/soma/inputs/SomaTransactionsVO;", "inputTransaction", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/OverdraftTransaction;", "overdraftTransaction", "", "amountWithOverdraft", "<init>", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/Account;Lbr/com/xpinc/financecomponenents/dateoption/model/OperationWindow;Lcom/xpinc/soma/inputs/SomaTransactionsVO;Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/OverdraftTransaction;D)V", "component1", "()Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/Account;", "component2", "()Lbr/com/xpinc/financecomponenents/dateoption/model/OperationWindow;", "component3", "()Lcom/xpinc/soma/inputs/SomaTransactionsVO;", "component4", "()Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/OverdraftTransaction;", "component5", "()D", "copy", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/Account;Lbr/com/xpinc/financecomponenents/dateoption/model/OperationWindow;Lcom/xpinc/soma/inputs/SomaTransactionsVO;Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/OverdraftTransaction;D)Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/InputValueVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/Account;", "getFrom", "Lbr/com/xpinc/financecomponenents/dateoption/model/OperationWindow;", "getOperationWindow", "Lcom/xpinc/soma/inputs/SomaTransactionsVO;", "getInputTransaction", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/OverdraftTransaction;", "getOverdraftTransaction", "D", "getAmountWithOverdraft"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InputValueVO {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final double amountWithOverdraft;
    private final Account from;
    private final SomaTransactionsVO inputTransaction;
    private final OperationWindow operationWindow;
    private final OverdraftTransaction overdraftTransaction;

    public InputValueVO(Account account, OperationWindow operationWindow, SomaTransactionsVO somaTransactionsVO, OverdraftTransaction overdraftTransaction, double d) {
        Intrinsics.checkNotNullParameter(account, "");
        Intrinsics.checkNotNullParameter(operationWindow, "");
        Intrinsics.checkNotNullParameter(somaTransactionsVO, "");
        Intrinsics.checkNotNullParameter(overdraftTransaction, "");
        this.from = account;
        this.operationWindow = operationWindow;
        this.inputTransaction = somaTransactionsVO;
        this.overdraftTransaction = overdraftTransaction;
        this.amountWithOverdraft = d;
    }

    public final String toString() {
        int i = 2 % 2;
        Account account = this.from;
        OperationWindow operationWindow = this.operationWindow;
        SomaTransactionsVO somaTransactionsVO = this.inputTransaction;
        OverdraftTransaction overdraftTransaction = this.overdraftTransaction;
        double d = this.amountWithOverdraft;
        StringBuilder sb = new StringBuilder("InputValueVO(from=");
        sb.append(account);
        sb.append(", operationWindow=");
        sb.append(operationWindow);
        sb.append(", inputTransaction=");
        sb.append(somaTransactionsVO);
        sb.append(", overdraftTransaction=");
        sb.append(overdraftTransaction);
        sb.append(", amountWithOverdraft=");
        sb.append(d);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 65;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((this.from.hashCode() * 31) + this.operationWindow.hashCode()) * 31) + this.inputTransaction.hashCode()) * 31) + this.overdraftTransaction.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.amountWithOverdraft);
        int i4 = IsEnabledMessage + 109;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final OverdraftTransaction getOverdraftTransaction() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 29;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        OverdraftTransaction overdraftTransaction = this.overdraftTransaction;
        int i5 = i2 + 105;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return overdraftTransaction;
    }

    public final OperationWindow getOperationWindow() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        OperationWindow operationWindow = this.operationWindow;
        int i4 = i3 + 41;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return operationWindow;
    }

    public final SomaTransactionsVO getInputTransaction() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SomaTransactionsVO somaTransactionsVO = this.inputTransaction;
        if (i3 == 0) {
            int i4 = 21 / 0;
        }
        return somaTransactionsVO;
    }

    public final Account getFrom() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 51;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        Account account = this.from;
        int i4 = i2 + 31;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return account;
        }
        throw null;
    }

    public final double getAmountWithOverdraft() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.amountWithOverdraft;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof InputValueVO)) {
            return false;
        }
        InputValueVO inputValueVO = (InputValueVO) other;
        if (!Intrinsics.areEqual(this.from, inputValueVO.from)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.operationWindow, inputValueVO.operationWindow)) {
            int i2 = IsEnabledMessage + 95;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.inputTransaction, inputValueVO.inputTransaction)) {
            int i4 = IsEnabledMessage + 71;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.overdraftTransaction, inputValueVO.overdraftTransaction) || Double.compare(this.amountWithOverdraft, inputValueVO.amountWithOverdraft) != 0) {
            return false;
        }
        int i6 = ColorUtilsCompanion + 123;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 6 / 0;
        }
        return true;
    }

    public final InputValueVO copy(Account from, OperationWindow operationWindow, SomaTransactionsVO inputTransaction, OverdraftTransaction overdraftTransaction, double amountWithOverdraft) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(from, "");
        Intrinsics.checkNotNullParameter(operationWindow, "");
        Intrinsics.checkNotNullParameter(inputTransaction, "");
        Intrinsics.checkNotNullParameter(overdraftTransaction, "");
        InputValueVO inputValueVO = new InputValueVO(from, operationWindow, inputTransaction, overdraftTransaction, amountWithOverdraft);
        int i2 = ColorUtilsCompanion + 81;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 19 / 0;
        }
        return inputValueVO;
    }

    public final double component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        double d = this.amountWithOverdraft;
        int i5 = i3 + 123;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final OverdraftTransaction component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.overdraftTransaction;
        }
        throw null;
    }

    public final SomaTransactionsVO component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        SomaTransactionsVO somaTransactionsVO = this.inputTransaction;
        int i5 = i3 + 57;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return somaTransactionsVO;
        }
        throw null;
    }

    public final OperationWindow component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        OperationWindow operationWindow = this.operationWindow;
        int i5 = i3 + 113;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return operationWindow;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Account component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Account account = this.from;
        int i5 = i3 + 81;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return account;
        }
        throw null;
    }

    public static /* synthetic */ InputValueVO copy$default(InputValueVO inputValueVO, Account account, OperationWindow operationWindow, SomaTransactionsVO somaTransactionsVO, OverdraftTransaction overdraftTransaction, double d, int i, Object obj) {
        double d2;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 39;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        Account account2 = (i3 % 2 == 0 ? (i & 1) == 0 : (i & 1) == 0) ? account : inputValueVO.from;
        OperationWindow operationWindow2 = (i & 2) != 0 ? inputValueVO.operationWindow : operationWindow;
        SomaTransactionsVO somaTransactionsVO2 = (i & 4) != 0 ? inputValueVO.inputTransaction : somaTransactionsVO;
        OverdraftTransaction overdraftTransaction2 = (i & 8) != 0 ? inputValueVO.overdraftTransaction : overdraftTransaction;
        if ((i & 16) != 0) {
            int i5 = i4 + 61;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            d2 = inputValueVO.amountWithOverdraft;
        } else {
            d2 = d;
        }
        return inputValueVO.copy(account2, operationWindow2, somaTransactionsVO2, overdraftTransaction2, d2);
    }
}
