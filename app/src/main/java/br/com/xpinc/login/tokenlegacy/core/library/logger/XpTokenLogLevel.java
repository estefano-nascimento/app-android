package br.com.xpinc.login.tokenlegacy.core.library.logger;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0011\u0012B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u000e\u0010\t\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\b2\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H&¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0001\u0002\u0013\u0014"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/core/library/logger/XpTokenLogLevel;", "", "<init>", "()V", "", "p0", "p1", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "p2", "Lbr/com/xpinc/login/tokenlegacy/core/library/logger/TokenLogger;", "p3", "", "ColorUtilsCompanion", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;Lbr/com/xpinc/login/tokenlegacy/core/library/logger/TokenLogger;)V", "IsEnabledMessage", "()Ljava/lang/String;", "Debug", "Error", "Lbr/com/xpinc/login/tokenlegacy/core/library/logger/XpTokenLogLevel$Debug;", "Lbr/com/xpinc/login/tokenlegacy/core/library/logger/XpTokenLogLevel$Error;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class XpTokenLogLevel {
    public abstract void ColorUtilsCompanion(String p0, String p1, Exception p2, TokenLogger p3);

    public abstract String IsEnabledMessage();

    private XpTokenLogLevel() {
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u000e\u0010\t\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/core/library/logger/XpTokenLogLevel$Debug;", "Lbr/com/xpinc/login/tokenlegacy/core/library/logger/XpTokenLogLevel;", "<init>", "()V", "", "p0", "p1", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "p2", "Lbr/com/xpinc/login/tokenlegacy/core/library/logger/TokenLogger;", "p3", "", "ColorUtilsCompanion", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;Lbr/com/xpinc/login/tokenlegacy/core/library/logger/TokenLogger;)V", "IsEnabledMessage", "()Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Debug extends XpTokenLogLevel {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError = 1;
        public static final Debug INSTANCE = new Debug();
        private static int IsEnabledMessage;
        private static int IsEnabledMessageCompanion;

        private Debug() {
            super(null);
        }

        @Override // br.com.xpinc.login.tokenlegacy.core.library.logger.XpTokenLogLevel
        public final void ColorUtilsCompanion(String p0, String p1, Exception p2, TokenLogger p3) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 47;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                Intrinsics.checkNotNullParameter(p3, "");
                p3.IsEnabledMessage(p0, p1);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p3, "");
            p3.IsEnabledMessage(p0, p1);
            int i3 = ColorUtilsCompanion + 117;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
        }

        @Override // br.com.xpinc.login.tokenlegacy.core.library.logger.XpTokenLogLevel
        public final String IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 77;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 33;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 60 / 0;
            }
            return "Debug";
        }

        static {
            int i = IsEnabledMessageCompanion + 29;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u000e\u0010\t\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/core/library/logger/XpTokenLogLevel$Error;", "Lbr/com/xpinc/login/tokenlegacy/core/library/logger/XpTokenLogLevel;", "<init>", "()V", "", "p0", "p1", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "p2", "Lbr/com/xpinc/login/tokenlegacy/core/library/logger/TokenLogger;", "p3", "", "ColorUtilsCompanion", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;Lbr/com/xpinc/login/tokenlegacy/core/library/logger/TokenLogger;)V", "IsEnabledMessage", "()Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Error extends XpTokenLogLevel {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        public static final Error INSTANCE = new Error();
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Error() {
            super(null);
        }

        @Override // br.com.xpinc.login.tokenlegacy.core.library.logger.XpTokenLogLevel
        public final void ColorUtilsCompanion(String p0, String p1, Exception p2, TokenLogger p3) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 45;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                Intrinsics.checkNotNullParameter(p3, "");
                p3.IsEnabledMessageCompanion(p0, p1, p2);
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p3, "");
            p3.IsEnabledMessageCompanion(p0, p1, p2);
            int i3 = ColorUtils + 7;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }

        @Override // br.com.xpinc.login.tokenlegacy.core.library.logger.XpTokenLogLevel
        public final String IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 57;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            int i4 = i2 + 89;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return "Error";
            }
            throw null;
        }

        static {
            int i = IsEnabledMessage + 43;
            ColorUtilsCompanion = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public /* synthetic */ XpTokenLogLevel(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
