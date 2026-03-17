package br.com.xpinc.financeui.bankcontacts.detail.presentation;

import br.com.xpinc.finance.navigations.model.transference.ToTEDNavDirection;
import br.com.xpinc.financeui.bankcontacts.detail.presentation.model.BankAccountContactCellVO;
import br.com.xpinc.financeui.bankcontacts.detail.presentation.model.BankContactListItem;
import br.com.xpinc.financeui.bankcontacts.model.BankContactData;
import br.com.xpinc.financeui.bankcontacts.model.PixContactData;
import br.com.xpinc.financeui.bankcontacts.model.TefContactData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\r\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\r\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState;", "", "<init>", "()V", "OnGetBankContactDetail", "OnGetBankContactDetailAfterRemoval", "OnGetBankContactDetailError", "OnDefaultError", "OnDeleteContactAccountSuccess", "OnDeleteContactAccountError", "OnDeleteFullContactSuccess", "OnDeleteFullContactError", "OnGoToPixKeyFlow", "OnGoToPixBankDataFlow", "OnGoToPixXPBankDataFlow", "OnGoToTransferTEDFlow", "OnShowChooseTransferType", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState$OnDefaultError;", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState$OnDeleteContactAccountError;", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState$OnDeleteContactAccountSuccess;", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState$OnDeleteFullContactError;", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState$OnDeleteFullContactSuccess;", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState$OnGetBankContactDetail;", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState$OnGetBankContactDetailAfterRemoval;", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState$OnGetBankContactDetailError;", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState$OnGoToPixBankDataFlow;", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState$OnGoToPixKeyFlow;", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState$OnGoToPixXPBankDataFlow;", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState$OnGoToTransferTEDFlow;", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState$OnShowChooseTransferType;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class BankContactDetailViewModelState {
    private BankContactDetailViewModelState() {
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState$OnGetBankContactDetail;", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState;", "", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankContactListItem;", "p0", "<init>", "(Ljava/util/List;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/util/List;", "IsEnabledMessageCompanion", "()Ljava/util/List;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class OnGetBankContactDetail extends BankContactDetailViewModelState {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final List<BankContactListItem> ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OnGetBankContactDetail(List<? extends BankContactListItem> list) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "");
            this.ColorUtils = list;
        }

        public final String toString() {
            int i = 2 % 2;
            List<BankContactListItem> list = this.ColorUtils;
            StringBuilder sb = new StringBuilder("OnGetBankContactDetail(ColorUtils=");
            sb.append(list);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 37;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 98 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 85;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.ColorUtils.hashCode();
            int i4 = ColorUtilsCompanion + 91;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final List<BankContactListItem> IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 125;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            List<BankContactListItem> list = this.ColorUtils;
            int i5 = i3 + 11;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return list;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 107;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            if (this == p0) {
                int i5 = i2 + 39;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return true;
            }
            if (p0 instanceof OnGetBankContactDetail) {
                return Intrinsics.areEqual(this.ColorUtils, ((OnGetBankContactDetail) p0).ColorUtils);
            }
            int i7 = i2 + 19;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                return false;
            }
            throw null;
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState$OnGetBankContactDetailAfterRemoval;", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState;", "", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankContactListItem;", "p0", "<init>", "(Ljava/util/List;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Ljava/util/List;", "IsEnabledMessage", "()Ljava/util/List;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class OnGetBankContactDetailAfterRemoval extends BankContactDetailViewModelState {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final List<BankContactListItem> FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OnGetBankContactDetailAfterRemoval(List<? extends BankContactListItem> list) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "");
            this.FlutterError = list;
        }

        public final String toString() {
            int i = 2 % 2;
            List<BankContactListItem> list = this.FlutterError;
            StringBuilder sb = new StringBuilder("OnGetBankContactDetailAfterRemoval(FlutterError=");
            sb.append(list);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 15;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 53;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.FlutterError.hashCode();
            int i4 = IsEnabledMessage + 25;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return iHashCode;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final List<BankContactListItem> IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 59;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            List<BankContactListItem> list = this.FlutterError;
            int i5 = i2 + 13;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                return list;
            }
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this != p0) {
                if (p0 instanceof OnGetBankContactDetailAfterRemoval) {
                    return Intrinsics.areEqual(this.FlutterError, ((OnGetBankContactDetailAfterRemoval) p0).FlutterError);
                }
                int i2 = FlutterError + 21;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            int i4 = FlutterError + 75;
            int i5 = i4 % 128;
            IsEnabledMessage = i5;
            int i6 = i4 % 2;
            int i7 = i5 + 121;
            FlutterError = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = 63 / 0;
            }
            return true;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState$OnGetBankContactDetailError;", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class OnGetBankContactDetailError extends BankContactDetailViewModelState {
        private static int FlutterError = 0;
        public static final OnGetBankContactDetailError INSTANCE = new OnGetBankContactDetailError();
        private static int IsEnabledMessage = 1;

        private OnGetBankContactDetailError() {
            super(null);
        }

        static {
            int i = FlutterError + 69;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState$OnDefaultError;", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class OnDefaultError extends BankContactDetailViewModelState {
        private static int ColorUtilsCompanion = 1;
        public static final OnDefaultError INSTANCE = new OnDefaultError();
        private static int IsEnabledMessageCompanion;

        private OnDefaultError() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 13;
            ColorUtilsCompanion = i % 128;
            if (i % 2 == 0) {
                int i2 = 71 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState$OnDeleteContactAccountSuccess;", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class OnDeleteContactAccountSuccess extends BankContactDetailViewModelState {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        public static final OnDeleteContactAccountSuccess INSTANCE = new OnDeleteContactAccountSuccess();

        private OnDeleteContactAccountSuccess() {
            super(null);
        }

        static {
            int i = ColorUtils + 123;
            ColorUtilsCompanion = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState$OnDeleteContactAccountError;", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class OnDeleteContactAccountError extends BankContactDetailViewModelState {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        public static final OnDeleteContactAccountError INSTANCE = new OnDeleteContactAccountError();

        private OnDeleteContactAccountError() {
            super(null);
        }

        static {
            int i = FlutterError + 91;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState$OnDeleteFullContactSuccess;", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class OnDeleteFullContactSuccess extends BankContactDetailViewModelState {
        private static int ColorUtils = 1;
        public static final OnDeleteFullContactSuccess INSTANCE = new OnDeleteFullContactSuccess();
        private static int IsEnabledMessage;

        private OnDeleteFullContactSuccess() {
            super(null);
        }

        static {
            int i = ColorUtils + 55;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState$OnDeleteFullContactError;", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class OnDeleteFullContactError extends BankContactDetailViewModelState {
        private static int ColorUtilsCompanion = 1;
        public static final OnDeleteFullContactError INSTANCE = new OnDeleteFullContactError();
        private static int IsEnabledMessageCompanion;

        private OnDeleteFullContactError() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 29;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState$OnGoToPixKeyFlow;", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState;", "Lbr/com/xpinc/financeui/bankcontacts/model/PixContactData;", "p0", "<init>", "(Lbr/com/xpinc/financeui/bankcontacts/model/PixContactData;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Lbr/com/xpinc/financeui/bankcontacts/model/PixContactData;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class OnGoToPixKeyFlow extends BankContactDetailViewModelState {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final PixContactData ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnGoToPixKeyFlow(PixContactData pixContactData) {
            super(null);
            Intrinsics.checkNotNullParameter(pixContactData, "");
            this.ColorUtilsCompanion = pixContactData;
        }

        public final String toString() {
            int i = 2 % 2;
            PixContactData pixContactData = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("OnGoToPixKeyFlow(ColorUtilsCompanion=");
            sb.append(pixContactData);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 101;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 5 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 13;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.ColorUtilsCompanion.hashCode();
            int i4 = IsEnabledMessageCompanion + 121;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return iHashCode;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof OnGoToPixKeyFlow)) {
                return false;
            }
            if (Intrinsics.areEqual(this.ColorUtilsCompanion, ((OnGoToPixKeyFlow) p0).ColorUtilsCompanion)) {
                int i2 = IsEnabledMessageCompanion + 79;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            int i4 = ColorUtilsCompanion + 5;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState$OnGoToPixBankDataFlow;", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState;", "Lbr/com/xpinc/financeui/bankcontacts/model/BankContactData;", "p0", "<init>", "(Lbr/com/xpinc/financeui/bankcontacts/model/BankContactData;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Lbr/com/xpinc/financeui/bankcontacts/model/BankContactData;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class OnGoToPixBankDataFlow extends BankContactDetailViewModelState {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;
        private final BankContactData ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnGoToPixBankDataFlow(BankContactData bankContactData) {
            super(null);
            Intrinsics.checkNotNullParameter(bankContactData, "");
            this.ColorUtils = bankContactData;
        }

        public final String toString() {
            int i = 2 % 2;
            BankContactData bankContactData = this.ColorUtils;
            StringBuilder sb = new StringBuilder("OnGoToPixBankDataFlow(ColorUtils=");
            sb.append(bankContactData);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 55;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 91;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            BankContactData bankContactData = this.ColorUtils;
            if (i3 != 0) {
                return bankContactData.hashCode();
            }
            bankContactData.hashCode();
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 41;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            if (i3 % 2 == 0) {
                throw null;
            }
            if (this == p0) {
                int i5 = i2 + 55;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return true;
            }
            if (p0 instanceof OnGoToPixBankDataFlow) {
                return Intrinsics.areEqual(this.ColorUtils, ((OnGoToPixBankDataFlow) p0).ColorUtils);
            }
            int i7 = i4 + 37;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState$OnGoToPixXPBankDataFlow;", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState;", "Lbr/com/xpinc/financeui/bankcontacts/model/TefContactData;", "p0", "<init>", "(Lbr/com/xpinc/financeui/bankcontacts/model/TefContactData;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Lbr/com/xpinc/financeui/bankcontacts/model/TefContactData;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class OnGoToPixXPBankDataFlow extends BankContactDetailViewModelState {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;
        private final TefContactData IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnGoToPixXPBankDataFlow(TefContactData tefContactData) {
            super(null);
            Intrinsics.checkNotNullParameter(tefContactData, "");
            this.IsEnabledMessage = tefContactData;
        }

        public final String toString() {
            int i = 2 % 2;
            TefContactData tefContactData = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("OnGoToPixXPBankDataFlow(IsEnabledMessage=");
            sb.append(tefContactData);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 115;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int i2 = ColorUtils + 47;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                iHashCode = this.IsEnabledMessage.hashCode();
                int i3 = 71 / 0;
            } else {
                iHashCode = this.IsEnabledMessage.hashCode();
            }
            int i4 = IsEnabledMessageCompanion + 69;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 51 / 0;
            }
            return iHashCode;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 19;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof OnGoToPixXPBankDataFlow)) {
                int i5 = i2 + 93;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return false;
            }
            if (!(!Intrinsics.areEqual(this.IsEnabledMessage, ((OnGoToPixXPBankDataFlow) p0).IsEnabledMessage))) {
                return true;
            }
            int i7 = ColorUtils + 27;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState$OnGoToTransferTEDFlow;", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState;", "Lbr/com/xpinc/finance/navigations/model/transference/ToTEDNavDirection$FromBankContacts;", "p0", "<init>", "(Lbr/com/xpinc/finance/navigations/model/transference/ToTEDNavDirection$FromBankContacts;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Lbr/com/xpinc/finance/navigations/model/transference/ToTEDNavDirection$FromBankContacts;", "ColorUtils", "()Lbr/com/xpinc/finance/navigations/model/transference/ToTEDNavDirection$FromBankContacts;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class OnGoToTransferTEDFlow extends BankContactDetailViewModelState {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final ToTEDNavDirection.FromBankContacts IsEnabledMessageCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnGoToTransferTEDFlow(ToTEDNavDirection.FromBankContacts fromBankContacts) {
            super(null);
            Intrinsics.checkNotNullParameter(fromBankContacts, "");
            this.IsEnabledMessageCompanion = fromBankContacts;
        }

        public final String toString() {
            int i = 2 % 2;
            ToTEDNavDirection.FromBankContacts fromBankContacts = this.IsEnabledMessageCompanion;
            StringBuilder sb = new StringBuilder("OnGoToTransferTEDFlow(IsEnabledMessageCompanion=");
            sb.append(fromBankContacts);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 109;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 41;
            FlutterError = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                this.IsEnabledMessageCompanion.hashCode();
                obj.hashCode();
                throw null;
            }
            int iHashCode = this.IsEnabledMessageCompanion.hashCode();
            int i3 = FlutterError + 43;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                return iHashCode;
            }
            obj.hashCode();
            throw null;
        }

        public final ToTEDNavDirection.FromBankContacts ColorUtils() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 35;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            ToTEDNavDirection.FromBankContacts fromBankContacts = this.IsEnabledMessageCompanion;
            int i5 = i2 + 51;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return fromBankContacts;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 123;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 == 0) {
                throw null;
            }
            if (this == p0) {
                return true;
            }
            if (p0 instanceof OnGoToTransferTEDFlow) {
                return Intrinsics.areEqual(this.IsEnabledMessageCompanion, ((OnGoToTransferTEDFlow) p0).IsEnabledMessageCompanion);
            }
            int i4 = i3 + 39;
            IsEnabledMessage = i4 % 128;
            return i4 % 2 != 0;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState$OnShowChooseTransferType;", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailViewModelState;", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankAccountContactCellVO;", "p0", "<init>", "(Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankAccountContactCellVO;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankAccountContactCellVO;", "ColorUtils", "()Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankAccountContactCellVO;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class OnShowChooseTransferType extends BankContactDetailViewModelState {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final BankAccountContactCellVO IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnShowChooseTransferType(BankAccountContactCellVO bankAccountContactCellVO) {
            super(null);
            Intrinsics.checkNotNullParameter(bankAccountContactCellVO, "");
            this.IsEnabledMessage = bankAccountContactCellVO;
        }

        public final String toString() {
            int i = 2 % 2;
            BankAccountContactCellVO bankAccountContactCellVO = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("OnShowChooseTransferType(IsEnabledMessage=");
            sb.append(bankAccountContactCellVO);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 67;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 45;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.IsEnabledMessage.hashCode();
            int i4 = IsEnabledMessage + 9;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return iHashCode;
            }
            throw null;
        }

        public final BankAccountContactCellVO ColorUtils() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 91;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            BankAccountContactCellVO bankAccountContactCellVO = this.IsEnabledMessage;
            int i5 = i3 + 77;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return bankAccountContactCellVO;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                return true;
            }
            if (p0 instanceof OnShowChooseTransferType) {
                if (Intrinsics.areEqual(this.IsEnabledMessage, ((OnShowChooseTransferType) p0).IsEnabledMessage)) {
                    return true;
                }
                int i2 = IsEnabledMessage + 123;
                IsEnabledMessageCompanion = i2 % 128;
                return i2 % 2 != 0;
            }
            int i3 = IsEnabledMessage + 111;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public /* synthetic */ BankContactDetailViewModelState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
