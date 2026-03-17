package br.com.xpinc.global.customeradditionalquestions.features.data.model;

import android.content.Context;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J@\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u0010R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b$\u0010\u0012R\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b&\u0010\u0014"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/QuestionGroupDTO;", "", "", "id", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ViewAnalytics;", "analytics", "", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/QuestionDTO;", "questions", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ActionDTO;", "action", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ViewAnalytics;Ljava/util/List;Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ActionDTO;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ViewAnalytics;", "component3", "()Ljava/util/List;", "component4", "()Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ActionDTO;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ViewAnalytics;Ljava/util/List;Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ActionDTO;)Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/QuestionGroupDTO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ViewAnalytics;", "getAnalytics", "Ljava/util/List;", "getQuestions", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ActionDTO;", "getAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class QuestionGroupDTO {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    public static int IsEnabledMessage;
    public static int IsEnabledMessageCompanion;
    private final ActionDTO action;
    private final ViewAnalytics analytics;
    private final String id;
    private final List<QuestionDTO> questions;

    public QuestionGroupDTO(String str, ViewAnalytics viewAnalytics, List<QuestionDTO> list, ActionDTO actionDTO) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(actionDTO, "");
        this.id = str;
        this.analytics = viewAnalytics;
        this.questions = list;
        this.action = actionDTO;
    }

    public static int ColorUtilsCompanion() {
        int i = IsEnabledMessage;
        int i2 = i % 6302557;
        IsEnabledMessage = i + 1;
        if (i2 != 0) {
            return IsEnabledMessageCompanion;
        }
        int i3 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().mcc;
        IsEnabledMessageCompanion = i3;
        return i3;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        ViewAnalytics viewAnalytics = this.analytics;
        List<QuestionDTO> list = this.questions;
        ActionDTO actionDTO = this.action;
        StringBuilder sb = new StringBuilder("QuestionGroupDTO(id=");
        sb.append(str);
        sb.append(", analytics=");
        sb.append(viewAnalytics);
        sb.append(", questions=");
        sb.append(list);
        sb.append(", action=");
        sb.append(actionDTO);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 99;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.id.hashCode();
        ViewAnalytics viewAnalytics = this.analytics;
        if (viewAnalytics == null) {
            int i2 = FlutterError + 49;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = viewAnalytics.hashCode();
        }
        int iHashCode3 = (((((iHashCode2 * 31) + iHashCode) * 31) + this.questions.hashCode()) * 31) + this.action.hashCode();
        int i4 = FlutterError + 57;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode3;
    }

    public final List<QuestionDTO> getQuestions() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 75;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List<QuestionDTO> list = this.questions;
        int i4 = i2 + 3;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.id;
        int i5 = i3 + 9;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final ViewAnalytics getAnalytics() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        ViewAnalytics viewAnalytics = this.analytics;
        int i5 = i3 + 111;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 30 / 0;
        }
        return viewAnalytics;
    }

    public final ActionDTO getAction() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 107;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        ActionDTO actionDTO = this.action;
        int i5 = i2 + 99;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return actionDTO;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuestionGroupDTO)) {
            int i2 = FlutterError + 111;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        QuestionGroupDTO questionGroupDTO = (QuestionGroupDTO) other;
        if (!Intrinsics.areEqual(this.id, questionGroupDTO.id)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.analytics, questionGroupDTO.analytics)) {
            int i4 = FlutterError + 123;
            ColorUtilsCompanion = i4 % 128;
            return i4 % 2 == 0;
        }
        if (Intrinsics.areEqual(this.questions, questionGroupDTO.questions)) {
            return Intrinsics.areEqual(this.action, questionGroupDTO.action);
        }
        int i5 = ColorUtilsCompanion + 125;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 61 / 0;
        }
        return false;
    }

    public final QuestionGroupDTO copy(String id, ViewAnalytics analytics, List<QuestionDTO> questions, ActionDTO action) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(questions, "");
        Intrinsics.checkNotNullParameter(action, "");
        QuestionGroupDTO questionGroupDTO = new QuestionGroupDTO(id, analytics, questions, action);
        int i2 = FlutterError + 73;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return questionGroupDTO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ActionDTO component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.action;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<QuestionDTO> component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<QuestionDTO> list = this.questions;
        int i5 = i3 + 5;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        throw null;
    }

    public final ViewAnalytics component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 13;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        ViewAnalytics viewAnalytics = this.analytics;
        int i5 = i2 + 13;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return viewAnalytics;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.id;
        int i5 = i3 + 101;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QuestionGroupDTO copy$default(QuestionGroupDTO questionGroupDTO, String str, ViewAnalytics viewAnalytics, List list, ActionDTO actionDTO, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 107;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        if ((i & 1) != 0) {
            str = questionGroupDTO.id;
        }
        if ((i & 2) != 0) {
            viewAnalytics = questionGroupDTO.analytics;
        }
        if ((i & 4) != 0) {
            list = questionGroupDTO.questions;
        }
        if ((i & 8) != 0) {
            actionDTO = questionGroupDTO.action;
        }
        QuestionGroupDTO questionGroupDTOCopy = questionGroupDTO.copy(str, viewAnalytics, list, actionDTO);
        int i5 = FlutterError + 49;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return questionGroupDTOCopy;
    }
}
