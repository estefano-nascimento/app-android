package br.com.xpinc.termspolicy.ui.lgpd.dialog;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b0\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/LgpdDialogState;", "", "<init>", "()V", "Loading", "Empty", "Available", "Error", "Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/LgpdDialogState$Available;", "Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/LgpdDialogState$Empty;", "Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/LgpdDialogState$Error;", "Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/LgpdDialogState$Loading;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class LgpdDialogState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/LgpdDialogState$Loading;", "Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/LgpdDialogState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends LgpdDialogState {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }

        static {
            int i = ColorUtils + 115;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    private LgpdDialogState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/LgpdDialogState$Empty;", "Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/LgpdDialogState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Empty extends LgpdDialogState {
        private static int ColorUtils = 0;
        public static final Empty INSTANCE = new Empty();
        private static int IsEnabledMessage = 1;

        private Empty() {
            super(null);
        }

        static {
            int i = ColorUtils + 69;
            IsEnabledMessage = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/LgpdDialogState$Available;", "Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/LgpdDialogState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Available extends LgpdDialogState {
        private static int ColorUtils = 0;
        public static final Available INSTANCE = new Available();
        private static int IsEnabledMessage = 1;

        private Available() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 15;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001b\u0010\u000b\u001a\u00060\u0002j\u0002`\u00038\u0007¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/LgpdDialogState$Error;", "Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/LgpdDialogState;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "p0", "<init>", "(Ljava/lang/Exception;)V", "FlutterError", "Ljava/lang/Exception;", "IsEnabledMessageCompanion", "()Ljava/lang/Exception;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Error extends LgpdDialogState {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final Exception IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(Exception exc) {
            super(null);
            Intrinsics.checkNotNullParameter(exc, "");
            this.IsEnabledMessage = exc;
        }

        public final Exception IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 55;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return this.IsEnabledMessage;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public /* synthetic */ LgpdDialogState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
