package com.qualtrics.digital.theming.embedded.response;

import com.qualtrics.digital.R;
import com.qualtrics.digital.ThemingUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016"}, d2 = {"Lcom/qualtrics/digital/theming/embedded/response/StarTheme;", "", "", "borderColor", "<init>", "(I)V", "Lcom/qualtrics/digital/ThemingUtils;", "themingUtils", "getBorderColor", "(Lcom/qualtrics/digital/ThemingUtils;)I", "copy", "(I)Lcom/qualtrics/digital/theming/embedded/response/StarTheme;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final /* data */ class StarTheme {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int borderColor;

    public StarTheme() {
        this(0, 1, null);
    }

    public final int getBorderColor(ThemingUtils themingUtils) {
        Intrinsics.checkNotNullParameter(themingUtils, "");
        return themingUtils.getColorByResource(this.borderColor);
    }

    public StarTheme(int i) {
        this.borderColor = i;
    }

    public /* synthetic */ StarTheme(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? R.color.qualtricsDefaultStartBorder : i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StarTheme(borderColor=");
        sb.append(this.borderColor);
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: renamed from: hashCode, reason: from getter */
    public final int getBorderColor() {
        return this.borderColor;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof StarTheme) && this.borderColor == ((StarTheme) other).borderColor;
    }

    public final StarTheme copy(int borderColor) {
        return new StarTheme(borderColor);
    }

    public static /* synthetic */ StarTheme copy$default(StarTheme starTheme, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = starTheme.borderColor;
        }
        return starTheme.copy(i);
    }
}
