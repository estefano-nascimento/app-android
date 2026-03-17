package com.jakewharton.rxbinding2.view;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes10.dex */
final class AutoValue_ViewGroupHierarchyChildViewRemoveEvent extends ViewGroupHierarchyChildViewRemoveEvent {
    private final View ColorUtilsCompanion;
    private final ViewGroup FlutterError;

    AutoValue_ViewGroupHierarchyChildViewRemoveEvent(ViewGroup viewGroup, View view) {
        if (viewGroup == null) {
            throw new NullPointerException("Null view");
        }
        this.FlutterError = viewGroup;
        if (view == null) {
            throw new NullPointerException("Null child");
        }
        this.ColorUtilsCompanion = view;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ViewGroupHierarchyChildViewRemoveEvent{view=");
        sb.append(this.FlutterError);
        sb.append(", child=");
        sb.append(this.ColorUtilsCompanion);
        sb.append("}");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ViewGroupHierarchyChildViewRemoveEvent)) {
            return false;
        }
        ViewGroupHierarchyChildViewRemoveEvent viewGroupHierarchyChildViewRemoveEvent = (ViewGroupHierarchyChildViewRemoveEvent) obj;
        return this.FlutterError.equals(viewGroupHierarchyChildViewRemoveEvent.IsEnabledMessageCompanion()) && this.ColorUtilsCompanion.equals(viewGroupHierarchyChildViewRemoveEvent.ColorUtils());
    }

    public final int hashCode() {
        return ((this.FlutterError.hashCode() ^ 1000003) * 1000003) ^ this.ColorUtilsCompanion.hashCode();
    }

    @Override // com.jakewharton.rxbinding2.view.ViewGroupHierarchyChangeEvent
    public final ViewGroup IsEnabledMessageCompanion() {
        return this.FlutterError;
    }

    @Override // com.jakewharton.rxbinding2.view.ViewGroupHierarchyChangeEvent
    public final View ColorUtils() {
        return this.ColorUtilsCompanion;
    }
}
