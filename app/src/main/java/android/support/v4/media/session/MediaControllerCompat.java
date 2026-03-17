package android.support.v4.media.session;

import android.content.Context;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.IMediaControllerCallback;
import android.support.v4.media.session.IMediaSession;
import android.support.v4.media.session.MediaSessionCompat;
import android.view.KeyEvent;
import androidx.core.app.BundleCompat;
import androidx.media.AudioAttributesCompat;
import androidx.versionedparcelable.ParcelUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class MediaControllerCompat {
    private final Set<Callback> ColorUtils;
    private final MediaSessionCompat.Token FlutterError;
    private final MediaControllerImpl IsEnabledMessageCompanion;

    interface MediaControllerImpl {
        boolean ColorUtilsCompanion(KeyEvent keyEvent);
    }

    static class TransportControlsApi21 extends TransportControls {
    }

    static class TransportControlsApi23 extends TransportControlsApi21 {
    }

    static class TransportControlsApi24 extends TransportControlsApi23 {
    }

    static class TransportControlsApi29 extends TransportControlsApi24 {
    }

    static class TransportControlsBase extends TransportControls {
    }

    public MediaControllerCompat(Context context, MediaSessionCompat.Token token) {
        if (token == null) {
            throw new IllegalArgumentException("sessionToken must not be null");
        }
        this.ColorUtils = Collections.synchronizedSet(new HashSet());
        this.FlutterError = token;
        if (Build.VERSION.SDK_INT >= 29) {
            this.IsEnabledMessageCompanion = new MediaControllerImplApi29(context, token);
        } else {
            this.IsEnabledMessageCompanion = new MediaControllerImplApi21(context, token);
        }
    }

    public final boolean ColorUtilsCompanion(KeyEvent keyEvent) {
        if (keyEvent == null) {
            throw new IllegalArgumentException("KeyEvent may not be null");
        }
        return this.IsEnabledMessageCompanion.ColorUtilsCompanion(keyEvent);
    }

    public static abstract class Callback implements IBinder.DeathRecipient {
        IMediaControllerCallback ColorUtils;
        MessageHandler ColorUtilsCompanion;
        final MediaController.Callback IsEnabledMessage = new MediaControllerCallbackApi21(this);

        public void ColorUtils() {
        }

        public void ColorUtils(int i) {
        }

        public void ColorUtils(Bundle bundle) {
        }

        public void ColorUtils(CharSequence charSequence) {
        }

        public void ColorUtilsCompanion(int i) {
        }

        public void FlutterError() {
        }

        public void FlutterError(MediaMetadataCompat mediaMetadataCompat) {
        }

        public void FlutterError(PlaybackStateCompat playbackStateCompat) {
        }

        public void FlutterError(String str, Bundle bundle) {
        }

        public void FlutterError(List<MediaSessionCompat.QueueItem> list) {
        }

        public void IsEnabledMessage(PlaybackInfo playbackInfo) {
        }

        public void IsEnabledMessage(boolean z) {
        }

        void ColorUtilsCompanion(int i, Object obj, Bundle bundle) {
            MessageHandler messageHandler = this.ColorUtilsCompanion;
            if (messageHandler != null) {
                Message messageObtainMessage = messageHandler.obtainMessage(i, obj);
                messageObtainMessage.setData(bundle);
                messageObtainMessage.sendToTarget();
            }
        }

        static class MediaControllerCallbackApi21 extends MediaController.Callback {
            private final WeakReference<Callback> ColorUtilsCompanion;

            MediaControllerCallbackApi21(Callback callback) {
                this.ColorUtilsCompanion = new WeakReference<>(callback);
            }

            @Override // android.media.session.MediaController.Callback
            public void onSessionDestroyed() {
                Callback callback = this.ColorUtilsCompanion.get();
                if (callback != null) {
                    callback.FlutterError();
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onSessionEvent(String str, Bundle bundle) {
                MediaSessionCompat.IsEnabledMessageCompanion(bundle);
                Callback callback = this.ColorUtilsCompanion.get();
                if (callback != null) {
                    IMediaControllerCallback iMediaControllerCallback = callback.ColorUtils;
                    callback.FlutterError(str, bundle);
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onPlaybackStateChanged(PlaybackState playbackState) {
                Callback callback = this.ColorUtilsCompanion.get();
                if (callback == null || callback.ColorUtils != null) {
                    return;
                }
                callback.FlutterError(PlaybackStateCompat.ColorUtilsCompanion(playbackState));
            }

            @Override // android.media.session.MediaController.Callback
            public void onMetadataChanged(MediaMetadata mediaMetadata) {
                Callback callback = this.ColorUtilsCompanion.get();
                if (callback != null) {
                    callback.FlutterError(MediaMetadataCompat.ColorUtilsCompanion(mediaMetadata));
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onQueueChanged(List<MediaSession.QueueItem> list) {
                Callback callback = this.ColorUtilsCompanion.get();
                if (callback != null) {
                    callback.FlutterError(MediaSessionCompat.QueueItem.FlutterError(list));
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onQueueTitleChanged(CharSequence charSequence) {
                Callback callback = this.ColorUtilsCompanion.get();
                if (callback != null) {
                    callback.ColorUtils(charSequence);
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onExtrasChanged(Bundle bundle) {
                MediaSessionCompat.IsEnabledMessageCompanion(bundle);
                Callback callback = this.ColorUtilsCompanion.get();
                if (callback != null) {
                    callback.ColorUtils(bundle);
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onAudioInfoChanged(MediaController.PlaybackInfo playbackInfo) {
                Callback callback = this.ColorUtilsCompanion.get();
                if (callback != null) {
                    callback.IsEnabledMessage(new PlaybackInfo(playbackInfo.getPlaybackType(), AudioAttributesCompat.IsEnabledMessageCompanion(playbackInfo.getAudioAttributes()), playbackInfo.getVolumeControl(), playbackInfo.getMaxVolume(), playbackInfo.getCurrentVolume()));
                }
            }
        }

        static class StubCompat extends IMediaControllerCallback.Stub {
            private final WeakReference<Callback> ColorUtils;

            @Override // android.support.v4.media.session.IMediaControllerCallback
            public void FlutterError(boolean z) throws RemoteException {
            }

            StubCompat(Callback callback) {
                this.ColorUtils = new WeakReference<>(callback);
            }

            @Override // android.support.v4.media.session.IMediaControllerCallback
            public void FlutterError(String str, Bundle bundle) throws RemoteException {
                Callback callback = this.ColorUtils.get();
                if (callback != null) {
                    callback.ColorUtilsCompanion(1, str, bundle);
                }
            }

            @Override // android.support.v4.media.session.IMediaControllerCallback
            public void ColorUtilsCompanion() throws RemoteException {
                Callback callback = this.ColorUtils.get();
                if (callback != null) {
                    callback.ColorUtilsCompanion(8, null, null);
                }
            }

            @Override // android.support.v4.media.session.IMediaControllerCallback
            public void ColorUtils(PlaybackStateCompat playbackStateCompat) throws RemoteException {
                Callback callback = this.ColorUtils.get();
                if (callback != null) {
                    callback.ColorUtilsCompanion(2, playbackStateCompat, null);
                }
            }

            @Override // android.support.v4.media.session.IMediaControllerCallback
            public void ColorUtilsCompanion(MediaMetadataCompat mediaMetadataCompat) throws RemoteException {
                Callback callback = this.ColorUtils.get();
                if (callback != null) {
                    callback.ColorUtilsCompanion(3, mediaMetadataCompat, null);
                }
            }

            @Override // android.support.v4.media.session.IMediaControllerCallback
            public void ColorUtilsCompanion(List<MediaSessionCompat.QueueItem> list) throws RemoteException {
                Callback callback = this.ColorUtils.get();
                if (callback != null) {
                    callback.ColorUtilsCompanion(5, list, null);
                }
            }

            @Override // android.support.v4.media.session.IMediaControllerCallback
            public void ColorUtilsCompanion(CharSequence charSequence) throws RemoteException {
                Callback callback = this.ColorUtils.get();
                if (callback != null) {
                    callback.ColorUtilsCompanion(6, charSequence, null);
                }
            }

            @Override // android.support.v4.media.session.IMediaControllerCallback
            public void IsEnabledMessageCompanion(boolean z) throws RemoteException {
                Callback callback = this.ColorUtils.get();
                if (callback != null) {
                    callback.ColorUtilsCompanion(11, Boolean.valueOf(z), null);
                }
            }

            @Override // android.support.v4.media.session.IMediaControllerCallback
            public void FlutterError(int i) throws RemoteException {
                Callback callback = this.ColorUtils.get();
                if (callback != null) {
                    callback.ColorUtilsCompanion(9, Integer.valueOf(i), null);
                }
            }

            @Override // android.support.v4.media.session.IMediaControllerCallback
            public void IsEnabledMessageCompanion(int i) throws RemoteException {
                Callback callback = this.ColorUtils.get();
                if (callback != null) {
                    callback.ColorUtilsCompanion(12, Integer.valueOf(i), null);
                }
            }

            @Override // android.support.v4.media.session.IMediaControllerCallback
            public void IsEnabledMessageCompanion(Bundle bundle) throws RemoteException {
                Callback callback = this.ColorUtils.get();
                if (callback != null) {
                    callback.ColorUtilsCompanion(7, bundle, null);
                }
            }

            @Override // android.support.v4.media.session.IMediaControllerCallback
            public void IsEnabledMessage(ParcelableVolumeInfo parcelableVolumeInfo) throws RemoteException {
                Callback callback = this.ColorUtils.get();
                if (callback != null) {
                    callback.ColorUtilsCompanion(4, parcelableVolumeInfo != null ? new PlaybackInfo(parcelableVolumeInfo.volumeType, parcelableVolumeInfo.audioStream, parcelableVolumeInfo.controlType, parcelableVolumeInfo.maxVolume, parcelableVolumeInfo.currentVolume) : null, null);
                }
            }

            @Override // android.support.v4.media.session.IMediaControllerCallback
            public void IsEnabledMessage() throws RemoteException {
                Callback callback = this.ColorUtils.get();
                if (callback != null) {
                    callback.ColorUtilsCompanion(13, null, null);
                }
            }
        }

        class MessageHandler extends Handler {
            final /* synthetic */ Callback ColorUtils;
            boolean ColorUtilsCompanion;

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (this.ColorUtilsCompanion) {
                    switch (message.what) {
                        case 1:
                            Bundle data = message.getData();
                            MediaSessionCompat.IsEnabledMessageCompanion(data);
                            this.ColorUtils.FlutterError((String) message.obj, data);
                            break;
                        case 2:
                            this.ColorUtils.FlutterError((PlaybackStateCompat) message.obj);
                            break;
                        case 3:
                            this.ColorUtils.FlutterError((MediaMetadataCompat) message.obj);
                            break;
                        case 4:
                            this.ColorUtils.IsEnabledMessage((PlaybackInfo) message.obj);
                            break;
                        case 5:
                            this.ColorUtils.FlutterError((List<MediaSessionCompat.QueueItem>) message.obj);
                            break;
                        case 6:
                            this.ColorUtils.ColorUtils((CharSequence) message.obj);
                            break;
                        case 7:
                            Bundle bundle = (Bundle) message.obj;
                            MediaSessionCompat.IsEnabledMessageCompanion(bundle);
                            this.ColorUtils.ColorUtils(bundle);
                            break;
                        case 8:
                            this.ColorUtils.FlutterError();
                            break;
                        case 9:
                            this.ColorUtils.ColorUtils(((Integer) message.obj).intValue());
                            break;
                        case 11:
                            this.ColorUtils.IsEnabledMessage(((Boolean) message.obj).booleanValue());
                            break;
                        case 12:
                            this.ColorUtils.ColorUtilsCompanion(((Integer) message.obj).intValue());
                            break;
                        case 13:
                            this.ColorUtils.ColorUtils();
                            break;
                    }
                }
            }
        }
    }

    public static abstract class TransportControls {
        TransportControls() {
        }
    }

    public static final class PlaybackInfo {
        private final int ColorUtils;
        private final int ColorUtilsCompanion;
        private final AudioAttributesCompat FlutterError;
        private final int IsEnabledMessage;
        private final int IsEnabledMessageCompanion;

        PlaybackInfo(int i, int i2, int i3, int i4, int i5) {
            this(i, new AudioAttributesCompat.Builder().ColorUtils(i2).ColorUtilsCompanion(), i3, i4, i5);
        }

        PlaybackInfo(int i, AudioAttributesCompat audioAttributesCompat, int i2, int i3, int i4) {
            this.IsEnabledMessageCompanion = i;
            this.FlutterError = audioAttributesCompat;
            this.ColorUtilsCompanion = i2;
            this.IsEnabledMessage = i3;
            this.ColorUtils = i4;
        }
    }

    static class MediaControllerImplBase implements MediaControllerImpl {
        private IMediaSession ColorUtilsCompanion;

        @Override // android.support.v4.media.session.MediaControllerCompat.MediaControllerImpl
        public boolean ColorUtilsCompanion(KeyEvent keyEvent) {
            if (keyEvent == null) {
                throw new IllegalArgumentException("event may not be null.");
            }
            try {
                this.ColorUtilsCompanion.ColorUtils(keyEvent);
                return false;
            } catch (RemoteException unused) {
                return false;
            }
        }
    }

    static class MediaControllerImplApi21 implements MediaControllerImpl {
        protected final MediaController IsEnabledMessage;
        final MediaSessionCompat.Token IsEnabledMessageCompanion;
        final Object FlutterError = new Object();
        private final List<Callback> ColorUtilsCompanion = new ArrayList();
        private HashMap<Callback, ExtraCallback> ColorUtils = new HashMap<>();

        MediaControllerImplApi21(Context context, MediaSessionCompat.Token token) {
            this.IsEnabledMessageCompanion = token;
            this.IsEnabledMessage = new MediaController(context, (MediaSession.Token) token.IsEnabledMessageCompanion());
            if (token.ColorUtils() == null) {
                ColorUtilsCompanion();
            }
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.MediaControllerImpl
        public boolean ColorUtilsCompanion(KeyEvent keyEvent) {
            return this.IsEnabledMessage.dispatchMediaButtonEvent(keyEvent);
        }

        public void IsEnabledMessageCompanion(String str, Bundle bundle, ResultReceiver resultReceiver) {
            this.IsEnabledMessage.sendCommand(str, bundle, resultReceiver);
        }

        private void ColorUtilsCompanion() {
            IsEnabledMessageCompanion("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, new ExtraBinderRequestResultReceiver(this));
        }

        void ColorUtils() {
            if (this.IsEnabledMessageCompanion.ColorUtils() == null) {
                return;
            }
            for (Callback callback : this.ColorUtilsCompanion) {
                ExtraCallback extraCallback = new ExtraCallback(callback);
                this.ColorUtils.put(callback, extraCallback);
                callback.ColorUtils = extraCallback;
                try {
                    this.IsEnabledMessageCompanion.ColorUtils().IsEnabledMessageCompanion(extraCallback);
                    callback.ColorUtilsCompanion(13, null, null);
                } catch (RemoteException unused) {
                }
            }
            this.ColorUtilsCompanion.clear();
        }

        static class ExtraBinderRequestResultReceiver extends ResultReceiver {
            private WeakReference<MediaControllerImplApi21> mMediaControllerImpl;

            ExtraBinderRequestResultReceiver(MediaControllerImplApi21 mediaControllerImplApi21) {
                super(null);
                this.mMediaControllerImpl = new WeakReference<>(mediaControllerImplApi21);
            }

            @Override // android.os.ResultReceiver
            protected void onReceiveResult(int i, Bundle bundle) {
                MediaControllerImplApi21 mediaControllerImplApi21 = this.mMediaControllerImpl.get();
                if (mediaControllerImplApi21 == null || bundle == null) {
                    return;
                }
                synchronized (mediaControllerImplApi21.FlutterError) {
                    mediaControllerImplApi21.IsEnabledMessageCompanion.FlutterError(IMediaSession.Stub.ColorUtilsCompanion(BundleCompat.IsEnabledMessage(bundle, "android.support.v4.media.session.EXTRA_BINDER")));
                    mediaControllerImplApi21.IsEnabledMessageCompanion.IsEnabledMessage(ParcelUtils.IsEnabledMessageCompanion(bundle, "android.support.v4.media.session.SESSION_TOKEN2"));
                    mediaControllerImplApi21.ColorUtils();
                }
            }
        }

        static class ExtraCallback extends Callback.StubCompat {
            ExtraCallback(Callback callback) {
                super(callback);
            }

            @Override // android.support.v4.media.session.MediaControllerCompat.Callback.StubCompat, android.support.v4.media.session.IMediaControllerCallback
            public void ColorUtilsCompanion() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.MediaControllerCompat.Callback.StubCompat, android.support.v4.media.session.IMediaControllerCallback
            public void ColorUtilsCompanion(MediaMetadataCompat mediaMetadataCompat) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.MediaControllerCompat.Callback.StubCompat, android.support.v4.media.session.IMediaControllerCallback
            public void ColorUtilsCompanion(List<MediaSessionCompat.QueueItem> list) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.MediaControllerCompat.Callback.StubCompat, android.support.v4.media.session.IMediaControllerCallback
            public void ColorUtilsCompanion(CharSequence charSequence) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.MediaControllerCompat.Callback.StubCompat, android.support.v4.media.session.IMediaControllerCallback
            public void IsEnabledMessageCompanion(Bundle bundle) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.MediaControllerCompat.Callback.StubCompat, android.support.v4.media.session.IMediaControllerCallback
            public void IsEnabledMessage(ParcelableVolumeInfo parcelableVolumeInfo) throws RemoteException {
                throw new AssertionError();
            }
        }
    }

    static class MediaControllerImplApi29 extends MediaControllerImplApi21 {
        MediaControllerImplApi29(Context context, MediaSessionCompat.Token token) {
            super(context, token);
        }
    }
}
