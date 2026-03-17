package androidx.media3.common;

import android.content.Context;
import android.graphics.Point;
import android.os.Looper;
import android.view.accessibility.CaptioningManager;
import androidx.media3.common.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: classes6.dex */
public class TrackSelectionParameters {
    private static final String AudioAttributesCompatParcelizer;
    private static final String AudioAttributesImplApi21Parcelizer;
    private static final String AudioAttributesImplApi26Parcelizer;
    public static final TrackSelectionParameters FlutterError;
    private static final String IEngagementSignalsCallbackStub;
    private static final String IEngagementSignalsCallbackStubProxy;
    private static final String IEngagementSignalsCallback_Parcel;
    private static final String INotificationSideChannel;
    private static final String INotificationSideChannelDefault;
    private static final String INotificationSideChannelStub;
    private static final String INotificationSideChannelStubProxy;
    private static final String INotificationSideChannel_Parcel;
    private static final String IPostMessageService;
    private static final String IPostMessageServiceDefault;
    private static final String IPostMessageServiceStub;
    private static final String IPostMessageServiceStubProxy;
    private static final String IPostMessageService_Parcel;
    private static final String ITrustedWebActivityCallback;
    private static final String ITrustedWebActivityCallbackDefault;
    private static final String ITrustedWebActivityCallbackStub;
    private static final String ITrustedWebActivityCallbackStubProxy;
    private static final String ITrustedWebActivityCallback_Parcel;
    private static final String ITrustedWebActivityService;
    private static final String ITrustedWebActivityServiceDefault;
    private static final String ITrustedWebActivityServiceStub;
    private static final String ITrustedWebActivityServiceStubProxy;
    private static final String ITrustedWebActivityService_Parcel;
    private static final String IconCompatParcelizer;

    @Deprecated
    public static final TrackSelectionParameters IsEnabledMessage;
    private static final String MediaBrowserCompat;
    private static final String RemoteActionCompatParcelizer;
    private static final String read;
    private static final String write;
    public final int ArtificialStackFrames;
    public final ImmutableSet<Integer> ColorUtils;
    public final AudioOffloadPreferences ColorUtilsCompanion;
    public final int CoroutineDebuggingKt;
    public final int ICustomTabsCallback;
    public final int ICustomTabsCallbackDefault;
    public final ImmutableList<String> ICustomTabsCallbackStub;
    public final ImmutableList<String> ICustomTabsCallbackStubProxy;
    public final int ICustomTabsCallback_Parcel;
    public final ImmutableList<String> ICustomTabsService;
    public final int ICustomTabsServiceDefault;
    public final int ICustomTabsServiceStub;
    public final boolean ICustomTabsServiceStubProxy;
    public final int ICustomTabsService_Parcel;
    public final int IEngagementSignalsCallback;
    public final boolean IEngagementSignalsCallbackDefault;
    public final boolean IsEnabledMessageCompanion;
    public final boolean Messages_gKt;
    public final int ToggleMessage;
    public final int ToggleMessageCompanion;
    public final int WakelockPlusApi;
    public final int WakelockPlusApiCodec;
    public final boolean WakelockPlusApiCompanion;
    public final int WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final int WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final int WakelockPlusApiCompanioncodec2;
    public final ImmutableList<String> _BOUNDARY;
    public final ImmutableMap<TrackGroup, TrackSelectionOverride> _CREATION;

    public static class Builder {
        private int ArtificialStackFrames;
        private boolean ColorUtils;
        private boolean ColorUtilsCompanion;
        private int CoroutineDebuggingKt;
        private int FlutterError;
        private HashMap<TrackGroup, TrackSelectionOverride> ICustomTabsCallback;
        private ImmutableList<String> ICustomTabsCallbackDefault;
        private ImmutableList<String> ICustomTabsCallbackStub;
        private int ICustomTabsCallbackStubProxy;
        private int ICustomTabsCallback_Parcel;
        private ImmutableList<String> ICustomTabsService;
        private boolean ICustomTabsServiceDefault;
        private int ICustomTabsServiceStubProxy;
        private int IEngagementSignalsCallback;
        private boolean IEngagementSignalsCallbackDefault;
        private AudioOffloadPreferences IsEnabledMessage;
        private HashSet<Integer> IsEnabledMessageCompanion;
        private int Messages_gKt;
        private int ToggleMessage;
        private int ToggleMessageCompanion;
        private boolean WakelockPlusApi;
        private int WakelockPlusApiCodec;
        private int WakelockPlusApiCompanion;
        private int WakelockPlusApiCompanionExternalSyntheticLambda0;
        private int WakelockPlusApiCompanionExternalSyntheticLambda1;
        private int WakelockPlusApiCompanioncodec2;
        private ImmutableList<String> _BOUNDARY;
        private int _CREATION;

