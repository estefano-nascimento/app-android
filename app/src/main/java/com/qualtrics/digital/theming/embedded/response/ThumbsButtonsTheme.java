package com.qualtrics.digital.theming.embedded.response;

import com.appsamurai.storyly.util.ui.blur.c;
import com.qualtrics.digital.R;
import com.qualtrics.digital.ThemingUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u000e\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\fJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001c"}, d2 = {"Lcom/qualtrics/digital/theming/embedded/response/ThumbsButtonsTheme;", "", "", "thumbUpBorderColor", "thumbUpFillColor", "thumbDownBorderColor", "thumbDownFillColor", "<init>", "(IIII)V", "Lcom/qualtrics/digital/ThemingUtils;", "themingUtils", "getThumbUpBorderColor", "(Lcom/qualtrics/digital/ThemingUtils;)I", "getThumbUpFillColor", "getThumbDownBorderColor", "getThumbDownFillColor", "copy", "(IIII)Lcom/qualtrics/digital/theming/embedded/response/ThumbsButtonsTheme;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", c.c, "d"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final /* data */ class ThumbsButtonsTheme {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int thumbUpBorderColor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int thumbUpFillColor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int thumbDownBorderColor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int thumbDownFillColor;

    public ThumbsButtonsTheme() {
        this(0, 0, 0, 0, 15, null);
    }

    public final int getThumbDownBorderColor(ThemingUtils themingUtils) {
        Intrinsics.checkNotNullParameter(themingUtils, "");
        return themingUtils.getColorByResource(this.thumbDownBorderColor);
    }

    public final int getThumbDownFillColor(ThemingUtils themingUtils) {
        Intrinsics.checkNotNullParameter(themingUtils, "");
        return themingUtils.getColorByResource(this.thumbDownFillColor);
    }

    public final int getThumbUpBorderColor(ThemingUtils themingUtils) {
        Intrinsics.checkNotNullParameter(themingUtils, "");
        return themingUtils.getColorByResource(this.thumbUpBorderColor);
    }

    public final int getThumbUpFillColor(ThemingUtils themingUtils) {
        Intrinsics.checkNotNullParameter(themingUtils, "");
        return themingUtils.getColorByResource(this.thumbUpFillColor);
    }

    public ThumbsButtonsTheme(int i, int i2, int i3, int i4) {
        this.thumbUpBorderColor = i;
        this.thumbUpFillColor = i2;
        this.thumbDownBorderColor = i3;
        this.thumbDownFillColor = i4;
    }

    public /* synthetic */ ThumbsButtonsTheme(int i, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? R.color.qualtricsDefaultButton : i, (i5 & 2) != 0 ? R.color.qualtricsDefaultBackground : i2, (i5 & 4) != 0 ? R.color.qualtricsDefaultButton : i3, (i5 & 8) != 0 ? R.color.qualtricsDefaultBackground : i4);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ThumbsButtonsTheme(thumbUpBorderColor=");
        sb.append(this.thumbUpBorderColor);
        sb.append(", thumbUpFillColor=");
        sb.append(this.thumbUpFillColor);
        sb.append(", thumbDownBorderColor=");
        sb.append(this.thumbDownBorderColor);
        sb.append(", thumbDownFillColor=");
        sb.append(this.thumbDownFillColor);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (((((this.thumbUpBorderColor * 31) + this.thumbUpFillColor) * 31) + this.thumbDownBorderColor) * 31) + this.thumbDownFillColor;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ThumbsButtonsTheme)) {
            return false;
        }
        ThumbsButtonsTheme thumbsButtonsTheme = (ThumbsButtonsTheme) other;
        return this.thumbUpBorderColor == thumbsButtonsTheme.thumbUpBorderColor && this.thumbUpFillColor == thumbsButtonsTheme.thumbUpFillColor && this.thumbDownBorderColor == thumbsButtonsTheme.thumbDownBorderColor && this.thumbDownFillColor == thumbsButtonsTheme.thumbDownFillColor;
    }

    public final ThumbsButtonsTheme copy(int thumbUpBorderColor, int thumbUpFillColor, int thumbDownBorderColor, int thumbDownFillColor) {
        return new ThumbsButtonsTheme(thumbUpBorderColor, thumbUpFillColor, thumbDownBorderColor, thumbDownFillColor);
    }

    public static /* synthetic */ ThumbsButtonsTheme copy$default(ThumbsButtonsTheme thumbsButtonsTheme, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = thumbsButtonsTheme.thumbUpBorderColor;
        }
        if ((i5 & 2) != 0) {
            i2 = thumbsButtonsTheme.thumbUpFillColor;
        }
        if ((i5 & 4) != 0) {
            i3 = thumbsButtonsTheme.thumbDownBorderColor;
        }
        if ((i5 & 8) != 0) {
            i4 = thumbsButtonsTheme.thumbDownFillColor;
        }
        return thumbsButtonsTheme.copy(i, i2, i3, i4);
    }
}
