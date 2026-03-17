package br.com.xpinc.financeui.bankcontacts.detail.domain.model;

import br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/DeleteActionResult;", "", "<init>", "()V", "ChildDeleted", "FatherDeleted", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/DeleteActionResult$ChildDeleted;", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/DeleteActionResult$FatherDeleted;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class DeleteActionResult {
    private DeleteActionResult() {
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000bJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/DeleteActionResult$ChildDeleted;", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/DeleteActionResult;", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;", "bankContact", "", "indexOfRemovedElement", "<init>", "(Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;I)V", "component1", "()Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;", "component2", "()I", "copy", "(Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;I)Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/DeleteActionResult$ChildDeleted;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;", "getBankContact", "I", "getIndexOfRemovedElement"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ChildDeleted extends DeleteActionResult {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        private final BankContact bankContact;
        private final int indexOfRemovedElement;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChildDeleted(BankContact bankContact, int i) {
            super(null);
            Intrinsics.checkNotNullParameter(bankContact, "");
            this.bankContact = bankContact;
            this.indexOfRemovedElement = i;
        }

        public final String toString() {
            int i = 2 % 2;
            BankContact bankContact = this.bankContact;
            int i2 = this.indexOfRemovedElement;
            StringBuilder sb = new StringBuilder("ChildDeleted(bankContact=");
            sb.append(bankContact);
            sb.append(", indexOfRemovedElement=");
            sb.append(i2);
            sb.append(")");
            String string = sb.toString();
            int i3 = FlutterError + 21;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 115;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (this.bankContact.hashCode() * 31) + this.indexOfRemovedElement;
            int i4 = ColorUtils + 39;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 5 / 0;
            }
            return iHashCode;
        }

        public final int getIndexOfRemovedElement() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 75;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.indexOfRemovedElement;
            int i6 = i2 + 13;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public final BankContact getBankContact() {
            int i = 2 % 2;
            int i2 = ColorUtils + 19;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            BankContact bankContact = this.bankContact;
            int i5 = i3 + 45;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 93 / 0;
            }
            return bankContact;
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
        
            if ((r7 instanceof br.com.xpinc.financeui.bankcontacts.detail.domain.model.DeleteActionResult.ChildDeleted) != false) goto L14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
        
            r1 = r1 + 59;
            br.com.xpinc.financeui.bankcontacts.detail.domain.model.DeleteActionResult.ChildDeleted.ColorUtils = r1 % 128;
            r1 = r1 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x002c, code lost:
        
            r7 = (br.com.xpinc.financeui.bankcontacts.detail.domain.model.DeleteActionResult.ChildDeleted) r7;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0036, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r6.bankContact, r7.bankContact) != false) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0038, code lost:
        
            r7 = br.com.xpinc.financeui.bankcontacts.detail.domain.model.DeleteActionResult.ChildDeleted.ColorUtils + 37;
            br.com.xpinc.financeui.bankcontacts.detail.domain.model.DeleteActionResult.ChildDeleted.FlutterError = r7 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0041, code lost:
        
            if ((r7 % 2) != 0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0043, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0044, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0049, code lost:
        
            if (r6.indexOfRemovedElement == r7.indexOfRemovedElement) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x004b, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x004c, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
        
            if (r6 == r7) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
        
            if (r6 == r7) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
        
            r3 = r3 + 5;
            br.com.xpinc.financeui.bankcontacts.detail.domain.model.DeleteActionResult.ChildDeleted.FlutterError = r3 % 128;
            r3 = r3 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
        
            return true;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean equals(java.lang.Object r7) {
            /*
                r6 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.financeui.bankcontacts.detail.domain.model.DeleteActionResult.ChildDeleted.FlutterError
                int r2 = r1 + 19
                int r3 = r2 % 128
                br.com.xpinc.financeui.bankcontacts.detail.domain.model.DeleteActionResult.ChildDeleted.ColorUtils = r3
                int r2 = r2 % r0
                r4 = 1
                r5 = 0
                if (r2 == 0) goto L16
                r2 = 51
                int r2 = r2 / r5
                if (r6 != r7) goto L20
                goto L18
            L16:
                if (r6 != r7) goto L20
            L18:
                int r3 = r3 + 5
                int r7 = r3 % 128
                br.com.xpinc.financeui.bankcontacts.detail.domain.model.DeleteActionResult.ChildDeleted.FlutterError = r7
                int r3 = r3 % r0
                return r4
            L20:
                boolean r2 = r7 instanceof br.com.xpinc.financeui.bankcontacts.detail.domain.model.DeleteActionResult.ChildDeleted
                if (r2 != 0) goto L2c
                int r1 = r1 + 59
                int r7 = r1 % 128
                br.com.xpinc.financeui.bankcontacts.detail.domain.model.DeleteActionResult.ChildDeleted.ColorUtils = r7
                int r1 = r1 % r0
                return r5
            L2c:
                br.com.xpinc.financeui.bankcontacts.detail.domain.model.DeleteActionResult$ChildDeleted r7 = (br.com.xpinc.financeui.bankcontacts.detail.domain.model.DeleteActionResult.ChildDeleted) r7
                br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact r1 = r6.bankContact
                br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact r2 = r7.bankContact
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
                if (r1 != 0) goto L45
                int r7 = br.com.xpinc.financeui.bankcontacts.detail.domain.model.DeleteActionResult.ChildDeleted.ColorUtils
                int r7 = r7 + 37
                int r1 = r7 % 128
                br.com.xpinc.financeui.bankcontacts.detail.domain.model.DeleteActionResult.ChildDeleted.FlutterError = r1
                int r7 = r7 % r0
                if (r7 != 0) goto L44
                return r4
            L44:
                return r5
            L45:
                int r0 = r6.indexOfRemovedElement
                int r7 = r7.indexOfRemovedElement
                if (r0 == r7) goto L4c
                return r5
            L4c:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financeui.bankcontacts.detail.domain.model.DeleteActionResult.ChildDeleted.equals(java.lang.Object):boolean");
        }

        public final ChildDeleted copy(BankContact bankContact, int indexOfRemovedElement) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(bankContact, "");
            ChildDeleted childDeleted = new ChildDeleted(bankContact, indexOfRemovedElement);
            int i2 = FlutterError + 115;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return childDeleted;
        }

        public final int component2() {
            int i = 2 % 2;
            int i2 = FlutterError + 117;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int i4 = this.indexOfRemovedElement;
            if (i3 != 0) {
                int i5 = 21 / 0;
            }
            return i4;
        }

        public final BankContact component1() {
            BankContact bankContact;
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 29;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                bankContact = this.bankContact;
                int i4 = 64 / 0;
            } else {
                bankContact = this.bankContact;
            }
            int i5 = i2 + 81;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                return bankContact;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ ChildDeleted copy$default(ChildDeleted childDeleted, BankContact bankContact, int i, int i2, Object obj) {
            int i3 = 2 % 2;
            if ((i2 & 1) != 0) {
                int i4 = FlutterError + 35;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                bankContact = childDeleted.bankContact;
            }
            if ((i2 & 2) != 0) {
                int i6 = FlutterError + 1;
                ColorUtils = i6 % 128;
                if (i6 % 2 != 0) {
                    i = childDeleted.indexOfRemovedElement;
                    int i7 = 79 / 0;
                } else {
                    i = childDeleted.indexOfRemovedElement;
                }
            }
            return childDeleted.copy(bankContact, i);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/DeleteActionResult$FatherDeleted;", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/DeleteActionResult;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class FatherDeleted extends DeleteActionResult {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        public static final FatherDeleted INSTANCE = new FatherDeleted();

        private FatherDeleted() {
            super(null);
        }

        static {
            int i = FlutterError + 123;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ DeleteActionResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
