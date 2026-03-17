package androidx.compose.animation;

import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0010\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\b8\u0007@AX\u0087\f¢\u0006\u0006\n\u0004\b\u000e\u0010\u0011R\u001a\u0010\f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\f\u0010\u0014R\u001d\u0010\u000e\u001a\u00020\u00068G@FX\u0087\u008c\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017"}, d2 = {"Landroidx/compose/animation/ContentTransform;", "", "Landroidx/compose/animation/EnterTransition;", "p0", "Landroidx/compose/animation/ExitTransition;", "p1", "", "p2", "Landroidx/compose/animation/SizeTransform;", "p3", "<init>", "(Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;FLandroidx/compose/animation/SizeTransform;)V", "ColorUtilsCompanion", "Landroidx/compose/animation/ExitTransition;", "FlutterError", "()Landroidx/compose/animation/ExitTransition;", "ColorUtils", "Landroidx/compose/animation/SizeTransform;", "IsEnabledMessageCompanion", "Landroidx/compose/animation/EnterTransition;", "()Landroidx/compose/animation/EnterTransition;", "Landroidx/compose/runtime/MutableFloatState;", "IsEnabledMessage", "()F"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ContentTransform {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final MutableFloatState FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ExitTransition ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    SizeTransform IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final EnterTransition ColorUtilsCompanion;

    private ContentTransform(EnterTransition enterTransition, ExitTransition exitTransition, float f, SizeTransform sizeTransform) {
        this.ColorUtilsCompanion = enterTransition;
        this.ColorUtils = exitTransition;
        this.FlutterError = PrimitiveSnapshotStateKt.ColorUtils(f);
        this.IsEnabledMessageCompanion = sizeTransform;
    }

    public /* synthetic */ ContentTransform(EnterTransition enterTransition, ExitTransition exitTransition, float f, SizeTransform sizeTransform, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(enterTransition, exitTransition, (i & 4) != 0 ? 0.0f : f, (i & 8) != 0 ? AnimatedContentKt.ColorUtilsCompanion() : sizeTransform);
    }

    public final float IsEnabledMessage() {
        return this.FlutterError.IsEnabledMessageCompanion();
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final EnterTransition getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final ExitTransition getColorUtils() {
        return this.ColorUtils;
    }
}
