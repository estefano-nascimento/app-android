package androidx.media3.exoplayer.hls.playlist;

import android.net.Uri;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.StreamKey;
import com.dynatrace.android.agent.AdkSettings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class HlsMultivariantPlaylist extends HlsPlaylist {
    public static final HlsMultivariantPlaylist FlutterError = new HlsMultivariantPlaylist("", Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), null, Collections.emptyList(), false, Collections.emptyMap(), Collections.emptyList());
    public final List<Rendition> ColorUtils;
    public final List<Uri> ColorUtilsCompanion;
    public final Format IsEnabledMessage;
    public final List<Rendition> IsEnabledMessageCompanion;
    public final List<Variant> Messages_gKt;
    public final List<Format> ToggleMessage;
    public final Map<String, String> ToggleMessageCompanion;
    public final List<DrmInitData> WakelockPlusApi;
    public final List<Rendition> WakelockPlusApiCompanion;
    public final List<Rendition> WakelockPlusApiCompanionExternalSyntheticLambda0;

    public static final class Variant {
        public final String ColorUtils;
        public final Format ColorUtilsCompanion;
        public final String FlutterError;
        public final String IsEnabledMessage;
        public final Uri IsEnabledMessageCompanion;
        public final String WakelockPlusApiCompanion;

        public Variant(Uri uri, Format format, String str, String str2, String str3, String str4) {
            this.IsEnabledMessageCompanion = uri;
            this.ColorUtilsCompanion = format;
            this.WakelockPlusApiCompanion = str;
            this.ColorUtils = str2;
            this.IsEnabledMessage = str3;
            this.FlutterError = str4;
        }

        public static Variant ColorUtilsCompanion(Uri uri) {
            Format.Builder builder = new Format.Builder();
            builder.WakelockPlusApiCompanioncodec2 = AdkSettings.PLATFORM_TYPE_MOBILE;
            builder.ToggleMessage = MimeTypes.ArtificialStackFrames(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.APPLICATION_M3U8);
            return new Variant(uri, new Format(builder, (byte) 0), null, null, null, null);
        }
    }

    public static final class Rendition {
        public final String ColorUtilsCompanion;
        public final Uri FlutterError;
        public final String IsEnabledMessage;
        public final Format IsEnabledMessageCompanion;

        public Rendition(Uri uri, Format format, String str, String str2) {
            this.FlutterError = uri;
            this.IsEnabledMessageCompanion = format;
            this.IsEnabledMessage = str;
            this.ColorUtilsCompanion = str2;
        }
    }

    public HlsMultivariantPlaylist(String str, List<String> list, List<Variant> list2, List<Rendition> list3, List<Rendition> list4, List<Rendition> list5, List<Rendition> list6, Format format, List<Format> list7, boolean z, Map<String, String> map, List<DrmInitData> list8) {
        super(str, list, z);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list2.size(); i++) {
            Uri uri = list2.get(i).IsEnabledMessageCompanion;
            if (!arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
        FlutterError(list3, arrayList);
        FlutterError(list4, arrayList);
        FlutterError(list5, arrayList);
        FlutterError(list6, arrayList);
        this.ColorUtilsCompanion = Collections.unmodifiableList(arrayList);
        this.Messages_gKt = Collections.unmodifiableList(list2);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = Collections.unmodifiableList(list3);
        this.ColorUtils = Collections.unmodifiableList(list4);
        this.WakelockPlusApiCompanion = Collections.unmodifiableList(list5);
        this.IsEnabledMessageCompanion = Collections.unmodifiableList(list6);
        this.IsEnabledMessage = format;
        this.ToggleMessage = list7 != null ? Collections.unmodifiableList(list7) : null;
        this.ToggleMessageCompanion = Collections.unmodifiableMap(map);
        this.WakelockPlusApi = Collections.unmodifiableList(list8);
    }

    public static HlsMultivariantPlaylist FlutterError(String str) {
        return new HlsMultivariantPlaylist("", Collections.emptyList(), Collections.singletonList(Variant.ColorUtilsCompanion(Uri.parse(str))), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), null, null, false, Collections.emptyMap(), Collections.emptyList());
    }

    private static void FlutterError(List<Rendition> list, List<Uri> list2) {
        for (int i = 0; i < list.size(); i++) {
            Uri uri = list.get(i).FlutterError;
            if (uri != null && !list2.contains(uri)) {
                list2.add(uri);
            }
        }
    }

    private static <T> List<T> ColorUtils(List<T> list, int i, List<StreamKey> list2) {
        ArrayList arrayList = new ArrayList(list2.size());
        for (int i2 = 0; i2 < list.size(); i2++) {
            T t = list.get(i2);
            int i3 = 0;
            while (true) {
                if (i3 < list2.size()) {
                    StreamKey streamKey = list2.get(i3);
                    if (streamKey.groupIndex == i && streamKey.streamIndex == i2) {
                        arrayList.add(t);
                        break;
                    }
                    i3++;
                }
            }
        }
        return arrayList;
    }

    @Override // androidx.media3.exoplayer.offline.FilterableManifest
    public final /* synthetic */ HlsPlaylist ColorUtils(List list) {
        return new HlsMultivariantPlaylist(this.ICustomTabsCallback, this.ICustomTabsCallback_Parcel, ColorUtils(this.Messages_gKt, 0, list), Collections.emptyList(), ColorUtils(this.ColorUtils, 1, list), ColorUtils(this.WakelockPlusApiCompanion, 2, list), Collections.emptyList(), this.IsEnabledMessage, this.ToggleMessage, this.ICustomTabsCallbackStubProxy, this.ToggleMessageCompanion, this.WakelockPlusApi);
    }
}
