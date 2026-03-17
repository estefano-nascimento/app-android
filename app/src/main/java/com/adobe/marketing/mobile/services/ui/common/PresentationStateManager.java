package com.adobe.marketing.mobile.services.ui.common;

import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import com.adobe.marketing.mobile.services.ui.Presentable;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0003R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\f8\u0007¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/common/PresentationStateManager;", "", "<init>", "()V", "", "onDetached", "onHidden", "onShown", "Landroidx/compose/runtime/MutableState;", "Lcom/adobe/marketing/mobile/services/ui/Presentable$State;", "_presentableState", "Landroidx/compose/runtime/MutableState;", "Landroidx/compose/runtime/State;", "presentableState", "Landroidx/compose/runtime/State;", "getPresentableState", "()Landroidx/compose/runtime/State;", "Landroidx/compose/animation/core/MutableTransitionState;", "", "visibilityState", "Landroidx/compose/animation/core/MutableTransitionState;", "getVisibilityState", "()Landroidx/compose/animation/core/MutableTransitionState;"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class PresentationStateManager {
    private final MutableState<Presentable.State> _presentableState;
    private final State<Presentable.State> presentableState;
    private final MutableTransitionState<Boolean> visibilityState;

    public PresentationStateManager() {
        MutableState<Presentable.State> mutableStateIsEnabledMessageCompanion$default = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Presentable.State.DETACHED, null, 2, null);
        this._presentableState = mutableStateIsEnabledMessageCompanion$default;
        this.presentableState = mutableStateIsEnabledMessageCompanion$default;
        this.visibilityState = new MutableTransitionState<>(Boolean.FALSE);
    }

    public final void onShown() {
        this._presentableState.IsEnabledMessage(Presentable.State.VISIBLE);
        this.visibilityState.ColorUtilsCompanion(Boolean.TRUE);
    }

    public final void onHidden() {
        this._presentableState.IsEnabledMessage(Presentable.State.HIDDEN);
        this.visibilityState.ColorUtilsCompanion(Boolean.FALSE);
    }

    public final void onDetached() {
        this._presentableState.IsEnabledMessage(Presentable.State.DETACHED);
        this.visibilityState.ColorUtilsCompanion(Boolean.FALSE);
    }

    public final MutableTransitionState<Boolean> getVisibilityState() {
        return this.visibilityState;
    }

    public final State<Presentable.State> getPresentableState() {
        return this.presentableState;
    }
}
