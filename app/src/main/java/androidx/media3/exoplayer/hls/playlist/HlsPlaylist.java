package androidx.media3.exoplayer.hls.playlist;

import androidx.media3.exoplayer.offline.FilterableManifest;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class HlsPlaylist implements FilterableManifest<HlsPlaylist> {
    public final String ICustomTabsCallback;
    public final boolean ICustomTabsCallbackStubProxy;
    public final List<String> ICustomTabsCallback_Parcel;

    protected HlsPlaylist(String str, List<String> list, boolean z) {
        this.ICustomTabsCallback = str;
        this.ICustomTabsCallback_Parcel = Collections.unmodifiableList(list);
        this.ICustomTabsCallbackStubProxy = z;
    }
}
