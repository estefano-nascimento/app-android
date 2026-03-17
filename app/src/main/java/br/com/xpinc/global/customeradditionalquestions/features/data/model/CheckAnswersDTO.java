package br.com.xpinc.global.customeradditionalquestions.features.data.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/CheckAnswersDTO;", "", "", "checkAnswers", "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/CheckAnswersDTO;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z", "getCheckAnswers"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CheckAnswersDTO {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final boolean checkAnswers;

    public CheckAnswersDTO(boolean z) {
        this.checkAnswers = z;
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.checkAnswers;
        StringBuilder sb = new StringBuilder("CheckAnswersDTO(checkAnswers=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 1;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.checkAnswers;
        if (i3 != 0) {
            return UByte$$ExternalSyntheticBackport0.m(z);
        }
        UByte$$ExternalSyntheticBackport0.m(z);
        throw null;
    }

    public final boolean getCheckAnswers() {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.checkAnswers;
        int i5 = i3 + 59;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckAnswersDTO)) {
            return false;
        }
        if (this.checkAnswers == ((CheckAnswersDTO) other).checkAnswers) {
            return true;
        }
        int i2 = ColorUtils;
        int i3 = i2 + 9;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 13;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final CheckAnswersDTO copy(boolean checkAnswers) {
        int i = 2 % 2;
        CheckAnswersDTO checkAnswersDTO = new CheckAnswersDTO(checkAnswers);
        int i2 = ColorUtilsCompanion + 57;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 19 / 0;
        }
        return checkAnswersDTO;
    }

    public final boolean component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.checkAnswers;
        int i5 = i3 + 79;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public static /* synthetic */ CheckAnswersDTO copy$default(CheckAnswersDTO checkAnswersDTO, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 117;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 29;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                boolean z2 = checkAnswersDTO.checkAnswers;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            z = checkAnswersDTO.checkAnswers;
        }
        return checkAnswersDTO.copy(z);
    }
}
