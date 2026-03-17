package com.qualtrics.digital;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
class EmbeddedFeedbackCreativeOptions implements Cloneable {
    List<EmbeddedFeedbackCreativeQuestion> Questions;
    EmbeddedFeedbackSubmitButtonAppearance SubmitButtonAppearance;
    String SurveyVersionId;
    Map<String, Map<String, String>> Translations;

    @SerializedName("ThemeOverriddenThroughSdk")
    Boolean themeOverriddenThroughSdk = Boolean.FALSE;

    EmbeddedFeedbackCreativeOptions() {
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public EmbeddedFeedbackCreativeOptions m1241clone() {
        try {
            EmbeddedFeedbackCreativeOptions embeddedFeedbackCreativeOptions = (EmbeddedFeedbackCreativeOptions) super.clone();
            embeddedFeedbackCreativeOptions.Questions = new ArrayList();
            Iterator<EmbeddedFeedbackCreativeQuestion> it = this.Questions.iterator();
            while (it.hasNext()) {
                embeddedFeedbackCreativeOptions.Questions.add(it.next().m1242clone());
            }
            embeddedFeedbackCreativeOptions.SubmitButtonAppearance = this.SubmitButtonAppearance.m1244clone();
            return embeddedFeedbackCreativeOptions;
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }
}
