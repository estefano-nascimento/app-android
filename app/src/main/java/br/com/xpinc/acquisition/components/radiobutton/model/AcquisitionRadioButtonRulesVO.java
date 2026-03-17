package br.com.xpinc.acquisition.components.radiobutton.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0003\u0010\u0007"}, d2 = {"Lbr/com/xpinc/acquisition/components/radiobutton/model/AcquisitionRadioButtonRulesVO;", "", "", "isChecked", "<init>", "(Ljava/lang/Boolean;)V", "component1", "()Ljava/lang/Boolean;", "copy", "(Ljava/lang/Boolean;)Lbr/com/xpinc/acquisition/components/radiobutton/model/AcquisitionRadioButtonRulesVO;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/lang/Boolean;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionRadioButtonRulesVO {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Boolean isChecked;

    public AcquisitionRadioButtonRulesVO(Boolean bool) {
        this.isChecked = bool;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionRadioButtonRulesVO(Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessageCompanion + 79;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            bool = Boolean.TRUE;
            int i4 = IsEnabledMessageCompanion + 65;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
        }
        this(bool);
    }

    public final String toString() {
        int i = 2 % 2;
        Boolean bool = this.isChecked;
        StringBuilder sb = new StringBuilder("AcquisitionRadioButtonRulesVO(isChecked=");
        sb.append(bool);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 81;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final Boolean isChecked() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.isChecked;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Boolean bool = this.isChecked;
        if (bool == null) {
            return 0;
        }
        int iHashCode = bool.hashCode();
        int i3 = IsEnabledMessageCompanion + 99;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 77;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionRadioButtonRulesVO)) {
            int i4 = i2 + 23;
            IsEnabledMessage = i4 % 128;
            return i4 % 2 == 0;
        }
        if (Intrinsics.areEqual(this.isChecked, ((AcquisitionRadioButtonRulesVO) other).isChecked)) {
            int i5 = IsEnabledMessageCompanion + 9;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 58 / 0;
            }
            return true;
        }
        int i7 = IsEnabledMessage + 57;
        IsEnabledMessageCompanion = i7 % 128;
        if (i7 % 2 == 0) {
            return false;
        }
        throw null;
    }

    public final AcquisitionRadioButtonRulesVO copy(Boolean isChecked) {
        int i = 2 % 2;
        AcquisitionRadioButtonRulesVO acquisitionRadioButtonRulesVO = new AcquisitionRadioButtonRulesVO(isChecked);
        int i2 = IsEnabledMessageCompanion + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionRadioButtonRulesVO;
    }

    public final Boolean component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.isChecked;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AcquisitionRadioButtonRulesVO copy$default(AcquisitionRadioButtonRulesVO acquisitionRadioButtonRulesVO, Boolean bool, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 113;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 123;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            bool = acquisitionRadioButtonRulesVO.isChecked;
        }
        return acquisitionRadioButtonRulesVO.copy(bool);
    }

    public AcquisitionRadioButtonRulesVO() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
