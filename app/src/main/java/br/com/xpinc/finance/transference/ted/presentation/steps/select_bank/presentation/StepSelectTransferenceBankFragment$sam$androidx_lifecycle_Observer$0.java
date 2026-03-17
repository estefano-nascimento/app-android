package br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation;

import androidx.view.Observer;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StepSelectTransferenceBankFragment$sam$androidx_lifecycle_Observer$0 implements Observer, FunctionAdapter {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final /* synthetic */ Function1 ColorUtilsCompanion;

    @Override // androidx.view.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        ColorUtils = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            this.ColorUtilsCompanion.invoke(obj);
            obj2.hashCode();
            throw null;
        }
        this.ColorUtilsCompanion.invoke(obj);
        int i3 = IsEnabledMessageCompanion + 37;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj2.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Function<?> functionDelegate = getFunctionDelegate();
        if (i3 == 0) {
            return functionDelegate.hashCode();
        }
        int i4 = 93 / 0;
        return functionDelegate.hashCode();
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Function1 function1 = this.ColorUtilsCompanion;
        if (i3 == 0) {
            int i4 = 99 / 0;
        }
        return function1;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.StepSelectTransferenceBankFragment$sam$androidx_lifecycle_Observer$0.ColorUtils
            int r1 = r1 + 35
            int r2 = r1 % 128
            br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.StepSelectTransferenceBankFragment$sam$androidx_lifecycle_Observer$0.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r3 = 0
            if (r1 == 0) goto L16
            boolean r1 = r5 instanceof androidx.view.Observer
            if (r1 == 0) goto L14
            goto L1a
        L14:
            r3 = 1
            goto L4b
        L16:
            boolean r1 = r5 instanceof androidx.view.Observer
            if (r1 == 0) goto L4b
        L1a:
            boolean r1 = r5 instanceof kotlin.jvm.internal.FunctionAdapter
            if (r1 == 0) goto L4b
            int r2 = r2 + 5
            int r1 = r2 % 128
            br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.StepSelectTransferenceBankFragment$sam$androidx_lifecycle_Observer$0.ColorUtils = r1
            int r2 = r2 % r0
            if (r2 == 0) goto L39
            r1 = r4
            kotlin.jvm.internal.FunctionAdapter r1 = (kotlin.jvm.internal.FunctionAdapter) r1
            kotlin.Function r1 = r1.getFunctionDelegate()
            kotlin.jvm.internal.FunctionAdapter r5 = (kotlin.jvm.internal.FunctionAdapter) r5
            kotlin.Function r5 = r5.getFunctionDelegate()
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            goto L4b
        L39:
            r0 = r4
            kotlin.jvm.internal.FunctionAdapter r0 = (kotlin.jvm.internal.FunctionAdapter) r0
            kotlin.Function r0 = r0.getFunctionDelegate()
            kotlin.jvm.internal.FunctionAdapter r5 = (kotlin.jvm.internal.FunctionAdapter) r5
            kotlin.Function r5 = r5.getFunctionDelegate()
            kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            r5 = 0
            throw r5
        L4b:
            int r5 = br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.StepSelectTransferenceBankFragment$sam$androidx_lifecycle_Observer$0.ColorUtils
            int r5 = r5 + 85
            int r1 = r5 % 128
            br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.StepSelectTransferenceBankFragment$sam$androidx_lifecycle_Observer$0.IsEnabledMessageCompanion = r1
            int r5 = r5 % r0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.StepSelectTransferenceBankFragment$sam$androidx_lifecycle_Observer$0.equals(java.lang.Object):boolean");
    }

    StepSelectTransferenceBankFragment$sam$androidx_lifecycle_Observer$0(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.ColorUtilsCompanion = function1;
    }
}
