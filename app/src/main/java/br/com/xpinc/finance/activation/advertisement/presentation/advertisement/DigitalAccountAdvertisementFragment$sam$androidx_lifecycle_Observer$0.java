package br.com.xpinc.finance.activation.advertisement.presentation.advertisement;

import androidx.view.Observer;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountAdvertisementFragment$sam$androidx_lifecycle_Observer$0 implements Observer, FunctionAdapter {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final /* synthetic */ Function1 IsEnabledMessage;

    @Override // androidx.view.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage.invoke(obj);
        if (i3 != 0) {
            int i4 = 58 / 0;
        }
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            iHashCode = getFunctionDelegate().hashCode();
            int i3 = 47 / 0;
        } else {
            iHashCode = getFunctionDelegate().hashCode();
        }
        int i4 = FlutterError + 119;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 113;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            Function1 function1 = this.IsEnabledMessage;
            throw null;
        }
        Function1 function12 = this.IsEnabledMessage;
        int i4 = i2 + 21;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return function12;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            boolean r1 = r5 instanceof androidx.view.Observer
            r2 = 0
            if (r1 == 0) goto L35
            int r1 = br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementFragment$sam$androidx_lifecycle_Observer$0.FlutterError
            int r1 = r1 + 115
            int r3 = r1 % 128
            br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementFragment$sam$androidx_lifecycle_Observer$0.IsEnabledMessageCompanion = r3
            int r1 = r1 % r0
            boolean r1 = r5 instanceof kotlin.jvm.internal.FunctionAdapter
            if (r1 == 0) goto L35
            r1 = r4
            kotlin.jvm.internal.FunctionAdapter r1 = (kotlin.jvm.internal.FunctionAdapter) r1
            kotlin.Function r1 = r1.getFunctionDelegate()
            kotlin.jvm.internal.FunctionAdapter r5 = (kotlin.jvm.internal.FunctionAdapter) r5
            kotlin.Function r5 = r5.getFunctionDelegate()
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            int r1 = br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementFragment$sam$androidx_lifecycle_Observer$0.FlutterError
            int r1 = r1 + 119
            int r3 = r1 % 128
            br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementFragment$sam$androidx_lifecycle_Observer$0.IsEnabledMessageCompanion = r3
            int r1 = r1 % r0
            if (r1 == 0) goto L36
            r1 = 3
            int r1 = r1 / 4
            goto L36
        L35:
            r5 = r2
        L36:
            int r1 = br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementFragment$sam$androidx_lifecycle_Observer$0.IsEnabledMessageCompanion
            int r1 = r1 + 89
            int r3 = r1 % 128
            br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementFragment$sam$androidx_lifecycle_Observer$0.FlutterError = r3
            int r1 = r1 % r0
            if (r1 != 0) goto L44
            r0 = 74
            int r0 = r0 / r2
        L44:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.activation.advertisement.presentation.advertisement.DigitalAccountAdvertisementFragment$sam$androidx_lifecycle_Observer$0.equals(java.lang.Object):boolean");
    }

    DigitalAccountAdvertisementFragment$sam$androidx_lifecycle_Observer$0(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.IsEnabledMessage = function1;
    }
}
