package com.dynatrace.android.compose;

import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.state.ToggleableState;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B$\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0010\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\u0082\u0002\b\n\u0002\b\u0019\n\u0002\b!"}, d2 = {"Lcom/dynatrace/android/compose/ToggleableInfo;", "", "Landroidx/compose/ui/state/ToggleableState;", "state", "Landroidx/compose/ui/semantics/Role;", "role", "", "sourceName", "<init>", "(Landroidx/compose/ui/state/ToggleableState;Landroidx/compose/ui/semantics/Role;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/semantics/Role;", "getRole-RLKlGQI", "()Landroidx/compose/ui/semantics/Role;", "Ljava/lang/String;", "getSourceName", "Landroidx/compose/ui/state/ToggleableState;", "getState", "()Landroidx/compose/ui/state/ToggleableState;"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ToggleableInfo {
    private final Role role;
    private final String sourceName;
    private final ToggleableState state;

    public /* synthetic */ ToggleableInfo(ToggleableState toggleableState, Role role, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(toggleableState, role, str);
    }

    /* JADX INFO: renamed from: getRole-RLKlGQI, reason: not valid java name and from getter */
    public final Role getRole() {
        return this.role;
    }

    public final String getSourceName() {
        return this.sourceName;
    }

    public final ToggleableState getState() {
        return this.state;
    }

    private ToggleableInfo(ToggleableState state, Role role, String sourceName) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(sourceName, "sourceName");
        this.state = state;
        this.role = role;
        this.sourceName = sourceName;
    }

    public final String toString() {
        return "ToggleableInfo(state=" + this.state + ", role=" + this.role + ", sourceName='" + this.sourceName + "')";
    }
}
