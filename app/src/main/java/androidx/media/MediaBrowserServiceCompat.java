package androidx.media;

import android.app.Service;
import android.content.Context;
import android.media.browse.MediaBrowser;
import android.media.session.MediaSession;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.service.media.MediaBrowserService;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.session.IMediaSession;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import androidx.collection.ArrayMap;
import androidx.core.app.BundleCompat;
import androidx.core.util.Pair;
import androidx.media.MediaSessionManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class MediaBrowserServiceCompat extends Service {
    static final boolean IsEnabledMessage = Log.isLoggable("MBServiceCompat", 3);
    ConnectionRecord IsEnabledMessageCompanion;
    MediaSessionCompat.Token ToggleMessage;
    private final ServiceBinderImpl Messages_gKt = new ServiceBinderImpl();
    final ConnectionRecord ColorUtilsCompanion = new ConnectionRecord("android.media.session.MediaController", -1, -1, null, null);
    final ArrayList<ConnectionRecord> ToggleMessageCompanion = new ArrayList<>();
    final ArrayMap<IBinder, ConnectionRecord> FlutterError = new ArrayMap<>();
    final ServiceHandler ColorUtils = new ServiceHandler(this);

    interface MediaBrowserServiceImpl {
    }

    class MediaBrowserServiceImplApi28 extends MediaBrowserServiceImplApi26 {
    }

    interface ServiceCallbacks {
        IBinder ColorUtils();

        void FlutterError(String str, MediaSessionCompat.Token token, Bundle bundle) throws RemoteException;

        void IsEnabledMessage() throws RemoteException;

        void IsEnabledMessage(String str, List<MediaBrowserCompat.MediaItem> list, Bundle bundle, Bundle bundle2) throws RemoteException;
    }

    public abstract BrowserRoot ColorUtils(String str, int i, Bundle bundle);

    public void FlutterError(String str, Bundle bundle) {
    }

    public void IsEnabledMessageCompanion(String str) {
    }

    public abstract void IsEnabledMessageCompanion(String str, Result<List<MediaBrowserCompat.MediaItem>> result);

    class MediaBrowserServiceImplBase implements MediaBrowserServiceImpl {
        final /* synthetic */ MediaBrowserServiceCompat IsEnabledMessage;

        /* JADX INFO: renamed from: androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase$1, reason: invalid class name */
        class AnonymousClass1 implements Runnable {
            final /* synthetic */ MediaSessionCompat.Token ColorUtilsCompanion;
            final /* synthetic */ MediaBrowserServiceImplBase IsEnabledMessage;

            @Override // java.lang.Runnable
            public void run() {
                Iterator<ConnectionRecord> it = this.IsEnabledMessage.IsEnabledMessage.FlutterError.values().iterator();
                while (it.hasNext()) {
                    ConnectionRecord next = it.next();
                    try {
                        next.FlutterError.FlutterError(next.IsEnabledMessage.ColorUtils(), this.ColorUtilsCompanion, next.IsEnabledMessage.ColorUtilsCompanion());
                    } catch (RemoteException unused) {
                        String str = next.ColorUtilsCompanion;
                        it.remove();
                    }
                }
            }
        }

        /* JADX INFO: renamed from: androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase$2, reason: invalid class name */
        class AnonymousClass2 implements Runnable {
            final /* synthetic */ String FlutterError;
            final /* synthetic */ Bundle IsEnabledMessage;
            final /* synthetic */ MediaBrowserServiceImplBase IsEnabledMessageCompanion;

            @Override // java.lang.Runnable
            public void run() {
                Iterator<IBinder> it = this.IsEnabledMessageCompanion.IsEnabledMessage.FlutterError.keySet().iterator();
                while (it.hasNext()) {
                    this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion.IsEnabledMessage.FlutterError.get(it.next()), this.FlutterError, this.IsEnabledMessage);
                }
            }
        }

        /* JADX INFO: renamed from: androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase$3, reason: invalid class name */
        class AnonymousClass3 implements Runnable {
            final /* synthetic */ String ColorUtils;
            final /* synthetic */ Bundle ColorUtilsCompanion;
            final /* synthetic */ MediaBrowserServiceImplBase FlutterError;
            final /* synthetic */ MediaSessionManager.RemoteUserInfo IsEnabledMessage;

            @Override // java.lang.Runnable
            public void run() {
                for (int i = 0; i < this.FlutterError.IsEnabledMessage.FlutterError.getSize(); i++) {
                    ConnectionRecord connectionRecordValueAt = this.FlutterError.IsEnabledMessage.FlutterError.valueAt(i);
                    if (connectionRecordValueAt.ColorUtils.equals(this.IsEnabledMessage)) {
                        this.FlutterError.IsEnabledMessageCompanion(connectionRecordValueAt, this.ColorUtils, this.ColorUtilsCompanion);
                        return;
                    }
                }
            }
        }

        void IsEnabledMessageCompanion(ConnectionRecord connectionRecord, String str, Bundle bundle) {
            List<Pair<IBinder, Bundle>> list = connectionRecord.Messages_gKt.get(str);
            if (list != null) {
                for (Pair<IBinder, Bundle> pair : list) {
                    if (MediaBrowserCompatUtils.ColorUtilsCompanion(bundle, pair.ColorUtilsCompanion)) {
                        this.IsEnabledMessage.ColorUtilsCompanion(str, connectionRecord, pair.ColorUtilsCompanion, bundle);
                    }
                }
            }
        }
    }

    class MediaBrowserServiceImplApi21 implements MediaBrowserServiceImpl {
        MediaBrowserService ColorUtils;
        final List<Bundle> ColorUtilsCompanion;
        final /* synthetic */ MediaBrowserServiceCompat FlutterError;
        Messenger IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$1, reason: invalid class name */
        class AnonymousClass1 implements Runnable {
            final /* synthetic */ MediaSessionCompat.Token ColorUtils;
            final /* synthetic */ MediaBrowserServiceImplApi21 ColorUtilsCompanion;

            @Override // java.lang.Runnable
            public void run() {
                this.ColorUtilsCompanion.IsEnabledMessageCompanion(this.ColorUtils);
            }
        }

        void IsEnabledMessageCompanion(MediaSessionCompat.Token token) {
            if (!this.ColorUtilsCompanion.isEmpty()) {
                IMediaSession iMediaSessionColorUtils = token.ColorUtils();
                if (iMediaSessionColorUtils != null) {
                    Iterator<Bundle> it = this.ColorUtilsCompanion.iterator();
                    while (it.hasNext()) {
                        BundleCompat.IsEnabledMessageCompanion(it.next(), "extra_session_binder", iMediaSessionColorUtils.asBinder());
                    }
                }
                this.ColorUtilsCompanion.clear();
            }
            this.ColorUtils.setSessionToken((MediaSession.Token) token.IsEnabledMessageCompanion());
        }

        public BrowserRoot ColorUtilsCompanion(String str, int i, Bundle bundle) {
            Bundle bundleColorUtilsCompanion;
            int i2 = -1;
            if (bundle == null || bundle.getInt("extra_client_version", 0) == 0) {
                bundleColorUtilsCompanion = null;
            } else {
                bundle.remove("extra_client_version");
                this.IsEnabledMessageCompanion = new Messenger(this.FlutterError.ColorUtils);
                bundleColorUtilsCompanion = new Bundle();
                bundleColorUtilsCompanion.putInt("extra_service_version", 2);
                BundleCompat.IsEnabledMessageCompanion(bundleColorUtilsCompanion, "extra_messenger", this.IsEnabledMessageCompanion.getBinder());
                if (this.FlutterError.ToggleMessage != null) {
                    IMediaSession iMediaSessionColorUtils = this.FlutterError.ToggleMessage.ColorUtils();
                    BundleCompat.IsEnabledMessageCompanion(bundleColorUtilsCompanion, "extra_session_binder", iMediaSessionColorUtils == null ? null : iMediaSessionColorUtils.asBinder());
                } else {
                    this.ColorUtilsCompanion.add(bundleColorUtilsCompanion);
                }
                i2 = bundle.getInt("extra_calling_pid", -1);
                bundle.remove("extra_calling_pid");
            }
            ConnectionRecord connectionRecord = this.FlutterError.new ConnectionRecord(str, i2, i, bundle, null);
            this.FlutterError.IsEnabledMessageCompanion = connectionRecord;
            BrowserRoot browserRootColorUtils = this.FlutterError.ColorUtils(str, i, bundle);
            this.FlutterError.IsEnabledMessageCompanion = null;
            if (browserRootColorUtils == null) {
                return null;
            }
            if (this.IsEnabledMessageCompanion != null) {
                this.FlutterError.ToggleMessageCompanion.add(connectionRecord);
            }
            if (bundleColorUtilsCompanion == null) {
                bundleColorUtilsCompanion = browserRootColorUtils.ColorUtilsCompanion();
            } else if (browserRootColorUtils.ColorUtilsCompanion() != null) {
                bundleColorUtilsCompanion.putAll(browserRootColorUtils.ColorUtilsCompanion());
            }
            return new BrowserRoot(browserRootColorUtils.ColorUtils(), bundleColorUtilsCompanion);
        }

        public void FlutterError(String str, final ResultWrapper<List<Parcel>> resultWrapper) {
            Result<List<MediaBrowserCompat.MediaItem>> result = new Result<List<MediaBrowserCompat.MediaItem>>(str) { // from class: androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi21.2
                /* JADX INFO: Access modifiers changed from: package-private */
                @Override // androidx.media.MediaBrowserServiceCompat.Result
                /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
                public void IsEnabledMessageCompanion(List<MediaBrowserCompat.MediaItem> list) {
                    List listEmptyList;
                    if (list == null) {
                        listEmptyList = Build.VERSION.SDK_INT >= 24 ? null : Collections.emptyList();
                    } else {
                        ArrayList arrayList = new ArrayList(list.size());
                        for (MediaBrowserCompat.MediaItem mediaItem : list) {
                            Parcel parcelObtain = Parcel.obtain();
                            mediaItem.writeToParcel(parcelObtain, 0);
                            arrayList.add(parcelObtain);
                        }
                        listEmptyList = arrayList;
                    }
                    resultWrapper.IsEnabledMessage(listEmptyList);
                }
            };
            MediaBrowserServiceCompat mediaBrowserServiceCompat = this.FlutterError;
            mediaBrowserServiceCompat.IsEnabledMessageCompanion = mediaBrowserServiceCompat.ColorUtilsCompanion;
            this.FlutterError.IsEnabledMessageCompanion(str, result);
            this.FlutterError.IsEnabledMessageCompanion = null;
        }

        /* JADX INFO: renamed from: androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$3, reason: invalid class name */
        class AnonymousClass3 implements Runnable {
            final /* synthetic */ MediaBrowserServiceImplApi21 FlutterError;
            final /* synthetic */ Bundle IsEnabledMessage;
            final /* synthetic */ String IsEnabledMessageCompanion;

            @Override // java.lang.Runnable
            public void run() {
                Iterator<IBinder> it = this.FlutterError.FlutterError.FlutterError.keySet().iterator();
                while (it.hasNext()) {
                    this.FlutterError.FlutterError(this.FlutterError.FlutterError.FlutterError.get(it.next()), this.IsEnabledMessageCompanion, this.IsEnabledMessage);
                }
            }
        }

        /* JADX INFO: renamed from: androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$4, reason: invalid class name */
        class AnonymousClass4 implements Runnable {
            final /* synthetic */ MediaBrowserServiceImplApi21 ColorUtils;
            final /* synthetic */ Bundle ColorUtilsCompanion;
            final /* synthetic */ String FlutterError;
            final /* synthetic */ MediaSessionManager.RemoteUserInfo IsEnabledMessage;

            @Override // java.lang.Runnable
            public void run() {
                for (int i = 0; i < this.ColorUtils.FlutterError.FlutterError.getSize(); i++) {
                    ConnectionRecord connectionRecordValueAt = this.ColorUtils.FlutterError.FlutterError.valueAt(i);
                    if (connectionRecordValueAt.ColorUtils.equals(this.IsEnabledMessage)) {
                        this.ColorUtils.FlutterError(connectionRecordValueAt, this.FlutterError, this.ColorUtilsCompanion);
                    }
                }
            }
        }

        void FlutterError(ConnectionRecord connectionRecord, String str, Bundle bundle) {
            List<Pair<IBinder, Bundle>> list = connectionRecord.Messages_gKt.get(str);
            if (list != null) {
                for (Pair<IBinder, Bundle> pair : list) {
                    if (MediaBrowserCompatUtils.ColorUtilsCompanion(bundle, pair.ColorUtilsCompanion)) {
                        this.FlutterError.ColorUtilsCompanion(str, connectionRecord, pair.ColorUtilsCompanion, bundle);
                    }
                }
            }
        }

        class MediaBrowserServiceApi21 extends MediaBrowserService {
            final /* synthetic */ MediaBrowserServiceImplApi21 ColorUtilsCompanion;

            @Override // android.service.media.MediaBrowserService
            public MediaBrowserService.BrowserRoot onGetRoot(String str, int i, Bundle bundle) {
                MediaSessionCompat.IsEnabledMessageCompanion(bundle);
                BrowserRoot browserRootColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion(str, i, bundle == null ? null : new Bundle(bundle));
                if (browserRootColorUtilsCompanion == null) {
                    return null;
                }
                return new MediaBrowserService.BrowserRoot(browserRootColorUtilsCompanion.IsEnabledMessageCompanion, browserRootColorUtilsCompanion.ColorUtils);
            }

            @Override // android.service.media.MediaBrowserService
            public void onLoadChildren(String str, MediaBrowserService.Result<List<MediaBrowser.MediaItem>> result) {
                this.ColorUtilsCompanion.FlutterError(str, new ResultWrapper<>(result));
            }

            @Override // android.service.media.MediaBrowserService, android.app.Service
            public void onCreate() {
                super.onCreate();
            }

            @Override // android.app.Service, android.content.ContextWrapper
            public void attachBaseContext(Context context) {
                super.attachBaseContext(context);
            }
        }
    }

    class MediaBrowserServiceImplApi23 extends MediaBrowserServiceImplApi21 {
        final /* synthetic */ MediaBrowserServiceCompat IsEnabledMessage;

        public void ColorUtilsCompanion(String str, final ResultWrapper<Parcel> resultWrapper) {
            Result<MediaBrowserCompat.MediaItem> result = new Result<MediaBrowserCompat.MediaItem>(str) { // from class: androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi23.1
                /* JADX INFO: Access modifiers changed from: package-private */
                @Override // androidx.media.MediaBrowserServiceCompat.Result
                /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
                public void IsEnabledMessageCompanion(MediaBrowserCompat.MediaItem mediaItem) {
                    if (mediaItem == null) {
                        resultWrapper.IsEnabledMessage((Object) null);
                        return;
                    }
                    Parcel parcelObtain = Parcel.obtain();
                    mediaItem.writeToParcel(parcelObtain, 0);
                    resultWrapper.IsEnabledMessage(parcelObtain);
                }
            };
            MediaBrowserServiceCompat mediaBrowserServiceCompat = this.IsEnabledMessage;
            mediaBrowserServiceCompat.IsEnabledMessageCompanion = mediaBrowserServiceCompat.ColorUtilsCompanion;
            this.IsEnabledMessage.FlutterError(str, result);
            this.IsEnabledMessage.IsEnabledMessageCompanion = null;
        }

        class MediaBrowserServiceApi23 extends MediaBrowserServiceImplApi21.MediaBrowserServiceApi21 {
            final /* synthetic */ MediaBrowserServiceImplApi23 IsEnabledMessage;

            @Override // android.service.media.MediaBrowserService
            public void onLoadItem(String str, MediaBrowserService.Result<MediaBrowser.MediaItem> result) {
                this.IsEnabledMessage.ColorUtilsCompanion(str, new ResultWrapper<>(result));
            }

            @Override // androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi21.MediaBrowserServiceApi21, android.service.media.MediaBrowserService, android.app.Service
            public void onCreate() {
                super.onCreate();
            }

            @Override // androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi21.MediaBrowserServiceApi21, android.app.Service, android.content.ContextWrapper
            public void attachBaseContext(Context context) {
                super.attachBaseContext(context);
            }
        }
    }

    class MediaBrowserServiceImplApi26 extends MediaBrowserServiceImplApi23 {
        final /* synthetic */ MediaBrowserServiceCompat ToggleMessage;

        public void ColorUtilsCompanion(String str, final ResultWrapper<List<Parcel>> resultWrapper, final Bundle bundle) {
            Result<List<MediaBrowserCompat.MediaItem>> result = new Result<List<MediaBrowserCompat.MediaItem>>(str) { // from class: androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi26.1
                /* JADX INFO: Access modifiers changed from: package-private */
                @Override // androidx.media.MediaBrowserServiceCompat.Result
                /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
                public void IsEnabledMessageCompanion(List<MediaBrowserCompat.MediaItem> list) {
                    if (list == null) {
                        resultWrapper.IsEnabledMessage((Object) null);
                        return;
                    }
                    if ((ColorUtils() & 1) != 0) {
                        list = MediaBrowserServiceImplApi26.this.ToggleMessage.IsEnabledMessageCompanion(list, bundle);
                    }
                    ArrayList arrayList = new ArrayList(list.size());
                    for (MediaBrowserCompat.MediaItem mediaItem : list) {
                        Parcel parcelObtain = Parcel.obtain();
                        mediaItem.writeToParcel(parcelObtain, 0);
                        arrayList.add(parcelObtain);
                    }
                    resultWrapper.IsEnabledMessage(arrayList);
                }
            };
            MediaBrowserServiceCompat mediaBrowserServiceCompat = this.ToggleMessage;
            mediaBrowserServiceCompat.IsEnabledMessageCompanion = mediaBrowserServiceCompat.ColorUtilsCompanion;
            this.ToggleMessage.IsEnabledMessage(str, result, bundle);
            this.ToggleMessage.IsEnabledMessageCompanion = null;
        }

        class MediaBrowserServiceApi26 extends MediaBrowserServiceImplApi23.MediaBrowserServiceApi23 {
            final /* synthetic */ MediaBrowserServiceImplApi26 ColorUtils;

            @Override // android.service.media.MediaBrowserService
            public void onLoadChildren(String str, MediaBrowserService.Result<List<MediaBrowser.MediaItem>> result, Bundle bundle) {
                MediaSessionCompat.IsEnabledMessageCompanion(bundle);
                this.ColorUtils.ToggleMessage.IsEnabledMessageCompanion = this.ColorUtils.ToggleMessage.ColorUtilsCompanion;
                this.ColorUtils.ColorUtilsCompanion(str, new ResultWrapper<>(result), bundle);
                this.ColorUtils.ToggleMessage.IsEnabledMessageCompanion = null;
            }

            @Override // androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi23.MediaBrowserServiceApi23, androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi21.MediaBrowserServiceApi21, android.service.media.MediaBrowserService, android.app.Service
            public void onCreate() {
                super.onCreate();
            }

            @Override // androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi23.MediaBrowserServiceApi23, androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi21.MediaBrowserServiceApi21, android.app.Service, android.content.ContextWrapper
            public void attachBaseContext(Context context) {
                super.attachBaseContext(context);
            }
        }
    }

    static final class ServiceHandler extends Handler {
        private MediaBrowserServiceCompat ColorUtilsCompanion;

        ServiceHandler(MediaBrowserServiceCompat mediaBrowserServiceCompat) {
            this.ColorUtilsCompanion = mediaBrowserServiceCompat;
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            MediaBrowserServiceCompat mediaBrowserServiceCompat = this.ColorUtilsCompanion;
            if (mediaBrowserServiceCompat != null) {
                mediaBrowserServiceCompat.ColorUtilsCompanion(message);
            } else {
                removeCallbacksAndMessages(null);
            }
        }

        @Override // android.os.Handler
        public final boolean sendMessageAtTime(Message message, long j) {
            Bundle data = message.getData();
            data.setClassLoader(MediaBrowserCompat.class.getClassLoader());
            data.putInt("data_calling_uid", Binder.getCallingUid());
            int callingPid = Binder.getCallingPid();
            if (callingPid > 0) {
                data.putInt("data_calling_pid", callingPid);
            } else if (!data.containsKey("data_calling_pid")) {
                data.putInt("data_calling_pid", -1);
            }
            return super.sendMessageAtTime(message, j);
        }

        public final void IsEnabledMessageCompanion(Runnable runnable) {
            if (Thread.currentThread() == getLooper().getThread()) {
                runnable.run();
            } else {
                post(runnable);
            }
        }
    }

    class ConnectionRecord implements IBinder.DeathRecipient {
        public final MediaSessionManager.RemoteUserInfo ColorUtils;
        public final String ColorUtilsCompanion;
        public final ServiceCallbacks FlutterError;
        public BrowserRoot IsEnabledMessage;
        public final int IsEnabledMessageCompanion;
        public final HashMap<String, List<Pair<IBinder, Bundle>>> Messages_gKt = new HashMap<>();
        public final int ToggleMessage;
        public final Bundle WakelockPlusApiCompanion;

        ConnectionRecord(String str, int i, int i2, Bundle bundle, ServiceCallbacks serviceCallbacks) {
            this.ColorUtilsCompanion = str;
            this.IsEnabledMessageCompanion = i;
            this.ToggleMessage = i2;
            this.ColorUtils = new MediaSessionManager.RemoteUserInfo(str, i, i2);
            this.WakelockPlusApiCompanion = bundle;
            this.FlutterError = serviceCallbacks;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            MediaBrowserServiceCompat.this.ColorUtils.post(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.ConnectionRecord.1
                @Override // java.lang.Runnable
                public void run() {
                    MediaBrowserServiceCompat.this.FlutterError.remove(ConnectionRecord.this.FlutterError.ColorUtils());
                }
            });
        }
    }

    public static class Result<T> {
        private boolean ColorUtils;
        private boolean ColorUtilsCompanion;
        private final Object FlutterError;
        private boolean IsEnabledMessage;
        private int IsEnabledMessageCompanion;

        void IsEnabledMessageCompanion(T t) {
        }

        Result(Object obj) {
            this.FlutterError = obj;
        }

        public void IsEnabledMessage(T t) {
            if (this.IsEnabledMessage || this.ColorUtilsCompanion) {
                StringBuilder sb = new StringBuilder("sendResult() called when either sendResult() or sendError() had already been called for: ");
                sb.append(this.FlutterError);
                throw new IllegalStateException(sb.toString());
            }
            this.IsEnabledMessage = true;
            IsEnabledMessageCompanion(t);
        }

        public void ColorUtils(Bundle bundle) {
            if (this.IsEnabledMessage || this.ColorUtilsCompanion) {
                StringBuilder sb = new StringBuilder("sendError() called when either sendResult() or sendError() had already been called for: ");
                sb.append(this.FlutterError);
                throw new IllegalStateException(sb.toString());
            }
            this.ColorUtilsCompanion = true;
            IsEnabledMessageCompanion(bundle);
        }

        void IsEnabledMessageCompanion(Bundle bundle) {
            StringBuilder sb = new StringBuilder("It is not supported to send an error for ");
            sb.append(this.FlutterError);
            throw new UnsupportedOperationException(sb.toString());
        }

        void ColorUtilsCompanion(int i) {
            this.IsEnabledMessageCompanion = i;
        }

        boolean FlutterError() {
            return this.ColorUtils || this.IsEnabledMessage || this.ColorUtilsCompanion;
        }

        int ColorUtils() {
            return this.IsEnabledMessageCompanion;
        }
    }

    class ServiceBinderImpl {
        ServiceBinderImpl() {
        }

        public void IsEnabledMessage(final String str, final int i, final int i2, final Bundle bundle, final ServiceCallbacks serviceCallbacks) {
            if (!MediaBrowserServiceCompat.this.IsEnabledMessageCompanion(str, i2)) {
                StringBuilder sb = new StringBuilder("Package/uid mismatch: uid=");
                sb.append(i2);
                sb.append(" package=");
                sb.append(str);
                throw new IllegalArgumentException(sb.toString());
            }
            MediaBrowserServiceCompat.this.ColorUtils.IsEnabledMessageCompanion(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.1
                @Override // java.lang.Runnable
                public void run() {
                    IBinder iBinderColorUtils = serviceCallbacks.ColorUtils();
                    MediaBrowserServiceCompat.this.FlutterError.remove(iBinderColorUtils);
                    ConnectionRecord connectionRecord = MediaBrowserServiceCompat.this.new ConnectionRecord(str, i, i2, bundle, serviceCallbacks);
                    MediaBrowserServiceCompat.this.IsEnabledMessageCompanion = connectionRecord;
                    connectionRecord.IsEnabledMessage = MediaBrowserServiceCompat.this.ColorUtils(str, i2, bundle);
                    MediaBrowserServiceCompat.this.IsEnabledMessageCompanion = null;
                    if (connectionRecord.IsEnabledMessage == null) {
                        try {
                            serviceCallbacks.IsEnabledMessage();
                            return;
                        } catch (RemoteException unused) {
                            return;
                        }
                    }
                    try {
                        MediaBrowserServiceCompat.this.FlutterError.put(iBinderColorUtils, connectionRecord);
                        iBinderColorUtils.linkToDeath(connectionRecord, 0);
                        if (MediaBrowserServiceCompat.this.ToggleMessage != null) {
                            serviceCallbacks.FlutterError(connectionRecord.IsEnabledMessage.ColorUtils(), MediaBrowserServiceCompat.this.ToggleMessage, connectionRecord.IsEnabledMessage.ColorUtilsCompanion());
                        }
                    } catch (RemoteException unused2) {
                        MediaBrowserServiceCompat.this.FlutterError.remove(iBinderColorUtils);
                    }
                }
            });
        }

        public void FlutterError(final ServiceCallbacks serviceCallbacks) {
            MediaBrowserServiceCompat.this.ColorUtils.IsEnabledMessageCompanion(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.2
                @Override // java.lang.Runnable
                public void run() {
                    ConnectionRecord connectionRecordRemove = MediaBrowserServiceCompat.this.FlutterError.remove(serviceCallbacks.ColorUtils());
                    if (connectionRecordRemove != null) {
                        connectionRecordRemove.FlutterError.ColorUtils().unlinkToDeath(connectionRecordRemove, 0);
                    }
                }
            });
        }

        public void ColorUtils(final String str, final IBinder iBinder, final Bundle bundle, final ServiceCallbacks serviceCallbacks) {
            MediaBrowserServiceCompat.this.ColorUtils.IsEnabledMessageCompanion(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.3
                @Override // java.lang.Runnable
                public void run() {
                    ConnectionRecord connectionRecord = MediaBrowserServiceCompat.this.FlutterError.get(serviceCallbacks.ColorUtils());
                    if (connectionRecord == null) {
                        return;
                    }
                    MediaBrowserServiceCompat.this.ColorUtils(str, connectionRecord, iBinder, bundle);
                }
            });
        }

        public void IsEnabledMessageCompanion(final String str, final IBinder iBinder, final ServiceCallbacks serviceCallbacks) {
            MediaBrowserServiceCompat.this.ColorUtils.IsEnabledMessageCompanion(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.4
                @Override // java.lang.Runnable
                public void run() {
                    ConnectionRecord connectionRecord = MediaBrowserServiceCompat.this.FlutterError.get(serviceCallbacks.ColorUtils());
                    if (connectionRecord == null) {
                        return;
                    }
                    MediaBrowserServiceCompat.this.IsEnabledMessage(str, connectionRecord, iBinder);
                }
            });
        }

        public void FlutterError(final String str, final ResultReceiver resultReceiver, final ServiceCallbacks serviceCallbacks) {
            if (TextUtils.isEmpty(str) || resultReceiver == null) {
                return;
            }
            MediaBrowserServiceCompat.this.ColorUtils.IsEnabledMessageCompanion(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.5
                @Override // java.lang.Runnable
                public void run() {
                    ConnectionRecord connectionRecord = MediaBrowserServiceCompat.this.FlutterError.get(serviceCallbacks.ColorUtils());
                    if (connectionRecord == null) {
                        return;
                    }
                    MediaBrowserServiceCompat.this.IsEnabledMessageCompanion(str, connectionRecord, resultReceiver);
                }
            });
        }

        public void IsEnabledMessage(final ServiceCallbacks serviceCallbacks, final String str, final int i, final int i2, final Bundle bundle) {
            MediaBrowserServiceCompat.this.ColorUtils.IsEnabledMessageCompanion(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.6
                @Override // java.lang.Runnable
                public void run() {
                    ConnectionRecord connectionRecord;
                    IBinder iBinderColorUtils = serviceCallbacks.ColorUtils();
                    MediaBrowserServiceCompat.this.FlutterError.remove(iBinderColorUtils);
                    Iterator<ConnectionRecord> it = MediaBrowserServiceCompat.this.ToggleMessageCompanion.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        ConnectionRecord next = it.next();
                        if (next.ToggleMessage == i2) {
                            connectionRecord = (TextUtils.isEmpty(str) || i <= 0) ? MediaBrowserServiceCompat.this.new ConnectionRecord(next.ColorUtilsCompanion, next.IsEnabledMessageCompanion, next.ToggleMessage, bundle, serviceCallbacks) : null;
                            it.remove();
                        }
                    }
                    if (connectionRecord == null) {
                        connectionRecord = MediaBrowserServiceCompat.this.new ConnectionRecord(str, i, i2, bundle, serviceCallbacks);
                    }
                    MediaBrowserServiceCompat.this.FlutterError.put(iBinderColorUtils, connectionRecord);
                    try {
                        iBinderColorUtils.linkToDeath(connectionRecord, 0);
                    } catch (RemoteException unused) {
                    }
                }
            });
        }

        public void ColorUtils(final ServiceCallbacks serviceCallbacks) {
            MediaBrowserServiceCompat.this.ColorUtils.IsEnabledMessageCompanion(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.7
                @Override // java.lang.Runnable
                public void run() {
                    IBinder iBinderColorUtils = serviceCallbacks.ColorUtils();
                    ConnectionRecord connectionRecordRemove = MediaBrowserServiceCompat.this.FlutterError.remove(iBinderColorUtils);
                    if (connectionRecordRemove != null) {
                        iBinderColorUtils.unlinkToDeath(connectionRecordRemove, 0);
                    }
                }
            });
        }

        public void IsEnabledMessageCompanion(final String str, final Bundle bundle, final ResultReceiver resultReceiver, final ServiceCallbacks serviceCallbacks) {
            if (TextUtils.isEmpty(str) || resultReceiver == null) {
                return;
            }
            MediaBrowserServiceCompat.this.ColorUtils.IsEnabledMessageCompanion(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.8
                @Override // java.lang.Runnable
                public void run() {
                    ConnectionRecord connectionRecord = MediaBrowserServiceCompat.this.FlutterError.get(serviceCallbacks.ColorUtils());
                    if (connectionRecord == null) {
                        return;
                    }
                    MediaBrowserServiceCompat.this.IsEnabledMessageCompanion(str, bundle, connectionRecord, resultReceiver);
                }
            });
        }

        public void IsEnabledMessage(final String str, final Bundle bundle, final ResultReceiver resultReceiver, final ServiceCallbacks serviceCallbacks) {
            if (TextUtils.isEmpty(str) || resultReceiver == null) {
                return;
            }
            MediaBrowserServiceCompat.this.ColorUtils.IsEnabledMessageCompanion(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.9
                @Override // java.lang.Runnable
                public void run() {
                    ConnectionRecord connectionRecord = MediaBrowserServiceCompat.this.FlutterError.get(serviceCallbacks.ColorUtils());
                    if (connectionRecord == null) {
                        return;
                    }
                    MediaBrowserServiceCompat.this.ColorUtilsCompanion(str, bundle, connectionRecord, resultReceiver);
                }
            });
        }
    }

    static class ServiceCallbacksCompat implements ServiceCallbacks {
        final Messenger FlutterError;

        ServiceCallbacksCompat(Messenger messenger) {
            this.FlutterError = messenger;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.ServiceCallbacks
        public IBinder ColorUtils() {
            return this.FlutterError.getBinder();
        }

        @Override // androidx.media.MediaBrowserServiceCompat.ServiceCallbacks
        public void FlutterError(String str, MediaSessionCompat.Token token, Bundle bundle) throws RemoteException {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putInt("extra_service_version", 2);
            Bundle bundle2 = new Bundle();
            bundle2.putString("data_media_item_id", str);
            bundle2.putParcelable("data_media_session_token", token);
            bundle2.putBundle("data_root_hints", bundle);
            ColorUtilsCompanion(1, bundle2);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.ServiceCallbacks
        public void IsEnabledMessage() throws RemoteException {
            ColorUtilsCompanion(2, null);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.ServiceCallbacks
        public void IsEnabledMessage(String str, List<MediaBrowserCompat.MediaItem> list, Bundle bundle, Bundle bundle2) throws RemoteException {
            Bundle bundle3 = new Bundle();
            bundle3.putString("data_media_item_id", str);
            bundle3.putBundle("data_options", bundle);
            bundle3.putBundle("data_notify_children_changed_options", bundle2);
            if (list != null) {
                bundle3.putParcelableArrayList("data_media_item_list", list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
            }
            ColorUtilsCompanion(3, bundle3);
        }

        private void ColorUtilsCompanion(int i, Bundle bundle) throws RemoteException {
            Message messageObtain = Message.obtain();
            messageObtain.what = i;
            messageObtain.arg1 = 2;
            messageObtain.setData(bundle);
            this.FlutterError.send(messageObtain);
        }
    }

    static class ResultWrapper<T> {
        MediaBrowserService.Result ColorUtils;

        ResultWrapper(MediaBrowserService.Result result) {
            this.ColorUtils = result;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void IsEnabledMessage(T t) {
            if (t instanceof List) {
                this.ColorUtils.sendResult(IsEnabledMessage((List<Parcel>) t));
                return;
            }
            if (t instanceof Parcel) {
                Parcel parcel = (Parcel) t;
                parcel.setDataPosition(0);
                this.ColorUtils.sendResult(MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel));
                parcel.recycle();
                return;
            }
            this.ColorUtils.sendResult(null);
        }

        List<MediaBrowser.MediaItem> IsEnabledMessage(List<Parcel> list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(list.size());
            for (Parcel parcel : list) {
                parcel.setDataPosition(0);
                arrayList.add((MediaBrowser.MediaItem) MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel));
                parcel.recycle();
            }
            return arrayList;
        }
    }

    public void IsEnabledMessage(String str, Result<List<MediaBrowserCompat.MediaItem>> result, Bundle bundle) {
        result.ColorUtilsCompanion(1);
        IsEnabledMessageCompanion(str, result);
    }

    public void FlutterError(String str, Result<MediaBrowserCompat.MediaItem> result) {
        result.ColorUtilsCompanion(2);
        result.IsEnabledMessage(null);
    }

    public void ColorUtils(String str, Bundle bundle, Result<List<MediaBrowserCompat.MediaItem>> result) {
        result.ColorUtilsCompanion(4);
        result.IsEnabledMessage(null);
    }

    public void ColorUtilsCompanion(String str, Bundle bundle, Result<Bundle> result) {
        result.ColorUtils(null);
    }

    void ColorUtilsCompanion(Message message) {
        Bundle data = message.getData();
        switch (message.what) {
            case 1:
                Bundle bundle = data.getBundle("data_root_hints");
                MediaSessionCompat.IsEnabledMessageCompanion(bundle);
                this.Messages_gKt.IsEnabledMessage(data.getString("data_package_name"), data.getInt("data_calling_pid"), data.getInt("data_calling_uid"), bundle, new ServiceCallbacksCompat(message.replyTo));
                break;
            case 2:
                this.Messages_gKt.FlutterError(new ServiceCallbacksCompat(message.replyTo));
                break;
            case 3:
                Bundle bundle2 = data.getBundle("data_options");
                MediaSessionCompat.IsEnabledMessageCompanion(bundle2);
                this.Messages_gKt.ColorUtils(data.getString("data_media_item_id"), BundleCompat.IsEnabledMessage(data, "data_callback_token"), bundle2, new ServiceCallbacksCompat(message.replyTo));
                break;
            case 4:
                this.Messages_gKt.IsEnabledMessageCompanion(data.getString("data_media_item_id"), BundleCompat.IsEnabledMessage(data, "data_callback_token"), new ServiceCallbacksCompat(message.replyTo));
                break;
            case 5:
                this.Messages_gKt.FlutterError(data.getString("data_media_item_id"), (ResultReceiver) data.getParcelable("data_result_receiver"), new ServiceCallbacksCompat(message.replyTo));
                break;
            case 6:
                Bundle bundle3 = data.getBundle("data_root_hints");
                MediaSessionCompat.IsEnabledMessageCompanion(bundle3);
                this.Messages_gKt.IsEnabledMessage(new ServiceCallbacksCompat(message.replyTo), data.getString("data_package_name"), data.getInt("data_calling_pid"), data.getInt("data_calling_uid"), bundle3);
                break;
            case 7:
                this.Messages_gKt.ColorUtils(new ServiceCallbacksCompat(message.replyTo));
                break;
            case 8:
                Bundle bundle4 = data.getBundle("data_search_extras");
                MediaSessionCompat.IsEnabledMessageCompanion(bundle4);
                this.Messages_gKt.IsEnabledMessageCompanion(data.getString("data_search_query"), bundle4, (ResultReceiver) data.getParcelable("data_result_receiver"), new ServiceCallbacksCompat(message.replyTo));
                break;
            case 9:
                Bundle bundle5 = data.getBundle("data_custom_action_extras");
                MediaSessionCompat.IsEnabledMessageCompanion(bundle5);
                this.Messages_gKt.IsEnabledMessage(data.getString("data_custom_action"), bundle5, (ResultReceiver) data.getParcelable("data_result_receiver"), new ServiceCallbacksCompat(message.replyTo));
                break;
            default:
                int i = message.arg1;
                break;
        }
    }

    boolean IsEnabledMessageCompanion(String str, int i) {
        if (str == null) {
            return false;
        }
        for (String str2 : getPackageManager().getPackagesForUid(i)) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    void ColorUtils(String str, ConnectionRecord connectionRecord, IBinder iBinder, Bundle bundle) {
        List<Pair<IBinder, Bundle>> arrayList = connectionRecord.Messages_gKt.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        for (Pair<IBinder, Bundle> pair : arrayList) {
            if (iBinder == pair.FlutterError && MediaBrowserCompatUtils.IsEnabledMessage(bundle, pair.ColorUtilsCompanion)) {
                return;
            }
        }
        arrayList.add(new Pair<>(iBinder, bundle));
        connectionRecord.Messages_gKt.put(str, arrayList);
        ColorUtilsCompanion(str, connectionRecord, bundle, (Bundle) null);
        this.IsEnabledMessageCompanion = connectionRecord;
        FlutterError(str, bundle);
        this.IsEnabledMessageCompanion = null;
    }

    boolean IsEnabledMessage(String str, ConnectionRecord connectionRecord, IBinder iBinder) {
        boolean z = false;
        try {
            if (iBinder == null) {
                return connectionRecord.Messages_gKt.remove(str) != null;
            }
            List<Pair<IBinder, Bundle>> list = connectionRecord.Messages_gKt.get(str);
            if (list != null) {
                Iterator<Pair<IBinder, Bundle>> it = list.iterator();
                while (it.hasNext()) {
                    if (iBinder == it.next().FlutterError) {
                        it.remove();
                        z = true;
                    }
                }
                if (list.size() == 0) {
                    connectionRecord.Messages_gKt.remove(str);
                }
            }
            return z;
        } finally {
            this.IsEnabledMessageCompanion = connectionRecord;
            IsEnabledMessageCompanion(str);
            this.IsEnabledMessageCompanion = null;
        }
    }

    void ColorUtilsCompanion(final String str, final ConnectionRecord connectionRecord, final Bundle bundle, final Bundle bundle2) {
        Result<List<MediaBrowserCompat.MediaItem>> result = new Result<List<MediaBrowserCompat.MediaItem>>(str) { // from class: androidx.media.MediaBrowserServiceCompat.1
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.media.MediaBrowserServiceCompat.Result
            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
            public void IsEnabledMessageCompanion(List<MediaBrowserCompat.MediaItem> list) {
                if (MediaBrowserServiceCompat.this.FlutterError.get(connectionRecord.FlutterError.ColorUtils()) != connectionRecord) {
                    if (MediaBrowserServiceCompat.IsEnabledMessage) {
                        String str2 = connectionRecord.ColorUtilsCompanion;
                    }
                } else {
                    if ((ColorUtils() & 1) != 0) {
                        list = MediaBrowserServiceCompat.this.IsEnabledMessageCompanion(list, bundle);
                    }
                    try {
                        connectionRecord.FlutterError.IsEnabledMessage(str, list, bundle, bundle2);
                    } catch (RemoteException unused) {
                        String str3 = connectionRecord.ColorUtilsCompanion;
                    }
                }
            }
        };
        this.IsEnabledMessageCompanion = connectionRecord;
        if (bundle == null) {
            IsEnabledMessageCompanion(str, result);
        } else {
            IsEnabledMessage(str, result, bundle);
        }
        this.IsEnabledMessageCompanion = null;
        if (result.FlutterError()) {
            return;
        }
        StringBuilder sb = new StringBuilder("onLoadChildren must call detach() or sendResult() before returning for package=");
        sb.append(connectionRecord.ColorUtilsCompanion);
        sb.append(" id=");
        sb.append(str);
        throw new IllegalStateException(sb.toString());
    }

    List<MediaBrowserCompat.MediaItem> IsEnabledMessageCompanion(List<MediaBrowserCompat.MediaItem> list, Bundle bundle) {
        if (list == null) {
            return null;
        }
        int i = bundle.getInt("android.media.browse.extra.PAGE", -1);
        int i2 = bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1);
        if (i == -1 && i2 == -1) {
            return list;
        }
        int i3 = i2 * i;
        int size = i3 + i2;
        if (i < 0 || i2 <= 0 || i3 >= list.size()) {
            return Collections.emptyList();
        }
        if (size > list.size()) {
            size = list.size();
        }
        return list.subList(i3, size);
    }

    void IsEnabledMessageCompanion(String str, ConnectionRecord connectionRecord, final ResultReceiver resultReceiver) {
        Result<MediaBrowserCompat.MediaItem> result = new Result<MediaBrowserCompat.MediaItem>(str) { // from class: androidx.media.MediaBrowserServiceCompat.2
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.media.MediaBrowserServiceCompat.Result
            /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
            public void IsEnabledMessageCompanion(MediaBrowserCompat.MediaItem mediaItem) {
                if ((ColorUtils() & 2) != 0) {
                    resultReceiver.ColorUtils(-1, null);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putParcelable("media_item", mediaItem);
                resultReceiver.ColorUtils(0, bundle);
            }
        };
        this.IsEnabledMessageCompanion = connectionRecord;
        FlutterError(str, result);
        this.IsEnabledMessageCompanion = null;
        if (result.FlutterError()) {
            return;
        }
        StringBuilder sb = new StringBuilder("onLoadItem must call detach() or sendResult() before returning for id=");
        sb.append(str);
        throw new IllegalStateException(sb.toString());
    }

    void IsEnabledMessageCompanion(String str, Bundle bundle, ConnectionRecord connectionRecord, final ResultReceiver resultReceiver) {
        Result<List<MediaBrowserCompat.MediaItem>> result = new Result<List<MediaBrowserCompat.MediaItem>>(str) { // from class: androidx.media.MediaBrowserServiceCompat.3
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.media.MediaBrowserServiceCompat.Result
            /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
            public void IsEnabledMessageCompanion(List<MediaBrowserCompat.MediaItem> list) {
                if ((ColorUtils() & 4) != 0 || list == null) {
                    resultReceiver.ColorUtils(-1, null);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putParcelableArray("search_results", (Parcelable[]) list.toArray(new MediaBrowserCompat.MediaItem[0]));
                resultReceiver.ColorUtils(0, bundle2);
            }
        };
        this.IsEnabledMessageCompanion = connectionRecord;
        ColorUtils(str, bundle, result);
        this.IsEnabledMessageCompanion = null;
        if (result.FlutterError()) {
            return;
        }
        StringBuilder sb = new StringBuilder("onSearch must call detach() or sendResult() before returning for query=");
        sb.append(str);
        throw new IllegalStateException(sb.toString());
    }

    void ColorUtilsCompanion(String str, Bundle bundle, ConnectionRecord connectionRecord, final ResultReceiver resultReceiver) {
        Result<Bundle> result = new Result<Bundle>(str) { // from class: androidx.media.MediaBrowserServiceCompat.4
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.media.MediaBrowserServiceCompat.Result
            /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
            public void IsEnabledMessageCompanion(Bundle bundle2) {
                resultReceiver.ColorUtils(0, bundle2);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // androidx.media.MediaBrowserServiceCompat.Result
            void IsEnabledMessageCompanion(Bundle bundle2) {
                resultReceiver.ColorUtils(-1, bundle2);
            }
        };
        this.IsEnabledMessageCompanion = connectionRecord;
        ColorUtilsCompanion(str, bundle, result);
        this.IsEnabledMessageCompanion = null;
        if (result.FlutterError()) {
            return;
        }
        StringBuilder sb = new StringBuilder("onCustomAction must call detach() or sendResult() or sendError() before returning for action=");
        sb.append(str);
        sb.append(" extras=");
        sb.append(bundle);
        throw new IllegalStateException(sb.toString());
    }

    public static final class BrowserRoot {
        private final Bundle ColorUtils;
        private final String IsEnabledMessageCompanion;

        public BrowserRoot(String str, Bundle bundle) {
            if (str == null) {
                throw new IllegalArgumentException("The root id in BrowserRoot cannot be null. Use null for BrowserRoot instead");
            }
            this.IsEnabledMessageCompanion = str;
            this.ColorUtils = bundle;
        }

        public final String ColorUtils() {
            return this.IsEnabledMessageCompanion;
        }

        public final Bundle ColorUtilsCompanion() {
            return this.ColorUtils;
        }
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }
}
