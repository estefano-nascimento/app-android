package br.com.xpinc.financeui.bankcontacts.detail.domain.model;

import br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bv\u0018\u00002\u00020\u0001:\u0002\u0006\u0007R\u0014\u0010\u0005\u001a\u00020\u00028'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\u0082\u0001\u0002\b\t"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/IBankContact;", "", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;", "getBankContact", "()Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;", "FlutterError", "WithLimit", "WithoutLimit", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/IBankContact$WithLimit;", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/IBankContact$WithoutLimit;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IBankContact {
    BankContact getBankContact();

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/IBankContact$WithLimit;", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/IBankContact;", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;", "bankContact", "", "value", "<init>", "(Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;D)V", "component1", "()Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;", "component2", "()D", "copy", "(Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;D)Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/IBankContact$WithLimit;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;", "getBankContact", "D", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class WithLimit implements IBankContact {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final BankContact bankContact;
        private final double value;

        public WithLimit(BankContact bankContact, double d) {
            Intrinsics.checkNotNullParameter(bankContact, "");
            this.bankContact = bankContact;
            this.value = d;
        }

        public final String toString() {
            int i = 2 % 2;
            BankContact bankContact = this.bankContact;
            double d = this.value;
            StringBuilder sb = new StringBuilder("WithLimit(bankContact=");
            sb.append(bankContact);
            sb.append(", value=");
            sb.append(d);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 1;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 95;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (this.bankContact.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.value);
            int i4 = IsEnabledMessageCompanion + 85;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 69 / 0;
            }
            return iHashCode;
        }

        public final double getValue() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 43;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.value;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // br.com.xpinc.financeui.bankcontacts.detail.domain.model.IBankContact
        public final BankContact getBankContact() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 117;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            Object obj = null;
            if (i2 % 2 != 0) {
                throw null;
            }
            BankContact bankContact = this.bankContact;
            int i4 = i3 + 57;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return bankContact;
            }
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 71;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof WithLimit)) {
                return false;
            }
            WithLimit withLimit = (WithLimit) other;
            if (!Intrinsics.areEqual(this.bankContact, withLimit.bankContact)) {
                int i3 = IsEnabledMessageCompanion + 55;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                return false;
            }
            if (Double.compare(this.value, withLimit.value) == 0) {
                return true;
            }
            int i5 = ColorUtilsCompanion + 97;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }

        public final WithLimit copy(BankContact bankContact, double value) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(bankContact, "");
            WithLimit withLimit = new WithLimit(bankContact, value);
            int i2 = ColorUtilsCompanion + 91;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return withLimit;
        }

        public final double component2() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 63;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            double d = this.value;
            int i5 = i3 + 23;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 25 / 0;
            }
            return d;
        }

        public final BankContact component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 101;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            BankContact bankContact = this.bankContact;
            int i4 = i2 + 47;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 63 / 0;
            }
            return bankContact;
        }

        public static /* synthetic */ WithLimit copy$default(WithLimit withLimit, BankContact bankContact, double d, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 3;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            int i5 = i3 % 2;
            if ((i & 1) != 0) {
                int i6 = i4 + 1;
                int i7 = i6 % 128;
                ColorUtilsCompanion = i7;
                int i8 = i6 % 2;
                BankContact bankContact2 = withLimit.bankContact;
                if (i8 != 0) {
                    int i9 = 87 / 0;
                }
                int i10 = i7 + 85;
                IsEnabledMessageCompanion = i10 % 128;
                int i11 = i10 % 2;
                bankContact = bankContact2;
            }
            if ((i & 2) != 0) {
                int i12 = ColorUtilsCompanion + 61;
                IsEnabledMessageCompanion = i12 % 128;
                if (i12 % 2 == 0) {
                    double d2 = withLimit.value;
                    throw null;
                }
                d = withLimit.value;
            }
            return withLimit.copy(bankContact, d);
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/IBankContact$WithoutLimit;", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/IBankContact;", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;", "bankContact", "<init>", "(Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;)V", "component1", "()Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;", "copy", "(Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;)Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/IBankContact$WithoutLimit;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;", "getBankContact"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class WithoutLimit implements IBankContact {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        private final BankContact bankContact;

        public WithoutLimit(BankContact bankContact) {
            Intrinsics.checkNotNullParameter(bankContact, "");
            this.bankContact = bankContact;
        }

        public final String toString() {
            int i = 2 % 2;
            BankContact bankContact = this.bankContact;
            StringBuilder sb = new StringBuilder("WithoutLimit(bankContact=");
            sb.append(bankContact);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 45;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 95;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.bankContact.hashCode();
            int i4 = FlutterError + 117;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return iHashCode;
            }
            throw null;
        }

        @Override // br.com.xpinc.financeui.bankcontacts.detail.domain.model.IBankContact
        public final BankContact getBankContact() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 113;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            BankContact bankContact = this.bankContact;
            int i5 = i3 + 69;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return bankContact;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
        
            if ((r6 instanceof br.com.xpinc.financeui.bankcontacts.detail.domain.model.IBankContact.WithoutLimit) == true) goto L15;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
        
            r1 = r1 + 89;
            br.com.xpinc.financeui.bankcontacts.detail.domain.model.IBankContact.WithoutLimit.ColorUtilsCompanion = r1 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
        
            if ((r1 % 2) == 0) goto L14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0026, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0027, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.bankContact, ((br.com.xpinc.financeui.bankcontacts.detail.domain.model.IBankContact.WithoutLimit) r6).bankContact) != false) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0034, code lost:
        
            r6 = br.com.xpinc.financeui.bankcontacts.detail.domain.model.IBankContact.WithoutLimit.ColorUtilsCompanion + 9;
            br.com.xpinc.financeui.bankcontacts.detail.domain.model.IBankContact.WithoutLimit.FlutterError = r6 % 128;
            r6 = r6 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x003e, code lost:
        
            r6 = br.com.xpinc.financeui.bankcontacts.detail.domain.model.IBankContact.WithoutLimit.ColorUtilsCompanion + 31;
            br.com.xpinc.financeui.bankcontacts.detail.domain.model.IBankContact.WithoutLimit.FlutterError = r6 % 128;
            r6 = r6 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
        
            return true;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean equals(java.lang.Object r6) {
            /*
                r5 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.financeui.bankcontacts.detail.domain.model.IBankContact.WithoutLimit.FlutterError
                int r2 = r1 + 63
                int r3 = r2 % 128
                br.com.xpinc.financeui.bankcontacts.detail.domain.model.IBankContact.WithoutLimit.ColorUtilsCompanion = r3
                int r2 = r2 % r0
                r3 = 0
                r4 = 1
                if (r2 == 0) goto L16
                r2 = 66
                int r2 = r2 / r3
                if (r5 != r6) goto L19
                goto L18
            L16:
                if (r5 != r6) goto L19
            L18:
                return r4
            L19:
                boolean r2 = r6 instanceof br.com.xpinc.financeui.bankcontacts.detail.domain.model.IBankContact.WithoutLimit
                if (r2 == r4) goto L28
                int r1 = r1 + 89
                int r6 = r1 % 128
                br.com.xpinc.financeui.bankcontacts.detail.domain.model.IBankContact.WithoutLimit.ColorUtilsCompanion = r6
                int r1 = r1 % r0
                if (r1 == 0) goto L27
                return r4
            L27:
                return r3
            L28:
                br.com.xpinc.financeui.bankcontacts.detail.domain.model.IBankContact$WithoutLimit r6 = (br.com.xpinc.financeui.bankcontacts.detail.domain.model.IBankContact.WithoutLimit) r6
                br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact r1 = r5.bankContact
                br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact r6 = r6.bankContact
                boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
                if (r6 != 0) goto L3e
                int r6 = br.com.xpinc.financeui.bankcontacts.detail.domain.model.IBankContact.WithoutLimit.ColorUtilsCompanion
                int r6 = r6 + 9
                int r1 = r6 % 128
                br.com.xpinc.financeui.bankcontacts.detail.domain.model.IBankContact.WithoutLimit.FlutterError = r1
                int r6 = r6 % r0
                return r3
            L3e:
                int r6 = br.com.xpinc.financeui.bankcontacts.detail.domain.model.IBankContact.WithoutLimit.ColorUtilsCompanion
                int r6 = r6 + 31
                int r1 = r6 % 128
                br.com.xpinc.financeui.bankcontacts.detail.domain.model.IBankContact.WithoutLimit.FlutterError = r1
                int r6 = r6 % r0
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financeui.bankcontacts.detail.domain.model.IBankContact.WithoutLimit.equals(java.lang.Object):boolean");
        }

        public final WithoutLimit copy(BankContact bankContact) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(bankContact, "");
            WithoutLimit withoutLimit = new WithoutLimit(bankContact);
            int i2 = ColorUtilsCompanion + 25;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return withoutLimit;
        }

        public final BankContact component1() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 39;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 == 0) {
                throw null;
            }
            BankContact bankContact = this.bankContact;
            int i4 = i3 + 75;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return bankContact;
        }

        public static /* synthetic */ WithoutLimit copy$default(WithoutLimit withoutLimit, BankContact bankContact, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 15;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            int i5 = i3 % 2;
            if ((i & 1) != 0) {
                bankContact = withoutLimit.bankContact;
                int i6 = i4 + 27;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
            }
            return withoutLimit.copy(bankContact);
        }
    }
}
