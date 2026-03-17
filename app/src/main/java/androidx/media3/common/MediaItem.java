package androidx.media3.common;

import android.net.Uri;
import android.os.Bundle;
import androidx.media3.common.MediaItem;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.BundleCollectionUtil;
import androidx.media3.common.util.Util;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public final class MediaItem {
    public final LiveConfiguration ColorUtils;

    @Deprecated
    public final ClippingProperties FlutterError;
    public final LocalConfiguration IsEnabledMessage;
    public final ClippingConfiguration IsEnabledMessageCompanion;
    public final MediaMetadata Messages_gKt;

    @Deprecated
    public final LocalConfiguration ToggleMessage;
    public final RequestMetadata ToggleMessageCompanion;
    public final String WakelockPlusApi;
    public static final MediaItem ColorUtilsCompanion = new Builder().ColorUtils();
    private static final String ArtificialStackFrames = Util.WakelockPlusApi(0);
    private static final String WakelockPlusApiCodec = Util.WakelockPlusApi(1);
    private static final String WakelockPlusApiCompanionExternalSyntheticLambda1 = Util.WakelockPlusApi(2);
    private static final String WakelockPlusApiCompanion = Util.WakelockPlusApi(3);
    private static final String WakelockPlusApiCompanionExternalSyntheticLambda0 = Util.WakelockPlusApi(4);
    private static final String WakelockPlusApiCompanioncodec2 = Util.WakelockPlusApi(5);

    /* synthetic */ MediaItem(String str, ClippingProperties clippingProperties, LocalConfiguration localConfiguration, LiveConfiguration liveConfiguration, MediaMetadata mediaMetadata, RequestMetadata requestMetadata, byte b) {
        this(str, clippingProperties, localConfiguration, liveConfiguration, mediaMetadata, requestMetadata);
    }

    public static MediaItem FlutterError(String str) {
        Builder builder = new Builder();
        builder.ToggleMessageCompanion = str == null ? null : Uri.parse(str);
        return builder.ColorUtils();
    }

    public static MediaItem FlutterError(Uri uri) {
        Builder builder = new Builder();
        builder.ToggleMessageCompanion = uri;
        return builder.ColorUtils();
    }

    public static final class Builder {
        private MediaMetadata ArtificialStackFrames;
        public String ColorUtils;
        public List<StreamKey> ColorUtilsCompanion;
        public String FlutterError;
        public String IsEnabledMessage;
        public LiveConfiguration.Builder IsEnabledMessageCompanion;
        private ClippingConfiguration.Builder Messages_gKt;
        public ImmutableList<SubtitleConfiguration> ToggleMessage;
        public Uri ToggleMessageCompanion;
        public Object WakelockPlusApi;
        private AdsConfiguration WakelockPlusApiCompanion;
        private DrmConfiguration.Builder WakelockPlusApiCompanionExternalSyntheticLambda0;
        private RequestMetadata WakelockPlusApiCompanionExternalSyntheticLambda1;
        private long WakelockPlusApiCompanioncodec2;

        public /* synthetic */ Builder(MediaItem mediaItem, byte b) {
            this(mediaItem);
        }

        public Builder() {
            this.Messages_gKt = new ClippingConfiguration.Builder();
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new DrmConfiguration.Builder((byte) 0);
            this.ColorUtilsCompanion = Collections.emptyList();
            this.ToggleMessage = ImmutableList.of();
            this.IsEnabledMessageCompanion = new LiveConfiguration.Builder();
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = RequestMetadata.IsEnabledMessage;
            this.WakelockPlusApiCompanioncodec2 = com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET;
        }

        private Builder(MediaItem mediaItem) {
            DrmConfiguration.Builder builder;
            this();
            byte b = 0;
            this.Messages_gKt = new ClippingConfiguration.Builder(mediaItem.IsEnabledMessageCompanion, b);
            this.IsEnabledMessage = mediaItem.WakelockPlusApi;
            this.ArtificialStackFrames = mediaItem.Messages_gKt;
            this.IsEnabledMessageCompanion = new LiveConfiguration.Builder(mediaItem.ColorUtils, b);
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = mediaItem.ToggleMessageCompanion;
            LocalConfiguration localConfiguration = mediaItem.IsEnabledMessage;
            if (localConfiguration != null) {
                this.FlutterError = localConfiguration.IsEnabledMessageCompanion;
                this.ColorUtils = localConfiguration.FlutterError;
                this.ToggleMessageCompanion = localConfiguration.ToggleMessage;
                this.ColorUtilsCompanion = localConfiguration.ToggleMessageCompanion;
                this.ToggleMessage = localConfiguration.Messages_gKt;
                this.WakelockPlusApi = localConfiguration.WakelockPlusApi;
                if (localConfiguration.ColorUtilsCompanion == null) {
                    builder = new DrmConfiguration.Builder(b);
                } else {
                    builder = new DrmConfiguration.Builder(localConfiguration.ColorUtilsCompanion, b);
                }
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = builder;
                this.WakelockPlusApiCompanion = localConfiguration.ColorUtils;
                this.WakelockPlusApiCompanioncodec2 = localConfiguration.IsEnabledMessage;
            }
        }

        public final MediaItem ColorUtils() {
            byte b = 0;
            Assertions.FlutterError(this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils == null || this.WakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion != null);
            Uri uri = this.ToggleMessageCompanion;
            LocalConfiguration localConfiguration = null;
            if (uri != null) {
                localConfiguration = new LocalConfiguration(uri, this.ColorUtils, this.WakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion != null ? new DrmConfiguration(this.WakelockPlusApiCompanionExternalSyntheticLambda0, b) : null, this.WakelockPlusApiCompanion, this.ColorUtilsCompanion, this.FlutterError, this.ToggleMessage, this.WakelockPlusApi, this.WakelockPlusApiCompanioncodec2, (byte) 0);
            }
            LocalConfiguration localConfiguration2 = localConfiguration;
            String str = this.IsEnabledMessage;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            ClippingProperties clippingProperties = new ClippingProperties(this.Messages_gKt, b);
            LiveConfiguration liveConfiguration = new LiveConfiguration(this.IsEnabledMessageCompanion, b);
            MediaMetadata mediaMetadata = this.ArtificialStackFrames;
            if (mediaMetadata == null) {
                mediaMetadata = MediaMetadata.FlutterError;
            }
            return new MediaItem(str2, clippingProperties, localConfiguration2, liveConfiguration, mediaMetadata, this.WakelockPlusApiCompanionExternalSyntheticLambda1, (byte) 0);
        }

        public final Builder IsEnabledMessageCompanion(DrmConfiguration drmConfiguration) {
            DrmConfiguration.Builder builder;
            byte b = 0;
            if (drmConfiguration == null) {
                builder = new DrmConfiguration.Builder(b);
            } else {
                builder = new DrmConfiguration.Builder(drmConfiguration, b);
            }
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = builder;
            return this;
        }
    }

    public static final class DrmConfiguration {
        public final ImmutableList<Integer> ColorUtilsCompanion;
        public final byte[] FlutterError;
        public final boolean IsEnabledMessage;
        public final ImmutableMap<String, String> IsEnabledMessageCompanion;

        @Deprecated
        public final ImmutableMap<String, String> Messages_gKt;
        public final boolean ToggleMessage;
        public final boolean ToggleMessageCompanion;
        public final UUID WakelockPlusApi;
        public final Uri WakelockPlusApiCompanion;

        @Deprecated
        public final UUID WakelockPlusApiCompanionExternalSyntheticLambda0;

        @Deprecated
        public final ImmutableList<Integer> WakelockPlusApiCompanioncodec2;
        private static final String _CREATION = Util.WakelockPlusApi(0);
        private static final String ICustomTabsCallbackDefault = Util.WakelockPlusApi(1);
        private static final String ICustomTabsCallback = Util.WakelockPlusApi(2);
        private static final String CoroutineDebuggingKt = Util.WakelockPlusApi(3);
        static final String ColorUtils = Util.WakelockPlusApi(4);
        private static final String WakelockPlusApiCompanionExternalSyntheticLambda1 = Util.WakelockPlusApi(5);
        private static final String WakelockPlusApiCodec = Util.WakelockPlusApi(6);
        private static final String ArtificialStackFrames = Util.WakelockPlusApi(7);

        /* synthetic */ DrmConfiguration(Builder builder, byte b) {
            this(builder);
        }

        public static final class Builder {
            Uri ColorUtils;
            boolean ColorUtilsCompanion;
            byte[] FlutterError;
            ImmutableMap<String, String> IsEnabledMessage;
            ImmutableList<Integer> IsEnabledMessageCompanion;
            boolean Messages_gKt;
            boolean ToggleMessageCompanion;
            private UUID WakelockPlusApiCompanion;

            /* synthetic */ Builder(byte b) {
                this();
            }

            /* synthetic */ Builder(DrmConfiguration drmConfiguration, byte b) {
                this(drmConfiguration);
            }

            public Builder(UUID uuid) {
                this();
                this.WakelockPlusApiCompanion = uuid;
            }

            @Deprecated
            private Builder() {
                this.IsEnabledMessage = ImmutableMap.of();
                this.Messages_gKt = true;
                this.IsEnabledMessageCompanion = ImmutableList.of();
            }

            private Builder(DrmConfiguration drmConfiguration) {
                this.WakelockPlusApiCompanion = drmConfiguration.WakelockPlusApi;
                this.ColorUtils = drmConfiguration.WakelockPlusApiCompanion;
                this.IsEnabledMessage = drmConfiguration.IsEnabledMessageCompanion;
                this.ToggleMessageCompanion = drmConfiguration.ToggleMessage;
                this.Messages_gKt = drmConfiguration.ToggleMessageCompanion;
                this.ColorUtilsCompanion = drmConfiguration.IsEnabledMessage;
                this.IsEnabledMessageCompanion = drmConfiguration.ColorUtilsCompanion;
                this.FlutterError = drmConfiguration.FlutterError;
            }
        }

        private DrmConfiguration(Builder builder) {
            Assertions.FlutterError((builder.ColorUtilsCompanion && builder.ColorUtils == null) ? false : true);
            UUID uuid = (UUID) Assertions.FlutterError(builder.WakelockPlusApiCompanion);
            this.WakelockPlusApi = uuid;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = uuid;
            this.WakelockPlusApiCompanion = builder.ColorUtils;
            this.Messages_gKt = builder.IsEnabledMessage;
            this.IsEnabledMessageCompanion = builder.IsEnabledMessage;
            this.ToggleMessage = builder.ToggleMessageCompanion;
            this.IsEnabledMessage = builder.ColorUtilsCompanion;
            this.ToggleMessageCompanion = builder.Messages_gKt;
            this.WakelockPlusApiCompanioncodec2 = builder.IsEnabledMessageCompanion;
            this.ColorUtilsCompanion = builder.IsEnabledMessageCompanion;
            this.FlutterError = builder.FlutterError != null ? Arrays.copyOf(builder.FlutterError, builder.FlutterError.length) : null;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DrmConfiguration)) {
                return false;
            }
            DrmConfiguration drmConfiguration = (DrmConfiguration) obj;
            return this.WakelockPlusApi.equals(drmConfiguration.WakelockPlusApi) && Util.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion, drmConfiguration.WakelockPlusApiCompanion) && Util.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, drmConfiguration.IsEnabledMessageCompanion) && this.ToggleMessage == drmConfiguration.ToggleMessage && this.IsEnabledMessage == drmConfiguration.IsEnabledMessage && this.ToggleMessageCompanion == drmConfiguration.ToggleMessageCompanion && this.ColorUtilsCompanion.equals(drmConfiguration.ColorUtilsCompanion) && Arrays.equals(this.FlutterError, drmConfiguration.FlutterError);
        }

        public final int hashCode() {
            int iHashCode = this.WakelockPlusApi.hashCode();
            Uri uri = this.WakelockPlusApiCompanion;
            int iHashCode2 = uri != null ? uri.hashCode() : 0;
            return (((((((((((((iHashCode * 31) + iHashCode2) * 31) + this.IsEnabledMessageCompanion.hashCode()) * 31) + (this.ToggleMessage ? 1 : 0)) * 31) + (this.IsEnabledMessage ? 1 : 0)) * 31) + (this.ToggleMessageCompanion ? 1 : 0)) * 31) + this.ColorUtilsCompanion.hashCode()) * 31) + Arrays.hashCode(this.FlutterError);
        }

        public static DrmConfiguration ColorUtils(Bundle bundle) {
            UUID uuidFromString = UUID.fromString((String) Assertions.FlutterError(bundle.getString(_CREATION)));
            Uri uri = (Uri) bundle.getParcelable(ICustomTabsCallbackDefault);
            ImmutableMap<String, String> immutableMapColorUtilsCompanion = BundleCollectionUtil.ColorUtilsCompanion(BundleCollectionUtil.IsEnabledMessageCompanion(bundle, ICustomTabsCallback, Bundle.EMPTY));
            byte b = 0;
            boolean z = bundle.getBoolean(CoroutineDebuggingKt, false);
            boolean z2 = bundle.getBoolean(ColorUtils, false);
            boolean z3 = bundle.getBoolean(WakelockPlusApiCompanionExternalSyntheticLambda1, false);
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) BundleCollectionUtil.ColorUtilsCompanion(bundle, WakelockPlusApiCodec, new ArrayList()));
            byte[] byteArray = bundle.getByteArray(ArtificialStackFrames);
            Builder builder = new Builder(uuidFromString);
            builder.ColorUtils = uri;
            builder.IsEnabledMessage = ImmutableMap.copyOf((Map) immutableMapColorUtilsCompanion);
            builder.ToggleMessageCompanion = z;
            builder.ColorUtilsCompanion = z3;
            builder.Messages_gKt = z2;
            builder.IsEnabledMessageCompanion = ImmutableList.copyOf((Collection) immutableListCopyOf);
            builder.FlutterError = byteArray != null ? Arrays.copyOf(byteArray, byteArray.length) : null;
            return new DrmConfiguration(builder, b);
        }
    }

    public static final class AdsConfiguration {
        private static final String FlutterError = Util.WakelockPlusApi(0);
        public final Uri ColorUtils;
        public final Object ColorUtilsCompanion;

        private /* synthetic */ AdsConfiguration(Builder builder, byte b) {
            this(builder);
        }

        public static final class Builder {
            private Uri FlutterError;
            private Object IsEnabledMessageCompanion;

            public Builder(Uri uri) {
                this.FlutterError = uri;
            }
        }

        private AdsConfiguration(Builder builder) {
            this.ColorUtils = builder.FlutterError;
            this.ColorUtilsCompanion = builder.IsEnabledMessageCompanion;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AdsConfiguration)) {
                return false;
            }
            AdsConfiguration adsConfiguration = (AdsConfiguration) obj;
            return this.ColorUtils.equals(adsConfiguration.ColorUtils) && Util.IsEnabledMessageCompanion(this.ColorUtilsCompanion, adsConfiguration.ColorUtilsCompanion);
        }

        public final int hashCode() {
            int iHashCode = this.ColorUtils.hashCode();
            Object obj = this.ColorUtilsCompanion;
            return (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }

        public static AdsConfiguration IsEnabledMessageCompanion(Bundle bundle) {
            Uri uri = (Uri) bundle.getParcelable(FlutterError);
            Assertions.FlutterError(uri);
            return new AdsConfiguration(new Builder(uri), (byte) 0);
        }
    }

    public static final class LocalConfiguration {
        public final AdsConfiguration ColorUtils;
        public final DrmConfiguration ColorUtilsCompanion;
        public final String FlutterError;
        public final long IsEnabledMessage;
        public final String IsEnabledMessageCompanion;
        public final ImmutableList<SubtitleConfiguration> Messages_gKt;
        public final Uri ToggleMessage;
        public final List<StreamKey> ToggleMessageCompanion;
        public final Object WakelockPlusApi;

        @Deprecated
        public final List<Subtitle> WakelockPlusApiCompanion;
        private static final String _BOUNDARY = Util.WakelockPlusApi(0);
        private static final String WakelockPlusApiCompanioncodec2 = Util.WakelockPlusApi(1);
        private static final String WakelockPlusApiCompanionExternalSyntheticLambda1 = Util.WakelockPlusApi(2);
        private static final String WakelockPlusApiCodec = Util.WakelockPlusApi(3);
        private static final String _CREATION = Util.WakelockPlusApi(4);
        private static final String ArtificialStackFrames = Util.WakelockPlusApi(5);
        private static final String ICustomTabsCallback = Util.WakelockPlusApi(6);
        private static final String WakelockPlusApiCompanionExternalSyntheticLambda0 = Util.WakelockPlusApi(7);

        /* synthetic */ LocalConfiguration(Uri uri, String str, DrmConfiguration drmConfiguration, AdsConfiguration adsConfiguration, List list, String str2, ImmutableList immutableList, Object obj, long j, byte b) {
            this(uri, str, drmConfiguration, adsConfiguration, list, str2, immutableList, obj, j);
        }

        private LocalConfiguration(Uri uri, String str, DrmConfiguration drmConfiguration, AdsConfiguration adsConfiguration, List<StreamKey> list, String str2, ImmutableList<SubtitleConfiguration> immutableList, Object obj, long j) {
            this.ToggleMessage = uri;
            this.FlutterError = MimeTypes.ArtificialStackFrames(str);
            this.ColorUtilsCompanion = drmConfiguration;
            this.ColorUtils = adsConfiguration;
            this.ToggleMessageCompanion = list;
            this.IsEnabledMessageCompanion = str2;
            this.Messages_gKt = immutableList;
            ImmutableList.Builder builder = ImmutableList.builder();
            byte b = 0;
            for (int i = 0; i < immutableList.size(); i++) {
                builder.add(SubtitleConfiguration.Builder.ColorUtilsCompanion(new SubtitleConfiguration.Builder(immutableList.get(i), b)));
            }
            this.WakelockPlusApiCompanion = builder.build();
            this.WakelockPlusApi = obj;
            this.IsEnabledMessage = j;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LocalConfiguration)) {
                return false;
            }
            LocalConfiguration localConfiguration = (LocalConfiguration) obj;
            return this.ToggleMessage.equals(localConfiguration.ToggleMessage) && Util.IsEnabledMessageCompanion(this.FlutterError, localConfiguration.FlutterError) && Util.IsEnabledMessageCompanion(this.ColorUtilsCompanion, localConfiguration.ColorUtilsCompanion) && Util.IsEnabledMessageCompanion(this.ColorUtils, localConfiguration.ColorUtils) && this.ToggleMessageCompanion.equals(localConfiguration.ToggleMessageCompanion) && Util.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, localConfiguration.IsEnabledMessageCompanion) && this.Messages_gKt.equals(localConfiguration.Messages_gKt) && Util.IsEnabledMessageCompanion(this.WakelockPlusApi, localConfiguration.WakelockPlusApi) && Util.IsEnabledMessageCompanion(Long.valueOf(this.IsEnabledMessage), Long.valueOf(localConfiguration.IsEnabledMessage));
        }

        public final int hashCode() {
            int iHashCode = this.ToggleMessage.hashCode();
            String str = this.FlutterError;
            int iHashCode2 = str == null ? 0 : str.hashCode();
            DrmConfiguration drmConfiguration = this.ColorUtilsCompanion;
            int iHashCode3 = drmConfiguration == null ? 0 : drmConfiguration.hashCode();
            AdsConfiguration adsConfiguration = this.ColorUtils;
            int iHashCode4 = adsConfiguration == null ? 0 : adsConfiguration.hashCode();
            int iHashCode5 = this.ToggleMessageCompanion.hashCode();
            String str2 = this.IsEnabledMessageCompanion;
            int iHashCode6 = str2 == null ? 0 : str2.hashCode();
            int iHashCode7 = this.Messages_gKt.hashCode();
            Object obj = this.WakelockPlusApi;
            return (int) ((((long) ((((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + (obj != null ? obj.hashCode() : 0))) * 31) + this.IsEnabledMessage);
        }

        public static LocalConfiguration ColorUtilsCompanion(Bundle bundle) {
            ImmutableList immutableListIsEnabledMessageCompanion;
            ImmutableList immutableListIsEnabledMessageCompanion2;
            Bundle bundle2 = bundle.getBundle(WakelockPlusApiCompanionExternalSyntheticLambda1);
            DrmConfiguration drmConfigurationColorUtils = bundle2 == null ? null : DrmConfiguration.ColorUtils(bundle2);
            Bundle bundle3 = bundle.getBundle(WakelockPlusApiCodec);
            AdsConfiguration adsConfigurationIsEnabledMessageCompanion = bundle3 != null ? AdsConfiguration.IsEnabledMessageCompanion(bundle3) : null;
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(_CREATION);
            if (parcelableArrayList == null) {
                immutableListIsEnabledMessageCompanion = ImmutableList.of();
            } else {
                immutableListIsEnabledMessageCompanion = BundleCollectionUtil.IsEnabledMessageCompanion(new Function() { // from class: androidx.media3.common.MediaItem$LocalConfiguration$$ExternalSyntheticLambda2
                    @Override // com.google.common.base.Function
                    public final Object apply(Object obj) {
                        return StreamKey.IsEnabledMessageCompanion((Bundle) obj);
                    }
                }, parcelableArrayList);
            }
            ImmutableList immutableList = immutableListIsEnabledMessageCompanion;
            ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(ICustomTabsCallback);
            if (parcelableArrayList2 == null) {
                immutableListIsEnabledMessageCompanion2 = ImmutableList.of();
            } else {
                immutableListIsEnabledMessageCompanion2 = BundleCollectionUtil.IsEnabledMessageCompanion(new Function() { // from class: androidx.media3.common.MediaItem$LocalConfiguration$$ExternalSyntheticLambda3
                    @Override // com.google.common.base.Function
                    public final Object apply(Object obj) {
                        return MediaItem.SubtitleConfiguration.IsEnabledMessageCompanion((Bundle) obj);
                    }
                }, parcelableArrayList2);
            }
            return new LocalConfiguration((Uri) Assertions.FlutterError((Uri) bundle.getParcelable(_BOUNDARY)), bundle.getString(WakelockPlusApiCompanioncodec2), drmConfigurationColorUtils, adsConfigurationIsEnabledMessageCompanion, immutableList, bundle.getString(ArtificialStackFrames), immutableListIsEnabledMessageCompanion2, null, bundle.getLong(WakelockPlusApiCompanionExternalSyntheticLambda0, com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET));
        }
    }

    public static final class LiveConfiguration {
        public final float ColorUtils;
        public final long ColorUtilsCompanion;
        public final float FlutterError;
        public final long IsEnabledMessage;
        public final long Messages_gKt;
        public static final LiveConfiguration IsEnabledMessageCompanion = new LiveConfiguration(new Builder(), 0);
        private static final String ArtificialStackFrames = Util.WakelockPlusApi(0);
        private static final String ToggleMessageCompanion = Util.WakelockPlusApi(1);
        private static final String WakelockPlusApi = Util.WakelockPlusApi(2);
        private static final String WakelockPlusApiCompanion = Util.WakelockPlusApi(3);
        private static final String ToggleMessage = Util.WakelockPlusApi(4);

        public /* synthetic */ LiveConfiguration(Builder builder, byte b) {
            this(builder);
        }

        public static final class Builder {
            public long ColorUtils;
            public float ColorUtilsCompanion;
            public long FlutterError;
            public long IsEnabledMessage;
            public float IsEnabledMessageCompanion;

            public /* synthetic */ Builder(LiveConfiguration liveConfiguration, byte b) {
                this(liveConfiguration);
            }

            public Builder() {
                this.IsEnabledMessage = com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET;
                this.ColorUtils = com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET;
                this.FlutterError = com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET;
                this.IsEnabledMessageCompanion = -3.4028235E38f;
                this.ColorUtilsCompanion = -3.4028235E38f;
            }

            private Builder(LiveConfiguration liveConfiguration) {
                this.IsEnabledMessage = liveConfiguration.Messages_gKt;
                this.ColorUtils = liveConfiguration.ColorUtilsCompanion;
                this.FlutterError = liveConfiguration.IsEnabledMessage;
                this.IsEnabledMessageCompanion = liveConfiguration.FlutterError;
                this.ColorUtilsCompanion = liveConfiguration.ColorUtils;
            }
        }

        private LiveConfiguration(Builder builder) {
            this(builder.IsEnabledMessage, builder.ColorUtils, builder.FlutterError, builder.IsEnabledMessageCompanion, builder.ColorUtilsCompanion);
        }

        @Deprecated
        private LiveConfiguration(long j, long j2, long j3, float f, float f2) {
            this.Messages_gKt = j;
            this.ColorUtilsCompanion = j2;
            this.IsEnabledMessage = j3;
            this.FlutterError = f;
            this.ColorUtils = f2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LiveConfiguration)) {
                return false;
            }
            LiveConfiguration liveConfiguration = (LiveConfiguration) obj;
            return this.Messages_gKt == liveConfiguration.Messages_gKt && this.ColorUtilsCompanion == liveConfiguration.ColorUtilsCompanion && this.IsEnabledMessage == liveConfiguration.IsEnabledMessage && this.FlutterError == liveConfiguration.FlutterError && this.ColorUtils == liveConfiguration.ColorUtils;
        }

        public final int hashCode() {
            long j = this.Messages_gKt;
            int i = (int) (j ^ (j >>> 32));
            long j2 = this.ColorUtilsCompanion;
            int i2 = (int) (j2 ^ (j2 >>> 32));
            long j3 = this.IsEnabledMessage;
            int i3 = (int) ((j3 >>> 32) ^ j3);
            float f = this.FlutterError;
            int iFloatToIntBits = f != 0.0f ? Float.floatToIntBits(f) : 0;
            float f2 = this.ColorUtils;
            return (((((((i * 31) + i2) * 31) + i3) * 31) + iFloatToIntBits) * 31) + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0);
        }

        public static LiveConfiguration IsEnabledMessageCompanion(Bundle bundle) {
            Builder builder = new Builder();
            String str = ArtificialStackFrames;
            LiveConfiguration liveConfiguration = IsEnabledMessageCompanion;
            builder.IsEnabledMessage = bundle.getLong(str, liveConfiguration.Messages_gKt);
            builder.ColorUtils = bundle.getLong(ToggleMessageCompanion, liveConfiguration.ColorUtilsCompanion);
            builder.FlutterError = bundle.getLong(WakelockPlusApi, liveConfiguration.IsEnabledMessage);
            builder.IsEnabledMessageCompanion = bundle.getFloat(WakelockPlusApiCompanion, liveConfiguration.FlutterError);
            builder.ColorUtilsCompanion = bundle.getFloat(ToggleMessage, liveConfiguration.ColorUtils);
            return new LiveConfiguration(builder, (byte) 0);
        }
    }

    public static class SubtitleConfiguration {
        public final Uri ArtificialStackFrames;
        public final String ToggleMessage;
        public final String ToggleMessageCompanion;
        public final int WakelockPlusApiCodec;
        public final String WakelockPlusApiCompanion;
        public final int WakelockPlusApiCompanionExternalSyntheticLambda0;
        public final String WakelockPlusApiCompanionExternalSyntheticLambda1;
        static final String WakelockPlusApi = Util.WakelockPlusApi(0);
        static final String FlutterError = Util.WakelockPlusApi(1);
        static final String IsEnabledMessageCompanion = Util.WakelockPlusApi(2);
        static final String Messages_gKt = Util.WakelockPlusApi(3);
        static final String ColorUtilsCompanion = Util.WakelockPlusApi(4);
        static final String ColorUtils = Util.WakelockPlusApi(5);
        static final String IsEnabledMessage = Util.WakelockPlusApi(6);

        /* synthetic */ SubtitleConfiguration(Builder builder, byte b) {
            this(builder);
        }

        public static final class Builder {
            int ColorUtils;
            String ColorUtilsCompanion;
            String FlutterError;
            String IsEnabledMessage;
            String IsEnabledMessageCompanion;
            private Uri WakelockPlusApi;
            int WakelockPlusApiCompanion;

            /* synthetic */ Builder(SubtitleConfiguration subtitleConfiguration, byte b) {
                this(subtitleConfiguration);
            }

            public Builder(Uri uri) {
                this.WakelockPlusApi = uri;
            }

            private Builder(SubtitleConfiguration subtitleConfiguration) {
                this.WakelockPlusApi = subtitleConfiguration.ArtificialStackFrames;
                this.IsEnabledMessageCompanion = subtitleConfiguration.WakelockPlusApiCompanionExternalSyntheticLambda1;
                this.FlutterError = subtitleConfiguration.WakelockPlusApiCompanion;
                this.WakelockPlusApiCompanion = subtitleConfiguration.WakelockPlusApiCodec;
                this.ColorUtils = subtitleConfiguration.WakelockPlusApiCompanionExternalSyntheticLambda0;
                this.IsEnabledMessage = subtitleConfiguration.ToggleMessage;
                this.ColorUtilsCompanion = subtitleConfiguration.ToggleMessageCompanion;
            }

            static /* synthetic */ Subtitle ColorUtilsCompanion(Builder builder) {
                return new Subtitle(builder, (byte) 0);
            }
        }

        private SubtitleConfiguration(Builder builder) {
            this.ArtificialStackFrames = builder.WakelockPlusApi;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = builder.IsEnabledMessageCompanion;
            this.WakelockPlusApiCompanion = builder.FlutterError;
            this.WakelockPlusApiCodec = builder.WakelockPlusApiCompanion;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = builder.ColorUtils;
            this.ToggleMessage = builder.IsEnabledMessage;
            this.ToggleMessageCompanion = builder.ColorUtilsCompanion;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SubtitleConfiguration)) {
                return false;
            }
            SubtitleConfiguration subtitleConfiguration = (SubtitleConfiguration) obj;
            return this.ArtificialStackFrames.equals(subtitleConfiguration.ArtificialStackFrames) && Util.IsEnabledMessageCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1, subtitleConfiguration.WakelockPlusApiCompanionExternalSyntheticLambda1) && Util.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion, subtitleConfiguration.WakelockPlusApiCompanion) && this.WakelockPlusApiCodec == subtitleConfiguration.WakelockPlusApiCodec && this.WakelockPlusApiCompanionExternalSyntheticLambda0 == subtitleConfiguration.WakelockPlusApiCompanionExternalSyntheticLambda0 && Util.IsEnabledMessageCompanion(this.ToggleMessage, subtitleConfiguration.ToggleMessage) && Util.IsEnabledMessageCompanion(this.ToggleMessageCompanion, subtitleConfiguration.ToggleMessageCompanion);
        }

        public int hashCode() {
            int iHashCode = this.ArtificialStackFrames.hashCode();
            String str = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            int iHashCode2 = str == null ? 0 : str.hashCode();
            String str2 = this.WakelockPlusApiCompanion;
            int iHashCode3 = str2 == null ? 0 : str2.hashCode();
            int i = this.WakelockPlusApiCodec;
            int i2 = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            String str3 = this.ToggleMessage;
            int iHashCode4 = str3 == null ? 0 : str3.hashCode();
            String str4 = this.ToggleMessageCompanion;
            return (((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + i) * 31) + i2) * 31) + iHashCode4) * 31) + (str4 != null ? str4.hashCode() : 0);
        }

        public static SubtitleConfiguration IsEnabledMessageCompanion(Bundle bundle) {
            Uri uri = (Uri) Assertions.FlutterError((Uri) bundle.getParcelable(WakelockPlusApi));
            String string = bundle.getString(FlutterError);
            String string2 = bundle.getString(IsEnabledMessageCompanion);
            int i = bundle.getInt(Messages_gKt, 0);
            int i2 = bundle.getInt(ColorUtilsCompanion, 0);
            String string3 = bundle.getString(ColorUtils);
            String string4 = bundle.getString(IsEnabledMessage);
            Builder builder = new Builder(uri);
            builder.IsEnabledMessageCompanion = MimeTypes.ArtificialStackFrames(string);
            builder.FlutterError = string2;
            builder.WakelockPlusApiCompanion = i;
            builder.ColorUtils = i2;
            builder.IsEnabledMessage = string3;
            builder.ColorUtilsCompanion = string4;
            return new SubtitleConfiguration(builder, (byte) 0);
        }
    }

    @Deprecated
    public static final class Subtitle extends SubtitleConfiguration {
        /* synthetic */ Subtitle(SubtitleConfiguration.Builder builder, byte b) {
            this(builder);
        }

        private Subtitle(SubtitleConfiguration.Builder builder) {
            super(builder, (byte) 0);
        }
    }

    public static class ClippingConfiguration {
        public final long ColorUtils;
        public final long IsEnabledMessage;
        public final boolean Messages_gKt;
        public final long ToggleMessage;
        public final long ToggleMessageCompanion;
        public final boolean WakelockPlusApi;
        public final boolean WakelockPlusApiCompanion;
        public static final ClippingConfiguration IsEnabledMessageCompanion = new ClippingConfiguration(new Builder(), 0);
        private static final String ArtificialStackFrames = Util.WakelockPlusApi(0);
        private static final String WakelockPlusApiCompanioncodec2 = Util.WakelockPlusApi(1);
        private static final String WakelockPlusApiCompanionExternalSyntheticLambda1 = Util.WakelockPlusApi(2);
        private static final String WakelockPlusApiCompanionExternalSyntheticLambda0 = Util.WakelockPlusApi(3);
        private static final String WakelockPlusApiCodec = Util.WakelockPlusApi(4);
        static final String FlutterError = Util.WakelockPlusApi(5);
        static final String ColorUtilsCompanion = Util.WakelockPlusApi(6);

        /* synthetic */ ClippingConfiguration(Builder builder, byte b) {
            this(builder);
        }

        public static final class Builder {
            boolean ColorUtils;
            long ColorUtilsCompanion;
            long FlutterError;
            boolean IsEnabledMessage;
            boolean IsEnabledMessageCompanion;

            /* synthetic */ Builder(ClippingConfiguration clippingConfiguration, byte b) {
                this(clippingConfiguration);
            }

            public Builder() {
                this.FlutterError = Long.MIN_VALUE;
            }

            private Builder(ClippingConfiguration clippingConfiguration) {
                this.ColorUtilsCompanion = clippingConfiguration.ToggleMessageCompanion;
                this.FlutterError = clippingConfiguration.ColorUtils;
                this.IsEnabledMessageCompanion = clippingConfiguration.WakelockPlusApiCompanion;
                this.ColorUtils = clippingConfiguration.WakelockPlusApi;
                this.IsEnabledMessage = clippingConfiguration.Messages_gKt;
            }
        }

        private ClippingConfiguration(Builder builder) {
            this.ToggleMessage = Util.ColorUtils(builder.ColorUtilsCompanion);
            this.IsEnabledMessage = Util.ColorUtils(builder.FlutterError);
            this.ToggleMessageCompanion = builder.ColorUtilsCompanion;
            this.ColorUtils = builder.FlutterError;
            this.WakelockPlusApiCompanion = builder.IsEnabledMessageCompanion;
            this.WakelockPlusApi = builder.ColorUtils;
            this.Messages_gKt = builder.IsEnabledMessage;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ClippingConfiguration)) {
                return false;
            }
            ClippingConfiguration clippingConfiguration = (ClippingConfiguration) obj;
            return this.ToggleMessageCompanion == clippingConfiguration.ToggleMessageCompanion && this.ColorUtils == clippingConfiguration.ColorUtils && this.WakelockPlusApiCompanion == clippingConfiguration.WakelockPlusApiCompanion && this.WakelockPlusApi == clippingConfiguration.WakelockPlusApi && this.Messages_gKt == clippingConfiguration.Messages_gKt;
        }

        public static ClippingProperties ColorUtils(Bundle bundle) {
            Builder builder = new Builder();
            String str = ArtificialStackFrames;
            ClippingConfiguration clippingConfiguration = IsEnabledMessageCompanion;
            long jColorUtilsCompanion = Util.ColorUtilsCompanion(bundle.getLong(str, clippingConfiguration.ToggleMessage));
            boolean z = true;
            byte b = 0;
            Assertions.ColorUtilsCompanion(jColorUtilsCompanion >= 0);
            builder.ColorUtilsCompanion = jColorUtilsCompanion;
            long jColorUtilsCompanion2 = Util.ColorUtilsCompanion(bundle.getLong(WakelockPlusApiCompanioncodec2, clippingConfiguration.IsEnabledMessage));
            Assertions.ColorUtilsCompanion(jColorUtilsCompanion2 == Long.MIN_VALUE || jColorUtilsCompanion2 >= 0);
            builder.FlutterError = jColorUtilsCompanion2;
            builder.IsEnabledMessageCompanion = bundle.getBoolean(WakelockPlusApiCompanionExternalSyntheticLambda1, clippingConfiguration.WakelockPlusApiCompanion);
            builder.ColorUtils = bundle.getBoolean(WakelockPlusApiCompanionExternalSyntheticLambda0, clippingConfiguration.WakelockPlusApi);
            builder.IsEnabledMessage = bundle.getBoolean(WakelockPlusApiCodec, clippingConfiguration.Messages_gKt);
            long j = bundle.getLong(FlutterError, clippingConfiguration.ToggleMessageCompanion);
            if (j != clippingConfiguration.ToggleMessageCompanion) {
                Assertions.ColorUtilsCompanion(j >= 0);
                builder.ColorUtilsCompanion = j;
            }
            long j2 = bundle.getLong(ColorUtilsCompanion, clippingConfiguration.ColorUtils);
            if (j2 != clippingConfiguration.ColorUtils) {
                if (j2 != Long.MIN_VALUE && j2 < 0) {
                    z = false;
                }
                Assertions.ColorUtilsCompanion(z);
                builder.FlutterError = j2;
            }
            return new ClippingProperties(builder, b);
        }

        public int hashCode() {
            long j = this.ToggleMessageCompanion;
            int i = (int) (j ^ (j >>> 32));
            long j2 = this.ColorUtils;
            return (((((((i * 31) + ((int) ((j2 >>> 32) ^ j2))) * 31) + (this.WakelockPlusApiCompanion ? 1 : 0)) * 31) + (this.WakelockPlusApi ? 1 : 0)) * 31) + (this.Messages_gKt ? 1 : 0);
        }
    }

    @Deprecated
    public static final class ClippingProperties extends ClippingConfiguration {
        public static final ClippingProperties WakelockPlusApiCompanionExternalSyntheticLambda0 = new ClippingProperties(new ClippingConfiguration.Builder(), 0);

        /* synthetic */ ClippingProperties(ClippingConfiguration.Builder builder, byte b) {
            this(builder);
        }

        private ClippingProperties(ClippingConfiguration.Builder builder) {
            super(builder, (byte) 0);
        }
    }

    public static final class RequestMetadata {
        public final Uri ColorUtils;
        public final String FlutterError;
        public final Bundle IsEnabledMessageCompanion;
        public static final RequestMetadata IsEnabledMessage = new RequestMetadata(new Builder(), 0);
        private static final String Messages_gKt = Util.WakelockPlusApi(0);
        private static final String ToggleMessage = Util.WakelockPlusApi(1);
        private static final String ColorUtilsCompanion = Util.WakelockPlusApi(2);

        private /* synthetic */ RequestMetadata(Builder builder, byte b) {
            this(builder);
        }

        public static final class Builder {
            String ColorUtils;
            Bundle ColorUtilsCompanion;
            Uri IsEnabledMessageCompanion;
        }

        private RequestMetadata(Builder builder) {
            this.ColorUtils = builder.IsEnabledMessageCompanion;
            this.FlutterError = builder.ColorUtils;
            this.IsEnabledMessageCompanion = builder.ColorUtilsCompanion;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RequestMetadata)) {
                return false;
            }
            RequestMetadata requestMetadata = (RequestMetadata) obj;
            if (Util.IsEnabledMessageCompanion(this.ColorUtils, requestMetadata.ColorUtils) && Util.IsEnabledMessageCompanion(this.FlutterError, requestMetadata.FlutterError)) {
                if ((this.IsEnabledMessageCompanion == null) == (requestMetadata.IsEnabledMessageCompanion == null)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            Uri uri = this.ColorUtils;
            int iHashCode = uri == null ? 0 : uri.hashCode();
            String str = this.FlutterError;
            return (((iHashCode * 31) + (str == null ? 0 : str.hashCode())) * 31) + (this.IsEnabledMessageCompanion != null ? 1 : 0);
        }

        public static RequestMetadata IsEnabledMessage(Bundle bundle) {
            Builder builder = new Builder();
            builder.IsEnabledMessageCompanion = (Uri) bundle.getParcelable(Messages_gKt);
            builder.ColorUtils = bundle.getString(ToggleMessage);
            builder.ColorUtilsCompanion = bundle.getBundle(ColorUtilsCompanion);
            return new RequestMetadata(builder, (byte) 0);
        }
    }

    private MediaItem(String str, ClippingProperties clippingProperties, LocalConfiguration localConfiguration, LiveConfiguration liveConfiguration, MediaMetadata mediaMetadata, RequestMetadata requestMetadata) {
        this.WakelockPlusApi = str;
        this.IsEnabledMessage = localConfiguration;
        this.ToggleMessage = localConfiguration;
        this.ColorUtils = liveConfiguration;
        this.Messages_gKt = mediaMetadata;
        this.IsEnabledMessageCompanion = clippingProperties;
        this.FlutterError = clippingProperties;
        this.ToggleMessageCompanion = requestMetadata;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaItem)) {
            return false;
        }
        MediaItem mediaItem = (MediaItem) obj;
        return Util.IsEnabledMessageCompanion(this.WakelockPlusApi, mediaItem.WakelockPlusApi) && this.IsEnabledMessageCompanion.equals(mediaItem.IsEnabledMessageCompanion) && Util.IsEnabledMessageCompanion(this.IsEnabledMessage, mediaItem.IsEnabledMessage) && Util.IsEnabledMessageCompanion(this.ColorUtils, mediaItem.ColorUtils) && Util.IsEnabledMessageCompanion(this.Messages_gKt, mediaItem.Messages_gKt) && Util.IsEnabledMessageCompanion(this.ToggleMessageCompanion, mediaItem.ToggleMessageCompanion);
    }

    public final int hashCode() {
        int iHashCode = this.WakelockPlusApi.hashCode();
        LocalConfiguration localConfiguration = this.IsEnabledMessage;
        int iHashCode2 = localConfiguration != null ? localConfiguration.hashCode() : 0;
        int iHashCode3 = this.ColorUtils.hashCode();
        return (((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + this.IsEnabledMessageCompanion.hashCode()) * 31) + this.Messages_gKt.hashCode()) * 31) + this.ToggleMessageCompanion.hashCode();
    }

    public static MediaItem ColorUtilsCompanion(Bundle bundle) {
        LiveConfiguration liveConfigurationIsEnabledMessageCompanion;
        MediaMetadata mediaMetadataIsEnabledMessageCompanion;
        ClippingProperties clippingPropertiesColorUtils;
        RequestMetadata requestMetadataIsEnabledMessage;
        String str = (String) Assertions.FlutterError(bundle.getString(ArtificialStackFrames, ""));
        Bundle bundle2 = bundle.getBundle(WakelockPlusApiCodec);
        if (bundle2 == null) {
            liveConfigurationIsEnabledMessageCompanion = LiveConfiguration.IsEnabledMessageCompanion;
        } else {
            liveConfigurationIsEnabledMessageCompanion = LiveConfiguration.IsEnabledMessageCompanion(bundle2);
        }
        LiveConfiguration liveConfiguration = liveConfigurationIsEnabledMessageCompanion;
        Bundle bundle3 = bundle.getBundle(WakelockPlusApiCompanionExternalSyntheticLambda1);
        if (bundle3 == null) {
            mediaMetadataIsEnabledMessageCompanion = MediaMetadata.FlutterError;
        } else {
            mediaMetadataIsEnabledMessageCompanion = MediaMetadata.IsEnabledMessageCompanion(bundle3);
        }
        MediaMetadata mediaMetadata = mediaMetadataIsEnabledMessageCompanion;
        Bundle bundle4 = bundle.getBundle(WakelockPlusApiCompanion);
        if (bundle4 == null) {
            clippingPropertiesColorUtils = ClippingProperties.WakelockPlusApiCompanionExternalSyntheticLambda0;
        } else {
            clippingPropertiesColorUtils = ClippingConfiguration.ColorUtils(bundle4);
        }
        ClippingProperties clippingProperties = clippingPropertiesColorUtils;
        Bundle bundle5 = bundle.getBundle(WakelockPlusApiCompanionExternalSyntheticLambda0);
        if (bundle5 == null) {
            requestMetadataIsEnabledMessage = RequestMetadata.IsEnabledMessage;
        } else {
            requestMetadataIsEnabledMessage = RequestMetadata.IsEnabledMessage(bundle5);
        }
        RequestMetadata requestMetadata = requestMetadataIsEnabledMessage;
        Bundle bundle6 = bundle.getBundle(WakelockPlusApiCompanioncodec2);
        return new MediaItem(str, clippingProperties, bundle6 == null ? null : LocalConfiguration.ColorUtilsCompanion(bundle6), liveConfiguration, mediaMetadata, requestMetadata);
    }
}
