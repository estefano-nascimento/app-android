package androidx.core.app;

import android.app.AppOpsManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.support.v4.app.INotificationSideChannel;
import android.util.Log;
import com.dynatrace.android.agent.Global;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class NotificationManagerCompat {
    private static SideChannelManager FlutterError;
    private static String IsEnabledMessageCompanion;
    private final Context ToggleMessage;
    private final NotificationManager WakelockPlusApi;
    private static final Object ColorUtilsCompanion = new Object();
    private static Set<String> IsEnabledMessage = new HashSet();
    private static final Object ColorUtils = new Object();

    @Retention(RetentionPolicy.SOURCE)
    public @interface InterruptionFilter {
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static class NotificationWithIdAndTag {
    }

    interface Task {
        void ColorUtils(INotificationSideChannel iNotificationSideChannel) throws RemoteException;
    }

    public static NotificationManagerCompat FlutterError(Context context) {
        return new NotificationManagerCompat(context);
    }

    private NotificationManagerCompat(Context context) {
        this.ToggleMessage = context;
        this.WakelockPlusApi = (NotificationManager) context.getSystemService("notification");
    }

    public final void IsEnabledMessageCompanion() {
        this.WakelockPlusApi.cancelAll();
    }

    public final void FlutterError(int i, Notification notification) {
        ColorUtilsCompanion(null, i, notification);
    }

    public final void ColorUtilsCompanion(String str, int i, Notification notification) {
        if (ColorUtilsCompanion(notification)) {
            ColorUtilsCompanion(new NotifyTask(this.ToggleMessage.getPackageName(), i, str, notification));
            this.WakelockPlusApi.cancel(str, i);
        } else {
            this.WakelockPlusApi.notify(str, i, notification);
        }
    }

    public final boolean ColorUtils() {
        if (Build.VERSION.SDK_INT >= 24) {
            return Api24Impl.ColorUtils(this.WakelockPlusApi);
        }
        AppOpsManager appOpsManager = (AppOpsManager) this.ToggleMessage.getSystemService("appops");
        ApplicationInfo applicationInfo = this.ToggleMessage.getApplicationInfo();
        String packageName = this.ToggleMessage.getApplicationContext().getPackageName();
        int i = applicationInfo.uid;
        try {
            Class<?> cls = Class.forName(AppOpsManager.class.getName());
            return ((Integer) cls.getMethod("checkOpNoThrow", Integer.TYPE, Integer.TYPE, String.class).invoke(appOpsManager, Integer.valueOf(((Integer) cls.getDeclaredField("OP_POST_NOTIFICATION").get(Integer.class)).intValue()), Integer.valueOf(i), packageName)).intValue() == 0;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException | RuntimeException | InvocationTargetException unused) {
            return true;
        }
    }

    public final void ie_(NotificationChannel notificationChannel) {
        if (Build.VERSION.SDK_INT >= 26) {
            Api26Impl.if_(this.WakelockPlusApi, notificationChannel);
        }
    }

    public static Set<String> IsEnabledMessageCompanion(Context context) {
        Set<String> set;
        String string = Settings.Secure.getString(context.getContentResolver(), "enabled_notification_listeners");
        synchronized (ColorUtilsCompanion) {
            if (string != null) {
                if (!string.equals(IsEnabledMessageCompanion)) {
                    String[] strArrSplit = string.split(Global.COLON, -1);
                    HashSet hashSet = new HashSet(strArrSplit.length);
                    for (String str : strArrSplit) {
                        ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                        if (componentNameUnflattenFromString != null) {
                            hashSet.add(componentNameUnflattenFromString.getPackageName());
                        }
                    }
                    IsEnabledMessage = hashSet;
                    IsEnabledMessageCompanion = string;
                }
                set = IsEnabledMessage;
            } else {
                set = IsEnabledMessage;
            }
        }
        return set;
    }

    private static boolean ColorUtilsCompanion(Notification notification) {
        Bundle bundleIsEnabledMessageCompanion = NotificationCompat.IsEnabledMessageCompanion(notification);
        return bundleIsEnabledMessageCompanion != null && bundleIsEnabledMessageCompanion.getBoolean("android.support.useSideChannel");
    }

    private void ColorUtilsCompanion(Task task) {
        synchronized (ColorUtils) {
            if (FlutterError == null) {
                FlutterError = new SideChannelManager(this.ToggleMessage.getApplicationContext());
            }
            FlutterError.IsEnabledMessageCompanion(task);
        }
    }

    static class SideChannelManager implements Handler.Callback, ServiceConnection {
        private final Map<ComponentName, ListenerRecord> ColorUtils = new HashMap();
        private Set<String> ColorUtilsCompanion = new HashSet();
        private final Context FlutterError;
        private final Handler IsEnabledMessage;
        private final HandlerThread IsEnabledMessageCompanion;

        SideChannelManager(Context context) {
            this.FlutterError = context;
            HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
            this.IsEnabledMessageCompanion = handlerThread;
            handlerThread.start();
            this.IsEnabledMessage = new Handler(handlerThread.getLooper(), this);
        }

        public void IsEnabledMessageCompanion(Task task) {
            this.IsEnabledMessage.obtainMessage(0, task).sendToTarget();
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                FlutterError((Task) message.obj);
                return true;
            }
            if (i == 1) {
                ServiceConnectedEvent serviceConnectedEvent = (ServiceConnectedEvent) message.obj;
                ColorUtilsCompanion(serviceConnectedEvent.IsEnabledMessage, serviceConnectedEvent.ColorUtilsCompanion);
                return true;
            }
            if (i == 2) {
                ColorUtilsCompanion((ComponentName) message.obj);
                return true;
            }
            if (i != 3) {
                return false;
            }
            IsEnabledMessageCompanion((ComponentName) message.obj);
            return true;
        }

        private void FlutterError(Task task) {
            IsEnabledMessage();
            for (ListenerRecord listenerRecord : this.ColorUtils.values()) {
                listenerRecord.IsEnabledMessageCompanion.add(task);
                ColorUtilsCompanion(listenerRecord);
            }
        }

        private void ColorUtilsCompanion(ComponentName componentName, IBinder iBinder) {
            ListenerRecord listenerRecord = this.ColorUtils.get(componentName);
            if (listenerRecord != null) {
                listenerRecord.FlutterError = INotificationSideChannel.Stub.IsEnabledMessage(iBinder);
                listenerRecord.IsEnabledMessage = 0;
                ColorUtilsCompanion(listenerRecord);
            }
        }

        private void ColorUtilsCompanion(ComponentName componentName) {
            ListenerRecord listenerRecord = this.ColorUtils.get(componentName);
            if (listenerRecord != null) {
                IsEnabledMessage(listenerRecord);
            }
        }

        private void IsEnabledMessageCompanion(ComponentName componentName) {
            ListenerRecord listenerRecord = this.ColorUtils.get(componentName);
            if (listenerRecord != null) {
                ColorUtilsCompanion(listenerRecord);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            this.IsEnabledMessage.obtainMessage(1, new ServiceConnectedEvent(componentName, iBinder)).sendToTarget();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            this.IsEnabledMessage.obtainMessage(2, componentName).sendToTarget();
        }

        private void IsEnabledMessage() {
            Set<String> setIsEnabledMessageCompanion = NotificationManagerCompat.IsEnabledMessageCompanion(this.FlutterError);
            if (setIsEnabledMessageCompanion.equals(this.ColorUtilsCompanion)) {
                return;
            }
            this.ColorUtilsCompanion = setIsEnabledMessageCompanion;
            List<ResolveInfo> listQueryIntentServices = this.FlutterError.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
            HashSet<ComponentName> hashSet = new HashSet();
            for (ResolveInfo resolveInfo : listQueryIntentServices) {
                if (setIsEnabledMessageCompanion.contains(resolveInfo.serviceInfo.packageName)) {
                    ComponentName componentName = new ComponentName(resolveInfo.serviceInfo.packageName, resolveInfo.serviceInfo.name);
                    if (resolveInfo.serviceInfo.permission == null) {
                        hashSet.add(componentName);
                    }
                }
            }
            for (ComponentName componentName2 : hashSet) {
                if (!this.ColorUtils.containsKey(componentName2)) {
                    this.ColorUtils.put(componentName2, new ListenerRecord(componentName2));
                }
            }
            Iterator<Map.Entry<ComponentName, ListenerRecord>> it = this.ColorUtils.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<ComponentName, ListenerRecord> next = it.next();
                if (!hashSet.contains(next.getKey())) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        next.getKey();
                    }
                    IsEnabledMessage(next.getValue());
                    it.remove();
                }
            }
        }

        private boolean IsEnabledMessageCompanion(ListenerRecord listenerRecord) {
            if (listenerRecord.ColorUtils) {
                return true;
            }
            listenerRecord.ColorUtils = this.FlutterError.bindService(new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(listenerRecord.ColorUtilsCompanion), this, 33);
            if (listenerRecord.ColorUtils) {
                listenerRecord.IsEnabledMessage = 0;
            } else {
                ComponentName componentName = listenerRecord.ColorUtilsCompanion;
                this.FlutterError.unbindService(this);
            }
            return listenerRecord.ColorUtils;
        }

        private void IsEnabledMessage(ListenerRecord listenerRecord) {
            if (listenerRecord.ColorUtils) {
                this.FlutterError.unbindService(this);
                listenerRecord.ColorUtils = false;
            }
            listenerRecord.FlutterError = null;
        }

        private void ColorUtils(ListenerRecord listenerRecord) {
            if (this.IsEnabledMessage.hasMessages(3, listenerRecord.ColorUtilsCompanion)) {
                return;
            }
            listenerRecord.IsEnabledMessage++;
            if (listenerRecord.IsEnabledMessage > 6) {
                listenerRecord.IsEnabledMessageCompanion.size();
                ComponentName componentName = listenerRecord.ColorUtilsCompanion;
                int i = listenerRecord.IsEnabledMessage;
                listenerRecord.IsEnabledMessageCompanion.clear();
                return;
            }
            this.IsEnabledMessage.sendMessageDelayed(this.IsEnabledMessage.obtainMessage(3, listenerRecord.ColorUtilsCompanion), (1 << (listenerRecord.IsEnabledMessage - 1)) * 1000);
        }

        private void ColorUtilsCompanion(ListenerRecord listenerRecord) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                ComponentName componentName = listenerRecord.ColorUtilsCompanion;
                listenerRecord.IsEnabledMessageCompanion.size();
            }
            if (listenerRecord.IsEnabledMessageCompanion.isEmpty()) {
                return;
            }
            if (!IsEnabledMessageCompanion(listenerRecord) || listenerRecord.FlutterError == null) {
                ColorUtils(listenerRecord);
                return;
            }
            while (true) {
                Task taskPeek = listenerRecord.IsEnabledMessageCompanion.peek();
                if (taskPeek == null) {
                    break;
                }
                try {
                    taskPeek.ColorUtils(listenerRecord.FlutterError);
                    listenerRecord.IsEnabledMessageCompanion.remove();
                } catch (DeadObjectException unused) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        ComponentName componentName2 = listenerRecord.ColorUtilsCompanion;
                    }
                } catch (RemoteException unused2) {
                    ComponentName componentName3 = listenerRecord.ColorUtilsCompanion;
                }
            }
            if (listenerRecord.IsEnabledMessageCompanion.isEmpty()) {
                return;
            }
            ColorUtils(listenerRecord);
        }

        static class ListenerRecord {
            final ComponentName ColorUtilsCompanion;
            INotificationSideChannel FlutterError;
            boolean ColorUtils = false;
            ArrayDeque<Task> IsEnabledMessageCompanion = new ArrayDeque<>();
            int IsEnabledMessage = 0;

            ListenerRecord(ComponentName componentName) {
                this.ColorUtilsCompanion = componentName;
            }
        }
    }

    static class ServiceConnectedEvent {
        final IBinder ColorUtilsCompanion;
        final ComponentName IsEnabledMessage;

        ServiceConnectedEvent(ComponentName componentName, IBinder iBinder) {
            this.IsEnabledMessage = componentName;
            this.ColorUtilsCompanion = iBinder;
        }
    }

    static class NotifyTask implements Task {
        final Notification ColorUtils;
        final String ColorUtilsCompanion;
        final int FlutterError;
        final String IsEnabledMessageCompanion;

        NotifyTask(String str, int i, String str2, Notification notification) {
            this.IsEnabledMessageCompanion = str;
            this.FlutterError = i;
            this.ColorUtilsCompanion = str2;
            this.ColorUtils = notification;
        }

        @Override // androidx.core.app.NotificationManagerCompat.Task
        public void ColorUtils(INotificationSideChannel iNotificationSideChannel) throws RemoteException {
            iNotificationSideChannel.ColorUtils(this.IsEnabledMessageCompanion, this.FlutterError, this.ColorUtilsCompanion, this.ColorUtils);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("NotifyTask[packageName:");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append(", id:");
            sb.append(this.FlutterError);
            sb.append(", tag:");
            sb.append(this.ColorUtilsCompanion);
            sb.append("]");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class CancelTask implements Task {
        final String ColorUtils;
        final boolean ColorUtilsCompanion;
        final String IsEnabledMessage;
        final int IsEnabledMessageCompanion;

        @Override // androidx.core.app.NotificationManagerCompat.Task
        public void ColorUtils(INotificationSideChannel iNotificationSideChannel) throws RemoteException {
            if (this.ColorUtilsCompanion) {
                iNotificationSideChannel.ColorUtilsCompanion(this.IsEnabledMessage);
            } else {
                iNotificationSideChannel.ColorUtils(this.IsEnabledMessage, this.IsEnabledMessageCompanion, this.ColorUtils);
            }
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("CancelTask[packageName:");
            sb.append(this.IsEnabledMessage);
            sb.append(", id:");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append(", tag:");
            sb.append(this.ColorUtils);
            sb.append(", all:");
            sb.append(this.ColorUtilsCompanion);
            sb.append("]");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Api23Impl {
        private Api23Impl() {
        }
    }

    static class Api24Impl {
        private Api24Impl() {
        }

        static boolean ColorUtils(NotificationManager notificationManager) {
            return notificationManager.areNotificationsEnabled();
        }
    }

    static class Api26Impl {
        private Api26Impl() {
        }

        static void if_(NotificationManager notificationManager, NotificationChannel notificationChannel) {
            notificationManager.createNotificationChannel(notificationChannel);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Api28Impl {
        private Api28Impl() {
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Api30Impl {
        private Api30Impl() {
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Api34Impl {
        private Api34Impl() {
        }
    }
}
