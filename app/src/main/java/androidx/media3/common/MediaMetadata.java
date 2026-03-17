package androidx.media3.common;

import android.net.Uri;
import android.os.Bundle;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.google.common.base.Objects;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class MediaMetadata {
    public final CharSequence ArtificialStackFrames;
    public final CharSequence ColorUtils;
    public final CharSequence ColorUtilsCompanion;

    @Deprecated
    public final Integer CoroutineDebuggingKt;
    public final Integer ICustomTabsCallback;
    public final Boolean ICustomTabsCallbackDefault;
    public final Integer ICustomTabsCallbackStub;
    public final Integer ICustomTabsCallbackStubProxy;
    public final Rating ICustomTabsCallback_Parcel;
    public final Integer ICustomTabsService;
    public final Integer ICustomTabsServiceDefault;
    public final CharSequence ICustomTabsServiceStub;
    public final CharSequence ICustomTabsServiceStubProxy;
    public final CharSequence ICustomTabsService_Parcel;
    public final Integer IEngagementSignalsCallback;
    public final Integer IEngagementSignalsCallbackDefault;
    public final CharSequence IEngagementSignalsCallbackStub;
    public final Integer IEngagementSignalsCallbackStubProxy;
    public final Rating IEngagementSignalsCallback_Parcel;
    public final Integer IPostMessageService;
    public final Integer IPostMessageServiceDefault;

    @Deprecated
    public final Integer IPostMessageServiceStub;
    public final CharSequence IsEnabledMessage;
    public final byte[] IsEnabledMessageCompanion;
    public final CharSequence Messages_gKt;
    public final CharSequence ToggleMessage;
    public final CharSequence ToggleMessageCompanion;
    public final Integer WakelockPlusApi;
    public final CharSequence WakelockPlusApiCodec;
    public final Uri WakelockPlusApiCompanion;
    public final Bundle WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final Integer WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final Long WakelockPlusApiCompanioncodec2;
    public final CharSequence _BOUNDARY;
    public final Boolean _CREATION;
    public static final MediaMetadata FlutterError = new MediaMetadata(new Builder(), 0);
    private static final String MediaBrowserCompatApi21Impl = Util.WakelockPlusApi(0);
    private static final String ITrustedWebActivityCallbackDefault = Util.WakelockPlusApi(1);
    private static final String ITrustedWebActivityCallback = Util.WakelockPlusApi(2);
    private static final String IPostMessageServiceStubProxy = Util.WakelockPlusApi(3);
    private static final String ITrustedWebActivityServiceStubProxy = Util.WakelockPlusApi(4);
    private static final String MediaBrowserCompatCallbackHandler = Util.WakelockPlusApi(5);
    private static final String ITrustedWebActivityService_Parcel = Util.WakelockPlusApi(6);
    private static final String MediaBrowserCompatCustomActionResultReceiver = Util.WakelockPlusApi(8);
    private static final String IconCompatParcelizer = Util.WakelockPlusApi(9);
    private static final String IPostMessageService_Parcel = Util.WakelockPlusApi(10);
    private static final String ITrustedWebActivityServiceDefault = Util.WakelockPlusApi(11);
    private static final String MediaBrowserCompatItemCallback = Util.WakelockPlusApi(12);
    private static final String MediaBrowserCompatConnectionCallbackConnectionCallbackApi21 = Util.WakelockPlusApi(13);
    private static final String RemoteActionCompatParcelizer = Util.WakelockPlusApi(14);
    private static final String INotificationSideChannelStub = Util.WakelockPlusApi(15);
    private static final String AudioAttributesImplApi26Parcelizer = Util.WakelockPlusApi(16);
    private static final String AudioAttributesCompatParcelizer = Util.WakelockPlusApi(17);
    private static final String write = Util.WakelockPlusApi(18);
    private static final String AudioAttributesImplBaseParcelizer = Util.WakelockPlusApi(19);
    private static final String MediaBrowserCompat = Util.WakelockPlusApi(20);
    private static final String AudioAttributesImplApi21Parcelizer = Util.WakelockPlusApi(21);
    private static final String MediaBrowserCompatConnectionCallbackConnectionCallbackInternal = Util.WakelockPlusApi(22);
    private static final String ITrustedWebActivityCallbackStub = Util.WakelockPlusApi(23);
    private static final String ITrustedWebActivityCallback_Parcel = Util.WakelockPlusApi(24);
    private static final String INotificationSideChannel = Util.WakelockPlusApi(25);
    private static final String MediaBrowserCompatCustomActionCallback = Util.WakelockPlusApi(26);
    private static final String read = Util.WakelockPlusApi(27);
    private static final String ITrustedWebActivityService = Util.WakelockPlusApi(28);
    private static final String ITrustedWebActivityCallbackStubProxy = Util.WakelockPlusApi(29);
    private static final String MediaBrowserCompatConnectionCallback = Util.WakelockPlusApi(30);
    private static final String INotificationSideChannelStubProxy = Util.WakelockPlusApi(31);
    private static final String INotificationSideChannel_Parcel = Util.WakelockPlusApi(32);
    private static final String ITrustedWebActivityServiceStub = Util.WakelockPlusApi(33);
    private static final String INotificationSideChannelDefault = Util.WakelockPlusApi(1000);

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Deprecated
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface FolderType {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface MediaType {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface PictureType {
    }

    public /* synthetic */ MediaMetadata(Builder builder, byte b) {
        this(builder);
    }

    public static final class Builder {
        public CharSequence ArtificialStackFrames;
        CharSequence ColorUtils;
        public CharSequence ColorUtilsCompanion;
        Rating CoroutineDebuggingKt;
        public CharSequence FlutterError;
        Integer ICustomTabsCallback;
        Boolean ICustomTabsCallbackDefault;
        public Integer ICustomTabsCallbackStub;
        public Integer ICustomTabsCallbackStubProxy;
        public Integer ICustomTabsCallback_Parcel;
        public CharSequence ICustomTabsService;
        public Integer ICustomTabsServiceDefault;
        public Integer ICustomTabsServiceStub;
        CharSequence ICustomTabsServiceStubProxy;
        Integer ICustomTabsService_Parcel;
        public Integer IEngagementSignalsCallback;
        public CharSequence IEngagementSignalsCallbackDefault;
        private Integer IEngagementSignalsCallbackStub;
        public CharSequence IEngagementSignalsCallbackStubProxy;
        Rating IPostMessageService;
        private byte[] IPostMessageServiceDefault;
        public CharSequence IsEnabledMessage;
        Uri IsEnabledMessageCompanion;
        public CharSequence Messages_gKt;
        public CharSequence ToggleMessage;
        public CharSequence ToggleMessageCompanion;
        Integer WakelockPlusApi;
        Long WakelockPlusApiCodec;
        CharSequence WakelockPlusApiCompanion;
        Boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
        Integer WakelockPlusApiCompanionExternalSyntheticLambda1;
        Bundle WakelockPlusApiCompanioncodec2;
        public Integer _BOUNDARY;
        public Integer _CREATION;

        public /* synthetic */ Builder(MediaMetadata mediaMetadata, byte b) {
            this(mediaMetadata);
        }

        public Builder() {
        }

        private Builder(MediaMetadata mediaMetadata) {
            this.IEngagementSignalsCallbackDefault = mediaMetadata.ICustomTabsServiceStubProxy;
            this.FlutterError = mediaMetadata.ColorUtilsCompanion;
            this.IsEnabledMessage = mediaMetadata.ColorUtils;
            this.ColorUtilsCompanion = mediaMetadata.IsEnabledMessage;
            this.WakelockPlusApiCompanion = mediaMetadata.WakelockPlusApiCodec;
            this.ICustomTabsServiceStubProxy = mediaMetadata.ICustomTabsServiceStub;
            this.ToggleMessage = mediaMetadata.ArtificialStackFrames;
            this.WakelockPlusApiCodec = mediaMetadata.WakelockPlusApiCompanioncodec2;
            this.IPostMessageService = mediaMetadata.IEngagementSignalsCallback_Parcel;
            this.CoroutineDebuggingKt = mediaMetadata.ICustomTabsCallback_Parcel;
            this.IPostMessageServiceDefault = mediaMetadata.IsEnabledMessageCompanion;
            this.IEngagementSignalsCallbackStub = mediaMetadata.WakelockPlusApi;
            this.IsEnabledMessageCompanion = mediaMetadata.WakelockPlusApiCompanion;
            this.ICustomTabsServiceStub = mediaMetadata.IEngagementSignalsCallbackStubProxy;
            this.IEngagementSignalsCallback = mediaMetadata.IPostMessageService;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = mediaMetadata.CoroutineDebuggingKt;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = mediaMetadata.ICustomTabsCallbackDefault;
            this.ICustomTabsCallbackDefault = mediaMetadata._CREATION;
            this.ICustomTabsCallback_Parcel = mediaMetadata.ICustomTabsCallbackStub;
            this._BOUNDARY = mediaMetadata.ICustomTabsServiceDefault;
            this._CREATION = mediaMetadata.ICustomTabsCallbackStubProxy;
            this.ICustomTabsCallbackStubProxy = mediaMetadata.IEngagementSignalsCallbackDefault;
            this.ICustomTabsServiceDefault = mediaMetadata.IEngagementSignalsCallback;
            this.ICustomTabsCallbackStub = mediaMetadata.ICustomTabsService;
            this.IEngagementSignalsCallbackStubProxy = mediaMetadata.IEngagementSignalsCallbackStub;
            this.ToggleMessageCompanion = mediaMetadata.ToggleMessage;
            this.Messages_gKt = mediaMetadata.ToggleMessageCompanion;
            this.WakelockPlusApi = mediaMetadata.WakelockPlusApiCompanionExternalSyntheticLambda1;
            this.ICustomTabsService_Parcel = mediaMetadata.IPostMessageServiceDefault;
            this.ArtificialStackFrames = mediaMetadata._BOUNDARY;
            this.ColorUtils = mediaMetadata.Messages_gKt;
            this.ICustomTabsService = mediaMetadata.ICustomTabsService_Parcel;
            this.ICustomTabsCallback = mediaMetadata.ICustomTabsCallback;
            this.WakelockPlusApiCompanioncodec2 = mediaMetadata.WakelockPlusApiCompanionExternalSyntheticLambda0;
        }

        public final Builder ColorUtilsCompanion(byte[] bArr, Integer num) {
            this.IPostMessageServiceDefault = bArr == null ? null : (byte[]) bArr.clone();
            this.IEngagementSignalsCallbackStub = num;
            return this;
        }

        public final Builder ColorUtilsCompanion(byte[] bArr, int i) {
            if (this.IPostMessageServiceDefault == null || Util.IsEnabledMessageCompanion((Object) Integer.valueOf(i), (Object) 3) || !Util.IsEnabledMessageCompanion((Object) this.IEngagementSignalsCallbackStub, (Object) 3)) {
                this.IPostMessageServiceDefault = (byte[]) bArr.clone();
                this.IEngagementSignalsCallbackStub = Integer.valueOf(i);
            }
            return this;
        }

        public final Builder ColorUtilsCompanion(List<Metadata> list) {
            for (int i = 0; i < list.size(); i++) {
                Metadata metadata = list.get(i);
                for (int i2 = 0; i2 < metadata.entries.length; i2++) {
                    metadata.entries[i2].FlutterError(this);
                }
            }
            return this;
        }

        public final Builder IsEnabledMessageCompanion(MediaMetadata mediaMetadata) {
            if (mediaMetadata == null) {
                return this;
            }
            if (mediaMetadata.ICustomTabsServiceStubProxy != null) {
                this.IEngagementSignalsCallbackDefault = mediaMetadata.ICustomTabsServiceStubProxy;
            }
            if (mediaMetadata.ColorUtilsCompanion != null) {
                this.FlutterError = mediaMetadata.ColorUtilsCompanion;
            }
            if (mediaMetadata.ColorUtils != null) {
                this.IsEnabledMessage = mediaMetadata.ColorUtils;
            }
            if (mediaMetadata.IsEnabledMessage != null) {
                this.ColorUtilsCompanion = mediaMetadata.IsEnabledMessage;
            }
            if (mediaMetadata.WakelockPlusApiCodec != null) {
                this.WakelockPlusApiCompanion = mediaMetadata.WakelockPlusApiCodec;
            }
            if (mediaMetadata.ICustomTabsServiceStub != null) {
                this.ICustomTabsServiceStubProxy = mediaMetadata.ICustomTabsServiceStub;
            }
            if (mediaMetadata.ArtificialStackFrames != null) {
                this.ToggleMessage = mediaMetadata.ArtificialStackFrames;
            }
            if (mediaMetadata.WakelockPlusApiCompanioncodec2 != null) {
                Long l = mediaMetadata.WakelockPlusApiCompanioncodec2;
                Assertions.ColorUtilsCompanion(l == null || l.longValue() >= 0);
                this.WakelockPlusApiCodec = l;
            }
            if (mediaMetadata.IEngagementSignalsCallback_Parcel != null) {
                this.IPostMessageService = mediaMetadata.IEngagementSignalsCallback_Parcel;
            }
            if (mediaMetadata.ICustomTabsCallback_Parcel != null) {
                this.CoroutineDebuggingKt = mediaMetadata.ICustomTabsCallback_Parcel;
            }
            if (mediaMetadata.WakelockPlusApiCompanion != null || mediaMetadata.IsEnabledMessageCompanion != null) {
                this.IsEnabledMessageCompanion = mediaMetadata.WakelockPlusApiCompanion;
                byte[] bArr = mediaMetadata.IsEnabledMessageCompanion;
                Integer num = mediaMetadata.WakelockPlusApi;
                this.IPostMessageServiceDefault = bArr == null ? null : (byte[]) bArr.clone();
                this.IEngagementSignalsCallbackStub = num;
            }
            if (mediaMetadata.IEngagementSignalsCallbackStubProxy != null) {
                this.ICustomTabsServiceStub = mediaMetadata.IEngagementSignalsCallbackStubProxy;
            }
            if (mediaMetadata.IPostMessageService != null) {
                this.IEngagementSignalsCallback = mediaMetadata.IPostMessageService;
            }
            if (mediaMetadata.CoroutineDebuggingKt != null) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = mediaMetadata.CoroutineDebuggingKt;
            }
            if (mediaMetadata.ICustomTabsCallbackDefault != null) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = mediaMetadata.ICustomTabsCallbackDefault;
            }
            if (mediaMetadata._CREATION != null) {
                this.ICustomTabsCallbackDefault = mediaMetadata._CREATION;
            }
            if (mediaMetadata.IPostMessageServiceStub != null) {
                this.ICustomTabsCallback_Parcel = mediaMetadata.IPostMessageServiceStub;
            }
            if (mediaMetadata.ICustomTabsCallbackStub != null) {
                this.ICustomTabsCallback_Parcel = mediaMetadata.ICustomTabsCallbackStub;
            }
            if (mediaMetadata.ICustomTabsServiceDefault != null) {
                this._BOUNDARY = mediaMetadata.ICustomTabsServiceDefault;
            }
            if (mediaMetadata.ICustomTabsCallbackStubProxy != null) {
                this._CREATION = mediaMetadata.ICustomTabsCallbackStubProxy;
            }
            if (mediaMetadata.IEngagementSignalsCallbackDefault != null) {
                this.ICustomTabsCallbackStubProxy = mediaMetadata.IEngagementSignalsCallbackDefault;
            }
            if (mediaMetadata.IEngagementSignalsCallback != null) {
                this.ICustomTabsServiceDefault = mediaMetadata.IEngagementSignalsCallback;
            }
            if (mediaMetadata.ICustomTabsService != null) {
                this.ICustomTabsCallbackStub = mediaMetadata.ICustomTabsService;
            }
            if (mediaMetadata.IEngagementSignalsCallbackStub != null) {
                this.IEngagementSignalsCallbackStubProxy = mediaMetadata.IEngagementSignalsCallbackStub;
            }
            if (mediaMetadata.ToggleMessage != null) {
                this.ToggleMessageCompanion = mediaMetadata.ToggleMessage;
            }
            if (mediaMetadata.ToggleMessageCompanion != null) {
                this.Messages_gKt = mediaMetadata.ToggleMessageCompanion;
            }
            if (mediaMetadata.WakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
                this.WakelockPlusApi = mediaMetadata.WakelockPlusApiCompanionExternalSyntheticLambda1;
            }
            if (mediaMetadata.IPostMessageServiceDefault != null) {
                this.ICustomTabsService_Parcel = mediaMetadata.IPostMessageServiceDefault;
            }
            if (mediaMetadata._BOUNDARY != null) {
                this.ArtificialStackFrames = mediaMetadata._BOUNDARY;
            }
            if (mediaMetadata.Messages_gKt != null) {
                this.ColorUtils = mediaMetadata.Messages_gKt;
            }
            if (mediaMetadata.ICustomTabsService_Parcel != null) {
                this.ICustomTabsService = mediaMetadata.ICustomTabsService_Parcel;
            }
            if (mediaMetadata.ICustomTabsCallback != null) {
                this.ICustomTabsCallback = mediaMetadata.ICustomTabsCallback;
            }
            if (mediaMetadata.WakelockPlusApiCompanionExternalSyntheticLambda0 != null) {
                this.WakelockPlusApiCompanioncodec2 = mediaMetadata.WakelockPlusApiCompanionExternalSyntheticLambda0;
            }
            return this;
        }
    }

    private MediaMetadata(Builder builder) {
        Boolean boolValueOf = builder.WakelockPlusApiCompanionExternalSyntheticLambda0;
        Integer numValueOf = builder.WakelockPlusApiCompanionExternalSyntheticLambda1;
        Integer numValueOf2 = builder.ICustomTabsCallback;
        int i = 1;
        int i2 = 0;
        int i3 = 0;
        if (boolValueOf != null) {
            if (!boolValueOf.booleanValue()) {
                numValueOf = -1;
            } else if (numValueOf == null || numValueOf.intValue() == -1) {
                if (numValueOf2 != null) {
                    switch (numValueOf2.intValue()) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                            break;
                        case 20:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        default:
                            i = 0;
                            break;
                        case 21:
                            i = 2;
                            break;
                        case 22:
                            i = 3;
                            break;
                        case 23:
                            i = 4;
                            break;
                        case 24:
                            i = 5;
                            break;
                        case 25:
                            i = 6;
                            break;
                    }
                    i3 = i;
                }
                numValueOf = Integer.valueOf(i3);
            }
        } else if (numValueOf != null) {
            boolValueOf = Boolean.valueOf(numValueOf.intValue() != -1);
            if (boolValueOf.booleanValue() && numValueOf2 == null) {
                switch (numValueOf.intValue()) {
                    case 1:
                        break;
                    case 2:
                        i2 = 21;
                        break;
                    case 3:
                        i2 = 22;
                        break;
                    case 4:
                        i2 = 23;
                        break;
                    case 5:
                        i2 = 24;
                        break;
                    case 6:
                        i2 = 25;
                        break;
                    default:
                        i2 = 20;
                        break;
                }
                numValueOf2 = Integer.valueOf(i2);
            }
        }
        this.ICustomTabsServiceStubProxy = builder.IEngagementSignalsCallbackDefault;
        this.ColorUtilsCompanion = builder.FlutterError;
        this.ColorUtils = builder.IsEnabledMessage;
        this.IsEnabledMessage = builder.ColorUtilsCompanion;
        this.WakelockPlusApiCodec = builder.WakelockPlusApiCompanion;
        this.ICustomTabsServiceStub = builder.ICustomTabsServiceStubProxy;
        this.ArtificialStackFrames = builder.ToggleMessage;
        this.WakelockPlusApiCompanioncodec2 = builder.WakelockPlusApiCodec;
        this.IEngagementSignalsCallback_Parcel = builder.IPostMessageService;
        this.ICustomTabsCallback_Parcel = builder.CoroutineDebuggingKt;
        this.IsEnabledMessageCompanion = builder.IPostMessageServiceDefault;
        this.WakelockPlusApi = builder.IEngagementSignalsCallbackStub;
        this.WakelockPlusApiCompanion = builder.IsEnabledMessageCompanion;
        this.IEngagementSignalsCallbackStubProxy = builder.ICustomTabsServiceStub;
        this.IPostMessageService = builder.IEngagementSignalsCallback;
        this.CoroutineDebuggingKt = numValueOf;
        this.ICustomTabsCallbackDefault = boolValueOf;
        this._CREATION = builder.ICustomTabsCallbackDefault;
        this.IPostMessageServiceStub = builder.ICustomTabsCallback_Parcel;
        this.ICustomTabsCallbackStub = builder.ICustomTabsCallback_Parcel;
        this.ICustomTabsServiceDefault = builder._BOUNDARY;
        this.ICustomTabsCallbackStubProxy = builder._CREATION;
        this.IEngagementSignalsCallbackDefault = builder.ICustomTabsCallbackStubProxy;
        this.IEngagementSignalsCallback = builder.ICustomTabsServiceDefault;
        this.ICustomTabsService = builder.ICustomTabsCallbackStub;
        this.IEngagementSignalsCallbackStub = builder.IEngagementSignalsCallbackStubProxy;
        this.ToggleMessage = builder.ToggleMessageCompanion;
        this.ToggleMessageCompanion = builder.Messages_gKt;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = builder.WakelockPlusApi;
        this.IPostMessageServiceDefault = builder.ICustomTabsService_Parcel;
        this._BOUNDARY = builder.ArtificialStackFrames;
        this.Messages_gKt = builder.ColorUtils;
        this.ICustomTabsService_Parcel = builder.ICustomTabsService;
        this.ICustomTabsCallback = numValueOf2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = builder.WakelockPlusApiCompanioncodec2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MediaMetadata mediaMetadata = (MediaMetadata) obj;
        if (Util.IsEnabledMessageCompanion(this.ICustomTabsServiceStubProxy, mediaMetadata.ICustomTabsServiceStubProxy) && Util.IsEnabledMessageCompanion(this.ColorUtilsCompanion, mediaMetadata.ColorUtilsCompanion) && Util.IsEnabledMessageCompanion(this.ColorUtils, mediaMetadata.ColorUtils) && Util.IsEnabledMessageCompanion(this.IsEnabledMessage, mediaMetadata.IsEnabledMessage) && Util.IsEnabledMessageCompanion(this.WakelockPlusApiCodec, mediaMetadata.WakelockPlusApiCodec) && Util.IsEnabledMessageCompanion(this.ICustomTabsServiceStub, mediaMetadata.ICustomTabsServiceStub) && Util.IsEnabledMessageCompanion(this.ArtificialStackFrames, mediaMetadata.ArtificialStackFrames) && Util.IsEnabledMessageCompanion(this.WakelockPlusApiCompanioncodec2, mediaMetadata.WakelockPlusApiCompanioncodec2) && Util.IsEnabledMessageCompanion(this.IEngagementSignalsCallback_Parcel, mediaMetadata.IEngagementSignalsCallback_Parcel) && Util.IsEnabledMessageCompanion(this.ICustomTabsCallback_Parcel, mediaMetadata.ICustomTabsCallback_Parcel) && Arrays.equals(this.IsEnabledMessageCompanion, mediaMetadata.IsEnabledMessageCompanion) && Util.IsEnabledMessageCompanion(this.WakelockPlusApi, mediaMetadata.WakelockPlusApi) && Util.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion, mediaMetadata.WakelockPlusApiCompanion) && Util.IsEnabledMessageCompanion(this.IEngagementSignalsCallbackStubProxy, mediaMetadata.IEngagementSignalsCallbackStubProxy) && Util.IsEnabledMessageCompanion(this.IPostMessageService, mediaMetadata.IPostMessageService) && Util.IsEnabledMessageCompanion(this.CoroutineDebuggingKt, mediaMetadata.CoroutineDebuggingKt) && Util.IsEnabledMessageCompanion(this.ICustomTabsCallbackDefault, mediaMetadata.ICustomTabsCallbackDefault) && Util.IsEnabledMessageCompanion(this._CREATION, mediaMetadata._CREATION) && Util.IsEnabledMessageCompanion(this.ICustomTabsCallbackStub, mediaMetadata.ICustomTabsCallbackStub) && Util.IsEnabledMessageCompanion(this.ICustomTabsServiceDefault, mediaMetadata.ICustomTabsServiceDefault) && Util.IsEnabledMessageCompanion(this.ICustomTabsCallbackStubProxy, mediaMetadata.ICustomTabsCallbackStubProxy) && Util.IsEnabledMessageCompanion(this.IEngagementSignalsCallbackDefault, mediaMetadata.IEngagementSignalsCallbackDefault) && Util.IsEnabledMessageCompanion(this.IEngagementSignalsCallback, mediaMetadata.IEngagementSignalsCallback) && Util.IsEnabledMessageCompanion(this.ICustomTabsService, mediaMetadata.ICustomTabsService) && Util.IsEnabledMessageCompanion(this.IEngagementSignalsCallbackStub, mediaMetadata.IEngagementSignalsCallbackStub) && Util.IsEnabledMessageCompanion(this.ToggleMessage, mediaMetadata.ToggleMessage) && Util.IsEnabledMessageCompanion(this.ToggleMessageCompanion, mediaMetadata.ToggleMessageCompanion) && Util.IsEnabledMessageCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1, mediaMetadata.WakelockPlusApiCompanionExternalSyntheticLambda1) && Util.IsEnabledMessageCompanion(this.IPostMessageServiceDefault, mediaMetadata.IPostMessageServiceDefault) && Util.IsEnabledMessageCompanion(this._BOUNDARY, mediaMetadata._BOUNDARY) && Util.IsEnabledMessageCompanion(this.Messages_gKt, mediaMetadata.Messages_gKt) && Util.IsEnabledMessageCompanion(this.ICustomTabsService_Parcel, mediaMetadata.ICustomTabsService_Parcel) && Util.IsEnabledMessageCompanion(this.ICustomTabsCallback, mediaMetadata.ICustomTabsCallback)) {
            if ((this.WakelockPlusApiCompanionExternalSyntheticLambda0 == null) == (mediaMetadata.WakelockPlusApiCompanionExternalSyntheticLambda0 == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object[] objArr = new Object[34];
        objArr[0] = this.ICustomTabsServiceStubProxy;
        objArr[1] = this.ColorUtilsCompanion;
        objArr[2] = this.ColorUtils;
        objArr[3] = this.IsEnabledMessage;
        objArr[4] = this.WakelockPlusApiCodec;
        objArr[5] = this.ICustomTabsServiceStub;
        objArr[6] = this.ArtificialStackFrames;
        objArr[7] = this.WakelockPlusApiCompanioncodec2;
        objArr[8] = this.IEngagementSignalsCallback_Parcel;
        objArr[9] = this.ICustomTabsCallback_Parcel;
        objArr[10] = Integer.valueOf(Arrays.hashCode(this.IsEnabledMessageCompanion));
        objArr[11] = this.WakelockPlusApi;
        objArr[12] = this.WakelockPlusApiCompanion;
        objArr[13] = this.IEngagementSignalsCallbackStubProxy;
        objArr[14] = this.IPostMessageService;
        objArr[15] = this.CoroutineDebuggingKt;
        objArr[16] = this.ICustomTabsCallbackDefault;
        objArr[17] = this._CREATION;
        objArr[18] = this.ICustomTabsCallbackStub;
        objArr[19] = this.ICustomTabsServiceDefault;
        objArr[20] = this.ICustomTabsCallbackStubProxy;
        objArr[21] = this.IEngagementSignalsCallbackDefault;
        objArr[22] = this.IEngagementSignalsCallback;
        objArr[23] = this.ICustomTabsService;
        objArr[24] = this.IEngagementSignalsCallbackStub;
        objArr[25] = this.ToggleMessage;
        objArr[26] = this.ToggleMessageCompanion;
        objArr[27] = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        objArr[28] = this.IPostMessageServiceDefault;
        objArr[29] = this._BOUNDARY;
        objArr[30] = this.Messages_gKt;
        objArr[31] = this.ICustomTabsService_Parcel;
        objArr[32] = this.ICustomTabsCallback;
        objArr[33] = Boolean.valueOf(this.WakelockPlusApiCompanionExternalSyntheticLambda0 == null);
        return Objects.hashCode(objArr);
    }

    public static MediaMetadata IsEnabledMessageCompanion(Bundle bundle) {
        Bundle bundle2;
        Bundle bundle3;
        Builder builder = new Builder();
        builder.IEngagementSignalsCallbackDefault = bundle.getCharSequence(MediaBrowserCompatApi21Impl);
        builder.FlutterError = bundle.getCharSequence(ITrustedWebActivityCallbackDefault);
        builder.IsEnabledMessage = bundle.getCharSequence(ITrustedWebActivityCallback);
        builder.ColorUtilsCompanion = bundle.getCharSequence(IPostMessageServiceStubProxy);
        builder.WakelockPlusApiCompanion = bundle.getCharSequence(ITrustedWebActivityServiceStubProxy);
        builder.ICustomTabsServiceStubProxy = bundle.getCharSequence(MediaBrowserCompatCallbackHandler);
        builder.ToggleMessage = bundle.getCharSequence(ITrustedWebActivityService_Parcel);
        byte[] byteArray = bundle.getByteArray(IPostMessageService_Parcel);
        String str = ITrustedWebActivityCallbackStubProxy;
        Builder builderColorUtilsCompanion = builder.ColorUtilsCompanion(byteArray, bundle.containsKey(str) ? Integer.valueOf(bundle.getInt(str)) : null);
        builderColorUtilsCompanion.IsEnabledMessageCompanion = (Uri) bundle.getParcelable(ITrustedWebActivityServiceDefault);
        builderColorUtilsCompanion.IEngagementSignalsCallbackStubProxy = bundle.getCharSequence(MediaBrowserCompatConnectionCallbackConnectionCallbackInternal);
        builderColorUtilsCompanion.ToggleMessageCompanion = bundle.getCharSequence(ITrustedWebActivityCallbackStub);
        builderColorUtilsCompanion.Messages_gKt = bundle.getCharSequence(ITrustedWebActivityCallback_Parcel);
        builderColorUtilsCompanion.ArtificialStackFrames = bundle.getCharSequence(read);
        builderColorUtilsCompanion.ColorUtils = bundle.getCharSequence(ITrustedWebActivityService);
        builderColorUtilsCompanion.ICustomTabsService = bundle.getCharSequence(MediaBrowserCompatConnectionCallback);
        builderColorUtilsCompanion.WakelockPlusApiCompanioncodec2 = bundle.getBundle(INotificationSideChannelDefault);
        String str2 = MediaBrowserCompatCustomActionResultReceiver;
        if (bundle.containsKey(str2) && (bundle3 = bundle.getBundle(str2)) != null) {
            builder.IPostMessageService = Rating.IsEnabledMessage(bundle3);
        }
        String str3 = IconCompatParcelizer;
        if (bundle.containsKey(str3) && (bundle2 = bundle.getBundle(str3)) != null) {
            builder.CoroutineDebuggingKt = Rating.IsEnabledMessage(bundle2);
        }
        String str4 = ITrustedWebActivityServiceStub;
        byte b = 0;
        if (bundle.containsKey(str4)) {
            Long lValueOf = Long.valueOf(bundle.getLong(str4));
            Assertions.ColorUtilsCompanion(lValueOf == null || lValueOf.longValue() >= 0);
            builder.WakelockPlusApiCodec = lValueOf;
        }
        String str5 = MediaBrowserCompatItemCallback;
        if (bundle.containsKey(str5)) {
            builder.ICustomTabsServiceStub = Integer.valueOf(bundle.getInt(str5));
        }
        String str6 = MediaBrowserCompatConnectionCallbackConnectionCallbackApi21;
        if (bundle.containsKey(str6)) {
            builder.IEngagementSignalsCallback = Integer.valueOf(bundle.getInt(str6));
        }
        String str7 = RemoteActionCompatParcelizer;
        if (bundle.containsKey(str7)) {
            builder.WakelockPlusApiCompanionExternalSyntheticLambda1 = Integer.valueOf(bundle.getInt(str7));
        }
        String str8 = INotificationSideChannel_Parcel;
        if (bundle.containsKey(str8)) {
            builder.WakelockPlusApiCompanionExternalSyntheticLambda0 = Boolean.valueOf(bundle.getBoolean(str8));
        }
        String str9 = INotificationSideChannelStub;
        if (bundle.containsKey(str9)) {
            builder.ICustomTabsCallbackDefault = Boolean.valueOf(bundle.getBoolean(str9));
        }
        String str10 = AudioAttributesImplApi26Parcelizer;
        if (bundle.containsKey(str10)) {
            builder.ICustomTabsCallback_Parcel = Integer.valueOf(bundle.getInt(str10));
        }
        String str11 = AudioAttributesCompatParcelizer;
        if (bundle.containsKey(str11)) {
            builder._BOUNDARY = Integer.valueOf(bundle.getInt(str11));
        }
        String str12 = write;
        if (bundle.containsKey(str12)) {
            builder._CREATION = Integer.valueOf(bundle.getInt(str12));
        }
        String str13 = AudioAttributesImplBaseParcelizer;
        if (bundle.containsKey(str13)) {
            builder.ICustomTabsCallbackStubProxy = Integer.valueOf(bundle.getInt(str13));
        }
        String str14 = MediaBrowserCompat;
        if (bundle.containsKey(str14)) {
            builder.ICustomTabsServiceDefault = Integer.valueOf(bundle.getInt(str14));
        }
        String str15 = AudioAttributesImplApi21Parcelizer;
        if (bundle.containsKey(str15)) {
            builder.ICustomTabsCallbackStub = Integer.valueOf(bundle.getInt(str15));
        }
        String str16 = INotificationSideChannel;
        if (bundle.containsKey(str16)) {
            builder.WakelockPlusApi = Integer.valueOf(bundle.getInt(str16));
        }
        String str17 = MediaBrowserCompatCustomActionCallback;
        if (bundle.containsKey(str17)) {
            builder.ICustomTabsService_Parcel = Integer.valueOf(bundle.getInt(str17));
        }
        String str18 = INotificationSideChannelStubProxy;
        if (bundle.containsKey(str18)) {
            builder.ICustomTabsCallback = Integer.valueOf(bundle.getInt(str18));
        }
        return new MediaMetadata(builder, b);
    }
}
