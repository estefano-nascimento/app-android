package com.jakewharton.rxbinding2.support.v4.view;

import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: classes10.dex */
final class AutoValue_ViewPagerPageScrollEvent extends ViewPagerPageScrollEvent {
    private final int ColorUtils;
    private final int ColorUtilsCompanion;
    private final float FlutterError;
    private final ViewPager IsEnabledMessage;

    AutoValue_ViewPagerPageScrollEvent(ViewPager viewPager, int i, float f, int i2) {
        if (viewPager == null) {
            throw new NullPointerException("Null viewPager");
        }
        this.IsEnabledMessage = viewPager;
        this.ColorUtilsCompanion = i;
        this.FlutterError = f;
        this.ColorUtils = i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ViewPagerPageScrollEvent{viewPager=");
        sb.append(this.IsEnabledMessage);
        sb.append(", position=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", positionOffset=");
        sb.append(this.FlutterError);
        sb.append(", positionOffsetPixels=");
        sb.append(this.ColorUtils);
        sb.append("}");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ViewPagerPageScrollEvent)) {
            return false;
        }
        ViewPagerPageScrollEvent viewPagerPageScrollEvent = (ViewPagerPageScrollEvent) obj;
        return this.IsEnabledMessage.equals(viewPagerPageScrollEvent.FlutterError()) && this.ColorUtilsCompanion == viewPagerPageScrollEvent.IsEnabledMessageCompanion() && Float.floatToIntBits(this.FlutterError) == Float.floatToIntBits(viewPagerPageScrollEvent.IsEnabledMessage()) && this.ColorUtils == viewPagerPageScrollEvent.ColorUtils();
    }

    public final int hashCode() {
        int iHashCode = this.IsEnabledMessage.hashCode();
        return ((((((iHashCode ^ 1000003) * 1000003) ^ this.ColorUtilsCompanion) * 1000003) ^ Float.floatToIntBits(this.FlutterError)) * 1000003) ^ this.ColorUtils;
    }

    @Override // com.jakewharton.rxbinding2.support.v4.view.ViewPagerPageScrollEvent
    public final ViewPager FlutterError() {
        return this.IsEnabledMessage;
    }

    @Override // com.jakewharton.rxbinding2.support.v4.view.ViewPagerPageScrollEvent
    public final int ColorUtils() {
        return this.ColorUtils;
    }

    @Override // com.jakewharton.rxbinding2.support.v4.view.ViewPagerPageScrollEvent
    public final float IsEnabledMessage() {
        return this.FlutterError;
    }

    @Override // com.jakewharton.rxbinding2.support.v4.view.ViewPagerPageScrollEvent
    public final int IsEnabledMessageCompanion() {
        return this.ColorUtilsCompanion;
    }
}
