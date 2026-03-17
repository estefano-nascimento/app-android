package br.com.xpinc.antifraud.controller.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\tJ\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u000b"}, d2 = {"Lbr/com/xpinc/antifraud/controller/model/AntifraudData;", "", "", "antifraudId", "", "approved", "<init>", "(IZ)V", "component1", "()I", "component2", "()Z", "copy", "(IZ)Lbr/com/xpinc/antifraud/controller/model/AntifraudData;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "I", "getAntifraudId", "Z", "getApproved"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AntifraudData {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final int antifraudId;
    private final boolean approved;

    public AntifraudData(int i, boolean z) {
        this.antifraudId = i;
        this.approved = z;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.antifraudId;
        boolean z = this.approved;
        StringBuilder sb = new StringBuilder("AntifraudData(antifraudId=");
        sb.append(i2);
        sb.append(", approved=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i3 = IsEnabledMessage + 1;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        FlutterError = i2 % 128;
        int iM = i2 % 2 == 0 ? (this.antifraudId * 109) / UByte$$ExternalSyntheticBackport0.m(this.approved) : (this.antifraudId * 31) + UByte$$ExternalSyntheticBackport0.m(this.approved);
        int i3 = IsEnabledMessage + 25;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return iM;
        }
        throw null;
    }

    public final boolean getApproved() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        boolean z = this.approved;
        int i5 = i3 + 39;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final int getAntifraudId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 125;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.antifraudId;
        int i6 = i2 + 61;
        FlutterError = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 22 / 0;
        }
        return i5;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 65;
            FlutterError = i2 % 128;
            return !(i2 % 2 == 0);
        }
        if (!(other instanceof AntifraudData)) {
            int i3 = IsEnabledMessage + 115;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        AntifraudData antifraudData = (AntifraudData) other;
        if (this.antifraudId == antifraudData.antifraudId) {
            return this.approved == antifraudData.approved;
        }
        int i5 = FlutterError + 89;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final AntifraudData copy(int antifraudId, boolean approved) {
        int i = 2 % 2;
        AntifraudData antifraudData = new AntifraudData(antifraudId, approved);
        int i2 = FlutterError + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return antifraudData;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 115;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.approved;
        int i5 = i2 + 71;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 99;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.antifraudId;
        int i6 = i2 + 27;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        throw null;
    }

    public static /* synthetic */ AntifraudData copy$default(AntifraudData antifraudData, int i, boolean z, int i2, Object obj) {
        int i3 = 2 % 2;
        if ((i2 & 1) != 0) {
            int i4 = IsEnabledMessage + 119;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            i = antifraudData.antifraudId;
        }
        if ((i2 & 2) != 0) {
            int i6 = FlutterError + 57;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            z = antifraudData.approved;
        }
        AntifraudData antifraudDataCopy = antifraudData.copy(i, z);
        int i8 = FlutterError + 11;
        IsEnabledMessage = i8 % 128;
        if (i8 % 2 == 0) {
            return antifraudDataCopy;
        }
        throw null;
    }
}
