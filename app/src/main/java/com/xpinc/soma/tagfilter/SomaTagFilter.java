package com.xpinc.soma.tagfilter;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.ViewParent;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b3\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010R*\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00068\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R*\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R*\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R*\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0013\u001a\u0004\b\u001f\u0010\u0015\"\u0004\b \u0010\u0017R*\u0010!\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0013\u001a\u0004\b\"\u0010\u0015\"\u0004\b#\u0010\u0017R*\u0010$\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0013\u001a\u0004\b%\u0010\u0015\"\u0004\b&\u0010\u0017R*\u0010'\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010\u0013\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010\u0017R*\u0010*\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010\u0013\u001a\u0004\b+\u0010\u0015\"\u0004\b,\u0010\u0017R*\u0010-\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010\u0013\u001a\u0004\b.\u0010\u0015\"\u0004\b/\u0010\u0017R*\u00100\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b0\u0010\u0013\u001a\u0004\b1\u0010\u0015\"\u0004\b2\u0010\u0017R*\u00103\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b3\u0010\u0013\u001a\u0004\b4\u0010\u0015\"\u0004\b5\u0010\u0017R*\u00106\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b6\u0010\u0013\u001a\u0004\b7\u0010\u0015\"\u0004\b8\u0010\u0017R*\u00109\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b9\u0010\u0013\u001a\u0004\b:\u0010\u0015\"\u0004\b;\u0010\u0017R*\u0010<\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b<\u0010\u0013\u001a\u0004\b=\u0010\u0015\"\u0004\b>\u0010\u0017R*\u0010?\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b?\u0010\u0013\u001a\u0004\b@\u0010\u0015\"\u0004\bA\u0010\u0017"}, d2 = {"Lcom/xpinc/soma/tagfilter/SomaTagFilter;", "Lcom/google/android/material/chip/Chip;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "onAttachedToWindow", "()V", "Landroid/content/res/ColorStateList;", "ColorUtils", "(III)Landroid/content/res/ColorStateList;", "value", "chipStrokeColorEnabledUnselected", "I", "getChipStrokeColorEnabledUnselected", "()I", "setChipStrokeColorEnabledUnselected", "(I)V", "chipStrokeColorEnabledSelected", "getChipStrokeColorEnabledSelected", "setChipStrokeColorEnabledSelected", "chipStrokeColorDisabled", "getChipStrokeColorDisabled", "setChipStrokeColorDisabled", "chipBackgroundColorEnabledUnselected", "getChipBackgroundColorEnabledUnselected", "setChipBackgroundColorEnabledUnselected", "chipBackgroundColorEnabledSelected", "getChipBackgroundColorEnabledSelected", "setChipBackgroundColorEnabledSelected", "chipBackgroundColorDisabled", "getChipBackgroundColorDisabled", "setChipBackgroundColorDisabled", "textColorEnabledUnselected", "getTextColorEnabledUnselected", "setTextColorEnabledUnselected", "textColorEnabledSelected", "getTextColorEnabledSelected", "setTextColorEnabledSelected", "textColorDisabled", "getTextColorDisabled", "setTextColorDisabled", "chipRippleColorEnabledUnselected", "getChipRippleColorEnabledUnselected", "setChipRippleColorEnabledUnselected", "chipRippleColorEnabledSelected", "getChipRippleColorEnabledSelected", "setChipRippleColorEnabledSelected", "chipRippleColorDisabled", "getChipRippleColorDisabled", "setChipRippleColorDisabled", "chipIconColorEnabledUnselected", "getChipIconColorEnabledUnselected", "setChipIconColorEnabledUnselected", "chipIconColorEnabledSelected", "getChipIconColorEnabledSelected", "setChipIconColorEnabledSelected", "chipIconColorDisabled", "getChipIconColorDisabled", "setChipIconColorDisabled"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaTagFilter extends Chip {
    private int chipBackgroundColorDisabled;
    private int chipBackgroundColorEnabledSelected;
    private int chipBackgroundColorEnabledUnselected;
    private int chipIconColorDisabled;
    private int chipIconColorEnabledSelected;
    private int chipIconColorEnabledUnselected;
    private int chipRippleColorDisabled;
    private int chipRippleColorEnabledSelected;
    private int chipRippleColorEnabledUnselected;
    private int chipStrokeColorDisabled;
    private int chipStrokeColorEnabledSelected;
    private int chipStrokeColorEnabledUnselected;
    private int textColorDisabled;
    private int textColorEnabledSelected;
    private int textColorEnabledUnselected;

    public /* synthetic */ SomaTagFilter(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.ColorUtilsCompanion : i, (i3 & 8) != 0 ? R.style.IsEnabledMessage : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaTagFilter(Context context, AttributeSet attributeSet, int i, int i2) {
        super(new ContextThemeWrapper(context, i2), attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.IMediaControllerCallbackStub, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setChipStrokeColorEnabledUnselected(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatTransportControlsApi21, 0));
        setChipStrokeColorEnabledSelected(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatMediaControllerImplBase, 0));
        setChipStrokeColorDisabled(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatMediaControllerImplApi29, 0));
        setChipBackgroundColorEnabledUnselected(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatCallbackStubCompat, 0));
        setChipBackgroundColorEnabledSelected(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompat, 0));
        setChipBackgroundColorDisabled(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatCallbackMediaControllerCallbackApi21, 0));
        setTextColorEnabledUnselected(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatTransportControlsApi24, 0));
        setTextColorEnabledSelected(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatTransportControlsApi23, 0));
        setTextColorDisabled(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatTransportControlsBase, 0));
        setChipRippleColorEnabledUnselected(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatPlaybackInfo, 0));
        setChipRippleColorEnabledSelected(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatTransportControls, 0));
        setChipRippleColorDisabled(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatMediaControllerImpl, 0));
        setChipIconColorEnabledUnselected(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraBinderRequestResultReceiver, 0));
        setChipIconColorEnabledSelected(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatMediaControllerImplApi21, 0));
        setChipIconColorDisabled(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraCallback, 0));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setChipStrokeColorEnabledUnselected(int i) {
        this.chipStrokeColorEnabledUnselected = i;
        setChipStrokeColor(ColorUtils(this.chipStrokeColorEnabledSelected, i, this.chipStrokeColorDisabled));
    }

    public final void setChipStrokeColorEnabledSelected(int i) {
        this.chipStrokeColorEnabledSelected = i;
        setChipStrokeColor(ColorUtils(i, this.chipStrokeColorEnabledUnselected, this.chipStrokeColorDisabled));
    }

    public final void setChipStrokeColorDisabled(int i) {
        this.chipStrokeColorDisabled = i;
        setChipStrokeColor(ColorUtils(this.chipStrokeColorEnabledSelected, this.chipStrokeColorEnabledUnselected, i));
    }

    public final void setChipBackgroundColorEnabledUnselected(int i) {
        this.chipBackgroundColorEnabledUnselected = i;
        setChipBackgroundColor(ColorUtils(this.chipBackgroundColorEnabledSelected, i, this.chipBackgroundColorDisabled));
    }

    public final void setChipBackgroundColorEnabledSelected(int i) {
        this.chipBackgroundColorEnabledSelected = i;
        setChipBackgroundColor(ColorUtils(i, this.chipBackgroundColorEnabledUnselected, this.chipBackgroundColorDisabled));
    }

    public final void setChipBackgroundColorDisabled(int i) {
        this.chipBackgroundColorDisabled = i;
        setChipBackgroundColor(ColorUtils(this.chipBackgroundColorEnabledSelected, this.chipBackgroundColorEnabledUnselected, i));
    }

    public final void setTextColorEnabledUnselected(int i) {
        this.textColorEnabledUnselected = i;
        setTextColor(ColorUtils(this.textColorEnabledSelected, i, this.textColorDisabled));
    }

    public final void setTextColorEnabledSelected(int i) {
        this.textColorEnabledSelected = i;
        setTextColor(ColorUtils(i, this.textColorEnabledUnselected, this.textColorDisabled));
    }

    public final void setTextColorDisabled(int i) {
        this.textColorDisabled = i;
        setTextColor(ColorUtils(this.textColorEnabledSelected, this.textColorEnabledUnselected, i));
    }

    public final void setChipRippleColorEnabledUnselected(int i) {
        this.chipRippleColorEnabledUnselected = i;
        setRippleColor(ColorUtils(this.chipRippleColorEnabledSelected, i, this.chipRippleColorDisabled));
    }

    public final void setChipRippleColorEnabledSelected(int i) {
        this.chipRippleColorEnabledSelected = i;
        setRippleColor(ColorUtils(i, this.chipRippleColorEnabledUnselected, this.chipRippleColorDisabled));
    }

    public final void setChipRippleColorDisabled(int i) {
        this.chipRippleColorDisabled = i;
        setRippleColor(ColorUtils(this.chipRippleColorEnabledSelected, this.chipRippleColorEnabledUnselected, i));
    }

    public final void setChipIconColorEnabledUnselected(int i) {
        this.chipIconColorEnabledUnselected = i;
        setChipIconTint(ColorUtils(this.chipIconColorEnabledSelected, i, this.chipIconColorDisabled));
    }

    public final void setChipIconColorEnabledSelected(int i) {
        this.chipIconColorEnabledSelected = i;
        setChipIconTint(ColorUtils(i, this.chipIconColorEnabledUnselected, this.chipIconColorDisabled));
    }

    public final void setChipIconColorDisabled(int i) {
        this.chipIconColorDisabled = i;
        setChipIconTint(ColorUtils(this.chipIconColorEnabledSelected, this.chipIconColorEnabledUnselected, i));
    }

    @Override // com.google.android.material.chip.Chip, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        ChipGroup chipGroup = parent instanceof ChipGroup ? (ChipGroup) parent : null;
        setCheckedIconVisible(chipGroup != null ? !chipGroup.isSingleSelection() : isCheckedIconVisible());
    }

    private static ColorStateList ColorUtils(int p0, int p1, int p2) {
        return new ColorStateList(new int[][]{new int[]{-16842912, android.R.attr.state_enabled}, new int[]{android.R.attr.state_checked, android.R.attr.state_enabled}, new int[]{-16842910}}, new int[]{p1, p0, p2});
    }

    public final int getTextColorEnabledUnselected() {
        return this.textColorEnabledUnselected;
    }

    public final int getTextColorEnabledSelected() {
        return this.textColorEnabledSelected;
    }

    public final int getTextColorDisabled() {
        return this.textColorDisabled;
    }

    public final int getChipStrokeColorEnabledUnselected() {
        return this.chipStrokeColorEnabledUnselected;
    }

    public final int getChipStrokeColorEnabledSelected() {
        return this.chipStrokeColorEnabledSelected;
    }

    public final int getChipStrokeColorDisabled() {
        return this.chipStrokeColorDisabled;
    }

    public final int getChipRippleColorEnabledUnselected() {
        return this.chipRippleColorEnabledUnselected;
    }

    public final int getChipRippleColorEnabledSelected() {
        return this.chipRippleColorEnabledSelected;
    }

    public final int getChipRippleColorDisabled() {
        return this.chipRippleColorDisabled;
    }

    public final int getChipIconColorEnabledUnselected() {
        return this.chipIconColorEnabledUnselected;
    }

    public final int getChipIconColorEnabledSelected() {
        return this.chipIconColorEnabledSelected;
    }

    public final int getChipIconColorDisabled() {
        return this.chipIconColorDisabled;
    }

    public final int getChipBackgroundColorEnabledUnselected() {
        return this.chipBackgroundColorEnabledUnselected;
    }

    public final int getChipBackgroundColorEnabledSelected() {
        return this.chipBackgroundColorEnabledSelected;
    }

    public final int getChipBackgroundColorDisabled() {
        return this.chipBackgroundColorDisabled;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaTagFilter(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaTagFilter(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaTagFilter(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
