package br.com.xpinc.mobile.facialbiometrics.configuration;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsAction;", "", "<init>", "()V", "Signup", "Verify", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsAction$Signup;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsAction$Verify;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class FacialBiometricsAction {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsAction$Signup;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsAction;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Signup extends FacialBiometricsAction {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        public static final Signup INSTANCE = new Signup();

        private Signup() {
            super(null);
        }

        static {
            int i = FlutterError + 77;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private FacialBiometricsAction() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsAction$Verify;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsAction;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Verify extends FacialBiometricsAction {
        private static int ColorUtils = 0;
        public static final Verify INSTANCE = new Verify();
        private static int IsEnabledMessage = 1;

        private Verify() {
            super(null);
        }

        static {
            int i = ColorUtils + 19;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ FacialBiometricsAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
