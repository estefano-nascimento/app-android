package android.support.v4.media;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.media.MediaDescription;
import android.media.browse.MediaBrowser;
import android.os.BadParcelableException;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.os.RemoteException;
import android.support.v4.media.session.IMediaSession;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import androidx.collection.ArrayMap;
import androidx.core.app.BundleCompat;
import androidx.media.MediaBrowserCompatUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class MediaBrowserCompat {
    static final boolean FlutterError = Log.isLoggable("MediaBrowserCompat", 3);
    private final MediaBrowserImpl IsEnabledMessageCompanion;

    public static abstract class CustomActionCallback {
        public void ColorUtils(String str, Bundle bundle, Bundle bundle2) {
        }

        public void ColorUtilsCompanion(String str, Bundle bundle, Bundle bundle2) {
        }

        public void IsEnabledMessage(String str, Bundle bundle, Bundle bundle2) {
        }
    }

    interface MediaBrowserImpl {
        void ColorUtils();

        void IsEnabledMessageCompanion();

        MediaSessionCompat.Token WakelockPlusApiCompanion();
    }

    interface MediaBrowserServiceCallbackImpl {
        void ColorUtils(Messenger messenger);

        void ColorUtilsCompanion(Messenger messenger, String str, List<MediaItem> list, Bundle bundle, Bundle bundle2);

        void IsEnabledMessage(Messenger messenger, String str, MediaSessionCompat.Token token, Bundle bundle);
    }

    public static abstract class SearchCallback {
        public void ColorUtils(String str, Bundle bundle) {
        }

        public void ColorUtils(String str, Bundle bundle, List<MediaItem> list) {
        }
    }

    public MediaBrowserCompat(Context context, ComponentName componentName, ConnectionCallback connectionCallback, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.IsEnabledMessageCompanion = new MediaBrowserImplApi26(context, componentName, connectionCallback, bundle);
        } else {
            this.IsEnabledMessageCompanion = new MediaBrowserImplApi23(context, componentName, connectionCallback, bundle);
        }
    }

    public final void IsEnabledMessage() {
        this.IsEnabledMessageCompanion.ColorUtils();
    }

    public final void FlutterError() {
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
    }

    public final MediaSessionCompat.Token IsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion.WakelockPlusApiCompanion();
    }

    public static class MediaItem implements Parcelable {
        public static final Parcelable.Creator<MediaItem> CREATOR = new Parcelable.Creator<MediaItem>() { // from class: android.support.v4.media.MediaBrowserCompat.MediaItem.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
            public MediaItem createFromParcel(Parcel parcel) {
                return new MediaItem(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
            public MediaItem[] newArray(int i) {
                return new MediaItem[i];
            }
        };
        public static final int FLAG_BROWSABLE = 1;
        public static final int FLAG_PLAYABLE = 2;
        private final MediaDescriptionCompat mDescription;
        private final int mFlags;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public static MediaItem ColorUtils(Object obj) {
            if (obj == null) {
                return null;
            }
            MediaBrowser.MediaItem mediaItem = (MediaBrowser.MediaItem) obj;
            return new MediaItem(MediaDescriptionCompat.ColorUtils(Api21Impl.IsEnabledMessageCompanion(mediaItem)), Api21Impl.FlutterError(mediaItem));
        }

        public static List<MediaItem> FlutterError(List<?> list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator<?> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(ColorUtils(it.next()));
            }
            return arrayList;
        }

        public MediaItem(MediaDescriptionCompat mediaDescriptionCompat, int i) {
            if (mediaDescriptionCompat == null) {
                throw new IllegalArgumentException("description cannot be null");
            }
            if (TextUtils.isEmpty(mediaDescriptionCompat.ColorUtils())) {
                throw new IllegalArgumentException("description must have a non-empty media id");
            }
            this.mFlags = i;
            this.mDescription = mediaDescriptionCompat;
        }

        MediaItem(Parcel parcel) {
            this.mFlags = parcel.readInt();
            this.mDescription = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.mFlags);
            this.mDescription.writeToParcel(parcel, i);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("MediaItem{mFlags=");
            sb.append(this.mFlags);
            sb.append(", mDescription=");
            sb.append(this.mDescription);
            sb.append('}');
            return sb.toString();
        }
    }

    public static class ConnectionCallback {
        ConnectionCallbackInternal ColorUtils;
        final MediaBrowser.ConnectionCallback FlutterError = new ConnectionCallbackApi21();

        interface ConnectionCallbackInternal {
            void ColorUtilsCompanion();

            void FlutterError();

            void IsEnabledMessage();
        }

        public void ColorUtils() {
        }

        public void FlutterError() {
        }

        public void IsEnabledMessageCompanion() {
        }

        class ConnectionCallbackApi21 extends MediaBrowser.ConnectionCallback {
            ConnectionCallbackApi21() {
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public void onConnected() {
                if (ConnectionCallback.this.ColorUtils != null) {
                    ConnectionCallback.this.ColorUtils.FlutterError();
                }
                ConnectionCallback.this.IsEnabledMessageCompanion();
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public void onConnectionSuspended() {
                if (ConnectionCallback.this.ColorUtils != null) {
                    ConnectionCallback.this.ColorUtils.ColorUtilsCompanion();
                }
                ConnectionCallback.this.ColorUtils();
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public void onConnectionFailed() {
                if (ConnectionCallback.this.ColorUtils != null) {
                    ConnectionCallback.this.ColorUtils.IsEnabledMessage();
                }
                ConnectionCallback.this.FlutterError();
            }
        }

        void ColorUtils(ConnectionCallbackInternal connectionCallbackInternal) {
            this.ColorUtils = connectionCallbackInternal;
        }
    }

    public static abstract class SubscriptionCallback {
        WeakReference<Subscription> ColorUtilsCompanion;
        final MediaBrowser.SubscriptionCallback FlutterError;
        final IBinder IsEnabledMessageCompanion = new Binder();

        public void ColorUtilsCompanion(String str, List<MediaItem> list) {
        }

        public void ColorUtilsCompanion(String str, List<MediaItem> list, Bundle bundle) {
        }

        public void IsEnabledMessage(String str) {
        }

        public void IsEnabledMessage(String str, Bundle bundle) {
        }

        public SubscriptionCallback() {
            if (Build.VERSION.SDK_INT >= 26) {
                this.FlutterError = new SubscriptionCallbackApi26();
            } else {
                this.FlutterError = new SubscriptionCallbackApi21();
            }
        }

        class SubscriptionCallbackApi21 extends MediaBrowser.SubscriptionCallback {
            SubscriptionCallbackApi21() {
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public void onChildrenLoaded(String str, List<MediaBrowser.MediaItem> list) {
                Subscription subscription = SubscriptionCallback.this.ColorUtilsCompanion == null ? null : SubscriptionCallback.this.ColorUtilsCompanion.get();
                if (subscription == null) {
                    SubscriptionCallback.this.ColorUtilsCompanion(str, MediaItem.FlutterError(list));
                    return;
                }
                List<MediaItem> listFlutterError = MediaItem.FlutterError(list);
                List<SubscriptionCallback> listIsEnabledMessage = subscription.IsEnabledMessage();
                List<Bundle> listColorUtils = subscription.ColorUtils();
                for (int i = 0; i < listIsEnabledMessage.size(); i++) {
                    Bundle bundle = listColorUtils.get(i);
                    if (bundle == null) {
                        SubscriptionCallback.this.ColorUtilsCompanion(str, listFlutterError);
                    } else {
                        SubscriptionCallback.this.ColorUtilsCompanion(str, IsEnabledMessage(listFlutterError, bundle), bundle);
                    }
                }
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public void onError(String str) {
                SubscriptionCallback.this.IsEnabledMessage(str);
            }

            List<MediaItem> IsEnabledMessage(List<MediaItem> list, Bundle bundle) {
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
        }

        class SubscriptionCallbackApi26 extends SubscriptionCallbackApi21 {
            SubscriptionCallbackApi26() {
                super();
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public void onChildrenLoaded(String str, List<MediaBrowser.MediaItem> list, Bundle bundle) {
                MediaSessionCompat.IsEnabledMessageCompanion(bundle);
                SubscriptionCallback.this.ColorUtilsCompanion(str, MediaItem.FlutterError(list), bundle);
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public void onError(String str, Bundle bundle) {
                MediaSessionCompat.IsEnabledMessageCompanion(bundle);
                SubscriptionCallback.this.IsEnabledMessage(str, bundle);
            }
        }
    }

    public static abstract class ItemCallback {
        final MediaBrowser.ItemCallback ColorUtils = new ItemCallbackApi23();

        public void FlutterError(MediaItem mediaItem) {
        }

        public void IsEnabledMessage(String str) {
        }

        class ItemCallbackApi23 extends MediaBrowser.ItemCallback {
            ItemCallbackApi23() {
            }

            @Override // android.media.browse.MediaBrowser.ItemCallback
            public void onItemLoaded(MediaBrowser.MediaItem mediaItem) {
                ItemCallback.this.FlutterError(MediaItem.ColorUtils(mediaItem));
            }

            @Override // android.media.browse.MediaBrowser.ItemCallback
            public void onError(String str) {
                ItemCallback.this.IsEnabledMessage(str);
            }
        }
    }

    static class MediaBrowserImplBase implements MediaBrowserImpl, MediaBrowserServiceCallbackImpl {
        private final ArrayMap<String, Subscription> ArtificialStackFrames;
        Messenger ColorUtils;
        final CallbackHandler ColorUtilsCompanion;
        final Bundle FlutterError;
        final Context IsEnabledMessage;
        final ConnectionCallback IsEnabledMessageCompanion;
        ServiceBinderWrapper Messages_gKt;
        final ComponentName ToggleMessage;
        int ToggleMessageCompanion;
        MediaServiceConnection WakelockPlusApi;
        private String WakelockPlusApiCodec;
        private Bundle WakelockPlusApiCompanion;
        private Bundle WakelockPlusApiCompanionExternalSyntheticLambda0;
        private MediaSessionCompat.Token WakelockPlusApiCompanionExternalSyntheticLambda1;

        private boolean IsEnabledMessageCompanion(Messenger messenger, String str) {
            int i;
            return (this.ColorUtils != messenger || (i = this.ToggleMessageCompanion) == 0 || i == 1) ? false : true;
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserImpl
        public void ColorUtils() {
            int i = this.ToggleMessageCompanion;
            if (i != 0 && i != 1) {
                StringBuilder sb = new StringBuilder("connect() called while neigther disconnecting nor disconnected (state=");
                sb.append(ColorUtilsCompanion(this.ToggleMessageCompanion));
                sb.append(")");
                throw new IllegalStateException(sb.toString());
            }
            this.ToggleMessageCompanion = 2;
            this.ColorUtilsCompanion.post(new Runnable() { // from class: android.support.v4.media.MediaBrowserCompat.MediaBrowserImplBase.1
                @Override // java.lang.Runnable
                public void run() {
                    if (MediaBrowserImplBase.this.ToggleMessageCompanion == 0) {
                        return;
                    }
                    MediaBrowserImplBase.this.ToggleMessageCompanion = 2;
                    if (MediaBrowserCompat.FlutterError && MediaBrowserImplBase.this.WakelockPlusApi != null) {
                        StringBuilder sb2 = new StringBuilder("mServiceConnection should be null. Instead it is ");
                        sb2.append(MediaBrowserImplBase.this.WakelockPlusApi);
                        throw new RuntimeException(sb2.toString());
                    }
                    if (MediaBrowserImplBase.this.Messages_gKt != null) {
                        StringBuilder sb3 = new StringBuilder("mServiceBinderWrapper should be null. Instead it is ");
                        sb3.append(MediaBrowserImplBase.this.Messages_gKt);
                        throw new RuntimeException(sb3.toString());
                    }
                    if (MediaBrowserImplBase.this.ColorUtils != null) {
                        StringBuilder sb4 = new StringBuilder("mCallbacksMessenger should be null. Instead it is ");
                        sb4.append(MediaBrowserImplBase.this.ColorUtils);
                        throw new RuntimeException(sb4.toString());
                    }
                    Intent intent = new Intent("android.media.browse.MediaBrowserService");
                    intent.setComponent(MediaBrowserImplBase.this.ToggleMessage);
                    MediaBrowserImplBase mediaBrowserImplBase = MediaBrowserImplBase.this;
                    mediaBrowserImplBase.WakelockPlusApi = mediaBrowserImplBase.new MediaServiceConnection();
                    try {
                    } catch (Exception unused) {
                        ComponentName componentName = MediaBrowserImplBase.this.ToggleMessage;
                    }
                    if (!MediaBrowserImplBase.this.IsEnabledMessage.bindService(intent, MediaBrowserImplBase.this.WakelockPlusApi, 1)) {
                        MediaBrowserImplBase.this.ColorUtilsCompanion();
                        MediaBrowserImplBase.this.IsEnabledMessageCompanion.FlutterError();
                    }
                    if (MediaBrowserCompat.FlutterError) {
                        MediaBrowserImplBase.this.IsEnabledMessage();
                    }
                }
            });
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserImpl
        public void IsEnabledMessageCompanion() {
            this.ToggleMessageCompanion = 0;
            this.ColorUtilsCompanion.post(new Runnable() { // from class: android.support.v4.media.MediaBrowserCompat.MediaBrowserImplBase.2
                @Override // java.lang.Runnable
                public void run() {
                    if (MediaBrowserImplBase.this.ColorUtils != null) {
                        try {
                            MediaBrowserImplBase.this.Messages_gKt.ColorUtilsCompanion(MediaBrowserImplBase.this.ColorUtils);
                        } catch (RemoteException unused) {
                            ComponentName componentName = MediaBrowserImplBase.this.ToggleMessage;
                        }
                    }
                    int i = MediaBrowserImplBase.this.ToggleMessageCompanion;
                    MediaBrowserImplBase.this.ColorUtilsCompanion();
                    if (i != 0) {
                        MediaBrowserImplBase.this.ToggleMessageCompanion = i;
                    }
                    if (MediaBrowserCompat.FlutterError) {
                        MediaBrowserImplBase.this.IsEnabledMessage();
                    }
                }
            });
        }

        void ColorUtilsCompanion() {
            MediaServiceConnection mediaServiceConnection = this.WakelockPlusApi;
            if (mediaServiceConnection != null) {
                this.IsEnabledMessage.unbindService(mediaServiceConnection);
            }
            this.ToggleMessageCompanion = 1;
            this.WakelockPlusApi = null;
            this.Messages_gKt = null;
            this.ColorUtils = null;
            this.ColorUtilsCompanion.ColorUtils(null);
            this.WakelockPlusApiCodec = null;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = null;
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserImpl
        public MediaSessionCompat.Token WakelockPlusApiCompanion() {
            if (FlutterError()) {
                return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            }
            StringBuilder sb = new StringBuilder("getSessionToken() called while not connected(state=");
            sb.append(this.ToggleMessageCompanion);
            sb.append(")");
            throw new IllegalStateException(sb.toString());
        }

        /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$MediaBrowserImplBase$3, reason: invalid class name */
        class AnonymousClass3 implements Runnable {
            final /* synthetic */ String FlutterError;
            final /* synthetic */ ItemCallback IsEnabledMessage;

            @Override // java.lang.Runnable
            public void run() {
                this.IsEnabledMessage.IsEnabledMessage(this.FlutterError);
            }
        }

        /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$MediaBrowserImplBase$4, reason: invalid class name */
        class AnonymousClass4 implements Runnable {
            final /* synthetic */ ItemCallback ColorUtils;
            final /* synthetic */ String IsEnabledMessageCompanion;

            @Override // java.lang.Runnable
            public void run() {
                this.ColorUtils.IsEnabledMessage(this.IsEnabledMessageCompanion);
            }
        }

        /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$MediaBrowserImplBase$5, reason: invalid class name */
        class AnonymousClass5 implements Runnable {
            final /* synthetic */ String ColorUtils;
            final /* synthetic */ Bundle ColorUtilsCompanion;
            final /* synthetic */ SearchCallback IsEnabledMessageCompanion;

            @Override // java.lang.Runnable
            public void run() {
                this.IsEnabledMessageCompanion.ColorUtils(this.ColorUtils, this.ColorUtilsCompanion);
            }
        }

        /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$MediaBrowserImplBase$6, reason: invalid class name */
        class AnonymousClass6 implements Runnable {
            final /* synthetic */ Bundle ColorUtils;
            final /* synthetic */ String IsEnabledMessage;
            final /* synthetic */ CustomActionCallback IsEnabledMessageCompanion;

            @Override // java.lang.Runnable
            public void run() {
                this.IsEnabledMessageCompanion.ColorUtilsCompanion(this.IsEnabledMessage, this.ColorUtils, null);
            }
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserServiceCallbackImpl
        public void IsEnabledMessage(Messenger messenger, String str, MediaSessionCompat.Token token, Bundle bundle) {
            if (IsEnabledMessageCompanion(messenger, "onConnect")) {
                int i = this.ToggleMessageCompanion;
                if (i != 2) {
                    ColorUtilsCompanion(i);
                    return;
                }
                this.WakelockPlusApiCodec = str;
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = token;
                this.WakelockPlusApiCompanion = bundle;
                this.ToggleMessageCompanion = 3;
                if (MediaBrowserCompat.FlutterError) {
                    IsEnabledMessage();
                }
                this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
                try {
                    for (Map.Entry<String, Subscription> entry : this.ArtificialStackFrames.entrySet()) {
                        String key = entry.getKey();
                        Subscription value = entry.getValue();
                        List<SubscriptionCallback> listIsEnabledMessage = value.IsEnabledMessage();
                        List<Bundle> listColorUtils = value.ColorUtils();
                        for (int i2 = 0; i2 < listIsEnabledMessage.size(); i2++) {
                            this.Messages_gKt.IsEnabledMessage(key, listIsEnabledMessage.get(i2).IsEnabledMessageCompanion, listColorUtils.get(i2), this.ColorUtils);
                        }
                    }
                } catch (RemoteException unused) {
                }
            }
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserServiceCallbackImpl
        public void ColorUtils(Messenger messenger) {
            if (IsEnabledMessageCompanion(messenger, "onConnectFailed")) {
                int i = this.ToggleMessageCompanion;
                if (i != 2) {
                    ColorUtilsCompanion(i);
                } else {
                    ColorUtilsCompanion();
                    this.IsEnabledMessageCompanion.FlutterError();
                }
            }
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserServiceCallbackImpl
        public void ColorUtilsCompanion(Messenger messenger, String str, List<MediaItem> list, Bundle bundle, Bundle bundle2) {
            SubscriptionCallback subscriptionCallbackIsEnabledMessageCompanion;
            if (IsEnabledMessageCompanion(messenger, "onLoadChildren")) {
                boolean z = MediaBrowserCompat.FlutterError;
                Subscription subscription = this.ArtificialStackFrames.get(str);
                if (subscription == null || (subscriptionCallbackIsEnabledMessageCompanion = subscription.IsEnabledMessageCompanion(bundle)) == null) {
                    return;
                }
                if (bundle == null) {
                    if (list == null) {
                        subscriptionCallbackIsEnabledMessageCompanion.IsEnabledMessage(str);
                        return;
                    }
                    this.WakelockPlusApiCompanionExternalSyntheticLambda0 = bundle2;
                    subscriptionCallbackIsEnabledMessageCompanion.ColorUtilsCompanion(str, list);
                    this.WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
                    return;
                }
                if (list == null) {
                    subscriptionCallbackIsEnabledMessageCompanion.IsEnabledMessage(str, bundle);
                    return;
                }
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = bundle2;
                subscriptionCallbackIsEnabledMessageCompanion.ColorUtilsCompanion(str, list, bundle);
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
            }
        }

        private static String ColorUtilsCompanion(int i) {
            if (i == 0) {
                return "CONNECT_STATE_DISCONNECTING";
            }
            if (i == 1) {
                return "CONNECT_STATE_DISCONNECTED";
            }
            if (i == 2) {
                return "CONNECT_STATE_CONNECTING";
            }
            if (i == 3) {
                return "CONNECT_STATE_CONNECTED";
            }
            if (i == 4) {
                return "CONNECT_STATE_SUSPENDED";
            }
            StringBuilder sb = new StringBuilder("UNKNOWN/");
            sb.append(i);
            return sb.toString();
        }

        void IsEnabledMessage() {
            ColorUtilsCompanion(this.ToggleMessageCompanion);
        }

        class MediaServiceConnection implements ServiceConnection {
            MediaServiceConnection() {
            }

            @Override // android.content.ServiceConnection
            public void onServiceConnected(final ComponentName componentName, final IBinder iBinder) {
                ColorUtilsCompanion(new Runnable() { // from class: android.support.v4.media.MediaBrowserCompat.MediaBrowserImplBase.MediaServiceConnection.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (MediaBrowserCompat.FlutterError) {
                            MediaBrowserImplBase.this.IsEnabledMessage();
                        }
                        if (MediaServiceConnection.this.ColorUtils("onServiceConnected")) {
                            MediaBrowserImplBase.this.Messages_gKt = new ServiceBinderWrapper(iBinder, MediaBrowserImplBase.this.FlutterError);
                            MediaBrowserImplBase.this.ColorUtils = new Messenger(MediaBrowserImplBase.this.ColorUtilsCompanion);
                            MediaBrowserImplBase.this.ColorUtilsCompanion.ColorUtils(MediaBrowserImplBase.this.ColorUtils);
                            MediaBrowserImplBase.this.ToggleMessageCompanion = 2;
                            try {
                                if (MediaBrowserCompat.FlutterError) {
                                    MediaBrowserImplBase.this.IsEnabledMessage();
                                }
                                MediaBrowserImplBase.this.Messages_gKt.FlutterError(MediaBrowserImplBase.this.IsEnabledMessage, MediaBrowserImplBase.this.ColorUtils);
                            } catch (RemoteException unused) {
                                ComponentName componentName2 = MediaBrowserImplBase.this.ToggleMessage;
                                if (MediaBrowserCompat.FlutterError) {
                                    MediaBrowserImplBase.this.IsEnabledMessage();
                                }
                            }
                        }
                    }
                });
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(final ComponentName componentName) {
                ColorUtilsCompanion(new Runnable() { // from class: android.support.v4.media.MediaBrowserCompat.MediaBrowserImplBase.MediaServiceConnection.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (MediaBrowserCompat.FlutterError) {
                            MediaServiceConnection mediaServiceConnection = MediaBrowserImplBase.this.WakelockPlusApi;
                            MediaBrowserImplBase.this.IsEnabledMessage();
                        }
                        if (MediaServiceConnection.this.ColorUtils("onServiceDisconnected")) {
                            MediaBrowserImplBase.this.Messages_gKt = null;
                            MediaBrowserImplBase.this.ColorUtils = null;
                            MediaBrowserImplBase.this.ColorUtilsCompanion.ColorUtils(null);
                            MediaBrowserImplBase.this.ToggleMessageCompanion = 4;
                            MediaBrowserImplBase.this.IsEnabledMessageCompanion.ColorUtils();
                        }
                    }
                });
            }

            private void ColorUtilsCompanion(Runnable runnable) {
                if (Thread.currentThread() == MediaBrowserImplBase.this.ColorUtilsCompanion.getLooper().getThread()) {
                    runnable.run();
                } else {
                    MediaBrowserImplBase.this.ColorUtilsCompanion.post(runnable);
                }
            }

            boolean ColorUtils(String str) {
                if (MediaBrowserImplBase.this.WakelockPlusApi == this && MediaBrowserImplBase.this.ToggleMessageCompanion != 0 && MediaBrowserImplBase.this.ToggleMessageCompanion != 1) {
                    return true;
                }
                if (MediaBrowserImplBase.this.ToggleMessageCompanion == 0 || MediaBrowserImplBase.this.ToggleMessageCompanion == 1) {
                    return false;
                }
                ComponentName componentName = MediaBrowserImplBase.this.ToggleMessage;
                MediaServiceConnection mediaServiceConnection = MediaBrowserImplBase.this.WakelockPlusApi;
                return false;
            }
        }

        public boolean FlutterError() {
            return this.ToggleMessageCompanion == 3;
        }
    }

    static class MediaBrowserImplApi21 implements MediaBrowserImpl, MediaBrowserServiceCallbackImpl, ConnectionCallback.ConnectionCallbackInternal {
        protected final MediaBrowser ColorUtils;
        protected final Bundle ColorUtilsCompanion;
        final Context FlutterError;
        protected Messenger IsEnabledMessage;
        protected ServiceBinderWrapper Messages_gKt;
        private MediaSessionCompat.Token ToggleMessageCompanion;
        private Bundle WakelockPlusApi;
        protected int WakelockPlusApiCompanion;
        protected final CallbackHandler IsEnabledMessageCompanion = new CallbackHandler(this);
        private final ArrayMap<String, Subscription> ToggleMessage = new ArrayMap<>();

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserServiceCallbackImpl
        public void ColorUtils(Messenger messenger) {
        }

        @Override // android.support.v4.media.MediaBrowserCompat.ConnectionCallback.ConnectionCallbackInternal
        public void IsEnabledMessage() {
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserServiceCallbackImpl
        public void IsEnabledMessage(Messenger messenger, String str, MediaSessionCompat.Token token, Bundle bundle) {
        }

        MediaBrowserImplApi21(Context context, ComponentName componentName, ConnectionCallback connectionCallback, Bundle bundle) {
            this.FlutterError = context;
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            this.ColorUtilsCompanion = bundle2;
            bundle2.putInt("extra_client_version", 1);
            bundle2.putInt("extra_calling_pid", Process.myPid());
            connectionCallback.ColorUtils(this);
            this.ColorUtils = new MediaBrowser(context, componentName, connectionCallback.FlutterError, bundle2);
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserImpl
        public void ColorUtils() {
            this.ColorUtils.connect();
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserImpl
        public void IsEnabledMessageCompanion() {
            Messenger messenger;
            ServiceBinderWrapper serviceBinderWrapper = this.Messages_gKt;
            if (serviceBinderWrapper != null && (messenger = this.IsEnabledMessage) != null) {
                try {
                    serviceBinderWrapper.IsEnabledMessage(messenger);
                } catch (RemoteException unused) {
                }
            }
            this.ColorUtils.disconnect();
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserImpl
        public MediaSessionCompat.Token WakelockPlusApiCompanion() {
            if (this.ToggleMessageCompanion == null) {
                this.ToggleMessageCompanion = MediaSessionCompat.Token.ColorUtilsCompanion(this.ColorUtils.getSessionToken());
            }
            return this.ToggleMessageCompanion;
        }

        /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$MediaBrowserImplApi21$1, reason: invalid class name */
        class AnonymousClass1 implements Runnable {
            final /* synthetic */ ItemCallback FlutterError;
            final /* synthetic */ String IsEnabledMessageCompanion;

            @Override // java.lang.Runnable
            public void run() {
                this.FlutterError.IsEnabledMessage(this.IsEnabledMessageCompanion);
            }
        }

        /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$MediaBrowserImplApi21$2, reason: invalid class name */
        class AnonymousClass2 implements Runnable {
            final /* synthetic */ ItemCallback IsEnabledMessage;
            final /* synthetic */ String IsEnabledMessageCompanion;

            @Override // java.lang.Runnable
            public void run() {
                this.IsEnabledMessage.IsEnabledMessage(this.IsEnabledMessageCompanion);
            }
        }

        /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$MediaBrowserImplApi21$3, reason: invalid class name */
        class AnonymousClass3 implements Runnable {
            final /* synthetic */ String FlutterError;
            final /* synthetic */ ItemCallback IsEnabledMessageCompanion;

            @Override // java.lang.Runnable
            public void run() {
                this.IsEnabledMessageCompanion.IsEnabledMessage(this.FlutterError);
            }
        }

        /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$MediaBrowserImplApi21$4, reason: invalid class name */
        class AnonymousClass4 implements Runnable {
            final /* synthetic */ String ColorUtils;
            final /* synthetic */ Bundle FlutterError;
            final /* synthetic */ SearchCallback IsEnabledMessage;

            @Override // java.lang.Runnable
            public void run() {
                this.IsEnabledMessage.ColorUtils(this.ColorUtils, this.FlutterError);
            }
        }

        /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$MediaBrowserImplApi21$5, reason: invalid class name */
        class AnonymousClass5 implements Runnable {
            final /* synthetic */ String FlutterError;
            final /* synthetic */ SearchCallback IsEnabledMessage;
            final /* synthetic */ Bundle IsEnabledMessageCompanion;

            @Override // java.lang.Runnable
            public void run() {
                this.IsEnabledMessage.ColorUtils(this.FlutterError, this.IsEnabledMessageCompanion);
            }
        }

        /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$MediaBrowserImplApi21$6, reason: invalid class name */
        class AnonymousClass6 implements Runnable {
            final /* synthetic */ CustomActionCallback ColorUtils;
            final /* synthetic */ Bundle IsEnabledMessage;
            final /* synthetic */ String IsEnabledMessageCompanion;

            @Override // java.lang.Runnable
            public void run() {
                this.ColorUtils.ColorUtilsCompanion(this.IsEnabledMessageCompanion, this.IsEnabledMessage, null);
            }
        }

        /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$MediaBrowserImplApi21$7, reason: invalid class name */
        class AnonymousClass7 implements Runnable {
            final /* synthetic */ CustomActionCallback ColorUtils;
            final /* synthetic */ Bundle FlutterError;
            final /* synthetic */ String IsEnabledMessage;

            @Override // java.lang.Runnable
            public void run() {
                this.ColorUtils.ColorUtilsCompanion(this.IsEnabledMessage, this.FlutterError, null);
            }
        }

        @Override // android.support.v4.media.MediaBrowserCompat.ConnectionCallback.ConnectionCallbackInternal
        public void FlutterError() {
            try {
                Bundle extras = this.ColorUtils.getExtras();
                if (extras == null) {
                    return;
                }
                this.WakelockPlusApiCompanion = extras.getInt("extra_service_version", 0);
                IBinder iBinderIsEnabledMessage = BundleCompat.IsEnabledMessage(extras, "extra_messenger");
                if (iBinderIsEnabledMessage != null) {
                    this.Messages_gKt = new ServiceBinderWrapper(iBinderIsEnabledMessage, this.ColorUtilsCompanion);
                    Messenger messenger = new Messenger(this.IsEnabledMessageCompanion);
                    this.IsEnabledMessage = messenger;
                    this.IsEnabledMessageCompanion.ColorUtils(messenger);
                    try {
                        this.Messages_gKt.IsEnabledMessageCompanion(this.FlutterError, this.IsEnabledMessage);
                    } catch (RemoteException unused) {
                    }
                }
                IMediaSession iMediaSessionColorUtilsCompanion = IMediaSession.Stub.ColorUtilsCompanion(BundleCompat.IsEnabledMessage(extras, "extra_session_binder"));
                if (iMediaSessionColorUtilsCompanion != null) {
                    this.ToggleMessageCompanion = MediaSessionCompat.Token.ColorUtils(this.ColorUtils.getSessionToken(), iMediaSessionColorUtilsCompanion);
                }
            } catch (IllegalStateException unused2) {
            }
        }

        @Override // android.support.v4.media.MediaBrowserCompat.ConnectionCallback.ConnectionCallbackInternal
        public void ColorUtilsCompanion() {
            this.Messages_gKt = null;
            this.IsEnabledMessage = null;
            this.ToggleMessageCompanion = null;
            this.IsEnabledMessageCompanion.ColorUtils(null);
        }

        @Override // android.support.v4.media.MediaBrowserCompat.MediaBrowserServiceCallbackImpl
        public void ColorUtilsCompanion(Messenger messenger, String str, List<MediaItem> list, Bundle bundle, Bundle bundle2) {
            Subscription subscription;
            SubscriptionCallback subscriptionCallbackIsEnabledMessageCompanion;
            if (this.IsEnabledMessage != messenger || (subscription = this.ToggleMessage.get(str)) == null || (subscriptionCallbackIsEnabledMessageCompanion = subscription.IsEnabledMessageCompanion(bundle)) == null) {
                return;
            }
            if (bundle == null) {
                if (list == null) {
                    subscriptionCallbackIsEnabledMessageCompanion.IsEnabledMessage(str);
                    return;
                }
                this.WakelockPlusApi = bundle2;
                subscriptionCallbackIsEnabledMessageCompanion.ColorUtilsCompanion(str, list);
                this.WakelockPlusApi = null;
                return;
            }
            if (list == null) {
                subscriptionCallbackIsEnabledMessageCompanion.IsEnabledMessage(str, bundle);
                return;
            }
            this.WakelockPlusApi = bundle2;
            subscriptionCallbackIsEnabledMessageCompanion.ColorUtilsCompanion(str, list, bundle);
            this.WakelockPlusApi = null;
        }
    }

    static class MediaBrowserImplApi23 extends MediaBrowserImplApi21 {
        MediaBrowserImplApi23(Context context, ComponentName componentName, ConnectionCallback connectionCallback, Bundle bundle) {
            super(context, componentName, connectionCallback, bundle);
        }
    }

    static class MediaBrowserImplApi26 extends MediaBrowserImplApi23 {
        MediaBrowserImplApi26(Context context, ComponentName componentName, ConnectionCallback connectionCallback, Bundle bundle) {
            super(context, componentName, connectionCallback, bundle);
        }
    }

    static class Subscription {
        private final List<SubscriptionCallback> ColorUtilsCompanion = new ArrayList();
        private final List<Bundle> FlutterError = new ArrayList();

        public SubscriptionCallback IsEnabledMessageCompanion(Bundle bundle) {
            for (int i = 0; i < this.FlutterError.size(); i++) {
                if (MediaBrowserCompatUtils.IsEnabledMessage(this.FlutterError.get(i), bundle)) {
                    return this.ColorUtilsCompanion.get(i);
                }
            }
            return null;
        }

        public List<Bundle> ColorUtils() {
            return this.FlutterError;
        }

        public List<SubscriptionCallback> IsEnabledMessage() {
            return this.ColorUtilsCompanion;
        }
    }

    static class CallbackHandler extends Handler {
        private final WeakReference<MediaBrowserServiceCallbackImpl> IsEnabledMessage;
        private WeakReference<Messenger> IsEnabledMessageCompanion;

        CallbackHandler(MediaBrowserServiceCallbackImpl mediaBrowserServiceCallbackImpl) {
            this.IsEnabledMessage = new WeakReference<>(mediaBrowserServiceCallbackImpl);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            WeakReference<Messenger> weakReference = this.IsEnabledMessageCompanion;
            if (weakReference == null || weakReference.get() == null || this.IsEnabledMessage.get() == null) {
                return;
            }
            Bundle data = message.getData();
            MediaSessionCompat.IsEnabledMessageCompanion(data);
            MediaBrowserServiceCallbackImpl mediaBrowserServiceCallbackImpl = this.IsEnabledMessage.get();
            Messenger messenger = this.IsEnabledMessageCompanion.get();
            try {
                int i = message.what;
                if (i == 1) {
                    Bundle bundle = data.getBundle("data_root_hints");
                    MediaSessionCompat.IsEnabledMessageCompanion(bundle);
                    mediaBrowserServiceCallbackImpl.IsEnabledMessage(messenger, data.getString("data_media_item_id"), (MediaSessionCompat.Token) data.getParcelable("data_media_session_token"), bundle);
                } else {
                    if (i == 2) {
                        mediaBrowserServiceCallbackImpl.ColorUtils(messenger);
                        return;
                    }
                    if (i == 3) {
                        Bundle bundle2 = data.getBundle("data_options");
                        MediaSessionCompat.IsEnabledMessageCompanion(bundle2);
                        Bundle bundle3 = data.getBundle("data_notify_children_changed_options");
                        MediaSessionCompat.IsEnabledMessageCompanion(bundle3);
                        mediaBrowserServiceCallbackImpl.ColorUtilsCompanion(messenger, data.getString("data_media_item_id"), data.getParcelableArrayList("data_media_item_list"), bundle2, bundle3);
                        return;
                    }
                    int i2 = message.arg1;
                }
            } catch (BadParcelableException unused) {
                if (message.what == 1) {
                    mediaBrowserServiceCallbackImpl.ColorUtils(messenger);
                }
            }
        }

        void ColorUtils(Messenger messenger) {
            this.IsEnabledMessageCompanion = new WeakReference<>(messenger);
        }
    }

    static class ServiceBinderWrapper {
        private Messenger ColorUtils;
        private Bundle ColorUtilsCompanion;

        public ServiceBinderWrapper(IBinder iBinder, Bundle bundle) {
            this.ColorUtils = new Messenger(iBinder);
            this.ColorUtilsCompanion = bundle;
        }

        void FlutterError(Context context, Messenger messenger) throws RemoteException {
            Bundle bundle = new Bundle();
            bundle.putString("data_package_name", context.getPackageName());
            bundle.putInt("data_calling_pid", Process.myPid());
            bundle.putBundle("data_root_hints", this.ColorUtilsCompanion);
            ColorUtilsCompanion(1, bundle, messenger);
        }

        void ColorUtilsCompanion(Messenger messenger) throws RemoteException {
            ColorUtilsCompanion(2, null, messenger);
        }

        void IsEnabledMessage(String str, IBinder iBinder, Bundle bundle, Messenger messenger) throws RemoteException {
            Bundle bundle2 = new Bundle();
            bundle2.putString("data_media_item_id", str);
            BundleCompat.IsEnabledMessageCompanion(bundle2, "data_callback_token", iBinder);
            bundle2.putBundle("data_options", bundle);
            ColorUtilsCompanion(3, bundle2, messenger);
        }

        void IsEnabledMessageCompanion(Context context, Messenger messenger) throws RemoteException {
            Bundle bundle = new Bundle();
            bundle.putString("data_package_name", context.getPackageName());
            bundle.putInt("data_calling_pid", Process.myPid());
            bundle.putBundle("data_root_hints", this.ColorUtilsCompanion);
            ColorUtilsCompanion(6, bundle, messenger);
        }

        void IsEnabledMessage(Messenger messenger) throws RemoteException {
            ColorUtilsCompanion(7, null, messenger);
        }

        private void ColorUtilsCompanion(int i, Bundle bundle, Messenger messenger) throws RemoteException {
            Message messageObtain = Message.obtain();
            messageObtain.what = i;
            messageObtain.arg1 = 1;
            messageObtain.setData(bundle);
            messageObtain.replyTo = messenger;
            this.ColorUtils.send(messageObtain);
        }
    }

    static class ItemReceiver extends ResultReceiver {
        private final ItemCallback mCallback;
        private final String mMediaId;

        ItemReceiver(String str, ItemCallback itemCallback, Handler handler) {
            super(handler);
            this.mMediaId = str;
            this.mCallback = itemCallback;
        }

        @Override // android.support.v4.os.ResultReceiver
        public void ColorUtilsCompanion(int i, Bundle bundle) {
            if (bundle != null) {
                bundle = MediaSessionCompat.ColorUtils(bundle);
            }
            if (i != 0 || bundle == null || !bundle.containsKey("media_item")) {
                this.mCallback.IsEnabledMessage(this.mMediaId);
                return;
            }
            Parcelable parcelable = bundle.getParcelable("media_item");
            if (parcelable == null || (parcelable instanceof MediaItem)) {
                this.mCallback.FlutterError((MediaItem) parcelable);
            } else {
                this.mCallback.IsEnabledMessage(this.mMediaId);
            }
        }
    }

    static class SearchResultReceiver extends ResultReceiver {
        private final SearchCallback mCallback;
        private final Bundle mExtras;
        private final String mQuery;

        SearchResultReceiver(String str, Bundle bundle, SearchCallback searchCallback, Handler handler) {
            super(handler);
            this.mQuery = str;
            this.mExtras = bundle;
            this.mCallback = searchCallback;
        }

        @Override // android.support.v4.os.ResultReceiver
        public void ColorUtilsCompanion(int i, Bundle bundle) {
            if (bundle != null) {
                bundle = MediaSessionCompat.ColorUtils(bundle);
            }
            if (i != 0 || bundle == null || !bundle.containsKey("search_results")) {
                this.mCallback.ColorUtils(this.mQuery, this.mExtras);
                return;
            }
            Parcelable[] parcelableArray = bundle.getParcelableArray("search_results");
            if (parcelableArray != null) {
                ArrayList arrayList = new ArrayList(parcelableArray.length);
                for (Parcelable parcelable : parcelableArray) {
                    arrayList.add((MediaItem) parcelable);
                }
                this.mCallback.ColorUtils(this.mQuery, this.mExtras, arrayList);
                return;
            }
            this.mCallback.ColorUtils(this.mQuery, this.mExtras);
        }
    }

    static class CustomActionResultReceiver extends ResultReceiver {
        private final String mAction;
        private final CustomActionCallback mCallback;
        private final Bundle mExtras;

        CustomActionResultReceiver(String str, Bundle bundle, CustomActionCallback customActionCallback, Handler handler) {
            super(handler);
            this.mAction = str;
            this.mExtras = bundle;
            this.mCallback = customActionCallback;
        }

        @Override // android.support.v4.os.ResultReceiver
        public void ColorUtilsCompanion(int i, Bundle bundle) {
            if (this.mCallback == null) {
                return;
            }
            MediaSessionCompat.IsEnabledMessageCompanion(bundle);
            if (i == -1) {
                this.mCallback.ColorUtilsCompanion(this.mAction, this.mExtras, bundle);
            } else if (i == 0) {
                this.mCallback.ColorUtils(this.mAction, this.mExtras, bundle);
            } else {
                if (i != 1) {
                    return;
                }
                this.mCallback.IsEnabledMessage(this.mAction, this.mExtras, bundle);
            }
        }
    }

    static class Api21Impl {
        private Api21Impl() {
        }

        static MediaDescription IsEnabledMessageCompanion(MediaBrowser.MediaItem mediaItem) {
            return mediaItem.getDescription();
        }

        static int FlutterError(MediaBrowser.MediaItem mediaItem) {
            return mediaItem.getFlags();
        }
    }
}
