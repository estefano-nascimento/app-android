package androidx.compose.ui.state;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "p0", "Landroidx/compose/ui/state/ToggleableState;", "IsEnabledMessageCompanion", "(Z)Landroidx/compose/ui/state/ToggleableState;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ToggleableStateKt {
    public static final ToggleableState IsEnabledMessageCompanion(boolean z) {
        return z ? ToggleableState.On : ToggleableState.Off;
    }
}
