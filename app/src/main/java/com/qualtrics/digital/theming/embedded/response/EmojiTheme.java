package com.qualtrics.digital.theming.embedded.response;

import com.appsamurai.storyly.util.ui.blur.c;
import com.qualtrics.digital.R;
import com.qualtrics.digital.ThemingUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\f\u0010\u000bJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ.\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000fJ\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\n\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b\f\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b\r\u0010\u000f"}, d2 = {"Lcom/qualtrics/digital/theming/embedded/response/EmojiTheme;", "", "", "borderColor", "fillColor", "tintColor", "<init>", "(III)V", "Lcom/qualtrics/digital/ThemingUtils;", "themingUtils", "getBorderColor", "(Lcom/qualtrics/digital/ThemingUtils;)I", "getFillColor", "getTintColor", "component1", "()I", "component2", "component3", "copy", "(III)Lcom/qualtrics/digital/theming/embedded/response/EmojiTheme;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", c.c}, k = 1, mv = {1, 6, 0}, xi = 48)
public final /* data */ class EmojiTheme {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int borderColor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int fillColor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int tintColor;

    public EmojiTheme() {
        this(0, 0, 0, 7, null);
    }

    public EmojiTheme(int i, int i2, int i3) {
        this.borderColor = i;
        this.fillColor = i2;
        this.tintColor = i3;
    }

    public final int getBorderColor(ThemingUtils themingUtils) {
        Intrinsics.checkNotNullParameter(themingUtils, "");
        return themingUtils.getColorByResource(this.borderColor);
    }

    public final int getFillColor(ThemingUtils themingUtils) {
        Intrinsics.checkNotNullParameter(themingUtils, "");
        return themingUtils.getColorByResource(this.fillColor);
    }

    public final int getTintColor(ThemingUtils themingUtils) {
        Intrinsics.checkNotNullParameter(themingUtils, "");
        return themingUtils.getColorByResource(this.tintColor);
    }

    public /* synthetic */ EmojiTheme(int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? R.color.qualtricsDefaultCustomEmojiBorder : i, (i4 & 2) != 0 ? R.color.qualtricsDefaultCustomEmojiFill : i2, (i4 & 4) != 0 ? R.color.qualtricsDefaultCustomEmojiBorder : i3);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EmojiTheme(borderColor=");
        sb.append(this.borderColor);
        sb.append(", fillColor=");
        sb.append(this.fillColor);
        sb.append(", tintColor=");
        sb.append(this.tintColor);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (((this.borderColor * 31) + this.fillColor) * 31) + this.tintColor;
    }

    public final int getTintColor() {
        return this.tintColor;
    }

    public final int getFillColor() {
        return this.fillColor;
    }

    public final int getBorderColor() {
        return this.borderColor;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EmojiTheme)) {
            return false;
        }
        EmojiTheme emojiTheme = (EmojiTheme) other;
        return this.borderColor == emojiTheme.borderColor && this.fillColor == emojiTheme.fillColor && this.tintColor == emojiTheme.tintColor;
    }

    public final EmojiTheme copy(int borderColor, int fillColor, int tintColor) {
        return new EmojiTheme(borderColor, fillColor, tintColor);
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTintColor() {
        return this.tintColor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getFillColor() {
        return this.fillColor;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getBorderColor() {
        return this.borderColor;
    }

    public static /* synthetic */ EmojiTheme copy$default(EmojiTheme emojiTheme, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = emojiTheme.borderColor;
        }
        if ((i4 & 2) != 0) {
            i2 = emojiTheme.fillColor;
        }
        if ((i4 & 4) != 0) {
            i3 = emojiTheme.tintColor;
        }
        return emojiTheme.copy(i, i2, i3);
    }
}
