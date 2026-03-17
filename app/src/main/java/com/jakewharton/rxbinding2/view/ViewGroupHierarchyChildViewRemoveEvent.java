package com.jakewharton.rxbinding2.view;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes10.dex */
public abstract class ViewGroupHierarchyChildViewRemoveEvent extends ViewGroupHierarchyChangeEvent {
    public static ViewGroupHierarchyChildViewRemoveEvent FlutterError(ViewGroup viewGroup, View view) {
        return new AutoValue_ViewGroupHierarchyChildViewRemoveEvent(viewGroup, view);
    }

    ViewGroupHierarchyChildViewRemoveEvent() {
    }
}
