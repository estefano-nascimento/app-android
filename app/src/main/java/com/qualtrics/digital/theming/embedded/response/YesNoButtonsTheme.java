package com.qualtrics.digital.theming.embedded.response;

import com.appsamurai.storyly.util.ui.blur.c;
import com.qualtrics.digital.R;
import com.qualtrics.digital.ThemingUtils;
import com.qualtrics.digital.theming.fonts.FontTheme;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0011J\u0015\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u0011J\u0015\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0011J\u0010\u0010\u0017\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J`\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010&R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010&R\u0017\u0010\u0007\u001a\u00020\u00068\u0007¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u0018R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b,\u0010&R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b-\u0010&R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b.\u0010&R\u001a\u0010\u000b\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b/\u0010*\u001a\u0004\b0\u0010\u0018"}, d2 = {"Lcom/qualtrics/digital/theming/embedded/response/YesNoButtonsTheme;", "", "", "yesButtonTextColor", "yesButtonBorderColor", "yesButtonFillColor", "Lcom/qualtrics/digital/theming/fonts/FontTheme;", "yesButtonFont", "noButtonTextColor", "noButtonBorderColor", "noButtonFillColor", "noButtonFont", "<init>", "(IIILcom/qualtrics/digital/theming/fonts/FontTheme;IIILcom/qualtrics/digital/theming/fonts/FontTheme;)V", "Lcom/qualtrics/digital/ThemingUtils;", "themingUtils", "getYesButtonTextColor", "(Lcom/qualtrics/digital/ThemingUtils;)I", "getYesButtonBorderColor", "getYesButtonFillColor", "getNoButtonTextColor", "getNoButtonBorderColor", "getNoButtonFillColor", "component4", "()Lcom/qualtrics/digital/theming/fonts/FontTheme;", "component8", "copy", "(IIILcom/qualtrics/digital/theming/fonts/FontTheme;IIILcom/qualtrics/digital/theming/fonts/FontTheme;)Lcom/qualtrics/digital/theming/embedded/response/YesNoButtonsTheme;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", c.c, "d", "Lcom/qualtrics/digital/theming/fonts/FontTheme;", "getYesButtonFont", "e", "f", "g", "h", "getNoButtonFont"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final /* data */ class YesNoButtonsTheme {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int yesButtonTextColor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int yesButtonBorderColor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int yesButtonFillColor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final FontTheme yesButtonFont;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final int noButtonTextColor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final int noButtonBorderColor;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final int noButtonFillColor;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final FontTheme noButtonFont;

    public YesNoButtonsTheme() {
        this(0, 0, 0, null, 0, 0, 0, null, 255, null);
    }

    public final int getNoButtonBorderColor(ThemingUtils themingUtils) {
        Intrinsics.checkNotNullParameter(themingUtils, "");
        return themingUtils.getColorByResource(this.noButtonBorderColor);
    }

    public final int getNoButtonFillColor(ThemingUtils themingUtils) {
        Intrinsics.checkNotNullParameter(themingUtils, "");
        return themingUtils.getColorByResource(this.noButtonFillColor);
    }

    public final int getNoButtonTextColor(ThemingUtils themingUtils) {
        Intrinsics.checkNotNullParameter(themingUtils, "");
        return themingUtils.getColorByResource(this.noButtonTextColor);
    }

    public final int getYesButtonBorderColor(ThemingUtils themingUtils) {
        Intrinsics.checkNotNullParameter(themingUtils, "");
        return themingUtils.getColorByResource(this.yesButtonBorderColor);
    }

    public final int getYesButtonFillColor(ThemingUtils themingUtils) {
        Intrinsics.checkNotNullParameter(themingUtils, "");
        return themingUtils.getColorByResource(this.yesButtonFillColor);
    }

    public final int getYesButtonTextColor(ThemingUtils themingUtils) {
        Intrinsics.checkNotNullParameter(themingUtils, "");
        return themingUtils.getColorByResource(this.yesButtonTextColor);
    }

    public YesNoButtonsTheme(int i, int i2, int i3, FontTheme fontTheme, int i4, int i5, int i6, FontTheme fontTheme2) {
        Intrinsics.checkNotNullParameter(fontTheme, "");
        Intrinsics.checkNotNullParameter(fontTheme2, "");
        this.yesButtonTextColor = i;
        this.yesButtonBorderColor = i2;
        this.yesButtonFillColor = i3;
        this.yesButtonFont = fontTheme;
        this.noButtonTextColor = i4;
        this.noButtonBorderColor = i5;
        this.noButtonFillColor = i6;
        this.noButtonFont = fontTheme2;
    }

    public /* synthetic */ YesNoButtonsTheme(int i, int i2, int i3, FontTheme fontTheme, int i4, int i5, int i6, FontTheme fontTheme2, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? R.color.qualtricsDefaultButton : i, (i7 & 2) != 0 ? R.color.qualtricsDefaultButton : i2, (i7 & 4) != 0 ? R.color.qualtricsDefaultBackground : i3, (i7 & 8) != 0 ? new FontTheme(0, 16, 1, null) : fontTheme, (i7 & 16) != 0 ? R.color.qualtricsDefaultButton : i4, (i7 & 32) != 0 ? R.color.qualtricsDefaultButton : i5, (i7 & 64) != 0 ? R.color.qualtricsDefaultBackground : i6, (i7 & 128) != 0 ? new FontTheme(0, 16, 1, null) : fontTheme2);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("YesNoButtonsTheme(yesButtonTextColor=");
        sb.append(this.yesButtonTextColor);
        sb.append(", yesButtonBorderColor=");
        sb.append(this.yesButtonBorderColor);
        sb.append(", yesButtonFillColor=");
        sb.append(this.yesButtonFillColor);
        sb.append(", yesButtonFont=");
        sb.append(this.yesButtonFont);
        sb.append(", noButtonTextColor=");
        sb.append(this.noButtonTextColor);
        sb.append(", noButtonBorderColor=");
        sb.append(this.noButtonBorderColor);
        sb.append(", noButtonFillColor=");
        sb.append(this.noButtonFillColor);
        sb.append(", noButtonFont=");
        sb.append(this.noButtonFont);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (((((((((((((this.yesButtonTextColor * 31) + this.yesButtonBorderColor) * 31) + this.yesButtonFillColor) * 31) + this.yesButtonFont.hashCode()) * 31) + this.noButtonTextColor) * 31) + this.noButtonBorderColor) * 31) + this.noButtonFillColor) * 31) + this.noButtonFont.hashCode();
    }

    public final FontTheme getYesButtonFont() {
        return this.yesButtonFont;
    }

    public final FontTheme getNoButtonFont() {
        return this.noButtonFont;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof YesNoButtonsTheme)) {
            return false;
        }
        YesNoButtonsTheme yesNoButtonsTheme = (YesNoButtonsTheme) other;
        return this.yesButtonTextColor == yesNoButtonsTheme.yesButtonTextColor && this.yesButtonBorderColor == yesNoButtonsTheme.yesButtonBorderColor && this.yesButtonFillColor == yesNoButtonsTheme.yesButtonFillColor && Intrinsics.areEqual(this.yesButtonFont, yesNoButtonsTheme.yesButtonFont) && this.noButtonTextColor == yesNoButtonsTheme.noButtonTextColor && this.noButtonBorderColor == yesNoButtonsTheme.noButtonBorderColor && this.noButtonFillColor == yesNoButtonsTheme.noButtonFillColor && Intrinsics.areEqual(this.noButtonFont, yesNoButtonsTheme.noButtonFont);
    }

    public final YesNoButtonsTheme copy(int yesButtonTextColor, int yesButtonBorderColor, int yesButtonFillColor, FontTheme yesButtonFont, int noButtonTextColor, int noButtonBorderColor, int noButtonFillColor, FontTheme noButtonFont) {
        Intrinsics.checkNotNullParameter(yesButtonFont, "");
        Intrinsics.checkNotNullParameter(noButtonFont, "");
        return new YesNoButtonsTheme(yesButtonTextColor, yesButtonBorderColor, yesButtonFillColor, yesButtonFont, noButtonTextColor, noButtonBorderColor, noButtonFillColor, noButtonFont);
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final FontTheme getNoButtonFont() {
        return this.noButtonFont;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final FontTheme getYesButtonFont() {
        return this.yesButtonFont;
    }
}
