package com.jakewharton.rxbinding2.view;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes10.dex */
public abstract class ViewGroupHierarchyChildViewAddEvent extends ViewGroupHierarchyChangeEvent {
    public static ViewGroupHierarchyChildViewAddEvent ColorUtils(ViewGroup viewGroup, View view) {
        return new AutoValue_ViewGroupHierarchyChildViewAddEvent(viewGroup, view);
    }

    ViewGroupHierarchyChildViewAddEvent() {
    }
}
