package com.qualtrics.digital.theming.embedded;

import com.appsamurai.storyly.util.ui.blur.c;
import com.qualtrics.digital.R;
import com.qualtrics.digital.ThemingUtils;
import com.qualtrics.digital.theming.fonts.FontTheme;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00058\u0007¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u000f"}, d2 = {"Lcom/qualtrics/digital/theming/embedded/SubmitButtonTheme;", "", "", "textColor", "fillColor", "Lcom/qualtrics/digital/theming/fonts/FontTheme;", "font", "<init>", "(IILcom/qualtrics/digital/theming/fonts/FontTheme;)V", "Lcom/qualtrics/digital/ThemingUtils;", "themingUtils", "getTextColor", "(Lcom/qualtrics/digital/ThemingUtils;)I", "getFillColor", "component3", "()Lcom/qualtrics/digital/theming/fonts/FontTheme;", "copy", "(IILcom/qualtrics/digital/theming/fonts/FontTheme;)Lcom/qualtrics/digital/theming/embedded/SubmitButtonTheme;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", c.c, "Lcom/qualtrics/digital/theming/fonts/FontTheme;", "getFont"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final /* data */ class SubmitButtonTheme {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int textColor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int fillColor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final FontTheme font;

    public SubmitButtonTheme() {
        this(0, 0, null, 7, null);
    }

    public final int getFillColor(ThemingUtils themingUtils) {
        Intrinsics.checkNotNullParameter(themingUtils, "");
        return themingUtils.getColorByResource(this.fillColor);
    }

    public final int getTextColor(ThemingUtils themingUtils) {
        Intrinsics.checkNotNullParameter(themingUtils, "");
        return themingUtils.getColorByResource(this.textColor);
    }

    public SubmitButtonTheme(int i, int i2, FontTheme fontTheme) {
        Intrinsics.checkNotNullParameter(fontTheme, "");
        this.textColor = i;
        this.fillColor = i2;
        this.font = fontTheme;
    }

    public /* synthetic */ SubmitButtonTheme(int i, int i2, FontTheme fontTheme, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? R.color.qualtricsDefaultBackground : i, (i3 & 2) != 0 ? R.color.qualtricsDefaultButton : i2, (i3 & 4) != 0 ? new FontTheme(0, 14, 1, null) : fontTheme);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SubmitButtonTheme(textColor=");
        sb.append(this.textColor);
        sb.append(", fillColor=");
        sb.append(this.fillColor);
        sb.append(", font=");
        sb.append(this.font);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (((this.textColor * 31) + this.fillColor) * 31) + this.font.hashCode();
    }

    public final FontTheme getFont() {
        return this.font;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubmitButtonTheme)) {
            return false;
        }
        SubmitButtonTheme submitButtonTheme = (SubmitButtonTheme) other;
        return this.textColor == submitButtonTheme.textColor && this.fillColor == submitButtonTheme.fillColor && Intrinsics.areEqual(this.font, submitButtonTheme.font);
    }

    public final SubmitButtonTheme copy(int textColor, int fillColor, FontTheme font) {
        Intrinsics.checkNotNullParameter(font, "");
        return new SubmitButtonTheme(textColor, fillColor, font);
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final FontTheme getFont() {
        return this.font;
    }

    public static /* synthetic */ SubmitButtonTheme copy$default(SubmitButtonTheme submitButtonTheme, int i, int i2, FontTheme fontTheme, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = submitButtonTheme.textColor;
        }
        if ((i3 & 2) != 0) {
            i2 = submitButtonTheme.fillColor;
        }
        if ((i3 & 4) != 0) {
            fontTheme = submitButtonTheme.font;
        }
        return submitButtonTheme.copy(i, i2, fontTheme);
    }
}
