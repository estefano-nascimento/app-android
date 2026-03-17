package com.bumptech.glide.request.transition;

import com.bumptech.glide.request.transition.Transition;

/* JADX INFO: loaded from: classes9.dex */
public class ViewPropertyTransition<R> implements Transition<R> {
    private final Animator IsEnabledMessage;

    public interface Animator {
    }

    public ViewPropertyTransition(Animator animator) {
        this.IsEnabledMessage = animator;
    }

    @Override // com.bumptech.glide.request.transition.Transition
    public final boolean ColorUtilsCompanion(R r, Transition.ViewAdapter viewAdapter) {
        if (viewAdapter.ToggleMessageCompanion() == null) {
            return false;
        }
        viewAdapter.ToggleMessageCompanion();
        return false;
    }
}
