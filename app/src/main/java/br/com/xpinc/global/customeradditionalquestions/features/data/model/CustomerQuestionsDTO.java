package br.com.xpinc.global.customeradditionalquestions.features.data.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\f"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/CustomerQuestionsDTO;", "", "", "enable", "", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/QuestionGroupDTO;", "groups", "<init>", "(ZLjava/util/List;)V", "component1", "()Z", "component2", "()Ljava/util/List;", "copy", "(ZLjava/util/List;)Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/CustomerQuestionsDTO;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z", "getEnable", "Ljava/util/List;", "getGroups"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CustomerQuestionsDTO {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final boolean enable;
    private final List<QuestionGroupDTO> groups;

    public CustomerQuestionsDTO(boolean z, List<QuestionGroupDTO> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.enable = z;
        this.groups = list;
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.enable;
        List<QuestionGroupDTO> list = this.groups;
        StringBuilder sb = new StringBuilder("CustomerQuestionsDTO(enable=");
        sb.append(z);
        sb.append(", groups=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 41;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iM = (UByte$$ExternalSyntheticBackport0.m(this.enable) * 31) + this.groups.hashCode();
        int i4 = ColorUtils + 61;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iM;
    }

    public final List<QuestionGroupDTO> getGroups() {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        List<QuestionGroupDTO> list = this.groups;
        int i5 = i3 + 113;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final boolean getEnable() {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        boolean z = this.enable;
        int i4 = i3 + 115;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomerQuestionsDTO)) {
            int i2 = IsEnabledMessage + 105;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        CustomerQuestionsDTO customerQuestionsDTO = (CustomerQuestionsDTO) other;
        if (this.enable != customerQuestionsDTO.enable) {
            return false;
        }
        if (Intrinsics.areEqual(this.groups, customerQuestionsDTO.groups)) {
            return true;
        }
        int i4 = IsEnabledMessage + 83;
        ColorUtils = i4 % 128;
        return i4 % 2 != 0;
    }

    public final CustomerQuestionsDTO copy(boolean enable, List<QuestionGroupDTO> groups) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(groups, "");
        CustomerQuestionsDTO customerQuestionsDTO = new CustomerQuestionsDTO(enable, groups);
        int i2 = IsEnabledMessage + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return customerQuestionsDTO;
    }

    public final List<QuestionGroupDTO> component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        List<QuestionGroupDTO> list = this.groups;
        if (i3 == 0) {
            int i4 = 3 / 0;
        }
        return list;
    }

    public final boolean component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        boolean z = this.enable;
        int i4 = i3 + 5;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return z;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CustomerQuestionsDTO copy$default(CustomerQuestionsDTO customerQuestionsDTO, boolean z, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 81;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        if (i3 % 2 != 0 && (i & 1) != 0) {
            z = customerQuestionsDTO.enable;
        }
        if ((i & 2) != 0) {
            int i5 = i4 + 97;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                List<QuestionGroupDTO> list2 = customerQuestionsDTO.groups;
                throw null;
            }
            list = customerQuestionsDTO.groups;
        }
        CustomerQuestionsDTO customerQuestionsDTOCopy = customerQuestionsDTO.copy(z, list);
        int i6 = IsEnabledMessage + 15;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return customerQuestionsDTOCopy;
    }
}
