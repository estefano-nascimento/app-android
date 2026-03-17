package io.grpc.okhttp.internal.framed;

/* JADX INFO: loaded from: classes5.dex */
public final class Settings {
    public int ColorUtils;
    private int FlutterError;
    public final int[] IsEnabledMessage = new int[10];
    private int IsEnabledMessageCompanion;

    public final Settings IsEnabledMessageCompanion(int i, int i2) {
        int[] iArr = this.IsEnabledMessage;
        if (i >= iArr.length) {
            return this;
        }
        int i3 = 1 << i;
        this.ColorUtils |= i3;
        int i4 = this.FlutterError;
        int i5 = ~i3;
        this.FlutterError = i4 & i5;
        this.IsEnabledMessageCompanion = i5 & this.IsEnabledMessageCompanion;
        iArr[i] = i2;
        return this;
    }
}
