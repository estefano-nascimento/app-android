package br.com.xpinc.credit.rotativeloan.presentation.contracts.details;

import androidx.view.Observer;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class RotativeLoanContractsDetailsActivity$sam$androidx_lifecycle_Observer$0 implements Observer, FunctionAdapter {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final /* synthetic */ Function1 FlutterError;

    @Override // androidx.view.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError.invoke(obj);
        if (i3 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = getFunctionDelegate().hashCode();
        int i4 = IsEnabledMessageCompanion + 1;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Function1 function1 = this.FlutterError;
        if (i3 == 0) {
            return function1;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsActivity$sam$androidx_lifecycle_Observer$0.IsEnabledMessage
            int r2 = r1 + 79
            int r3 = r2 % 128
            br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsActivity$sam$androidx_lifecycle_Observer$0.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            r3 = 0
            r4 = 1
            if (r2 != 0) goto L17
            boolean r2 = r6 instanceof androidx.view.Observer
            if (r2 == 0) goto L15
            goto L1b
        L15:
            r3 = r4
            goto L4f
        L17:
            boolean r2 = r6 instanceof androidx.view.Observer
            if (r2 == 0) goto L4f
        L1b:
            boolean r2 = r6 instanceof kotlin.jvm.internal.FunctionAdapter
            r2 = r2 ^ r4
            if (r2 == r4) goto L4f
            int r1 = r1 + r4
            int r2 = r1 % 128
            br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsActivity$sam$androidx_lifecycle_Observer$0.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L3a
            r1 = r5
            kotlin.jvm.internal.FunctionAdapter r1 = (kotlin.jvm.internal.FunctionAdapter) r1
            kotlin.Function r1 = r1.getFunctionDelegate()
            kotlin.jvm.internal.FunctionAdapter r6 = (kotlin.jvm.internal.FunctionAdapter) r6
            kotlin.Function r6 = r6.getFunctionDelegate()
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            goto L4f
        L3a:
            r0 = r5
            kotlin.jvm.internal.FunctionAdapter r0 = (kotlin.jvm.internal.FunctionAdapter) r0
            kotlin.Function r0 = r0.getFunctionDelegate()
            kotlin.jvm.internal.FunctionAdapter r6 = (kotlin.jvm.internal.FunctionAdapter) r6
            kotlin.Function r6 = r6.getFunctionDelegate()
            kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            r6 = 0
            r6.hashCode()
            throw r6
        L4f:
            int r6 = br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsActivity$sam$androidx_lifecycle_Observer$0.IsEnabledMessage
            int r6 = r6 + 17
            int r1 = r6 % 128
            br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsActivity$sam$androidx_lifecycle_Observer$0.IsEnabledMessageCompanion = r1
            int r6 = r6 % r0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.contracts.details.RotativeLoanContractsDetailsActivity$sam$androidx_lifecycle_Observer$0.equals(java.lang.Object):boolean");
    }

    RotativeLoanContractsDetailsActivity$sam$androidx_lifecycle_Observer$0(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.FlutterError = function1;
    }
}
