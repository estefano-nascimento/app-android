package br.com.xpinc.stock.services.feedback.presentation.view;

import androidx.view.Observer;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class ServicesFeedbackActivity$sam$androidx_lifecycle_Observer$0 implements Observer, FunctionAdapter {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final /* synthetic */ Function1 IsEnabledMessageCompanion;

    @Override // androidx.view.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion.invoke(obj);
        if (i3 != 0) {
            throw null;
        }
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            getFunctionDelegate().hashCode();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int iHashCode = getFunctionDelegate().hashCode();
        int i3 = ColorUtilsCompanion + 67;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 66 / 0;
        }
        return iHashCode;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 13;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Function1 function1 = this.IsEnabledMessageCompanion;
        int i5 = i2 + 1;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return function1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
    
        if (r0 != false) goto L10;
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
            int r1 = br.com.xpinc.stock.services.feedback.presentation.view.ServicesFeedbackActivity$sam$androidx_lifecycle_Observer$0.ColorUtilsCompanion
            int r2 = r1 + 97
            int r3 = r2 % 128
            br.com.xpinc.stock.services.feedback.presentation.view.ServicesFeedbackActivity$sam$androidx_lifecycle_Observer$0.ColorUtils = r3
            int r2 = r2 % r0
            boolean r2 = r6 instanceof androidx.view.Observer
            r3 = 1
            r2 = r2 ^ r3
            r4 = 0
            if (r2 == r3) goto L36
            int r1 = r1 + 121
            int r2 = r1 % 128
            br.com.xpinc.stock.services.feedback.presentation.view.ServicesFeedbackActivity$sam$androidx_lifecycle_Observer$0.ColorUtils = r2
            int r1 = r1 % r0
            boolean r0 = r6 instanceof kotlin.jvm.internal.FunctionAdapter
            if (r1 != 0) goto L22
            r0 = r0 ^ r3
            if (r0 == 0) goto L24
            goto L37
        L22:
            if (r0 == 0) goto L36
        L24:
            r0 = r5
            kotlin.jvm.internal.FunctionAdapter r0 = (kotlin.jvm.internal.FunctionAdapter) r0
            kotlin.Function r0 = r0.getFunctionDelegate()
            kotlin.jvm.internal.FunctionAdapter r6 = (kotlin.jvm.internal.FunctionAdapter) r6
            kotlin.Function r6 = r6.getFunctionDelegate()
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            goto L37
        L36:
            r3 = r4
        L37:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.feedback.presentation.view.ServicesFeedbackActivity$sam$androidx_lifecycle_Observer$0.equals(java.lang.Object):boolean");
    }

    ServicesFeedbackActivity$sam$androidx_lifecycle_Observer$0(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.IsEnabledMessageCompanion = function1;
    }
}
