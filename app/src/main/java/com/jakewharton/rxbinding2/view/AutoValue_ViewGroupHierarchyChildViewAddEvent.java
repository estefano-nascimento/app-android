package com.jakewharton.rxbinding2.view;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes10.dex */
final class AutoValue_ViewGroupHierarchyChildViewAddEvent extends ViewGroupHierarchyChildViewAddEvent {
    private final View ColorUtilsCompanion;
    private final ViewGroup IsEnabledMessageCompanion;

    AutoValue_ViewGroupHierarchyChildViewAddEvent(ViewGroup viewGroup, View view) {
        if (viewGroup == null) {
            throw new NullPointerException("Null view");
        }
        this.IsEnabledMessageCompanion = viewGroup;
        if (view == null) {
            throw new NullPointerException("Null child");
        }
        this.ColorUtilsCompanion = view;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ViewGroupHierarchyChildViewAddEvent{view=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", child=");
        sb.append(this.ColorUtilsCompanion);
        sb.append("}");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ViewGroupHierarchyChildViewAddEvent)) {
            return false;
        }
        ViewGroupHierarchyChildViewAddEvent viewGroupHierarchyChildViewAddEvent = (ViewGroupHierarchyChildViewAddEvent) obj;
        return this.IsEnabledMessageCompanion.equals(viewGroupHierarchyChildViewAddEvent.IsEnabledMessageCompanion()) && this.ColorUtilsCompanion.equals(viewGroupHierarchyChildViewAddEvent.ColorUtils());
    }

    public final int hashCode() {
        return ((this.IsEnabledMessageCompanion.hashCode() ^ 1000003) * 1000003) ^ this.ColorUtilsCompanion.hashCode();
    }

    @Override // com.jakewharton.rxbinding2.view.ViewGroupHierarchyChangeEvent
    public final ViewGroup IsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // com.jakewharton.rxbinding2.view.ViewGroupHierarchyChangeEvent
    public final View ColorUtils() {
        return this.ColorUtilsCompanion;
    }
}
