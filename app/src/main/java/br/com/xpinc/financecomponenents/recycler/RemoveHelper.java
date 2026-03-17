package br.com.xpinc.financecomponenents.recycler;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0004¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0004¢\u0006\u0004\b\f\u0010\u000bJ%\u0010\f\u001a\u00020\r2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0004¢\u0006\u0004\b\f\u0010\u000eJ%\u0010\u000f\u001a\u00020\r2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0004¢\u0006\u0004\b\u000f\u0010\u000e"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/RemoveHelper;", "T", "", "<init>", "()V", "", "p0", "", "p1", "", "IsEnabledMessageCompanion", "(ILjava/util/List;)Z", "FlutterError", "", "(Ljava/util/List;I)V", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class RemoveHelper<T> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    public static boolean IsEnabledMessageCompanion(int p0, List<T> p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        int i2 = p0 + 1;
        if (i2 == p1.size()) {
            return true;
        }
        int i3 = ColorUtilsCompanion + 5;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        boolean z = p1.get(i2) instanceof RemovableHeader;
        if (i4 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (z) {
            return true;
        }
        int i5 = ColorUtilsCompanion + 13;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public static boolean FlutterError(int p0, List<T> p1) {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 47;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p1, "");
            i = p0 + 1;
        } else {
            Intrinsics.checkNotNullParameter(p1, "");
            i = p0 - 1;
        }
        boolean z = p1.get(i) instanceof RemovableHeader;
        int i4 = IsEnabledMessage + 37;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static void FlutterError(List<T> p0, int p1) {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 47;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.remove(p1);
            i = p1 >>> 1;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.remove(p1);
            i = p1 - 1;
        }
        p0.remove(i);
    }

    public static void ColorUtilsCompanion(List<T> p0, int p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.remove(p1);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        p0.remove(p1);
        int i3 = ColorUtilsCompanion + 71;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
    }
}
