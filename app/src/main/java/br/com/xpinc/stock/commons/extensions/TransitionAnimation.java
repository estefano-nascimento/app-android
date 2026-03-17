package br.com.xpinc.stock.commons.extensions;

import br.com.xpinc.stock.commons.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0004\u0010\u0011\u0012\u0013B)\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\r\u0010\fR\u001a\u0010\u000e\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\u000e\u0010\fR\u001a\u0010\u000f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\f\u0082\u0001\u0004\u0014\u0015\u0016\u0017"}, d2 = {"Lbr/com/xpinc/stock/commons/extensions/TransitionAnimation;", "", "", "p0", "p1", "p2", "p3", "<init>", "(IIII)V", "IsEnabledMessage", "I", "IsEnabledMessageCompanion", "()I", "FlutterError", "ColorUtilsCompanion", "ColorUtils", "RightEnterLeftOutAnim", "RightEnterExitRightAnim", "FadeAnim", "NoAnim", "Lbr/com/xpinc/stock/commons/extensions/TransitionAnimation$FadeAnim;", "Lbr/com/xpinc/stock/commons/extensions/TransitionAnimation$NoAnim;", "Lbr/com/xpinc/stock/commons/extensions/TransitionAnimation$RightEnterExitRightAnim;", "Lbr/com/xpinc/stock/commons/extensions/TransitionAnimation$RightEnterLeftOutAnim;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class TransitionAnimation {
    private static int ColorUtils = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final int ColorUtils;
    private final int FlutterError;
    private final int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    private TransitionAnimation(int i, int i2, int i3, int i4) {
        this.IsEnabledMessage = i;
        this.FlutterError = i2;
        this.ColorUtilsCompanion = i3;
        this.ColorUtils = i4;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/commons/extensions/TransitionAnimation$RightEnterLeftOutAnim;", "Lbr/com/xpinc/stock/commons/extensions/TransitionAnimation;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class RightEnterLeftOutAnim extends TransitionAnimation {
        private static int ColorUtils = 1;
        public static final RightEnterLeftOutAnim INSTANCE = new RightEnterLeftOutAnim();
        private static int IsEnabledMessage;

        private RightEnterLeftOutAnim() {
            super(R.anim.ColorUtils, R.anim.ColorUtilsCompanion, R.anim.FlutterError, R.anim.IsEnabledMessage, null);
        }

        static {
            int i = IsEnabledMessage + 87;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/commons/extensions/TransitionAnimation$RightEnterExitRightAnim;", "Lbr/com/xpinc/stock/commons/extensions/TransitionAnimation;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class RightEnterExitRightAnim extends TransitionAnimation {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        public static final RightEnterExitRightAnim INSTANCE = new RightEnterExitRightAnim();

        private RightEnterExitRightAnim() {
            super(R.anim.ColorUtils, R.anim.ColorUtilsCompanion, 0, 0, null);
        }

        static {
            int i = ColorUtilsCompanion + 19;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/commons/extensions/TransitionAnimation$FadeAnim;", "Lbr/com/xpinc/stock/commons/extensions/TransitionAnimation;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class FadeAnim extends TransitionAnimation {
        private static int FlutterError = 1;
        public static final FadeAnim INSTANCE = new FadeAnim();
        private static int IsEnabledMessageCompanion;

        private FadeAnim() {
            super(android.R.anim.fade_in, android.R.anim.fade_out, 0, 0, null);
        }

        static {
            int i = IsEnabledMessageCompanion + 59;
            FlutterError = i % 128;
            if (i % 2 == 0) {
                int i2 = 86 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/commons/extensions/TransitionAnimation$NoAnim;", "Lbr/com/xpinc/stock/commons/extensions/TransitionAnimation;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class NoAnim extends TransitionAnimation {
        private static int ColorUtilsCompanion = 1;
        public static final NoAnim INSTANCE = new NoAnim();
        private static int IsEnabledMessageCompanion;

        private NoAnim() {
            super(0, 0, 0, 0, null);
        }

        static {
            int i = IsEnabledMessageCompanion + 9;
            ColorUtilsCompanion = i % 128;
            if (i % 2 == 0) {
                int i2 = 80 / 0;
            }
        }
    }

    public final int FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 3;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.FlutterError;
        }
        throw null;
    }

    public final int ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 39;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtils;
        }
        throw null;
    }

    public final int ColorUtilsCompanion() {
        int i;
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion;
        int i4 = i3 + 73;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            i = this.ColorUtilsCompanion;
            int i5 = 6 / 0;
        } else {
            i = this.ColorUtilsCompanion;
        }
        int i6 = i3 + 31;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    public final int IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 103;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.IsEnabledMessage;
        int i6 = i2 + 73;
        ColorUtils = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 88 / 0;
        }
        return i5;
    }

    public /* synthetic */ TransitionAnimation(int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, i4);
    }
}
