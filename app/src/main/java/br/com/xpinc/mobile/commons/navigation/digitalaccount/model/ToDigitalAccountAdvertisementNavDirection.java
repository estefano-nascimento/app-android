package br.com.xpinc.mobile.commons.navigation.digitalaccount.model;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0003\u0010\u0007"}, d2 = {"Lbr/com/xpinc/mobile/commons/navigation/digitalaccount/model/ToDigitalAccountAdvertisementNavDirection;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "", "isSignUpWaitList", "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lbr/com/xpinc/mobile/commons/navigation/digitalaccount/model/ToDigitalAccountAdvertisementNavDirection;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ToDigitalAccountAdvertisementNavDirection implements NavDirection {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final boolean isSignUpWaitList;

    public ToDigitalAccountAdvertisementNavDirection(boolean z) {
        this.isSignUpWaitList = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ToDigitalAccountAdvertisementNavDirection(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = FlutterError + 69;
            ColorUtils = i2 % 128;
            z = i2 % 2 == 0;
            int i3 = 2 % 2;
        }
        this(z);
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.isSignUpWaitList;
        StringBuilder sb = new StringBuilder("ToDigitalAccountAdvertisementNavDirection(isSignUpWaitList=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 19;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final boolean isSignUpWaitList() {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.isSignUpWaitList;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.isSignUpWaitList);
        int i4 = ColorUtils + 123;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return iM;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 73;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof ToDigitalAccountAdvertisementNavDirection)) {
            return false;
        }
        if (this.isSignUpWaitList == ((ToDigitalAccountAdvertisementNavDirection) other).isSignUpWaitList) {
            return true;
        }
        int i4 = FlutterError + 25;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final ToDigitalAccountAdvertisementNavDirection copy(boolean isSignUpWaitList) {
        int i = 2 % 2;
        ToDigitalAccountAdvertisementNavDirection toDigitalAccountAdvertisementNavDirection = new ToDigitalAccountAdvertisementNavDirection(isSignUpWaitList);
        int i2 = ColorUtils + 55;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return toDigitalAccountAdvertisementNavDirection;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        boolean z = this.isSignUpWaitList;
        int i5 = i3 + 19;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public static /* synthetic */ ToDigitalAccountAdvertisementNavDirection copy$default(ToDigitalAccountAdvertisementNavDirection toDigitalAccountAdvertisementNavDirection, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 57;
        int i4 = i3 % 128;
        FlutterError = i4;
        if (i3 % 2 == 0 && (i & 1) != 0) {
            int i5 = i4 + 109;
            int i6 = i5 % 128;
            ColorUtils = i6;
            int i7 = i5 % 2;
            boolean z2 = toDigitalAccountAdvertisementNavDirection.isSignUpWaitList;
            int i8 = i6 + 79;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            z = z2;
        }
        return toDigitalAccountAdvertisementNavDirection.copy(z);
    }

    public ToDigitalAccountAdvertisementNavDirection() {
        this(false, 1, null);
    }
}
