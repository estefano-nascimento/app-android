package androidx.media3.exoplayer.upstream;

import android.net.Uri;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSourceInputStream;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.StatsDataSource;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.upstream.Loader;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public final class ParsingLoadable<T> implements Loader.Loadable {
    public final long ColorUtils;
    public final int ColorUtilsCompanion;
    public volatile T FlutterError;
    public final StatsDataSource IsEnabledMessage;
    public final DataSpec IsEnabledMessageCompanion;
    private final Parser<? extends T> ToggleMessage;

    public interface Parser<T> {
        T IsEnabledMessageCompanion(Uri uri, InputStream inputStream) throws IOException;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
    public final void FlutterError() {
    }

    public static <T> T ColorUtilsCompanion(DataSource dataSource, Parser<? extends T> parser, DataSpec dataSpec) throws IOException {
        ParsingLoadable parsingLoadable = new ParsingLoadable(dataSource, dataSpec, 4, parser);
        parsingLoadable.IsEnabledMessage();
        return (T) Assertions.FlutterError(parsingLoadable.FlutterError);
    }

    public ParsingLoadable(DataSource dataSource, Uri uri, int i, Parser<? extends T> parser) {
        DataSpec.Builder builder = new DataSpec.Builder();
        builder.ToggleMessage = uri;
        builder.FlutterError = 1;
        this(dataSource, builder.ColorUtils(), i, parser);
    }

    private ParsingLoadable(DataSource dataSource, DataSpec dataSpec, int i, Parser<? extends T> parser) {
        this.IsEnabledMessage = new StatsDataSource(dataSource);
        this.IsEnabledMessageCompanion = dataSpec;
        this.ColorUtilsCompanion = i;
        this.ToggleMessage = parser;
        this.ColorUtils = LoadEventInfo.IsEnabledMessage();
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
    public final void IsEnabledMessage() throws IOException {
        this.IsEnabledMessage.ColorUtilsCompanion = 0L;
        DataSourceInputStream dataSourceInputStream = new DataSourceInputStream(this.IsEnabledMessage, this.IsEnabledMessageCompanion);
        try {
            dataSourceInputStream.ColorUtils();
            this.FlutterError = this.ToggleMessage.IsEnabledMessageCompanion((Uri) Assertions.FlutterError(this.IsEnabledMessage.ColorUtils.IsEnabledMessageCompanion()), dataSourceInputStream);
        } finally {
            Util.FlutterError(dataSourceInputStream);
        }
    }
}
