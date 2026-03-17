package br.com.xpinc.global.customeradditionalquestions.features.domain.model;

import br.com.xpinc.global.customeradditionalquestions.features.data.model.ViewAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J6\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cR(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001e\u0010\f\"\u0004\b\u001f\u0010 R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b\"\u0010\u000eR\"\u0010\b\u001a\u00020\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010#\u001a\u0004\b$\u0010\u0010\"\u0004\b%\u0010&"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/FormGroup;", "", "", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Question;", "questions", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ViewAnalytics;", "analytics", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Action;", "action", "<init>", "(Ljava/util/List;Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ViewAnalytics;Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Action;)V", "component1", "()Ljava/util/List;", "component2", "()Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ViewAnalytics;", "component3", "()Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Action;", "copy", "(Ljava/util/List;Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ViewAnalytics;Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Action;)Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/FormGroup;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getQuestions", "setQuestions", "(Ljava/util/List;)V", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ViewAnalytics;", "getAnalytics", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Action;", "getAction", "setAction", "(Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Action;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FormGroup {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private Action action;
    private final ViewAnalytics analytics;
    private List<Question> questions;

    public FormGroup(List<Question> list, ViewAnalytics viewAnalytics, Action action) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(action, "");
        this.questions = list;
        this.analytics = viewAnalytics;
        this.action = action;
    }

    public final String toString() {
        int i = 2 % 2;
        List<Question> list = this.questions;
        ViewAnalytics viewAnalytics = this.analytics;
        Action action = this.action;
        StringBuilder sb = new StringBuilder("FormGroup(questions=");
        sb.append(list);
        sb.append(", analytics=");
        sb.append(viewAnalytics);
        sb.append(", action=");
        sb.append(action);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 85;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final void setQuestions(List<Question> list) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.questions = list;
        int i4 = IsEnabledMessageCompanion + 1;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setAction(Action action) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(action, "");
        this.action = action;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 47;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            this.questions.hashCode();
            throw null;
        }
        int iHashCode = this.questions.hashCode();
        ViewAnalytics viewAnalytics = this.analytics;
        if (viewAnalytics == null) {
            int i4 = IsEnabledMessage + 43;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            i = 0;
        } else {
            int iHashCode2 = viewAnalytics.hashCode();
            int i6 = IsEnabledMessageCompanion + 73;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            i = iHashCode2;
        }
        return (((iHashCode * 31) + i) * 31) + this.action.hashCode();
    }

    public final List<Question> getQuestions() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.questions;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ViewAnalytics getAnalytics() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 79;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ViewAnalytics viewAnalytics = this.analytics;
        int i4 = i2 + 105;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return viewAnalytics;
    }

    public final Action getAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Action action = this.action;
        int i5 = i3 + 19;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return action;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 59;
            IsEnabledMessage = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!(other instanceof FormGroup)) {
            return false;
        }
        FormGroup formGroup = (FormGroup) other;
        if (!Intrinsics.areEqual(this.questions, formGroup.questions)) {
            int i3 = IsEnabledMessage + 99;
            IsEnabledMessageCompanion = i3 % 128;
            return i3 % 2 == 0;
        }
        if (Intrinsics.areEqual(this.analytics, formGroup.analytics)) {
            return !(Intrinsics.areEqual(this.action, formGroup.action) ^ true);
        }
        int i4 = IsEnabledMessageCompanion + 123;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final FormGroup copy(List<Question> questions, ViewAnalytics analytics, Action action) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(questions, "");
        Intrinsics.checkNotNullParameter(action, "");
        FormGroup formGroup = new FormGroup(questions, analytics, action);
        int i2 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 93 / 0;
        }
        return formGroup;
    }

    public final Action component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.action;
        }
        throw null;
    }

    public final ViewAnalytics component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.analytics;
        }
        throw null;
    }

    public final List<Question> component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.questions;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FormGroup copy$default(FormGroup formGroup, List list, ViewAnalytics viewAnalytics, Action action, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 73;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0 && (i & 1) != 0) {
            list = formGroup.questions;
            int i5 = i3 + 55;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 2) != 0) {
            int i7 = IsEnabledMessageCompanion + 3;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            viewAnalytics = formGroup.analytics;
        }
        if ((i & 4) != 0) {
            int i9 = IsEnabledMessage + 27;
            IsEnabledMessageCompanion = i9 % 128;
            if (i9 % 2 == 0) {
                action = formGroup.action;
                int i10 = 13 / 0;
            } else {
                action = formGroup.action;
            }
        }
        return formGroup.copy(list, viewAnalytics, action);
    }
}
