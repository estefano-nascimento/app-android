package com.bumptech.glide.request.transition;

import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
public interface Transition<R> {

    public interface ViewAdapter {
        Drawable IsEnabledMessageCompanion();

        void IsEnabledMessageCompanion(Drawable drawable);

        View ToggleMessageCompanion();
    }

    boolean ColorUtilsCompanion(R r, ViewAdapter viewAdapter);
}
