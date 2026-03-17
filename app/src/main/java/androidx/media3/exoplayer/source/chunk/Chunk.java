package androidx.media3.exoplayer.source.chunk;

import android.net.Uri;
import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.StatsDataSource;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.upstream.Loader;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public abstract class Chunk implements Loader.Loadable {
    public final long ArtificialStackFrames;
    public final Object CoroutineDebuggingKt;
    public final Format ICustomTabsCallback;
    public final int ICustomTabsCallbackDefault;
    public final long WakelockPlusApiCodec;
    public final DataSpec WakelockPlusApiCompanionExternalSyntheticLambda0;
    protected final StatsDataSource WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final long WakelockPlusApiCompanioncodec2 = LoadEventInfo.IsEnabledMessage();
    public final int _CREATION;

    public Chunk(DataSource dataSource, DataSpec dataSpec, int i, Format format, int i2, Object obj, long j, long j2) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new StatsDataSource(dataSource);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = (DataSpec) Assertions.FlutterError(dataSpec);
        this.ICustomTabsCallbackDefault = i;
        this.ICustomTabsCallback = format;
        this._CREATION = i2;
        this.CoroutineDebuggingKt = obj;
        this.ArtificialStackFrames = j;
        this.WakelockPlusApiCodec = j2;
    }

    public final long ColorUtilsCompanion() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion;
    }

    public final Map<String, List<String>> IsEnabledMessageCompanion() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage;
    }

    public final Uri ToggleMessageCompanion() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion;
    }
}
