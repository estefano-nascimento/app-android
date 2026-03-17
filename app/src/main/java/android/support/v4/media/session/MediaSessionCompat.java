package android.support.v4.media.session;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.media.MediaDescription;
import android.media.Rating;
import android.media.RemoteControlClient;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.IMediaSession;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import androidx.core.app.BundleCompat;
import androidx.media.MediaSessionManager;
import androidx.media.VolumeProviderCompat;
import androidx.versionedparcelable.ParcelUtils;
import androidx.versionedparcelable.VersionedParcelable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public class MediaSessionCompat {

    /* JADX INFO: renamed from: android.support.v4.media.session.MediaSessionCompat$1, reason: invalid class name */
    class AnonymousClass1 extends Callback {
    }

    interface MediaSessionImpl {
        PlaybackStateCompat ColorUtilsCompanion();

        Callback FlutterError();

        MediaSessionManager.RemoteUserInfo IsEnabledMessage();

        void IsEnabledMessage(MediaSessionManager.RemoteUserInfo remoteUserInfo);

        String IsEnabledMessageCompanion();
    }

    static class MediaSessionImplApi22 extends MediaSessionImplApi21 {
    }

    static class MediaSessionImplApi29 extends MediaSessionImplApi28 {
    }

    public interface OnActiveChangeListener {
    }

    public interface RegistrationCallback {
        void IsEnabledMessage(int i, int i2);

        void IsEnabledMessageCompanion(int i, int i2);
    }

    public static void IsEnabledMessageCompanion(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(MediaSessionCompat.class.getClassLoader());
        }
    }

    public static Bundle ColorUtils(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        IsEnabledMessageCompanion(bundle);
        try {
            bundle.isEmpty();
            return bundle;
        } catch (BadParcelableException unused) {
            return null;
        }
    }

    static PlaybackStateCompat ColorUtils(PlaybackStateCompat playbackStateCompat, MediaMetadataCompat mediaMetadataCompat) {
        if (playbackStateCompat == null) {
            return playbackStateCompat;
        }
        long jColorUtils = -1;
        if (playbackStateCompat.ColorUtilsCompanion() == -1) {
            return playbackStateCompat;
        }
        if (playbackStateCompat.ColorUtils() != 3 && playbackStateCompat.ColorUtils() != 4 && playbackStateCompat.ColorUtils() != 5) {
            return playbackStateCompat;
        }
        if (playbackStateCompat.IsEnabledMessageCompanion() <= 0) {
            return playbackStateCompat;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jIsEnabledMessage = ((long) (playbackStateCompat.IsEnabledMessage() * (jElapsedRealtime - r0))) + playbackStateCompat.ColorUtilsCompanion();
        if (mediaMetadataCompat != null && mediaMetadataCompat.IsEnabledMessageCompanion(MediaMetadataCompat.METADATA_KEY_DURATION)) {
            jColorUtils = mediaMetadataCompat.ColorUtils(MediaMetadataCompat.METADATA_KEY_DURATION);
        }
        return new PlaybackStateCompat.Builder(playbackStateCompat).FlutterError(playbackStateCompat.ColorUtils(), (jColorUtils < 0 || jIsEnabledMessage <= jColorUtils) ? jIsEnabledMessage < 0 ? 0L : jIsEnabledMessage : jColorUtils, playbackStateCompat.IsEnabledMessage(), jElapsedRealtime).FlutterError();
    }

    public static abstract class Callback {
        private boolean ColorUtilsCompanion;
        CallbackHandler IsEnabledMessage;
        final Object IsEnabledMessageCompanion = new Object();
        final MediaSession.Callback ColorUtils = new MediaSessionCallbackApi21();
        WeakReference<MediaSessionImpl> FlutterError = new WeakReference<>(null);

        public void ColorUtils() {
        }

        public void ColorUtils(float f) {
        }

        public void ColorUtils(MediaDescriptionCompat mediaDescriptionCompat) {
        }

        public void ColorUtils(String str, Bundle bundle) {
        }

        public void ColorUtils(String str, Bundle bundle, ResultReceiver resultReceiver) {
        }

        public void ColorUtilsCompanion() {
        }

        public void ColorUtilsCompanion(int i) {
        }

        public void ColorUtilsCompanion(Uri uri, Bundle bundle) {
        }

        public void ColorUtilsCompanion(RatingCompat ratingCompat) {
        }

        public void ColorUtilsCompanion(String str, Bundle bundle) {
        }

        public void FlutterError() {
        }

        public void FlutterError(long j) {
        }

        public void FlutterError(MediaDescriptionCompat mediaDescriptionCompat, int i) {
        }

        public void FlutterError(RatingCompat ratingCompat, Bundle bundle) {
        }

        public void FlutterError(String str, Bundle bundle) {
        }

        public void IsEnabledMessage() {
        }

        public void IsEnabledMessage(String str, Bundle bundle) {
        }

        public void IsEnabledMessage(boolean z) {
        }

        public void IsEnabledMessageCompanion() {
        }

        public void IsEnabledMessageCompanion(int i) {
        }

        public void IsEnabledMessageCompanion(long j) {
        }

        public void IsEnabledMessageCompanion(Uri uri, Bundle bundle) {
        }

        public void IsEnabledMessageCompanion(MediaDescriptionCompat mediaDescriptionCompat) {
        }

        public void IsEnabledMessageCompanion(String str, Bundle bundle) {
        }

        public void Messages_gKt() {
        }

        public void ToggleMessage() {
        }

        public void ToggleMessageCompanion() {
        }

        public boolean IsEnabledMessageCompanion(Intent intent) {
            MediaSessionImpl mediaSessionImpl;
            CallbackHandler callbackHandler;
            KeyEvent keyEvent;
            if (Build.VERSION.SDK_INT >= 27) {
                return false;
            }
            synchronized (this.IsEnabledMessageCompanion) {
                mediaSessionImpl = this.FlutterError.get();
                callbackHandler = this.IsEnabledMessage;
            }
            if (mediaSessionImpl == null || callbackHandler == null || (keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT")) == null || keyEvent.getAction() != 0) {
                return false;
            }
            MediaSessionManager.RemoteUserInfo remoteUserInfoIsEnabledMessage = mediaSessionImpl.IsEnabledMessage();
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 79 || keyCode == 85) {
                if (keyEvent.getRepeatCount() != 0) {
                    IsEnabledMessageCompanion(mediaSessionImpl, callbackHandler);
                } else if (this.ColorUtilsCompanion) {
                    callbackHandler.removeMessages(1);
                    this.ColorUtilsCompanion = false;
                    PlaybackStateCompat playbackStateCompatColorUtilsCompanion = mediaSessionImpl.ColorUtilsCompanion();
                    if (((playbackStateCompatColorUtilsCompanion == null ? 0L : playbackStateCompatColorUtilsCompanion.FlutterError()) & 32) != 0) {
                        ToggleMessage();
                    }
                } else {
                    this.ColorUtilsCompanion = true;
                    callbackHandler.sendMessageDelayed(callbackHandler.obtainMessage(1, remoteUserInfoIsEnabledMessage), ViewConfiguration.getDoubleTapTimeout());
                }
                return true;
            }
            IsEnabledMessageCompanion(mediaSessionImpl, callbackHandler);
            return false;
        }

        void IsEnabledMessageCompanion(MediaSessionImpl mediaSessionImpl, Handler handler) {
            if (this.ColorUtilsCompanion) {
                this.ColorUtilsCompanion = false;
                handler.removeMessages(1);
                PlaybackStateCompat playbackStateCompatColorUtilsCompanion = mediaSessionImpl.ColorUtilsCompanion();
                long jFlutterError = playbackStateCompatColorUtilsCompanion == null ? 0L : playbackStateCompatColorUtilsCompanion.FlutterError();
                boolean z = playbackStateCompatColorUtilsCompanion != null && playbackStateCompatColorUtilsCompanion.ColorUtils() == 3;
                boolean z2 = (516 & jFlutterError) != 0;
                boolean z3 = (jFlutterError & 514) != 0;
                if (z && z3) {
                    ColorUtilsCompanion();
                } else {
                    if (z || !z2) {
                        return;
                    }
                    IsEnabledMessageCompanion();
                }
            }
        }

        class CallbackHandler extends Handler {
            final /* synthetic */ Callback ColorUtils;

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                MediaSessionImpl mediaSessionImpl;
                CallbackHandler callbackHandler;
                if (message.what == 1) {
                    synchronized (this.ColorUtils.IsEnabledMessageCompanion) {
                        mediaSessionImpl = this.ColorUtils.FlutterError.get();
                        callbackHandler = this.ColorUtils.IsEnabledMessage;
                    }
                    if (mediaSessionImpl == null || this.ColorUtils != mediaSessionImpl.FlutterError() || callbackHandler == null) {
                        return;
                    }
                    mediaSessionImpl.IsEnabledMessage((MediaSessionManager.RemoteUserInfo) message.obj);
                    this.ColorUtils.IsEnabledMessageCompanion(mediaSessionImpl, callbackHandler);
                    mediaSessionImpl.IsEnabledMessage(null);
                }
            }
        }

        class MediaSessionCallbackApi21 extends MediaSession.Callback {
            MediaSessionCallbackApi21() {
            }

            @Override // android.media.session.MediaSession.Callback
            public void onCommand(String str, Bundle bundle, ResultReceiver resultReceiver) {
                MediaSessionImplApi21 mediaSessionImplApi21IsEnabledMessage = IsEnabledMessage();
                if (mediaSessionImplApi21IsEnabledMessage == null) {
                    return;
                }
                MediaSessionCompat.IsEnabledMessageCompanion(bundle);
                IsEnabledMessageCompanion(mediaSessionImplApi21IsEnabledMessage);
                try {
                    QueueItem queueItem = null;
                    IBinder iBinderAsBinder = null;
                    queueItem = null;
                    if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                        Bundle bundle2 = new Bundle();
                        Token tokenColorUtils = mediaSessionImplApi21IsEnabledMessage.ColorUtils();
                        IMediaSession iMediaSessionColorUtils = tokenColorUtils.ColorUtils();
                        if (iMediaSessionColorUtils != null) {
                            iBinderAsBinder = iMediaSessionColorUtils.asBinder();
                        }
                        BundleCompat.IsEnabledMessageCompanion(bundle2, "android.support.v4.media.session.EXTRA_BINDER", iBinderAsBinder);
                        ParcelUtils.ColorUtils(bundle2, "android.support.v4.media.session.SESSION_TOKEN2", tokenColorUtils.ColorUtilsCompanion());
                        resultReceiver.send(0, bundle2);
                    } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM")) {
                        Callback.this.ColorUtils((MediaDescriptionCompat) bundle.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"));
                    } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT")) {
                        Callback.this.FlutterError((MediaDescriptionCompat) bundle.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), bundle.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX"));
                    } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM")) {
                        Callback.this.IsEnabledMessageCompanion((MediaDescriptionCompat) bundle.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"));
                    } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT")) {
                        if (mediaSessionImplApi21IsEnabledMessage.WakelockPlusApiCompanion != null) {
                            int i = bundle.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX", -1);
                            if (i >= 0 && i < mediaSessionImplApi21IsEnabledMessage.WakelockPlusApiCompanion.size()) {
                                queueItem = mediaSessionImplApi21IsEnabledMessage.WakelockPlusApiCompanion.get(i);
                            }
                            if (queueItem != null) {
                                Callback.this.IsEnabledMessageCompanion(queueItem.IsEnabledMessage());
                            }
                        }
                    } else {
                        Callback.this.ColorUtils(str, bundle, resultReceiver);
                    }
                } catch (BadParcelableException unused) {
                }
                ColorUtilsCompanion(mediaSessionImplApi21IsEnabledMessage);
            }

            @Override // android.media.session.MediaSession.Callback
            public boolean onMediaButtonEvent(Intent intent) {
                MediaSessionImplApi21 mediaSessionImplApi21IsEnabledMessage = IsEnabledMessage();
                if (mediaSessionImplApi21IsEnabledMessage == null) {
                    return false;
                }
                IsEnabledMessageCompanion(mediaSessionImplApi21IsEnabledMessage);
                boolean zIsEnabledMessageCompanion = Callback.this.IsEnabledMessageCompanion(intent);
                ColorUtilsCompanion(mediaSessionImplApi21IsEnabledMessage);
                return zIsEnabledMessageCompanion || super.onMediaButtonEvent(intent);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onPlay() {
                MediaSessionImplApi21 mediaSessionImplApi21IsEnabledMessage = IsEnabledMessage();
                if (mediaSessionImplApi21IsEnabledMessage == null) {
                    return;
                }
                IsEnabledMessageCompanion(mediaSessionImplApi21IsEnabledMessage);
                Callback.this.IsEnabledMessageCompanion();
                ColorUtilsCompanion(mediaSessionImplApi21IsEnabledMessage);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onPlayFromMediaId(String str, Bundle bundle) {
                MediaSessionImplApi21 mediaSessionImplApi21IsEnabledMessage = IsEnabledMessage();
                if (mediaSessionImplApi21IsEnabledMessage == null) {
                    return;
                }
                MediaSessionCompat.IsEnabledMessageCompanion(bundle);
                IsEnabledMessageCompanion(mediaSessionImplApi21IsEnabledMessage);
                Callback.this.IsEnabledMessageCompanion(str, bundle);
                ColorUtilsCompanion(mediaSessionImplApi21IsEnabledMessage);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onPlayFromSearch(String str, Bundle bundle) {
                MediaSessionImplApi21 mediaSessionImplApi21IsEnabledMessage = IsEnabledMessage();
                if (mediaSessionImplApi21IsEnabledMessage == null) {
                    return;
                }
                MediaSessionCompat.IsEnabledMessageCompanion(bundle);
                IsEnabledMessageCompanion(mediaSessionImplApi21IsEnabledMessage);
                Callback.this.FlutterError(str, bundle);
                ColorUtilsCompanion(mediaSessionImplApi21IsEnabledMessage);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onPlayFromUri(Uri uri, Bundle bundle) {
                MediaSessionImplApi21 mediaSessionImplApi21IsEnabledMessage = IsEnabledMessage();
                if (mediaSessionImplApi21IsEnabledMessage == null) {
                    return;
                }
                MediaSessionCompat.IsEnabledMessageCompanion(bundle);
                IsEnabledMessageCompanion(mediaSessionImplApi21IsEnabledMessage);
                Callback.this.IsEnabledMessageCompanion(uri, bundle);
                ColorUtilsCompanion(mediaSessionImplApi21IsEnabledMessage);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onSkipToQueueItem(long j) {
                MediaSessionImplApi21 mediaSessionImplApi21IsEnabledMessage = IsEnabledMessage();
                if (mediaSessionImplApi21IsEnabledMessage == null) {
                    return;
                }
                IsEnabledMessageCompanion(mediaSessionImplApi21IsEnabledMessage);
                Callback.this.IsEnabledMessageCompanion(j);
                ColorUtilsCompanion(mediaSessionImplApi21IsEnabledMessage);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onPause() {
                MediaSessionImplApi21 mediaSessionImplApi21IsEnabledMessage = IsEnabledMessage();
                if (mediaSessionImplApi21IsEnabledMessage == null) {
                    return;
                }
                IsEnabledMessageCompanion(mediaSessionImplApi21IsEnabledMessage);
                Callback.this.ColorUtilsCompanion();
                ColorUtilsCompanion(mediaSessionImplApi21IsEnabledMessage);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onSkipToNext() {
                MediaSessionImplApi21 mediaSessionImplApi21IsEnabledMessage = IsEnabledMessage();
                if (mediaSessionImplApi21IsEnabledMessage == null) {
                    return;
                }
                IsEnabledMessageCompanion(mediaSessionImplApi21IsEnabledMessage);
                Callback.this.ToggleMessage();
                ColorUtilsCompanion(mediaSessionImplApi21IsEnabledMessage);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onSkipToPrevious() {
                MediaSessionImplApi21 mediaSessionImplApi21IsEnabledMessage = IsEnabledMessage();
                if (mediaSessionImplApi21IsEnabledMessage == null) {
                    return;
                }
                IsEnabledMessageCompanion(mediaSessionImplApi21IsEnabledMessage);
                Callback.this.Messages_gKt();
                ColorUtilsCompanion(mediaSessionImplApi21IsEnabledMessage);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onFastForward() {
                MediaSessionImplApi21 mediaSessionImplApi21IsEnabledMessage = IsEnabledMessage();
                if (mediaSessionImplApi21IsEnabledMessage == null) {
                    return;
                }
                IsEnabledMessageCompanion(mediaSessionImplApi21IsEnabledMessage);
                Callback.this.ColorUtils();
                ColorUtilsCompanion(mediaSessionImplApi21IsEnabledMessage);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onRewind() {
                MediaSessionImplApi21 mediaSessionImplApi21IsEnabledMessage = IsEnabledMessage();
                if (mediaSessionImplApi21IsEnabledMessage == null) {
                    return;
                }
                IsEnabledMessageCompanion(mediaSessionImplApi21IsEnabledMessage);
                Callback.this.IsEnabledMessage();
                ColorUtilsCompanion(mediaSessionImplApi21IsEnabledMessage);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onStop() {
                MediaSessionImplApi21 mediaSessionImplApi21IsEnabledMessage = IsEnabledMessage();
                if (mediaSessionImplApi21IsEnabledMessage == null) {
                    return;
                }
                IsEnabledMessageCompanion(mediaSessionImplApi21IsEnabledMessage);
                Callback.this.ToggleMessageCompanion();
                ColorUtilsCompanion(mediaSessionImplApi21IsEnabledMessage);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onSeekTo(long j) {
                MediaSessionImplApi21 mediaSessionImplApi21IsEnabledMessage = IsEnabledMessage();
                if (mediaSessionImplApi21IsEnabledMessage == null) {
                    return;
                }
                IsEnabledMessageCompanion(mediaSessionImplApi21IsEnabledMessage);
                Callback.this.FlutterError(j);
                ColorUtilsCompanion(mediaSessionImplApi21IsEnabledMessage);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onSetRating(Rating rating) {
                MediaSessionImplApi21 mediaSessionImplApi21IsEnabledMessage = IsEnabledMessage();
                if (mediaSessionImplApi21IsEnabledMessage == null) {
                    return;
                }
                IsEnabledMessageCompanion(mediaSessionImplApi21IsEnabledMessage);
                Callback.this.ColorUtilsCompanion(RatingCompat.ColorUtilsCompanion(rating));
                ColorUtilsCompanion(mediaSessionImplApi21IsEnabledMessage);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onCustomAction(String str, Bundle bundle) {
                MediaSessionImplApi21 mediaSessionImplApi21IsEnabledMessage = IsEnabledMessage();
                if (mediaSessionImplApi21IsEnabledMessage == null) {
                    return;
                }
                MediaSessionCompat.IsEnabledMessageCompanion(bundle);
                IsEnabledMessageCompanion(mediaSessionImplApi21IsEnabledMessage);
                try {
                    if (str.equals("android.support.v4.media.session.action.PLAY_FROM_URI")) {
                        Uri uri = (Uri) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI");
                        Bundle bundle2 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                        MediaSessionCompat.IsEnabledMessageCompanion(bundle2);
                        Callback.this.IsEnabledMessageCompanion(uri, bundle2);
                    } else if (str.equals("android.support.v4.media.session.action.PREPARE")) {
                        Callback.this.FlutterError();
                    } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                        String string = bundle.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID");
                        Bundle bundle3 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                        MediaSessionCompat.IsEnabledMessageCompanion(bundle3);
                        Callback.this.ColorUtils(string, bundle3);
                    } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                        String string2 = bundle.getString("android.support.v4.media.session.action.ARGUMENT_QUERY");
                        Bundle bundle4 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                        MediaSessionCompat.IsEnabledMessageCompanion(bundle4);
                        Callback.this.IsEnabledMessage(string2, bundle4);
                    } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                        Uri uri2 = (Uri) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI");
                        Bundle bundle5 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                        MediaSessionCompat.IsEnabledMessageCompanion(bundle5);
                        Callback.this.ColorUtilsCompanion(uri2, bundle5);
                    } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                        Callback.this.IsEnabledMessage(bundle.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED"));
                    } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                        Callback.this.IsEnabledMessageCompanion(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                    } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                        Callback.this.ColorUtilsCompanion(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                    } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                        RatingCompat ratingCompat = (RatingCompat) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_RATING");
                        Bundle bundle6 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                        MediaSessionCompat.IsEnabledMessageCompanion(bundle6);
                        Callback.this.FlutterError(ratingCompat, bundle6);
                    } else if (str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                        Callback.this.ColorUtils(bundle.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f));
                    } else {
                        Callback.this.ColorUtilsCompanion(str, bundle);
                    }
                } catch (BadParcelableException unused) {
                }
                ColorUtilsCompanion(mediaSessionImplApi21IsEnabledMessage);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onPrepare() {
                MediaSessionImplApi21 mediaSessionImplApi21IsEnabledMessage = IsEnabledMessage();
                if (mediaSessionImplApi21IsEnabledMessage == null) {
                    return;
                }
                IsEnabledMessageCompanion(mediaSessionImplApi21IsEnabledMessage);
                Callback.this.FlutterError();
                ColorUtilsCompanion(mediaSessionImplApi21IsEnabledMessage);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onPrepareFromMediaId(String str, Bundle bundle) {
                MediaSessionImplApi21 mediaSessionImplApi21IsEnabledMessage = IsEnabledMessage();
                if (mediaSessionImplApi21IsEnabledMessage == null) {
                    return;
                }
                MediaSessionCompat.IsEnabledMessageCompanion(bundle);
                IsEnabledMessageCompanion(mediaSessionImplApi21IsEnabledMessage);
                Callback.this.ColorUtils(str, bundle);
                ColorUtilsCompanion(mediaSessionImplApi21IsEnabledMessage);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onPrepareFromSearch(String str, Bundle bundle) {
                MediaSessionImplApi21 mediaSessionImplApi21IsEnabledMessage = IsEnabledMessage();
                if (mediaSessionImplApi21IsEnabledMessage == null) {
                    return;
                }
                MediaSessionCompat.IsEnabledMessageCompanion(bundle);
                IsEnabledMessageCompanion(mediaSessionImplApi21IsEnabledMessage);
                Callback.this.IsEnabledMessage(str, bundle);
                ColorUtilsCompanion(mediaSessionImplApi21IsEnabledMessage);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onPrepareFromUri(Uri uri, Bundle bundle) {
                MediaSessionImplApi21 mediaSessionImplApi21IsEnabledMessage = IsEnabledMessage();
                if (mediaSessionImplApi21IsEnabledMessage == null) {
                    return;
                }
                MediaSessionCompat.IsEnabledMessageCompanion(bundle);
                IsEnabledMessageCompanion(mediaSessionImplApi21IsEnabledMessage);
                Callback.this.ColorUtilsCompanion(uri, bundle);
                ColorUtilsCompanion(mediaSessionImplApi21IsEnabledMessage);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onSetPlaybackSpeed(float f) {
                MediaSessionImplApi21 mediaSessionImplApi21IsEnabledMessage = IsEnabledMessage();
                if (mediaSessionImplApi21IsEnabledMessage == null) {
                    return;
                }
                IsEnabledMessageCompanion(mediaSessionImplApi21IsEnabledMessage);
                Callback.this.ColorUtils(f);
                ColorUtilsCompanion(mediaSessionImplApi21IsEnabledMessage);
            }

            private void IsEnabledMessageCompanion(MediaSessionImpl mediaSessionImpl) {
                if (Build.VERSION.SDK_INT >= 28) {
                    return;
                }
                String strIsEnabledMessageCompanion = mediaSessionImpl.IsEnabledMessageCompanion();
                if (TextUtils.isEmpty(strIsEnabledMessageCompanion)) {
                    strIsEnabledMessageCompanion = "android.media.session.MediaController";
                }
                mediaSessionImpl.IsEnabledMessage(new MediaSessionManager.RemoteUserInfo(strIsEnabledMessageCompanion, -1, -1));
            }

            private void ColorUtilsCompanion(MediaSessionImpl mediaSessionImpl) {
                mediaSessionImpl.IsEnabledMessage(null);
            }

            private MediaSessionImplApi21 IsEnabledMessage() {
                MediaSessionImplApi21 mediaSessionImplApi21;
                synchronized (Callback.this.IsEnabledMessageCompanion) {
                    mediaSessionImplApi21 = (MediaSessionImplApi21) Callback.this.FlutterError.get();
                }
                if (mediaSessionImplApi21 == null || Callback.this != mediaSessionImplApi21.FlutterError()) {
                    return null;
                }
                return mediaSessionImplApi21;
            }
        }
    }

    public static final class Token implements Parcelable {
        public static final Parcelable.Creator<Token> CREATOR = new Parcelable.Creator<Token>() { // from class: android.support.v4.media.session.MediaSessionCompat.Token.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
            public Token createFromParcel(Parcel parcel) {
                return new Token(parcel.readParcelable(null));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
            public Token[] newArray(int i) {
                return new Token[i];
            }
        };
        private IMediaSession mExtraBinder;
        private final Object mInner;
        private final Object mLock;
        private VersionedParcelable mSession2Token;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        Token(Object obj) {
            this(obj, null, null);
        }

        Token(Object obj, IMediaSession iMediaSession) {
            this(obj, iMediaSession, null);
        }

        Token(Object obj, IMediaSession iMediaSession, VersionedParcelable versionedParcelable) {
            this.mLock = new Object();
            this.mInner = obj;
            this.mExtraBinder = iMediaSession;
            this.mSession2Token = versionedParcelable;
        }

        public static Token ColorUtilsCompanion(Object obj) {
            return ColorUtils(obj, null);
        }

        public static Token ColorUtils(Object obj, IMediaSession iMediaSession) {
            if (obj == null) {
                return null;
            }
            if (!(obj instanceof MediaSession.Token)) {
                throw new IllegalArgumentException("token is not a valid MediaSession.Token object");
            }
            return new Token(obj, iMediaSession);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable((Parcelable) this.mInner, i);
        }

        public final int hashCode() {
            Object obj = this.mInner;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Token)) {
                return false;
            }
            Token token = (Token) obj;
            Object obj2 = this.mInner;
            if (obj2 == null) {
                return token.mInner == null;
            }
            Object obj3 = token.mInner;
            if (obj3 == null) {
                return false;
            }
            return obj2.equals(obj3);
        }

        public final IMediaSession ColorUtils() {
            IMediaSession iMediaSession;
            synchronized (this.mLock) {
                iMediaSession = this.mExtraBinder;
            }
            return iMediaSession;
        }

        public final void FlutterError(IMediaSession iMediaSession) {
            synchronized (this.mLock) {
                this.mExtraBinder = iMediaSession;
            }
        }

        public final VersionedParcelable ColorUtilsCompanion() {
            VersionedParcelable versionedParcelable;
            synchronized (this.mLock) {
                versionedParcelable = this.mSession2Token;
            }
            return versionedParcelable;
        }

        public final void IsEnabledMessage(VersionedParcelable versionedParcelable) {
            synchronized (this.mLock) {
                this.mSession2Token = versionedParcelable;
            }
        }

        public final Object IsEnabledMessageCompanion() {
            return this.mInner;
        }
    }

    public static final class QueueItem implements Parcelable {
        public static final Parcelable.Creator<QueueItem> CREATOR = new Parcelable.Creator<QueueItem>() { // from class: android.support.v4.media.session.MediaSessionCompat.QueueItem.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
            public QueueItem createFromParcel(Parcel parcel) {
                return new QueueItem(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
            public QueueItem[] newArray(int i) {
                return new QueueItem[i];
            }
        };
        public static final int UNKNOWN_ID = -1;
        private final MediaDescriptionCompat mDescription;
        private final long mId;
        private MediaSession.QueueItem mItemFwk;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public QueueItem(MediaDescriptionCompat mediaDescriptionCompat, long j) {
            this(null, mediaDescriptionCompat, j);
        }

        private QueueItem(MediaSession.QueueItem queueItem, MediaDescriptionCompat mediaDescriptionCompat, long j) {
            if (mediaDescriptionCompat == null) {
                throw new IllegalArgumentException("Description cannot be null");
            }
            if (j == -1) {
                throw new IllegalArgumentException("Id cannot be QueueItem.UNKNOWN_ID");
            }
            this.mDescription = mediaDescriptionCompat;
            this.mId = j;
            this.mItemFwk = queueItem;
        }

        QueueItem(Parcel parcel) {
            this.mDescription = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
            this.mId = parcel.readLong();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            this.mDescription.writeToParcel(parcel, i);
            parcel.writeLong(this.mId);
        }

        public static QueueItem ColorUtils(Object obj) {
            if (obj == null) {
                return null;
            }
            MediaSession.QueueItem queueItem = (MediaSession.QueueItem) obj;
            return new QueueItem(queueItem, MediaDescriptionCompat.ColorUtils(Api21Impl.IsEnabledMessageCompanion(queueItem)), Api21Impl.IsEnabledMessage(queueItem));
        }

        public static List<QueueItem> FlutterError(List<?> list) {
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

        public final String toString() {
            StringBuilder sb = new StringBuilder("MediaSession.QueueItem {Description=");
            sb.append(this.mDescription);
            sb.append(", Id=");
            sb.append(this.mId);
            sb.append(" }");
            return sb.toString();
        }

        static class Api21Impl {
            private Api21Impl() {
            }

            static MediaDescription IsEnabledMessageCompanion(MediaSession.QueueItem queueItem) {
                return queueItem.getDescription();
            }

            static long IsEnabledMessage(MediaSession.QueueItem queueItem) {
                return queueItem.getQueueId();
            }
        }

        public final MediaDescriptionCompat IsEnabledMessage() {
            return this.mDescription;
        }
    }

    static final class ResultReceiverWrapper implements Parcelable {
        public static final Parcelable.Creator<ResultReceiverWrapper> CREATOR = new Parcelable.Creator<ResultReceiverWrapper>() { // from class: android.support.v4.media.session.MediaSessionCompat.ResultReceiverWrapper.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
            public ResultReceiverWrapper createFromParcel(Parcel parcel) {
                return new ResultReceiverWrapper(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
            public ResultReceiverWrapper[] newArray(int i) {
                return new ResultReceiverWrapper[i];
            }
        };
        ResultReceiver mResultReceiver;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public ResultReceiverWrapper(ResultReceiver resultReceiver) {
            this.mResultReceiver = resultReceiver;
        }

        ResultReceiverWrapper(Parcel parcel) {
            this.mResultReceiver = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcel);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            this.mResultReceiver.writeToParcel(parcel, i);
        }
    }

    static class MediaSessionImplBase implements MediaSessionImpl {
        int ArtificialStackFrames;
        Bundle ColorUtils;
        final RemoteCallbackList<IMediaControllerCallback> ColorUtilsCompanion;
        int CoroutineDebuggingKt;
        volatile Callback FlutterError;
        PlaybackStateCompat ICustomTabsCallback;
        final Bundle ICustomTabsCallbackDefault;
        private final Context ICustomTabsCallbackStub;
        private MessageHandler ICustomTabsCallbackStubProxy;
        private MediaSessionManager.RemoteUserInfo ICustomTabsService;
        boolean IsEnabledMessage;
        final AudioManager IsEnabledMessageCompanion;
        final Object Messages_gKt;
        int ToggleMessage;
        int ToggleMessageCompanion;
        List<QueueItem> WakelockPlusApi;
        int WakelockPlusApiCodec;
        MediaMetadataCompat WakelockPlusApiCompanion;
        PendingIntent WakelockPlusApiCompanionExternalSyntheticLambda0;
        CharSequence WakelockPlusApiCompanionExternalSyntheticLambda1;
        RegistrationCallbackHandler WakelockPlusApiCompanioncodec2;
        VolumeProviderCompat _BOUNDARY;
        int _CREATION;

        /* JADX INFO: renamed from: android.support.v4.media.session.MediaSessionCompat$MediaSessionImplBase$1, reason: invalid class name */
        class AnonymousClass1 extends VolumeProviderCompat.Callback {
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public String IsEnabledMessageCompanion() {
            return null;
        }

        void ColorUtils(int i, int i2, int i3, Object obj, Bundle bundle) {
            synchronized (this.Messages_gKt) {
                MessageHandler messageHandler = this.ICustomTabsCallbackStubProxy;
                if (messageHandler != null) {
                    Message messageObtainMessage = messageHandler.obtainMessage(i, i2, i3, obj);
                    Bundle bundle2 = new Bundle();
                    int callingUid = Binder.getCallingUid();
                    bundle2.putInt("data_calling_uid", callingUid);
                    bundle2.putString("data_calling_pkg", IsEnabledMessageCompanion(callingUid));
                    int callingPid = Binder.getCallingPid();
                    if (callingPid > 0) {
                        bundle2.putInt("data_calling_pid", callingPid);
                    } else {
                        bundle2.putInt("data_calling_pid", -1);
                    }
                    if (bundle != null) {
                        bundle2.putBundle("data_extras", bundle);
                    }
                    messageObtainMessage.setData(bundle2);
                    messageObtainMessage.sendToTarget();
                }
            }
        }

        String IsEnabledMessageCompanion(int i) {
            String nameForUid = this.ICustomTabsCallbackStub.getPackageManager().getNameForUid(i);
            return TextUtils.isEmpty(nameForUid) ? "android.media.session.MediaController" : nameForUid;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public PlaybackStateCompat ColorUtilsCompanion() {
            PlaybackStateCompat playbackStateCompat;
            synchronized (this.Messages_gKt) {
                playbackStateCompat = this.ICustomTabsCallback;
            }
            return playbackStateCompat;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public MediaSessionManager.RemoteUserInfo IsEnabledMessage() {
            MediaSessionManager.RemoteUserInfo remoteUserInfo;
            synchronized (this.Messages_gKt) {
                remoteUserInfo = this.ICustomTabsService;
            }
            return remoteUserInfo;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void IsEnabledMessage(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
            synchronized (this.Messages_gKt) {
                this.ICustomTabsService = remoteUserInfo;
            }
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public Callback FlutterError() {
            Callback callback;
            synchronized (this.Messages_gKt) {
                callback = this.FlutterError;
            }
            return callback;
        }

        void ColorUtilsCompanion(int i, int i2) {
            if (this.CoroutineDebuggingKt != 2) {
                this.IsEnabledMessageCompanion.adjustStreamVolume(this.ToggleMessageCompanion, i, i2);
                return;
            }
            VolumeProviderCompat volumeProviderCompat = this._BOUNDARY;
            if (volumeProviderCompat != null) {
                volumeProviderCompat.ColorUtilsCompanion(i);
            }
        }

        void IsEnabledMessageCompanion(int i, int i2) {
            if (this.CoroutineDebuggingKt != 2) {
                this.IsEnabledMessageCompanion.setStreamVolume(this.ToggleMessageCompanion, i, i2);
                return;
            }
            VolumeProviderCompat volumeProviderCompat = this._BOUNDARY;
            if (volumeProviderCompat != null) {
                volumeProviderCompat.ColorUtils(i);
            }
        }

        static class MediaSessionStub extends IMediaSession.Stub {
            private final String ColorUtilsCompanion;
            private final AtomicReference<MediaSessionImplBase> FlutterError;
            private final String IsEnabledMessageCompanion;

            @Override // android.support.v4.media.session.IMediaSession
            public boolean CoroutineDebuggingKt() {
                return false;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void FlutterError(boolean z) {
            }

            @Override // android.support.v4.media.session.IMediaSession
            public boolean _CREATION() {
                return true;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void IsEnabledMessage(String str, Bundle bundle, ResultReceiverWrapper resultReceiverWrapper) {
                IsEnabledMessageCompanion(1, new Command(str, bundle, resultReceiverWrapper == null ? null : resultReceiverWrapper.mResultReceiver));
            }

            @Override // android.support.v4.media.session.IMediaSession
            public boolean ColorUtils(KeyEvent keyEvent) {
                IsEnabledMessageCompanion(21, keyEvent);
                return true;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void IsEnabledMessageCompanion(IMediaControllerCallback iMediaControllerCallback) {
                MediaSessionImplBase mediaSessionImplBase = this.FlutterError.get();
                if (mediaSessionImplBase == null) {
                    try {
                        iMediaControllerCallback.ColorUtilsCompanion();
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                int callingPid = Binder.getCallingPid();
                int callingUid = Binder.getCallingUid();
                mediaSessionImplBase.ColorUtilsCompanion.register(iMediaControllerCallback, new MediaSessionManager.RemoteUserInfo(mediaSessionImplBase.IsEnabledMessageCompanion(callingUid), callingPid, callingUid));
                synchronized (mediaSessionImplBase.Messages_gKt) {
                    if (mediaSessionImplBase.WakelockPlusApiCompanioncodec2 != null) {
                        mediaSessionImplBase.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion(callingPid, callingUid);
                    }
                }
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void IsEnabledMessage(IMediaControllerCallback iMediaControllerCallback) {
                MediaSessionImplBase mediaSessionImplBase = this.FlutterError.get();
                if (mediaSessionImplBase == null) {
                    return;
                }
                mediaSessionImplBase.ColorUtilsCompanion.unregister(iMediaControllerCallback);
                int callingPid = Binder.getCallingPid();
                int callingUid = Binder.getCallingUid();
                synchronized (mediaSessionImplBase.Messages_gKt) {
                    if (mediaSessionImplBase.WakelockPlusApiCompanioncodec2 != null) {
                        mediaSessionImplBase.WakelockPlusApiCompanioncodec2.ColorUtils(callingPid, callingUid);
                    }
                }
            }

            @Override // android.support.v4.media.session.IMediaSession
            public Bundle WakelockPlusApiCompanioncodec2() {
                MediaSessionImplBase mediaSessionImplBase = this.FlutterError.get();
                if (mediaSessionImplBase == null || mediaSessionImplBase.ICustomTabsCallbackDefault == null) {
                    return null;
                }
                return new Bundle(mediaSessionImplBase.ICustomTabsCallbackDefault);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public PendingIntent ColorUtils() {
                PendingIntent pendingIntent;
                MediaSessionImplBase mediaSessionImplBase = this.FlutterError.get();
                if (mediaSessionImplBase == null) {
                    return null;
                }
                synchronized (mediaSessionImplBase.Messages_gKt) {
                    pendingIntent = mediaSessionImplBase.WakelockPlusApiCompanionExternalSyntheticLambda0;
                }
                return pendingIntent;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public long IsEnabledMessage() {
                long j;
                MediaSessionImplBase mediaSessionImplBase = this.FlutterError.get();
                if (mediaSessionImplBase == null) {
                    return 0L;
                }
                synchronized (mediaSessionImplBase.Messages_gKt) {
                    j = mediaSessionImplBase.ToggleMessage;
                }
                return j;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public ParcelableVolumeInfo WakelockPlusApiCompanionExternalSyntheticLambda1() {
                int streamVolume;
                int i;
                ParcelableVolumeInfo parcelableVolumeInfo;
                MediaSessionImplBase mediaSessionImplBase = this.FlutterError.get();
                if (mediaSessionImplBase == null) {
                    return null;
                }
                synchronized (mediaSessionImplBase.Messages_gKt) {
                    int i2 = mediaSessionImplBase.CoroutineDebuggingKt;
                    int i3 = mediaSessionImplBase.ToggleMessageCompanion;
                    VolumeProviderCompat volumeProviderCompat = mediaSessionImplBase._BOUNDARY;
                    int i4 = 2;
                    if (i2 == 2) {
                        int iColorUtils = volumeProviderCompat.ColorUtils();
                        int iIsEnabledMessageCompanion = volumeProviderCompat.IsEnabledMessageCompanion();
                        streamVolume = volumeProviderCompat.IsEnabledMessage();
                        i = iIsEnabledMessageCompanion;
                        i4 = iColorUtils;
                    } else {
                        int streamMaxVolume = mediaSessionImplBase.IsEnabledMessageCompanion.getStreamMaxVolume(i3);
                        streamVolume = mediaSessionImplBase.IsEnabledMessageCompanion.getStreamVolume(i3);
                        i = streamMaxVolume;
                    }
                    parcelableVolumeInfo = new ParcelableVolumeInfo(i2, i3, i4, i, streamVolume);
                }
                return parcelableVolumeInfo;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void FlutterError(int i, int i2, String str) {
                MediaSessionImplBase mediaSessionImplBase = this.FlutterError.get();
                if (mediaSessionImplBase != null) {
                    mediaSessionImplBase.ColorUtilsCompanion(i, i2);
                }
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void ColorUtils(int i, int i2, String str) {
                MediaSessionImplBase mediaSessionImplBase = this.FlutterError.get();
                if (mediaSessionImplBase != null) {
                    mediaSessionImplBase.IsEnabledMessageCompanion(i, i2);
                }
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void ICustomTabsCallbackStub() throws RemoteException {
                IsEnabledMessageCompanion(3);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void IsEnabledMessageCompanion(String str, Bundle bundle) {
                ColorUtils(4, str, bundle);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void FlutterError(String str, Bundle bundle) {
                ColorUtils(5, str, bundle);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void ColorUtils(Uri uri, Bundle bundle) {
                ColorUtils(6, uri, bundle);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void ICustomTabsCallback_Parcel() throws RemoteException {
                IsEnabledMessageCompanion(7);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void ColorUtilsCompanion(String str, Bundle bundle) {
                ColorUtils(8, str, bundle);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void ColorUtils(String str, Bundle bundle) {
                ColorUtils(9, str, bundle);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void IsEnabledMessage(Uri uri, Bundle bundle) {
                ColorUtils(10, uri, bundle);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void ColorUtilsCompanion(long j) {
                IsEnabledMessageCompanion(11, Long.valueOf(j));
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void ICustomTabsCallbackDefault() {
                IsEnabledMessageCompanion(12);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void ICustomTabsCallbackStubProxy() {
                IsEnabledMessageCompanion(13);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void _BOUNDARY() {
                IsEnabledMessageCompanion(14);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void ICustomTabsService() {
                IsEnabledMessageCompanion(15);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void ColorUtilsCompanion() {
                IsEnabledMessageCompanion(16);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void ICustomTabsServiceDefault() {
                IsEnabledMessageCompanion(17);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void IsEnabledMessage(long j) {
                IsEnabledMessageCompanion(18, Long.valueOf(j));
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void IsEnabledMessageCompanion(RatingCompat ratingCompat) {
                IsEnabledMessageCompanion(19, ratingCompat);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void ColorUtilsCompanion(RatingCompat ratingCompat, Bundle bundle) {
                ColorUtils(31, ratingCompat, bundle);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void IsEnabledMessage(float f) {
                IsEnabledMessageCompanion(32, Float.valueOf(f));
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void IsEnabledMessageCompanion(boolean z) {
                IsEnabledMessageCompanion(29, Boolean.valueOf(z));
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void ColorUtilsCompanion(int i) {
                ColorUtilsCompanion(23, i);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void FlutterError(int i) {
                ColorUtilsCompanion(30, i);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void IsEnabledMessage(String str, Bundle bundle) throws RemoteException {
                ColorUtils(20, str, bundle);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public MediaMetadataCompat FlutterError() {
                MediaSessionImplBase mediaSessionImplBase = this.FlutterError.get();
                if (mediaSessionImplBase != null) {
                    return mediaSessionImplBase.WakelockPlusApiCompanion;
                }
                return null;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public PlaybackStateCompat ToggleMessage() {
                PlaybackStateCompat playbackStateCompat;
                MediaMetadataCompat mediaMetadataCompat;
                MediaSessionImplBase mediaSessionImplBase = this.FlutterError.get();
                if (mediaSessionImplBase == null) {
                    return null;
                }
                synchronized (mediaSessionImplBase.Messages_gKt) {
                    playbackStateCompat = mediaSessionImplBase.ICustomTabsCallback;
                    mediaMetadataCompat = mediaSessionImplBase.WakelockPlusApiCompanion;
                }
                return MediaSessionCompat.ColorUtils(playbackStateCompat, mediaMetadataCompat);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public List<QueueItem> Messages_gKt() {
                List<QueueItem> list;
                MediaSessionImplBase mediaSessionImplBase = this.FlutterError.get();
                if (mediaSessionImplBase == null) {
                    return null;
                }
                synchronized (mediaSessionImplBase.Messages_gKt) {
                    list = mediaSessionImplBase.WakelockPlusApi;
                }
                return list;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void ColorUtilsCompanion(MediaDescriptionCompat mediaDescriptionCompat) {
                IsEnabledMessageCompanion(25, mediaDescriptionCompat);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void ColorUtils(MediaDescriptionCompat mediaDescriptionCompat, int i) {
                IsEnabledMessage(26, mediaDescriptionCompat, i, null);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void IsEnabledMessage(MediaDescriptionCompat mediaDescriptionCompat) {
                IsEnabledMessageCompanion(27, mediaDescriptionCompat);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void IsEnabledMessage(int i) {
                ColorUtilsCompanion(28, i);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public CharSequence WakelockPlusApiCompanion() {
                MediaSessionImplBase mediaSessionImplBase = this.FlutterError.get();
                if (mediaSessionImplBase != null) {
                    return mediaSessionImplBase.WakelockPlusApiCompanionExternalSyntheticLambda1;
                }
                return null;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public Bundle IsEnabledMessageCompanion() {
                Bundle bundle;
                MediaSessionImplBase mediaSessionImplBase = this.FlutterError.get();
                if (mediaSessionImplBase == null) {
                    return null;
                }
                synchronized (mediaSessionImplBase.Messages_gKt) {
                    bundle = mediaSessionImplBase.ColorUtils;
                }
                return bundle;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public int WakelockPlusApi() {
                MediaSessionImplBase mediaSessionImplBase = this.FlutterError.get();
                if (mediaSessionImplBase != null) {
                    return mediaSessionImplBase.ArtificialStackFrames;
                }
                return 0;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public boolean ICustomTabsCallback() {
                MediaSessionImplBase mediaSessionImplBase = this.FlutterError.get();
                return mediaSessionImplBase != null && mediaSessionImplBase.IsEnabledMessage;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public int WakelockPlusApiCompanionExternalSyntheticLambda0() {
                MediaSessionImplBase mediaSessionImplBase = this.FlutterError.get();
                if (mediaSessionImplBase != null) {
                    return mediaSessionImplBase.WakelockPlusApiCodec;
                }
                return -1;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public int ArtificialStackFrames() {
                MediaSessionImplBase mediaSessionImplBase = this.FlutterError.get();
                if (mediaSessionImplBase != null) {
                    return mediaSessionImplBase._CREATION;
                }
                return -1;
            }

            void IsEnabledMessageCompanion(int i) {
                IsEnabledMessage(i, null, 0, null);
            }

            void ColorUtilsCompanion(int i, int i2) {
                IsEnabledMessage(i, null, i2, null);
            }

            void IsEnabledMessageCompanion(int i, Object obj) {
                IsEnabledMessage(i, obj, 0, null);
            }

            void ColorUtils(int i, Object obj, Bundle bundle) {
                IsEnabledMessage(i, obj, 0, bundle);
            }

            void IsEnabledMessage(int i, Object obj, int i2, Bundle bundle) {
                MediaSessionImplBase mediaSessionImplBase = this.FlutterError.get();
                if (mediaSessionImplBase != null) {
                    mediaSessionImplBase.ColorUtils(i, i2, 0, obj, bundle);
                }
            }

            @Override // android.support.v4.media.session.IMediaSession
            public String WakelockPlusApiCodec() {
                return this.IsEnabledMessageCompanion;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public String ToggleMessageCompanion() {
                return this.ColorUtilsCompanion;
            }
        }

        static final class Command {
            public final String ColorUtils;
            public final Bundle FlutterError;
            public final ResultReceiver IsEnabledMessage;

            public Command(String str, Bundle bundle, ResultReceiver resultReceiver) {
                this.ColorUtils = str;
                this.FlutterError = bundle;
                this.IsEnabledMessage = resultReceiver;
            }
        }

        class MessageHandler extends Handler {
            final /* synthetic */ MediaSessionImplBase ColorUtilsCompanion;

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                Callback callback = this.ColorUtilsCompanion.FlutterError;
                if (callback == null) {
                    return;
                }
                Bundle data = message.getData();
                MediaSessionCompat.IsEnabledMessageCompanion(data);
                this.ColorUtilsCompanion.IsEnabledMessage(new MediaSessionManager.RemoteUserInfo(data.getString("data_calling_pkg"), data.getInt("data_calling_pid"), data.getInt("data_calling_uid")));
                Bundle bundle = data.getBundle("data_extras");
                MediaSessionCompat.IsEnabledMessageCompanion(bundle);
                try {
                    switch (message.what) {
                        case 1:
                            Command command = (Command) message.obj;
                            callback.ColorUtils(command.ColorUtils, command.FlutterError, command.IsEnabledMessage);
                            break;
                        case 2:
                            this.ColorUtilsCompanion.ColorUtilsCompanion(message.arg1, 0);
                            break;
                        case 3:
                            callback.FlutterError();
                            break;
                        case 4:
                            callback.ColorUtils((String) message.obj, bundle);
                            break;
                        case 5:
                            callback.IsEnabledMessage((String) message.obj, bundle);
                            break;
                        case 6:
                            callback.ColorUtilsCompanion((Uri) message.obj, bundle);
                            break;
                        case 7:
                            callback.IsEnabledMessageCompanion();
                            break;
                        case 8:
                            callback.IsEnabledMessageCompanion((String) message.obj, bundle);
                            break;
                        case 9:
                            callback.FlutterError((String) message.obj, bundle);
                            break;
                        case 10:
                            callback.IsEnabledMessageCompanion((Uri) message.obj, bundle);
                            break;
                        case 11:
                            callback.IsEnabledMessageCompanion(((Long) message.obj).longValue());
                            break;
                        case 12:
                            callback.ColorUtilsCompanion();
                            break;
                        case 13:
                            callback.ToggleMessageCompanion();
                            break;
                        case 14:
                            callback.ToggleMessage();
                            break;
                        case 15:
                            callback.Messages_gKt();
                            break;
                        case 16:
                            callback.ColorUtils();
                            break;
                        case 17:
                            callback.IsEnabledMessage();
                            break;
                        case 18:
                            callback.FlutterError(((Long) message.obj).longValue());
                            break;
                        case 19:
                            callback.ColorUtilsCompanion((RatingCompat) message.obj);
                            break;
                        case 20:
                            callback.ColorUtilsCompanion((String) message.obj, bundle);
                            break;
                        case 21:
                            KeyEvent keyEvent = (KeyEvent) message.obj;
                            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
                            intent.putExtra("android.intent.extra.KEY_EVENT", keyEvent);
                            if (!callback.IsEnabledMessageCompanion(intent)) {
                                FlutterError(keyEvent, callback);
                            }
                            break;
                        case 22:
                            this.ColorUtilsCompanion.IsEnabledMessageCompanion(message.arg1, 0);
                            break;
                        case 23:
                            callback.IsEnabledMessageCompanion(message.arg1);
                            break;
                        case 25:
                            callback.ColorUtils((MediaDescriptionCompat) message.obj);
                            break;
                        case 26:
                            callback.FlutterError((MediaDescriptionCompat) message.obj, message.arg1);
                            break;
                        case 27:
                            callback.IsEnabledMessageCompanion((MediaDescriptionCompat) message.obj);
                            break;
                        case 28:
                            if (this.ColorUtilsCompanion.WakelockPlusApi != null) {
                                QueueItem queueItem = (message.arg1 < 0 || message.arg1 >= this.ColorUtilsCompanion.WakelockPlusApi.size()) ? null : this.ColorUtilsCompanion.WakelockPlusApi.get(message.arg1);
                                if (queueItem != null) {
                                    callback.IsEnabledMessageCompanion(queueItem.IsEnabledMessage());
                                }
                            }
                            break;
                        case 29:
                            callback.IsEnabledMessage(((Boolean) message.obj).booleanValue());
                            break;
                        case 30:
                            callback.ColorUtilsCompanion(message.arg1);
                            break;
                        case 31:
                            callback.FlutterError((RatingCompat) message.obj, bundle);
                            break;
                        case 32:
                            callback.ColorUtils(((Float) message.obj).floatValue());
                            break;
                    }
                } finally {
                    this.ColorUtilsCompanion.IsEnabledMessage(null);
                }
            }

            private void FlutterError(KeyEvent keyEvent, Callback callback) {
                if (keyEvent == null || keyEvent.getAction() != 0) {
                    return;
                }
                long jFlutterError = this.ColorUtilsCompanion.ICustomTabsCallback == null ? 0L : this.ColorUtilsCompanion.ICustomTabsCallback.FlutterError();
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 79) {
                    if (keyCode == 126) {
                        if ((jFlutterError & 4) != 0) {
                            callback.IsEnabledMessageCompanion();
                            return;
                        }
                        return;
                    }
                    if (keyCode == 127) {
                        if ((jFlutterError & 2) != 0) {
                            callback.ColorUtilsCompanion();
                            return;
                        }
                        return;
                    }
                    switch (keyCode) {
                        case 86:
                            if ((jFlutterError & 1) != 0) {
                                callback.ToggleMessageCompanion();
                            }
                            break;
                        case 87:
                            if ((jFlutterError & 32) != 0) {
                                callback.ToggleMessage();
                            }
                            break;
                        case 88:
                            if ((jFlutterError & 16) != 0) {
                                callback.Messages_gKt();
                            }
                            break;
                        case 89:
                            if ((jFlutterError & 8) != 0) {
                                callback.IsEnabledMessage();
                            }
                            break;
                        case 90:
                            if ((jFlutterError & 64) != 0) {
                                callback.ColorUtils();
                            }
                            break;
                    }
                }
            }
        }
    }

    static class MediaSessionImplApi18 extends MediaSessionImplBase {

        /* JADX INFO: renamed from: android.support.v4.media.session.MediaSessionCompat$MediaSessionImplApi18$1, reason: invalid class name */
        class AnonymousClass1 implements RemoteControlClient.OnPlaybackPositionUpdateListener {
            final /* synthetic */ MediaSessionImplApi18 FlutterError;

            @Override // android.media.RemoteControlClient.OnPlaybackPositionUpdateListener
            public void onPlaybackPositionUpdate(long j) {
                this.FlutterError.ColorUtils(18, -1, -1, Long.valueOf(j), null);
            }
        }
    }

    static class MediaSessionImplApi19 extends MediaSessionImplApi18 {

        /* JADX INFO: renamed from: android.support.v4.media.session.MediaSessionCompat$MediaSessionImplApi19$1, reason: invalid class name */
        class AnonymousClass1 implements RemoteControlClient.OnMetadataUpdateListener {
            final /* synthetic */ MediaSessionImplApi19 FlutterError;

            @Override // android.media.RemoteControlClient.OnMetadataUpdateListener
            public void onMetadataUpdate(int i, Object obj) {
                if (i == 268435457 && (obj instanceof Rating)) {
                    this.FlutterError.ColorUtils(19, -1, -1, RatingCompat.ColorUtilsCompanion(obj), null);
                }
            }
        }
    }

    static class MediaSessionImplApi21 implements MediaSessionImpl {
        Bundle ArtificialStackFrames;
        MediaMetadataCompat ColorUtils;
        Callback ColorUtilsCompanion;
        final Object FlutterError;
        final RemoteCallbackList<IMediaControllerCallback> IsEnabledMessage;
        boolean IsEnabledMessageCompanion;
        RegistrationCallbackHandler Messages_gKt;
        PlaybackStateCompat ToggleMessage;
        MediaSessionManager.RemoteUserInfo ToggleMessageCompanion;
        int WakelockPlusApi;
        int WakelockPlusApiCodec;
        List<QueueItem> WakelockPlusApiCompanion;
        int WakelockPlusApiCompanionExternalSyntheticLambda0;
        final Token WakelockPlusApiCompanionExternalSyntheticLambda1;
        final MediaSession WakelockPlusApiCompanioncodec2;

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void IsEnabledMessage(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
            synchronized (this.FlutterError) {
                this.ToggleMessageCompanion = remoteUserInfo;
            }
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public String IsEnabledMessageCompanion() {
            if (Build.VERSION.SDK_INT < 24) {
                return null;
            }
            try {
                return (String) this.WakelockPlusApiCompanioncodec2.getClass().getMethod("getCallingPackage", new Class[0]).invoke(this.WakelockPlusApiCompanioncodec2, new Object[0]);
            } catch (Exception unused) {
                return null;
            }
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public MediaSessionManager.RemoteUserInfo IsEnabledMessage() {
            MediaSessionManager.RemoteUserInfo remoteUserInfo;
            synchronized (this.FlutterError) {
                remoteUserInfo = this.ToggleMessageCompanion;
            }
            return remoteUserInfo;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public Callback FlutterError() {
            Callback callback;
            synchronized (this.FlutterError) {
                callback = this.ColorUtilsCompanion;
            }
            return callback;
        }

        static class ExtraSession extends IMediaSession.Stub {
            private final AtomicReference<MediaSessionImplApi21> IsEnabledMessageCompanion;

            @Override // android.support.v4.media.session.IMediaSession
            public boolean CoroutineDebuggingKt() {
                return false;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void FlutterError(boolean z) {
            }

            @Override // android.support.v4.media.session.IMediaSession
            public List<QueueItem> Messages_gKt() {
                return null;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void IsEnabledMessage(String str, Bundle bundle, ResultReceiverWrapper resultReceiverWrapper) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public boolean ColorUtils(KeyEvent keyEvent) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void IsEnabledMessageCompanion(IMediaControllerCallback iMediaControllerCallback) {
                MediaSessionImplApi21 mediaSessionImplApi21 = this.IsEnabledMessageCompanion.get();
                if (mediaSessionImplApi21 == null) {
                    return;
                }
                int callingPid = Binder.getCallingPid();
                int callingUid = Binder.getCallingUid();
                mediaSessionImplApi21.IsEnabledMessage.register(iMediaControllerCallback, new MediaSessionManager.RemoteUserInfo("android.media.session.MediaController", callingPid, callingUid));
                synchronized (mediaSessionImplApi21.FlutterError) {
                    if (mediaSessionImplApi21.Messages_gKt != null) {
                        mediaSessionImplApi21.Messages_gKt.ColorUtilsCompanion(callingPid, callingUid);
                    }
                }
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void IsEnabledMessage(IMediaControllerCallback iMediaControllerCallback) {
                MediaSessionImplApi21 mediaSessionImplApi21 = this.IsEnabledMessageCompanion.get();
                if (mediaSessionImplApi21 == null) {
                    return;
                }
                mediaSessionImplApi21.IsEnabledMessage.unregister(iMediaControllerCallback);
                int callingPid = Binder.getCallingPid();
                int callingUid = Binder.getCallingUid();
                synchronized (mediaSessionImplApi21.FlutterError) {
                    if (mediaSessionImplApi21.Messages_gKt != null) {
                        mediaSessionImplApi21.Messages_gKt.ColorUtils(callingPid, callingUid);
                    }
                }
            }

            @Override // android.support.v4.media.session.IMediaSession
            public String ToggleMessageCompanion() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public Bundle WakelockPlusApiCompanioncodec2() {
                MediaSessionImplApi21 mediaSessionImplApi21 = this.IsEnabledMessageCompanion.get();
                if (mediaSessionImplApi21.ArtificialStackFrames == null) {
                    return null;
                }
                return new Bundle(mediaSessionImplApi21.ArtificialStackFrames);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public String WakelockPlusApiCodec() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public PendingIntent ColorUtils() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public long IsEnabledMessage() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public ParcelableVolumeInfo WakelockPlusApiCompanionExternalSyntheticLambda1() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void FlutterError(int i, int i2, String str) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void ColorUtils(int i, int i2, String str) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void ICustomTabsCallbackStub() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void IsEnabledMessageCompanion(String str, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void FlutterError(String str, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void ColorUtils(Uri uri, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void ICustomTabsCallback_Parcel() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void ColorUtilsCompanion(String str, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void ColorUtils(String str, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void IsEnabledMessage(Uri uri, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void ColorUtilsCompanion(long j) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void ICustomTabsCallbackDefault() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void ICustomTabsCallbackStubProxy() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void _BOUNDARY() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void ICustomTabsService() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void ColorUtilsCompanion() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void ICustomTabsServiceDefault() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void IsEnabledMessage(long j) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void IsEnabledMessageCompanion(RatingCompat ratingCompat) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void ColorUtilsCompanion(RatingCompat ratingCompat, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void IsEnabledMessage(float f) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void IsEnabledMessageCompanion(boolean z) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void ColorUtilsCompanion(int i) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void FlutterError(int i) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void IsEnabledMessage(String str, Bundle bundle) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public MediaMetadataCompat FlutterError() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public PlaybackStateCompat ToggleMessage() {
                MediaSessionImplApi21 mediaSessionImplApi21 = this.IsEnabledMessageCompanion.get();
                if (mediaSessionImplApi21 != null) {
                    return MediaSessionCompat.ColorUtils(mediaSessionImplApi21.ToggleMessage, mediaSessionImplApi21.ColorUtils);
                }
                return null;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void ColorUtilsCompanion(MediaDescriptionCompat mediaDescriptionCompat) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void ColorUtils(MediaDescriptionCompat mediaDescriptionCompat, int i) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void IsEnabledMessage(MediaDescriptionCompat mediaDescriptionCompat) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void IsEnabledMessage(int i) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public CharSequence WakelockPlusApiCompanion() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public Bundle IsEnabledMessageCompanion() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public int WakelockPlusApi() {
                MediaSessionImplApi21 mediaSessionImplApi21 = this.IsEnabledMessageCompanion.get();
                if (mediaSessionImplApi21 != null) {
                    return mediaSessionImplApi21.WakelockPlusApi;
                }
                return 0;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public boolean ICustomTabsCallback() {
                MediaSessionImplApi21 mediaSessionImplApi21 = this.IsEnabledMessageCompanion.get();
                return mediaSessionImplApi21 != null && mediaSessionImplApi21.IsEnabledMessageCompanion;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public int WakelockPlusApiCompanionExternalSyntheticLambda0() {
                MediaSessionImplApi21 mediaSessionImplApi21 = this.IsEnabledMessageCompanion.get();
                if (mediaSessionImplApi21 != null) {
                    return mediaSessionImplApi21.WakelockPlusApiCompanionExternalSyntheticLambda0;
                }
                return -1;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public int ArtificialStackFrames() {
                MediaSessionImplApi21 mediaSessionImplApi21 = this.IsEnabledMessageCompanion.get();
                if (mediaSessionImplApi21 != null) {
                    return mediaSessionImplApi21.WakelockPlusApiCodec;
                }
                return -1;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public boolean _CREATION() {
                throw new AssertionError();
            }
        }

        public Token ColorUtils() {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public PlaybackStateCompat ColorUtilsCompanion() {
            return this.ToggleMessage;
        }
    }

    static class MediaSessionImplApi28 extends MediaSessionImplApi22 {
        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImplApi21, android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public void IsEnabledMessage(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.MediaSessionImplApi21, android.support.v4.media.session.MediaSessionCompat.MediaSessionImpl
        public final MediaSessionManager.RemoteUserInfo IsEnabledMessage() {
            return new MediaSessionManager.RemoteUserInfo(this.WakelockPlusApiCompanioncodec2.getCurrentControllerInfo());
        }
    }

    static final class RegistrationCallbackHandler extends Handler {
        private final RegistrationCallback ColorUtilsCompanion;

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            super.handleMessage(message);
            int i = message.what;
            if (i == 1001) {
                this.ColorUtilsCompanion.IsEnabledMessage(message.arg1, message.arg2);
            } else if (i == 1002) {
                this.ColorUtilsCompanion.IsEnabledMessageCompanion(message.arg1, message.arg2);
            }
        }

        public final void ColorUtilsCompanion(int i, int i2) {
            obtainMessage(1001, i, i2).sendToTarget();
        }

        public final void ColorUtils(int i, int i2) {
            obtainMessage(1002, i, i2).sendToTarget();
        }
    }
}
