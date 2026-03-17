package com.qualtrics.digital.theming.embedded.response;

import com.qualtrics.digital.R;
import com.qualtrics.digital.ThemingUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\nJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018"}, d2 = {"Lcom/qualtrics/digital/theming/embedded/response/TextInputTheme;", "", "", "multilineTextInputColor", "multilineTextInputBackgroundColor", "<init>", "(II)V", "Lcom/qualtrics/digital/ThemingUtils;", "themingUtils", "getMultilineTextInputBackgroundColor", "(Lcom/qualtrics/digital/ThemingUtils;)I", "getMultilineTextInputColor", "copy", "(II)Lcom/qualtrics/digital/theming/embedded/response/TextInputTheme;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final /* data */ class TextInputTheme {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int multilineTextInputColor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int multilineTextInputBackgroundColor;

    /* JADX WARN: Illegal instructions before constructor call */
    public TextInputTheme() {
        int i = 0;
        this(i, i, 3, null);
    }

    public final int getMultilineTextInputBackgroundColor(ThemingUtils themingUtils) {
        Intrinsics.checkNotNullParameter(themingUtils, "");
        return themingUtils.getColorByResource(this.multilineTextInputBackgroundColor);
    }

    public final int getMultilineTextInputColor(ThemingUtils themingUtils) {
        Intrinsics.checkNotNullParameter(themingUtils, "");
        return themingUtils.getColorByResource(this.multilineTextInputColor);
    }

    public TextInputTheme(int i, int i2) {
        this.multilineTextInputColor = i;
        this.multilineTextInputBackgroundColor = i2;
    }

    public /* synthetic */ TextInputTheme(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? R.color.qualtricsDefaultTextInput : i, (i3 & 2) != 0 ? R.color.qualtricsDefaultTextInputBackground : i2);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextInputTheme(multilineTextInputColor=");
        sb.append(this.multilineTextInputColor);
        sb.append(", multilineTextInputBackgroundColor=");
        sb.append(this.multilineTextInputBackgroundColor);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (this.multilineTextInputColor * 31) + this.multilineTextInputBackgroundColor;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextInputTheme)) {
            return false;
        }
        TextInputTheme textInputTheme = (TextInputTheme) other;
        return this.multilineTextInputColor == textInputTheme.multilineTextInputColor && this.multilineTextInputBackgroundColor == textInputTheme.multilineTextInputBackgroundColor;
    }

    public final TextInputTheme copy(int multilineTextInputColor, int multilineTextInputBackgroundColor) {
        return new TextInputTheme(multilineTextInputColor, multilineTextInputBackgroundColor);
    }

    public static /* synthetic */ TextInputTheme copy$default(TextInputTheme textInputTheme, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = textInputTheme.multilineTextInputColor;
        }
        if ((i3 & 2) != 0) {
            i2 = textInputTheme.multilineTextInputBackgroundColor;
        }
        return textInputTheme.copy(i, i2);
    }
}
