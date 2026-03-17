package br.com.xp.shared.legacy.extensions;

import br.com.xp.shared.legacy.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0004\u0010\u0011\u0012\u0013B)\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u001a\u0010\u000e\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\r\u0010\u000bR\u001a\u0010\r\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u000e\u0010\u000bR\u001a\u0010\u000f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\n\u001a\u0004\b\u000f\u0010\u000b\u0082\u0001\u0004\u0014\u0015\u0016\u0017"}, d2 = {"Lbr/com/xp/shared/legacy/extensions/TransitionAnimation;", "", "", "p0", "p1", "p2", "p3", "<init>", "(IIII)V", "IsEnabledMessageCompanion", "I", "()I", "IsEnabledMessage", "FlutterError", "ColorUtils", "ColorUtilsCompanion", "RightEnterLeftOutAnim", "RightEnterExitRightAnim", "FadeAnim", "NoAnim", "Lbr/com/xp/shared/legacy/extensions/TransitionAnimation$FadeAnim;", "Lbr/com/xp/shared/legacy/extensions/TransitionAnimation$NoAnim;", "Lbr/com/xp/shared/legacy/extensions/TransitionAnimation$RightEnterExitRightAnim;", "Lbr/com/xp/shared/legacy/extensions/TransitionAnimation$RightEnterLeftOutAnim;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class TransitionAnimation {
    private static int ColorUtils = 0;
    private static int Messages_gKt = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final int FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final int IsEnabledMessage;

    private TransitionAnimation(int i, int i2, int i3, int i4) {
        this.IsEnabledMessage = i;
        this.ColorUtils = i2;
        this.FlutterError = i3;
        this.ColorUtilsCompanion = i4;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/shared/legacy/extensions/TransitionAnimation$RightEnterLeftOutAnim;", "Lbr/com/xp/shared/legacy/extensions/TransitionAnimation;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class RightEnterLeftOutAnim extends TransitionAnimation {
        private static int ColorUtilsCompanion = 1;
        public static final RightEnterLeftOutAnim INSTANCE = new RightEnterLeftOutAnim();
        private static int IsEnabledMessage;

        private RightEnterLeftOutAnim() {
            super(R.anim.IsEnabledMessage, R.anim.ColorUtils, R.anim.ColorUtilsCompanion, R.anim.IsEnabledMessageCompanion, null);
        }

        static {
            int i = IsEnabledMessage + 19;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/shared/legacy/extensions/TransitionAnimation$RightEnterExitRightAnim;", "Lbr/com/xp/shared/legacy/extensions/TransitionAnimation;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class RightEnterExitRightAnim extends TransitionAnimation {
        public static final RightEnterExitRightAnim INSTANCE = new RightEnterExitRightAnim();
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private RightEnterExitRightAnim() {
            super(R.anim.IsEnabledMessage, R.anim.ColorUtils, 0, 0, null);
        }

        static {
            int i = IsEnabledMessage + 121;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/shared/legacy/extensions/TransitionAnimation$FadeAnim;", "Lbr/com/xp/shared/legacy/extensions/TransitionAnimation;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class FadeAnim extends TransitionAnimation {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        public static final FadeAnim INSTANCE = new FadeAnim();

        private FadeAnim() {
            super(android.R.anim.fade_in, android.R.anim.fade_out, 0, 0, null);
        }

        static {
            int i = ColorUtils + 1;
            FlutterError = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/shared/legacy/extensions/TransitionAnimation$NoAnim;", "Lbr/com/xp/shared/legacy/extensions/TransitionAnimation;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class NoAnim extends TransitionAnimation {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        public static final NoAnim INSTANCE = new NoAnim();

        private NoAnim() {
            super(0, 0, 0, 0, null);
        }

        static {
            int i = ColorUtils + 59;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    public final int FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.ColorUtils;
        if (i3 != 0) {
            int i5 = 41 / 0;
        }
        return i4;
    }

    public final int ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtilsCompanion;
        }
        throw null;
    }

    public final int ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 55;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        int i4 = this.FlutterError;
        int i5 = i3 + 9;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final int IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public /* synthetic */ TransitionAnimation(int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, i4);
    }
}
