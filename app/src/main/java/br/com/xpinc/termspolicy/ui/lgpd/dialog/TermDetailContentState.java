package br.com.xpinc.termspolicy.ui.lgpd.dialog;

import br.com.xpinc.termspolicy.core.data.model.TermsDetail;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b0\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/TermDetailContentState;", "", "<init>", "()V", "Loading", "Success", "Error", "Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/TermDetailContentState$Error;", "Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/TermDetailContentState$Loading;", "Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/TermDetailContentState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class TermDetailContentState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/TermDetailContentState$Loading;", "Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/TermDetailContentState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends TermDetailContentState {
        private static int ColorUtils = 1;
        public static final Loading INSTANCE = new Loading();
        private static int IsEnabledMessageCompanion;

        private Loading() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 113;
            ColorUtils = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private TermDetailContentState() {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/TermDetailContentState$Success;", "Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/TermDetailContentState;", "Lbr/com/xpinc/termspolicy/core/data/model/TermsDetail;", "p0", "<init>", "(Lbr/com/xpinc/termspolicy/core/data/model/TermsDetail;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/termspolicy/core/data/model/TermsDetail;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/termspolicy/core/data/model/TermsDetail;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Success extends TermDetailContentState {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final TermsDetail FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(TermsDetail termsDetail) {
            super(null);
            Intrinsics.checkNotNullParameter(termsDetail, "");
            this.FlutterError = termsDetail;
        }

        public final TermsDetail IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 69;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            TermsDetail termsDetail = this.FlutterError;
            int i5 = i2 + 69;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return termsDetail;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001b\u0010\u000b\u001a\u00060\u0002j\u0002`\u00038\u0007¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/TermDetailContentState$Error;", "Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/TermDetailContentState;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "p0", "<init>", "(Ljava/lang/Exception;)V", "FlutterError", "Ljava/lang/Exception;", "IsEnabledMessageCompanion", "()Ljava/lang/Exception;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Error extends TermDetailContentState {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final Exception ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(Exception exc) {
            super(null);
            Intrinsics.checkNotNullParameter(exc, "");
            this.ColorUtils = exc;
        }

        public final Exception IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 69;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return this.ColorUtils;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public /* synthetic */ TermDetailContentState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
