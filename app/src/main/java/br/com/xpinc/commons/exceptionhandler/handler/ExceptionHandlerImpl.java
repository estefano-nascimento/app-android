package br.com.xpinc.commons.exceptionhandler.handler;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import java.lang.Thread;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/commons/exceptionhandler/handler/ExceptionHandlerImpl;", "Lbr/com/xpinc/commons/exceptionhandler/handler/ExceptionHandler;", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "", "FlutterError", "()V", "ColorUtils", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "ColorUtilsCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ExceptionHandlerImpl implements ExceptionHandler {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IReporter ColorUtilsCompanion;

    @Inject
    public ExceptionHandlerImpl(IReporter iReporter) {
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.ColorUtilsCompanion = iReporter;
    }

    @Override // br.com.xpinc.commons.exceptionhandler.handler.ExceptionHandler
    public final void FlutterError() {
        int i = 2 % 2;
        final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: br.com.xpinc.commons.exceptionhandler.handler.ExceptionHandlerImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // java.lang.Thread.UncaughtExceptionHandler
            public final void uncaughtException(Thread thread, Throwable th) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 65;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    ExceptionHandlerImpl.FlutterError(this.ColorUtils, defaultUncaughtExceptionHandler, thread, th);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                ExceptionHandlerImpl.FlutterError(this.ColorUtils, defaultUncaughtExceptionHandler, thread, th);
                int i4 = IsEnabledMessage + 85;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        });
        int i2 = IsEnabledMessageCompanion + 11;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void ColorUtilsCompanion(br.com.xpinc.commons.exceptionhandler.handler.ExceptionHandlerImpl r6, java.lang.Thread.UncaughtExceptionHandler r7, java.lang.Thread r8, java.lang.Throwable r9) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
            java.lang.Throwable r1 = r9.getCause()
            r2 = 0
            if (r1 == 0) goto L14
            java.lang.Throwable r1 = r1.getCause()
            goto L15
        L14:
            r1 = r2
        L15:
            r3 = 0
            if (r1 == 0) goto L48
            java.lang.Throwable r1 = r9.getCause()
            if (r1 == 0) goto L23
            java.lang.Throwable r1 = r1.getCause()
            goto L24
        L23:
            r1 = r2
        L24:
            boolean r1 = r1 instanceof java.util.concurrent.TimeoutException
            if (r1 == 0) goto L48
            java.lang.Throwable r1 = r9.getCause()
            if (r1 == 0) goto L46
            int r4 = br.com.xpinc.commons.exceptionhandler.handler.ExceptionHandlerImpl.IsEnabledMessageCompanion
            int r4 = r4 + 21
            int r5 = r4 % 128
            br.com.xpinc.commons.exceptionhandler.handler.ExceptionHandlerImpl.FlutterError = r5
            int r4 = r4 % r0
            if (r4 == 0) goto L41
            java.lang.Throwable r1 = r1.getCause()
            r4 = 72
            int r4 = r4 / r3
            goto L65
        L41:
            java.lang.Throwable r1 = r1.getCause()
            goto L65
        L46:
            r1 = r2
            goto L65
        L48:
            java.lang.Throwable r1 = r9.getCause()
            if (r1 == 0) goto L64
            java.lang.Throwable r1 = r9.getCause()
            boolean r1 = r1 instanceof java.util.concurrent.TimeoutException
            if (r1 == 0) goto L64
            int r1 = br.com.xpinc.commons.exceptionhandler.handler.ExceptionHandlerImpl.FlutterError
            int r1 = r1 + 27
            int r4 = r1 % 128
            br.com.xpinc.commons.exceptionhandler.handler.ExceptionHandlerImpl.IsEnabledMessageCompanion = r4
            int r1 = r1 % r0
            java.lang.Throwable r1 = r9.getCause()
            goto L65
        L64:
            r1 = r9
        L65:
            boolean r4 = r1 instanceof java.util.concurrent.TimeoutException
            java.lang.String r5 = "System.exit returned normally, while it was supposed to halt JVM."
            if (r4 == 0) goto L92
            java.util.concurrent.TimeoutException r1 = (java.util.concurrent.TimeoutException) r1
            java.lang.String r1 = r1.getMessage()
            if (r1 == 0) goto L92
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            java.lang.String r4 = "android.security.keystore.AndroidKeyStoreUnauthenticatedAESCipherSpi"
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            boolean r1 = kotlin.text.StringsKt.contains$default(r1, r4, r3, r0, r2)
            r4 = 1
            if (r1 == r4) goto L81
            goto L92
        L81:
            br.com.xpinc.mobile.commons.reporter.IReporter r6 = r6.ColorUtilsCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)
            r6.FlutterError(r9)
            java.lang.System.exit(r3)
            java.lang.RuntimeException r6 = new java.lang.RuntimeException
            r6.<init>(r5)
            throw r6
        L92:
            if (r7 == 0) goto Lb0
            int r6 = br.com.xpinc.commons.exceptionhandler.handler.ExceptionHandlerImpl.FlutterError
            int r6 = r6 + 89
            int r1 = r6 % 128
            br.com.xpinc.commons.exceptionhandler.handler.ExceptionHandlerImpl.IsEnabledMessageCompanion = r1
            int r6 = r6 % r0
            r7.uncaughtException(r8, r9)
            int r6 = br.com.xpinc.commons.exceptionhandler.handler.ExceptionHandlerImpl.IsEnabledMessageCompanion
            int r6 = r6 + 49
            int r7 = r6 % 128
            br.com.xpinc.commons.exceptionhandler.handler.ExceptionHandlerImpl.FlutterError = r7
            int r6 = r6 % r0
            if (r6 != 0) goto Lac
            return
        Lac:
            r2.hashCode()
            throw r2
        Lb0:
            java.lang.System.exit(r3)
            java.lang.RuntimeException r6 = new java.lang.RuntimeException
            r6.<init>(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.exceptionhandler.handler.ExceptionHandlerImpl.ColorUtilsCompanion(br.com.xpinc.commons.exceptionhandler.handler.ExceptionHandlerImpl, java.lang.Thread$UncaughtExceptionHandler, java.lang.Thread, java.lang.Throwable):void");
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/commons/exceptionhandler/handler/ExceptionHandlerImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = IsEnabledMessage + 111;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void FlutterError(ExceptionHandlerImpl exceptionHandlerImpl, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, Thread thread, Throwable th) {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(exceptionHandlerImpl, uncaughtExceptionHandler, thread, th);
        if (i3 == 0) {
            throw null;
        }
        int i4 = FlutterError + 63;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 40 / 0;
        }
    }
}