        @Deprecated
        public Builder() {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = Integer.MAX_VALUE;
            this.WakelockPlusApiCodec = Integer.MAX_VALUE;
            this.WakelockPlusApiCompanion = Integer.MAX_VALUE;
            this.ToggleMessageCompanion = Integer.MAX_VALUE;
            this.IEngagementSignalsCallback = Integer.MAX_VALUE;
            this.ICustomTabsServiceStubProxy = Integer.MAX_VALUE;
            this.IEngagementSignalsCallbackDefault = true;
            this.ICustomTabsService = ImmutableList.of();
            this.ICustomTabsCallback_Parcel = 0;
            this._BOUNDARY = ImmutableList.of();
            this._CREATION = 0;
            this.Messages_gKt = Integer.MAX_VALUE;
            this.ToggleMessage = Integer.MAX_VALUE;
            this.ICustomTabsCallbackDefault = ImmutableList.of();
            this.IsEnabledMessage = AudioOffloadPreferences.IsEnabledMessageCompanion;
            this.ICustomTabsCallbackStub = ImmutableList.of();
            this.ICustomTabsCallbackStubProxy = 0;
            this.FlutterError = 0;
            this.ICustomTabsServiceDefault = false;
            this.WakelockPlusApi = false;
            this.ColorUtilsCompanion = false;
            this.ColorUtils = false;
            this.ICustomTabsCallback = new HashMap<>();
            this.IsEnabledMessageCompanion = new HashSet<>();
        }

        public Builder(Context context) {
            this();
            ColorUtilsCompanion(context);
            ColorUtils(context, true);
        }

        public Builder(TrackSelectionParameters trackSelectionParameters) {
            ColorUtils(trackSelectionParameters);
        }

        @EnsuresNonNull
        private void ColorUtils(TrackSelectionParameters trackSelectionParameters) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = trackSelectionParameters.WakelockPlusApiCompanionExternalSyntheticLambda1;
            this.WakelockPlusApiCodec = trackSelectionParameters.WakelockPlusApiCompanionExternalSyntheticLambda0;
            this.WakelockPlusApiCompanion = trackSelectionParameters.WakelockPlusApiCompanioncodec2;
            this.ToggleMessageCompanion = trackSelectionParameters.WakelockPlusApiCodec;
            this.CoroutineDebuggingKt = trackSelectionParameters.ICustomTabsCallback;
            this.ArtificialStackFrames = trackSelectionParameters.CoroutineDebuggingKt;
            this.WakelockPlusApiCompanioncodec2 = trackSelectionParameters.ICustomTabsCallbackDefault;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = trackSelectionParameters.ArtificialStackFrames;
            this.IEngagementSignalsCallback = trackSelectionParameters.IEngagementSignalsCallback;
            this.ICustomTabsServiceStubProxy = trackSelectionParameters.ICustomTabsService_Parcel;
            this.IEngagementSignalsCallbackDefault = trackSelectionParameters.IEngagementSignalsCallbackDefault;
            this.ICustomTabsService = trackSelectionParameters.ICustomTabsService;
            this.ICustomTabsCallback_Parcel = trackSelectionParameters.ICustomTabsServiceStub;
            this._BOUNDARY = trackSelectionParameters._BOUNDARY;
            this._CREATION = trackSelectionParameters.ICustomTabsServiceDefault;
            this.Messages_gKt = trackSelectionParameters.WakelockPlusApi;
            this.ToggleMessage = trackSelectionParameters.ToggleMessage;
            this.ICustomTabsCallbackDefault = trackSelectionParameters.ICustomTabsCallbackStub;
            this.IsEnabledMessage = trackSelectionParameters.ColorUtilsCompanion;
            this.ICustomTabsCallbackStub = trackSelectionParameters.ICustomTabsCallbackStubProxy;
            this.ICustomTabsCallbackStubProxy = trackSelectionParameters.ICustomTabsCallback_Parcel;
            this.FlutterError = trackSelectionParameters.ToggleMessageCompanion;
            this.ICustomTabsServiceDefault = trackSelectionParameters.ICustomTabsServiceStubProxy;
            this.WakelockPlusApi = trackSelectionParameters.Messages_gKt;
            this.ColorUtilsCompanion = trackSelectionParameters.WakelockPlusApiCompanion;
            this.ColorUtils = trackSelectionParameters.IsEnabledMessageCompanion;
            this.IsEnabledMessageCompanion = new HashSet<>(trackSelectionParameters.ColorUtils);
            this.ICustomTabsCallback = new HashMap<>(trackSelectionParameters._CREATION);
        }

