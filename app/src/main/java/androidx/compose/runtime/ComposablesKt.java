package androidx.compose.runtime;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\r\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005\"\u0011\u0010\u0007\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"\u0011\u0010\u000b\u001a\u00020\t8G¢\u0006\u0006\u001a\u0004\b\u0001\u0010\n"}, d2 = {"", "IsEnabledMessageCompanion", "()V", "Landroidx/compose/runtime/CompositionContext;", "ColorUtils", "(Landroidx/compose/runtime/Composer;)Landroidx/compose/runtime/CompositionContext;", "", "FlutterError", "(Landroidx/compose/runtime/Composer;)I", "Landroidx/compose/runtime/RecomposeScope;", "(Landroidx/compose/runtime/Composer;)Landroidx/compose/runtime/RecomposeScope;", "ColorUtilsCompanion"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ComposablesKt {
    public static final RecomposeScope IsEnabledMessageCompanion(Composer composer) {
        RecomposeScope recomposeScope_BOUNDARY = composer._BOUNDARY();
        if (recomposeScope_BOUNDARY == null) {
            throw new IllegalStateException("no recompose scope found".toString());
        }
        composer.ColorUtils(recomposeScope_BOUNDARY);
        return recomposeScope_BOUNDARY;
    }

    public static final int FlutterError(Composer composer) {
        return composer.ICustomTabsCallback();
    }

    public static final void IsEnabledMessageCompanion() {
        throw new IllegalStateException("Invalid applier".toString());
    }

    public static final CompositionContext ColorUtils(Composer composer) {
        composer.IsEnabledMessage(-1165786124);
        CompositionContext compositionContextIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion();
        composer.Messages_gKt();
        return compositionContextIsEnabledMessageCompanion;
    }
}
