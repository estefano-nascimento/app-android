package br.com.xpinc.mobile.transactionauth.network.core;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013"}, d2 = {"Lbr/com/xpinc/mobile/transactionauth/network/core/XpIncException;", "", "<init>", "()V", "HttpResponseError", "Unknown", "NetworkUnavailable", "AttemptException", "Forbidden", "NotAuthorized", "NotFound", "BadRequest", "Lbr/com/xpinc/mobile/transactionauth/network/core/XpIncException$AttemptException;", "Lbr/com/xpinc/mobile/transactionauth/network/core/XpIncException$BadRequest;", "Lbr/com/xpinc/mobile/transactionauth/network/core/XpIncException$Forbidden;", "Lbr/com/xpinc/mobile/transactionauth/network/core/XpIncException$HttpResponseError;", "Lbr/com/xpinc/mobile/transactionauth/network/core/XpIncException$NetworkUnavailable;", "Lbr/com/xpinc/mobile/transactionauth/network/core/XpIncException$NotAuthorized;", "Lbr/com/xpinc/mobile/transactionauth/network/core/XpIncException$NotFound;", "Lbr/com/xpinc/mobile/transactionauth/network/core/XpIncException$Unknown;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class XpIncException extends Throwable {

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0018\u00002\u00020\u0001"}, d2 = {"Lbr/com/xpinc/mobile/transactionauth/network/core/XpIncException$AttemptException;", "Lbr/com/xpinc/mobile/transactionauth/network/core/XpIncException;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class AttemptException extends XpIncException {
    }

    private XpIncException() {
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00068WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/mobile/transactionauth/network/core/XpIncException$HttpResponseError;", "Lbr/com/xpinc/mobile/transactionauth/network/core/XpIncException;", "", "IsEnabledMessageCompanion", "Ljava/lang/Throwable;", "IsEnabledMessage", "", "getMessage", "()Ljava/lang/String;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class HttpResponseError extends XpIncException {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final Throwable IsEnabledMessage;

        @Override // java.lang.Throwable
        public final String getMessage() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 117;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            String message = this.IsEnabledMessage.getMessage();
            int i4 = FlutterError + 89;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return message;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00068WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/mobile/transactionauth/network/core/XpIncException$Unknown;", "Lbr/com/xpinc/mobile/transactionauth/network/core/XpIncException;", "", "ColorUtilsCompanion", "Ljava/lang/Throwable;", "IsEnabledMessageCompanion", "", "getMessage", "()Ljava/lang/String;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Unknown extends XpIncException {
        private static int ColorUtils = 1;
        private static int FlutterError;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final Throwable IsEnabledMessageCompanion;

        @Override // java.lang.Throwable
        public final String getMessage() {
            int i = 2 % 2;
            int i2 = FlutterError + 91;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return this.IsEnabledMessageCompanion.getMessage();
            }
            int i3 = 25 / 0;
            return this.IsEnabledMessageCompanion.getMessage();
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00068WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/mobile/transactionauth/network/core/XpIncException$NetworkUnavailable;", "Lbr/com/xpinc/mobile/transactionauth/network/core/XpIncException;", "", "ColorUtilsCompanion", "Ljava/lang/Throwable;", "IsEnabledMessage", "", "getMessage", "()Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class NetworkUnavailable extends XpIncException {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final Throwable IsEnabledMessage;

        @Override // java.lang.Throwable
        public final String getMessage() {
            int i = 2 % 2;
            int i2 = FlutterError + 107;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            String message = this.IsEnabledMessage.getMessage();
            int i4 = ColorUtils + 1;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return message;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/transactionauth/network/core/XpIncException$Forbidden;", "Lbr/com/xpinc/mobile/transactionauth/network/core/XpIncException;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Forbidden extends XpIncException {
        private static int ColorUtilsCompanion = 0;
        public static final Forbidden INSTANCE = new Forbidden();
        private static int IsEnabledMessage = 1;

        private Forbidden() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 1;
            IsEnabledMessage = i % 128;
            if (i % 2 == 0) {
                int i2 = 11 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/transactionauth/network/core/XpIncException$NotAuthorized;", "Lbr/com/xpinc/mobile/transactionauth/network/core/XpIncException;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class NotAuthorized extends XpIncException {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        public static final NotAuthorized INSTANCE = new NotAuthorized();

        private NotAuthorized() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 39;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/transactionauth/network/core/XpIncException$NotFound;", "Lbr/com/xpinc/mobile/transactionauth/network/core/XpIncException;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class NotFound extends XpIncException {
        private static int ColorUtils = 0;
        public static final NotFound INSTANCE = new NotFound();
        private static int IsEnabledMessage = 1;

        private NotFound() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 81;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/transactionauth/network/core/XpIncException$BadRequest;", "Lbr/com/xpinc/mobile/transactionauth/network/core/XpIncException;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class BadRequest extends XpIncException {
        private static int FlutterError = 1;
        public static final BadRequest INSTANCE = new BadRequest();
        private static int IsEnabledMessageCompanion;

        private BadRequest() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 35;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ XpIncException(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
