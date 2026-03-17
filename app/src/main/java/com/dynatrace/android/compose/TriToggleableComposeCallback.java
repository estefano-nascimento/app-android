package com.dynatrace.android.compose;

import androidx.compose.ui.state.ToggleableState;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0003B\u001f\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0011"}, d2 = {"Lcom/dynatrace/android/compose/TriToggleableComposeCallback;", "Lkotlin/Function0;", "", "Lcom/dynatrace/android/compose/ToggleableDataProvider;", "source", "Landroidx/compose/ui/state/ToggleableState;", "state", "<init>", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/state/ToggleableState;)V", "invoke", "()Ljava/lang/Object;", "", "providesSourceName", "()Ljava/lang/String;", "providesToggleableState", "()Landroidx/compose/ui/state/ToggleableState;", "Lkotlin/jvm/functions/Function0;", "Landroidx/compose/ui/state/ToggleableState;"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class TriToggleableComposeCallback implements Function0<Object>, ToggleableDataProvider {
    public static final int $stable = 0;
    private final Function0<Object> source;
    private final ToggleableState state;

    @Override // com.dynatrace.android.compose.ToggleableDataProvider
    /* JADX INFO: renamed from: providesToggleableState, reason: from getter */
    public final ToggleableState getState() {
        return this.state;
    }

    public TriToggleableComposeCallback(Function0<? extends Object> source, ToggleableState state) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(state, "state");
        this.source = source;
        this.state = state;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return this.source.invoke();
    }

    @Override // com.dynatrace.android.compose.ToggleableDataProvider
    public final String providesSourceName() {
        String name = this.source.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }
}
