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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u000eJ\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013JB\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b$\u0010 R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b%\u0010 R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b&\u0010 "}, d2 = {"Lcom/qualtrics/digital/theming/prompt/ButtonTheme;", "", "", "labelColor", "Lcom/qualtrics/digital/theming/fonts/FontTheme;", "font", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "borderColor", "linkColor", "<init>", "(ILcom/qualtrics/digital/theming/fonts/FontTheme;III)V", "Lcom/qualtrics/digital/ThemingUtils;", "themingUtils", "getLabelColor", "(Lcom/qualtrics/digital/ThemingUtils;)I", "getBackgroundColor", "getBorderColor", "getLinkColor", "component2", "()Lcom/qualtrics/digital/theming/fonts/FontTheme;", "copy", "(ILcom/qualtrics/digital/theming/fonts/FontTheme;III)Lcom/qualtrics/digital/theming/prompt/ButtonTheme;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "Lcom/qualtrics/digital/theming/fonts/FontTheme;", "getFont", c.c, "d", "e"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final /* data */ class ButtonTheme {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int labelColor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final FontTheme font;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int backgroundColor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int borderColor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final int linkColor;

    public ButtonTheme() {
        this(0, null, 0, 0, 0, 31, null);
    }

    public final int getBackgroundColor(ThemingUtils themingUtils) {
        Intrinsics.checkNotNullParameter(themingUtils, "");
        return themingUtils.getColorByResource(this.backgroundColor);
    }

    public final int getBorderColor(ThemingUtils themingUtils) {
        Intrinsics.checkNotNullParameter(themingUtils, "");
        return themingUtils.getColorByResource(this.borderColor);
    }

    public final int getLabelColor(ThemingUtils themingUtils) {
        Intrinsics.checkNotNullParameter(themingUtils, "");
        return themingUtils.getColorByResource(this.labelColor);
    }

    public final int getLinkColor(ThemingUtils themingUtils) {
        Intrinsics.checkNotNullParameter(themingUtils, "");
        return themingUtils.getColorByResource(this.linkColor);
    }

    public ButtonTheme(int i, FontTheme fontTheme, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(fontTheme, "");
        this.labelColor = i;
        this.font = fontTheme;
        this.backgroundColor = i2;
        this.borderColor = i3;
        this.linkColor = i4;
    }

    public /* synthetic */ ButtonTheme(int i, FontTheme fontTheme, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? R.color.qualtricsDefaultButton : i, (i5 & 2) != 0 ? new FontTheme(0, 18, 1, null) : fontTheme, (i5 & 4) != 0 ? R.color.white : i2, (i5 & 8) != 0 ? R.color.qualtricsDefaultButton : i3, (i5 & 16) != 0 ? R.color.qualtricsDefaultButton : i4);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ButtonTheme(labelColor=");
        sb.append(this.labelColor);
        sb.append(", font=");
        sb.append(this.font);
        sb.append(", backgroundColor=");
        sb.append(this.backgroundColor);
        sb.append(", borderColor=");
        sb.append(this.borderColor);
        sb.append(", linkColor=");
        sb.append(this.linkColor);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (((((((this.labelColor * 31) + this.font.hashCode()) * 31) + this.backgroundColor) * 31) + this.borderColor) * 31) + this.linkColor;
    }

    public final FontTheme getFont() {
        return this.font;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ButtonTheme)) {
            return false;
        }
        ButtonTheme buttonTheme = (ButtonTheme) other;
        return this.labelColor == buttonTheme.labelColor && Intrinsics.areEqual(this.font, buttonTheme.font) && this.backgroundColor == buttonTheme.backgroundColor && this.borderColor == buttonTheme.borderColor && this.linkColor == buttonTheme.linkColor;
    }

    public final ButtonTheme copy(int labelColor, FontTheme font, int backgroundColor, int borderColor, int linkColor) {
        Intrinsics.checkNotNullParameter(font, "");
        return new ButtonTheme(labelColor, font, backgroundColor, borderColor, linkColor);
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FontTheme getFont() {
        return this.font;
    }

    public static /* synthetic */ ButtonTheme copy$default(ButtonTheme buttonTheme, int i, FontTheme fontTheme, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = buttonTheme.labelColor;
        }
        if ((i5 & 2) != 0) {
            fontTheme = buttonTheme.font;
        }
        FontTheme fontTheme2 = fontTheme;
        if ((i5 & 4) != 0) {
            i2 = buttonTheme.backgroundColor;
        }
        int i6 = i2;
        if ((i5 & 8) != 0) {
            i3 = buttonTheme.borderColor;
        }
        int i7 = i3;
        if ((i5 & 16) != 0) {
            i4 = buttonTheme.linkColor;
        }
        return buttonTheme.copy(i, fontTheme2, i6, i7, i4);
    }
}
