package com.pichillilorenzo.flutter_inappwebview_android.print_job;

import com.pichillilorenzo.flutter_inappwebview_android.types.ChannelDelegateImpl;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: loaded from: classes5.dex */
public class PrintJobChannelDelegate extends ChannelDelegateImpl {
    private PrintJobController printJobController;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    @Override // com.pichillilorenzo.flutter_inappwebview_android.types.ChannelDelegateImpl, io.flutter.plugin.common.MethodChannel.MethodCallHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMethodCall(io.flutter.plugin.common.MethodCall r5, io.flutter.plugin.common.MethodChannel.Result r6) {
        /*
            r4 = this;
            java.lang.String r5 = r5.method
            r5.hashCode()
            r5.hashCode()
            int r0 = r5.hashCode()
            r1 = 3
            r2 = 2
            r3 = 1
            switch(r0) {
                case -1367724422: goto L31;
                case -75444956: goto L27;
                case 1097506319: goto L1d;
                case 1671767583: goto L13;
                default: goto L12;
            }
        L12:
            goto L3b
        L13:
            java.lang.String r0 = "dispose"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L3b
            r5 = r1
            goto L3c
        L1d:
            java.lang.String r0 = "restart"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L3b
            r5 = r2
            goto L3c
        L27:
            java.lang.String r0 = "getInfo"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L3b
            r5 = r3
            goto L3c
        L31:
            java.lang.String r0 = "cancel"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L3b
            r5 = 0
            goto L3c
        L3b:
            r5 = -1
        L3c:
            if (r5 == 0) goto L6b
            if (r5 == r3) goto L58
            if (r5 == r2) goto L50
            if (r5 == r1) goto L48
            r6.notImplemented()
            return
        L48:
            com.pichillilorenzo.flutter_inappwebview_android.print_job.PrintJobController r5 = r4.printJobController
            if (r5 == 0) goto L75
            r5.dispose()
            goto L72
        L50:
            com.pichillilorenzo.flutter_inappwebview_android.print_job.PrintJobController r5 = r4.printJobController
            if (r5 == 0) goto L75
            r5.restart()
            goto L72
        L58:
            com.pichillilorenzo.flutter_inappwebview_android.print_job.PrintJobController r5 = r4.printJobController
            r0 = 0
            if (r5 == 0) goto L67
            com.pichillilorenzo.flutter_inappwebview_android.types.PrintJobInfoExt r5 = r5.getInfo()
            if (r5 == 0) goto L67
            java.util.Map r0 = r5.toMap()
        L67:
            r6.success(r0)
            return
        L6b:
            com.pichillilorenzo.flutter_inappwebview_android.print_job.PrintJobController r5 = r4.printJobController
            if (r5 == 0) goto L75
            r5.cancel()
        L72:
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            goto L77
        L75:
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
        L77:
            r6.success(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pichillilorenzo.flutter_inappwebview_android.print_job.PrintJobChannelDelegate.onMethodCall(io.flutter.plugin.common.MethodCall, io.flutter.plugin.common.MethodChannel$Result):void");
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.types.ChannelDelegateImpl, com.pichillilorenzo.flutter_inappwebview_android.types.Disposable
    public void dispose() {
        super.dispose();
        this.printJobController = null;
    }

    public PrintJobChannelDelegate(PrintJobController printJobController, MethodChannel methodChannel) {
        super(methodChannel);
        this.printJobController = printJobController;
    }
}
