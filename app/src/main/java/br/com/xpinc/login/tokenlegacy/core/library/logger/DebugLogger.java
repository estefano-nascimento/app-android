package br.com.xpinc.login.tokenlegacy.core.library.logger;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ/\u0010\r\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u000e\u0010\f\u001a\n\u0018\u00010\nj\u0004\u0018\u0001`\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/core/library/logger/DebugLogger;", "Lbr/com/xpinc/login/tokenlegacy/core/library/logger/TokenLogger;", "<init>", "()V", "", "p0", "p1", "", "IsEnabledMessage", "(Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "p2", "IsEnabledMessageCompanion", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DebugLogger implements TokenLogger {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    @Override // br.com.xpinc.login.tokenlegacy.core.library.logger.TokenLogger
    public final void IsEnabledMessage(String p0, String p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        int i4 = IsEnabledMessage + 67;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.login.tokenlegacy.core.library.logger.TokenLogger
    public final void IsEnabledMessageCompanion(String p0, String p1, Exception p2) {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (p2 != null) {
            int i4 = FlutterError + 97;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }
    }
}
