package androidx.compose.animation;

import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\b6\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00108!X \u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0011\u0082\u0001\u0001\u0014"}, d2 = {"Landroidx/compose/animation/ExitTransition;", "", "<init>", "()V", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "IsEnabledMessageCompanion", "(Landroidx/compose/animation/ExitTransition;)Landroidx/compose/animation/ExitTransition;", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/animation/TransitionData;", "()Landroidx/compose/animation/TransitionData;", "ColorUtils", "Companion", "Landroidx/compose/animation/ExitTransitionImpl;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class ExitTransition {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final ExitTransition IsEnabledMessageCompanion = new ExitTransitionImpl(new TransitionData(null, null, null, null, false, null, 63, null));
    private static final ExitTransition FlutterError = new ExitTransitionImpl(new TransitionData(null, null, null, null, true, null, 47, null));

    public abstract TransitionData IsEnabledMessageCompanion();

    private ExitTransition() {
    }

    public final ExitTransition IsEnabledMessageCompanion(ExitTransition p0) {
        Fade isEnabledMessage = IsEnabledMessageCompanion().getIsEnabledMessage();
        if (isEnabledMessage == null) {
            isEnabledMessage = p0.IsEnabledMessageCompanion().getIsEnabledMessage();
        }
        Fade fade = isEnabledMessage;
        Slide messages_gKt = IsEnabledMessageCompanion().getMessages_gKt();
        if (messages_gKt == null) {
            messages_gKt = p0.IsEnabledMessageCompanion().getMessages_gKt();
        }
        Slide slide = messages_gKt;
        ChangeSize isEnabledMessageCompanion = IsEnabledMessageCompanion().getIsEnabledMessageCompanion();
        if (isEnabledMessageCompanion == null) {
            isEnabledMessageCompanion = p0.IsEnabledMessageCompanion().getIsEnabledMessageCompanion();
        }
        ChangeSize changeSize = isEnabledMessageCompanion;
        Scale colorUtils = IsEnabledMessageCompanion().getColorUtils();
        if (colorUtils == null) {
            colorUtils = p0.IsEnabledMessageCompanion().getColorUtils();
        }
        return new ExitTransitionImpl(new TransitionData(fade, slide, changeSize, colorUtils, IsEnabledMessageCompanion().getFlutterError() || p0.IsEnabledMessageCompanion().getFlutterError(), MapsKt.plus(IsEnabledMessageCompanion().ColorUtils(), p0.IsEnabledMessageCompanion().ColorUtils())));
    }

    public boolean equals(Object p0) {
        return (p0 instanceof ExitTransition) && Intrinsics.areEqual(((ExitTransition) p0).IsEnabledMessageCompanion(), IsEnabledMessageCompanion());
    }

    public String toString() {
        if (Intrinsics.areEqual(this, IsEnabledMessageCompanion)) {
            return "ExitTransition.None";
        }
        if (Intrinsics.areEqual(this, FlutterError)) {
            return "ExitTransition.KeepUntilTransitionsFinished";
        }
        TransitionData transitionDataIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        StringBuilder sb = new StringBuilder("ExitTransition: \nFade - ");
        Fade isEnabledMessage = transitionDataIsEnabledMessageCompanion.getIsEnabledMessage();
        sb.append(isEnabledMessage != null ? isEnabledMessage.toString() : null);
        sb.append(",\nSlide - ");
        Slide messages_gKt = transitionDataIsEnabledMessageCompanion.getMessages_gKt();
        sb.append(messages_gKt != null ? messages_gKt.toString() : null);
        sb.append(",\nShrink - ");
        ChangeSize isEnabledMessageCompanion = transitionDataIsEnabledMessageCompanion.getIsEnabledMessageCompanion();
        sb.append(isEnabledMessageCompanion != null ? isEnabledMessageCompanion.toString() : null);
        sb.append(",\nScale - ");
        Scale colorUtils = transitionDataIsEnabledMessageCompanion.getColorUtils();
        sb.append(colorUtils != null ? colorUtils.toString() : null);
        sb.append(",\nKeepUntilTransitionsFinished - ");
        sb.append(transitionDataIsEnabledMessageCompanion.getFlutterError());
        return sb.toString();
    }

    public int hashCode() {
        return IsEnabledMessageCompanion().hashCode();
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0017\u0010\t\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\b\u0010\u0006\u001a\u0004\b\t\u0010\n"}, d2 = {"Landroidx/compose/animation/ExitTransition$Companion;", "", "<init>", "()V", "Landroidx/compose/animation/ExitTransition;", "FlutterError", "Landroidx/compose/animation/ExitTransition;", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "IsEnabledMessage", "()Landroidx/compose/animation/ExitTransition;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static ExitTransition IsEnabledMessage() {
            return ExitTransition.IsEnabledMessageCompanion;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ ExitTransition(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
