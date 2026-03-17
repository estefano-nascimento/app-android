package com.qualtrics.digital;

import com.google.firebase.dynamiclinks.DynamicLink;
import com.qualtrics.digital.theming.embedded.EmbeddedAppFeedbackTheme;
import com.qualtrics.digital.theming.prompt.MobileAppPromptTheme;

/* JADX INFO: loaded from: classes10.dex */
class E {
    ThemingUtils a;

    public E(ThemingUtils themingUtils) {
        this.a = themingUtils;
    }

    public boolean a(PopOverOptions popOverOptions) {
        Boolean bool = popOverOptions.themeOverriddenThroughSdk;
        return bool != null && bool.booleanValue();
    }

    public boolean a(EmbeddedFeedbackCreativeOptions embeddedFeedbackCreativeOptions) {
        Boolean bool = embeddedFeedbackCreativeOptions.themeOverriddenThroughSdk;
        return bool != null && bool.booleanValue();
    }

    public PopOverOptions a(PopOverOptions popOverOptions, QualtricsTheme qualtricsTheme) {
        MobileAppPromptTheme mobileAppPromptTheme = qualtricsTheme.getMobileAppPromptTheme();
        PopOverOptions popOverOptionsM1245clone = popOverOptions.m1245clone();
        Buttons buttons = popOverOptionsM1245clone.Buttons;
        if (buttons.hasCloseButton()) {
            ThemingUtils themingUtils = this.a;
            buttons.CloseButtonColor = themingUtils.getHexColor(mobileAppPromptTheme.getCloseButtonColor(themingUtils));
            ThemingUtils themingUtils2 = this.a;
            buttons.CloseButtonBackgroundColor = themingUtils2.getHexColor(mobileAppPromptTheme.getCloseButtonBackgroundColor(themingUtils2));
        }
        SizeAndStyle sizeAndStyle = popOverOptionsM1245clone.SizeAndStyle;
        ThemingUtils themingUtils3 = this.a;
        sizeAndStyle.InterceptColor = themingUtils3.getHexColor(mobileAppPromptTheme.getBackgroundColor(themingUtils3));
        TitleTextOptions titleTextOptions = popOverOptionsM1245clone.Title;
        ThemingUtils themingUtils4 = this.a;
        titleTextOptions.Color = themingUtils4.getHexColor(mobileAppPromptTheme.getHeadlineTextColor(themingUtils4));
        DescriptionTextOptions descriptionTextOptions = popOverOptionsM1245clone.Description;
        ThemingUtils themingUtils5 = this.a;
        descriptionTextOptions.Color = themingUtils5.getHexColor(mobileAppPromptTheme.getDescriptionTextColor(themingUtils5));
        ButtonOptions buttonOptions = buttons.ButtonOne;
        ButtonOptions buttonOptions2 = buttons.ButtonTwo;
        buttonOptions.Color = this.a.getHexColor(mobileAppPromptTheme.getButtonOneTheme().getLabelColor(this.a));
        buttonOptions.BackgroundColor = this.a.getHexColor(mobileAppPromptTheme.getButtonOneTheme().getBackgroundColor(this.a));
        buttonOptions.BorderColor = this.a.getHexColor(mobileAppPromptTheme.getButtonOneTheme().getBorderColor(this.a));
        buttonOptions2.Color = this.a.getHexColor(mobileAppPromptTheme.getButtonTwoTheme().getLabelColor(this.a));
        buttonOptions2.BackgroundColor = this.a.getHexColor(mobileAppPromptTheme.getButtonTwoTheme().getBackgroundColor(this.a));
        buttonOptions2.BorderColor = this.a.getHexColor(mobileAppPromptTheme.getButtonTwoTheme().getBorderColor(this.a));
        if (buttons.ButtonStyle.equals(DynamicLink.Builder.KEY_LINK)) {
            buttonOptions.Color = this.a.getHexColor(mobileAppPromptTheme.getButtonOneTheme().getLinkColor(this.a));
            buttonOptions2.Color = this.a.getHexColor(mobileAppPromptTheme.getButtonTwoTheme().getLinkColor(this.a));
        }
        return popOverOptionsM1245clone;
    }

