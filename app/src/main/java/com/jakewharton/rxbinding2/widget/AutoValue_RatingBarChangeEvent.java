package com.jakewharton.rxbinding2.widget;

import android.widget.RatingBar;

/* JADX INFO: loaded from: classes10.dex */
final class AutoValue_RatingBarChangeEvent extends RatingBarChangeEvent {
    private final boolean ColorUtils;
    private final float ColorUtilsCompanion;
    private final RatingBar IsEnabledMessageCompanion;

    AutoValue_RatingBarChangeEvent(RatingBar ratingBar, float f, boolean z) {
        if (ratingBar == null) {
            throw new NullPointerException("Null view");
        }
        this.IsEnabledMessageCompanion = ratingBar;
        this.ColorUtilsCompanion = f;
        this.ColorUtils = z;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RatingBarChangeEvent{view=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", rating=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", fromUser=");
        sb.append(this.ColorUtils);
        sb.append("}");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RatingBarChangeEvent)) {
            return false;
        }
        RatingBarChangeEvent ratingBarChangeEvent = (RatingBarChangeEvent) obj;
        return this.IsEnabledMessageCompanion.equals(ratingBarChangeEvent.FlutterError()) && Float.floatToIntBits(this.ColorUtilsCompanion) == Float.floatToIntBits(ratingBarChangeEvent.IsEnabledMessage()) && this.ColorUtils == ratingBarChangeEvent.IsEnabledMessageCompanion();
    }

    public final int hashCode() {
        int iHashCode = this.IsEnabledMessageCompanion.hashCode();
        return ((((iHashCode ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.ColorUtilsCompanion)) * 1000003) ^ (this.ColorUtils ? 1231 : 1237);
    }

    @Override // com.jakewharton.rxbinding2.widget.RatingBarChangeEvent
    public final RatingBar FlutterError() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // com.jakewharton.rxbinding2.widget.RatingBarChangeEvent
    public final float IsEnabledMessage() {
        return this.ColorUtilsCompanion;
    }

    @Override // com.jakewharton.rxbinding2.widget.RatingBarChangeEvent
    public final boolean IsEnabledMessageCompanion() {
        return this.ColorUtils;
    }
}
