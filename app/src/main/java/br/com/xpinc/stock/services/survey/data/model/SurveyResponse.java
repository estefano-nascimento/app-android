package br.com.xpinc.stock.services.survey.data.model;

import br.com.xpinc.stock.services.survey.domain.model.Survey;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ*\u0010\u0010\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\u001f\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/services/survey/data/model/SurveyResponse;", "", "", "Lbr/com/xpinc/stock/services/survey/data/model/QuestionResponse;", "questions", "Lbr/com/xpinc/stock/services/survey/data/model/FooterResponse;", "footer", "<init>", "(Ljava/util/List;Lbr/com/xpinc/stock/services/survey/data/model/FooterResponse;)V", "Lbr/com/xpinc/stock/services/survey/domain/model/Survey;", "toDomain", "()Lbr/com/xpinc/stock/services/survey/domain/model/Survey;", "component1", "()Ljava/util/List;", "component2", "()Lbr/com/xpinc/stock/services/survey/data/model/FooterResponse;", "copy", "(Ljava/util/List;Lbr/com/xpinc/stock/services/survey/data/model/FooterResponse;)Lbr/com/xpinc/stock/services/survey/data/model/SurveyResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getQuestions", "Lbr/com/xpinc/stock/services/survey/data/model/FooterResponse;", "getFooter"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SurveyResponse {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final FooterResponse footer;
    private final List<QuestionResponse> questions;

    public SurveyResponse(List<QuestionResponse> list, FooterResponse footerResponse) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(footerResponse, "");
        this.questions = list;
        this.footer = footerResponse;
    }

    public final Survey toDomain() {
        int i = 2 % 2;
        List<QuestionResponse> list = this.questions;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (!(!it.hasNext())) {
            int i2 = IsEnabledMessageCompanion + 111;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                arrayList.add(((QuestionResponse) it.next()).toDomain());
                throw null;
            }
            arrayList.add(((QuestionResponse) it.next()).toDomain());
        }
        Survey survey = new Survey(arrayList, this.footer.toDomain());
        int i3 = IsEnabledMessageCompanion + 47;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return survey;
    }

    public final String toString() {
        int i = 2 % 2;
        List<QuestionResponse> list = this.questions;
        FooterResponse footerResponse = this.footer;
        StringBuilder sb = new StringBuilder("SurveyResponse(questions=");
        sb.append(list);
        sb.append(", footer=");
        sb.append(footerResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.questions.hashCode();
        return i3 == 0 ? (iHashCode % 107) / this.footer.hashCode() : (iHashCode * 31) + this.footer.hashCode();
    }

    public final List<QuestionResponse> getQuestions() {
        List<QuestionResponse> list;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            list = this.questions;
            int i4 = 65 / 0;
        } else {
            list = this.questions;
        }
        int i5 = i3 + 55;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final FooterResponse getFooter() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 31;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        FooterResponse footerResponse = this.footer;
        int i5 = i2 + 85;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 73 / 0;
        }
        return footerResponse;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SurveyResponse)) {
            return false;
        }
        SurveyResponse surveyResponse = (SurveyResponse) other;
        Object obj = null;
        if (Intrinsics.areEqual(this.questions, surveyResponse.questions)) {
            if (Intrinsics.areEqual(this.footer, surveyResponse.footer)) {
                return true;
            }
            int i2 = ColorUtilsCompanion + 31;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return false;
            }
            obj.hashCode();
            throw null;
        }
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 1;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 101;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return false;
        }
        obj.hashCode();
        throw null;
    }

    public final SurveyResponse copy(List<QuestionResponse> questions, FooterResponse footer) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(questions, "");
        Intrinsics.checkNotNullParameter(footer, "");
        SurveyResponse surveyResponse = new SurveyResponse(questions, footer);
        int i2 = IsEnabledMessageCompanion + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return surveyResponse;
    }

    public final FooterResponse component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        FooterResponse footerResponse = this.footer;
        int i4 = i3 + 37;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return footerResponse;
    }

    public final List<QuestionResponse> component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        List<QuestionResponse> list = this.questions;
        int i4 = i3 + 105;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return list;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SurveyResponse copy$default(SurveyResponse surveyResponse, List list, FooterResponse footerResponse, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            list = surveyResponse.questions;
            int i3 = ColorUtilsCompanion + 19;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        if ((i & 2) != 0) {
            int i5 = ColorUtilsCompanion + 39;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            footerResponse = surveyResponse.footer;
        }
        return surveyResponse.copy(list, footerResponse);
    }
}
