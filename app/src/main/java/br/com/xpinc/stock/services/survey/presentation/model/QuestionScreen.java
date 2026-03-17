package br.com.xpinc.stock.services.survey.presentation.model;

import br.com.xpinc.stock.services.survey.domain.model.Answer;
import br.com.xpinc.stock.services.survey.domain.model.Question;
import br.com.xpinc.stock.services.survey.domain.model.QuestionType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010B#\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0015J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0015J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0015J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0015J\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0015J\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0015Jv\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%J\u0010\u0010'\u001a\u00020&HÖ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b)\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010,\u001a\u0004\b-\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010*\u001a\u0004\b.\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010*\u001a\u0004\b/\u0010\u0015R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\b0\u0010\u0015R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010*\u001a\u0004\b1\u0010\u0015R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00102\u001a\u0004\b3\u0010\u001dR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010*\u001a\u0004\b4\u0010\u0015R\u001a\u0010\u000e\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010*\u001a\u0004\b5\u0010\u0015"}, d2 = {"Lbr/com/xpinc/stock/services/survey/presentation/model/QuestionScreen;", "", "", "id", "Lbr/com/xpinc/stock/services/survey/domain/model/QuestionType;", "type", "screenTitle", "mainTitle", "mainText", "questionTitle", "", "Lbr/com/xpinc/stock/services/survey/domain/model/Answer;", "answers", "checkbox", "button", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/stock/services/survey/domain/model/QuestionType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "Lbr/com/xpinc/stock/services/survey/domain/model/Question;", "question", "(Lbr/com/xpinc/stock/services/survey/domain/model/Question;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/stock/services/survey/domain/model/QuestionType;", "component3", "component4", "component5", "component6", "component7", "()Ljava/util/List;", "component8", "component9", "copy", "(Ljava/lang/String;Lbr/com/xpinc/stock/services/survey/domain/model/QuestionType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/services/survey/presentation/model/QuestionScreen;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId", "Lbr/com/xpinc/stock/services/survey/domain/model/QuestionType;", "getType", "getScreenTitle", "getMainTitle", "getMainText", "getQuestionTitle", "Ljava/util/List;", "getAnswers", "getCheckbox", "getButton"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class QuestionScreen {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final List<Answer> answers;
    private final String button;
    private final String checkbox;
    private final String id;
    private final String mainText;
    private final String mainTitle;
    private final String questionTitle;
    private final String screenTitle;
    private final QuestionType type;

    public QuestionScreen(String str, QuestionType questionType, String str2, String str3, String str4, String str5, List<Answer> list, String str6, String str7) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(questionType, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(str7, "");
        this.id = str;
        this.type = questionType;
        this.screenTitle = str2;
        this.mainTitle = str3;
        this.mainText = str4;
        this.questionTitle = str5;
        this.answers = list;
        this.checkbox = str6;
        this.button = str7;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public QuestionScreen(Question question, String str, String str2) {
        this(question.getId(), question.getType(), question.getScreenTitle(), question.getMainTitle(), question.getMainText(), question.getQuestionTitle(), question.getAnswers(), str, str2);
        Intrinsics.checkNotNullParameter(question, "");
        Intrinsics.checkNotNullParameter(str2, "");
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        QuestionType questionType = this.type;
        String str2 = this.screenTitle;
        String str3 = this.mainTitle;
        String str4 = this.mainText;
        String str5 = this.questionTitle;
        List<Answer> list = this.answers;
        String str6 = this.checkbox;
        String str7 = this.button;
        StringBuilder sb = new StringBuilder("QuestionScreen(id=");
        sb.append(str);
        sb.append(", type=");
        sb.append(questionType);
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
        sb.append(", checkbox=");
        sb.append(str6);
        sb.append(", button=");
        sb.append(str7);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 83;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 63 / 0;
        }
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0057 A[PHI: r1 r3 r4 r5 r6
      0x0057: PHI (r1v24 int) = (r1v5 int), (r1v26 int) binds: [B:8:0x0046, B:5:0x0029] A[DONT_GENERATE, DONT_INLINE]
      0x0057: PHI (r3v4 int) = (r3v1 int), (r3v6 int) binds: [B:8:0x0046, B:5:0x0029] A[DONT_GENERATE, DONT_INLINE]
      0x0057: PHI (r4v4 int) = (r4v1 int), (r4v6 int) binds: [B:8:0x0046, B:5:0x0029] A[DONT_GENERATE, DONT_INLINE]
      0x0057: PHI (r5v4 int) = (r5v1 int), (r5v6 int) binds: [B:8:0x0046, B:5:0x0029] A[DONT_GENERATE, DONT_INLINE]
      0x0057: PHI (r6v8 java.lang.String) = (r6v0 java.lang.String), (r6v9 java.lang.String) binds: [B:8:0x0046, B:5:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0048 A[PHI: r1 r3 r4 r5
      0x0048: PHI (r1v6 int) = (r1v5 int), (r1v26 int) binds: [B:8:0x0046, B:5:0x0029] A[DONT_GENERATE, DONT_INLINE]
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
            int r1 = br.com.xpinc.stock.services.survey.presentation.model.QuestionScreen.ColorUtilsCompanion
            int r1 = r1 + 33
            int r2 = r1 % 128
            br.com.xpinc.stock.services.survey.presentation.model.QuestionScreen.FlutterError = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L2c
            java.lang.String r1 = r9.id
            int r1 = r1.hashCode()
            br.com.xpinc.stock.services.survey.domain.model.QuestionType r3 = r9.type
            int r3 = r3.hashCode()
            java.lang.String r4 = r9.screenTitle
            int r4 = r4.hashCode()
            java.lang.String r5 = r9.mainTitle
            int r5 = r5.hashCode()
            java.lang.String r6 = r9.mainText
            if (r6 != 0) goto L57
            goto L48
        L2c:
            java.lang.String r1 = r9.id
            int r1 = r1.hashCode()
            br.com.xpinc.stock.services.survey.domain.model.QuestionType r3 = r9.type
            int r3 = r3.hashCode()
            java.lang.String r4 = r9.screenTitle
            int r4 = r4.hashCode()
            java.lang.String r5 = r9.mainTitle
            int r5 = r5.hashCode()
            java.lang.String r6 = r9.mainText
            if (r6 != 0) goto L57
        L48:
            int r6 = br.com.xpinc.stock.services.survey.presentation.model.QuestionScreen.ColorUtilsCompanion
            int r6 = r6 + 31
            int r7 = r6 % 128
            br.com.xpinc.stock.services.survey.presentation.model.QuestionScreen.FlutterError = r7
            int r6 = r6 % r0
            if (r6 != 0) goto L55
            int r0 = r0 % 3
        L55:
            r0 = r2
            goto L5b
        L57:
            int r0 = r6.hashCode()
        L5b:
            java.lang.String r6 = r9.questionTitle
            if (r6 != 0) goto L61
            r6 = r2
            goto L65
        L61:
            int r6 = r6.hashCode()
        L65:
            java.util.List<br.com.xpinc.stock.services.survey.domain.model.Answer> r7 = r9.answers
            int r7 = r7.hashCode()
            java.lang.String r8 = r9.checkbox
            if (r8 == 0) goto L73
            int r2 = r8.hashCode()
        L73:
            int r1 = r1 * 31
            int r1 = r1 + r3
            int r1 = r1 * 31
            int r1 = r1 + r4
            int r1 = r1 * 31
            int r1 = r1 + r5
            int r1 = r1 * 31
            int r1 = r1 + r0
            int r1 = r1 * 31
            int r1 = r1 + r6
            int r1 = r1 * 31
            int r1 = r1 + r7
            int r1 = r1 * 31
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.lang.String r0 = r9.button
            int r0 = r0.hashCode()
            int r1 = r1 + r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.survey.presentation.model.QuestionScreen.hashCode():int");
    }

    public final QuestionType getType() {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        QuestionType questionType = this.type;
        int i5 = i3 + 9;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return questionType;
    }

    public final String getScreenTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.screenTitle;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getQuestionTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 67;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.questionTitle;
        int i5 = i2 + 3;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getMainTitle() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 121;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.mainTitle;
        int i5 = i2 + 57;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getMainText() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.mainText;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.id;
        if (i3 == 0) {
            int i4 = 48 / 0;
        }
        return str;
    }

    public final String getCheckbox() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 85;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.checkbox;
        int i5 = i2 + 79;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getButton() {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.button;
        }
        throw null;
    }

    public final List<Answer> getAnswers() {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.answers;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 81;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        int i5 = i3 % 2;
        if (this == other) {
            int i6 = i4 + 17;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return true;
        }
        if (!(other instanceof QuestionScreen)) {
            int i8 = i2 + 21;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            int i10 = i2 + 81;
            ColorUtilsCompanion = i10 % 128;
            if (i10 % 2 == 0) {
                return false;
            }
            throw null;
        }
        QuestionScreen questionScreen = (QuestionScreen) other;
        if (!Intrinsics.areEqual(this.id, questionScreen.id)) {
            int i11 = ColorUtilsCompanion + 109;
            FlutterError = i11 % 128;
            int i12 = i11 % 2;
            return false;
        }
        if (this.type != questionScreen.type || !Intrinsics.areEqual(this.screenTitle, questionScreen.screenTitle) || (!Intrinsics.areEqual(this.mainTitle, questionScreen.mainTitle))) {
            return false;
        }
        if (Intrinsics.areEqual(this.mainText, questionScreen.mainText)) {
            return Intrinsics.areEqual(this.questionTitle, questionScreen.questionTitle) && Intrinsics.areEqual(this.answers, questionScreen.answers) && Intrinsics.areEqual(this.checkbox, questionScreen.checkbox) && Intrinsics.areEqual(this.button, questionScreen.button);
        }
        int i13 = FlutterError + 109;
        ColorUtilsCompanion = i13 % 128;
        return i13 % 2 != 0;
    }

    public final QuestionScreen copy(String id, QuestionType type, String screenTitle, String mainTitle, String mainText, String questionTitle, List<Answer> answers, String checkbox, String button) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(type, "");
        Intrinsics.checkNotNullParameter(screenTitle, "");
        Intrinsics.checkNotNullParameter(mainTitle, "");
        Intrinsics.checkNotNullParameter(answers, "");
        Intrinsics.checkNotNullParameter(button, "");
        QuestionScreen questionScreen = new QuestionScreen(id, type, screenTitle, mainTitle, mainText, questionTitle, answers, checkbox, button);
        int i2 = ColorUtilsCompanion + 27;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return questionScreen;
    }

    public final String component9() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.button;
        int i5 = i3 + 103;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component8() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.checkbox;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<Answer> component7() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        List<Answer> list = this.answers;
        int i5 = i3 + 103;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.questionTitle;
        int i5 = i3 + 121;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.mainText;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.mainTitle;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.screenTitle;
        }
        throw null;
    }

    public final QuestionType component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 63;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        QuestionType questionType = this.type;
        int i5 = i2 + 45;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 58 / 0;
        }
        return questionType;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.id;
        if (i3 != 0) {
            int i4 = 94 / 0;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QuestionScreen copy$default(QuestionScreen questionScreen, String str, QuestionType questionType, String str2, String str3, String str4, String str5, List list, String str6, String str7, int i, Object obj) {
        String str8;
        String str9;
        String str10;
        String str11;
        int i2 = 2 % 2;
        String str12 = (i & 1) != 0 ? questionScreen.id : str;
        QuestionType questionType2 = (i & 2) != 0 ? questionScreen.type : questionType;
        Object obj2 = null;
        if ((i & 4) != 0) {
            int i3 = ColorUtilsCompanion + 79;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                String str13 = questionScreen.screenTitle;
                throw null;
            }
            str8 = questionScreen.screenTitle;
        } else {
            str8 = str2;
        }
        if ((i & 8) != 0) {
            str9 = questionScreen.mainTitle;
            int i4 = FlutterError + 65;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        } else {
            str9 = str3;
        }
        String str14 = (i & 16) != 0 ? questionScreen.mainText : str4;
        if ((i & 32) != 0) {
            int i6 = FlutterError + 97;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                str10 = questionScreen.questionTitle;
                int i7 = 50 / 0;
            } else {
                str10 = questionScreen.questionTitle;
            }
        } else {
            str10 = str5;
        }
        List list2 = (i & 64) != 0 ? questionScreen.answers : list;
        if ((i & 128) != 0) {
            int i8 = ColorUtilsCompanion + 85;
            FlutterError = i8 % 128;
            if (i8 % 2 == 0) {
                String str15 = questionScreen.checkbox;
                obj2.hashCode();
                throw null;
            }
            str11 = questionScreen.checkbox;
        } else {
            str11 = str6;
        }
        return questionScreen.copy(str12, questionType2, str8, str9, str14, str10, list2, str11, (i & 256) != 0 ? questionScreen.button : str7);
    }
}
