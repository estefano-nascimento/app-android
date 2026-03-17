package br.com.xpinc.stock.services.survey.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0010J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0010J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0010J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J`\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b#\u0010\u001dJ\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u0010J\u001d\u0010)\u001a\u00020(2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u001b¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010-\u001a\u0004\b.\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b/\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010+\u001a\u0004\b0\u0010\u0010R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010+\u001a\u0004\b1\u0010\u0010R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010+\u001a\u0004\b2\u0010\u0010R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00103\u001a\u0004\b4\u0010\u0018"}, d2 = {"Lbr/com/xpinc/stock/services/survey/domain/model/Question;", "Landroid/os/Parcelable;", "", "id", "Lbr/com/xpinc/stock/services/survey/domain/model/QuestionType;", "type", "screenTitle", "mainTitle", "mainText", "questionTitle", "", "Lbr/com/xpinc/stock/services/survey/domain/model/Answer;", "answers", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/stock/services/survey/domain/model/QuestionType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/stock/services/survey/domain/model/QuestionType;", "component3", "component4", "component5", "component6", "component7", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/stock/services/survey/domain/model/QuestionType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/stock/services/survey/domain/model/Question;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getId", "Lbr/com/xpinc/stock/services/survey/domain/model/QuestionType;", "getType", "getScreenTitle", "getMainTitle", "getMainText", "getQuestionTitle", "Ljava/util/List;", "getAnswers"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Question implements Parcelable {
    public static final Parcelable.Creator<Question> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final List<Answer> answers;
    private final String id;
    private final String mainText;
    private final String mainTitle;
    private final String questionTitle;
    private final String screenTitle;
    private final QuestionType type;

    public Question(String str, QuestionType questionType, String str2, String str3, String str4, String str5, List<Answer> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(questionType, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.id = str;
        this.type = questionType;
        this.screenTitle = str2;
        this.mainTitle = str3;
        this.mainText = str4;
        this.questionTitle = str5;
        this.answers = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.id);
        dest.writeString(this.type.name());
        dest.writeString(this.screenTitle);
        dest.writeString(this.mainTitle);
        dest.writeString(this.mainText);
        dest.writeString(this.questionTitle);
        List<Answer> list = this.answers;
        dest.writeInt(list.size());
        Iterator<Answer> it = list.iterator();
        while (it.hasNext()) {
            int i4 = IsEnabledMessageCompanion + 15;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            it.next().writeToParcel(dest, flags);
        }
        int i6 = IsEnabledMessageCompanion + 13;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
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
        StringBuilder sb = new StringBuilder("Question(id=");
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
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 107;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.id.hashCode();
        int iHashCode3 = this.type.hashCode();
        int iHashCode4 = this.screenTitle.hashCode();
        int iHashCode5 = this.mainTitle.hashCode();
        String str = this.mainText;
        int iHashCode6 = 0;
        if (str == null) {
            int i2 = IsEnabledMessage + 119;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.questionTitle;
        if (str2 != null) {
            int i4 = IsEnabledMessage + 17;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            iHashCode6 = str2.hashCode();
            int i6 = IsEnabledMessage + 117;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 3 % 2;
            }
        }
        return (((((((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode) * 31) + iHashCode6) * 31) + this.answers.hashCode();
    }

    public final QuestionType getType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        QuestionType questionType = this.type;
        int i4 = i3 + 91;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return questionType;
        }
        throw null;
    }

    public final String getScreenTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.screenTitle;
        int i4 = i3 + 35;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getQuestionTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 83;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.questionTitle;
        int i5 = i2 + 47;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getMainTitle() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            str = this.mainTitle;
            int i4 = 23 / 0;
        } else {
            str = this.mainTitle;
        }
        int i5 = i3 + 69;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getMainText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 13;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.mainText;
        int i5 = i2 + 113;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.id;
        int i5 = i3 + 13;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final List<Answer> getAnswers() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 101;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        List<Answer> list = this.answers;
        int i4 = i2 + 57;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof Question)) {
            return false;
        }
        Question question = (Question) other;
        if (!Intrinsics.areEqual(this.id, question.id)) {
            int i2 = IsEnabledMessage;
            int i3 = i2 + 117;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 91;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 15 / 0;
            }
            return false;
        }
        if (this.type != question.type) {
            int i7 = IsEnabledMessageCompanion + 121;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.screenTitle, question.screenTitle)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.mainTitle, question.mainTitle)) {
            int i9 = IsEnabledMessage + 23;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.mainText, question.mainText)) {
            return Intrinsics.areEqual(this.questionTitle, question.questionTitle) && !(Intrinsics.areEqual(this.answers, question.answers) ^ true);
        }
        int i11 = IsEnabledMessageCompanion + 3;
        IsEnabledMessage = i11 % 128;
        int i12 = i11 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 93;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return 0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Question copy(String id, QuestionType type, String screenTitle, String mainTitle, String mainText, String questionTitle, List<Answer> answers) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(type, "");
        Intrinsics.checkNotNullParameter(screenTitle, "");
        Intrinsics.checkNotNullParameter(mainTitle, "");
        Intrinsics.checkNotNullParameter(answers, "");
        Question question = new Question(id, type, screenTitle, mainTitle, mainText, questionTitle, answers);
        int i2 = IsEnabledMessageCompanion + 59;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return question;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<Answer> component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<Answer> list = this.answers;
        if (i3 != 0) {
            int i4 = 51 / 0;
        }
        return list;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 25;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.questionTitle;
        int i5 = i2 + 113;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 19;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.mainText;
        int i5 = i2 + 51;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<Question> {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Question[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 65;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            Question[] questionArrColorUtilsCompanion = ColorUtilsCompanion(i);
            if (i4 != 0) {
                int i5 = 45 / 0;
            }
            int i6 = ColorUtilsCompanion + 63;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return questionArrColorUtilsCompanion;
        }

        private static Question[] ColorUtilsCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils;
            int i4 = i3 + 87;
            ColorUtilsCompanion = i4 % 128;
            Question[] questionArr = new Question[i];
            if (i4 % 2 == 0) {
                int i5 = 66 / 0;
            }
            int i6 = i3 + 83;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return questionArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Question createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 59;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return IsEnabledMessage(parcel);
            }
            IsEnabledMessage(parcel);
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static Question IsEnabledMessage(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            String string = parcel.readString();
            QuestionType questionTypeValueOf = QuestionType.valueOf(parcel.readString());
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            int i3 = ColorUtilsCompanion + 7;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 0;
            while (i5 != i2) {
                int i6 = ColorUtils + 85;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    arrayList.add(Answer.CREATOR.createFromParcel(parcel));
                    i5 += 2;
                } else {
                    arrayList.add(Answer.CREATOR.createFromParcel(parcel));
                    i5++;
                }
            }
            return new Question(string, questionTypeValueOf, string2, string3, string4, string5, arrayList);
        }
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.mainTitle;
        if (i3 == 0) {
            int i4 = 55 / 0;
        }
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.screenTitle;
        int i5 = i3 + 55;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final QuestionType component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        QuestionType questionType = this.type;
        int i5 = i3 + 111;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return questionType;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 57;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.id;
        int i5 = i2 + 43;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Question copy$default(Question question, String str, QuestionType questionType, String str2, String str3, String str4, String str5, List list, int i, Object obj) {
        String str6;
        String str7;
        List list2;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 117;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 105;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            str6 = question.id;
        } else {
            str6 = str;
        }
        QuestionType questionType2 = (i & 2) != 0 ? question.type : questionType;
        String str8 = (i & 4) != 0 ? question.screenTitle : str2;
        String str9 = (i & 8) != 0 ? question.mainTitle : str3;
        String str10 = (i & 16) != 0 ? question.mainText : str4;
        if ((i & 32) != 0) {
            int i8 = IsEnabledMessageCompanion + 91;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 == 0) {
                String str11 = question.questionTitle;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str7 = question.questionTitle;
        } else {
            str7 = str5;
        }
        if ((i & 64) != 0) {
            int i9 = IsEnabledMessageCompanion;
            int i10 = i9 + 85;
            IsEnabledMessage = i10 % 128;
            if (i10 % 2 == 0) {
                list2 = question.answers;
                int i11 = 99 / 0;
            } else {
                list2 = question.answers;
            }
            int i12 = i9 + 5;
            IsEnabledMessage = i12 % 128;
            int i13 = i12 % 2;
        } else {
            list2 = list;
        }
        return question.copy(str6, questionType2, str8, str9, str10, str7, list2);
    }

    static {
        int i = FlutterError + 97;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
