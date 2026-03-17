package androidx.compose.material3;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.DecayAnimationSpec;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0006\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u000e\u001a\u00020\u00038\u0017X\u0097D¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\"\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00108\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00148\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0015\u001a\u0004\b\u0004\u0010\u0016"}, d2 = {"Landroidx/compose/material3/EnterAlwaysScrollBehavior;", "Landroidx/compose/material3/TopAppBarScrollBehavior;", "Lkotlin/Function0;", "", "ColorUtilsCompanion", "Lkotlin/jvm/functions/Function0;", "IsEnabledMessage", "()Lkotlin/jvm/functions/Function0;", "Landroidx/compose/animation/core/DecayAnimationSpec;", "", "Landroidx/compose/animation/core/DecayAnimationSpec;", "ColorUtils", "()Landroidx/compose/animation/core/DecayAnimationSpec;", "Z", "IsEnabledMessageCompanion", "()Z", "Landroidx/compose/animation/core/AnimationSpec;", "Landroidx/compose/animation/core/AnimationSpec;", "FlutterError", "()Landroidx/compose/animation/core/AnimationSpec;", "Landroidx/compose/material3/TopAppBarState;", "Landroidx/compose/material3/TopAppBarState;", "()Landroidx/compose/material3/TopAppBarState;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class EnterAlwaysScrollBehavior implements TopAppBarScrollBehavior {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final boolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Function0<Boolean> IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final TopAppBarState ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final DecayAnimationSpec<Float> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final AnimationSpec<Float> FlutterError;

    /* JADX INFO: renamed from: androidx.compose.material3.EnterAlwaysScrollBehavior$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "IsEnabledMessageCompanion", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    static final class AnonymousClass1 extends Lambda implements Function0<Boolean> {
        public static final AnonymousClass1 IsEnabledMessage = new AnonymousClass1();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.TRUE;
        }

        AnonymousClass1() {
            super(0);
        }
    }

    @Override // androidx.compose.material3.TopAppBarScrollBehavior
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final boolean getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // androidx.compose.material3.TopAppBarScrollBehavior
    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final TopAppBarState getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    @Override // androidx.compose.material3.TopAppBarScrollBehavior
    public final AnimationSpec<Float> FlutterError() {
        return this.FlutterError;
    }

    @Override // androidx.compose.material3.TopAppBarScrollBehavior
    public final DecayAnimationSpec<Float> ColorUtils() {
        return this.ColorUtils;
    }

    public final Function0<Boolean> IsEnabledMessage() {
        return this.IsEnabledMessage;
    }
}
