package com.qualtrics.digital.theming.embedded;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.qualtrics.digital.R;
import com.qualtrics.digital.ThemingUtils;
import com.qualtrics.digital.theming.fonts.FontTheme;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ$\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\r"}, d2 = {"Lcom/qualtrics/digital/theming/embedded/InitialQuestionTheme;", "", "", TtmlNode.ATTR_TTS_COLOR, "Lcom/qualtrics/digital/theming/fonts/FontTheme;", "initialQuestion", "<init>", "(ILcom/qualtrics/digital/theming/fonts/FontTheme;)V", "Lcom/qualtrics/digital/ThemingUtils;", "themingUtils", "getColor", "(Lcom/qualtrics/digital/ThemingUtils;)I", "component2", "()Lcom/qualtrics/digital/theming/fonts/FontTheme;", "copy", "(ILcom/qualtrics/digital/theming/fonts/FontTheme;)Lcom/qualtrics/digital/theming/embedded/InitialQuestionTheme;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "Lcom/qualtrics/digital/theming/fonts/FontTheme;", "getInitialQuestion"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final /* data */ class InitialQuestionTheme {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int color;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final FontTheme initialQuestion;

    public InitialQuestionTheme() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    public final int getColor(ThemingUtils themingUtils) {
        Intrinsics.checkNotNullParameter(themingUtils, "");
        return themingUtils.getColorByResource(this.color);
    }

    public InitialQuestionTheme(int i, FontTheme fontTheme) {
        Intrinsics.checkNotNullParameter(fontTheme, "");
        this.color = i;
        this.initialQuestion = fontTheme;
    }

    public /* synthetic */ InitialQuestionTheme(int i, FontTheme fontTheme, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? R.color.qualtricsDefaultText : i, (i2 & 2) != 0 ? new FontTheme(0, 20, 1, null) : fontTheme);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InitialQuestionTheme(color=");
        sb.append(this.color);
        sb.append(", initialQuestion=");
        sb.append(this.initialQuestion);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (this.color * 31) + this.initialQuestion.hashCode();
    }

    public final FontTheme getInitialQuestion() {
        return this.initialQuestion;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InitialQuestionTheme)) {
            return false;
        }
        InitialQuestionTheme initialQuestionTheme = (InitialQuestionTheme) other;
        return this.color == initialQuestionTheme.color && Intrinsics.areEqual(this.initialQuestion, initialQuestionTheme.initialQuestion);
    }

    public final InitialQuestionTheme copy(int color, FontTheme initialQuestion) {
        Intrinsics.checkNotNullParameter(initialQuestion, "");
        return new InitialQuestionTheme(color, initialQuestion);
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FontTheme getInitialQuestion() {
        return this.initialQuestion;
    }

    public static /* synthetic */ InitialQuestionTheme copy$default(InitialQuestionTheme initialQuestionTheme, int i, FontTheme fontTheme, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = initialQuestionTheme.color;
        }
        if ((i2 & 2) != 0) {
            fontTheme = initialQuestionTheme.initialQuestion;
        }
        return initialQuestionTheme.copy(i, fontTheme);
    }
}
