package br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason;

import androidx.view.Observer;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class RotativeLoanDeactivationReasonActivity$sam$androidx_lifecycle_Observer$0 implements Observer, FunctionAdapter {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final /* synthetic */ Function1 IsEnabledMessage;

    @Override // androidx.view.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessage.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        this.IsEnabledMessage.invoke(obj);
        int i3 = FlutterError + 69;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Function<?> functionDelegate = getFunctionDelegate();
        if (i3 != 0) {
            return functionDelegate.hashCode();
        }
        functionDelegate.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Function1 function1 = this.IsEnabledMessage;
        int i5 = i3 + 113;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return function1;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonActivity$sam$androidx_lifecycle_Observer$0.FlutterError
            int r1 = r1 + 49
            int r2 = r1 % 128
            br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonActivity$sam$androidx_lifecycle_Observer$0.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L16
            boolean r1 = r4 instanceof androidx.view.Observer
            if (r1 == 0) goto L14
            goto L1a
        L14:
            r2 = 1
            goto L2f
        L16:
            boolean r1 = r4 instanceof androidx.view.Observer
            if (r1 == 0) goto L2f
        L1a:
            boolean r1 = r4 instanceof kotlin.jvm.internal.FunctionAdapter
            if (r1 == 0) goto L2f
            r1 = r3
            kotlin.jvm.internal.FunctionAdapter r1 = (kotlin.jvm.internal.FunctionAdapter) r1
            kotlin.Function r1 = r1.getFunctionDelegate()
            kotlin.jvm.internal.FunctionAdapter r4 = (kotlin.jvm.internal.FunctionAdapter) r4
            kotlin.Function r4 = r4.getFunctionDelegate()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
        L2f:
            int r4 = br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonActivity$sam$androidx_lifecycle_Observer$0.IsEnabledMessageCompanion
            int r4 = r4 + 89
            int r1 = r4 % 128
            br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonActivity$sam$androidx_lifecycle_Observer$0.FlutterError = r1
            int r4 = r4 % r0
            if (r4 == 0) goto L3b
            return r2
        L3b:
            r4 = 0
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.deactivation.reason.RotativeLoanDeactivationReasonActivity$sam$androidx_lifecycle_Observer$0.equals(java.lang.Object):boolean");
    }

    RotativeLoanDeactivationReasonActivity$sam$androidx_lifecycle_Observer$0(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.IsEnabledMessage = function1;
    }
}