    public EmbeddedFeedbackCreativeOptions a(EmbeddedFeedbackCreativeOptions embeddedFeedbackCreativeOptions, QualtricsTheme qualtricsTheme) {
        EmbeddedAppFeedbackTheme embeddedAppFeedbackTheme = qualtricsTheme.getEmbeddedAppFeedbackTheme();
        EmbeddedFeedbackCreativeOptions embeddedFeedbackCreativeOptionsM1241clone = embeddedFeedbackCreativeOptions.m1241clone();
        embeddedFeedbackCreativeOptionsM1241clone.SubmitButtonAppearance.ButtonTextColor = this.a.getHexColor(embeddedAppFeedbackTheme.getSubmitButtonTheme().getTextColor(this.a));
        embeddedFeedbackCreativeOptionsM1241clone.SubmitButtonAppearance.ButtonFillColor = this.a.getHexColor(embeddedAppFeedbackTheme.getSubmitButtonTheme().getFillColor(this.a));
        for (EmbeddedFeedbackCreativeQuestion embeddedFeedbackCreativeQuestion : embeddedFeedbackCreativeOptionsM1241clone.Questions) {
            embeddedFeedbackCreativeQuestion.Appearance.QuestionTextColor = this.a.getHexColor(embeddedAppFeedbackTheme.getFollowupQuestionTheme().getColor(this.a));
            embeddedFeedbackCreativeQuestion.Appearance.StarsColor = this.a.getHexColor(embeddedAppFeedbackTheme.getStarTheme().getBorderColor(this.a));
            embeddedFeedbackCreativeQuestion.Appearance.EmojiBorderColor = this.a.getHexColor(embeddedAppFeedbackTheme.getEmojiTheme().getBorderColor(this.a));
            embeddedFeedbackCreativeQuestion.Appearance.EmojiFillColor = this.a.getHexColor(embeddedAppFeedbackTheme.getEmojiTheme().getFillColor(this.a));
            embeddedFeedbackCreativeQuestion.Appearance.EmojiTintColor = this.a.getHexColor(embeddedAppFeedbackTheme.getEmojiTheme().getTintColor(this.a));
            embeddedFeedbackCreativeQuestion.Appearance.ButtonBorderColor = this.a.getHexColor(embeddedAppFeedbackTheme.getYesNoButtonsTheme().getYesButtonBorderColor(this.a));
            embeddedFeedbackCreativeQuestion.Appearance.ButtonFillColor = this.a.getHexColor(embeddedAppFeedbackTheme.getYesNoButtonsTheme().getYesButtonFillColor(this.a));
            embeddedFeedbackCreativeQuestion.Appearance.ButtonTextColor = this.a.getHexColor(embeddedAppFeedbackTheme.getYesNoButtonsTheme().getYesButtonTextColor(this.a));
            embeddedFeedbackCreativeQuestion.Appearance.NoButtonBorderColor = this.a.getHexColor(embeddedAppFeedbackTheme.getYesNoButtonsTheme().getNoButtonBorderColor(this.a));
            embeddedFeedbackCreativeQuestion.Appearance.NoButtonFillColor = this.a.getHexColor(embeddedAppFeedbackTheme.getYesNoButtonsTheme().getNoButtonFillColor(this.a));
            embeddedFeedbackCreativeQuestion.Appearance.NoButtonTextColor = this.a.getHexColor(embeddedAppFeedbackTheme.getYesNoButtonsTheme().getNoButtonTextColor(this.a));
            embeddedFeedbackCreativeQuestion.Appearance.ThumbUpBorderColor = this.a.getHexColor(embeddedAppFeedbackTheme.getThumbsButtonsTheme().getThumbUpBorderColor(this.a));
            embeddedFeedbackCreativeQuestion.Appearance.ThumbUpFillColor = this.a.getHexColor(embeddedAppFeedbackTheme.getThumbsButtonsTheme().getThumbUpFillColor(this.a));
            embeddedFeedbackCreativeQuestion.Appearance.ThumbDownBorderColor = this.a.getHexColor(embeddedAppFeedbackTheme.getThumbsButtonsTheme().getThumbDownBorderColor(this.a));
            embeddedFeedbackCreativeQuestion.Appearance.ThumbDownFillColor = this.a.getHexColor(embeddedAppFeedbackTheme.getThumbsButtonsTheme().getThumbDownFillColor(this.a));
            embeddedFeedbackCreativeQuestion.Appearance.RadioButtonFillColor = this.a.getHexColor(embeddedAppFeedbackTheme.getMultipleChoiceTheme().getRadioButtonsTheme().getSelectedCircleColor(this.a));
            embeddedFeedbackCreativeQuestion.Appearance.RadioButtonUnselectedCircleColor = this.a.getHexColor(embeddedAppFeedbackTheme.getMultipleChoiceTheme().getRadioButtonsTheme().getUnselectedCircleColor(this.a));
        }
        EmbeddedFeedbackCreativeQuestion embeddedFeedbackCreativeQuestion2 = embeddedFeedbackCreativeOptionsM1241clone.Questions.get(0);
        if (embeddedFeedbackCreativeQuestion2 != null) {
            embeddedFeedbackCreativeQuestion2.Appearance.QuestionTextColor = this.a.getHexColor(embeddedAppFeedbackTheme.getInitialQuestionTheme().getColor(this.a));
        }
        EmbeddedFeedbackCreativeQuestion embeddedFeedbackCreativeQuestionD = l.d(embeddedFeedbackCreativeOptionsM1241clone.Questions);
        if (embeddedFeedbackCreativeQuestionD != null) {
            embeddedFeedbackCreativeQuestionD.Appearance.QuestionTextColor = this.a.getHexColor(embeddedAppFeedbackTheme.getThankYouTheme().getColor(this.a));
        }
        return embeddedFeedbackCreativeOptionsM1241clone;
    }
}
