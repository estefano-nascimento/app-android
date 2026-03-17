package androidx.compose.runtime;

import androidx.compose.runtime.tooling.CompositionObserver;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0016\u0010\u000b\u001a\u00020\u00048\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Landroidx/compose/runtime/CompositionObserverHolder;", "", "Landroidx/compose/runtime/tooling/CompositionObserver;", "p0", "", "p1", "<init>", "(Landroidx/compose/runtime/tooling/CompositionObserver;Z)V", "ColorUtils", "Landroidx/compose/runtime/tooling/CompositionObserver;", "FlutterError", "IsEnabledMessage", "Z"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CompositionObserverHolder {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    CompositionObserver FlutterError;
    boolean IsEnabledMessage;

    private CompositionObserverHolder(CompositionObserver compositionObserver, boolean z) {
        this.FlutterError = compositionObserver;
        this.IsEnabledMessage = z;
    }

    public /* synthetic */ CompositionObserverHolder(CompositionObserver compositionObserver, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : compositionObserver, (i & 2) != 0 ? false : z);
    }

    public CompositionObserverHolder() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }
}
