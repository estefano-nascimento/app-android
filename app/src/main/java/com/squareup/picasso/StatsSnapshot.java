package com.squareup.picasso;

/* JADX INFO: loaded from: classes5.dex */
public class StatsSnapshot {
    public final long ArtificialStackFrames;
    public final long ColorUtils;
    public final long ColorUtilsCompanion;
    public final long FlutterError;
    public final long IsEnabledMessage;
    public final long IsEnabledMessageCompanion;
    public final int Messages_gKt;
    public final int ToggleMessage;
    public final int ToggleMessageCompanion;
    public final int WakelockPlusApi;
    public final long WakelockPlusApiCodec;
    public final long WakelockPlusApiCompanion;
    public final long WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final int WakelockPlusApiCompanionExternalSyntheticLambda1;

    public StatsSnapshot(int i, int i2, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, int i3, int i4, int i5, long j9) {
        this.ToggleMessageCompanion = i;
        this.ToggleMessage = i2;
        this.IsEnabledMessageCompanion = j;
        this.ColorUtilsCompanion = j2;
        this.WakelockPlusApiCodec = j3;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = j4;
        this.ArtificialStackFrames = j5;
        this.FlutterError = j6;
        this.ColorUtils = j7;
        this.IsEnabledMessage = j8;
        this.WakelockPlusApi = i3;
        this.Messages_gKt = i4;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i5;
        this.WakelockPlusApiCompanion = j9;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("StatsSnapshot{maxSize=");
        sb.append(this.ToggleMessageCompanion);
        sb.append(", size=");
        sb.append(this.ToggleMessage);
        sb.append(", cacheHits=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", cacheMisses=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", downloadCount=");
        sb.append(this.WakelockPlusApi);
        sb.append(", totalDownloadSize=");
        sb.append(this.WakelockPlusApiCodec);
        sb.append(", averageDownloadSize=");
        sb.append(this.FlutterError);
        sb.append(", totalOriginalBitmapSize=");
        sb.append(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        sb.append(", totalTransformedBitmapSize=");
        sb.append(this.ArtificialStackFrames);
        sb.append(", averageOriginalBitmapSize=");
        sb.append(this.ColorUtils);
        sb.append(", averageTransformedBitmapSize=");
        sb.append(this.IsEnabledMessage);
        sb.append(", originalBitmapCount=");
        sb.append(this.Messages_gKt);
        sb.append(", transformedBitmapCount=");
        sb.append(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        sb.append(", timeStamp=");
        sb.append(this.WakelockPlusApiCompanion);
        sb.append('}');
        return sb.toString();
    }
}
