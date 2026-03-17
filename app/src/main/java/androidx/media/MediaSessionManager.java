package androidx.media;

import android.media.session.MediaSessionManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.media.MediaSessionManagerImplApi28;
import androidx.media.MediaSessionManagerImplBase;

/* JADX INFO: loaded from: classes6.dex */
public final class MediaSessionManager {
    static final boolean IsEnabledMessage = Log.isLoggable("MediaSessionManager", 3);
    private static final Object FlutterError = new Object();

    interface MediaSessionManagerImpl {
    }

    interface RemoteUserInfoImpl {
    }

    public static final class RemoteUserInfo {
        RemoteUserInfoImpl ColorUtilsCompanion;

        public RemoteUserInfo(String str, int i, int i2) {
            if (str == null) {
                throw new NullPointerException("package shouldn't be null");
            }
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("packageName should be nonempty");
            }
            if (Build.VERSION.SDK_INT >= 28) {
                this.ColorUtilsCompanion = new MediaSessionManagerImplApi28.RemoteUserInfoImplApi28(str, i, i2);
            } else {
                this.ColorUtilsCompanion = new MediaSessionManagerImplBase.RemoteUserInfoImplBase(str, i, i2);
            }
        }

        public RemoteUserInfo(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
            String strKD_ = MediaSessionManagerImplApi28.RemoteUserInfoImplApi28.kD_(remoteUserInfo);
            if (strKD_ == null) {
                throw new NullPointerException("package shouldn't be null");
            }
            if (TextUtils.isEmpty(strKD_)) {
                throw new IllegalArgumentException("packageName should be nonempty");
            }
            this.ColorUtilsCompanion = new MediaSessionManagerImplApi28.RemoteUserInfoImplApi28(remoteUserInfo);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof RemoteUserInfo) {
                return this.ColorUtilsCompanion.equals(((RemoteUserInfo) obj).ColorUtilsCompanion);
            }
            return false;
        }

        public final int hashCode() {
            return this.ColorUtilsCompanion.hashCode();
        }
    }
}
