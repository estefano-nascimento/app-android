package br.com.xpinc.finance.loading.presentation;

import androidx.view.Observer;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class LoadingHomeFragment$sam$androidx_lifecycle_Observer$0 implements Observer, FunctionAdapter {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final /* synthetic */ Function1 FlutterError;

    @Override // androidx.view.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError.invoke(obj);
        int i4 = IsEnabledMessage + 59;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            getFunctionDelegate().hashCode();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int iHashCode = getFunctionDelegate().hashCode();
        int i3 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Function1 function1 = this.FlutterError;
        int i5 = i3 + 15;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return function1;
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x000a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            boolean r1 = r6 instanceof androidx.view.Observer
            r2 = 1
            r1 = r1 ^ r2
            r3 = 0
            if (r1 == 0) goto Lc
        La:
            r2 = r3
            goto L33
        Lc:
            int r1 = br.com.xpinc.finance.loading.presentation.LoadingHomeFragment$sam$androidx_lifecycle_Observer$0.IsEnabledMessage
            int r1 = r1 + 55
            int r4 = r1 % 128
            br.com.xpinc.finance.loading.presentation.LoadingHomeFragment$sam$androidx_lifecycle_Observer$0.IsEnabledMessageCompanion = r4
            int r1 = r1 % r0
            if (r1 != 0) goto L1d
            boolean r1 = r6 instanceof kotlin.jvm.internal.FunctionAdapter
            r1 = r1 ^ r2
            if (r1 == r2) goto L33
            goto L22
        L1d:
            boolean r1 = r6 instanceof kotlin.jvm.internal.FunctionAdapter
            if (r1 == r2) goto L22
            goto La
        L22:
            r1 = r5
            kotlin.jvm.internal.FunctionAdapter r1 = (kotlin.jvm.internal.FunctionAdapter) r1
            kotlin.Function r1 = r1.getFunctionDelegate()
            kotlin.jvm.internal.FunctionAdapter r6 = (kotlin.jvm.internal.FunctionAdapter) r6
            kotlin.Function r6 = r6.getFunctionDelegate()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
        L33:
            int r6 = br.com.xpinc.finance.loading.presentation.LoadingHomeFragment$sam$androidx_lifecycle_Observer$0.IsEnabledMessage
            int r6 = r6 + 35
            int r1 = r6 % 128
            br.com.xpinc.finance.loading.presentation.LoadingHomeFragment$sam$androidx_lifecycle_Observer$0.IsEnabledMessageCompanion = r1
            int r6 = r6 % r0
            if (r6 != 0) goto L3f
            int r0 = r0 / r3
        L3f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.loading.presentation.LoadingHomeFragment$sam$androidx_lifecycle_Observer$0.equals(java.lang.Object):boolean");
    }

    LoadingHomeFragment$sam$androidx_lifecycle_Observer$0(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.FlutterError = function1;
    }
}
