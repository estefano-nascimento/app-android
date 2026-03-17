package br.com.xp.shared.extensions;

import br.com.xp.shared.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0004\u0010\u0011\u0012\u0013B)\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u000f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\fR\u001a\u0010\u000e\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\t\u0010\fR\u001a\u0010\r\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\f\u0082\u0001\u0004\u0014\u0015\u0016\u0017"}, d2 = {"Lbr/com/xp/shared/extensions/TransitionAnimation;", "", "", "p0", "p1", "p2", "p3", "<init>", "(IIII)V", "IsEnabledMessageCompanion", "I", "ColorUtils", "()I", "FlutterError", "ColorUtilsCompanion", "IsEnabledMessage", "RightEnterLeftOutAnim", "RightEnterExitRightAnim", "FadeAnim", "NoAnim", "Lbr/com/xp/shared/extensions/TransitionAnimation$FadeAnim;", "Lbr/com/xp/shared/extensions/TransitionAnimation$NoAnim;", "Lbr/com/xp/shared/extensions/TransitionAnimation$RightEnterExitRightAnim;", "Lbr/com/xp/shared/extensions/TransitionAnimation$RightEnterLeftOutAnim;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class TransitionAnimation {
    private static int ColorUtilsCompanion = 0;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final int ColorUtils;

    private TransitionAnimation(int i, int i2, int i3, int i4) {
        this.ColorUtils = i;
        this.IsEnabledMessage = i2;
        this.ColorUtilsCompanion = i3;
        this.FlutterError = i4;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/shared/extensions/TransitionAnimation$RightEnterLeftOutAnim;", "Lbr/com/xp/shared/extensions/TransitionAnimation;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class RightEnterLeftOutAnim extends TransitionAnimation {
        private static int ColorUtilsCompanion = 0;
        public static final RightEnterLeftOutAnim INSTANCE = new RightEnterLeftOutAnim();
        private static int IsEnabledMessageCompanion = 1;

        private RightEnterLeftOutAnim() {
            super(R.anim.ColorUtilsCompanion, R.anim.IsEnabledMessage, R.anim.IsEnabledMessageCompanion, R.anim.ColorUtils, null);
        }

        static {
            int i = ColorUtilsCompanion + 15;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/shared/extensions/TransitionAnimation$RightEnterExitRightAnim;", "Lbr/com/xp/shared/extensions/TransitionAnimation;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class RightEnterExitRightAnim extends TransitionAnimation {
        private static int ColorUtils = 0;
        public static final RightEnterExitRightAnim INSTANCE = new RightEnterExitRightAnim();
        private static int IsEnabledMessage = 1;

        private RightEnterExitRightAnim() {
            super(R.anim.ColorUtilsCompanion, R.anim.IsEnabledMessage, 0, 0, null);
        }

        static {
            int i = ColorUtils + 75;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/shared/extensions/TransitionAnimation$FadeAnim;", "Lbr/com/xp/shared/extensions/TransitionAnimation;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class FadeAnim extends TransitionAnimation {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        public static final FadeAnim INSTANCE = new FadeAnim();

        private FadeAnim() {
            super(android.R.anim.fade_in, android.R.anim.fade_out, 0, 0, null);
        }

        static {
            int i = ColorUtilsCompanion + 93;
            FlutterError = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/shared/extensions/TransitionAnimation$NoAnim;", "Lbr/com/xp/shared/extensions/TransitionAnimation;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class NoAnim extends TransitionAnimation {
        private static int FlutterError = 0;
        public static final NoAnim INSTANCE = new NoAnim();
        private static int IsEnabledMessage = 1;

        private NoAnim() {
            super(0, 0, 0, 0, null);
        }

        static {
            int i = FlutterError + 21;
            IsEnabledMessage = i % 128;
            if (i % 2 == 0) {
                int i2 = 73 / 0;
            }
        }
    }

    public final int ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 87;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.IsEnabledMessage;
        }
        throw null;
    }

    public final int FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 27;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.FlutterError;
        int i6 = i2 + 121;
        ToggleMessage = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 22 / 0;
        }
        return i5;
    }

    public final int IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 123;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.ColorUtils;
        int i6 = i2 + 5;
        ToggleMessage = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        throw null;
    }

    public /* synthetic */ TransitionAnimation(int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, i4);
    }
}
