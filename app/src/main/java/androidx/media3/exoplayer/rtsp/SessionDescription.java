package androidx.media3.exoplayer.rtsp;

import android.net.Uri;
import androidx.media3.common.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
final class SessionDescription {
    public final String ColorUtils;
    public final String ColorUtilsCompanion;
    public final int FlutterError;
    public final ImmutableMap<String, String> IsEnabledMessage;
    public final String IsEnabledMessageCompanion;
    public final ImmutableList<MediaDescription> Messages_gKt;
    public final String ToggleMessage;
    public final String ToggleMessageCompanion;
    public final String WakelockPlusApi;
    public final String WakelockPlusApiCompanion;
    public final String WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final Uri WakelockPlusApiCompanioncodec2;

    /* synthetic */ SessionDescription(Builder builder, byte b) {
        this(builder);
    }

    public static final class Builder {
        String ArtificialStackFrames;
        String ColorUtils;
        String ColorUtilsCompanion;
        String IsEnabledMessageCompanion;
        String Messages_gKt;
        String ToggleMessage;
        String ToggleMessageCompanion;
        String WakelockPlusApi;
        Uri WakelockPlusApiCompanionExternalSyntheticLambda1;
        final HashMap<String, String> IsEnabledMessage = new HashMap<>();
        final ImmutableList.Builder<MediaDescription> WakelockPlusApiCompanion = new ImmutableList.Builder<>();
        int FlutterError = -1;
    }

    private SessionDescription(Builder builder) {
        this.IsEnabledMessage = ImmutableMap.copyOf((Map) builder.IsEnabledMessage);
        this.Messages_gKt = builder.WakelockPlusApiCompanion.build();
        this.ToggleMessageCompanion = (String) Util.ColorUtilsCompanion(builder.ToggleMessage);
        this.ToggleMessage = (String) Util.ColorUtilsCompanion(builder.WakelockPlusApi);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = (String) Util.ColorUtilsCompanion(builder.ArtificialStackFrames);
        this.WakelockPlusApiCompanioncodec2 = builder.WakelockPlusApiCompanionExternalSyntheticLambda1;
        this.ColorUtilsCompanion = builder.IsEnabledMessageCompanion;
        this.FlutterError = builder.FlutterError;
        this.ColorUtils = builder.ColorUtils;
        this.IsEnabledMessageCompanion = builder.ColorUtilsCompanion;
        this.WakelockPlusApiCompanion = builder.ToggleMessageCompanion;
        this.WakelockPlusApi = builder.Messages_gKt;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SessionDescription sessionDescription = (SessionDescription) obj;
        return this.FlutterError == sessionDescription.FlutterError && this.IsEnabledMessage.equals(sessionDescription.IsEnabledMessage) && this.Messages_gKt.equals(sessionDescription.Messages_gKt) && Util.IsEnabledMessageCompanion(this.ToggleMessage, sessionDescription.ToggleMessage) && Util.IsEnabledMessageCompanion(this.ToggleMessageCompanion, sessionDescription.ToggleMessageCompanion) && Util.IsEnabledMessageCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1, sessionDescription.WakelockPlusApiCompanionExternalSyntheticLambda1) && Util.IsEnabledMessageCompanion(this.WakelockPlusApi, sessionDescription.WakelockPlusApi) && Util.IsEnabledMessageCompanion(this.WakelockPlusApiCompanioncodec2, sessionDescription.WakelockPlusApiCompanioncodec2) && Util.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, sessionDescription.IsEnabledMessageCompanion) && Util.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion, sessionDescription.WakelockPlusApiCompanion) && Util.IsEnabledMessageCompanion(this.ColorUtilsCompanion, sessionDescription.ColorUtilsCompanion) && Util.IsEnabledMessageCompanion(this.ColorUtils, sessionDescription.ColorUtils);
    }

    public final int hashCode() {
        int iHashCode = this.IsEnabledMessage.hashCode();
        int iHashCode2 = this.Messages_gKt.hashCode();
        String str = this.ToggleMessage;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        String str2 = this.ToggleMessageCompanion;
        int iHashCode4 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        int iHashCode5 = str3 == null ? 0 : str3.hashCode();
        int i = this.FlutterError;
        String str4 = this.WakelockPlusApi;
        int iHashCode6 = str4 == null ? 0 : str4.hashCode();
        Uri uri = this.WakelockPlusApiCompanioncodec2;
        int iHashCode7 = uri == null ? 0 : uri.hashCode();
        String str5 = this.IsEnabledMessageCompanion;
        int iHashCode8 = str5 == null ? 0 : str5.hashCode();
        String str6 = this.WakelockPlusApiCompanion;
        int iHashCode9 = str6 == null ? 0 : str6.hashCode();
        String str7 = this.ColorUtilsCompanion;
        int iHashCode10 = str7 == null ? 0 : str7.hashCode();
        String str8 = this.ColorUtils;
        return ((((((((((((((((((((((iHashCode + 217) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + i) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + iHashCode10) * 31) + (str8 != null ? str8.hashCode() : 0);
    }
}
