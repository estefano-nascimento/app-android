package br.com.xpinc.mobile.commons.rasp.presentation;

import androidx.view.Observer;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class RaspBlockActivity$sam$androidx_lifecycle_Observer$0 implements Observer, FunctionAdapter {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final /* synthetic */ Function1 FlutterError;

    @Override // androidx.view.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 125;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = getFunctionDelegate().hashCode();
        int i4 = IsEnabledMessage + 65;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            Function1 function1 = this.FlutterError;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Function1 function12 = this.FlutterError;
        int i4 = i3 + 11;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 60 / 0;
        }
        return function12;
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
            int r1 = br.com.xpinc.mobile.commons.rasp.presentation.RaspBlockActivity$sam$androidx_lifecycle_Observer$0.IsEnabledMessageCompanion
            int r2 = r1 + 23
            int r3 = r2 % 128
            br.com.xpinc.mobile.commons.rasp.presentation.RaspBlockActivity$sam$androidx_lifecycle_Observer$0.IsEnabledMessage = r3
            int r2 = r2 % r0
            r3 = 0
            if (r2 != 0) goto L16
            boolean r2 = r5 instanceof androidx.view.Observer
            if (r2 == 0) goto L14
            goto L1a
        L14:
            r3 = 1
            goto L58
        L16:
            boolean r2 = r5 instanceof androidx.view.Observer
            if (r2 == 0) goto L58
        L1a:
            boolean r2 = r5 instanceof kotlin.jvm.internal.FunctionAdapter
            if (r2 == 0) goto L58
            int r1 = r1 + 31
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.rasp.presentation.RaspBlockActivity$sam$androidx_lifecycle_Observer$0.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L3d
            r1 = r4
            kotlin.jvm.internal.FunctionAdapter r1 = (kotlin.jvm.internal.FunctionAdapter) r1
            kotlin.Function r1 = r1.getFunctionDelegate()
            kotlin.jvm.internal.FunctionAdapter r5 = (kotlin.jvm.internal.FunctionAdapter) r5
            kotlin.Function r5 = r5.getFunctionDelegate()
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            r1 = 8
            int r1 = r1 / r3
        L3b:
            r3 = r5
            goto L4f
        L3d:
            r1 = r4
            kotlin.jvm.internal.FunctionAdapter r1 = (kotlin.jvm.internal.FunctionAdapter) r1
            kotlin.Function r1 = r1.getFunctionDelegate()
            kotlin.jvm.internal.FunctionAdapter r5 = (kotlin.jvm.internal.FunctionAdapter) r5
            kotlin.Function r5 = r5.getFunctionDelegate()
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            goto L3b
        L4f:
            int r5 = br.com.xpinc.mobile.commons.rasp.presentation.RaspBlockActivity$sam$androidx_lifecycle_Observer$0.IsEnabledMessage
            int r5 = r5 + 85
            int r1 = r5 % 128
            br.com.xpinc.mobile.commons.rasp.presentation.RaspBlockActivity$sam$androidx_lifecycle_Observer$0.IsEnabledMessageCompanion = r1
            int r5 = r5 % r0
        L58:
            int r5 = br.com.xpinc.mobile.commons.rasp.presentation.RaspBlockActivity$sam$androidx_lifecycle_Observer$0.IsEnabledMessageCompanion
            int r5 = r5 + 19
            int r1 = r5 % 128
            br.com.xpinc.mobile.commons.rasp.presentation.RaspBlockActivity$sam$androidx_lifecycle_Observer$0.IsEnabledMessage = r1
            int r5 = r5 % r0
            if (r5 == 0) goto L64
            return r3
        L64:
            r5 = 0
            r5.hashCode()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.rasp.presentation.RaspBlockActivity$sam$androidx_lifecycle_Observer$0.equals(java.lang.Object):boolean");
    }

    RaspBlockActivity$sam$androidx_lifecycle_Observer$0(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.FlutterError = function1;
    }
}
