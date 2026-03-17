package br.com.xpinc.stock.services.survey.data.model;

import br.com.xpinc.stock.services.survey.domain.model.Question;
import br.com.xpinc.stock.services.survey.domain.model.QuestionType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0013J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0013J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0013J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0013J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ`\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b%\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010(\u001a\u0004\b)\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010&\u001a\u0004\b*\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b+\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010&\u001a\u0004\b,\u0010\u0013R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010&\u001a\u0004\b-\u0010\u0013R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010.\u001a\u0004\b/\u0010\u001b"}, d2 = {"Lbr/com/xpinc/stock/services/survey/data/model/QuestionResponse;", "", "", "id", "Lbr/com/xpinc/stock/services/survey/data/model/QuestionTypeResponse;", "type", "screenTitle", "mainTitle", "mainText", "questionTitle", "", "Lbr/com/xpinc/stock/services/survey/data/model/AnswerResponse;", "answers", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/stock/services/survey/data/model/QuestionTypeResponse;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "Lbr/com/xpinc/stock/services/survey/domain/model/Question;", "toDomain", "()Lbr/com/xpinc/stock/services/survey/domain/model/Question;", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/stock/services/survey/data/model/QuestionTypeResponse;", "component3", "component4", "component5", "component6", "component7", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/stock/services/survey/data/model/QuestionTypeResponse;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/stock/services/survey/data/model/QuestionResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId", "Lbr/com/xpinc/stock/services/survey/data/model/QuestionTypeResponse;", "getType", "getScreenTitle", "getMainTitle", "getMainText", "getQuestionTitle", "Ljava/util/List;", "getAnswers"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class QuestionResponse {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final List<AnswerResponse> answers;
    private final String id;
    private final String mainText;
    private final String mainTitle;
    private final String questionTitle;
    private final String screenTitle;
    private final QuestionTypeResponse type;

    public QuestionResponse(String str, QuestionTypeResponse questionTypeResponse, String str2, String str3, String str4, String str5, List<AnswerResponse> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(questionTypeResponse, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.id = str;
        this.type = questionTypeResponse;
        this.screenTitle = str2;
        this.mainTitle = str3;
        this.mainText = str4;
        this.questionTitle = str5;
        this.answers = list;
    }

    public final Question toDomain() {
        int i = 2 % 2;
        String str = this.id;
        QuestionType domain = this.type.toDomain();
        String str2 = this.screenTitle;
        String str3 = this.mainTitle;
        String str4 = this.mainText;
        String str5 = this.questionTitle;
        List<AnswerResponse> list = this.answers;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (!(!it.hasNext())) {
            int i2 = IsEnabledMessageCompanion + 23;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                arrayList.add(((AnswerResponse) it.next()).toDomain());
                throw null;
            }
            arrayList.add(((AnswerResponse) it.next()).toDomain());
        }
        Question question = new Question(str, domain, str2, str3, str4, str5, arrayList);
        int i3 = ColorUtilsCompanion + 27;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return question;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        QuestionTypeResponse questionTypeResponse = this.type;
        String str2 = this.screenTitle;
        String str3 = this.mainTitle;
        String str4 = this.mainText;
        String str5 = this.questionTitle;
        List<AnswerResponse> list = this.answers;
        StringBuilder sb = new StringBuilder("QuestionResponse(id=");
        sb.append(str);
        sb.append(", type=");
        sb.append(questionTypeResponse);
        sb.append(", screenTitle=");
        sb.append(str2);
        sb.append(", mainTitle=");
        sb.append(str3);
        sb.append(", mainText=");
        sb.append(str4);
        sb.append(", questionTitle=");
        sb.append(str5);
        sb.append(", answers=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 121;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004a A[PHI: r1 r3 r4 r5 r6
      0x004a: PHI (r1v20 int) = (r1v5 int), (r1v22 int) binds: [B:8:0x0046, B:5:0x0029] A[DONT_GENERATE, DONT_INLINE]
      0x004a: PHI (r3v4 int) = (r3v1 int), (r3v6 int) binds: [B:8:0x0046, B:5:0x0029] A[DONT_GENERATE, DONT_INLINE]
      0x004a: PHI (r4v4 int) = (r4v1 int), (r4v6 int) binds: [B:8:0x0046, B:5:0x0029] A[DONT_GENERATE, DONT_INLINE]
      0x004a: PHI (r5v4 int) = (r5v1 int), (r5v6 int) binds: [B:8:0x0046, B:5:0x0029] A[DONT_GENERATE, DONT_INLINE]
      0x004a: PHI (r6v3 java.lang.String) = (r6v0 java.lang.String), (r6v5 java.lang.String) binds: [B:8:0x0046, B:5:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0048 A[PHI: r1 r3 r4 r5
      0x0048: PHI (r1v6 int) = (r1v5 int), (r1v22 int) binds: [B:8:0x0046, B:5:0x0029] A[DONT_GENERATE, DONT_INLINE]
      0x0048: PHI (r3v2 int) = (r3v1 int), (r3v6 int) binds: [B:8:0x0046, B:5:0x0029] A[DONT_GENERATE, DONT_INLINE]
      0x0048: PHI (r4v2 int) = (r4v1 int), (r4v6 int) binds: [B:8:0x0046, B:5:0x0029] A[DONT_GENERATE, DONT_INLINE]
      0x0048: PHI (r5v2 int) = (r5v1 int), (r5v6 int) binds: [B:8:0x0046, B:5:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r9 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.services.survey.data.model.QuestionResponse.IsEnabledMessageCompanion
            int r1 = r1 + 93
            int r2 = r1 % 128
            br.com.xpinc.stock.services.survey.data.model.QuestionResponse.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L2c
            java.lang.String r1 = r9.id
            int r1 = r1.hashCode()
            br.com.xpinc.stock.services.survey.data.model.QuestionTypeResponse r3 = r9.type
            int r3 = r3.hashCode()
            java.lang.String r4 = r9.screenTitle
            int r4 = r4.hashCode()
            java.lang.String r5 = r9.mainTitle
            int r5 = r5.hashCode()
            java.lang.String r6 = r9.mainText
            if (r6 != 0) goto L4a
            goto L48
        L2c:
            java.lang.String r1 = r9.id
            int r1 = r1.hashCode()
            br.com.xpinc.stock.services.survey.data.model.QuestionTypeResponse r3 = r9.type
            int r3 = r3.hashCode()
            java.lang.String r4 = r9.screenTitle
            int r4 = r4.hashCode()
            java.lang.String r5 = r9.mainTitle
            int r5 = r5.hashCode()
            java.lang.String r6 = r9.mainText
            if (r6 != 0) goto L4a
        L48:
            r6 = r2
            goto L4e
        L4a:
            int r6 = r6.hashCode()
        L4e:
            java.lang.String r7 = r9.questionTitle
            if (r7 == 0) goto L5f
            int r2 = br.com.xpinc.stock.services.survey.data.model.QuestionResponse.ColorUtilsCompanion
            int r2 = r2 + 81
            int r8 = r2 % 128
            br.com.xpinc.stock.services.survey.data.model.QuestionResponse.IsEnabledMessageCompanion = r8
            int r2 = r2 % r0
            int r2 = r7.hashCode()
        L5f:
            int r1 = r1 * 31
            int r1 = r1 + r3
            int r1 = r1 * 31
            int r1 = r1 + r4
            int r1 = r1 * 31
            int r1 = r1 + r5
            int r1 = r1 * 31
            int r1 = r1 + r6
            int r1 = r1 * 31
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.util.List<br.com.xpinc.stock.services.survey.data.model.AnswerResponse> r0 = r9.answers
            int r0 = r0.hashCode()
            int r1 = r1 + r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.survey.data.model.QuestionResponse.hashCode():int");
    }

    public final QuestionTypeResponse getType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        QuestionTypeResponse questionTypeResponse = this.type;
        if (i3 == 0) {
            int i4 = 48 / 0;
        }
        return questionTypeResponse;
    }

    public final String getScreenTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.screenTitle;
        }
        throw null;
    }

    public final String getQuestionTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.questionTitle;
        int i5 = i3 + 121;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getMainTitle() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            str = this.mainTitle;
            int i4 = 52 / 0;
        } else {
            str = this.mainTitle;
        }
        int i5 = i3 + 49;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getMainText() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 101;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.mainText;
        int i5 = i2 + 123;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 51;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.id;
        int i5 = i2 + 77;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<AnswerResponse> getAnswers() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 29;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<AnswerResponse> list = this.answers;
        int i5 = i2 + 81;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 53 / 0;
        }
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuestionResponse)) {
            return false;
        }
        QuestionResponse questionResponse = (QuestionResponse) other;
        if (!Intrinsics.areEqual(this.id, questionResponse.id)) {
            int i2 = ColorUtilsCompanion + 57;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (this.type != questionResponse.type) {
            int i4 = IsEnabledMessageCompanion + 27;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.screenTitle, questionResponse.screenTitle)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.mainTitle, questionResponse.mainTitle)) {
            int i6 = ColorUtilsCompanion + 35;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.mainText, questionResponse.mainText)) {
            int i8 = ColorUtilsCompanion + 113;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.questionTitle, questionResponse.questionTitle)) {
            int i10 = ColorUtilsCompanion + 59;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.answers, questionResponse.answers)) {
            return true;
        }
        int i12 = ColorUtilsCompanion + 65;
        int i13 = i12 % 128;
        IsEnabledMessageCompanion = i13;
        int i14 = i12 % 2;
        int i15 = i13 + 69;
        ColorUtilsCompanion = i15 % 128;
        if (i15 % 2 != 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final QuestionResponse copy(String id, QuestionTypeResponse type, String screenTitle, String mainTitle, String mainText, String questionTitle, List<AnswerResponse> answers) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(type, "");
        Intrinsics.checkNotNullParameter(screenTitle, "");
        Intrinsics.checkNotNullParameter(mainTitle, "");
        Intrinsics.checkNotNullParameter(answers, "");
        QuestionResponse questionResponse = new QuestionResponse(id, type, screenTitle, mainTitle, mainText, questionTitle, answers);
        int i2 = ColorUtilsCompanion + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return questionResponse;
    }

    public final List<AnswerResponse> component7() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        List<AnswerResponse> list = this.answers;
        int i5 = i3 + 111;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.questionTitle;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 37;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.mainText;
        int i5 = i2 + 25;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 67;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.mainTitle;
        int i5 = i2 + 103;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 41;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.screenTitle;
        int i4 = i2 + 91;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final QuestionTypeResponse component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        QuestionTypeResponse questionTypeResponse = this.type;
        int i4 = i3 + 21;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return questionTypeResponse;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 125;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.id;
            int i4 = 64 / 0;
        } else {
            str = this.id;
        }
        int i5 = i2 + 89;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QuestionResponse copy$default(QuestionResponse questionResponse, String str, QuestionTypeResponse questionTypeResponse, String str2, String str3, String str4, String str5, List list, int i, Object obj) {
        QuestionTypeResponse questionTypeResponse2;
        String str6;
        String str7;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 43;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        String str8 = (i & 1) != 0 ? questionResponse.id : str;
        if ((i & 2) != 0) {
            int i6 = i3 + 89;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                QuestionTypeResponse questionTypeResponse3 = questionResponse.type;
                throw null;
            }
            questionTypeResponse2 = questionResponse.type;
        } else {
            questionTypeResponse2 = questionTypeResponse;
        }
        String str9 = (i & 4) != 0 ? questionResponse.screenTitle : str2;
        if ((i & 8) != 0) {
            int i7 = i3 + 99;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            str6 = questionResponse.mainTitle;
        } else {
            str6 = str3;
        }
        String str10 = (i & 16) != 0 ? questionResponse.mainText : str4;
        if ((i & 32) != 0) {
            int i9 = i3 + 123;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
            str7 = questionResponse.questionTitle;
            if (i10 == 0) {
                int i11 = 4 / 0;
            }
        } else {
            str7 = str5;
        }
        return questionResponse.copy(str8, questionTypeResponse2, str9, str6, str10, str7, (i & 64) != 0 ? questionResponse.answers : list);
    }
}
