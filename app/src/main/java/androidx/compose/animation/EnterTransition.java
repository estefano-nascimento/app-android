package androidx.compose.animation;

import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\b6\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108!X \u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012\u0082\u0001\u0001\u0015"}, d2 = {"Landroidx/compose/animation/EnterTransition;", "", "<init>", "()V", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "FlutterError", "(Landroidx/compose/animation/EnterTransition;)Landroidx/compose/animation/EnterTransition;", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/animation/TransitionData;", "ColorUtilsCompanion", "()Landroidx/compose/animation/TransitionData;", "ColorUtils", "Companion", "Landroidx/compose/animation/EnterTransitionImpl;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class EnterTransition {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final EnterTransition ColorUtils = new EnterTransitionImpl(new TransitionData(null, null, null, null, false, null, 63, null));

    public abstract TransitionData ColorUtilsCompanion();

    private EnterTransition() {
    }

    public final EnterTransition FlutterError(EnterTransition p0) {
        Fade isEnabledMessage = ColorUtilsCompanion().getIsEnabledMessage();
        if (isEnabledMessage == null) {
            isEnabledMessage = p0.ColorUtilsCompanion().getIsEnabledMessage();
        }
        Fade fade = isEnabledMessage;
        Slide messages_gKt = ColorUtilsCompanion().getMessages_gKt();
        if (messages_gKt == null) {
            messages_gKt = p0.ColorUtilsCompanion().getMessages_gKt();
        }
        Slide slide = messages_gKt;
        ChangeSize isEnabledMessageCompanion = ColorUtilsCompanion().getIsEnabledMessageCompanion();
        if (isEnabledMessageCompanion == null) {
            isEnabledMessageCompanion = p0.ColorUtilsCompanion().getIsEnabledMessageCompanion();
        }
        ChangeSize changeSize = isEnabledMessageCompanion;
        Scale colorUtils = ColorUtilsCompanion().getColorUtils();
        if (colorUtils == null) {
            colorUtils = p0.ColorUtilsCompanion().getColorUtils();
        }
        return new EnterTransitionImpl(new TransitionData(fade, slide, changeSize, colorUtils, false, MapsKt.plus(ColorUtilsCompanion().ColorUtils(), p0.ColorUtilsCompanion().ColorUtils()), 16, null));
    }

    public String toString() {
        if (Intrinsics.areEqual(this, ColorUtils)) {
            return "EnterTransition.None";
        }
        TransitionData transitionDataColorUtilsCompanion = ColorUtilsCompanion();
        StringBuilder sb = new StringBuilder("EnterTransition: \nFade - ");
        Fade isEnabledMessage = transitionDataColorUtilsCompanion.getIsEnabledMessage();
        sb.append(isEnabledMessage != null ? isEnabledMessage.toString() : null);
        sb.append(",\nSlide - ");
        Slide messages_gKt = transitionDataColorUtilsCompanion.getMessages_gKt();
        sb.append(messages_gKt != null ? messages_gKt.toString() : null);
        sb.append(",\nShrink - ");
        ChangeSize isEnabledMessageCompanion = transitionDataColorUtilsCompanion.getIsEnabledMessageCompanion();
        sb.append(isEnabledMessageCompanion != null ? isEnabledMessageCompanion.toString() : null);
        sb.append(",\nScale - ");
        Scale colorUtils = transitionDataColorUtilsCompanion.getColorUtils();
        sb.append(colorUtils != null ? colorUtils.toString() : null);
        return sb.toString();
    }

    public boolean equals(Object p0) {
        return (p0 instanceof EnterTransition) && Intrinsics.areEqual(((EnterTransition) p0).ColorUtilsCompanion(), ColorUtilsCompanion());
    }

    public int hashCode() {
        return ColorUtilsCompanion().hashCode();
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\b\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007"}, d2 = {"Landroidx/compose/animation/EnterTransition$Companion;", "", "<init>", "()V", "Landroidx/compose/animation/EnterTransition;", "ColorUtils", "Landroidx/compose/animation/EnterTransition;", "()Landroidx/compose/animation/EnterTransition;", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static EnterTransition ColorUtils() {
            return EnterTransition.ColorUtils;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ EnterTransition(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
