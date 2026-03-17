package br.com.xpinc.plugin.xpcipher;

import io.flutter.plugin.common.MethodCall;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/plugin/xpcipher/XPCipherValidator;", "", "Lio/flutter/plugin/common/MethodCall;", "p0", "", "IsEnabledMessage", "(Lio/flutter/plugin/common/MethodCall;)Z", "Companion"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface XPCipherValidator {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.FlutterError;

    boolean IsEnabledMessage(MethodCall p0);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/plugin/xpcipher/XPCipherValidator$Companion;", "", "<init>", "()V"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        static final /* synthetic */ Companion FlutterError = new Companion();
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        static {
            int i = IsEnabledMessage + 63;
            ColorUtilsCompanion = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }
}
