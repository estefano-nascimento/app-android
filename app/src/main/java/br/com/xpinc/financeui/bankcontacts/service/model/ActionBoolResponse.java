package br.com.xpinc.financeui.bankcontacts.service.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0003\u0010\u0007"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/service/model/ActionBoolResponse;", "", "", "isValid", "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lbr/com/xpinc/financeui/bankcontacts/service/model/ActionBoolResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ActionBoolResponse {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final boolean isValid;

    public ActionBoolResponse(boolean z) {
        this.isValid = z;
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.isValid;
        StringBuilder sb = new StringBuilder("ActionBoolResponse(isValid=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 85;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 45 / 0;
        }
        return string;
    }

    public final boolean isValid() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 43;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isValid;
        int i5 = i2 + 103;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.isValid;
        if (i3 == 0) {
            return UByte$$ExternalSyntheticBackport0.m(z);
        }
        UByte$$ExternalSyntheticBackport0.m(z);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActionBoolResponse)) {
            int i2 = IsEnabledMessage + 17;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 89;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (this.isValid != ((ActionBoolResponse) other).isValid) {
            int i7 = IsEnabledMessage;
            int i8 = i7 + 73;
            ColorUtilsCompanion = i8 % 128;
            z = i8 % 2 != 0;
            int i9 = i7 + 63;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
        }
        return z;
    }

    public final ActionBoolResponse copy(boolean isValid) {
        int i = 2 % 2;
        ActionBoolResponse actionBoolResponse = new ActionBoolResponse(isValid);
        int i2 = IsEnabledMessage + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return actionBoolResponse;
    }

    public final boolean component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.isValid;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ ActionBoolResponse copy$default(ActionBoolResponse actionBoolResponse, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 35;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0 && (i & 1) != 0) {
            z = actionBoolResponse.isValid;
        }
        ActionBoolResponse actionBoolResponseCopy = actionBoolResponse.copy(z);
        int i4 = ColorUtilsCompanion + 117;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 3 / 0;
        }
        return actionBoolResponseCopy;
    }
}
