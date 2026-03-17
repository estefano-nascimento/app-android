package br.com.xpinc.pdfviewer.presentation;

import androidx.view.Observer;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class PdfViewerV2Activity$sam$androidx_lifecycle_Observer$0 implements Observer, FunctionAdapter {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final /* synthetic */ Function1 IsEnabledMessage;

    @Override // androidx.view.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage.invoke(obj);
        int i4 = ColorUtils + 37;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = getFunctionDelegate().hashCode();
        int i4 = FlutterError + 69;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 113;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Function1 function1 = this.IsEnabledMessage;
        int i5 = i2 + 93;
        FlutterError = i5 % 128;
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
            goto L39
        Lc:
            int r1 = br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity$sam$androidx_lifecycle_Observer$0.FlutterError
            int r1 = r1 + 37
            int r4 = r1 % 128
            br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity$sam$androidx_lifecycle_Observer$0.ColorUtils = r4
            int r1 = r1 % r0
            if (r1 != 0) goto L1c
            boolean r1 = r6 instanceof kotlin.jvm.internal.FunctionAdapter
            if (r1 == 0) goto L39
            goto L21
        L1c:
            boolean r1 = r6 instanceof kotlin.jvm.internal.FunctionAdapter
            if (r1 == r2) goto L21
            goto La
        L21:
            int r4 = r4 + 105
            int r1 = r4 % 128
            br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity$sam$androidx_lifecycle_Observer$0.FlutterError = r1
            int r4 = r4 % r0
            r1 = r5
            kotlin.jvm.internal.FunctionAdapter r1 = (kotlin.jvm.internal.FunctionAdapter) r1
            kotlin.Function r1 = r1.getFunctionDelegate()
            kotlin.jvm.internal.FunctionAdapter r6 = (kotlin.jvm.internal.FunctionAdapter) r6
            kotlin.Function r6 = r6.getFunctionDelegate()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
        L39:
            int r6 = br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity$sam$androidx_lifecycle_Observer$0.FlutterError
            int r6 = r6 + 75
            int r1 = r6 % 128
            br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity$sam$androidx_lifecycle_Observer$0.ColorUtils = r1
            int r6 = r6 % r0
            if (r6 == 0) goto L45
            return r2
        L45:
            r6 = 0
            r6.hashCode()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity$sam$androidx_lifecycle_Observer$0.equals(java.lang.Object):boolean");
    }

    PdfViewerV2Activity$sam$androidx_lifecycle_Observer$0(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.IsEnabledMessage = function1;
    }
}
