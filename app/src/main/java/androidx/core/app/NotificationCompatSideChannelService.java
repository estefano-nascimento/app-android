package androidx.core.app;

import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.os.RemoteException;
import android.support.v4.app.INotificationSideChannel;

/* JADX INFO: loaded from: classes6.dex */
public abstract class NotificationCompatSideChannelService extends Service {
    public abstract void ColorUtilsCompanion(String str, int i, String str2);

    public abstract void FlutterError(String str);

    public abstract void IsEnabledMessageCompanion(String str, int i, String str2, Notification notification);

    class NotificationSideChannelStub extends INotificationSideChannel.Stub {
        final /* synthetic */ NotificationCompatSideChannelService IsEnabledMessageCompanion;

        @Override // android.support.v4.app.INotificationSideChannel
        public void ColorUtils(String str, int i, String str2, Notification notification) throws RemoteException {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion(getCallingUid(), str);
            long jClearCallingIdentity = clearCallingIdentity();
            try {
                this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(str, i, str2, notification);
            } finally {
                restoreCallingIdentity(jClearCallingIdentity);
            }
        }

        @Override // android.support.v4.app.INotificationSideChannel
        public void ColorUtils(String str, int i, String str2) throws RemoteException {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion(getCallingUid(), str);
            long jClearCallingIdentity = clearCallingIdentity();
            try {
                this.IsEnabledMessageCompanion.ColorUtilsCompanion(str, i, str2);
            } finally {
                restoreCallingIdentity(jClearCallingIdentity);
            }
        }

        @Override // android.support.v4.app.INotificationSideChannel
        public void ColorUtilsCompanion(String str) {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion(getCallingUid(), str);
            long jClearCallingIdentity = clearCallingIdentity();
            try {
                this.IsEnabledMessageCompanion.FlutterError(str);
            } finally {
                restoreCallingIdentity(jClearCallingIdentity);
            }
        }
    }

    void ColorUtilsCompanion(int i, String str) {
        for (String str2 : getPackageManager().getPackagesForUid(i)) {
            if (str2.equals(str)) {
                return;
            }
        }
        StringBuilder sb = new StringBuilder("NotificationSideChannelService: Uid ");
        sb.append(i);
        sb.append(" is not authorized for package ");
        sb.append(str);
        throw new SecurityException(sb.toString());
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }
}
