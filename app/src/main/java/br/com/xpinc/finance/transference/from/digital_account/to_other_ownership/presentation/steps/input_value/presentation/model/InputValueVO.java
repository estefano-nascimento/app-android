package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.model;

import br.com.xpinc.finance.transference.ui.components.vo.InfoSheetVO;
import com.google.firebase.messaging.Constants;
import com.xpinc.soma.inputs.SomaTransactionsVO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/InputValueVO;", "", "Lbr/com/xpinc/finance/transference/ui/components/vo/InfoSheetVO;", Constants.MessagePayloadKeys.FROM, "Lcom/xpinc/soma/inputs/SomaTransactionsVO;", "inputTransaction", "<init>", "(Lbr/com/xpinc/finance/transference/ui/components/vo/InfoSheetVO;Lcom/xpinc/soma/inputs/SomaTransactionsVO;)V", "component1", "()Lbr/com/xpinc/finance/transference/ui/components/vo/InfoSheetVO;", "component2", "()Lcom/xpinc/soma/inputs/SomaTransactionsVO;", "copy", "(Lbr/com/xpinc/finance/transference/ui/components/vo/InfoSheetVO;Lcom/xpinc/soma/inputs/SomaTransactionsVO;)Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/InputValueVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/finance/transference/ui/components/vo/InfoSheetVO;", "getFrom", "Lcom/xpinc/soma/inputs/SomaTransactionsVO;", "getInputTransaction"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InputValueVO {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final InfoSheetVO from;
    private final SomaTransactionsVO inputTransaction;

    public InputValueVO(InfoSheetVO infoSheetVO, SomaTransactionsVO somaTransactionsVO) {
        Intrinsics.checkNotNullParameter(infoSheetVO, "");
        Intrinsics.checkNotNullParameter(somaTransactionsVO, "");
        this.from = infoSheetVO;
        this.inputTransaction = somaTransactionsVO;
    }

    public final String toString() {
        int i = 2 % 2;
        InfoSheetVO infoSheetVO = this.from;
        SomaTransactionsVO somaTransactionsVO = this.inputTransaction;
        StringBuilder sb = new StringBuilder("InputValueVO(from=");
        sb.append(infoSheetVO);
        sb.append(", inputTransaction=");
        sb.append(somaTransactionsVO);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 23;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.from.hashCode() * 31) + this.inputTransaction.hashCode();
        int i4 = IsEnabledMessageCompanion + 115;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final SomaTransactionsVO getInputTransaction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        SomaTransactionsVO somaTransactionsVO = this.inputTransaction;
        int i5 = i3 + 53;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return somaTransactionsVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final InfoSheetVO getFrom() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        InfoSheetVO infoSheetVO = this.from;
        int i5 = i3 + 27;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 51 / 0;
        }
        return infoSheetVO;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 125;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (other instanceof InputValueVO) {
            InputValueVO inputValueVO = (InputValueVO) other;
            return Intrinsics.areEqual(this.from, inputValueVO.from) && Intrinsics.areEqual(this.inputTransaction, inputValueVO.inputTransaction);
        }
        int i4 = IsEnabledMessageCompanion + 105;
        FlutterError = i4 % 128;
        return i4 % 2 != 0;
    }

    public final InputValueVO copy(InfoSheetVO from, SomaTransactionsVO inputTransaction) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(from, "");
        Intrinsics.checkNotNullParameter(inputTransaction, "");
        InputValueVO inputValueVO = new InputValueVO(from, inputTransaction);
        int i2 = FlutterError + 3;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 95 / 0;
        }
        return inputValueVO;
    }

    public final SomaTransactionsVO component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.inputTransaction;
        }
        throw null;
    }

    public final InfoSheetVO component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.from;
        }
        throw null;
    }

    public static /* synthetic */ InputValueVO copy$default(InputValueVO inputValueVO, InfoSheetVO infoSheetVO, SomaTransactionsVO somaTransactionsVO, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 121;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            infoSheetVO = inputValueVO.from;
            int i6 = i3 + 19;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        if ((i & 2) != 0) {
            somaTransactionsVO = inputValueVO.inputTransaction;
        }
        return inputValueVO.copy(infoSheetVO, somaTransactionsVO);
    }
}