        public Builder IsEnabledMessage(TrackSelectionParameters trackSelectionParameters) {
            ColorUtils(trackSelectionParameters);
            return this;
        }

        public Builder ColorUtils(Context context, boolean z) {
            Point pointColorUtilsCompanion = Util.ColorUtilsCompanion(context);
            return ColorUtils(pointColorUtilsCompanion.x, pointColorUtilsCompanion.y, z);
        }

        public Builder ColorUtilsCompanion(Context context) {
            CaptioningManager captioningManager;
            if ((Util.ToggleMessage >= 23 || Looper.myLooper() != null) && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled()) {
                this.ICustomTabsCallbackStubProxy = 1088;
                Locale locale = captioningManager.getLocale();
                if (locale != null) {
                    this.ICustomTabsCallbackStub = ImmutableList.of(Util.IsEnabledMessage(locale));
                }
            }
            return this;
        }

        public TrackSelectionParameters IsEnabledMessageCompanion() {
            return new TrackSelectionParameters(this);
        }

        public Builder ColorUtils(int i, int i2, boolean z) {
            this.IEngagementSignalsCallback = i;
            this.ICustomTabsServiceStubProxy = i2;
            this.IEngagementSignalsCallbackDefault = z;
            return this;
        }

        public Builder IsEnabledMessageCompanion(boolean z) {
            this.ColorUtils = z;
            return this;
        }

