package br.com.xpinc.mobile.commons.deeplink.domain;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0014\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013"}, d2 = {"Lbr/com/xpinc/mobile/commons/deeplink/domain/BaseDeeplinkRouteModel;", "", "", "p0", "", "p1", "<init>", "(Ljava/lang/String;Z)V", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Ljava/lang/String;", "FlutterError", "Z", "()Z", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BaseDeeplinkRouteModel {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final boolean ColorUtils;

    private BaseDeeplinkRouteModel(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        this.ColorUtilsCompanion = str;
        this.ColorUtils = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ BaseDeeplinkRouteModel(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = ColorUtils + 121;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 59;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 3 / 4;
            } else {
                int i7 = 2 % 2;
            }
            z = true;
        }
        this(str, z);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.ColorUtilsCompanion;
        boolean z = this.ColorUtils;
        StringBuilder sb = new StringBuilder("BaseDeeplinkRouteModel(ColorUtilsCompanion=");
        sb.append(str);
        sb.append(", ColorUtils=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        IsEnabledMessageCompanion = i2 % 128;
        int iHashCode = i2 % 2 == 0 ? (this.ColorUtilsCompanion.hashCode() % 92) >> UByte$$ExternalSyntheticBackport0.m(this.ColorUtils) : (this.ColorUtilsCompanion.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.ColorUtils);
        int i3 = ColorUtils + 99;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 25 / 0;
        }
        return iHashCode;
    }

    public final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.ColorUtilsCompanion;
        int i4 = i3 + 77;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof BaseDeeplinkRouteModel)) {
            int i2 = IsEnabledMessageCompanion + 105;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        BaseDeeplinkRouteModel baseDeeplinkRouteModel = (BaseDeeplinkRouteModel) p0;
        if (!Intrinsics.areEqual(this.ColorUtilsCompanion, baseDeeplinkRouteModel.ColorUtilsCompanion)) {
            return false;
        }
        if (this.ColorUtils == baseDeeplinkRouteModel.ColorUtils) {
            return true;
        }
        int i4 = IsEnabledMessageCompanion + 41;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }
}
