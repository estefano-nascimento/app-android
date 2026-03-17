package com.qualtrics.digital.theming.prompt;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.appsamurai.storyly.util.ui.blur.c;
import com.qualtrics.digital.R;
import com.qualtrics.digital.ThemingUtils;
import com.qualtrics.digital.theming.fonts.FontTheme;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0013J\u0015\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0017\u0010\u0013J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0019J\u0010\u0010\u001e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001cJ\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0019J\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0019J\u0010\u0010!\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b#\u0010\"Jj\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010'\u001a\u00020&HÖ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b)\u0010\u0019J\u001a\u0010,\u001a\u00020+2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b,\u0010-R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b\u0012\u0010\u0019R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b0\u0010/\u001a\u0004\b\u0014\u0010\u0019R\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u0010\u001cR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b4\u0010/\u001a\u0004\b\u0015\u0010\u0019R\u001a\u0010\b\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b5\u00102\u001a\u0004\b6\u0010\u001cR\u001a\u0010\t\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b7\u0010/\u001a\u0004\b\u0016\u0010\u0019R\u001a\u0010\n\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b8\u0010/\u001a\u0004\b\u0017\u0010\u0019R\u001a\u0010\f\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010\"R\u001a\u0010\r\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b<\u0010:\u001a\u0004\b=\u0010\""}, d2 = {"Lcom/qualtrics/digital/theming/prompt/MobileAppPromptTheme;", "", "", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "headlineTextColor", "Lcom/qualtrics/digital/theming/fonts/FontTheme;", "headlineFont", "descriptionTextColor", "descriptionFont", "closeButtonColor", "closeButtonBackgroundColor", "Lcom/qualtrics/digital/theming/prompt/ButtonTheme;", "buttonOneTheme", "buttonTwoTheme", "<init>", "(IILcom/qualtrics/digital/theming/fonts/FontTheme;ILcom/qualtrics/digital/theming/fonts/FontTheme;IILcom/qualtrics/digital/theming/prompt/ButtonTheme;Lcom/qualtrics/digital/theming/prompt/ButtonTheme;)V", "Lcom/qualtrics/digital/ThemingUtils;", "themingUtils", "getBackgroundColor", "(Lcom/qualtrics/digital/ThemingUtils;)I", "getHeadlineTextColor", "getDescriptionTextColor", "getCloseButtonColor", "getCloseButtonBackgroundColor", "component1", "()I", "component2", "component3", "()Lcom/qualtrics/digital/theming/fonts/FontTheme;", "component4", "component5", "component6", "component7", "component8", "()Lcom/qualtrics/digital/theming/prompt/ButtonTheme;", "component9", "copy", "(IILcom/qualtrics/digital/theming/fonts/FontTheme;ILcom/qualtrics/digital/theming/fonts/FontTheme;IILcom/qualtrics/digital/theming/prompt/ButtonTheme;Lcom/qualtrics/digital/theming/prompt/ButtonTheme;)Lcom/qualtrics/digital/theming/prompt/MobileAppPromptTheme;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", c.c, "Lcom/qualtrics/digital/theming/fonts/FontTheme;", "getHeadlineFont", "d", "e", "getDescriptionFont", "f", "g", "h", "Lcom/qualtrics/digital/theming/prompt/ButtonTheme;", "getButtonOneTheme", "i", "getButtonTwoTheme"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final /* data */ class MobileAppPromptTheme {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int backgroundColor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int headlineTextColor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final FontTheme headlineFont;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int descriptionTextColor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final FontTheme descriptionFont;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final int closeButtonColor;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final int closeButtonBackgroundColor;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final ButtonTheme buttonOneTheme;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final ButtonTheme buttonTwoTheme;

    public MobileAppPromptTheme() {
        this(0, 0, null, 0, null, 0, 0, null, null, 511, null);
    }

    public MobileAppPromptTheme(int i, int i2, FontTheme fontTheme, int i3, FontTheme fontTheme2, int i4, int i5, ButtonTheme buttonTheme, ButtonTheme buttonTheme2) {
        Intrinsics.checkNotNullParameter(fontTheme, "");
        Intrinsics.checkNotNullParameter(fontTheme2, "");
        Intrinsics.checkNotNullParameter(buttonTheme, "");
        Intrinsics.checkNotNullParameter(buttonTheme2, "");
        this.backgroundColor = i;
        this.headlineTextColor = i2;
        this.headlineFont = fontTheme;
        this.descriptionTextColor = i3;
        this.descriptionFont = fontTheme2;
        this.closeButtonColor = i4;
        this.closeButtonBackgroundColor = i5;
        this.buttonOneTheme = buttonTheme;
        this.buttonTwoTheme = buttonTheme2;
    }

    public final int getBackgroundColor(ThemingUtils themingUtils) {
        Intrinsics.checkNotNullParameter(themingUtils, "");
        return themingUtils.getColorByResource(this.backgroundColor);
    }

    public final int getCloseButtonBackgroundColor(ThemingUtils themingUtils) {
        Intrinsics.checkNotNullParameter(themingUtils, "");
        return themingUtils.getColorByResource(this.closeButtonBackgroundColor);
    }

    public final int getCloseButtonColor(ThemingUtils themingUtils) {
        Intrinsics.checkNotNullParameter(themingUtils, "");
        return themingUtils.getColorByResource(this.closeButtonColor);
    }

    public final int getDescriptionTextColor(ThemingUtils themingUtils) {
        Intrinsics.checkNotNullParameter(themingUtils, "");
        return themingUtils.getColorByResource(this.descriptionTextColor);
    }

    public final int getHeadlineTextColor(ThemingUtils themingUtils) {
        Intrinsics.checkNotNullParameter(themingUtils, "");
        return themingUtils.getColorByResource(this.headlineTextColor);
    }

    public /* synthetic */ MobileAppPromptTheme(int i, int i2, FontTheme fontTheme, int i3, FontTheme fontTheme2, int i4, int i5, ButtonTheme buttonTheme, ButtonTheme buttonTheme2, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        ButtonTheme buttonTheme3;
        ButtonTheme buttonTheme4;
        int i7 = (i6 & 1) != 0 ? R.color.qualtricsDefaultBackground : i;
        int i8 = (i6 & 2) != 0 ? R.color.qualtricsDefaultText : i2;
        FontTheme fontTheme3 = (i6 & 4) != 0 ? new FontTheme(0, 17, 1, null) : fontTheme;
        int i9 = (i6 & 8) != 0 ? R.color.qualtricsDefaultText : i3;
        FontTheme fontTheme4 = (i6 & 16) != 0 ? new FontTheme(0, 13, 1, null) : fontTheme2;
        int i10 = (i6 & 32) != 0 ? R.color.qualtricsDefaultCloseButton : i4;
        int i11 = (i6 & 64) != 0 ? R.color.transparent : i5;
        if ((i6 & 128) != 0) {
            int i12 = R.color.qualtricsDefaultButton;
            buttonTheme3 = new ButtonTheme(i12, null, R.color.white, i12, i12, 2, null);
        } else {
            buttonTheme3 = buttonTheme;
        }
        if ((i6 & 256) != 0) {
            int i13 = R.color.white;
            int i14 = R.color.qualtricsDefaultButton;
            buttonTheme4 = new ButtonTheme(i13, null, i14, i14, i14, 2, null);
        } else {
            buttonTheme4 = buttonTheme2;
        }
        this(i7, i8, fontTheme3, i9, fontTheme4, i10, i11, buttonTheme3, buttonTheme4);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MobileAppPromptTheme(backgroundColor=");
        sb.append(this.backgroundColor);
        sb.append(", headlineTextColor=");
        sb.append(this.headlineTextColor);
        sb.append(", headlineFont=");
        sb.append(this.headlineFont);
        sb.append(", descriptionTextColor=");
        sb.append(this.descriptionTextColor);
        sb.append(", descriptionFont=");
        sb.append(this.descriptionFont);
        sb.append(", closeButtonColor=");
        sb.append(this.closeButtonColor);
        sb.append(", closeButtonBackgroundColor=");
        sb.append(this.closeButtonBackgroundColor);
        sb.append(", buttonOneTheme=");
        sb.append(this.buttonOneTheme);
        sb.append(", buttonTwoTheme=");
        sb.append(this.buttonTwoTheme);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (((((((((((((((this.backgroundColor * 31) + this.headlineTextColor) * 31) + this.headlineFont.hashCode()) * 31) + this.descriptionTextColor) * 31) + this.descriptionFont.hashCode()) * 31) + this.closeButtonColor) * 31) + this.closeButtonBackgroundColor) * 31) + this.buttonOneTheme.hashCode()) * 31) + this.buttonTwoTheme.hashCode();
    }

    public final int getHeadlineTextColor() {
        return this.headlineTextColor;
    }

    public final FontTheme getHeadlineFont() {
        return this.headlineFont;
    }

    public final int getDescriptionTextColor() {
        return this.descriptionTextColor;
    }

    public final FontTheme getDescriptionFont() {
        return this.descriptionFont;
    }

    public final int getCloseButtonColor() {
        return this.closeButtonColor;
    }

    public final int getCloseButtonBackgroundColor() {
        return this.closeButtonBackgroundColor;
    }

    public final ButtonTheme getButtonTwoTheme() {
        return this.buttonTwoTheme;
    }

    public final ButtonTheme getButtonOneTheme() {
        return this.buttonOneTheme;
    }

    public final int getBackgroundColor() {
        return this.backgroundColor;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileAppPromptTheme)) {
            return false;
        }
        MobileAppPromptTheme mobileAppPromptTheme = (MobileAppPromptTheme) other;
        return this.backgroundColor == mobileAppPromptTheme.backgroundColor && this.headlineTextColor == mobileAppPromptTheme.headlineTextColor && Intrinsics.areEqual(this.headlineFont, mobileAppPromptTheme.headlineFont) && this.descriptionTextColor == mobileAppPromptTheme.descriptionTextColor && Intrinsics.areEqual(this.descriptionFont, mobileAppPromptTheme.descriptionFont) && this.closeButtonColor == mobileAppPromptTheme.closeButtonColor && this.closeButtonBackgroundColor == mobileAppPromptTheme.closeButtonBackgroundColor && Intrinsics.areEqual(this.buttonOneTheme, mobileAppPromptTheme.buttonOneTheme) && Intrinsics.areEqual(this.buttonTwoTheme, mobileAppPromptTheme.buttonTwoTheme);
    }

    public final MobileAppPromptTheme copy(int backgroundColor, int headlineTextColor, FontTheme headlineFont, int descriptionTextColor, FontTheme descriptionFont, int closeButtonColor, int closeButtonBackgroundColor, ButtonTheme buttonOneTheme, ButtonTheme buttonTwoTheme) {
        Intrinsics.checkNotNullParameter(headlineFont, "");
        Intrinsics.checkNotNullParameter(descriptionFont, "");
        Intrinsics.checkNotNullParameter(buttonOneTheme, "");
        Intrinsics.checkNotNullParameter(buttonTwoTheme, "");
        return new MobileAppPromptTheme(backgroundColor, headlineTextColor, headlineFont, descriptionTextColor, descriptionFont, closeButtonColor, closeButtonBackgroundColor, buttonOneTheme, buttonTwoTheme);
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final ButtonTheme getButtonTwoTheme() {
        return this.buttonTwoTheme;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ButtonTheme getButtonOneTheme() {
        return this.buttonOneTheme;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getCloseButtonBackgroundColor() {
        return this.closeButtonBackgroundColor;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getCloseButtonColor() {
        return this.closeButtonColor;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final FontTheme getDescriptionFont() {
        return this.descriptionFont;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getDescriptionTextColor() {
        return this.descriptionTextColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final FontTheme getHeadlineFont() {
        return this.headlineFont;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getHeadlineTextColor() {
        return this.headlineTextColor;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getBackgroundColor() {
        return this.backgroundColor;
    }
}
