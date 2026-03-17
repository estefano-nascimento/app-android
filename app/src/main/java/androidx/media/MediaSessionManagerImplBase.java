package androidx.media;

import android.text.TextUtils;
import androidx.core.util.ObjectsCompat;
import androidx.media.MediaSessionManager;

/* JADX INFO: loaded from: classes6.dex */
class MediaSessionManagerImplBase implements MediaSessionManager.MediaSessionManagerImpl {
    private static final boolean IsEnabledMessage = MediaSessionManager.IsEnabledMessage;

    static class RemoteUserInfoImplBase implements MediaSessionManager.RemoteUserInfoImpl {
        private int FlutterError;
        private int IsEnabledMessage;
        private String IsEnabledMessageCompanion;

        RemoteUserInfoImplBase(String str, int i, int i2) {
            this.IsEnabledMessageCompanion = str;
            this.FlutterError = i;
            this.IsEnabledMessage = i2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RemoteUserInfoImplBase)) {
                return false;
            }
            RemoteUserInfoImplBase remoteUserInfoImplBase = (RemoteUserInfoImplBase) obj;
            return (this.FlutterError < 0 || remoteUserInfoImplBase.FlutterError < 0) ? TextUtils.equals(this.IsEnabledMessageCompanion, remoteUserInfoImplBase.IsEnabledMessageCompanion) && this.IsEnabledMessage == remoteUserInfoImplBase.IsEnabledMessage : TextUtils.equals(this.IsEnabledMessageCompanion, remoteUserInfoImplBase.IsEnabledMessageCompanion) && this.FlutterError == remoteUserInfoImplBase.FlutterError && this.IsEnabledMessage == remoteUserInfoImplBase.IsEnabledMessage;
        }

        public int hashCode() {
            return ObjectsCompat.IsEnabledMessage(this.IsEnabledMessageCompanion, Integer.valueOf(this.IsEnabledMessage));
        }
    }
}
