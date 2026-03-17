package androidx.compose.runtime;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\u00068WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b"}, d2 = {"Landroidx/compose/runtime/UnboxedLongState;", "Landroidx/compose/runtime/LongState;", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/runtime/State;", "", "FlutterError", "Landroidx/compose/runtime/State;", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "()J", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class UnboxedLongState implements LongState {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final State<Long> IsEnabledMessageCompanion;

    @Override // androidx.compose.runtime.State
    public final /* bridge */ /* synthetic */ Long IsEnabledMessage() {
        return this.IsEnabledMessageCompanion.IsEnabledMessage();
    }

    @Override // androidx.compose.runtime.LongState
    public final long ColorUtilsCompanion() {
        return this.IsEnabledMessageCompanion.IsEnabledMessage().longValue();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UnboxedLongState(baseState=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(")@");
        sb.append(hashCode());
        return sb.toString();
    }
}
