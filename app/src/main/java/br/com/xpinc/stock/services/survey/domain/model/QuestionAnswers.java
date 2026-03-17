package br.com.xpinc.stock.services.survey.domain.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ*\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/services/survey/domain/model/QuestionAnswers;", "", "", "questionId", "", "answersIds", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/stock/services/survey/domain/model/QuestionAnswers;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getQuestionId", "Ljava/util/List;", "getAnswersIds"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class QuestionAnswers {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final List<String> answersIds;
    private final String questionId;

    public QuestionAnswers(String str, List<String> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.questionId = str;
        this.answersIds = list;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.questionId;
        List<String> list = this.answersIds;
        StringBuilder sb = new StringBuilder("QuestionAnswers(questionId=");
        sb.append(str);
        sb.append(", answersIds=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 53;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.questionId.hashCode();
        return i3 == 0 ? (iHashCode / 3) * this.answersIds.hashCode() : (iHashCode * 31) + this.answersIds.hashCode();
    }

    public final String getQuestionId() {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.questionId;
        if (i3 != 0) {
            int i4 = 92 / 0;
        }
        return str;
    }

    public final List<String> getAnswersIds() {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List<String> list = this.answersIds;
        int i4 = i3 + 49;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            int i4 = i3 + 9;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        if (!(other instanceof QuestionAnswers)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.questionId, ((QuestionAnswers) other).questionId)) {
            int i6 = FlutterError + 97;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!(!Intrinsics.areEqual(this.answersIds, r6.answersIds))) {
            return true;
        }
        int i8 = FlutterError + 67;
        ColorUtils = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final QuestionAnswers copy(String questionId, List<String> answersIds) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(questionId, "");
        Intrinsics.checkNotNullParameter(answersIds, "");
        QuestionAnswers questionAnswers = new QuestionAnswers(questionId, answersIds);
        int i2 = ColorUtils + 39;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 25 / 0;
        }
        return questionAnswers;
    }

    public final List<String> component2() {
        List<String> list;
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            list = this.answersIds;
            int i4 = 81 / 0;
        } else {
            list = this.answersIds;
        }
        int i5 = i3 + 25;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            str = this.questionId;
            int i4 = 89 / 0;
        } else {
            str = this.questionId;
        }
        int i5 = i3 + 113;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QuestionAnswers copy$default(QuestionAnswers questionAnswers, String str, List list, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 105;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                String str2 = questionAnswers.questionId;
                throw null;
            }
            str = questionAnswers.questionId;
        }
        if ((i & 2) != 0) {
            int i4 = FlutterError;
            int i5 = i4 + 25;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            List<String> list2 = questionAnswers.answersIds;
            int i7 = i4 + 89;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            list = list2;
        }
        return questionAnswers.copy(str, list);
    }
}
