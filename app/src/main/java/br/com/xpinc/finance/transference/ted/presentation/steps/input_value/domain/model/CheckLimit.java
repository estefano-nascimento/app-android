package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001d\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u0007\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/CheckLimit;", "", "", "hasLimit", "", "title", "description", "isTransferForTomorrow", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Z)V", "component1", "()Z", "component2", "()Ljava/lang/String;", "component3", "component4", "copy", "(ZLjava/lang/String;Ljava/lang/String;Z)Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/CheckLimit;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Z", "getHasLimit", "Ljava/lang/String;", "getTitle", "getDescription"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CheckLimit {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final String description;
    private final boolean hasLimit;
    private final boolean isTransferForTomorrow;
    private final String title;

    public CheckLimit(boolean z, String str, String str2, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.hasLimit = z;
        this.title = str;
        this.description = str2;
        this.isTransferForTomorrow = z2;
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.hasLimit;
        String str = this.title;
        String str2 = this.description;
        boolean z2 = this.isTransferForTomorrow;
        StringBuilder sb = new StringBuilder("CheckLimit(hasLimit=");
        sb.append(z);
        sb.append(", title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", isTransferForTomorrow=");
        sb.append(z2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 105;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 96 / 0;
        }
        return string;
    }

    public final boolean isTransferForTomorrow() {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        boolean z = this.isTransferForTomorrow;
        int i5 = i3 + 81;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.hasLimit);
        return i3 != 0 ? (((((iM >> 94) >>> this.title.hashCode()) << 46) >>> this.description.hashCode()) + 13) - UByte$$ExternalSyntheticBackport0.m(this.isTransferForTomorrow) : (((((iM * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isTransferForTomorrow);
    }

    public final String getTitle() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 65;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.title;
            int i4 = 61 / 0;
        } else {
            str = this.title;
        }
        int i5 = i2 + 89;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final boolean getHasLimit() {
        boolean z;
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            z = this.hasLimit;
            int i4 = 59 / 0;
        } else {
            z = this.hasLimit;
        }
        int i5 = i3 + 121;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 40 / 0;
        }
        return z;
    }

    public final String getDescription() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 23;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.description;
            int i4 = 15 / 0;
        } else {
            str = this.description;
        }
        int i5 = i2 + 3;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckLimit)) {
            int i2 = IsEnabledMessage + 73;
            ColorUtils = i2 % 128;
            return i2 % 2 == 0;
        }
        CheckLimit checkLimit = (CheckLimit) other;
        if (this.hasLimit != checkLimit.hasLimit || !Intrinsics.areEqual(this.title, checkLimit.title)) {
            return false;
        }
        if (Intrinsics.areEqual(this.description, checkLimit.description)) {
            return this.isTransferForTomorrow == checkLimit.isTransferForTomorrow;
        }
        int i3 = ColorUtils + 83;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return false;
    }

    public final CheckLimit copy(boolean hasLimit, String title, String description, boolean isTransferForTomorrow) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(description, "");
        CheckLimit checkLimit = new CheckLimit(hasLimit, title, description, isTransferForTomorrow);
        int i2 = ColorUtils + 71;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return checkLimit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        boolean z = this.isTransferForTomorrow;
        int i5 = i3 + 45;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 113;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.description;
            int i4 = 10 / 0;
        } else {
            str = this.description;
        }
        int i5 = i2 + 111;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 95;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.hasLimit;
        if (i3 == 0) {
            int i4 = 72 / 0;
        }
        return z;
    }

    public static /* synthetic */ CheckLimit copy$default(CheckLimit checkLimit, boolean z, String str, String str2, boolean z2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 39;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            z = checkLimit.hasLimit;
        }
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessage + 33;
            int i6 = i5 % 128;
            ColorUtils = i6;
            if (i5 % 2 == 0) {
                str = checkLimit.title;
                int i7 = 45 / 0;
            } else {
                str = checkLimit.title;
            }
            int i8 = i6 + 109;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
        }
        if ((i & 4) != 0) {
            str2 = checkLimit.description;
            int i10 = ColorUtils + 19;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
        }
        if ((i & 8) != 0) {
            int i12 = IsEnabledMessage + 115;
            ColorUtils = i12 % 128;
            if (i12 % 2 == 0) {
                z2 = checkLimit.isTransferForTomorrow;
                int i13 = 37 / 0;
            } else {
                z2 = checkLimit.isTransferForTomorrow;
            }
        }
        return checkLimit.copy(z, str, str2, z2);
    }
}
