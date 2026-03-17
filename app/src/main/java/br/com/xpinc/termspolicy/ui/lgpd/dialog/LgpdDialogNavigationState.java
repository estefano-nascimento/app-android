package br.com.xpinc.termspolicy.ui.lgpd.dialog;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b0\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/LgpdDialogNavigationState;", "", "<init>", "()V", "ShowTerm", "Dismiss", "Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/LgpdDialogNavigationState$Dismiss;", "Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/LgpdDialogNavigationState$ShowTerm;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class LgpdDialogNavigationState {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/LgpdDialogNavigationState$ShowTerm;", "Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/LgpdDialogNavigationState;", "", "p0", "<init>", "(I)V", "ColorUtilsCompanion", "I", "IsEnabledMessage", "()I", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ShowTerm extends LgpdDialogNavigationState {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final int IsEnabledMessageCompanion;

        public ShowTerm(int i) {
            super(null);
            this.IsEnabledMessageCompanion = i;
        }

        public final int IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 93;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.IsEnabledMessageCompanion;
            int i6 = i2 + 61;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }
    }

    private LgpdDialogNavigationState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/LgpdDialogNavigationState$Dismiss;", "Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/LgpdDialogNavigationState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Dismiss extends LgpdDialogNavigationState {
        private static int ColorUtils = 1;
        public static final Dismiss INSTANCE = new Dismiss();
        private static int IsEnabledMessage;

        private Dismiss() {
            super(null);
        }

        static {
            int i = ColorUtils + 67;
            IsEnabledMessage = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    public /* synthetic */ LgpdDialogNavigationState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
