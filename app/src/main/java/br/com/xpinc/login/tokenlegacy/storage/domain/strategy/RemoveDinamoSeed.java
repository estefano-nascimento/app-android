package br.com.xpinc.login.tokenlegacy.storage.domain.strategy;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0010\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\r"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/storage/domain/strategy/RemoveDinamoSeed;", "", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Ljava/lang/String;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RemoveDinamoSeed {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String ColorUtils;

    public RemoveDinamoSeed(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.ColorUtils = str;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.ColorUtils;
        StringBuilder sb = new StringBuilder("RemoveDinamoSeed(ColorUtils=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 67;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            iHashCode = this.ColorUtils.hashCode();
            int i3 = 90 / 0;
        } else {
            iHashCode = this.ColorUtils.hashCode();
        }
        int i4 = FlutterError + 17;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.ColorUtils;
        int i5 = i3 + 3;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            int i2 = FlutterError + 21;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(p0 instanceof RemoveDinamoSeed)) {
            int i4 = IsEnabledMessageCompanion + 45;
            FlutterError = i4 % 128;
            return !(i4 % 2 == 0);
        }
        if (!Intrinsics.areEqual(this.ColorUtils, ((RemoveDinamoSeed) p0).ColorUtils)) {
            return false;
        }
        int i5 = IsEnabledMessageCompanion + 45;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return true;
    }
}
