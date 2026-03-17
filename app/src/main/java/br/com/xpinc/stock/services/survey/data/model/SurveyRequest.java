package br.com.xpinc.stock.services.survey.data.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/services/survey/data/model/SurveyRequest;", "", "", "Lbr/com/xpinc/stock/services/survey/data/model/AnswerRequest;", "answers", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lbr/com/xpinc/stock/services/survey/data/model/SurveyRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getAnswers"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SurveyRequest {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final List<AnswerRequest> answers;

    public SurveyRequest(List<AnswerRequest> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.answers = list;
    }

    public final String toString() {
        int i = 2 % 2;
        List<AnswerRequest> list = this.answers;
        StringBuilder sb = new StringBuilder("SurveyRequest(answers=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 75;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        List<AnswerRequest> list = this.answers;
        if (i3 != 0) {
            return list.hashCode();
        }
        list.hashCode();
        throw null;
    }

    public final List<AnswerRequest> getAnswers() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 31;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        List<AnswerRequest> list = this.answers;
        int i5 = i2 + 63;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 45;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        int i5 = i3 % 2;
        if (this == other) {
            int i6 = i2 + 45;
            IsEnabledMessageCompanion = i6 % 128;
            return i6 % 2 == 0;
        }
        if (other instanceof SurveyRequest) {
            if (Intrinsics.areEqual(this.answers, ((SurveyRequest) other).answers)) {
                return true;
            }
            int i7 = FlutterError + 47;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        int i9 = i4 + 9;
        FlutterError = i9 % 128;
        int i10 = i9 % 2;
        int i11 = i4 + 17;
        FlutterError = i11 % 128;
        int i12 = i11 % 2;
        return false;
    }

    public final SurveyRequest copy(List<AnswerRequest> answers) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(answers, "");
        SurveyRequest surveyRequest = new SurveyRequest(answers);
        int i2 = FlutterError + 49;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return surveyRequest;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<AnswerRequest> component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<AnswerRequest> list = this.answers;
        if (i3 != 0) {
            int i4 = 64 / 0;
        }
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SurveyRequest copy$default(SurveyRequest surveyRequest, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 59;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        int i5 = i & 1;
        if (i3 % 2 == 0 ? i5 != 0 : i5 != 0) {
            int i6 = i4 + 61;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            list = surveyRequest.answers;
        }
        return surveyRequest.copy(list);
    }
}
