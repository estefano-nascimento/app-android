package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model;

import com.xpinc.soma.buttons.model.Action;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ \u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ4\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0018\b\u0002\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR*\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\r"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/model/TEFContext;", "", "", "balance", "Ljava/util/ArrayList;", "Lcom/xpinc/soma/buttons/model/Action;", "Lkotlin/collections/ColorUtilsCompanion;", "transferValueOptions", "<init>", "(DLjava/util/ArrayList;)V", "component1", "()D", "component2", "()Ljava/util/ArrayList;", "copy", "(DLjava/util/ArrayList;)Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/model/TEFContext;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "D", "getBalance", "Ljava/util/ArrayList;", "getTransferValueOptions"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TEFContext {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final double balance;
    private final ArrayList<Action> transferValueOptions;

    public TEFContext(double d, ArrayList<Action> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "");
        this.balance = d;
        this.transferValueOptions = arrayList;
    }

    public final String toString() {
        int i = 2 % 2;
        double d = this.balance;
        ArrayList<Action> arrayList = this.transferValueOptions;
        StringBuilder sb = new StringBuilder("TEFContext(balance=");
        sb.append(d);
        sb.append(", transferValueOptions=");
        sb.append(arrayList);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 51;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iM = (UByte$$ExternalSyntheticBackport0.m(this.balance) * 31) + this.transferValueOptions.hashCode();
        int i4 = ColorUtils + 121;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 97 / 0;
        }
        return iM;
    }

    public final ArrayList<Action> getTransferValueOptions() {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.transferValueOptions;
        }
        throw null;
    }

    public final double getBalance() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        double d = this.balance;
        int i4 = i3 + 67;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 54 / 0;
        }
        return d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001a, code lost:
    
        if ((r9 instanceof br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model.TEFContext) != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001d, code lost:
    
        r9 = (br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model.TEFContext) r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0027, code lost:
    
        if (java.lang.Double.compare(r8.balance, r9.balance) == 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0029, code lost:
    
        r9 = br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model.TEFContext.IsEnabledMessage + 27;
        br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model.TEFContext.ColorUtils = r9 % 128;
        r9 = r9 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r8.transferValueOptions, r9.transferValueOptions) == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003e, code lost:
    
        r9 = br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model.TEFContext.ColorUtils + 51;
        br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model.TEFContext.IsEnabledMessage = r9 % 128;
        r9 = r9 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (r8 == r9) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
    
        if (r8 == r9) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r9) {
        /*
            r8 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model.TEFContext.ColorUtils
            r2 = 1
            int r1 = r1 + r2
            int r3 = r1 % 128
            br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model.TEFContext.IsEnabledMessage = r3
            int r1 = r1 % r0
            r3 = 0
            if (r1 == 0) goto L15
            r1 = 22
            int r1 = r1 / r3
            if (r8 != r9) goto L18
            goto L17
        L15:
            if (r8 != r9) goto L18
        L17:
            return r2
        L18:
            boolean r1 = r9 instanceof br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model.TEFContext
            if (r1 != 0) goto L1d
            return r3
        L1d:
            br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model.TEFContext r9 = (br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model.TEFContext) r9
            double r4 = r8.balance
            double r6 = r9.balance
            int r1 = java.lang.Double.compare(r4, r6)
            if (r1 == 0) goto L33
            int r9 = br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model.TEFContext.IsEnabledMessage
            int r9 = r9 + 27
            int r1 = r9 % 128
            br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model.TEFContext.ColorUtils = r1
            int r9 = r9 % r0
            return r3
        L33:
            java.util.ArrayList<com.xpinc.soma.buttons.model.Action> r1 = r8.transferValueOptions
            java.util.ArrayList<com.xpinc.soma.buttons.model.Action> r9 = r9.transferValueOptions
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r9)
            if (r9 == 0) goto L3e
            return r2
        L3e:
            int r9 = br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model.TEFContext.ColorUtils
            int r9 = r9 + 51
            int r1 = r9 % 128
            br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model.TEFContext.IsEnabledMessage = r1
            int r9 = r9 % r0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model.TEFContext.equals(java.lang.Object):boolean");
    }

    public final TEFContext copy(double balance, ArrayList<Action> transferValueOptions) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(transferValueOptions, "");
        TEFContext tEFContext = new TEFContext(balance, transferValueOptions);
        int i2 = IsEnabledMessage + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return tEFContext;
    }

    public final ArrayList<Action> component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 125;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        ArrayList<Action> arrayList = this.transferValueOptions;
        int i5 = i2 + 91;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return arrayList;
    }

    public final double component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        double d = this.balance;
        int i5 = i3 + 35;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TEFContext copy$default(TEFContext tEFContext, double d, ArrayList arrayList, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 27;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                d = tEFContext.balance;
                int i4 = 48 / 0;
            } else {
                d = tEFContext.balance;
            }
        }
        if ((i & 2) != 0) {
            int i5 = ColorUtils + 113;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                ArrayList<Action> arrayList2 = tEFContext.transferValueOptions;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            arrayList = tEFContext.transferValueOptions;
        }
        return tEFContext.copy(d, arrayList);
    }
}