        public Builder ColorUtilsCompanion(AudioOffloadPreferences audioOffloadPreferences) {
            this.IsEnabledMessage = audioOffloadPreferences;
            return this;
        }
    }

    public static final class AudioOffloadPreferences {
        public final boolean ColorUtilsCompanion;
        public final boolean FlutterError;
        public final int IsEnabledMessage;
        public static final AudioOffloadPreferences IsEnabledMessageCompanion = new AudioOffloadPreferences(new Builder(), (byte) 0);
        private static final String ColorUtils = Util.WakelockPlusApi(1);
        private static final String ToggleMessage = Util.WakelockPlusApi(2);
        private static final String Messages_gKt = Util.WakelockPlusApi(3);

        /* JADX INFO: loaded from: classes2.dex */
        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface AudioOffloadMode {
        }

        public /* synthetic */ AudioOffloadPreferences(Builder builder, byte b) {
            this(builder);
        }

        public static final class Builder {
            public int IsEnabledMessage = 0;
            public boolean ColorUtilsCompanion = false;
            public boolean ColorUtils = false;
        }

        private AudioOffloadPreferences(Builder builder) {
            this.IsEnabledMessage = builder.IsEnabledMessage;
            this.FlutterError = builder.ColorUtilsCompanion;
            this.ColorUtilsCompanion = builder.ColorUtils;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            AudioOffloadPreferences audioOffloadPreferences = (AudioOffloadPreferences) obj;
            return this.IsEnabledMessage == audioOffloadPreferences.IsEnabledMessage && this.FlutterError == audioOffloadPreferences.FlutterError && this.ColorUtilsCompanion == audioOffloadPreferences.ColorUtilsCompanion;
        }

        public final int hashCode() {
            return ((((this.IsEnabledMessage + 31) * 31) + (this.FlutterError ? 1 : 0)) * 31) + (this.ColorUtilsCompanion ? 1 : 0);
        }
    }

    static {
        TrackSelectionParameters trackSelectionParametersIsEnabledMessageCompanion = new Builder().IsEnabledMessageCompanion();
        FlutterError = trackSelectionParametersIsEnabledMessageCompanion;
        IsEnabledMessage = trackSelectionParametersIsEnabledMessageCompanion;
        ITrustedWebActivityService_Parcel = Util.WakelockPlusApi(1);
        INotificationSideChannelStub = Util.WakelockPlusApi(2);
        INotificationSideChannel_Parcel = Util.WakelockPlusApi(3);
        INotificationSideChannelStubProxy = Util.WakelockPlusApi(4);
        AudioAttributesImplApi26Parcelizer = Util.WakelockPlusApi(5);
        ITrustedWebActivityServiceDefault = Util.WakelockPlusApi(6);
        ITrustedWebActivityCallbackStubProxy = Util.WakelockPlusApi(7);
        ITrustedWebActivityService = Util.WakelockPlusApi(8);
        ITrustedWebActivityCallbackStub = Util.WakelockPlusApi(9);
        INotificationSideChannel = Util.WakelockPlusApi(10);
        ITrustedWebActivityServiceStub = Util.WakelockPlusApi(11);
        ITrustedWebActivityServiceStubProxy = Util.WakelockPlusApi(12);
        INotificationSideChannelDefault = Util.WakelockPlusApi(13);
        MediaBrowserCompat = Util.WakelockPlusApi(14);
        AudioAttributesImplApi21Parcelizer = Util.WakelockPlusApi(15);
        IconCompatParcelizer = Util.WakelockPlusApi(16);
        read = Util.WakelockPlusApi(17);
        ITrustedWebActivityCallback_Parcel = Util.WakelockPlusApi(18);
        IPostMessageServiceStubProxy = Util.WakelockPlusApi(19);
        RemoteActionCompatParcelizer = Util.WakelockPlusApi(20);
        IEngagementSignalsCallbackStub = Util.WakelockPlusApi(21);
        IPostMessageService = Util.WakelockPlusApi(22);
        AudioAttributesCompatParcelizer = Util.WakelockPlusApi(23);
        IEngagementSignalsCallback_Parcel = Util.WakelockPlusApi(24);
        write = Util.WakelockPlusApi(25);
        ITrustedWebActivityCallback = Util.WakelockPlusApi(26);
        IPostMessageServiceDefault = Util.WakelockPlusApi(27);
        IPostMessageService_Parcel = Util.WakelockPlusApi(28);
        IPostMessageServiceStub = Util.WakelockPlusApi(29);
        IEngagementSignalsCallbackStubProxy = Util.WakelockPlusApi(30);
        ITrustedWebActivityCallbackDefault = Util.WakelockPlusApi(31);
    }

    public TrackSelectionParameters(Builder builder) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = builder.WakelockPlusApiCompanionExternalSyntheticLambda1;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = builder.WakelockPlusApiCodec;
        this.WakelockPlusApiCompanioncodec2 = builder.WakelockPlusApiCompanion;
        this.WakelockPlusApiCodec = builder.ToggleMessageCompanion;
        this.ICustomTabsCallback = builder.CoroutineDebuggingKt;
        this.CoroutineDebuggingKt = builder.ArtificialStackFrames;
        this.ICustomTabsCallbackDefault = builder.WakelockPlusApiCompanioncodec2;
        this.ArtificialStackFrames = builder.WakelockPlusApiCompanionExternalSyntheticLambda0;
        this.IEngagementSignalsCallback = builder.IEngagementSignalsCallback;
        this.ICustomTabsService_Parcel = builder.ICustomTabsServiceStubProxy;
        this.IEngagementSignalsCallbackDefault = builder.IEngagementSignalsCallbackDefault;
        this.ICustomTabsService = builder.ICustomTabsService;
        this.ICustomTabsServiceStub = builder.ICustomTabsCallback_Parcel;
        this._BOUNDARY = builder._BOUNDARY;
        this.ICustomTabsServiceDefault = builder._CREATION;
        this.WakelockPlusApi = builder.Messages_gKt;
        this.ToggleMessage = builder.ToggleMessage;
        this.ICustomTabsCallbackStub = builder.ICustomTabsCallbackDefault;
        this.ColorUtilsCompanion = builder.IsEnabledMessage;
        this.ICustomTabsCallbackStubProxy = builder.ICustomTabsCallbackStub;
        this.ICustomTabsCallback_Parcel = builder.ICustomTabsCallbackStubProxy;
        this.ToggleMessageCompanion = builder.FlutterError;
        this.ICustomTabsServiceStubProxy = builder.ICustomTabsServiceDefault;
        this.Messages_gKt = builder.WakelockPlusApi;
        this.WakelockPlusApiCompanion = builder.ColorUtilsCompanion;
        this.IsEnabledMessageCompanion = builder.ColorUtils;
        this._CREATION = ImmutableMap.copyOf((Map) builder.ICustomTabsCallback);
        this.ColorUtils = ImmutableSet.copyOf((Collection) builder.IsEnabledMessageCompanion);
    }

    public Builder FlutterError() {
        return new Builder(this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TrackSelectionParameters trackSelectionParameters = (TrackSelectionParameters) obj;
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1 == trackSelectionParameters.WakelockPlusApiCompanionExternalSyntheticLambda1 && this.WakelockPlusApiCompanionExternalSyntheticLambda0 == trackSelectionParameters.WakelockPlusApiCompanionExternalSyntheticLambda0 && this.WakelockPlusApiCompanioncodec2 == trackSelectionParameters.WakelockPlusApiCompanioncodec2 && this.WakelockPlusApiCodec == trackSelectionParameters.WakelockPlusApiCodec && this.ICustomTabsCallback == trackSelectionParameters.ICustomTabsCallback && this.CoroutineDebuggingKt == trackSelectionParameters.CoroutineDebuggingKt && this.ICustomTabsCallbackDefault == trackSelectionParameters.ICustomTabsCallbackDefault && this.ArtificialStackFrames == trackSelectionParameters.ArtificialStackFrames && this.IEngagementSignalsCallbackDefault == trackSelectionParameters.IEngagementSignalsCallbackDefault && this.IEngagementSignalsCallback == trackSelectionParameters.IEngagementSignalsCallback && this.ICustomTabsService_Parcel == trackSelectionParameters.ICustomTabsService_Parcel && this.ICustomTabsService.equals(trackSelectionParameters.ICustomTabsService) && this.ICustomTabsServiceStub == trackSelectionParameters.ICustomTabsServiceStub && this._BOUNDARY.equals(trackSelectionParameters._BOUNDARY) && this.ICustomTabsServiceDefault == trackSelectionParameters.ICustomTabsServiceDefault && this.WakelockPlusApi == trackSelectionParameters.WakelockPlusApi && this.ToggleMessage == trackSelectionParameters.ToggleMessage && this.ICustomTabsCallbackStub.equals(trackSelectionParameters.ICustomTabsCallbackStub) && this.ColorUtilsCompanion.equals(trackSelectionParameters.ColorUtilsCompanion) && this.ICustomTabsCallbackStubProxy.equals(trackSelectionParameters.ICustomTabsCallbackStubProxy) && this.ICustomTabsCallback_Parcel == trackSelectionParameters.ICustomTabsCallback_Parcel && this.ToggleMessageCompanion == trackSelectionParameters.ToggleMessageCompanion && this.ICustomTabsServiceStubProxy == trackSelectionParameters.ICustomTabsServiceStubProxy && this.Messages_gKt == trackSelectionParameters.Messages_gKt && this.WakelockPlusApiCompanion == trackSelectionParameters.WakelockPlusApiCompanion && this.IsEnabledMessageCompanion == trackSelectionParameters.IsEnabledMessageCompanion && this._CREATION.equals(trackSelectionParameters._CREATION) && this.ColorUtils.equals(trackSelectionParameters.ColorUtils);
    }

    public int hashCode() {
        int i = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i2 = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = this.WakelockPlusApiCompanioncodec2;
        int i4 = this.WakelockPlusApiCodec;
        int i5 = this.ICustomTabsCallback;
        int i6 = this.CoroutineDebuggingKt;
        int i7 = this.ICustomTabsCallbackDefault;
        int i8 = this.ArtificialStackFrames;
        boolean z = this.IEngagementSignalsCallbackDefault;
        int i9 = this.IEngagementSignalsCallback;
        int i10 = this.ICustomTabsService_Parcel;
        int iHashCode = this.ICustomTabsService.hashCode();
        int i11 = this.ICustomTabsServiceStub;
        int iHashCode2 = this._BOUNDARY.hashCode();
        int i12 = this.ICustomTabsServiceDefault;
        int i13 = this.WakelockPlusApi;
        int i14 = this.ToggleMessage;
        int iHashCode3 = this.ICustomTabsCallbackStub.hashCode();
        int iHashCode4 = this.ColorUtilsCompanion.hashCode();
        int iHashCode5 = this.ICustomTabsCallbackStubProxy.hashCode();
        int i15 = this.ICustomTabsCallback_Parcel;
        int i16 = this.ToggleMessageCompanion;
        boolean z2 = this.ICustomTabsServiceStubProxy;
        boolean z3 = this.Messages_gKt;
        boolean z4 = this.WakelockPlusApiCompanion;
        boolean z5 = this.IsEnabledMessageCompanion;
        return ((((((((((((((((((((((((((((((((((((((((((((((((((((((i + 31) * 31) + i2) * 31) + i3) * 31) + i4) * 31) + i5) * 31) + i6) * 31) + i7) * 31) + i8) * 31) + (z ? 1 : 0)) * 31) + i9) * 31) + i10) * 31) + iHashCode) * 31) + i11) * 31) + iHashCode2) * 31) + i12) * 31) + i13) * 31) + i14) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + i15) * 31) + i16) * 31) + (z2 ? 1 : 0)) * 31) + (z3 ? 1 : 0)) * 31) + (z4 ? 1 : 0)) * 31) + (z5 ? 1 : 0)) * 31) + this._CREATION.hashCode()) * 31) + this.ColorUtils.hashCode();
    }
}
