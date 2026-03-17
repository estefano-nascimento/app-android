package androidx.media3.common;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.BundleCollectionUtil;
import androidx.media3.common.util.Util;
import com.dynatrace.android.agent.Global;
import com.google.common.base.Function;
import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableList;
import com.google.maps.android.BuildConfig;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public final class Format {
    public final float AudioAttributesCompatParcelizer;
    public final int AudioAttributesImplApi21Parcelizer;
    public final byte[] AudioAttributesImplApi26Parcelizer;
    public final int AudioAttributesImplBaseParcelizer;
    public final int IEngagementSignalsCallbackStubProxy;
    public final int IEngagementSignalsCallback_Parcel;
    public final int INotificationSideChannel;
    public final List<byte[]> INotificationSideChannelDefault;
    public final int INotificationSideChannelStub;
    public final Metadata INotificationSideChannelStubProxy;
    public final String INotificationSideChannel_Parcel;
    public final int IPostMessageService;
    public final int IPostMessageServiceDefault;
    public final String IPostMessageServiceStub;
    public final int IPostMessageServiceStubProxy;
    public final String IPostMessageService_Parcel;
    public final int ITrustedWebActivityCallback;
    public final ColorInfo ITrustedWebActivityCallbackDefault;
    public final int ITrustedWebActivityCallbackStub;
    public final int ITrustedWebActivityCallbackStubProxy;
    public final Object ITrustedWebActivityCallback_Parcel;
    public final DrmInitData ITrustedWebActivityService;
    public final float ITrustedWebActivityServiceDefault;
    public final String ITrustedWebActivityServiceStub;
    public final List<Label> ITrustedWebActivityServiceStubProxy;
    public final String ITrustedWebActivityService_Parcel;
    public final int IconCompatParcelizer;
    public final long MediaBrowserCompat;
    public final String MediaBrowserCompatApi21Impl;
    public final int MediaBrowserCompatCallbackHandler;
    public final int MediaBrowserCompatConnectionCallback;
    public final int MediaBrowserCompatConnectionCallbackConnectionCallbackInternal;
    public final int MediaBrowserCompatCustomActionCallback;
    public final int MediaBrowserCompatItemCallback;
    private int MediaBrowserCompatMediaBrowserImpl;
    public final int RemoteActionCompatParcelizer;
    public final int read;
    public final int write;
    private static final Format MediaBrowserCompatCustomActionResultReceiver = new Format(new Builder(), 0);
    static final String WakelockPlusApiCodec = Util.WakelockPlusApi(0);
    static final String WakelockPlusApiCompanionExternalSyntheticLambda0 = Util.WakelockPlusApi(1);
    static final String _BOUNDARY = Util.WakelockPlusApi(2);
    static final String ICustomTabsServiceStubProxy = Util.WakelockPlusApi(3);
    static final String ICustomTabsServiceDefault = Util.WakelockPlusApi(4);
    static final String ColorUtilsCompanion = Util.WakelockPlusApi(5);
    static final String CoroutineDebuggingKt = Util.WakelockPlusApi(6);
    static final String FlutterError = Util.WakelockPlusApi(7);
    private static final String MediaBrowserCompatItemReceiver = Util.WakelockPlusApi(8);
    static final String WakelockPlusApi = Util.WakelockPlusApi(9);
    static final String ICustomTabsCallback_Parcel = Util.WakelockPlusApi(10);
    static final String _CREATION = Util.WakelockPlusApi(11);
    private static final String MediaBrowserCompatConnectionCallbackConnectionCallbackApi21 = Util.WakelockPlusApi(12);
    static final String ToggleMessageCompanion = Util.WakelockPlusApi(13);
    static final String IEngagementSignalsCallback = Util.WakelockPlusApi(14);
    static final String IEngagementSignalsCallbackStub = Util.WakelockPlusApi(15);
    static final String WakelockPlusApiCompanioncodec2 = Util.WakelockPlusApi(16);
    static final String WakelockPlusApiCompanionExternalSyntheticLambda1 = Util.WakelockPlusApi(17);
    static final String ICustomTabsCallbackStubProxy = Util.WakelockPlusApi(18);
    static final String ICustomTabsCallback = Util.WakelockPlusApi(19);
    static final String ICustomTabsService = Util.WakelockPlusApi(20);
    static final String IEngagementSignalsCallbackDefault = Util.WakelockPlusApi(21);
    static final String ColorUtils = Util.WakelockPlusApi(22);
    static final String IsEnabledMessageCompanion = Util.WakelockPlusApi(23);
    static final String ICustomTabsCallbackStub = Util.WakelockPlusApi(24);
    static final String ICustomTabsCallbackDefault = Util.WakelockPlusApi(25);
    static final String ToggleMessage = Util.WakelockPlusApi(26);
    static final String WakelockPlusApiCompanion = Util.WakelockPlusApi(27);
    static final String IsEnabledMessage = Util.WakelockPlusApi(28);
    static final String Messages_gKt = Util.WakelockPlusApi(29);
    static final String ICustomTabsService_Parcel = Util.WakelockPlusApi(30);
    static final String ICustomTabsServiceStub = Util.WakelockPlusApi(31);
    static final String ArtificialStackFrames = Util.WakelockPlusApi(32);

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface CueReplacementBehavior {
    }

    public /* synthetic */ Format(Builder builder, byte b) {
        this(builder);
    }

    public static final class Builder {
        public int ArtificialStackFrames;
        public ColorInfo ColorUtils;
        public String ColorUtilsCompanion;
        public String CoroutineDebuggingKt;
        public int FlutterError;
        public int ICustomTabsCallback;
        public List<Label> ICustomTabsCallbackDefault;
        public Metadata ICustomTabsCallbackStub;
        public int ICustomTabsCallbackStubProxy;
        public int ICustomTabsCallback_Parcel;
        public float ICustomTabsService;
        public int ICustomTabsServiceDefault;
        public int ICustomTabsServiceStub;
        public int ICustomTabsServiceStubProxy;
        public int ICustomTabsService_Parcel;
        public String IEngagementSignalsCallback;
        public byte[] IEngagementSignalsCallbackDefault;
        public int IEngagementSignalsCallbackStub;
        public int IEngagementSignalsCallbackStubProxy;
        public int IEngagementSignalsCallback_Parcel;
        public long IPostMessageService;
        public int IPostMessageServiceDefault;
        public int IPostMessageServiceStub;
        public int IsEnabledMessage;
        public int IsEnabledMessageCompanion;
        public DrmInitData Messages_gKt;
        public String ToggleMessage;
        public int ToggleMessageCompanion;
        public Object WakelockPlusApi;
        public int WakelockPlusApiCodec;
        public int WakelockPlusApiCompanion;
        public float WakelockPlusApiCompanionExternalSyntheticLambda0;
        public int WakelockPlusApiCompanionExternalSyntheticLambda1;
        public String WakelockPlusApiCompanioncodec2;
        public String _BOUNDARY;
        public List<byte[]> _CREATION;

        public /* synthetic */ Builder(Format format, byte b) {
            this(format);
        }

        public Builder() {
            this.ICustomTabsCallbackDefault = ImmutableList.of();
            this.IsEnabledMessageCompanion = -1;
            this.ICustomTabsServiceDefault = -1;
            this.ICustomTabsCallback = -1;
            this.ICustomTabsCallbackStubProxy = -1;
            this.IPostMessageService = Long.MAX_VALUE;
            this.IPostMessageServiceStub = -1;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = -1;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = -1.0f;
            this.ICustomTabsService = 1.0f;
            this.IEngagementSignalsCallbackStubProxy = -1;
            this.FlutterError = -1;
            this.ICustomTabsServiceStubProxy = -1;
            this.ICustomTabsCallback_Parcel = -1;
            this.IsEnabledMessage = -1;
            this.WakelockPlusApiCompanion = 1;
            this.IEngagementSignalsCallback_Parcel = -1;
            this.IPostMessageServiceDefault = -1;
            this.ToggleMessageCompanion = 0;
        }

        private Builder(Format format) {
            this.WakelockPlusApiCompanioncodec2 = format.ITrustedWebActivityServiceStub;
            this.CoroutineDebuggingKt = format.ITrustedWebActivityService_Parcel;
            this.ICustomTabsCallbackDefault = format.ITrustedWebActivityServiceStubProxy;
            this._BOUNDARY = format.INotificationSideChannel_Parcel;
            this.IEngagementSignalsCallbackStub = format.MediaBrowserCompatCallbackHandler;
            this.ICustomTabsService_Parcel = format.write;
            this.IsEnabledMessageCompanion = format.IEngagementSignalsCallback_Parcel;
            this.ICustomTabsServiceDefault = format.IconCompatParcelizer;
            this.ColorUtilsCompanion = format.IPostMessageServiceStub;
            this.ICustomTabsCallbackStub = format.INotificationSideChannelStubProxy;
            this.WakelockPlusApi = format.ITrustedWebActivityCallback_Parcel;
            this.ToggleMessage = format.IPostMessageService_Parcel;
            this.IEngagementSignalsCallback = format.MediaBrowserCompatApi21Impl;
            this.ICustomTabsCallback = format.RemoteActionCompatParcelizer;
            this.ICustomTabsCallbackStubProxy = format.INotificationSideChannelStub;
            this._CREATION = format.INotificationSideChannelDefault;
            this.Messages_gKt = format.ITrustedWebActivityService;
            this.IPostMessageService = format.MediaBrowserCompat;
            this.IPostMessageServiceStub = format.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = format.INotificationSideChannel;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = format.ITrustedWebActivityServiceDefault;
            this.ICustomTabsServiceStub = format.AudioAttributesImplApi21Parcelizer;
            this.ICustomTabsService = format.AudioAttributesCompatParcelizer;
            this.IEngagementSignalsCallbackDefault = format.AudioAttributesImplApi26Parcelizer;
            this.IEngagementSignalsCallbackStubProxy = format.MediaBrowserCompatConnectionCallback;
            this.ColorUtils = format.ITrustedWebActivityCallbackDefault;
            this.FlutterError = format.IPostMessageService;
            this.ICustomTabsServiceStubProxy = format.AudioAttributesImplBaseParcelizer;
            this.ICustomTabsCallback_Parcel = format.read;
            this.ArtificialStackFrames = format.ITrustedWebActivityCallbackStubProxy;
            this.WakelockPlusApiCodec = format.ITrustedWebActivityCallbackStub;
            this.IsEnabledMessage = format.IPostMessageServiceDefault;
            this.WakelockPlusApiCompanion = format.IPostMessageServiceStubProxy;
            this.IEngagementSignalsCallback_Parcel = format.MediaBrowserCompatItemCallback;
            this.IPostMessageServiceDefault = format.MediaBrowserCompatCustomActionCallback;
            this.ToggleMessageCompanion = format.ITrustedWebActivityCallback;
        }

        public final Builder IsEnabledMessageCompanion(int i) {
            this.WakelockPlusApiCompanioncodec2 = Integer.toString(i);
            return this;
        }

        public final Builder IsEnabledMessage(String str) {
            this.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames(str);
            return this;
        }

        public final Format IsEnabledMessage() {
            return new Format(this, (byte) 0);
        }

        public final Builder Messages_gKt(int i) {
            this.IPostMessageServiceStub = i;
            return this;
        }

        public final Builder WakelockPlusApiCompanion(int i) {
            this.IEngagementSignalsCallbackStub = i;
            return this;
        }

        public final Builder ToggleMessage(int i) {
            this.ICustomTabsServiceStubProxy = i;
            return this;
        }

        public final Builder ToggleMessageCompanion(int i) {
            this.ICustomTabsService_Parcel = i;
            return this;
        }

        public final Builder WakelockPlusApi(int i) {
            this.ICustomTabsServiceDefault = i;
            return this;
        }

        public final Builder FlutterError(Metadata metadata) {
            this.ICustomTabsCallbackStub = metadata;
            return this;
        }

        public final Builder ColorUtils(String str) {
            this._BOUNDARY = str;
            return this;
        }

        public final Builder IsEnabledMessageCompanion(List<byte[]> list) {
            this._CREATION = list;
            return this;
        }

        public final Builder ColorUtilsCompanion(int i) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i;
            return this;
        }

        public final Builder IsEnabledMessageCompanion(float f) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = f;
            return this;
        }

        public final Builder ColorUtilsCompanion(DrmInitData drmInitData) {
            this.Messages_gKt = drmInitData;
            return this;
        }

        public final Builder FlutterError(String str) {
            this.ColorUtilsCompanion = str;
            return this;
        }

        public final Builder ColorUtils(int i) {
            this.FlutterError = i;
            return this;
        }

        public final Builder FlutterError(int i) {
            this.IsEnabledMessageCompanion = i;
            return this;
        }

        public final Builder IsEnabledMessage(int i) {
            this.IsEnabledMessage = i;
            return this;
        }
    }

    private Format(Builder builder) {
        boolean z;
        String str;
        this.ITrustedWebActivityServiceStub = builder.WakelockPlusApiCompanioncodec2;
        String strMessages_gKt = Util.Messages_gKt(builder._BOUNDARY);
        this.INotificationSideChannel_Parcel = strMessages_gKt;
        if (!builder.ICustomTabsCallbackDefault.isEmpty() || builder.CoroutineDebuggingKt == null) {
            if (builder.ICustomTabsCallbackDefault.isEmpty() || builder.CoroutineDebuggingKt != null) {
                if (!builder.ICustomTabsCallbackDefault.isEmpty() || builder.CoroutineDebuggingKt != null) {
                    for (int i = 0; i < builder.ICustomTabsCallbackDefault.size(); i++) {
                        if (((Label) builder.ICustomTabsCallbackDefault.get(i)).IsEnabledMessage.equals(builder.CoroutineDebuggingKt)) {
                            z = true;
                            break;
                        }
                    }
                    z = false;
                    Assertions.FlutterError(z);
                    this.ITrustedWebActivityServiceStubProxy = builder.ICustomTabsCallbackDefault;
                    this.ITrustedWebActivityService_Parcel = builder.CoroutineDebuggingKt;
                } else {
                    z = true;
                    Assertions.FlutterError(z);
                    this.ITrustedWebActivityServiceStubProxy = builder.ICustomTabsCallbackDefault;
                    this.ITrustedWebActivityService_Parcel = builder.CoroutineDebuggingKt;
                }
            } else {
                this.ITrustedWebActivityServiceStubProxy = builder.ICustomTabsCallbackDefault;
                List list = builder.ICustomTabsCallbackDefault;
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Label label = (Label) it.next();
                        if (TextUtils.equals(label.FlutterError, strMessages_gKt)) {
                            str = label.IsEnabledMessage;
                            break;
                        }
                    } else {
                        str = ((Label) list.get(0)).IsEnabledMessage;
                        break;
                    }
                }
                this.ITrustedWebActivityService_Parcel = str;
            }
        } else {
            this.ITrustedWebActivityServiceStubProxy = ImmutableList.of(new Label(strMessages_gKt, builder.CoroutineDebuggingKt));
            this.ITrustedWebActivityService_Parcel = builder.CoroutineDebuggingKt;
        }
        this.MediaBrowserCompatCallbackHandler = builder.IEngagementSignalsCallbackStub;
        this.write = builder.ICustomTabsService_Parcel;
        int i2 = builder.IsEnabledMessageCompanion;
        this.IEngagementSignalsCallback_Parcel = i2;
        int i3 = builder.ICustomTabsServiceDefault;
        this.IconCompatParcelizer = i3;
        this.IEngagementSignalsCallbackStubProxy = i3 != -1 ? i3 : i2;
        this.IPostMessageServiceStub = builder.ColorUtilsCompanion;
        this.INotificationSideChannelStubProxy = builder.ICustomTabsCallbackStub;
        this.ITrustedWebActivityCallback_Parcel = builder.WakelockPlusApi;
        this.IPostMessageService_Parcel = builder.ToggleMessage;
        this.MediaBrowserCompatApi21Impl = builder.IEngagementSignalsCallback;
        this.RemoteActionCompatParcelizer = builder.ICustomTabsCallback;
        this.INotificationSideChannelStub = builder.ICustomTabsCallbackStubProxy;
        this.INotificationSideChannelDefault = builder._CREATION == null ? Collections.emptyList() : builder._CREATION;
        DrmInitData drmInitData = builder.Messages_gKt;
        this.ITrustedWebActivityService = drmInitData;
        this.MediaBrowserCompat = builder.IPostMessageService;
        this.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal = builder.IPostMessageServiceStub;
        this.INotificationSideChannel = builder.WakelockPlusApiCompanionExternalSyntheticLambda1;
        this.ITrustedWebActivityServiceDefault = builder.WakelockPlusApiCompanionExternalSyntheticLambda0;
        this.AudioAttributesImplApi21Parcelizer = builder.ICustomTabsServiceStub == -1 ? 0 : builder.ICustomTabsServiceStub;
        this.AudioAttributesCompatParcelizer = builder.ICustomTabsService == -1.0f ? 1.0f : builder.ICustomTabsService;
        this.AudioAttributesImplApi26Parcelizer = builder.IEngagementSignalsCallbackDefault;
        this.MediaBrowserCompatConnectionCallback = builder.IEngagementSignalsCallbackStubProxy;
        this.ITrustedWebActivityCallbackDefault = builder.ColorUtils;
        this.IPostMessageService = builder.FlutterError;
        this.AudioAttributesImplBaseParcelizer = builder.ICustomTabsServiceStubProxy;
        this.read = builder.ICustomTabsCallback_Parcel;
        this.ITrustedWebActivityCallbackStubProxy = builder.ArtificialStackFrames == -1 ? 0 : builder.ArtificialStackFrames;
        this.ITrustedWebActivityCallbackStub = builder.WakelockPlusApiCodec != -1 ? builder.WakelockPlusApiCodec : 0;
        this.IPostMessageServiceDefault = builder.IsEnabledMessage;
        this.IPostMessageServiceStubProxy = builder.WakelockPlusApiCompanion;
        this.MediaBrowserCompatItemCallback = builder.IEngagementSignalsCallback_Parcel;
        this.MediaBrowserCompatCustomActionCallback = builder.IPostMessageServiceDefault;
        if (builder.ToggleMessageCompanion != 0 || drmInitData == null) {
            this.ITrustedWebActivityCallback = builder.ToggleMessageCompanion;
        } else {
            this.ITrustedWebActivityCallback = 1;
        }
    }

    public final Format FlutterError(Format format) {
        String str;
        if (this == format) {
            return this;
        }
        int iIsEnabledMessageCompanion = MimeTypes.IsEnabledMessageCompanion(this.MediaBrowserCompatApi21Impl);
        String str2 = format.ITrustedWebActivityServiceStub;
        int i = format.MediaBrowserCompatItemCallback;
        int i2 = format.MediaBrowserCompatCustomActionCallback;
        String str3 = format.ITrustedWebActivityService_Parcel;
        if (str3 == null) {
            str3 = this.ITrustedWebActivityService_Parcel;
        }
        List<Label> list = !format.ITrustedWebActivityServiceStubProxy.isEmpty() ? format.ITrustedWebActivityServiceStubProxy : this.ITrustedWebActivityServiceStubProxy;
        String str4 = this.INotificationSideChannel_Parcel;
        if ((iIsEnabledMessageCompanion == 3 || iIsEnabledMessageCompanion == 1) && (str = format.INotificationSideChannel_Parcel) != null) {
            str4 = str;
        }
        int i3 = this.IEngagementSignalsCallback_Parcel;
        if (i3 == -1) {
            i3 = format.IEngagementSignalsCallback_Parcel;
        }
        int i4 = this.IconCompatParcelizer;
        if (i4 == -1) {
            i4 = format.IconCompatParcelizer;
        }
        String str5 = this.IPostMessageServiceStub;
        if (str5 == null) {
            String strIsEnabledMessage = Util.IsEnabledMessage(format.IPostMessageServiceStub, iIsEnabledMessageCompanion);
            if (Util.ToggleMessage(strIsEnabledMessage).length == 1) {
                str5 = strIsEnabledMessage;
            }
        }
        Metadata metadataIsEnabledMessageCompanion = this.INotificationSideChannelStubProxy;
        if (metadataIsEnabledMessageCompanion == null) {
            metadataIsEnabledMessageCompanion = format.INotificationSideChannelStubProxy;
        } else {
            Metadata metadata = format.INotificationSideChannelStubProxy;
            if (metadata != null) {
                metadataIsEnabledMessageCompanion = metadataIsEnabledMessageCompanion.IsEnabledMessageCompanion(metadata.entries);
            }
        }
        float f = this.ITrustedWebActivityServiceDefault;
        if (f == -1.0f && iIsEnabledMessageCompanion == 2) {
            f = format.ITrustedWebActivityServiceDefault;
        }
        int i5 = this.MediaBrowserCompatCallbackHandler;
        int i6 = format.MediaBrowserCompatCallbackHandler;
        int i7 = this.write;
        int i8 = format.write;
        DrmInitData drmInitDataColorUtils = DrmInitData.ColorUtils(format.ITrustedWebActivityService, this.ITrustedWebActivityService);
        float f2 = f;
        byte b = 0;
        Builder builder = new Builder(this, b);
        builder.WakelockPlusApiCompanioncodec2 = str2;
        builder.CoroutineDebuggingKt = str3;
        builder.ICustomTabsCallbackDefault = ImmutableList.copyOf((Collection) list);
        builder._BOUNDARY = str4;
        builder.IEngagementSignalsCallbackStub = i5 | i6;
        builder.ICustomTabsService_Parcel = i7 | i8;
        builder.IsEnabledMessageCompanion = i3;
        builder.ICustomTabsServiceDefault = i4;
        builder.ColorUtilsCompanion = str5;
        builder.ICustomTabsCallbackStub = metadataIsEnabledMessageCompanion;
        builder.Messages_gKt = drmInitDataColorUtils;
        builder.WakelockPlusApiCompanionExternalSyntheticLambda0 = f2;
        builder.IEngagementSignalsCallback_Parcel = i;
        builder.IPostMessageServiceDefault = i2;
        return new Format(builder, b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Format(");
        sb.append(this.ITrustedWebActivityServiceStub);
        sb.append(", ");
        sb.append(this.ITrustedWebActivityService_Parcel);
        sb.append(", ");
        sb.append(this.IPostMessageService_Parcel);
        sb.append(", ");
        sb.append(this.MediaBrowserCompatApi21Impl);
        sb.append(", ");
        sb.append(this.IPostMessageServiceStub);
        sb.append(", ");
        sb.append(this.IEngagementSignalsCallbackStubProxy);
        sb.append(", ");
        sb.append(this.INotificationSideChannel_Parcel);
        sb.append(", [");
        sb.append(this.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal);
        sb.append(", ");
        sb.append(this.INotificationSideChannel);
        sb.append(", ");
        sb.append(this.ITrustedWebActivityServiceDefault);
        sb.append(", ");
        sb.append(this.ITrustedWebActivityCallbackDefault);
        sb.append("], [");
        sb.append(this.IPostMessageService);
        sb.append(", ");
        sb.append(this.AudioAttributesImplBaseParcelizer);
        sb.append("])");
        return sb.toString();
    }

    public final int hashCode() {
        if (this.MediaBrowserCompatMediaBrowserImpl == 0) {
            String str = this.ITrustedWebActivityServiceStub;
            int iHashCode = str == null ? 0 : str.hashCode();
            String str2 = this.ITrustedWebActivityService_Parcel;
            int iHashCode2 = str2 == null ? 0 : str2.hashCode();
            int iHashCode3 = this.ITrustedWebActivityServiceStubProxy.hashCode();
            String str3 = this.INotificationSideChannel_Parcel;
            int iHashCode4 = str3 == null ? 0 : str3.hashCode();
            int i = this.MediaBrowserCompatCallbackHandler;
            int i2 = this.write;
            int i3 = this.IEngagementSignalsCallback_Parcel;
            int i4 = this.IconCompatParcelizer;
            String str4 = this.IPostMessageServiceStub;
            int iHashCode5 = str4 == null ? 0 : str4.hashCode();
            Metadata metadata = this.INotificationSideChannelStubProxy;
            int iHashCode6 = metadata == null ? 0 : metadata.hashCode();
            Object obj = this.ITrustedWebActivityCallback_Parcel;
            int iHashCode7 = obj == null ? 0 : obj.hashCode();
            String str5 = this.IPostMessageService_Parcel;
            int iHashCode8 = str5 == null ? 0 : str5.hashCode();
            String str6 = this.MediaBrowserCompatApi21Impl;
            int iHashCode9 = str6 != null ? str6.hashCode() : 0;
            int i5 = this.RemoteActionCompatParcelizer;
            int i6 = (int) this.MediaBrowserCompat;
            int i7 = this.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal;
            int i8 = this.INotificationSideChannel;
            this.MediaBrowserCompatMediaBrowserImpl = ((((((((((((((((((((((((((((((((((((((((((((((((((((((((((iHashCode + 527) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + i) * 31) + i2) * 31) + i3) * 31) + i4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + i5) * 31) + i6) * 31) + i7) * 31) + i8) * 31) + Float.floatToIntBits(this.ITrustedWebActivityServiceDefault)) * 31) + this.AudioAttributesImplApi21Parcelizer) * 31) + Float.floatToIntBits(this.AudioAttributesCompatParcelizer)) * 31) + this.MediaBrowserCompatConnectionCallback) * 31) + this.IPostMessageService) * 31) + this.AudioAttributesImplBaseParcelizer) * 31) + this.read) * 31) + this.ITrustedWebActivityCallbackStubProxy) * 31) + this.ITrustedWebActivityCallbackStub) * 31) + this.IPostMessageServiceDefault) * 31) + this.MediaBrowserCompatItemCallback) * 31) + this.MediaBrowserCompatCustomActionCallback) * 31) + this.ITrustedWebActivityCallback;
        }
        return this.MediaBrowserCompatMediaBrowserImpl;
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Format format = (Format) obj;
        int i2 = this.MediaBrowserCompatMediaBrowserImpl;
        if (i2 == 0 || (i = format.MediaBrowserCompatMediaBrowserImpl) == 0 || i2 == i) {
            return this.MediaBrowserCompatCallbackHandler == format.MediaBrowserCompatCallbackHandler && this.write == format.write && this.IEngagementSignalsCallback_Parcel == format.IEngagementSignalsCallback_Parcel && this.IconCompatParcelizer == format.IconCompatParcelizer && this.RemoteActionCompatParcelizer == format.RemoteActionCompatParcelizer && this.MediaBrowserCompat == format.MediaBrowserCompat && this.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal == format.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal && this.INotificationSideChannel == format.INotificationSideChannel && this.AudioAttributesImplApi21Parcelizer == format.AudioAttributesImplApi21Parcelizer && this.MediaBrowserCompatConnectionCallback == format.MediaBrowserCompatConnectionCallback && this.IPostMessageService == format.IPostMessageService && this.AudioAttributesImplBaseParcelizer == format.AudioAttributesImplBaseParcelizer && this.read == format.read && this.ITrustedWebActivityCallbackStubProxy == format.ITrustedWebActivityCallbackStubProxy && this.ITrustedWebActivityCallbackStub == format.ITrustedWebActivityCallbackStub && this.IPostMessageServiceDefault == format.IPostMessageServiceDefault && this.MediaBrowserCompatItemCallback == format.MediaBrowserCompatItemCallback && this.MediaBrowserCompatCustomActionCallback == format.MediaBrowserCompatCustomActionCallback && this.ITrustedWebActivityCallback == format.ITrustedWebActivityCallback && Float.compare(this.ITrustedWebActivityServiceDefault, format.ITrustedWebActivityServiceDefault) == 0 && Float.compare(this.AudioAttributesCompatParcelizer, format.AudioAttributesCompatParcelizer) == 0 && Objects.equals(this.ITrustedWebActivityServiceStub, format.ITrustedWebActivityServiceStub) && Objects.equals(this.ITrustedWebActivityService_Parcel, format.ITrustedWebActivityService_Parcel) && this.ITrustedWebActivityServiceStubProxy.equals(format.ITrustedWebActivityServiceStubProxy) && Objects.equals(this.IPostMessageServiceStub, format.IPostMessageServiceStub) && Objects.equals(this.IPostMessageService_Parcel, format.IPostMessageService_Parcel) && Objects.equals(this.MediaBrowserCompatApi21Impl, format.MediaBrowserCompatApi21Impl) && Objects.equals(this.INotificationSideChannel_Parcel, format.INotificationSideChannel_Parcel) && Arrays.equals(this.AudioAttributesImplApi26Parcelizer, format.AudioAttributesImplApi26Parcelizer) && Objects.equals(this.INotificationSideChannelStubProxy, format.INotificationSideChannelStubProxy) && Objects.equals(this.ITrustedWebActivityCallbackDefault, format.ITrustedWebActivityCallbackDefault) && Objects.equals(this.ITrustedWebActivityService, format.ITrustedWebActivityService) && IsEnabledMessage(format) && Objects.equals(this.ITrustedWebActivityCallback_Parcel, format.ITrustedWebActivityCallback_Parcel);
        }
        return false;
    }

    public final boolean IsEnabledMessage(Format format) {
        if (this.INotificationSideChannelDefault.size() != format.INotificationSideChannelDefault.size()) {
            return false;
        }
        for (int i = 0; i < this.INotificationSideChannelDefault.size(); i++) {
            if (!Arrays.equals(this.INotificationSideChannelDefault.get(i), format.INotificationSideChannelDefault.get(i))) {
                return false;
            }
        }
        return true;
    }

    public static String ColorUtilsCompanion(Format format) {
        if (format == null) {
            return BuildConfig.TRAVIS;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("id=");
        sb.append(format.ITrustedWebActivityServiceStub);
        sb.append(", mimeType=");
        sb.append(format.MediaBrowserCompatApi21Impl);
        if (format.IPostMessageService_Parcel != null) {
            sb.append(", container=");
            sb.append(format.IPostMessageService_Parcel);
        }
        if (format.IEngagementSignalsCallbackStubProxy != -1) {
            sb.append(", bitrate=");
            sb.append(format.IEngagementSignalsCallbackStubProxy);
        }
        if (format.IPostMessageServiceStub != null) {
            sb.append(", codecs=");
            sb.append(format.IPostMessageServiceStub);
        }
        if (format.ITrustedWebActivityService != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (int i = 0; i < format.ITrustedWebActivityService.schemeDataCount; i++) {
                UUID uuid = format.ITrustedWebActivityService.schemeDatas[i].uuid;
                if (uuid.equals(C.IsEnabledMessage)) {
                    linkedHashSet.add(com.appsamurai.storyly.exoplayer2.common.C.CENC_TYPE_cenc);
                } else if (uuid.equals(C.ColorUtilsCompanion)) {
                    linkedHashSet.add("clearkey");
                } else if (uuid.equals(C.IsEnabledMessageCompanion)) {
                    linkedHashSet.add("playready");
                } else if (uuid.equals(C.FlutterError)) {
                    linkedHashSet.add("widevine");
                } else if (uuid.equals(C.ColorUtils)) {
                    linkedHashSet.add("universal");
                } else {
                    StringBuilder sb2 = new StringBuilder("unknown (");
                    sb2.append(uuid);
                    sb2.append(")");
                    linkedHashSet.add(sb2.toString());
                }
            }
            sb.append(", drm=[");
            Joiner.on(',').appendTo(sb, (Iterable<? extends Object>) linkedHashSet);
            sb.append(']');
        }
        if (format.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal != -1 && format.INotificationSideChannel != -1) {
            sb.append(", res=");
            sb.append(format.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal);
            sb.append("x");
            sb.append(format.INotificationSideChannel);
        }
        ColorInfo colorInfo = format.ITrustedWebActivityCallbackDefault;
        if (colorInfo != null && colorInfo.ColorUtils()) {
            sb.append(", color=");
            sb.append(format.ITrustedWebActivityCallbackDefault.IsEnabledMessageCompanion());
        }
        if (format.ITrustedWebActivityServiceDefault != -1.0f) {
            sb.append(", fps=");
            sb.append(format.ITrustedWebActivityServiceDefault);
        }
        if (format.IPostMessageService != -1) {
            sb.append(", channels=");
            sb.append(format.IPostMessageService);
        }
        if (format.AudioAttributesImplBaseParcelizer != -1) {
            sb.append(", sample_rate=");
            sb.append(format.AudioAttributesImplBaseParcelizer);
        }
        if (format.INotificationSideChannel_Parcel != null) {
            sb.append(", language=");
            sb.append(format.INotificationSideChannel_Parcel);
        }
        if (!format.ITrustedWebActivityServiceStubProxy.isEmpty()) {
            sb.append(", labels=[");
            Joiner.on(',').appendTo(sb, (Iterable<? extends Object>) format.ITrustedWebActivityServiceStubProxy);
            sb.append("]");
        }
        if (format.MediaBrowserCompatCallbackHandler != 0) {
            sb.append(", selectionFlags=[");
            Joiner.on(',').appendTo(sb, (Iterable<? extends Object>) Util.Messages_gKt(format.MediaBrowserCompatCallbackHandler));
            sb.append("]");
        }
        if (format.write != 0) {
            sb.append(", roleFlags=[");
            Joiner.on(',').appendTo(sb, (Iterable<? extends Object>) Util.WakelockPlusApiCompanion(format.write));
            sb.append("]");
        }
        if (format.ITrustedWebActivityCallback_Parcel != null) {
            sb.append(", customData=");
            sb.append(format.ITrustedWebActivityCallback_Parcel);
        }
        return sb.toString();
    }

    public static Format ColorUtils(Bundle bundle) {
        ImmutableList immutableListIsEnabledMessageCompanion;
        Builder builder = new Builder();
        BundleCollectionUtil.IsEnabledMessageCompanion(bundle);
        String string = bundle.getString(WakelockPlusApiCodec);
        Format format = MediaBrowserCompatCustomActionResultReceiver;
        String str = format.ITrustedWebActivityServiceStub;
        if (string == null) {
            string = str;
        }
        builder.WakelockPlusApiCompanioncodec2 = string;
        String string2 = bundle.getString(WakelockPlusApiCompanionExternalSyntheticLambda0);
        String str2 = format.ITrustedWebActivityService_Parcel;
        if (string2 == null) {
            string2 = str2;
        }
        builder.CoroutineDebuggingKt = string2;
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(ArtificialStackFrames);
        if (parcelableArrayList == null) {
            immutableListIsEnabledMessageCompanion = ImmutableList.of();
        } else {
            immutableListIsEnabledMessageCompanion = BundleCollectionUtil.IsEnabledMessageCompanion(new Function() { // from class: androidx.media3.common.Format$$ExternalSyntheticLambda1
                @Override // com.google.common.base.Function
                public final Object apply(Object obj) {
                    return Label.IsEnabledMessage((Bundle) obj);
                }
            }, parcelableArrayList);
        }
        builder.ICustomTabsCallbackDefault = ImmutableList.copyOf((Collection) immutableListIsEnabledMessageCompanion);
        String string3 = bundle.getString(_BOUNDARY);
        String str3 = format.INotificationSideChannel_Parcel;
        if (string3 == null) {
            string3 = str3;
        }
        builder._BOUNDARY = string3;
        builder.IEngagementSignalsCallbackStub = bundle.getInt(ICustomTabsServiceStubProxy, format.MediaBrowserCompatCallbackHandler);
        builder.ICustomTabsService_Parcel = bundle.getInt(ICustomTabsServiceDefault, format.write);
        builder.IsEnabledMessageCompanion = bundle.getInt(ColorUtilsCompanion, format.IEngagementSignalsCallback_Parcel);
        builder.ICustomTabsServiceDefault = bundle.getInt(CoroutineDebuggingKt, format.IconCompatParcelizer);
        String string4 = bundle.getString(FlutterError);
        String str4 = format.IPostMessageServiceStub;
        if (string4 == null) {
            string4 = str4;
        }
        builder.ColorUtilsCompanion = string4;
        Metadata metadata = (Metadata) bundle.getParcelable(MediaBrowserCompatItemReceiver);
        Metadata metadata2 = format.INotificationSideChannelStubProxy;
        if (metadata == null) {
            metadata = metadata2;
        }
        builder.ICustomTabsCallbackStub = metadata;
        String string5 = bundle.getString(WakelockPlusApi);
        String str5 = format.IPostMessageService_Parcel;
        if (string5 == null) {
            string5 = str5;
        }
        builder.ToggleMessage = MimeTypes.ArtificialStackFrames(string5);
        String string6 = bundle.getString(ICustomTabsCallback_Parcel);
        String str6 = format.MediaBrowserCompatApi21Impl;
        if (string6 == null) {
            string6 = str6;
        }
        builder.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames(string6);
        builder.ICustomTabsCallback = bundle.getInt(_CREATION, format.RemoteActionCompatParcelizer);
        ArrayList arrayList = new ArrayList();
        byte b = 0;
        int i = 0;
        while (true) {
            byte[] byteArray = bundle.getByteArray(IsEnabledMessageCompanion(i));
            if (byteArray == null) {
                break;
            }
            arrayList.add(byteArray);
            i++;
        }
        builder._CREATION = arrayList;
        builder.Messages_gKt = (DrmInitData) bundle.getParcelable(ToggleMessageCompanion);
        String str7 = IEngagementSignalsCallback;
        Format format2 = MediaBrowserCompatCustomActionResultReceiver;
        builder.IPostMessageService = bundle.getLong(str7, format2.MediaBrowserCompat);
        builder.IPostMessageServiceStub = bundle.getInt(IEngagementSignalsCallbackStub, format2.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal);
        builder.WakelockPlusApiCompanionExternalSyntheticLambda1 = bundle.getInt(WakelockPlusApiCompanioncodec2, format2.INotificationSideChannel);
        builder.WakelockPlusApiCompanionExternalSyntheticLambda0 = bundle.getFloat(WakelockPlusApiCompanionExternalSyntheticLambda1, format2.ITrustedWebActivityServiceDefault);
        builder.ICustomTabsServiceStub = bundle.getInt(ICustomTabsCallbackStubProxy, format2.AudioAttributesImplApi21Parcelizer);
        builder.ICustomTabsService = bundle.getFloat(ICustomTabsCallback, format2.AudioAttributesCompatParcelizer);
        builder.IEngagementSignalsCallbackDefault = bundle.getByteArray(ICustomTabsService);
        builder.IEngagementSignalsCallbackStubProxy = bundle.getInt(IEngagementSignalsCallbackDefault, format2.MediaBrowserCompatConnectionCallback);
        Bundle bundle2 = bundle.getBundle(ColorUtils);
        if (bundle2 != null) {
            builder.ColorUtils = ColorInfo.FlutterError(bundle2);
        }
        builder.FlutterError = bundle.getInt(IsEnabledMessageCompanion, format2.IPostMessageService);
        builder.ICustomTabsServiceStubProxy = bundle.getInt(ICustomTabsCallbackStub, format2.AudioAttributesImplBaseParcelizer);
        builder.ICustomTabsCallback_Parcel = bundle.getInt(ICustomTabsCallbackDefault, format2.read);
        builder.ArtificialStackFrames = bundle.getInt(ToggleMessage, format2.ITrustedWebActivityCallbackStubProxy);
        builder.WakelockPlusApiCodec = bundle.getInt(WakelockPlusApiCompanion, format2.ITrustedWebActivityCallbackStub);
        builder.IsEnabledMessage = bundle.getInt(IsEnabledMessage, format2.IPostMessageServiceDefault);
        builder.IEngagementSignalsCallback_Parcel = bundle.getInt(ICustomTabsService_Parcel, format2.MediaBrowserCompatItemCallback);
        builder.IPostMessageServiceDefault = bundle.getInt(ICustomTabsServiceStub, format2.MediaBrowserCompatCustomActionCallback);
        builder.ToggleMessageCompanion = bundle.getInt(Messages_gKt, format2.ITrustedWebActivityCallback);
        return new Format(builder, b);
    }

    static String IsEnabledMessageCompanion(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(MediaBrowserCompatConnectionCallbackConnectionCallbackApi21);
        sb.append(Global.UNDERSCORE);
        sb.append(Integer.toString(i, 36));
        return sb.toString();
    }

    public final int IsEnabledMessageCompanion() {
        int i;
        int i2 = this.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal;
        if (i2 == -1 || (i = this.INotificationSideChannel) == -1) {
            return -1;
        }
        return i2 * i;
    }
}
