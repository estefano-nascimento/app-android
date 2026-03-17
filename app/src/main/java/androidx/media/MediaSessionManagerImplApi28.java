package androidx.media;

import android.media.session.MediaSessionManager;
import androidx.media.MediaSessionManagerImplBase;
import androidx.media3.common.util.Util$$ExternalSyntheticApiModelOutline0;

/* JADX INFO: loaded from: classes6.dex */
class MediaSessionManagerImplApi28 extends MediaSessionManagerImplApi21 {

    static final class RemoteUserInfoImplApi28 extends MediaSessionManagerImplBase.RemoteUserInfoImplBase {
        final MediaSessionManager.RemoteUserInfo ColorUtils;

        RemoteUserInfoImplApi28(String str, int i, int i2) {
            super(str, i, i2);
            this.ColorUtils = Util$$ExternalSyntheticApiModelOutline0.kL_(str, i, i2);
        }

        RemoteUserInfoImplApi28(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
            super(remoteUserInfo.getPackageName(), remoteUserInfo.getPid(), remoteUserInfo.getUid());
            this.ColorUtils = remoteUserInfo;
        }

        static String kD_(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
            return remoteUserInfo.getPackageName();
        }
    }
}
