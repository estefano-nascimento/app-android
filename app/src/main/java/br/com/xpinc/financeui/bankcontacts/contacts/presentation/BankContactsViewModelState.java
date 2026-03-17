package br.com.xpinc.financeui.bankcontacts.contacts.presentation;

import br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/BankContactsViewModelState;", "", "<init>", "()V", "ShowFocusInContacts", "HideKeyboard", "OnBankContactClick", "UpdateBankContactsList", "Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/BankContactsViewModelState$HideKeyboard;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/BankContactsViewModelState$OnBankContactClick;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/BankContactsViewModelState$ShowFocusInContacts;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/BankContactsViewModelState$UpdateBankContactsList;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class BankContactsViewModelState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/BankContactsViewModelState$ShowFocusInContacts;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/BankContactsViewModelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ShowFocusInContacts extends BankContactsViewModelState {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        public static final ShowFocusInContacts INSTANCE = new ShowFocusInContacts();

        private ShowFocusInContacts() {
            super(null);
        }

        static {
            int i = FlutterError + 3;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    private BankContactsViewModelState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/BankContactsViewModelState$HideKeyboard;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/BankContactsViewModelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class HideKeyboard extends BankContactsViewModelState {
        public static final HideKeyboard INSTANCE = new HideKeyboard();
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private HideKeyboard() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 71;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/BankContactsViewModelState$OnBankContactClick;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/BankContactsViewModelState;", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;", "p0", "<init>", "(Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;", "ColorUtilsCompanion", "()Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class OnBankContactClick extends BankContactsViewModelState {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final BankContact ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnBankContactClick(BankContact bankContact) {
            super(null);
            Intrinsics.checkNotNullParameter(bankContact, "");
            this.ColorUtilsCompanion = bankContact;
        }

        public final String toString() {
            int i = 2 % 2;
            BankContact bankContact = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("OnBankContactClick(ColorUtilsCompanion=");
            sb.append(bankContact);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 77;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 103;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.ColorUtilsCompanion.hashCode();
            int i4 = ColorUtilsCompanion + 121;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final BankContact ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 79;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            BankContact bankContact = this.ColorUtilsCompanion;
            if (i3 != 0) {
                int i4 = 36 / 0;
            }
            return bankContact;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this != p0) {
                if (p0 instanceof OnBankContactClick) {
                    return !(Intrinsics.areEqual(this.ColorUtilsCompanion, ((OnBankContactClick) p0).ColorUtilsCompanion) ^ true);
                }
                int i2 = IsEnabledMessage + 91;
                ColorUtilsCompanion = i2 % 128;
                return i2 % 2 == 0;
            }
            int i3 = ColorUtilsCompanion + 67;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            int i5 = i3 % 2;
            int i6 = i4 + 77;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 96 / 0;
            }
            return true;
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/BankContactsViewModelState$UpdateBankContactsList;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/BankContactsViewModelState;", "", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;", "p0", "<init>", "(Ljava/util/List;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Ljava/util/List;", "IsEnabledMessage", "()Ljava/util/List;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class UpdateBankContactsList extends BankContactsViewModelState {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final List<BankContact> IsEnabledMessageCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateBankContactsList(List<BankContact> list) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "");
            this.IsEnabledMessageCompanion = list;
        }

        public final String toString() {
            int i = 2 % 2;
            List<BankContact> list = this.IsEnabledMessageCompanion;
            StringBuilder sb = new StringBuilder("UpdateBankContactsList(IsEnabledMessageCompanion=");
            sb.append(list);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 107;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 43;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.IsEnabledMessageCompanion.hashCode();
            int i4 = IsEnabledMessageCompanion + 87;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final List<BankContact> IsEnabledMessage() {
            List<BankContact> list;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 117;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                list = this.IsEnabledMessageCompanion;
                int i4 = 25 / 0;
            } else {
                list = this.IsEnabledMessageCompanion;
            }
            int i5 = i2 + 5;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return list;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                return true;
            }
            if (p0 instanceof UpdateBankContactsList) {
                return Intrinsics.areEqual(this.IsEnabledMessageCompanion, ((UpdateBankContactsList) p0).IsEnabledMessageCompanion);
            }
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 27;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 13;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 69 / 0;
            }
            return false;
        }
    }

    public /* synthetic */ BankContactsViewModelState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
