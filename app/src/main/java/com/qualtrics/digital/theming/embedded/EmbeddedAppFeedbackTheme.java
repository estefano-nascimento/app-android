package com.qualtrics.digital.theming.embedded;

import com.appsamurai.storyly.util.ui.blur.c;
import com.qualtrics.digital.R;
import com.qualtrics.digital.ThemingUtils;
import com.qualtrics.digital.theming.embedded.response.EmojiTheme;
import com.qualtrics.digital.theming.embedded.response.StarTheme;
import com.qualtrics.digital.theming.embedded.response.TextInputTheme;
import com.qualtrics.digital.theming.embedded.response.ThumbsButtonsTheme;
import com.qualtrics.digital.theming.embedded.response.YesNoButtonsTheme;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b$\b\u0086\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b \u0010\u001fJ\u0015\u0010!\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b!\u0010\u001fJ\u0010\u0010\"\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0012HÆ\u0003¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0014HÆ\u0003¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\u0016HÆ\u0003¢\u0006\u0004\b2\u00103J\u0010\u00104\u001a\u00020\u0018HÆ\u0003¢\u0006\u0004\b4\u00105J\u0092\u0001\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u0018HÆ\u0001¢\u0006\u0004\b6\u00107J\u0010\u00109\u001a\u000208HÖ\u0001¢\u0006\u0004\b9\u0010:J\u0010\u0010;\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b;\u0010<J\u001a\u0010?\u001a\u00020>2\b\u0010=\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b?\u0010@R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010BR\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010BR\u0017\u0010\u0007\u001a\u00020\u00068\u0007¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010#R\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010%R\u001a\u0010\u000b\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010'R\u001a\u0010\r\u001a\u00020\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010)R\u001a\u0010\u000f\u001a\u00020\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010+R\u001a\u0010\u0011\u001a\u00020\u00108\u0007X\u0087\u0004¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010-R\u001a\u0010\u0013\u001a\u00020\u00128\u0007X\u0087\u0004¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010/R\u001a\u0010\u0015\u001a\u00020\u00148\u0007X\u0087\u0004¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u00101R\u001a\u0010\u0017\u001a\u00020\u00168\u0007X\u0087\u0004¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u00103R\u001a\u0010\u0019\u001a\u00020\u00188\u0007X\u0087\u0004¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bb\u00105"}, d2 = {"Lcom/qualtrics/digital/theming/embedded/EmbeddedAppFeedbackTheme;", "", "", "dialogBackgroundColor", "closeButtonColor", "closeButtonBackgroundColor", "Lcom/qualtrics/digital/theming/embedded/InitialQuestionTheme;", "initialQuestionTheme", "Lcom/qualtrics/digital/theming/embedded/FollowupQuestionTheme;", "followupQuestionTheme", "Lcom/qualtrics/digital/theming/embedded/ThankYouTheme;", "thankYouTheme", "Lcom/qualtrics/digital/theming/embedded/response/YesNoButtonsTheme;", "yesNoButtonsTheme", "Lcom/qualtrics/digital/theming/embedded/response/ThumbsButtonsTheme;", "thumbsButtonsTheme", "Lcom/qualtrics/digital/theming/embedded/response/EmojiTheme;", "emojiTheme", "Lcom/qualtrics/digital/theming/embedded/response/StarTheme;", "starTheme", "Lcom/qualtrics/digital/theming/embedded/MultipleChoiceTheme;", "multipleChoiceTheme", "Lcom/qualtrics/digital/theming/embedded/SubmitButtonTheme;", "submitButtonTheme", "Lcom/qualtrics/digital/theming/embedded/response/TextInputTheme;", "textInputTheme", "<init>", "(IIILcom/qualtrics/digital/theming/embedded/InitialQuestionTheme;Lcom/qualtrics/digital/theming/embedded/FollowupQuestionTheme;Lcom/qualtrics/digital/theming/embedded/ThankYouTheme;Lcom/qualtrics/digital/theming/embedded/response/YesNoButtonsTheme;Lcom/qualtrics/digital/theming/embedded/response/ThumbsButtonsTheme;Lcom/qualtrics/digital/theming/embedded/response/EmojiTheme;Lcom/qualtrics/digital/theming/embedded/response/StarTheme;Lcom/qualtrics/digital/theming/embedded/MultipleChoiceTheme;Lcom/qualtrics/digital/theming/embedded/SubmitButtonTheme;Lcom/qualtrics/digital/theming/embedded/response/TextInputTheme;)V", "Lcom/qualtrics/digital/ThemingUtils;", "themingUtils", "getDialogBackgroundColor", "(Lcom/qualtrics/digital/ThemingUtils;)I", "getCloseButtonColor", "getCloseButtonBackgroundColor", "component4", "()Lcom/qualtrics/digital/theming/embedded/InitialQuestionTheme;", "component5", "()Lcom/qualtrics/digital/theming/embedded/FollowupQuestionTheme;", "component6", "()Lcom/qualtrics/digital/theming/embedded/ThankYouTheme;", "component7", "()Lcom/qualtrics/digital/theming/embedded/response/YesNoButtonsTheme;", "component8", "()Lcom/qualtrics/digital/theming/embedded/response/ThumbsButtonsTheme;", "component9", "()Lcom/qualtrics/digital/theming/embedded/response/EmojiTheme;", "component10", "()Lcom/qualtrics/digital/theming/embedded/response/StarTheme;", "component11", "()Lcom/qualtrics/digital/theming/embedded/MultipleChoiceTheme;", "component12", "()Lcom/qualtrics/digital/theming/embedded/SubmitButtonTheme;", "component13", "()Lcom/qualtrics/digital/theming/embedded/response/TextInputTheme;", "copy", "(IIILcom/qualtrics/digital/theming/embedded/InitialQuestionTheme;Lcom/qualtrics/digital/theming/embedded/FollowupQuestionTheme;Lcom/qualtrics/digital/theming/embedded/ThankYouTheme;Lcom/qualtrics/digital/theming/embedded/response/YesNoButtonsTheme;Lcom/qualtrics/digital/theming/embedded/response/ThumbsButtonsTheme;Lcom/qualtrics/digital/theming/embedded/response/EmojiTheme;Lcom/qualtrics/digital/theming/embedded/response/StarTheme;Lcom/qualtrics/digital/theming/embedded/MultipleChoiceTheme;Lcom/qualtrics/digital/theming/embedded/SubmitButtonTheme;Lcom/qualtrics/digital/theming/embedded/response/TextInputTheme;)Lcom/qualtrics/digital/theming/embedded/EmbeddedAppFeedbackTheme;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", c.c, "d", "Lcom/qualtrics/digital/theming/embedded/InitialQuestionTheme;", "getInitialQuestionTheme", "e", "Lcom/qualtrics/digital/theming/embedded/FollowupQuestionTheme;", "getFollowupQuestionTheme", "f", "Lcom/qualtrics/digital/theming/embedded/ThankYouTheme;", "getThankYouTheme", "g", "Lcom/qualtrics/digital/theming/embedded/response/YesNoButtonsTheme;", "getYesNoButtonsTheme", "h", "Lcom/qualtrics/digital/theming/embedded/response/ThumbsButtonsTheme;", "getThumbsButtonsTheme", "i", "Lcom/qualtrics/digital/theming/embedded/response/EmojiTheme;", "getEmojiTheme", "j", "Lcom/qualtrics/digital/theming/embedded/response/StarTheme;", "getStarTheme", "k", "Lcom/qualtrics/digital/theming/embedded/MultipleChoiceTheme;", "getMultipleChoiceTheme", "l", "Lcom/qualtrics/digital/theming/embedded/SubmitButtonTheme;", "getSubmitButtonTheme", "m", "Lcom/qualtrics/digital/theming/embedded/response/TextInputTheme;", "getTextInputTheme"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final /* data */ class EmbeddedAppFeedbackTheme {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int dialogBackgroundColor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int closeButtonColor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int closeButtonBackgroundColor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final InitialQuestionTheme initialQuestionTheme;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final FollowupQuestionTheme followupQuestionTheme;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final ThankYouTheme thankYouTheme;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final YesNoButtonsTheme yesNoButtonsTheme;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final ThumbsButtonsTheme thumbsButtonsTheme;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final EmojiTheme emojiTheme;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final StarTheme starTheme;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final MultipleChoiceTheme multipleChoiceTheme;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final SubmitButtonTheme submitButtonTheme;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final TextInputTheme textInputTheme;

    public EmbeddedAppFeedbackTheme() {
        this(0, 0, 0, null, null, null, null, null, null, null, null, null, null, 8191, null);
    }

    public final int getCloseButtonBackgroundColor(ThemingUtils themingUtils) {
        Intrinsics.checkNotNullParameter(themingUtils, "");
        return themingUtils.getColorByResource(this.closeButtonBackgroundColor);
    }

    public final int getCloseButtonColor(ThemingUtils themingUtils) {
        Intrinsics.checkNotNullParameter(themingUtils, "");
        return themingUtils.getColorByResource(this.closeButtonColor);
    }

    public final int getDialogBackgroundColor(ThemingUtils themingUtils) {
        Intrinsics.checkNotNullParameter(themingUtils, "");
        return themingUtils.getColorByResource(this.dialogBackgroundColor);
    }

    public EmbeddedAppFeedbackTheme(int i, int i2, int i3, InitialQuestionTheme initialQuestionTheme, FollowupQuestionTheme followupQuestionTheme, ThankYouTheme thankYouTheme, YesNoButtonsTheme yesNoButtonsTheme, ThumbsButtonsTheme thumbsButtonsTheme, EmojiTheme emojiTheme, StarTheme starTheme, MultipleChoiceTheme multipleChoiceTheme, SubmitButtonTheme submitButtonTheme, TextInputTheme textInputTheme) {
        Intrinsics.checkNotNullParameter(initialQuestionTheme, "");
        Intrinsics.checkNotNullParameter(followupQuestionTheme, "");
        Intrinsics.checkNotNullParameter(thankYouTheme, "");
        Intrinsics.checkNotNullParameter(yesNoButtonsTheme, "");
        Intrinsics.checkNotNullParameter(thumbsButtonsTheme, "");
        Intrinsics.checkNotNullParameter(emojiTheme, "");
        Intrinsics.checkNotNullParameter(starTheme, "");
        Intrinsics.checkNotNullParameter(multipleChoiceTheme, "");
        Intrinsics.checkNotNullParameter(submitButtonTheme, "");
        Intrinsics.checkNotNullParameter(textInputTheme, "");
        this.dialogBackgroundColor = i;
        this.closeButtonColor = i2;
        this.closeButtonBackgroundColor = i3;
        this.initialQuestionTheme = initialQuestionTheme;
        this.followupQuestionTheme = followupQuestionTheme;
        this.thankYouTheme = thankYouTheme;
        this.yesNoButtonsTheme = yesNoButtonsTheme;
        this.thumbsButtonsTheme = thumbsButtonsTheme;
        this.emojiTheme = emojiTheme;
        this.starTheme = starTheme;
        this.multipleChoiceTheme = multipleChoiceTheme;
        this.submitButtonTheme = submitButtonTheme;
        this.textInputTheme = textInputTheme;
    }

    public /* synthetic */ EmbeddedAppFeedbackTheme(int i, int i2, int i3, InitialQuestionTheme initialQuestionTheme, FollowupQuestionTheme followupQuestionTheme, ThankYouTheme thankYouTheme, YesNoButtonsTheme yesNoButtonsTheme, ThumbsButtonsTheme thumbsButtonsTheme, EmojiTheme emojiTheme, StarTheme starTheme, MultipleChoiceTheme multipleChoiceTheme, SubmitButtonTheme submitButtonTheme, TextInputTheme textInputTheme, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? R.color.qualtricsDefaultBackground : i, (i4 & 2) != 0 ? R.color.qualtricsDefaultCloseButton : i2, (i4 & 4) != 0 ? R.color.transparent : i3, (i4 & 8) != 0 ? new InitialQuestionTheme(0, null, 3, null) : initialQuestionTheme, (i4 & 16) != 0 ? new FollowupQuestionTheme(0, null, null, 7, null) : followupQuestionTheme, (i4 & 32) != 0 ? new ThankYouTheme(0, null, 3, null) : thankYouTheme, (i4 & 64) != 0 ? new YesNoButtonsTheme(0, 0, 0, null, 0, 0, 0, null, 255, null) : yesNoButtonsTheme, (i4 & 128) != 0 ? new ThumbsButtonsTheme(0, 0, 0, 0, 15, null) : thumbsButtonsTheme, (i4 & 256) != 0 ? new EmojiTheme(0, 0, 0, 7, null) : emojiTheme, (i4 & 512) != 0 ? new StarTheme(0, 1, null) : starTheme, (i4 & 1024) != 0 ? new MultipleChoiceTheme(null, 0, null, 0, null, 31, null) : multipleChoiceTheme, (i4 & 2048) != 0 ? new SubmitButtonTheme(0, 0, null, 7, null) : submitButtonTheme, (i4 & 4096) != 0 ? new TextInputTheme(0, 0, 3, null) : textInputTheme);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EmbeddedAppFeedbackTheme(dialogBackgroundColor=");
        sb.append(this.dialogBackgroundColor);
        sb.append(", closeButtonColor=");
        sb.append(this.closeButtonColor);
        sb.append(", closeButtonBackgroundColor=");
        sb.append(this.closeButtonBackgroundColor);
        sb.append(", initialQuestionTheme=");
        sb.append(this.initialQuestionTheme);
        sb.append(", followupQuestionTheme=");
        sb.append(this.followupQuestionTheme);
        sb.append(", thankYouTheme=");
        sb.append(this.thankYouTheme);
        sb.append(", yesNoButtonsTheme=");
        sb.append(this.yesNoButtonsTheme);
        sb.append(", thumbsButtonsTheme=");
        sb.append(this.thumbsButtonsTheme);
        sb.append(", emojiTheme=");
        sb.append(this.emojiTheme);
        sb.append(", starTheme=");
        sb.append(this.starTheme);
        sb.append(", multipleChoiceTheme=");
        sb.append(this.multipleChoiceTheme);
        sb.append(", submitButtonTheme=");
        sb.append(this.submitButtonTheme);
        sb.append(", textInputTheme=");
        sb.append(this.textInputTheme);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (((((((((((((((((((((((this.dialogBackgroundColor * 31) + this.closeButtonColor) * 31) + this.closeButtonBackgroundColor) * 31) + this.initialQuestionTheme.hashCode()) * 31) + this.followupQuestionTheme.hashCode()) * 31) + this.thankYouTheme.hashCode()) * 31) + this.yesNoButtonsTheme.hashCode()) * 31) + this.thumbsButtonsTheme.hashCode()) * 31) + this.emojiTheme.hashCode()) * 31) + this.starTheme.hashCode()) * 31) + this.multipleChoiceTheme.hashCode()) * 31) + this.submitButtonTheme.hashCode()) * 31) + this.textInputTheme.hashCode();
    }

    public final YesNoButtonsTheme getYesNoButtonsTheme() {
        return this.yesNoButtonsTheme;
    }

    public final ThumbsButtonsTheme getThumbsButtonsTheme() {
        return this.thumbsButtonsTheme;
    }

    public final ThankYouTheme getThankYouTheme() {
        return this.thankYouTheme;
    }

    public final TextInputTheme getTextInputTheme() {
        return this.textInputTheme;
    }

    public final SubmitButtonTheme getSubmitButtonTheme() {
        return this.submitButtonTheme;
    }

    public final StarTheme getStarTheme() {
        return this.starTheme;
    }

    public final MultipleChoiceTheme getMultipleChoiceTheme() {
        return this.multipleChoiceTheme;
    }

    public final InitialQuestionTheme getInitialQuestionTheme() {
        return this.initialQuestionTheme;
    }

    public final FollowupQuestionTheme getFollowupQuestionTheme() {
        return this.followupQuestionTheme;
    }

    public final EmojiTheme getEmojiTheme() {
        return this.emojiTheme;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EmbeddedAppFeedbackTheme)) {
            return false;
        }
        EmbeddedAppFeedbackTheme embeddedAppFeedbackTheme = (EmbeddedAppFeedbackTheme) other;
        return this.dialogBackgroundColor == embeddedAppFeedbackTheme.dialogBackgroundColor && this.closeButtonColor == embeddedAppFeedbackTheme.closeButtonColor && this.closeButtonBackgroundColor == embeddedAppFeedbackTheme.closeButtonBackgroundColor && Intrinsics.areEqual(this.initialQuestionTheme, embeddedAppFeedbackTheme.initialQuestionTheme) && Intrinsics.areEqual(this.followupQuestionTheme, embeddedAppFeedbackTheme.followupQuestionTheme) && Intrinsics.areEqual(this.thankYouTheme, embeddedAppFeedbackTheme.thankYouTheme) && Intrinsics.areEqual(this.yesNoButtonsTheme, embeddedAppFeedbackTheme.yesNoButtonsTheme) && Intrinsics.areEqual(this.thumbsButtonsTheme, embeddedAppFeedbackTheme.thumbsButtonsTheme) && Intrinsics.areEqual(this.emojiTheme, embeddedAppFeedbackTheme.emojiTheme) && Intrinsics.areEqual(this.starTheme, embeddedAppFeedbackTheme.starTheme) && Intrinsics.areEqual(this.multipleChoiceTheme, embeddedAppFeedbackTheme.multipleChoiceTheme) && Intrinsics.areEqual(this.submitButtonTheme, embeddedAppFeedbackTheme.submitButtonTheme) && Intrinsics.areEqual(this.textInputTheme, embeddedAppFeedbackTheme.textInputTheme);
    }

    public final EmbeddedAppFeedbackTheme copy(int dialogBackgroundColor, int closeButtonColor, int closeButtonBackgroundColor, InitialQuestionTheme initialQuestionTheme, FollowupQuestionTheme followupQuestionTheme, ThankYouTheme thankYouTheme, YesNoButtonsTheme yesNoButtonsTheme, ThumbsButtonsTheme thumbsButtonsTheme, EmojiTheme emojiTheme, StarTheme starTheme, MultipleChoiceTheme multipleChoiceTheme, SubmitButtonTheme submitButtonTheme, TextInputTheme textInputTheme) {
        Intrinsics.checkNotNullParameter(initialQuestionTheme, "");
        Intrinsics.checkNotNullParameter(followupQuestionTheme, "");
        Intrinsics.checkNotNullParameter(thankYouTheme, "");
        Intrinsics.checkNotNullParameter(yesNoButtonsTheme, "");
        Intrinsics.checkNotNullParameter(thumbsButtonsTheme, "");
        Intrinsics.checkNotNullParameter(emojiTheme, "");
        Intrinsics.checkNotNullParameter(starTheme, "");
        Intrinsics.checkNotNullParameter(multipleChoiceTheme, "");
        Intrinsics.checkNotNullParameter(submitButtonTheme, "");
        Intrinsics.checkNotNullParameter(textInputTheme, "");
        return new EmbeddedAppFeedbackTheme(dialogBackgroundColor, closeButtonColor, closeButtonBackgroundColor, initialQuestionTheme, followupQuestionTheme, thankYouTheme, yesNoButtonsTheme, thumbsButtonsTheme, emojiTheme, starTheme, multipleChoiceTheme, submitButtonTheme, textInputTheme);
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final EmojiTheme getEmojiTheme() {
        return this.emojiTheme;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ThumbsButtonsTheme getThumbsButtonsTheme() {
        return this.thumbsButtonsTheme;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final YesNoButtonsTheme getYesNoButtonsTheme() {
        return this.yesNoButtonsTheme;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ThankYouTheme getThankYouTheme() {
        return this.thankYouTheme;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final FollowupQuestionTheme getFollowupQuestionTheme() {
        return this.followupQuestionTheme;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final InitialQuestionTheme getInitialQuestionTheme() {
        return this.initialQuestionTheme;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final TextInputTheme getTextInputTheme() {
        return this.textInputTheme;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final SubmitButtonTheme getSubmitButtonTheme() {
        return this.submitButtonTheme;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final MultipleChoiceTheme getMultipleChoiceTheme() {
        return this.multipleChoiceTheme;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final StarTheme getStarTheme() {
        return this.starTheme;
    }
}
