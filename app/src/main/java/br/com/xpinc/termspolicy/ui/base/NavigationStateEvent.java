package br.com.xpinc.termspolicy.ui.base;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0080\b\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00028\u00008\u0006¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\b8\u0006@BX\u0086\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/base/NavigationStateEvent;", "T", "", "p0", "<init>", "(Ljava/lang/Object;)V", "ColorUtilsCompanion", "()Ljava/lang/Object;", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Ljava/lang/Object;", "ColorUtils", "Z", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class NavigationStateEvent<T> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public boolean FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final T ColorUtilsCompanion;

    public NavigationStateEvent(T t) {
        this.ColorUtilsCompanion = t;
    }

    public final String toString() {
        int i = 2 % 2;
        T t = this.ColorUtilsCompanion;
        StringBuilder sb = new StringBuilder("NavigationStateEvent(ColorUtilsCompanion=");
        sb.append(t);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 49;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 13;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        T t = this.ColorUtilsCompanion;
        if (t != null) {
            return t.hashCode();
        }
        int i5 = i2 + 25;
        IsEnabledMessageCompanion = i5 % 128;
        return i5 % 2 != 0 ? 1 : 0;
    }

    public final T ColorUtilsCompanion() {
        int i = 2 % 2;
        if (this.FlutterError) {
            int i2 = FlutterError + 59;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return null;
        }
        this.FlutterError = true;
        T t = this.ColorUtilsCompanion;
        int i4 = FlutterError + 103;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return t;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            int i2 = FlutterError + 71;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return true;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!(p0 instanceof NavigationStateEvent)) {
            int i3 = FlutterError + 27;
            IsEnabledMessageCompanion = i3 % 128;
            return i3 % 2 != 0;
        }
        if (Intrinsics.areEqual(this.ColorUtilsCompanion, ((NavigationStateEvent) p0).ColorUtilsCompanion)) {
            return true;
        }
        int i4 = IsEnabledMessageCompanion + 63;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }
}
