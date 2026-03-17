package androidx.media3.common.util;

import android.media.AudioFocusRequest;
import android.media.AudioProfile;
import android.media.MediaCodec;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackStateEvent;
import android.media.metrics.TrackChangeEvent;
import android.net.http.HttpEngine;
import android.net.http.NetworkException;
import android.net.http.UrlResponseInfo;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Util$$ExternalSyntheticApiModelOutline5 {
    public static /* synthetic */ void ToggleMessage() {
    }

    public static /* bridge */ /* synthetic */ boolean WakelockPlusApiCompanion(Object obj) {
        return obj instanceof NetworkException;
    }

    public static /* bridge */ /* synthetic */ UrlResponseInfo mf_(Object obj) {
        return (UrlResponseInfo) obj;
    }

    public static /* bridge */ /* synthetic */ NetworkException lX_(Object obj) {
        return (NetworkException) obj;
    }

    public static /* bridge */ /* synthetic */ HttpEngine lW_(Object obj) {
        return (HttpEngine) obj;
    }

    public static /* synthetic */ TrackChangeEvent.Builder lP_(int i) {
        return new TrackChangeEvent.Builder(i);
    }

    public static /* synthetic */ PlaybackStateEvent.Builder lL_() {
        return new PlaybackStateEvent.Builder();
    }

    public static /* bridge */ /* synthetic */ PlaybackMetrics.Builder lI_(Object obj) {
        return (PlaybackMetrics.Builder) obj;
    }

    public static /* synthetic */ PlaybackMetrics.Builder lE_() {
        return new PlaybackMetrics.Builder();
    }

    public static /* synthetic */ PlaybackErrorEvent.Builder lz_() {
        return new PlaybackErrorEvent.Builder();
    }

    public static /* synthetic */ NetworkEvent.Builder lv_() {
        return new NetworkEvent.Builder();
    }

    public static /* bridge */ /* synthetic */ MediaMetricsManager lu_(Object obj) {
        return (MediaMetricsManager) obj;
    }

    public static /* synthetic */ MediaCodec.CryptoInfo.Pattern lr_(int i, int i2) {
        return new MediaCodec.CryptoInfo.Pattern(i, i2);
    }

    public static /* bridge */ /* synthetic */ AudioProfile lq_(Object obj) {
        return (AudioProfile) obj;
    }

    public static /* synthetic */ AudioFocusRequest.Builder lo_(AudioFocusRequest audioFocusRequest) {
        return new AudioFocusRequest.Builder(audioFocusRequest);
    }

    public static /* synthetic */ AudioFocusRequest.Builder lk_(int i) {
        return new AudioFocusRequest.Builder(i);
    }
}
