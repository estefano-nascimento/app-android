package br.com.xpinc.mobile.facialbiometrics.recognitionrouter.domain.models;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/domain/models/RecognitionFlow;", "", "<init>", "()V", "Validation", "Register", "NotEligible", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/domain/models/RecognitionFlow$NotEligible;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/domain/models/RecognitionFlow$Register;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/domain/models/RecognitionFlow$Validation;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class RecognitionFlow {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/domain/models/RecognitionFlow$Validation;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/domain/models/RecognitionFlow;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Validation extends RecognitionFlow {
        private static int ColorUtilsCompanion = 0;
        public static final Validation INSTANCE = new Validation();
        private static int IsEnabledMessageCompanion = 1;

        private Validation() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 53;
            ColorUtilsCompanion = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private RecognitionFlow() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/domain/models/RecognitionFlow$Register;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/domain/models/RecognitionFlow;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Register extends RecognitionFlow {
        private static int FlutterError = 0;
        public static final Register INSTANCE = new Register();
        private static int IsEnabledMessage = 1;

        private Register() {
            super(null);
        }

        static {
            int i = FlutterError + 93;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/domain/models/RecognitionFlow$NotEligible;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/domain/models/RecognitionFlow;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class NotEligible extends RecognitionFlow {
        public static final NotEligible INSTANCE = new NotEligible();
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private NotEligible() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 41;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 != 0) {
                int i2 = 64 / 0;
            }
        }
    }

    public /* synthetic */ RecognitionFlow(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
