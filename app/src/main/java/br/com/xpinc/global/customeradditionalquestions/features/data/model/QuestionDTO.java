package br.com.xpinc.global.customeradditionalquestions.features.data.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001Bu\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0018J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u0018J\u0018\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u0018J\u0012\u0010%\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b'\u0010(J\u0094\u0001\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u00022\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÆ\u0001¢\u0006\u0004\b)\u0010*J\u001a\u0010,\u001a\u00020\n2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b,\u0010-J\u0010\u0010/\u001a\u00020.HÖ\u0001¢\u0006\u0004\b/\u00100J\u0010\u00101\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b1\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u00102\u001a\u0004\b3\u0010\u0018R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00104\u001a\u0004\b5\u0010\u001aR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00104\u001a\u0004\b6\u0010\u001aR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00102\u001a\u0004\b7\u0010\u0018R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00108\u001a\u0004\b9\u0010\u001eR\u001a\u0010\u000b\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010:\u001a\u0004\b\u000b\u0010 R\u001a\u0010\f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00102\u001a\u0004\b;\u0010\u0018R\"\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010<\u001a\u0004\b=\u0010#R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00102\u001a\u0004\b>\u0010\u0018R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010?\u001a\u0004\b@\u0010&R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010A\u001a\u0004\bB\u0010("}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/QuestionDTO;", "", "", "id", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/TextDTO;", "title", "subtitle", "placeholder", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/DependsOnQuestionDTO;", "dependsOn", "", "isRequired", "type", "", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/QuestionOptionsDTO;", "options", "symbol", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ValidationDTO;", "validation", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/QuestionAnalytics;", "analytics", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/TextDTO;Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/TextDTO;Ljava/lang/String;Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/DependsOnQuestionDTO;ZLjava/lang/String;Ljava/util/List;Ljava/lang/String;Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ValidationDTO;Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/QuestionAnalytics;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/TextDTO;", "component3", "component4", "component5", "()Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/DependsOnQuestionDTO;", "component6", "()Z", "component7", "component8", "()Ljava/util/List;", "component9", "component10", "()Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ValidationDTO;", "component11", "()Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/QuestionAnalytics;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/TextDTO;Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/TextDTO;Ljava/lang/String;Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/DependsOnQuestionDTO;ZLjava/lang/String;Ljava/util/List;Ljava/lang/String;Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ValidationDTO;Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/QuestionAnalytics;)Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/QuestionDTO;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/TextDTO;", "getTitle", "getSubtitle", "getPlaceholder", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/DependsOnQuestionDTO;", "getDependsOn", "Z", "getType", "Ljava/util/List;", "getOptions", "getSymbol", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ValidationDTO;", "getValidation", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/QuestionAnalytics;", "getAnalytics"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class QuestionDTO {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final QuestionAnalytics analytics;
    private final DependsOnQuestionDTO dependsOn;
    private final String id;
    private final boolean isRequired;
    private final List<QuestionOptionsDTO> options;
    private final String placeholder;
    private final TextDTO subtitle;
    private final String symbol;
    private final TextDTO title;
    private final String type;
    private final ValidationDTO validation;

    public QuestionDTO(String str, TextDTO textDTO, TextDTO textDTO2, String str2, DependsOnQuestionDTO dependsOnQuestionDTO, boolean z, String str3, List<QuestionOptionsDTO> list, String str4, ValidationDTO validationDTO, QuestionAnalytics questionAnalytics) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.id = str;
        this.title = textDTO;
        this.subtitle = textDTO2;
        this.placeholder = str2;
        this.dependsOn = dependsOnQuestionDTO;
        this.isRequired = z;
        this.type = str3;
        this.options = list;
        this.symbol = str4;
        this.validation = validationDTO;
        this.analytics = questionAnalytics;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        TextDTO textDTO = this.title;
        TextDTO textDTO2 = this.subtitle;
        String str2 = this.placeholder;
        DependsOnQuestionDTO dependsOnQuestionDTO = this.dependsOn;
        boolean z = this.isRequired;
        String str3 = this.type;
        List<QuestionOptionsDTO> list = this.options;
        String str4 = this.symbol;
        ValidationDTO validationDTO = this.validation;
        QuestionAnalytics questionAnalytics = this.analytics;
        StringBuilder sb = new StringBuilder("QuestionDTO(id=");
        sb.append(str);
        sb.append(", title=");
        sb.append(textDTO);
        sb.append(", subtitle=");
        sb.append(textDTO2);
        sb.append(", placeholder=");
        sb.append(str2);
        sb.append(", dependsOn=");
        sb.append(dependsOnQuestionDTO);
        sb.append(", isRequired=");
        sb.append(z);
        sb.append(", type=");
        sb.append(str3);
        sb.append(", options=");
        sb.append(list);
        sb.append(", symbol=");
        sb.append(str4);
        sb.append(", validation=");
        sb.append(validationDTO);
        sb.append(", analytics=");
        sb.append(questionAnalytics);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final boolean isRequired() {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.isRequired;
        int i5 = i3 + 67;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = 2 % 2;
        int iHashCode4 = this.id.hashCode();
        TextDTO textDTO = this.title;
        int iHashCode5 = textDTO == null ? 0 : textDTO.hashCode();
        TextDTO textDTO2 = this.subtitle;
        int iHashCode6 = textDTO2 == null ? 0 : textDTO2.hashCode();
        String str = this.placeholder;
        int iHashCode7 = str == null ? 0 : str.hashCode();
        DependsOnQuestionDTO dependsOnQuestionDTO = this.dependsOn;
        if (dependsOnQuestionDTO == null) {
            int i2 = ColorUtilsCompanion + 71;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = dependsOnQuestionDTO.hashCode();
        }
        int iM = UByte$$ExternalSyntheticBackport0.m(this.isRequired);
        int iHashCode8 = this.type.hashCode();
        List<QuestionOptionsDTO> list = this.options;
        int iHashCode9 = list == null ? 0 : list.hashCode();
        String str2 = this.symbol;
        if (str2 == null) {
            int i4 = FlutterError + 49;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str2.hashCode();
        }
        ValidationDTO validationDTO = this.validation;
        if (validationDTO == null) {
            int i6 = FlutterError;
            int i7 = i6 + 65;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            int i9 = i6 + 13;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = validationDTO.hashCode();
        }
        QuestionAnalytics questionAnalytics = this.analytics;
        return (((((((((((((((((((iHashCode4 * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode) * 31) + iM) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + (questionAnalytics != null ? questionAnalytics.hashCode() : 0);
    }

    public final ValidationDTO getValidation() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.validation;
        }
        throw null;
    }

    public final String getType() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 73;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.type;
        int i5 = i2 + 113;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 69 / 0;
        }
        return str;
    }

    public final TextDTO getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getSymbol() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.symbol;
        int i5 = i3 + 113;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final TextDTO getSubtitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 15;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        TextDTO textDTO = this.subtitle;
        int i5 = i2 + 123;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return textDTO;
    }

    public final String getPlaceholder() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.placeholder;
        int i5 = i3 + 81;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<QuestionOptionsDTO> getOptions() {
        List<QuestionOptionsDTO> list;
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            list = this.options;
            int i4 = 56 / 0;
        } else {
            list = this.options;
        }
        int i5 = i3 + 33;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.id;
        int i5 = i3 + 123;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final DependsOnQuestionDTO getDependsOn() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        DependsOnQuestionDTO dependsOnQuestionDTO = this.dependsOn;
        if (i3 != 0) {
            int i4 = 37 / 0;
        }
        return dependsOnQuestionDTO;
    }

    public final QuestionAnalytics getAnalytics() {
        QuestionAnalytics questionAnalytics;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            questionAnalytics = this.analytics;
            int i4 = 24 / 0;
        } else {
            questionAnalytics = this.analytics;
        }
        int i5 = i3 + 59;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return questionAnalytics;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuestionDTO)) {
            int i2 = FlutterError + 25;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        QuestionDTO questionDTO = (QuestionDTO) other;
        if (!Intrinsics.areEqual(this.id, questionDTO.id)) {
            int i4 = FlutterError + 71;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!(!Intrinsics.areEqual(this.title, questionDTO.title))) {
            return !(Intrinsics.areEqual(this.subtitle, questionDTO.subtitle) ^ true) && Intrinsics.areEqual(this.placeholder, questionDTO.placeholder) && Intrinsics.areEqual(this.dependsOn, questionDTO.dependsOn) && this.isRequired == questionDTO.isRequired && Intrinsics.areEqual(this.type, questionDTO.type) && Intrinsics.areEqual(this.options, questionDTO.options) && Intrinsics.areEqual(this.symbol, questionDTO.symbol) && Intrinsics.areEqual(this.validation, questionDTO.validation) && Intrinsics.areEqual(this.analytics, questionDTO.analytics);
        }
        int i6 = FlutterError + 97;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final QuestionDTO copy(String id, TextDTO title, TextDTO subtitle, String placeholder, DependsOnQuestionDTO dependsOn, boolean isRequired, String type, List<QuestionOptionsDTO> options, String symbol, ValidationDTO validation, QuestionAnalytics analytics) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(type, "");
        QuestionDTO questionDTO = new QuestionDTO(id, title, subtitle, placeholder, dependsOn, isRequired, type, options, symbol, validation, analytics);
        int i2 = FlutterError + 59;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return questionDTO;
    }

    public final String component9() {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.symbol;
        int i5 = i3 + 91;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<QuestionOptionsDTO> component8() {
        List<QuestionOptionsDTO> list;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 79;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            list = this.options;
            int i4 = 40 / 0;
        } else {
            list = this.options;
        }
        int i5 = i2 + 23;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        throw null;
    }

    public final String component7() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            str = this.type;
            int i4 = 59 / 0;
        } else {
            str = this.type;
        }
        int i5 = i3 + 93;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 79 / 0;
        }
        return str;
    }

    public final boolean component6() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 37;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isRequired;
        int i5 = i2 + 39;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final DependsOnQuestionDTO component5() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 9;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        DependsOnQuestionDTO dependsOnQuestionDTO = this.dependsOn;
        int i5 = i2 + 29;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 35 / 0;
        }
        return dependsOnQuestionDTO;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.placeholder;
        }
        throw null;
    }

    public final TextDTO component3() {
        TextDTO textDTO;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 45;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            textDTO = this.subtitle;
            int i4 = 29 / 0;
        } else {
            textDTO = this.subtitle;
        }
        int i5 = i2 + 93;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return textDTO;
    }

    public final TextDTO component2() {
        TextDTO textDTO;
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            textDTO = this.title;
            int i4 = 78 / 0;
        } else {
            textDTO = this.title;
        }
        int i5 = i3 + 115;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return textDTO;
    }

    public final QuestionAnalytics component11() {
        QuestionAnalytics questionAnalytics;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 101;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            questionAnalytics = this.analytics;
            int i4 = 15 / 0;
        } else {
            questionAnalytics = this.analytics;
        }
        int i5 = i2 + 57;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return questionAnalytics;
        }
        throw null;
    }

    public final ValidationDTO component10() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 11;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        ValidationDTO validationDTO = this.validation;
        int i5 = i2 + 39;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return validationDTO;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 23;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.id;
        int i5 = i2 + 101;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QuestionDTO copy$default(QuestionDTO questionDTO, String str, TextDTO textDTO, TextDTO textDTO2, String str2, DependsOnQuestionDTO dependsOnQuestionDTO, boolean z, String str3, List list, String str4, ValidationDTO validationDTO, QuestionAnalytics questionAnalytics, int i, Object obj) {
        TextDTO textDTO3;
        String str5;
        List list2;
        int i2 = 2 % 2;
        String str6 = (i & 1) != 0 ? questionDTO.id : str;
        if ((i & 2) != 0) {
            int i3 = ColorUtilsCompanion + 87;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                textDTO3 = questionDTO.title;
                int i4 = 76 / 0;
            } else {
                textDTO3 = questionDTO.title;
            }
        } else {
            textDTO3 = textDTO;
        }
        TextDTO textDTO4 = (i & 4) != 0 ? questionDTO.subtitle : textDTO2;
        if ((i & 8) != 0) {
            int i5 = FlutterError + 79;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            str5 = questionDTO.placeholder;
        } else {
            str5 = str2;
        }
        DependsOnQuestionDTO dependsOnQuestionDTO2 = (i & 16) != 0 ? questionDTO.dependsOn : dependsOnQuestionDTO;
        boolean z2 = (i & 32) != 0 ? questionDTO.isRequired : z;
        String str7 = (i & 64) != 0 ? questionDTO.type : str3;
        if ((i & 128) != 0) {
            int i7 = ColorUtilsCompanion + 125;
            FlutterError = i7 % 128;
            if (i7 % 2 != 0) {
                List<QuestionOptionsDTO> list3 = questionDTO.options;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            list2 = questionDTO.options;
        } else {
            list2 = list;
        }
        return questionDTO.copy(str6, textDTO3, textDTO4, str5, dependsOnQuestionDTO2, z2, str7, list2, (i & 256) != 0 ? questionDTO.symbol : str4, (i & 512) != 0 ? questionDTO.validation : validationDTO, (i & 1024) != 0 ? questionDTO.analytics : questionAnalytics);
    }
}
