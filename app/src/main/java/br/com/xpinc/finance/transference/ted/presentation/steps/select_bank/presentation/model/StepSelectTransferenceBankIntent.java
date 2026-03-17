package br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.model;

import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.model.BankOption;
import br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterResultVO;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/model/StepSelectTransferenceBankIntent;", "", "<init>", "()V", "FilterResultSelected", "BankSelected", "RetryClicked", "BottomSheetContinueClicked", "BottomSheetCancelClicked", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/model/StepSelectTransferenceBankIntent$BankSelected;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/model/StepSelectTransferenceBankIntent$BottomSheetCancelClicked;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/model/StepSelectTransferenceBankIntent$BottomSheetContinueClicked;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/model/StepSelectTransferenceBankIntent$FilterResultSelected;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/model/StepSelectTransferenceBankIntent$RetryClicked;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class StepSelectTransferenceBankIntent {
    private StepSelectTransferenceBankIntent() {
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/model/StepSelectTransferenceBankIntent$FilterResultSelected;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/model/StepSelectTransferenceBankIntent;", "Lbr/com/xpinc/mobile/filters/simple/SomaXpSimpleFilterResultVO;", "filterResult", "<init>", "(Lbr/com/xpinc/mobile/filters/simple/SomaXpSimpleFilterResultVO;)V", "component1", "()Lbr/com/xpinc/mobile/filters/simple/SomaXpSimpleFilterResultVO;", "copy", "(Lbr/com/xpinc/mobile/filters/simple/SomaXpSimpleFilterResultVO;)Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/model/StepSelectTransferenceBankIntent$FilterResultSelected;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/mobile/filters/simple/SomaXpSimpleFilterResultVO;", "getFilterResult"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class FilterResultSelected extends StepSelectTransferenceBankIntent {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;
        private final SomaXpSimpleFilterResultVO filterResult;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FilterResultSelected(SomaXpSimpleFilterResultVO somaXpSimpleFilterResultVO) {
            super(null);
            Intrinsics.checkNotNullParameter(somaXpSimpleFilterResultVO, "");
            this.filterResult = somaXpSimpleFilterResultVO;
        }

        public final String toString() {
            int i = 2 % 2;
            SomaXpSimpleFilterResultVO somaXpSimpleFilterResultVO = this.filterResult;
            StringBuilder sb = new StringBuilder("FilterResultSelected(filterResult=");
            sb.append(somaXpSimpleFilterResultVO);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 7;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 79;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            SomaXpSimpleFilterResultVO somaXpSimpleFilterResultVO = this.filterResult;
            if (i3 == 0) {
                return somaXpSimpleFilterResultVO.hashCode();
            }
            somaXpSimpleFilterResultVO.hashCode();
            throw null;
        }

        public final SomaXpSimpleFilterResultVO getFilterResult() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 95;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            SomaXpSimpleFilterResultVO somaXpSimpleFilterResultVO = this.filterResult;
            if (i3 == 0) {
                int i4 = 4 / 0;
            }
            return somaXpSimpleFilterResultVO;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof FilterResultSelected)) {
                int i2 = IsEnabledMessage + 9;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            if (!(!Intrinsics.areEqual(this.filterResult, ((FilterResultSelected) other).filterResult))) {
                return true;
            }
            int i4 = ColorUtilsCompanion + 77;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final FilterResultSelected copy(SomaXpSimpleFilterResultVO filterResult) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(filterResult, "");
            FilterResultSelected filterResultSelected = new FilterResultSelected(filterResult);
            int i2 = IsEnabledMessage + 121;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return filterResultSelected;
            }
            throw null;
        }

        public final SomaXpSimpleFilterResultVO component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 15;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            SomaXpSimpleFilterResultVO somaXpSimpleFilterResultVO = this.filterResult;
            int i5 = i2 + 111;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return somaXpSimpleFilterResultVO;
        }

        public static /* synthetic */ FilterResultSelected copy$default(FilterResultSelected filterResultSelected, SomaXpSimpleFilterResultVO somaXpSimpleFilterResultVO, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage;
            int i4 = i3 + 101;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i & 1;
            if (i4 % 2 == 0 ? i5 != 0 : i5 != 0) {
                somaXpSimpleFilterResultVO = filterResultSelected.filterResult;
                int i6 = i3 + 91;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
            }
            return filterResultSelected.copy(somaXpSimpleFilterResultVO);
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/model/StepSelectTransferenceBankIntent$BankSelected;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/model/StepSelectTransferenceBankIntent;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/model/BankOption;", "bankOption", "<init>", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/model/BankOption;)V", "component1", "()Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/model/BankOption;", "copy", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/model/BankOption;)Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/model/StepSelectTransferenceBankIntent$BankSelected;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/model/BankOption;", "getBankOption"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class BankSelected extends StepSelectTransferenceBankIntent {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;
        private final BankOption bankOption;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BankSelected(BankOption bankOption) {
            super(null);
            Intrinsics.checkNotNullParameter(bankOption, "");
            this.bankOption = bankOption;
        }

        public final String toString() {
            int i = 2 % 2;
            BankOption bankOption = this.bankOption;
            StringBuilder sb = new StringBuilder("BankSelected(bankOption=");
            sb.append(bankOption);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 25;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 39 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 37;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.bankOption.hashCode();
            int i4 = IsEnabledMessage + 99;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                return iHashCode;
            }
            throw null;
        }

        public final BankOption getBankOption() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 117;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            BankOption bankOption = this.bankOption;
            int i5 = i3 + 27;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return bankOption;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 23;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            if (this == other) {
                int i5 = i2 + 75;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return true;
            }
            if (!(other instanceof BankSelected) || !Intrinsics.areEqual(this.bankOption, ((BankSelected) other).bankOption)) {
                return false;
            }
            int i7 = IsEnabledMessage + 67;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            return true;
        }

        public final BankSelected copy(BankOption bankOption) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(bankOption, "");
            BankSelected bankSelected = new BankSelected(bankOption);
            int i2 = IsEnabledMessage + 93;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 16 / 0;
            }
            return bankSelected;
        }

        public final BankOption component1() {
            BankOption bankOption;
            int i = 2 % 2;
            int i2 = ColorUtils + 41;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 == 0) {
                bankOption = this.bankOption;
                int i4 = 22 / 0;
            } else {
                bankOption = this.bankOption;
            }
            int i5 = i3 + 7;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return bankOption;
        }

        public static /* synthetic */ BankSelected copy$default(BankSelected bankSelected, BankOption bankOption, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = IsEnabledMessage + 119;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    BankOption bankOption2 = bankSelected.bankOption;
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                bankOption = bankSelected.bankOption;
            }
            BankSelected bankSelectedCopy = bankSelected.copy(bankOption);
            int i4 = IsEnabledMessage + 97;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return bankSelectedCopy;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/model/StepSelectTransferenceBankIntent$RetryClicked;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/model/StepSelectTransferenceBankIntent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class RetryClicked extends StepSelectTransferenceBankIntent {
        public static final RetryClicked INSTANCE = new RetryClicked();
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private RetryClicked() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 13;
            IsEnabledMessage = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/model/StepSelectTransferenceBankIntent$BottomSheetContinueClicked;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/model/StepSelectTransferenceBankIntent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class BottomSheetContinueClicked extends StepSelectTransferenceBankIntent {
        private static int ColorUtils = 1;
        public static final BottomSheetContinueClicked INSTANCE = new BottomSheetContinueClicked();
        private static int IsEnabledMessageCompanion;

        private BottomSheetContinueClicked() {
            super(null);
        }

        static {
            int i = ColorUtils + 107;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/model/StepSelectTransferenceBankIntent$BottomSheetCancelClicked;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/model/StepSelectTransferenceBankIntent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class BottomSheetCancelClicked extends StepSelectTransferenceBankIntent {
        private static int ColorUtils = 1;
        private static int FlutterError;
        public static final BottomSheetCancelClicked INSTANCE = new BottomSheetCancelClicked();

        private BottomSheetCancelClicked() {
            super(null);
        }

        static {
            int i = FlutterError + 107;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                int i2 = 14 / 0;
            }
        }
    }

    public /* synthetic */ StepSelectTransferenceBankIntent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
