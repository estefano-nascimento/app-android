package androidx.media3.common.util;

import android.app.ForegroundServiceStartNotAllowedException;
import android.media.AudioFocusRequest;
import android.media.session.MediaSessionManager;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Util$$ExternalSyntheticApiModelOutline0 {
    public static /* synthetic */ void IsEnabledMessageCompanion() {
    }

    public static /* bridge */ /* synthetic */ boolean IsEnabledMessageCompanion(Object obj) {
        return obj instanceof ForegroundServiceStartNotAllowedException;
    }

    public static /* synthetic */ MediaSessionManager.RemoteUserInfo kL_(String str, int i, int i2) {
        return new MediaSessionManager.RemoteUserInfo(str, i, i2);
    }

    public static /* bridge */ /* synthetic */ AudioFocusRequest kK_(Object obj) {
        return (AudioFocusRequest) obj;
    }

    public static /* bridge */ /* synthetic */ ForegroundServiceStartNotAllowedException kH_(Object obj) {
        return (ForegroundServiceStartNotAllowedException) obj;
    }
}
