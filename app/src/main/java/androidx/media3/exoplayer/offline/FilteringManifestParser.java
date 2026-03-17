package androidx.media3.exoplayer.offline;

import android.net.Uri;
import androidx.media3.common.StreamKey;
import androidx.media3.exoplayer.offline.FilterableManifest;
import androidx.media3.exoplayer.upstream.ParsingLoadable;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class FilteringManifestParser<T extends FilterableManifest<T>> implements ParsingLoadable.Parser<T> {
    private final ParsingLoadable.Parser<? extends T> ColorUtilsCompanion;
    private final List<StreamKey> IsEnabledMessage;

    @Override // androidx.media3.exoplayer.upstream.ParsingLoadable.Parser
    public final /* synthetic */ Object IsEnabledMessageCompanion(Uri uri, InputStream inputStream) throws IOException {
        T tIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion(uri, inputStream);
        List<StreamKey> list = this.IsEnabledMessage;
        return (list == null || list.isEmpty()) ? tIsEnabledMessageCompanion : (FilterableManifest) tIsEnabledMessageCompanion.ColorUtils(this.IsEnabledMessage);
    }

    public FilteringManifestParser(ParsingLoadable.Parser<? extends T> parser, List<StreamKey> list) {
        this.ColorUtilsCompanion = parser;
        this.IsEnabledMessage = list;
    }
}
