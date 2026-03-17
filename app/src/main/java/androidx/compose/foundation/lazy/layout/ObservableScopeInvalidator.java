package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081@\u0018\u00002\u00020\u0001J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0004R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b\u0088\u0001\n\u0092\u0001\b\u0012\u0004\u0012\u00020\u00020\u0006"}, d2 = {"Landroidx/compose/foundation/lazy/layout/ObservableScopeInvalidator;", "", "", "FlutterError", "(Landroidx/compose/runtime/MutableState;)V", "ColorUtilsCompanion", "Landroidx/compose/runtime/MutableState;", "IsEnabledMessageCompanion", "Landroidx/compose/runtime/MutableState;", "ColorUtils", "state"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class ObservableScopeInvalidator {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final MutableState<Unit> ColorUtils;

    public static final void FlutterError(MutableState<Unit> mutableState) {
        mutableState.getIsEnabledMessage();
    }

    public static final void ColorUtilsCompanion(MutableState<Unit> mutableState) {
        mutableState.IsEnabledMessage(Unit.INSTANCE);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ObservableScopeInvalidator) && Intrinsics.areEqual(this.ColorUtils, ((ObservableScopeInvalidator) obj).ColorUtils);
    }

    public final int hashCode() {
        return this.ColorUtils.hashCode();
    }

    public final String toString() {
        MutableState<Unit> mutableState = this.ColorUtils;
        StringBuilder sb = new StringBuilder("ObservableScopeInvalidator(state=");
        sb.append(mutableState);
        sb.append(')');
        return sb.toString();
    }
}
