package br.com.xp.notificationcenter.domain.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u000b"}, d2 = {"Lbr/com/xp/notificationcenter/domain/model/XPAnswersItem;", "", "", "notificationId", "", "answer", "<init>", "(Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "copy", "(Ljava/lang/String;Z)Lbr/com/xp/notificationcenter/domain/model/XPAnswersItem;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getNotificationId", "Z", "getAnswer"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class XPAnswersItem {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final boolean answer;
    private final String notificationId;

    public XPAnswersItem(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        this.notificationId = str;
        this.answer = z;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.notificationId;
        boolean z = this.answer;
        StringBuilder sb = new StringBuilder("XPAnswersItem(notificationId=");
        sb.append(str);
        sb.append(", answer=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.notificationId.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.answer);
        int i4 = FlutterError + 59;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getNotificationId() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 29;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.notificationId;
        int i5 = i2 + 91;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean getAnswer() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 109;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.answer;
        int i5 = i2 + 109;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 119;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof XPAnswersItem)) {
            int i5 = i2 + 21;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        XPAnswersItem xPAnswersItem = (XPAnswersItem) other;
        if (!Intrinsics.areEqual(this.notificationId, xPAnswersItem.notificationId)) {
            return false;
        }
        if (this.answer == xPAnswersItem.answer) {
            return true;
        }
        int i7 = FlutterError + 73;
        IsEnabledMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final XPAnswersItem copy(String notificationId, boolean answer) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(notificationId, "");
        XPAnswersItem xPAnswersItem = new XPAnswersItem(notificationId, answer);
        int i2 = FlutterError + 55;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return xPAnswersItem;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        boolean z = this.answer;
        int i4 = i3 + 109;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.notificationId;
        if (i3 != 0) {
            int i4 = 12 / 0;
        }
        return str;
    }

    public static /* synthetic */ XPAnswersItem copy$default(XPAnswersItem xPAnswersItem, String str, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 71;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 93;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            str = xPAnswersItem.notificationId;
            if (i7 == 0) {
                int i8 = 67 / 0;
            }
        }
        if ((i & 2) != 0) {
            int i9 = FlutterError + 11;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            z = xPAnswersItem.answer;
        }
        return xPAnswersItem.copy(str, z);
    }
}
