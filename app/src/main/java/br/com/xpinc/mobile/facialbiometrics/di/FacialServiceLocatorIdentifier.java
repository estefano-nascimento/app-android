package br.com.xpinc.mobile.facialbiometrics.di;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0012\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0010\u0010\u000f"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/di/FacialServiceLocatorIdentifier;", "", "Lkotlin/reflect/KClass;", "p0", "", "p1", "<init>", "(Lkotlin/reflect/KClass;Ljava/lang/String;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtils", "Lkotlin/reflect/KClass;", "IsEnabledMessage", "()Lkotlin/reflect/KClass;", "IsEnabledMessageCompanion", "FlutterError", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FacialServiceLocatorIdentifier {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final KClass<?> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String IsEnabledMessage;

    public FacialServiceLocatorIdentifier(KClass<?> kClass, String str) {
        Intrinsics.checkNotNullParameter(kClass, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.IsEnabledMessageCompanion = kClass;
        this.IsEnabledMessage = str;
    }

    public final String toString() {
        int i = 2 % 2;
        KClass<?> kClass = this.IsEnabledMessageCompanion;
        String str = this.IsEnabledMessage;
        StringBuilder sb = new StringBuilder("FacialServiceLocatorIdentifier(IsEnabledMessageCompanion=");
        sb.append(kClass);
        sb.append(", IsEnabledMessage=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 99;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int iHashCode = i2 % 2 == 0 ? (this.IsEnabledMessageCompanion.hashCode() + 56) << this.IsEnabledMessage.hashCode() : (this.IsEnabledMessageCompanion.hashCode() * 31) + this.IsEnabledMessage.hashCode();
        int i3 = IsEnabledMessageCompanion + 53;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final String ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.IsEnabledMessage;
        int i5 = i3 + 117;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final KClass<?> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 35;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        KClass<?> kClass = this.IsEnabledMessageCompanion;
        int i5 = i2 + 115;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return kClass;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            int i2 = IsEnabledMessageCompanion + 105;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(p0 instanceof FacialServiceLocatorIdentifier)) {
            return false;
        }
        FacialServiceLocatorIdentifier facialServiceLocatorIdentifier = (FacialServiceLocatorIdentifier) p0;
        if (!Intrinsics.areEqual(this.IsEnabledMessageCompanion, facialServiceLocatorIdentifier.IsEnabledMessageCompanion)) {
            int i4 = IsEnabledMessageCompanion + 9;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return false;
            }
            throw null;
        }
        if (Intrinsics.areEqual(this.IsEnabledMessage, facialServiceLocatorIdentifier.IsEnabledMessage)) {
            int i5 = IsEnabledMessage + 43;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        int i7 = IsEnabledMessageCompanion + 117;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
