package br.com.xpinc.termspolicy.ui.lgpd.dialog;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b0\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/TermAccordanceState;", "", "<init>", "()V", "Loading", "Success", "Error", "Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/TermAccordanceState$Error;", "Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/TermAccordanceState$Loading;", "Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/TermAccordanceState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class TermAccordanceState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/TermAccordanceState$Loading;", "Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/TermAccordanceState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends TermAccordanceState {
        private static int FlutterError = 1;
        public static final Loading INSTANCE = new Loading();
        private static int IsEnabledMessageCompanion;

        private Loading() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 69;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    private TermAccordanceState() {
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/TermAccordanceState$Success;", "Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/TermAccordanceState;", "", "", "p0", "<init>", "(Ljava/util/List;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Success extends TermAccordanceState {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(List<Integer> list) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "");
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00060\u0002j\u0002`\u00038\u0007¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/TermAccordanceState$Error;", "Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/TermAccordanceState;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "p0", "<init>", "(Ljava/lang/Exception;)V", "IsEnabledMessageCompanion", "Ljava/lang/Exception;", "ColorUtilsCompanion", "()Ljava/lang/Exception;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Error extends TermAccordanceState {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final Exception ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(Exception exc) {
            super(null);
            Intrinsics.checkNotNullParameter(exc, "");
            this.ColorUtilsCompanion = exc;
        }

        public final Exception ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtils + 5;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            Exception exc = this.ColorUtilsCompanion;
            int i5 = i3 + 125;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                return exc;
            }
            throw null;
        }
    }

    public /* synthetic */ TermAccordanceState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
