package android.support.v4.media.session;

import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class PlaybackStateCompat implements Parcelable {
    public static final long ACTION_FAST_FORWARD = 64;
    public static final long ACTION_PAUSE = 2;
    public static final long ACTION_PLAY = 4;
    public static final long ACTION_PLAY_FROM_MEDIA_ID = 1024;
    public static final long ACTION_PLAY_FROM_SEARCH = 2048;
    public static final long ACTION_PLAY_FROM_URI = 8192;
    public static final long ACTION_PLAY_PAUSE = 512;
    public static final long ACTION_PREPARE = 16384;
    public static final long ACTION_PREPARE_FROM_MEDIA_ID = 32768;
    public static final long ACTION_PREPARE_FROM_SEARCH = 65536;
    public static final long ACTION_PREPARE_FROM_URI = 131072;
    public static final long ACTION_REWIND = 8;
    public static final long ACTION_SEEK_TO = 256;
    public static final long ACTION_SET_CAPTIONING_ENABLED = 1048576;
    public static final long ACTION_SET_PLAYBACK_SPEED = 4194304;
    public static final long ACTION_SET_RATING = 128;
    public static final long ACTION_SET_REPEAT_MODE = 262144;
    public static final long ACTION_SET_SHUFFLE_MODE = 2097152;

    @Deprecated
    public static final long ACTION_SET_SHUFFLE_MODE_ENABLED = 524288;
    public static final long ACTION_SKIP_TO_NEXT = 32;
    public static final long ACTION_SKIP_TO_PREVIOUS = 16;
    public static final long ACTION_SKIP_TO_QUEUE_ITEM = 4096;
    public static final long ACTION_STOP = 1;
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new Parcelable.Creator<PlaybackStateCompat>() { // from class: android.support.v4.media.session.PlaybackStateCompat.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
        public PlaybackStateCompat createFromParcel(Parcel parcel) {
            return new PlaybackStateCompat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
        public PlaybackStateCompat[] newArray(int i) {
            return new PlaybackStateCompat[i];
        }
    };
    public static final int ERROR_CODE_ACTION_ABORTED = 10;
    public static final int ERROR_CODE_APP_ERROR = 1;
    public static final int ERROR_CODE_AUTHENTICATION_EXPIRED = 3;
    public static final int ERROR_CODE_CONCURRENT_STREAM_LIMIT = 5;
    public static final int ERROR_CODE_CONTENT_ALREADY_PLAYING = 8;
    public static final int ERROR_CODE_END_OF_QUEUE = 11;
    public static final int ERROR_CODE_NOT_AVAILABLE_IN_REGION = 7;
    public static final int ERROR_CODE_NOT_SUPPORTED = 2;
    public static final int ERROR_CODE_PARENTAL_CONTROL_RESTRICTED = 6;
    public static final int ERROR_CODE_PREMIUM_ACCOUNT_REQUIRED = 4;
    public static final int ERROR_CODE_SKIP_LIMIT_REACHED = 9;
    public static final int ERROR_CODE_UNKNOWN_ERROR = 0;
    private static final int KEYCODE_MEDIA_PAUSE = 127;
    private static final int KEYCODE_MEDIA_PLAY = 126;
    public static final long PLAYBACK_POSITION_UNKNOWN = -1;
    public static final int REPEAT_MODE_ALL = 2;
    public static final int REPEAT_MODE_GROUP = 3;
    public static final int REPEAT_MODE_INVALID = -1;
    public static final int REPEAT_MODE_NONE = 0;
    public static final int REPEAT_MODE_ONE = 1;
    public static final int SHUFFLE_MODE_ALL = 1;
    public static final int SHUFFLE_MODE_GROUP = 2;
    public static final int SHUFFLE_MODE_INVALID = -1;
    public static final int SHUFFLE_MODE_NONE = 0;
    public static final int STATE_BUFFERING = 6;
    public static final int STATE_CONNECTING = 8;
    public static final int STATE_ERROR = 7;
    public static final int STATE_FAST_FORWARDING = 4;
    public static final int STATE_NONE = 0;
    public static final int STATE_PAUSED = 2;
    public static final int STATE_PLAYING = 3;
    public static final int STATE_REWINDING = 5;
    public static final int STATE_SKIPPING_TO_NEXT = 10;
    public static final int STATE_SKIPPING_TO_PREVIOUS = 9;
    public static final int STATE_SKIPPING_TO_QUEUE_ITEM = 11;
    public static final int STATE_STOPPED = 1;
    final long mActions;
    final long mActiveItemId;
    final long mBufferedPosition;
    List<CustomAction> mCustomActions;
    final int mErrorCode;
    final CharSequence mErrorMessage;
    final Bundle mExtras;
    final long mPosition;
    final float mSpeed;
    final int mState;
    private PlaybackState mStateFwk;
    final long mUpdateTime;

    /* JADX INFO: loaded from: classes2.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface Actions {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface MediaKeyAction {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface RepeatMode {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface ShuffleMode {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface State {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    PlaybackStateCompat(int i, long j, long j2, float f, long j3, int i2, CharSequence charSequence, long j4, List<CustomAction> list, long j5, Bundle bundle) {
        this.mState = i;
        this.mPosition = j;
        this.mBufferedPosition = j2;
        this.mSpeed = f;
        this.mActions = j3;
        this.mErrorCode = i2;
        this.mErrorMessage = charSequence;
        this.mUpdateTime = j4;
        this.mCustomActions = new ArrayList(list);
        this.mActiveItemId = j5;
        this.mExtras = bundle;
    }

    PlaybackStateCompat(Parcel parcel) {
        this.mState = parcel.readInt();
        this.mPosition = parcel.readLong();
        this.mSpeed = parcel.readFloat();
        this.mUpdateTime = parcel.readLong();
        this.mBufferedPosition = parcel.readLong();
        this.mActions = parcel.readLong();
        this.mErrorMessage = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.mCustomActions = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.mActiveItemId = parcel.readLong();
        this.mExtras = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        this.mErrorCode = parcel.readInt();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaybackState {state=");
        sb.append(this.mState);
        sb.append(", position=");
        sb.append(this.mPosition);
        sb.append(", buffered position=");
        sb.append(this.mBufferedPosition);
        sb.append(", speed=");
        sb.append(this.mSpeed);
        sb.append(", updated=");
        sb.append(this.mUpdateTime);
        sb.append(", actions=");
        sb.append(this.mActions);
        sb.append(", error code=");
        sb.append(this.mErrorCode);
        sb.append(", error message=");
        sb.append(this.mErrorMessage);
        sb.append(", custom actions=");
        sb.append(this.mCustomActions);
        sb.append(", active item id=");
        sb.append(this.mActiveItemId);
        sb.append("}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mState);
        parcel.writeLong(this.mPosition);
        parcel.writeFloat(this.mSpeed);
        parcel.writeLong(this.mUpdateTime);
        parcel.writeLong(this.mBufferedPosition);
        parcel.writeLong(this.mActions);
        TextUtils.writeToParcel(this.mErrorMessage, parcel, i);
        parcel.writeTypedList(this.mCustomActions);
        parcel.writeLong(this.mActiveItemId);
        parcel.writeBundle(this.mExtras);
        parcel.writeInt(this.mErrorCode);
    }

    public static PlaybackStateCompat ColorUtilsCompanion(Object obj) {
        ArrayList arrayList = null;
        if (obj == null) {
            return null;
        }
        PlaybackState playbackState = (PlaybackState) obj;
        List<PlaybackState.CustomAction> listColorUtilsCompanion = Api21Impl.ColorUtilsCompanion(playbackState);
        if (listColorUtilsCompanion != null) {
            arrayList = new ArrayList(listColorUtilsCompanion.size());
            Iterator<PlaybackState.CustomAction> it = listColorUtilsCompanion.iterator();
            while (it.hasNext()) {
                arrayList.add(CustomAction.IsEnabledMessageCompanion(it.next()));
            }
        }
        ArrayList arrayList2 = arrayList;
        Bundle bundleIsEnabledMessageCompanion = Api22Impl.IsEnabledMessageCompanion(playbackState);
        MediaSessionCompat.IsEnabledMessageCompanion(bundleIsEnabledMessageCompanion);
        PlaybackStateCompat playbackStateCompat = new PlaybackStateCompat(Api21Impl.ToggleMessage(playbackState), Api21Impl.ToggleMessageCompanion(playbackState), Api21Impl.IsEnabledMessageCompanion(playbackState), Api21Impl.Messages_gKt(playbackState), Api21Impl.ColorUtils(playbackState), 0, Api21Impl.IsEnabledMessage(playbackState), Api21Impl.WakelockPlusApi(playbackState), arrayList2, Api21Impl.FlutterError(playbackState), bundleIsEnabledMessageCompanion);
        playbackStateCompat.mStateFwk = playbackState;
        return playbackStateCompat;
    }

    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new Parcelable.Creator<CustomAction>() { // from class: android.support.v4.media.session.PlaybackStateCompat.CustomAction.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
            public CustomAction createFromParcel(Parcel parcel) {
                return new CustomAction(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
            public CustomAction[] newArray(int i) {
                return new CustomAction[i];
            }
        };
        private final String mAction;
        private PlaybackState.CustomAction mCustomActionFwk;
        private final Bundle mExtras;
        private final int mIcon;
        private final CharSequence mName;

        public static final class Builder {
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        CustomAction(String str, CharSequence charSequence, int i, Bundle bundle) {
            this.mAction = str;
            this.mName = charSequence;
            this.mIcon = i;
            this.mExtras = bundle;
        }

        CustomAction(Parcel parcel) {
            this.mAction = parcel.readString();
            this.mName = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.mIcon = parcel.readInt();
            this.mExtras = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.mAction);
            TextUtils.writeToParcel(this.mName, parcel, i);
            parcel.writeInt(this.mIcon);
            parcel.writeBundle(this.mExtras);
        }

        public static CustomAction IsEnabledMessageCompanion(Object obj) {
            if (obj == null) {
                return null;
            }
            PlaybackState.CustomAction customAction = (PlaybackState.CustomAction) obj;
            Bundle bundleColorUtilsCompanion = Api21Impl.ColorUtilsCompanion(customAction);
            MediaSessionCompat.IsEnabledMessageCompanion(bundleColorUtilsCompanion);
            CustomAction customAction2 = new CustomAction(Api21Impl.IsEnabledMessage(customAction), Api21Impl.ColorUtils(customAction), Api21Impl.FlutterError(customAction), bundleColorUtilsCompanion);
            customAction2.mCustomActionFwk = customAction;
            return customAction2;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Action:mName='");
            sb.append((Object) this.mName);
            sb.append(", mIcon=");
            sb.append(this.mIcon);
            sb.append(", mExtras=");
            sb.append(this.mExtras);
            return sb.toString();
        }
    }

    public static final class Builder {
        private long ArtificialStackFrames;
        private long ColorUtils;
        private final List<CustomAction> ColorUtilsCompanion;
        private long FlutterError;
        private int IsEnabledMessage;
        private long IsEnabledMessageCompanion;
        private CharSequence Messages_gKt;
        private Bundle ToggleMessage;
        private int ToggleMessageCompanion;
        private long WakelockPlusApi;
        private float WakelockPlusApiCompanion;

        public Builder() {
            this.ColorUtilsCompanion = new ArrayList();
            this.IsEnabledMessageCompanion = -1L;
        }

        public Builder(PlaybackStateCompat playbackStateCompat) {
            ArrayList arrayList = new ArrayList();
            this.ColorUtilsCompanion = arrayList;
            this.IsEnabledMessageCompanion = -1L;
            this.ToggleMessageCompanion = playbackStateCompat.mState;
            this.WakelockPlusApi = playbackStateCompat.mPosition;
            this.WakelockPlusApiCompanion = playbackStateCompat.mSpeed;
            this.ArtificialStackFrames = playbackStateCompat.mUpdateTime;
            this.ColorUtils = playbackStateCompat.mBufferedPosition;
            this.FlutterError = playbackStateCompat.mActions;
            this.IsEnabledMessage = playbackStateCompat.mErrorCode;
            this.Messages_gKt = playbackStateCompat.mErrorMessage;
            if (playbackStateCompat.mCustomActions != null) {
                arrayList.addAll(playbackStateCompat.mCustomActions);
            }
            this.IsEnabledMessageCompanion = playbackStateCompat.mActiveItemId;
            this.ToggleMessage = playbackStateCompat.mExtras;
        }

        public final PlaybackStateCompat FlutterError() {
            return new PlaybackStateCompat(this.ToggleMessageCompanion, this.WakelockPlusApi, this.ColorUtils, this.WakelockPlusApiCompanion, this.FlutterError, this.IsEnabledMessage, this.Messages_gKt, this.ArtificialStackFrames, this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, this.ToggleMessage);
        }

        public final Builder FlutterError(int i, long j, float f, long j2) {
            this.ToggleMessageCompanion = i;
            this.WakelockPlusApi = j;
            this.ArtificialStackFrames = j2;
            this.WakelockPlusApiCompanion = f;
            return this;
        }
    }

    static class Api21Impl {
        private Api21Impl() {
        }

        static List<PlaybackState.CustomAction> ColorUtilsCompanion(PlaybackState playbackState) {
            return playbackState.getCustomActions();
        }

        static int ToggleMessage(PlaybackState playbackState) {
            return playbackState.getState();
        }

        static long ToggleMessageCompanion(PlaybackState playbackState) {
            return playbackState.getPosition();
        }

        static long IsEnabledMessageCompanion(PlaybackState playbackState) {
            return playbackState.getBufferedPosition();
        }

        static float Messages_gKt(PlaybackState playbackState) {
            return playbackState.getPlaybackSpeed();
        }

        static long ColorUtils(PlaybackState playbackState) {
            return playbackState.getActions();
        }

        static CharSequence IsEnabledMessage(PlaybackState playbackState) {
            return playbackState.getErrorMessage();
        }

        static long WakelockPlusApi(PlaybackState playbackState) {
            return playbackState.getLastPositionUpdateTime();
        }

        static long FlutterError(PlaybackState playbackState) {
            return playbackState.getActiveQueueItemId();
        }

        static Bundle ColorUtilsCompanion(PlaybackState.CustomAction customAction) {
            return customAction.getExtras();
        }

        static String IsEnabledMessage(PlaybackState.CustomAction customAction) {
            return customAction.getAction();
        }

        static CharSequence ColorUtils(PlaybackState.CustomAction customAction) {
            return customAction.getName();
        }

        static int FlutterError(PlaybackState.CustomAction customAction) {
            return customAction.getIcon();
        }
    }

    static class Api22Impl {
        private Api22Impl() {
        }

        static Bundle IsEnabledMessageCompanion(PlaybackState playbackState) {
            return playbackState.getExtras();
        }
    }

    public final int ColorUtils() {
        return this.mState;
    }

    public final long ColorUtilsCompanion() {
        return this.mPosition;
    }

    public final float IsEnabledMessage() {
        return this.mSpeed;
    }

    public final long IsEnabledMessageCompanion() {
        return this.mUpdateTime;
    }

    public final long FlutterError() {
        return this.mActions;
    }
}
