package br.com.xpinc.global.customeradditionalquestions.features.domain.model;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u001a\b\u0002\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00140\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\tHÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u001aJ\u0012\u0010#\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b%\u0010&J\u0016\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0003¢\u0006\u0004\b'\u0010(J\"\u0010)\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00140\u0013HÆ\u0003¢\u0006\u0004\b)\u0010(J\u0010\u0010*\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b*\u0010\u001aJ\u009e\u0001\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u001a\b\u0002\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00140\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b+\u0010,J\u001a\u0010.\u001a\u00020\t2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b.\u0010/J\u0010\u00101\u001a\u000200HÖ\u0001¢\u0006\u0004\b1\u00102J\u0010\u00103\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b3\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u00104\u001a\u0004\b5\u0010\u001aR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00106\u001a\u0004\b7\u0010\u001cR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00106\u001a\u0004\b8\u0010\u001cR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00109\u001a\u0004\b:\u0010\u001fR\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010;\u001a\u0004\b\n\u0010!R\u001a\u0010\u000b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00104\u001a\u0004\b<\u0010\u001aR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010=\u001a\u0004\b>\u0010$R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010?\u001a\u0004\b@\u0010&R \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010A\u001a\u0004\bB\u0010(R4\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00140\u00138\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010A\u001a\u0004\bC\u0010(\"\u0004\bD\u0010ER\u001a\u0010\u0016\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u00104\u001a\u0004\bF\u0010\u001a"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Question;", "", "", "id", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Text;", "title", "subtitle", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/QuestionType;", "type", "", "isRequired", "placeholder", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Validation;", "validation", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/DependsOn;", "dependsOn", "", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Option;", "options", "", "Lkotlin/Pair;", "answers", "symbol", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Text;Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Text;Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/QuestionType;ZLjava/lang/String;Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Validation;Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/DependsOn;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Text;", "component3", "component4", "()Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/QuestionType;", "component5", "()Z", "component6", "component7", "()Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Validation;", "component8", "()Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/DependsOn;", "component9", "()Ljava/util/List;", "component10", "component11", "copy", "(Ljava/lang/String;Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Text;Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Text;Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/QuestionType;ZLjava/lang/String;Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Validation;Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/DependsOn;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Question;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Text;", "getTitle", "getSubtitle", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/QuestionType;", "getType", "Z", "getPlaceholder", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Validation;", "getValidation", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/DependsOn;", "getDependsOn", "Ljava/util/List;", "getOptions", "getAnswers", "setAnswers", "(Ljava/util/List;)V", "getSymbol"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Question {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private List<Pair<String, String>> answers;
    private final DependsOn dependsOn;
    private final String id;
    private final boolean isRequired;
    private final List<Option> options;
    private final String placeholder;
    private final Text subtitle;
    private final String symbol;
    private final Text title;
    private final QuestionType type;
    private final Validation validation;

    public Question(String str, Text text, Text text2, QuestionType questionType, boolean z, String str2, Validation validation, DependsOn dependsOn, List<Option> list, List<Pair<String, String>> list2, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(questionType, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.id = str;
        this.title = text;
        this.subtitle = text2;
        this.type = questionType;
        this.isRequired = z;
        this.placeholder = str2;
        this.validation = validation;
        this.dependsOn = dependsOn;
        this.options = list;
        this.answers = list2;
        this.symbol = str3;
    }

    public /* synthetic */ Question(String str, Text text, Text text2, QuestionType questionType, boolean z, String str2, Validation validation, DependsOn dependsOn, List list, List list2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        List list3;
        if ((i & 512) != 0) {
            ArrayList arrayList = new ArrayList();
            int i2 = ColorUtils + 51;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            list3 = arrayList;
        } else {
            list3 = list2;
        }
        this(str, text, text2, questionType, z, str2, validation, dependsOn, list, list3, str3);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        Text text = this.title;
        Text text2 = this.subtitle;
        QuestionType questionType = this.type;
        boolean z = this.isRequired;
        String str2 = this.placeholder;
        Validation validation = this.validation;
        DependsOn dependsOn = this.dependsOn;
        List<Option> list = this.options;
        List<Pair<String, String>> list2 = this.answers;
        String str3 = this.symbol;
        StringBuilder sb = new StringBuilder("Question(id=");
        sb.append(str);
        sb.append(", title=");
        sb.append(text);
        sb.append(", subtitle=");
        sb.append(text2);
        sb.append(", type=");
        sb.append(questionType);
        sb.append(", isRequired=");
        sb.append(z);
        sb.append(", placeholder=");
        sb.append(str2);
        sb.append(", validation=");
        sb.append(validation);
        sb.append(", dependsOn=");
        sb.append(dependsOn);
        sb.append(", options=");
        sb.append(list);
        sb.append(", answers=");
        sb.append(list2);
        sb.append(", symbol=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 115;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final void setAnswers(List<Pair<String, String>> list) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Intrinsics.checkNotNullParameter(list, "");
        this.answers = list;
        if (i3 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtils + 63;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final boolean isRequired() {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.isRequired;
        int i5 = i3 + 121;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int iHashCode3 = this.id.hashCode();
        Text text = this.title;
        if (text == null) {
            int i2 = ColorUtils + 115;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = text.hashCode();
        }
        Text text2 = this.subtitle;
        if (text2 == null) {
            int i4 = ColorUtils + 67;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = text2.hashCode();
            int i6 = ColorUtils + 121;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        int iHashCode4 = this.type.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.isRequired);
        int iHashCode5 = this.placeholder.hashCode();
        Validation validation = this.validation;
        int iHashCode6 = validation == null ? 0 : validation.hashCode();
        DependsOn dependsOn = this.dependsOn;
        return (((((((((((((((((((iHashCode3 * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode4) * 31) + iM) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + (dependsOn != null ? dependsOn.hashCode() : 0)) * 31) + this.options.hashCode()) * 31) + this.answers.hashCode()) * 31) + this.symbol.hashCode();
    }

    public final Validation getValidation() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Validation validation = this.validation;
        int i5 = i3 + 43;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return validation;
        }
        throw null;
    }

    public final QuestionType getType() {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        QuestionType questionType = this.type;
        if (i3 != 0) {
            int i4 = 14 / 0;
        }
        return questionType;
    }

    public final Text getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 19;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Text text = this.title;
        int i5 = i2 + 11;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return text;
        }
        throw null;
    }

    public final String getSymbol() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 35;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.symbol;
        int i5 = i2 + 5;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Text getSubtitle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.subtitle;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getPlaceholder() {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.placeholder;
        int i5 = i3 + 35;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final List<Option> getOptions() {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        List<Option> list = this.options;
        int i5 = i3 + 15;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.id;
        int i5 = i3 + 7;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final DependsOn getDependsOn() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        DependsOn dependsOn = this.dependsOn;
        int i5 = i3 + 3;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return dependsOn;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<Pair<String, String>> getAnswers() {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        List<Pair<String, String>> list = this.answers;
        int i5 = i3 + 83;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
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
            int i2 = ColorUtils + 69;
            IsEnabledMessageCompanion = i2 % 128;
            return i2 % 2 != 0;
        }
        Question question = (Question) other;
        if (!Intrinsics.areEqual(this.id, question.id)) {
            int i3 = IsEnabledMessageCompanion + 77;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.title, question.title) || !Intrinsics.areEqual(this.subtitle, question.subtitle)) {
            return false;
        }
        if (this.type != question.type) {
            int i5 = ColorUtils + 33;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (this.isRequired != question.isRequired) {
            int i7 = IsEnabledMessageCompanion + 3;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.placeholder, question.placeholder) || !Intrinsics.areEqual(this.validation, question.validation)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.dependsOn, question.dependsOn)) {
            int i9 = IsEnabledMessageCompanion + 23;
            ColorUtils = i9 % 128;
            return i9 % 2 == 0;
        }
        if (Intrinsics.areEqual(this.options, question.options)) {
            return Intrinsics.areEqual(this.answers, question.answers) && Intrinsics.areEqual(this.symbol, question.symbol);
        }
        int i10 = IsEnabledMessageCompanion + 113;
        ColorUtils = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }

    public final Question copy(String id, Text title, Text subtitle, QuestionType type, boolean isRequired, String placeholder, Validation validation, DependsOn dependsOn, List<Option> options, List<Pair<String, String>> answers, String symbol) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(type, "");
        Intrinsics.checkNotNullParameter(placeholder, "");
        Intrinsics.checkNotNullParameter(options, "");
        Intrinsics.checkNotNullParameter(answers, "");
        Intrinsics.checkNotNullParameter(symbol, "");
        Question question = new Question(id, title, subtitle, type, isRequired, placeholder, validation, dependsOn, options, answers, symbol);
        int i2 = ColorUtils + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return question;
    }

    public final List<Option> component9() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        List<Option> list = this.options;
        int i4 = i3 + 53;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return list;
        }
        throw null;
    }

    public final DependsOn component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        DependsOn dependsOn = this.dependsOn;
        int i5 = i3 + 51;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return dependsOn;
    }

    public final Validation component7() {
        Validation validation;
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            validation = this.validation;
            int i4 = 8 / 0;
        } else {
            validation = this.validation;
        }
        int i5 = i3 + 37;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return validation;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.placeholder;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.isRequired;
        if (i3 != 0) {
            int i4 = 41 / 0;
        }
        return z;
    }

    public final QuestionType component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        QuestionType questionType = this.type;
        int i5 = i3 + 57;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return questionType;
    }

    public final Text component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 117;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Text text = this.subtitle;
        int i5 = i2 + 115;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return text;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Text component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Text text = this.title;
        int i5 = i3 + 115;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return text;
    }

    public final String component11() {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.symbol;
        int i5 = i3 + 107;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final List<Pair<String, String>> component10() {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        List<Pair<String, String>> list = this.answers;
        int i4 = i3 + 15;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 76 / 0;
        }
        return list;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 45;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.id;
            int i4 = 63 / 0;
        } else {
            str = this.id;
        }
        int i5 = i2 + 65;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Question copy$default(Question question, String str, Text text, Text text2, QuestionType questionType, boolean z, String str2, Validation validation, DependsOn dependsOn, List list, List list2, String str3, int i, Object obj) {
        Text text3;
        Text text4;
        String str4;
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 19;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        String str5 = (i & 1) != 0 ? question.id : str;
        if ((i & 2) != 0) {
            int i6 = i3 + 27;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            text3 = question.title;
        } else {
            text3 = text;
        }
        if ((i & 4) != 0) {
            int i8 = IsEnabledMessageCompanion + 97;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            text4 = question.subtitle;
        } else {
            text4 = text2;
        }
        QuestionType questionType2 = (i & 8) != 0 ? question.type : questionType;
        boolean z2 = (i & 16) != 0 ? question.isRequired : z;
        if ((i & 32) != 0) {
            str4 = question.placeholder;
            int i10 = IsEnabledMessageCompanion + 29;
            ColorUtils = i10 % 128;
            int i11 = i10 % 2;
        } else {
            str4 = str2;
        }
        return question.copy(str5, text3, text4, questionType2, z2, str4, (i & 64) != 0 ? question.validation : validation, (i & 128) != 0 ? question.dependsOn : dependsOn, (i & 256) != 0 ? question.options : list, (i & 512) != 0 ? question.answers : list2, (i & 1024) != 0 ? question.symbol : str3);
    }
}
