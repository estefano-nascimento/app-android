package br.com.xpinc.global.customeradditionalquestions.features.domain.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\f"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/QuestionForm;", "", "", "enable", "", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/FormGroup;", "formGroups", "<init>", "(ZLjava/util/List;)V", "component1", "()Z", "component2", "()Ljava/util/List;", "copy", "(ZLjava/util/List;)Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/QuestionForm;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z", "getEnable", "Ljava/util/List;", "getFormGroups"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class QuestionForm {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final boolean enable;
    private final List<FormGroup> formGroups;

    public QuestionForm(boolean z, List<FormGroup> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.enable = z;
        this.formGroups = list;
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.enable;
        List<FormGroup> list = this.formGroups;
        StringBuilder sb = new StringBuilder("QuestionForm(enable=");
        sb.append(z);
        sb.append(", formGroups=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 123;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 52 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iM = (UByte$$ExternalSyntheticBackport0.m(this.enable) * 31) + this.formGroups.hashCode();
        int i4 = IsEnabledMessageCompanion + 63;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 77 / 0;
        }
        return iM;
    }

    public final List<FormGroup> getFormGroups() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 79;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<FormGroup> list = this.formGroups;
        int i5 = i2 + 11;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public final boolean getEnable() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 89;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        boolean z = this.enable;
        int i4 = i2 + 109;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuestionForm)) {
            return false;
        }
        QuestionForm questionForm = (QuestionForm) other;
        if (this.enable != questionForm.enable) {
            return false;
        }
        if (!Intrinsics.areEqual(this.formGroups, questionForm.formGroups)) {
            int i2 = IsEnabledMessage + 85;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        int i4 = IsEnabledMessageCompanion + 41;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return true;
        }
        throw null;
    }

    public final QuestionForm copy(boolean enable, List<FormGroup> formGroups) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(formGroups, "");
        QuestionForm questionForm = new QuestionForm(enable, formGroups);
        int i2 = IsEnabledMessage + 105;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return questionForm;
        }
        throw null;
    }

    public final List<FormGroup> component2() {
        List<FormGroup> list;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            list = this.formGroups;
            int i4 = 87 / 0;
        } else {
            list = this.formGroups;
        }
        int i5 = i3 + 71;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        boolean z = this.enable;
        int i5 = i3 + 121;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QuestionForm copy$default(QuestionForm questionForm, boolean z, List list, int i, Object obj) {
        int i2 = 2 % 2;
        Object obj2 = null;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessageCompanion + 75;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                boolean z2 = questionForm.enable;
                throw null;
            }
            z = questionForm.enable;
        }
        if ((i & 2) != 0) {
            int i4 = IsEnabledMessage + 17;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                List<FormGroup> list2 = questionForm.formGroups;
                obj2.hashCode();
                throw null;
            }
            list = questionForm.formGroups;
        }
        QuestionForm questionFormCopy = questionForm.copy(z, list);
        int i5 = IsEnabledMessageCompanion + 33;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return questionFormCopy;
        }
        obj2.hashCode();
        throw null;
    }
}
