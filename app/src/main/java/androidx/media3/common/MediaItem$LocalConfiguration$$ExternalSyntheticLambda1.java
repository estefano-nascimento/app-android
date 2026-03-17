package androidx.media3.common;

import android.os.Bundle;
import androidx.media3.common.MediaItem;
import com.google.common.base.Function;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class MediaItem$LocalConfiguration$$ExternalSyntheticLambda1 implements Function {
    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        MediaItem.SubtitleConfiguration subtitleConfiguration = (MediaItem.SubtitleConfiguration) obj;
        Bundle bundle = new Bundle();
        bundle.putParcelable(MediaItem.SubtitleConfiguration.WakelockPlusApi, subtitleConfiguration.ArtificialStackFrames);
        String str = subtitleConfiguration.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (str != null) {
            bundle.putString(MediaItem.SubtitleConfiguration.FlutterError, str);
        }
        String str2 = subtitleConfiguration.WakelockPlusApiCompanion;
        if (str2 != null) {
            bundle.putString(MediaItem.SubtitleConfiguration.IsEnabledMessageCompanion, str2);
        }
        int i = subtitleConfiguration.WakelockPlusApiCodec;
        if (i != 0) {
            bundle.putInt(MediaItem.SubtitleConfiguration.Messages_gKt, i);
        }
        int i2 = subtitleConfiguration.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (i2 != 0) {
            bundle.putInt(MediaItem.SubtitleConfiguration.ColorUtilsCompanion, i2);
        }
        String str3 = subtitleConfiguration.ToggleMessage;
        if (str3 != null) {
            bundle.putString(MediaItem.SubtitleConfiguration.ColorUtils, str3);
        }
        String str4 = subtitleConfiguration.ToggleMessageCompanion;
        if (str4 != null) {
            bundle.putString(MediaItem.SubtitleConfiguration.IsEnabledMessage, str4);
        }
        return bundle;
    }
}
