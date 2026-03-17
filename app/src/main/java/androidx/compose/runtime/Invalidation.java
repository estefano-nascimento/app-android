package androidx.compose.runtime;

import androidx.compose.runtime.collection.IdentityArraySet;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\u001e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00068\u0007@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001a\u0010\u0011\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\r\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0012\u001a\u0004\b\r\u0010\u0013"}, d2 = {"Landroidx/compose/runtime/Invalidation;", "", "Landroidx/compose/runtime/RecomposeScopeImpl;", "p0", "", "p1", "Landroidx/compose/runtime/collection/IdentityArraySet;", "p2", "<init>", "(Landroidx/compose/runtime/RecomposeScopeImpl;ILandroidx/compose/runtime/collection/IdentityArraySet;)V", "IsEnabledMessage", "Landroidx/compose/runtime/collection/IdentityArraySet;", "IsEnabledMessageCompanion", "ColorUtils", "I", "ColorUtilsCompanion", "()I", "FlutterError", "Landroidx/compose/runtime/RecomposeScopeImpl;", "()Landroidx/compose/runtime/RecomposeScopeImpl;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class Invalidation {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final RecomposeScopeImpl ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    IdentityArraySet<Object> IsEnabledMessageCompanion;

    public Invalidation(RecomposeScopeImpl recomposeScopeImpl, int i, IdentityArraySet<Object> identityArraySet) {
        this.ColorUtils = recomposeScopeImpl;
        this.FlutterError = i;
        this.IsEnabledMessageCompanion = identityArraySet;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final RecomposeScopeImpl getColorUtils() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final int getFlutterError() {
        return this.FlutterError;
    }
}
