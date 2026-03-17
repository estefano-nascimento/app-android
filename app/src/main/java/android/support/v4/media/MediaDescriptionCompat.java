package android.support.v4.media;

import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final long BT_FOLDER_TYPE_ALBUMS = 2;
    public static final long BT_FOLDER_TYPE_ARTISTS = 3;
    public static final long BT_FOLDER_TYPE_GENRES = 4;
    public static final long BT_FOLDER_TYPE_MIXED = 0;
    public static final long BT_FOLDER_TYPE_PLAYLISTS = 5;
    public static final long BT_FOLDER_TYPE_TITLES = 1;
    public static final long BT_FOLDER_TYPE_YEARS = 6;
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new Parcelable.Creator<MediaDescriptionCompat>() { // from class: android.support.v4.media.MediaDescriptionCompat.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
        public MediaDescriptionCompat createFromParcel(Parcel parcel) {
            return MediaDescriptionCompat.ColorUtils(MediaDescription.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
        public MediaDescriptionCompat[] newArray(int i) {
            return new MediaDescriptionCompat[i];
        }
    };
    public static final String DESCRIPTION_KEY_MEDIA_URI = "android.support.v4.media.description.MEDIA_URI";
    public static final String DESCRIPTION_KEY_NULL_BUNDLE_FLAG = "android.support.v4.media.description.NULL_BUNDLE_FLAG";
    public static final String EXTRA_BT_FOLDER_TYPE = "android.media.extra.BT_FOLDER_TYPE";
    public static final String EXTRA_DOWNLOAD_STATUS = "android.media.extra.DOWNLOAD_STATUS";
    public static final long STATUS_DOWNLOADED = 2;
    public static final long STATUS_DOWNLOADING = 1;
    public static final long STATUS_NOT_DOWNLOADED = 0;
    private static final String TAG = "MediaDescriptionCompat";
    private final CharSequence mDescription;
    private MediaDescription mDescriptionFwk;
    private final Bundle mExtras;
    private final Bitmap mIcon;
    private final Uri mIconUri;
    private final String mMediaId;
    private final Uri mMediaUri;
    private final CharSequence mSubtitle;
    private final CharSequence mTitle;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.mMediaId = str;
        this.mTitle = charSequence;
        this.mSubtitle = charSequence2;
        this.mDescription = charSequence3;
        this.mIcon = bitmap;
        this.mIconUri = uri;
        this.mExtras = bundle;
        this.mMediaUri = uri2;
    }

    MediaDescriptionCompat(Parcel parcel) {
        this.mMediaId = parcel.readString();
        this.mTitle = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.mSubtitle = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.mDescription = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        ClassLoader classLoader = getClass().getClassLoader();
        this.mIcon = (Bitmap) parcel.readParcelable(classLoader);
        this.mIconUri = (Uri) parcel.readParcelable(classLoader);
        this.mExtras = parcel.readBundle(classLoader);
        this.mMediaUri = (Uri) parcel.readParcelable(classLoader);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        ((MediaDescription) FlutterError()).writeToParcel(parcel, i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((Object) this.mTitle);
        sb.append(", ");
        sb.append((Object) this.mSubtitle);
        sb.append(", ");
        sb.append((Object) this.mDescription);
        return sb.toString();
    }

    public final Object FlutterError() {
        MediaDescription mediaDescription = this.mDescriptionFwk;
        if (mediaDescription != null) {
            return mediaDescription;
        }
        MediaDescription.Builder builderFlutterError = Api21Impl.FlutterError();
        Api21Impl.ColorUtils(builderFlutterError, this.mMediaId);
        Api21Impl.ColorUtils(builderFlutterError, this.mTitle);
        Api21Impl.FlutterError(builderFlutterError, this.mSubtitle);
        Api21Impl.ColorUtilsCompanion(builderFlutterError, this.mDescription);
        Api21Impl.IsEnabledMessageCompanion(builderFlutterError, this.mIcon);
        Api21Impl.IsEnabledMessage(builderFlutterError, this.mIconUri);
        Api21Impl.FlutterError(builderFlutterError, this.mExtras);
        Api23Impl.IsEnabledMessageCompanion(builderFlutterError, this.mMediaUri);
        MediaDescription mediaDescriptionIsEnabledMessageCompanion = Api21Impl.IsEnabledMessageCompanion(builderFlutterError);
        this.mDescriptionFwk = mediaDescriptionIsEnabledMessageCompanion;
        return mediaDescriptionIsEnabledMessageCompanion;
    }

    public static MediaDescriptionCompat ColorUtils(Object obj) {
        Bundle bundle = null;
        if (obj == null) {
            return null;
        }
        Builder builder = new Builder();
        MediaDescription mediaDescription = (MediaDescription) obj;
        builder.ColorUtilsCompanion(Api21Impl.IsEnabledMessageCompanion(mediaDescription));
        builder.FlutterError(Api21Impl.Messages_gKt(mediaDescription));
        builder.IsEnabledMessage(Api21Impl.ToggleMessageCompanion(mediaDescription));
        builder.ColorUtilsCompanion(Api21Impl.ColorUtils(mediaDescription));
        builder.ColorUtilsCompanion(Api21Impl.ColorUtilsCompanion(mediaDescription));
        builder.IsEnabledMessageCompanion(Api21Impl.FlutterError(mediaDescription));
        Bundle bundleIsEnabledMessage = Api21Impl.IsEnabledMessage(mediaDescription);
        if (bundleIsEnabledMessage != null) {
            bundleIsEnabledMessage = MediaSessionCompat.ColorUtils(bundleIsEnabledMessage);
        }
        Uri uri = bundleIsEnabledMessage != null ? (Uri) bundleIsEnabledMessage.getParcelable(DESCRIPTION_KEY_MEDIA_URI) : null;
        if (uri == null) {
            bundle = bundleIsEnabledMessage;
        } else if (!bundleIsEnabledMessage.containsKey(DESCRIPTION_KEY_NULL_BUNDLE_FLAG) || bundleIsEnabledMessage.size() != 2) {
            bundleIsEnabledMessage.remove(DESCRIPTION_KEY_MEDIA_URI);
            bundleIsEnabledMessage.remove(DESCRIPTION_KEY_NULL_BUNDLE_FLAG);
            bundle = bundleIsEnabledMessage;
        }
        builder.IsEnabledMessageCompanion(bundle);
        if (uri != null) {
            builder.FlutterError(uri);
        } else {
            builder.FlutterError(Api23Impl.ColorUtils(mediaDescription));
        }
        MediaDescriptionCompat mediaDescriptionCompatIsEnabledMessage = builder.IsEnabledMessage();
        mediaDescriptionCompatIsEnabledMessage.mDescriptionFwk = mediaDescription;
        return mediaDescriptionCompatIsEnabledMessage;
    }

    public static final class Builder {
        private CharSequence ColorUtils;
        private String ColorUtilsCompanion;
        private Bitmap FlutterError;
        private Uri IsEnabledMessage;
        private Bundle IsEnabledMessageCompanion;
        private Uri Messages_gKt;
        private CharSequence WakelockPlusApi;
        private CharSequence WakelockPlusApiCompanion;

        public final MediaDescriptionCompat IsEnabledMessage() {
            return new MediaDescriptionCompat(this.ColorUtilsCompanion, this.WakelockPlusApiCompanion, this.WakelockPlusApi, this.ColorUtils, this.FlutterError, this.IsEnabledMessage, this.IsEnabledMessageCompanion, this.Messages_gKt);
        }

        public final Builder FlutterError(CharSequence charSequence) {
            this.WakelockPlusApiCompanion = charSequence;
            return this;
        }

        public final Builder IsEnabledMessage(CharSequence charSequence) {
            this.WakelockPlusApi = charSequence;
            return this;
        }

        public final Builder FlutterError(Uri uri) {
            this.Messages_gKt = uri;
            return this;
        }

        public final Builder ColorUtilsCompanion(String str) {
            this.ColorUtilsCompanion = str;
            return this;
        }

        public final Builder IsEnabledMessageCompanion(Uri uri) {
            this.IsEnabledMessage = uri;
            return this;
        }

        public final Builder ColorUtilsCompanion(Bitmap bitmap) {
            this.FlutterError = bitmap;
            return this;
        }

        public final Builder IsEnabledMessageCompanion(Bundle bundle) {
            this.IsEnabledMessageCompanion = bundle;
            return this;
        }

        public final Builder ColorUtilsCompanion(CharSequence charSequence) {
            this.ColorUtils = charSequence;
            return this;
        }
    }

    static class Api21Impl {
        private Api21Impl() {
        }

        static MediaDescription.Builder FlutterError() {
            return new MediaDescription.Builder();
        }

        static void ColorUtils(MediaDescription.Builder builder, String str) {
            builder.setMediaId(str);
        }

        static void ColorUtils(MediaDescription.Builder builder, CharSequence charSequence) {
            builder.setTitle(charSequence);
        }

        static void FlutterError(MediaDescription.Builder builder, CharSequence charSequence) {
            builder.setSubtitle(charSequence);
        }

        static void ColorUtilsCompanion(MediaDescription.Builder builder, CharSequence charSequence) {
            builder.setDescription(charSequence);
        }

        static void IsEnabledMessageCompanion(MediaDescription.Builder builder, Bitmap bitmap) {
            builder.setIconBitmap(bitmap);
        }

        static void IsEnabledMessage(MediaDescription.Builder builder, Uri uri) {
            builder.setIconUri(uri);
        }

        static void FlutterError(MediaDescription.Builder builder, Bundle bundle) {
            builder.setExtras(bundle);
        }

        static MediaDescription IsEnabledMessageCompanion(MediaDescription.Builder builder) {
            return builder.build();
        }

        static String IsEnabledMessageCompanion(MediaDescription mediaDescription) {
            return mediaDescription.getMediaId();
        }

        static CharSequence Messages_gKt(MediaDescription mediaDescription) {
            return mediaDescription.getTitle();
        }

        static CharSequence ToggleMessageCompanion(MediaDescription mediaDescription) {
            return mediaDescription.getSubtitle();
        }

        static CharSequence ColorUtils(MediaDescription mediaDescription) {
            return mediaDescription.getDescription();
        }

        static Bitmap ColorUtilsCompanion(MediaDescription mediaDescription) {
            return mediaDescription.getIconBitmap();
        }

        static Uri FlutterError(MediaDescription mediaDescription) {
            return mediaDescription.getIconUri();
        }

        static Bundle IsEnabledMessage(MediaDescription mediaDescription) {
            return mediaDescription.getExtras();
        }
    }

    static class Api23Impl {
        private Api23Impl() {
        }

        static void IsEnabledMessageCompanion(MediaDescription.Builder builder, Uri uri) {
            builder.setMediaUri(uri);
        }

        static Uri ColorUtils(MediaDescription mediaDescription) {
            return mediaDescription.getMediaUri();
        }
    }

    public final String ColorUtils() {
        return this.mMediaId;
    }
}
