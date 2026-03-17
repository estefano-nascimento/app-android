package com.qualtrics.digital.theming.embedded;

import com.appsamurai.storyly.util.ui.blur.c;
import com.qualtrics.digital.R;
import com.qualtrics.digital.ThemingUtils;
import com.qualtrics.digital.theming.fonts.FontTheme;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J8\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\"\u0010!R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b#\u0010!"}, d2 = {"Lcom/qualtrics/digital/theming/embedded/RadioButtonsTheme;", "", "Lcom/qualtrics/digital/theming/fonts/FontTheme;", "textFont", "", "selectedCircleColor", "selectedBackgroundColor", "unselectedCircleColor", "<init>", "(Lcom/qualtrics/digital/theming/fonts/FontTheme;III)V", "Lcom/qualtrics/digital/ThemingUtils;", "themingUtils", "getUnselectedCircleColor", "(Lcom/qualtrics/digital/ThemingUtils;)I", "getSelectedBackgroundColor", "getSelectedCircleColor", "component1", "()Lcom/qualtrics/digital/theming/fonts/FontTheme;", "copy", "(Lcom/qualtrics/digital/theming/fonts/FontTheme;III)Lcom/qualtrics/digital/theming/embedded/RadioButtonsTheme;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/qualtrics/digital/theming/fonts/FontTheme;", "getTextFont", "b", "I", c.c, "d"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final /* data */ class RadioButtonsTheme {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final FontTheme textFont;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int selectedCircleColor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int selectedBackgroundColor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int unselectedCircleColor;

    public RadioButtonsTheme() {
        this(null, 0, 0, 0, 15, null);
    }

    public final int getSelectedBackgroundColor(ThemingUtils themingUtils) {
        Intrinsics.checkNotNullParameter(themingUtils, "");
        return themingUtils.getColorByResource(this.selectedBackgroundColor);
    }

    public final int getSelectedCircleColor(ThemingUtils themingUtils) {
        Intrinsics.checkNotNullParameter(themingUtils, "");
        return themingUtils.getColorByResource(this.selectedCircleColor);
    }

    public final int getUnselectedCircleColor(ThemingUtils themingUtils) {
        Intrinsics.checkNotNullParameter(themingUtils, "");
        return themingUtils.getColorByResource(this.unselectedCircleColor);
    }

    public RadioButtonsTheme(FontTheme fontTheme, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(fontTheme, "");
        this.textFont = fontTheme;
        this.selectedCircleColor = i;
        this.selectedBackgroundColor = i2;
        this.unselectedCircleColor = i3;
    }

    public /* synthetic */ RadioButtonsTheme(FontTheme fontTheme, int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? new FontTheme(0, 18, 1, null) : fontTheme, (i4 & 2) != 0 ? R.color.qualtricsDefaultMultipleChoiceSelection : i, (i4 & 4) != 0 ? R.color.qualtricsDefaultMultipleChoiceSelectionBackground : i2, (i4 & 8) != 0 ? R.color.qualtricsDefaultMultipleChoiceUnselectedCircle : i3);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RadioButtonsTheme(textFont=");
        sb.append(this.textFont);
        sb.append(", selectedCircleColor=");
        sb.append(this.selectedCircleColor);
        sb.append(", selectedBackgroundColor=");
        sb.append(this.selectedBackgroundColor);
        sb.append(", unselectedCircleColor=");
        sb.append(this.unselectedCircleColor);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (((((this.textFont.hashCode() * 31) + this.selectedCircleColor) * 31) + this.selectedBackgroundColor) * 31) + this.unselectedCircleColor;
    }

    public final FontTheme getTextFont() {
        return this.textFont;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RadioButtonsTheme)) {
            return false;
        }
        RadioButtonsTheme radioButtonsTheme = (RadioButtonsTheme) other;
        return Intrinsics.areEqual(this.textFont, radioButtonsTheme.textFont) && this.selectedCircleColor == radioButtonsTheme.selectedCircleColor && this.selectedBackgroundColor == radioButtonsTheme.selectedBackgroundColor && this.unselectedCircleColor == radioButtonsTheme.unselectedCircleColor;
    }

    public final RadioButtonsTheme copy(FontTheme textFont, int selectedCircleColor, int selectedBackgroundColor, int unselectedCircleColor) {
        Intrinsics.checkNotNullParameter(textFont, "");
        return new RadioButtonsTheme(textFont, selectedCircleColor, selectedBackgroundColor, unselectedCircleColor);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FontTheme getTextFont() {
        return this.textFont;
    }

    public static /* synthetic */ RadioButtonsTheme copy$default(RadioButtonsTheme radioButtonsTheme, FontTheme fontTheme, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            fontTheme = radioButtonsTheme.textFont;
        }
        if ((i4 & 2) != 0) {
            i = radioButtonsTheme.selectedCircleColor;
        }
        if ((i4 & 4) != 0) {
            i2 = radioButtonsTheme.selectedBackgroundColor;
        }
        if ((i4 & 8) != 0) {
            i3 = radioButtonsTheme.unselectedCircleColor;
        }
        return radioButtonsTheme.copy(fontTheme, i, i2, i3);
    }
}
