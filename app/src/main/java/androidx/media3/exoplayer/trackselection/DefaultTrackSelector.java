package androidx.media3.exoplayer.trackselection;

import android.content.Context;
import android.media.AudioManager;
import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.Format;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.TrackSelectionOverride;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.Renderer;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.trackselection.AdaptiveTrackSelection;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.trackselection.MappingTrackSelector;
import androidx.media3.exoplayer.trackselection.TrackSelector;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import com.appsamurai.storyly.exoplayer2.core.analytics.AnalyticsListener;
import com.dynatrace.android.agent.Global;
import com.google.common.base.Predicate;
import com.google.common.collect.ComparisonChain;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Ordering;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes6.dex */
public class DefaultTrackSelector extends MappingTrackSelector implements RendererCapabilities.Listener {
    private static final Ordering<Integer> ColorUtilsCompanion = Ordering.from(new Comparator() { // from class: androidx.media3.exoplayer.trackselection.DefaultTrackSelector$$ExternalSyntheticLambda9
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return DefaultTrackSelector.IsEnabledMessageCompanion((Integer) obj, (Integer) obj2);
        }
    });
    public final Context ColorUtils;
    private final Object Messages_gKt;
    private SpatializerWrapperV32 ToggleMessage;
    private Parameters ToggleMessageCompanion;
    private AudioAttributes WakelockPlusApi;
    private final boolean WakelockPlusApiCompanion;
    private final ExoTrackSelection.Factory WakelockPlusApiCompanionExternalSyntheticLambda1;

    @Override // androidx.media3.exoplayer.trackselection.TrackSelector
    public final boolean ColorUtils() {
        return true;
    }

    @Override // androidx.media3.exoplayer.trackselection.TrackSelector
    public final RendererCapabilities.Listener IsEnabledMessageCompanion() {
        return this;
    }

    @Deprecated
    public static final class ParametersBuilder extends TrackSelectionParameters.Builder {
        private final Parameters.Builder ColorUtilsCompanion = new Parameters.Builder();

        @Override // androidx.media3.common.TrackSelectionParameters.Builder
        public final /* synthetic */ TrackSelectionParameters.Builder ColorUtils(int i, int i2, boolean z) {
            this.ColorUtilsCompanion.IsEnabledMessageCompanion(i, i2, z);
            return this;
        }

        @Override // androidx.media3.common.TrackSelectionParameters.Builder
        public final /* synthetic */ TrackSelectionParameters.Builder ColorUtils(Context context, boolean z) {
            this.ColorUtilsCompanion.FlutterError(context, z);
            return this;
        }

        @Override // androidx.media3.common.TrackSelectionParameters.Builder
        public final /* synthetic */ TrackSelectionParameters.Builder ColorUtilsCompanion(Context context) {
            this.ColorUtilsCompanion.IsEnabledMessageCompanion(context);
            return this;
        }

        @Override // androidx.media3.common.TrackSelectionParameters.Builder
        public final /* bridge */ /* synthetic */ TrackSelectionParameters.Builder ColorUtilsCompanion(TrackSelectionParameters.AudioOffloadPreferences audioOffloadPreferences) {
            this.ColorUtilsCompanion.ColorUtilsCompanion(audioOffloadPreferences);
            return this;
        }

        @Override // androidx.media3.common.TrackSelectionParameters.Builder
        public final /* synthetic */ TrackSelectionParameters.Builder IsEnabledMessage(TrackSelectionParameters trackSelectionParameters) {
            this.ColorUtilsCompanion.ColorUtilsCompanion(trackSelectionParameters);
            return this;
        }

        @Override // androidx.media3.common.TrackSelectionParameters.Builder
        public final /* synthetic */ TrackSelectionParameters.Builder IsEnabledMessageCompanion(boolean z) {
            this.ColorUtilsCompanion.ColorUtilsCompanion(z);
            return this;
        }

        @Override // androidx.media3.common.TrackSelectionParameters.Builder
        public final /* synthetic */ TrackSelectionParameters IsEnabledMessageCompanion() {
            return new Parameters(this.ColorUtilsCompanion, (byte) 0);
        }

        @Deprecated
        public ParametersBuilder() {
        }
    }

    public static final class Parameters extends TrackSelectionParameters {
        private static final String AudioAttributesCompatParcelizer;
        private static final String AudioAttributesImplApi21Parcelizer;
        private static final String AudioAttributesImplApi26Parcelizer;
        private static final String AudioAttributesImplBaseParcelizer;

        @Deprecated
        public static final Parameters IEngagementSignalsCallback_Parcel;
        private static final String INotificationSideChannelStub;
        private static final String INotificationSideChannelStubProxy;
        private static final String INotificationSideChannel_Parcel;
        public static final Parameters IPostMessageService;
        private static final String ITrustedWebActivityService_Parcel;
        private static final String IconCompatParcelizer;
        private static final String MediaBrowserCompat;
        private static final String MediaBrowserCompatApi21Impl;
        private static final String MediaBrowserCompatCallbackHandler;
        private static final String MediaBrowserCompatConnectionCallback;
        private static final String MediaBrowserCompatConnectionCallbackConnectionCallbackApi21;
        private static final String MediaBrowserCompatCustomActionCallback;
        private static final String MediaBrowserCompatCustomActionResultReceiver;
        private static final String RemoteActionCompatParcelizer;
        private static final String read;
        private static final String write;
        public final boolean IEngagementSignalsCallbackStub;
        public final boolean IEngagementSignalsCallbackStubProxy;
        public final boolean INotificationSideChannel;
        final SparseArray<Map<TrackGroupArray, SelectionOverride>> INotificationSideChannelDefault;
        public final boolean IPostMessageServiceDefault;
        public final boolean IPostMessageServiceStub;
        public final boolean IPostMessageServiceStubProxy;
        public final boolean IPostMessageService_Parcel;
        public final boolean ITrustedWebActivityCallback;
        public final boolean ITrustedWebActivityCallbackDefault;
        public final boolean ITrustedWebActivityCallbackStub;
        public final boolean ITrustedWebActivityCallbackStubProxy;
        public final boolean ITrustedWebActivityCallback_Parcel;
        public final boolean ITrustedWebActivityService;
        public final boolean ITrustedWebActivityServiceDefault;
        final SparseBooleanArray ITrustedWebActivityServiceStub;
        public final boolean ITrustedWebActivityServiceStubProxy;

        public /* synthetic */ Parameters(Builder builder, byte b) {
            this(builder);
        }

        public static final class Builder extends TrackSelectionParameters.Builder {
            private boolean ArtificialStackFrames;
            private boolean ColorUtils;
            private boolean ColorUtilsCompanion;
            private final SparseArray<Map<TrackGroupArray, SelectionOverride>> CoroutineDebuggingKt;
            public boolean FlutterError;
            private boolean IsEnabledMessage;
            private boolean IsEnabledMessageCompanion;
            private boolean Messages_gKt;
            private boolean ToggleMessage;
            private boolean ToggleMessageCompanion;
            private boolean WakelockPlusApi;
            private boolean WakelockPlusApiCodec;
            private boolean WakelockPlusApiCompanion;
            private boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
            private final SparseBooleanArray WakelockPlusApiCompanionExternalSyntheticLambda1;
            private boolean WakelockPlusApiCompanioncodec2;
            private boolean _BOUNDARY;

            public /* synthetic */ Builder(Parameters parameters, byte b) {
                this(parameters);
            }

            @Deprecated
            public Builder() {
                this.CoroutineDebuggingKt = new SparseArray<>();
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new SparseBooleanArray();
                FlutterError();
            }

            public Builder(Context context) {
                super(context);
                this.CoroutineDebuggingKt = new SparseArray<>();
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new SparseBooleanArray();
                FlutterError();
            }

            private Builder(Parameters parameters) {
                super(parameters);
                this.WakelockPlusApiCodec = parameters.INotificationSideChannel;
                this.ToggleMessageCompanion = parameters.ITrustedWebActivityService;
                this.ArtificialStackFrames = parameters.ITrustedWebActivityServiceDefault;
                this.WakelockPlusApi = parameters.IPostMessageService_Parcel;
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = parameters.ITrustedWebActivityCallbackStub;
                this.IsEnabledMessage = parameters.IEngagementSignalsCallbackStub;
                this.ColorUtilsCompanion = parameters.IPostMessageServiceStubProxy;
                this.ColorUtils = parameters.IEngagementSignalsCallbackStubProxy;
                this.IsEnabledMessageCompanion = parameters.IPostMessageServiceDefault;
                this.Messages_gKt = parameters.ITrustedWebActivityCallback;
                this.FlutterError = parameters.ITrustedWebActivityCallbackStubProxy;
                this.WakelockPlusApiCompanioncodec2 = parameters.ITrustedWebActivityCallback_Parcel;
                this._BOUNDARY = parameters.ITrustedWebActivityServiceStubProxy;
                this.ToggleMessage = parameters.IPostMessageServiceStub;
                this.WakelockPlusApiCompanion = parameters.ITrustedWebActivityCallbackDefault;
                SparseArray sparseArray = parameters.INotificationSideChannelDefault;
                SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray2 = new SparseArray<>();
                for (int i = 0; i < sparseArray.size(); i++) {
                    sparseArray2.put(sparseArray.keyAt(i), new HashMap((Map) sparseArray.valueAt(i)));
                }
                this.CoroutineDebuggingKt = sparseArray2;
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = parameters.ITrustedWebActivityServiceStub.clone();
            }

            protected final Builder ColorUtilsCompanion(TrackSelectionParameters trackSelectionParameters) {
                super.IsEnabledMessage(trackSelectionParameters);
                return this;
            }

            public final Builder FlutterError(Context context, boolean z) {
                super.ColorUtils(context, z);
                return this;
            }

            public final Builder IsEnabledMessageCompanion(int i, int i2, boolean z) {
                super.ColorUtils(i, i2, z);
                return this;
            }

            public final Builder IsEnabledMessageCompanion(Context context) {
                super.ColorUtilsCompanion(context);
                return this;
            }

            public final Builder ColorUtilsCompanion(boolean z) {
                super.IsEnabledMessageCompanion(z);
                return this;
            }

            @Override // androidx.media3.common.TrackSelectionParameters.Builder
            public final /* synthetic */ TrackSelectionParameters IsEnabledMessageCompanion() {
                return new Parameters(this, (byte) 0);
            }

            @Override // androidx.media3.common.TrackSelectionParameters.Builder
            public final /* bridge */ /* synthetic */ TrackSelectionParameters.Builder IsEnabledMessage(TrackSelectionParameters trackSelectionParameters) {
                super.IsEnabledMessage(trackSelectionParameters);
                return this;
            }

            @Override // androidx.media3.common.TrackSelectionParameters.Builder
            public final /* bridge */ /* synthetic */ TrackSelectionParameters.Builder IsEnabledMessageCompanion(boolean z) {
                super.IsEnabledMessageCompanion(z);
                return this;
            }

            @Override // androidx.media3.common.TrackSelectionParameters.Builder
            public final /* bridge */ /* synthetic */ TrackSelectionParameters.Builder ColorUtilsCompanion(Context context) {
                super.ColorUtilsCompanion(context);
                return this;
            }

            @Override // androidx.media3.common.TrackSelectionParameters.Builder
            public final /* bridge */ /* synthetic */ TrackSelectionParameters.Builder ColorUtils(int i, int i2, boolean z) {
                super.ColorUtils(i, i2, z);
                return this;
            }

            @Override // androidx.media3.common.TrackSelectionParameters.Builder
            public final /* bridge */ /* synthetic */ TrackSelectionParameters.Builder ColorUtils(Context context, boolean z) {
                super.ColorUtils(context, z);
                return this;
            }

            private void FlutterError() {
                this.WakelockPlusApiCodec = true;
                this.ToggleMessageCompanion = false;
                this.ArtificialStackFrames = true;
                this.WakelockPlusApi = false;
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
                this.IsEnabledMessage = false;
                this.ColorUtilsCompanion = false;
                this.ColorUtils = false;
                this.IsEnabledMessageCompanion = false;
                this.Messages_gKt = true;
                this.FlutterError = true;
                this.WakelockPlusApiCompanioncodec2 = true;
                this._BOUNDARY = false;
                this.ToggleMessage = true;
                this.WakelockPlusApiCompanion = false;
            }
        }

        static {
            Parameters parameters = new Parameters(new Builder(), (byte) 0);
            IPostMessageService = parameters;
            IEngagementSignalsCallback_Parcel = parameters;
            MediaBrowserCompat = Util.WakelockPlusApi(1000);
            write = Util.WakelockPlusApi(1001);
            AudioAttributesImplApi26Parcelizer = Util.WakelockPlusApi(1002);
            MediaBrowserCompatCallbackHandler = Util.WakelockPlusApi(1003);
            INotificationSideChannelStubProxy = Util.WakelockPlusApi(1004);
            RemoteActionCompatParcelizer = Util.WakelockPlusApi(1005);
            ITrustedWebActivityService_Parcel = Util.WakelockPlusApi(1006);
            AudioAttributesImplBaseParcelizer = Util.WakelockPlusApi(1007);
            MediaBrowserCompatCustomActionResultReceiver = Util.WakelockPlusApi(1008);
            IconCompatParcelizer = Util.WakelockPlusApi(AnalyticsListener.EVENT_AUDIO_INPUT_FORMAT_CHANGED);
            MediaBrowserCompatConnectionCallbackConnectionCallbackApi21 = Util.WakelockPlusApi(1010);
            MediaBrowserCompatCustomActionCallback = Util.WakelockPlusApi(1011);
            MediaBrowserCompatApi21Impl = Util.WakelockPlusApi(1012);
            MediaBrowserCompatConnectionCallback = Util.WakelockPlusApi(1013);
            AudioAttributesCompatParcelizer = Util.WakelockPlusApi(1014);
            read = Util.WakelockPlusApi(1015);
            AudioAttributesImplApi21Parcelizer = Util.WakelockPlusApi(1016);
            INotificationSideChannelStub = Util.WakelockPlusApi(1017);
            INotificationSideChannel_Parcel = Util.WakelockPlusApi(1018);
        }

        public static Parameters FlutterError(Context context) {
            return new Parameters(new Builder(context), (byte) 0);
        }

        private Parameters(Builder builder) {
            super(builder);
            this.INotificationSideChannel = builder.WakelockPlusApiCodec;
            this.ITrustedWebActivityService = builder.ToggleMessageCompanion;
            this.ITrustedWebActivityServiceDefault = builder.ArtificialStackFrames;
            this.IPostMessageService_Parcel = builder.WakelockPlusApi;
            this.ITrustedWebActivityCallbackStub = builder.WakelockPlusApiCompanionExternalSyntheticLambda0;
            this.IEngagementSignalsCallbackStub = builder.IsEnabledMessage;
            this.IPostMessageServiceStubProxy = builder.ColorUtilsCompanion;
            this.IEngagementSignalsCallbackStubProxy = builder.ColorUtils;
            this.IPostMessageServiceDefault = builder.IsEnabledMessageCompanion;
            this.ITrustedWebActivityCallback = builder.Messages_gKt;
            this.ITrustedWebActivityCallbackStubProxy = builder.FlutterError;
            this.ITrustedWebActivityCallback_Parcel = builder.WakelockPlusApiCompanioncodec2;
            this.ITrustedWebActivityServiceStubProxy = builder._BOUNDARY;
            this.IPostMessageServiceStub = builder.ToggleMessage;
            this.ITrustedWebActivityCallbackDefault = builder.WakelockPlusApiCompanion;
            this.INotificationSideChannelDefault = builder.CoroutineDebuggingKt;
            this.ITrustedWebActivityServiceStub = builder.WakelockPlusApiCompanionExternalSyntheticLambda1;
        }

        @Override // androidx.media3.common.TrackSelectionParameters
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Parameters parameters = (Parameters) obj;
            if (super.equals(parameters) && this.INotificationSideChannel == parameters.INotificationSideChannel && this.ITrustedWebActivityService == parameters.ITrustedWebActivityService && this.ITrustedWebActivityServiceDefault == parameters.ITrustedWebActivityServiceDefault && this.IPostMessageService_Parcel == parameters.IPostMessageService_Parcel && this.ITrustedWebActivityCallbackStub == parameters.ITrustedWebActivityCallbackStub && this.IEngagementSignalsCallbackStub == parameters.IEngagementSignalsCallbackStub && this.IPostMessageServiceStubProxy == parameters.IPostMessageServiceStubProxy && this.IEngagementSignalsCallbackStubProxy == parameters.IEngagementSignalsCallbackStubProxy && this.IPostMessageServiceDefault == parameters.IPostMessageServiceDefault && this.ITrustedWebActivityCallback == parameters.ITrustedWebActivityCallback && this.ITrustedWebActivityCallbackStubProxy == parameters.ITrustedWebActivityCallbackStubProxy && this.ITrustedWebActivityCallback_Parcel == parameters.ITrustedWebActivityCallback_Parcel && this.ITrustedWebActivityServiceStubProxy == parameters.ITrustedWebActivityServiceStubProxy && this.IPostMessageServiceStub == parameters.IPostMessageServiceStub && this.ITrustedWebActivityCallbackDefault == parameters.ITrustedWebActivityCallbackDefault) {
                SparseBooleanArray sparseBooleanArray = this.ITrustedWebActivityServiceStub;
                SparseBooleanArray sparseBooleanArray2 = parameters.ITrustedWebActivityServiceStub;
                int size = sparseBooleanArray.size();
                if (sparseBooleanArray2.size() == size) {
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray = this.INotificationSideChannelDefault;
                            SparseArray<Map<TrackGroupArray, SelectionOverride>> sparseArray2 = parameters.INotificationSideChannelDefault;
                            int size2 = sparseArray.size();
                            if (sparseArray2.size() == size2) {
                                for (int i2 = 0; i2 < size2; i2++) {
                                    int iIndexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i2));
                                    if (iIndexOfKey >= 0) {
                                        Map<TrackGroupArray, SelectionOverride> mapValueAt = sparseArray.valueAt(i2);
                                        Map<TrackGroupArray, SelectionOverride> mapValueAt2 = sparseArray2.valueAt(iIndexOfKey);
                                        if (mapValueAt2.size() == mapValueAt.size()) {
                                            for (Map.Entry<TrackGroupArray, SelectionOverride> entry : mapValueAt.entrySet()) {
                                                TrackGroupArray key = entry.getKey();
                                                if (!mapValueAt2.containsKey(key) || !Util.IsEnabledMessageCompanion(entry.getValue(), mapValueAt2.get(key))) {
                                                }
                                            }
                                        }
                                    }
                                }
                                return true;
                            }
                        } else {
                            if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i)) < 0) {
                                break;
                            }
                            i++;
                        }
                    }
                }
            }
            return false;
        }

        @Override // androidx.media3.common.TrackSelectionParameters
        public final int hashCode() {
            return ((((((((((((((((((((((((((((((super.hashCode() + 31) * 31) + (this.INotificationSideChannel ? 1 : 0)) * 31) + (this.ITrustedWebActivityService ? 1 : 0)) * 31) + (this.ITrustedWebActivityServiceDefault ? 1 : 0)) * 31) + (this.IPostMessageService_Parcel ? 1 : 0)) * 31) + (this.ITrustedWebActivityCallbackStub ? 1 : 0)) * 31) + (this.IEngagementSignalsCallbackStub ? 1 : 0)) * 31) + (this.IPostMessageServiceStubProxy ? 1 : 0)) * 31) + (this.IEngagementSignalsCallbackStubProxy ? 1 : 0)) * 31) + (this.IPostMessageServiceDefault ? 1 : 0)) * 31) + (this.ITrustedWebActivityCallback ? 1 : 0)) * 31) + (this.ITrustedWebActivityCallbackStubProxy ? 1 : 0)) * 31) + (this.ITrustedWebActivityCallback_Parcel ? 1 : 0)) * 31) + (this.ITrustedWebActivityServiceStubProxy ? 1 : 0)) * 31) + (this.IPostMessageServiceStub ? 1 : 0)) * 31) + (this.ITrustedWebActivityCallbackDefault ? 1 : 0);
        }

        @Override // androidx.media3.common.TrackSelectionParameters
        public final /* synthetic */ TrackSelectionParameters.Builder FlutterError() {
            return new Builder(this, (byte) 0);
        }
    }

    public static final class SelectionOverride {
        public final int IsEnabledMessage;
        public final int IsEnabledMessageCompanion;
        public final int Messages_gKt;
        public final int[] WakelockPlusApiCompanion;
        static final String ColorUtils = Util.WakelockPlusApi(0);
        static final String FlutterError = Util.WakelockPlusApi(1);
        static final String ColorUtilsCompanion = Util.WakelockPlusApi(2);

        private SelectionOverride(int i, int[] iArr, int i2) {
            this.IsEnabledMessageCompanion = i;
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            this.WakelockPlusApiCompanion = iArrCopyOf;
            this.IsEnabledMessage = iArr.length;
            this.Messages_gKt = i2;
            Arrays.sort(iArrCopyOf);
        }

        public final int hashCode() {
            return (((this.IsEnabledMessageCompanion * 31) + Arrays.hashCode(this.WakelockPlusApiCompanion)) * 31) + this.Messages_gKt;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            SelectionOverride selectionOverride = (SelectionOverride) obj;
            return this.IsEnabledMessageCompanion == selectionOverride.IsEnabledMessageCompanion && Arrays.equals(this.WakelockPlusApiCompanion, selectionOverride.WakelockPlusApiCompanion) && this.Messages_gKt == selectionOverride.Messages_gKt;
        }

        public static SelectionOverride IsEnabledMessage(Bundle bundle) {
            int i = bundle.getInt(ColorUtils, -1);
            int[] intArray = bundle.getIntArray(FlutterError);
            int i2 = bundle.getInt(ColorUtilsCompanion, -1);
            Assertions.ColorUtilsCompanion(i >= 0 && i2 >= 0);
            Assertions.FlutterError(intArray);
            return new SelectionOverride(i, intArray, i2);
        }
    }

    static /* synthetic */ int IsEnabledMessageCompanion(Integer num, Integer num2) {
        if (num.intValue() == -1) {
            return num2.intValue() == -1 ? 0 : -1;
        }
        if (num2.intValue() == -1) {
            return 1;
        }
        return num.intValue() - num2.intValue();
    }

    public DefaultTrackSelector(Context context) {
        this(context, new AdaptiveTrackSelection.Factory());
    }

    private DefaultTrackSelector(Context context, ExoTrackSelection.Factory factory) {
        this(context, Parameters.FlutterError(context), factory);
    }

    private DefaultTrackSelector(Context context, TrackSelectionParameters trackSelectionParameters, ExoTrackSelection.Factory factory) {
        this(trackSelectionParameters, factory, context);
    }

    private DefaultTrackSelector(TrackSelectionParameters trackSelectionParameters, ExoTrackSelection.Factory factory, Context context) {
        this.Messages_gKt = new Object();
        this.ColorUtils = context != null ? context.getApplicationContext() : null;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = factory;
        boolean z = false;
        z = false;
        if (trackSelectionParameters instanceof Parameters) {
            this.ToggleMessageCompanion = (Parameters) trackSelectionParameters;
        } else {
            this.ToggleMessageCompanion = new Parameters(new Parameters.Builder(context == null ? Parameters.IPostMessageService : Parameters.FlutterError(context), z ? (byte) 1 : (byte) 0).ColorUtilsCompanion(trackSelectionParameters), z ? (byte) 1 : (byte) 0);
        }
        this.WakelockPlusApi = AudioAttributes.IsEnabledMessageCompanion;
        if (context != null && Util.ToggleMessage(context)) {
            z = true;
        }
        this.WakelockPlusApiCompanion = z;
        if (!z && context != null && Util.ToggleMessage >= 32) {
            this.ToggleMessage = SpatializerWrapperV32.ColorUtils(context);
        }
        if (this.ToggleMessageCompanion.ITrustedWebActivityCallbackStubProxy && context == null) {
            Log.ColorUtils("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    @Override // androidx.media3.exoplayer.trackselection.TrackSelector
    public final void FlutterError() {
        SpatializerWrapperV32 spatializerWrapperV32;
        Spatializer$OnSpatializerStateChangedListener spatializer$OnSpatializerStateChangedListener;
        synchronized (this.Messages_gKt) {
            if (Util.ToggleMessage >= 32 && (spatializerWrapperV32 = this.ToggleMessage) != null && (spatializer$OnSpatializerStateChangedListener = spatializerWrapperV32.FlutterError) != null && spatializerWrapperV32.ColorUtilsCompanion != null) {
                spatializerWrapperV32.ColorUtils.removeOnSpatializerStateChangedListener(spatializer$OnSpatializerStateChangedListener);
                ((Handler) Util.ColorUtilsCompanion(spatializerWrapperV32.ColorUtilsCompanion)).removeCallbacksAndMessages(null);
                spatializerWrapperV32.ColorUtilsCompanion = null;
                spatializerWrapperV32.FlutterError = null;
            }
        }
        super.FlutterError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // androidx.media3.exoplayer.trackselection.TrackSelector
    /* JADX INFO: renamed from: ToggleMessage, reason: merged with bridge method [inline-methods] */
    public Parameters ColorUtilsCompanion() {
        Parameters parameters;
        synchronized (this.Messages_gKt) {
            parameters = this.ToggleMessageCompanion;
        }
        return parameters;
    }

    @Override // androidx.media3.exoplayer.trackselection.TrackSelector
    public final void IsEnabledMessage(TrackSelectionParameters trackSelectionParameters) {
        if (trackSelectionParameters instanceof Parameters) {
            ColorUtilsCompanion((Parameters) trackSelectionParameters);
        }
        byte b = 0;
        ColorUtilsCompanion(new Parameters(new Parameters.Builder(ColorUtilsCompanion(), b).ColorUtilsCompanion(trackSelectionParameters), b));
    }

    @Override // androidx.media3.exoplayer.trackselection.TrackSelector
    public final void ColorUtils(AudioAttributes audioAttributes) {
        boolean zEquals;
        synchronized (this.Messages_gKt) {
            zEquals = this.WakelockPlusApi.equals(audioAttributes);
            this.WakelockPlusApi = audioAttributes;
        }
        if (!zEquals) {
            Messages_gKt();
        }
    }

    private void ColorUtilsCompanion(Parameters parameters) {
        boolean zEquals;
        Assertions.FlutterError(parameters);
        synchronized (this.Messages_gKt) {
            zEquals = this.ToggleMessageCompanion.equals(parameters);
            this.ToggleMessageCompanion = parameters;
        }
        if (!zEquals) {
            if (parameters.ITrustedWebActivityCallbackStubProxy && this.ColorUtils == null) {
                Log.ColorUtils("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
            }
            TrackSelector.InvalidationListener invalidationListener = this.IsEnabledMessageCompanion;
            if (invalidationListener != null) {
                invalidationListener.IsEnabledMessage();
            }
        }
    }

    @Override // androidx.media3.exoplayer.RendererCapabilities.Listener
    public final void ColorUtils(Renderer renderer) {
        boolean z;
        TrackSelector.InvalidationListener invalidationListener;
        synchronized (this.Messages_gKt) {
            z = this.ToggleMessageCompanion.ITrustedWebActivityCallbackDefault;
        }
        if (!z || (invalidationListener = this.IsEnabledMessageCompanion) == null) {
            return;
        }
        invalidationListener.ColorUtils();
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0317  */
    @Override // androidx.media3.exoplayer.trackselection.MappingTrackSelector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected final android.util.Pair<androidx.media3.exoplayer.RendererConfiguration[], androidx.media3.exoplayer.trackselection.ExoTrackSelection[]> IsEnabledMessageCompanion(androidx.media3.exoplayer.trackselection.MappingTrackSelector.MappedTrackInfo r22, int[][][] r23, final int[] r24) throws androidx.media3.exoplayer.ExoPlaybackException {
        /*
            Method dump skipped, instruction units count: 942
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.trackselection.DefaultTrackSelector.IsEnabledMessageCompanion(androidx.media3.exoplayer.trackselection.MappingTrackSelector$MappedTrackInfo, int[][][], int[]):android.util.Pair");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean FlutterError(androidx.media3.common.Format r10) {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.trackselection.DefaultTrackSelector.FlutterError(androidx.media3.common.Format):boolean");
    }

    private static <T extends TrackInfo<T>> Pair<ExoTrackSelection.Definition, Integer> ColorUtils(int i, MappingTrackSelector.MappedTrackInfo mappedTrackInfo, int[][][] iArr, TrackInfo.Factory<T> factory, Comparator<List<T>> comparator) {
        int i2;
        RandomAccess randomAccessOf;
        MappingTrackSelector.MappedTrackInfo mappedTrackInfo2 = mappedTrackInfo;
        ArrayList arrayList = new ArrayList();
        int i3 = mappedTrackInfo2.IsEnabledMessage;
        int i4 = 0;
        while (i4 < i3) {
            if (i == mappedTrackInfo2.ColorUtils[i4]) {
                TrackGroupArray trackGroupArray = mappedTrackInfo2.ColorUtilsCompanion[i4];
                for (int i5 = 0; i5 < trackGroupArray.ColorUtilsCompanion; i5++) {
                    TrackGroup trackGroup = trackGroupArray.ColorUtils.get(i5);
                    List<T> listIsEnabledMessage = factory.IsEnabledMessage(i4, trackGroup, iArr[i4][i5]);
                    boolean[] zArr = new boolean[trackGroup.IsEnabledMessage];
                    int i6 = 0;
                    while (i6 < trackGroup.IsEnabledMessage) {
                        T t = listIsEnabledMessage.get(i6);
                        int iColorUtils = t.ColorUtils();
                        if (zArr[i6] || iColorUtils == 0) {
                            i2 = i3;
                        } else {
                            if (iColorUtils == 1) {
                                randomAccessOf = ImmutableList.of(t);
                                i2 = i3;
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(t);
                                int i7 = i6 + 1;
                                while (i7 < trackGroup.IsEnabledMessage) {
                                    T t2 = listIsEnabledMessage.get(i7);
                                    int i8 = i3;
                                    if (t2.ColorUtils() == 2 && t.ColorUtils(t2)) {
                                        arrayList2.add(t2);
                                        zArr[i7] = true;
                                    }
                                    i7++;
                                    i3 = i8;
                                }
                                i2 = i3;
                                randomAccessOf = arrayList2;
                            }
                            arrayList.add(randomAccessOf);
                        }
                        i6++;
                        i3 = i2;
                    }
                }
            }
            i4++;
            mappedTrackInfo2 = mappedTrackInfo;
            i3 = i3;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i9 = 0; i9 < list.size(); i9++) {
            iArr2[i9] = ((TrackInfo) list.get(i9)).ColorUtils;
        }
        TrackInfo trackInfo = (TrackInfo) list.get(0);
        return Pair.create(new ExoTrackSelection.Definition(trackInfo.FlutterError, iArr2), Integer.valueOf(trackInfo.ColorUtilsCompanion));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Messages_gKt() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.Messages_gKt
            monitor-enter(r0)
            androidx.media3.exoplayer.trackselection.DefaultTrackSelector$Parameters r1 = r3.ToggleMessageCompanion     // Catch: java.lang.Throwable -> L29
            boolean r1 = r1.ITrustedWebActivityCallbackStubProxy     // Catch: java.lang.Throwable -> L29
            if (r1 == 0) goto L1d
            boolean r1 = r3.WakelockPlusApiCompanion     // Catch: java.lang.Throwable -> L29
            if (r1 != 0) goto L1d
            int r1 = androidx.media3.common.util.Util.ToggleMessage     // Catch: java.lang.Throwable -> L29
            r2 = 32
            if (r1 < r2) goto L1d
            androidx.media3.exoplayer.trackselection.DefaultTrackSelector$SpatializerWrapperV32 r1 = r3.ToggleMessage     // Catch: java.lang.Throwable -> L29
            if (r1 == 0) goto L1d
            boolean r1 = r1.IsEnabledMessage     // Catch: java.lang.Throwable -> L29
            if (r1 == 0) goto L1d
            r1 = 1
            goto L1e
        L1d:
            r1 = 0
        L1e:
            monitor-exit(r0)
            if (r1 == 0) goto L28
            androidx.media3.exoplayer.trackselection.TrackSelector$InvalidationListener r0 = r3.IsEnabledMessageCompanion
            if (r0 == 0) goto L28
            r0.IsEnabledMessage()
        L28:
            return
        L29:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.trackselection.DefaultTrackSelector.Messages_gKt():void");
    }

    private static void ColorUtilsCompanion(TrackGroupArray trackGroupArray, TrackSelectionParameters trackSelectionParameters, Map<Integer, TrackSelectionOverride> map) {
        TrackSelectionOverride trackSelectionOverride;
        for (int i = 0; i < trackGroupArray.ColorUtilsCompanion; i++) {
            TrackSelectionOverride trackSelectionOverride2 = trackSelectionParameters._CREATION.get(trackGroupArray.ColorUtils.get(i));
            if (trackSelectionOverride2 != null && ((trackSelectionOverride = map.get(Integer.valueOf(trackSelectionOverride2.ColorUtils.ColorUtils))) == null || (trackSelectionOverride.ColorUtilsCompanion.isEmpty() && !trackSelectionOverride2.ColorUtilsCompanion.isEmpty()))) {
                map.put(Integer.valueOf(trackSelectionOverride2.ColorUtils.ColorUtils), trackSelectionOverride2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean ColorUtilsCompanion(Parameters parameters, int i, Format format) {
        if (RendererCapabilities.CC.IsEnabledMessage(i) == 0) {
            return false;
        }
        if (parameters.ColorUtilsCompanion.ColorUtilsCompanion && (RendererCapabilities.CC.IsEnabledMessage(i) & 2048) == 0) {
            return false;
        }
        if (parameters.ColorUtilsCompanion.FlutterError) {
            return !(format.ITrustedWebActivityCallbackStubProxy != 0 || format.ITrustedWebActivityCallbackStub != 0) || ((RendererCapabilities.CC.IsEnabledMessage(i) & 1024) != 0);
        }
        return true;
    }

    protected static String IsEnabledMessageCompanion(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, C.LANGUAGE_UNDETERMINED)) {
            return null;
        }
        return str;
    }

    protected static int ColorUtils(Format format, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(format.INotificationSideChannel_Parcel)) {
            return 4;
        }
        String str2 = null;
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, C.LANGUAGE_UNDETERMINED)) {
            str = null;
        }
        String str3 = format.INotificationSideChannel_Parcel;
        if (!TextUtils.isEmpty(str3) && !TextUtils.equals(str3, C.LANGUAGE_UNDETERMINED)) {
            str2 = str3;
        }
        if (str2 == null || str == null) {
            return (z && str2 == null) ? 1 : 0;
        }
        if (str2.startsWith(str) || str.startsWith(str2)) {
            return 3;
        }
        return Util.ColorUtils(str2, Global.HYPHEN)[0].equals(Util.ColorUtils(str, Global.HYPHEN)[0]) ? 2 : 0;
    }

    static abstract class TrackInfo<T extends TrackInfo<T>> {
        public final int ColorUtils;
        public final int ColorUtilsCompanion;
        public final TrackGroup FlutterError;
        public final Format IsEnabledMessage;

        public interface Factory<T extends TrackInfo<T>> {
            List<T> IsEnabledMessage(int i, TrackGroup trackGroup, int[] iArr);
        }

        public abstract int ColorUtils();

        public abstract boolean ColorUtils(T t);

        public TrackInfo(int i, TrackGroup trackGroup, int i2) {
            this.ColorUtilsCompanion = i;
            this.FlutterError = trackGroup;
            this.ColorUtils = i2;
            this.IsEnabledMessage = trackGroup.IsEnabledMessageCompanion[i2];
        }
    }

    static final class VideoTrackInfo extends TrackInfo<VideoTrackInfo> {
        private final int ArtificialStackFrames;
        private final boolean CoroutineDebuggingKt;
        private final boolean ICustomTabsCallbackDefault;
        private final boolean IsEnabledMessageCompanion;
        private final int Messages_gKt;
        private final boolean ToggleMessage;
        private final int ToggleMessageCompanion;
        private final boolean WakelockPlusApi;
        private final int WakelockPlusApiCodec;
        private final boolean WakelockPlusApiCompanion;
        private final boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
        private final boolean WakelockPlusApiCompanionExternalSyntheticLambda1;
        private final Parameters WakelockPlusApiCompanioncodec2;
        private final int _BOUNDARY;
        private final int _CREATION;

        @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo
        public final /* synthetic */ boolean ColorUtils(TrackInfo trackInfo) {
            VideoTrackInfo videoTrackInfo = (VideoTrackInfo) trackInfo;
            return (this.IsEnabledMessageCompanion || Util.IsEnabledMessageCompanion(this.IsEnabledMessage.MediaBrowserCompatApi21Impl, videoTrackInfo.IsEnabledMessage.MediaBrowserCompatApi21Impl)) && (this.WakelockPlusApiCompanioncodec2.IPostMessageService_Parcel || (this.ICustomTabsCallbackDefault == videoTrackInfo.ICustomTabsCallbackDefault && this.CoroutineDebuggingKt == videoTrackInfo.CoroutineDebuggingKt));
        }

        public static ImmutableList<VideoTrackInfo> FlutterError(int i, TrackGroup trackGroup, Parameters parameters, int[] iArr, int i2) {
            int iColorUtils = DefaultTrackSelector.ColorUtils(trackGroup, parameters.IEngagementSignalsCallback, parameters.ICustomTabsService_Parcel, parameters.IEngagementSignalsCallbackDefault);
            ImmutableList.Builder builder = ImmutableList.builder();
            for (int i3 = 0; i3 < trackGroup.IsEnabledMessage; i3++) {
                int iIsEnabledMessageCompanion = trackGroup.IsEnabledMessageCompanion[i3].IsEnabledMessageCompanion();
                builder.add(new VideoTrackInfo(i, trackGroup, i3, parameters, iArr[i3], i2, iColorUtils == Integer.MAX_VALUE || (iIsEnabledMessageCompanion != -1 && iIsEnabledMessageCompanion <= iColorUtils)));
            }
            return builder.build();
        }

        private VideoTrackInfo(int i, TrackGroup trackGroup, int i2, Parameters parameters, int i3, int i4, boolean z) {
            super(i, trackGroup, i2);
            this.WakelockPlusApiCompanioncodec2 = parameters;
            int i5 = parameters.ITrustedWebActivityServiceDefault ? 24 : 16;
            int i6 = 1;
            int i7 = 0;
            this.IsEnabledMessageCompanion = parameters.ITrustedWebActivityService && (i4 & i5) != 0;
            this.ToggleMessage = z && (this.IsEnabledMessage.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal == -1 || this.IsEnabledMessage.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal <= parameters.WakelockPlusApiCompanionExternalSyntheticLambda1) && ((this.IsEnabledMessage.INotificationSideChannel == -1 || this.IsEnabledMessage.INotificationSideChannel <= parameters.WakelockPlusApiCompanionExternalSyntheticLambda0) && ((this.IsEnabledMessage.ITrustedWebActivityServiceDefault == -1.0f || this.IsEnabledMessage.ITrustedWebActivityServiceDefault <= ((float) parameters.WakelockPlusApiCompanioncodec2)) && (this.IsEnabledMessage.IEngagementSignalsCallbackStubProxy == -1 || this.IsEnabledMessage.IEngagementSignalsCallbackStubProxy <= parameters.WakelockPlusApiCodec)));
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = z && (this.IsEnabledMessage.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal == -1 || this.IsEnabledMessage.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal >= parameters.ICustomTabsCallback) && ((this.IsEnabledMessage.INotificationSideChannel == -1 || this.IsEnabledMessage.INotificationSideChannel >= parameters.CoroutineDebuggingKt) && ((this.IsEnabledMessage.ITrustedWebActivityServiceDefault == -1.0f || this.IsEnabledMessage.ITrustedWebActivityServiceDefault >= ((float) parameters.ICustomTabsCallbackDefault)) && (this.IsEnabledMessage.IEngagementSignalsCallbackStubProxy == -1 || this.IsEnabledMessage.IEngagementSignalsCallbackStubProxy >= parameters.ArtificialStackFrames)));
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = RendererCapabilities.CC.ColorUtilsCompanion(i3, false);
            this.WakelockPlusApi = this.IsEnabledMessage.ITrustedWebActivityServiceDefault != -1.0f && this.IsEnabledMessage.ITrustedWebActivityServiceDefault >= 10.0f;
            this.ToggleMessageCompanion = this.IsEnabledMessage.IEngagementSignalsCallbackStubProxy;
            this.WakelockPlusApiCodec = this.IsEnabledMessage.IsEnabledMessageCompanion();
            this._BOUNDARY = DefaultTrackSelector.IsEnabledMessage(this.IsEnabledMessage.write, parameters.ICustomTabsServiceStub);
            this.WakelockPlusApiCompanion = this.IsEnabledMessage.write == 0 || (this.IsEnabledMessage.write & 1) != 0;
            int i8 = 0;
            while (true) {
                if (i8 >= parameters.ICustomTabsService.size()) {
                    i8 = Integer.MAX_VALUE;
                    break;
                } else if (this.IsEnabledMessage.MediaBrowserCompatApi21Impl != null && this.IsEnabledMessage.MediaBrowserCompatApi21Impl.equals(parameters.ICustomTabsService.get(i8))) {
                    break;
                } else {
                    i8++;
                }
            }
            this.ArtificialStackFrames = i8;
            this.ICustomTabsCallbackDefault = RendererCapabilities.CC.FlutterError(i3) == 128;
            this.CoroutineDebuggingKt = RendererCapabilities.CC.WakelockPlusApi(i3) == 64;
            this.Messages_gKt = DefaultTrackSelector.ColorUtilsCompanion(this.IsEnabledMessage.MediaBrowserCompatApi21Impl);
            if ((this.IsEnabledMessage.write & 16384) == 0 && RendererCapabilities.CC.ColorUtilsCompanion(i3, this.WakelockPlusApiCompanioncodec2.ITrustedWebActivityCallback_Parcel) && (this.ToggleMessage || this.WakelockPlusApiCompanioncodec2.INotificationSideChannel)) {
                if (RendererCapabilities.CC.ColorUtilsCompanion(i3, false) && this.WakelockPlusApiCompanionExternalSyntheticLambda1 && this.ToggleMessage && this.IsEnabledMessage.IEngagementSignalsCallbackStubProxy != -1 && !this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion && !this.WakelockPlusApiCompanioncodec2.WakelockPlusApiCompanion && (i5 & i3) != 0) {
                    i6 = 2;
                }
                i7 = i6;
            }
            this._CREATION = i7;
        }

        public static int ColorUtilsCompanion(List<VideoTrackInfo> list, List<VideoTrackInfo> list2) {
            return ComparisonChain.start().compare((VideoTrackInfo) Collections.max(list, new Comparator() { // from class: androidx.media3.exoplayer.trackselection.DefaultTrackSelector$VideoTrackInfo$$ExternalSyntheticLambda0
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return DefaultTrackSelector.VideoTrackInfo.ColorUtilsCompanion((DefaultTrackSelector.VideoTrackInfo) obj, (DefaultTrackSelector.VideoTrackInfo) obj2);
                }
            }), (VideoTrackInfo) Collections.max(list2, new Comparator() { // from class: androidx.media3.exoplayer.trackselection.DefaultTrackSelector$VideoTrackInfo$$ExternalSyntheticLambda0
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return DefaultTrackSelector.VideoTrackInfo.ColorUtilsCompanion((DefaultTrackSelector.VideoTrackInfo) obj, (DefaultTrackSelector.VideoTrackInfo) obj2);
                }
            }), new Comparator() { // from class: androidx.media3.exoplayer.trackselection.DefaultTrackSelector$VideoTrackInfo$$ExternalSyntheticLambda0
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return DefaultTrackSelector.VideoTrackInfo.ColorUtilsCompanion((DefaultTrackSelector.VideoTrackInfo) obj, (DefaultTrackSelector.VideoTrackInfo) obj2);
                }
            }).compare(list.size(), list2.size()).compare((VideoTrackInfo) Collections.max(list, new Comparator() { // from class: androidx.media3.exoplayer.trackselection.DefaultTrackSelector$VideoTrackInfo$$ExternalSyntheticLambda1
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return DefaultTrackSelector.VideoTrackInfo.FlutterError((DefaultTrackSelector.VideoTrackInfo) obj, (DefaultTrackSelector.VideoTrackInfo) obj2);
                }
            }), (VideoTrackInfo) Collections.max(list2, new Comparator() { // from class: androidx.media3.exoplayer.trackselection.DefaultTrackSelector$VideoTrackInfo$$ExternalSyntheticLambda1
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return DefaultTrackSelector.VideoTrackInfo.FlutterError((DefaultTrackSelector.VideoTrackInfo) obj, (DefaultTrackSelector.VideoTrackInfo) obj2);
                }
            }), new Comparator() { // from class: androidx.media3.exoplayer.trackselection.DefaultTrackSelector$VideoTrackInfo$$ExternalSyntheticLambda1
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return DefaultTrackSelector.VideoTrackInfo.FlutterError((DefaultTrackSelector.VideoTrackInfo) obj, (DefaultTrackSelector.VideoTrackInfo) obj2);
                }
            }).result();
        }

        public static /* synthetic */ int FlutterError(VideoTrackInfo videoTrackInfo, VideoTrackInfo videoTrackInfo2) {
            Ordering orderingReverse = (videoTrackInfo.ToggleMessage && videoTrackInfo.WakelockPlusApiCompanionExternalSyntheticLambda0) ? DefaultTrackSelector.ColorUtilsCompanion : DefaultTrackSelector.ColorUtilsCompanion.reverse();
            ComparisonChain comparisonChainStart = ComparisonChain.start();
            if (videoTrackInfo.WakelockPlusApiCompanioncodec2.WakelockPlusApiCompanion) {
                comparisonChainStart = comparisonChainStart.compare(Integer.valueOf(videoTrackInfo.ToggleMessageCompanion), Integer.valueOf(videoTrackInfo2.ToggleMessageCompanion), DefaultTrackSelector.ColorUtilsCompanion.reverse());
            }
            return comparisonChainStart.compare(Integer.valueOf(videoTrackInfo.WakelockPlusApiCodec), Integer.valueOf(videoTrackInfo2.WakelockPlusApiCodec), orderingReverse).compare(Integer.valueOf(videoTrackInfo.ToggleMessageCompanion), Integer.valueOf(videoTrackInfo2.ToggleMessageCompanion), orderingReverse).result();
        }

        public static /* synthetic */ int ColorUtilsCompanion(VideoTrackInfo videoTrackInfo, VideoTrackInfo videoTrackInfo2) {
            ComparisonChain comparisonChainCompareFalseFirst = ComparisonChain.start().compareFalseFirst(videoTrackInfo.WakelockPlusApiCompanionExternalSyntheticLambda0, videoTrackInfo2.WakelockPlusApiCompanionExternalSyntheticLambda0).compare(videoTrackInfo._BOUNDARY, videoTrackInfo2._BOUNDARY).compareFalseFirst(videoTrackInfo.WakelockPlusApiCompanion, videoTrackInfo2.WakelockPlusApiCompanion).compareFalseFirst(videoTrackInfo.WakelockPlusApi, videoTrackInfo2.WakelockPlusApi).compareFalseFirst(videoTrackInfo.ToggleMessage, videoTrackInfo2.ToggleMessage).compareFalseFirst(videoTrackInfo.WakelockPlusApiCompanionExternalSyntheticLambda1, videoTrackInfo2.WakelockPlusApiCompanionExternalSyntheticLambda1);
            int i = videoTrackInfo.ArtificialStackFrames;
            int i2 = videoTrackInfo2.ArtificialStackFrames;
            ComparisonChain comparisonChainCompareFalseFirst2 = comparisonChainCompareFalseFirst.compare(Integer.valueOf(i), Integer.valueOf(i2), Ordering.natural().reverse()).compareFalseFirst(videoTrackInfo.ICustomTabsCallbackDefault, videoTrackInfo2.ICustomTabsCallbackDefault).compareFalseFirst(videoTrackInfo.CoroutineDebuggingKt, videoTrackInfo2.CoroutineDebuggingKt);
            if (videoTrackInfo.ICustomTabsCallbackDefault && videoTrackInfo.CoroutineDebuggingKt) {
                comparisonChainCompareFalseFirst2 = comparisonChainCompareFalseFirst2.compare(videoTrackInfo.Messages_gKt, videoTrackInfo2.Messages_gKt);
            }
            return comparisonChainCompareFalseFirst2.result();
        }

        @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo
        public final int ColorUtils() {
            return this._CREATION;
        }
    }

    static final class AudioTrackInfo extends TrackInfo<AudioTrackInfo> implements Comparable<AudioTrackInfo> {
        private final Parameters ArtificialStackFrames;
        private final int CoroutineDebuggingKt;
        private final int ICustomTabsCallback;
        private final int ICustomTabsCallbackDefault;
        private final boolean ICustomTabsCallbackStub;
        private final boolean ICustomTabsCallbackStubProxy;
        private final int ICustomTabsCallback_Parcel;
        private final boolean IsEnabledMessageCompanion;
        private final int Messages_gKt;
        private final int ToggleMessage;
        private final boolean ToggleMessageCompanion;
        private final boolean WakelockPlusApi;
        private final String WakelockPlusApiCodec;
        private final boolean WakelockPlusApiCompanion;
        private final int WakelockPlusApiCompanionExternalSyntheticLambda0;
        private final int WakelockPlusApiCompanionExternalSyntheticLambda1;
        private final boolean WakelockPlusApiCompanioncodec2;
        private final int _BOUNDARY;
        private final int _CREATION;

        @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo
        public final /* synthetic */ boolean ColorUtils(TrackInfo trackInfo) {
            AudioTrackInfo audioTrackInfo = (AudioTrackInfo) trackInfo;
            return (this.ArtificialStackFrames.IEngagementSignalsCallbackStubProxy || (this.IsEnabledMessage.IPostMessageService != -1 && this.IsEnabledMessage.IPostMessageService == audioTrackInfo.IsEnabledMessage.IPostMessageService)) && (this.IsEnabledMessageCompanion || (this.IsEnabledMessage.MediaBrowserCompatApi21Impl != null && TextUtils.equals(this.IsEnabledMessage.MediaBrowserCompatApi21Impl, audioTrackInfo.IsEnabledMessage.MediaBrowserCompatApi21Impl))) && ((this.ArtificialStackFrames.IPostMessageServiceStubProxy || (this.IsEnabledMessage.AudioAttributesImplBaseParcelizer != -1 && this.IsEnabledMessage.AudioAttributesImplBaseParcelizer == audioTrackInfo.IsEnabledMessage.AudioAttributesImplBaseParcelizer)) && (this.ArtificialStackFrames.IPostMessageServiceDefault || (this.ICustomTabsCallbackStubProxy == audioTrackInfo.ICustomTabsCallbackStubProxy && this.ICustomTabsCallbackStub == audioTrackInfo.ICustomTabsCallbackStub)));
        }

        public static ImmutableList<AudioTrackInfo> ColorUtils(int i, TrackGroup trackGroup, Parameters parameters, int[] iArr, boolean z, Predicate<Format> predicate, int i2) {
            ImmutableList.Builder builder = ImmutableList.builder();
            for (int i3 = 0; i3 < trackGroup.IsEnabledMessage; i3++) {
                builder.add(new AudioTrackInfo(i, trackGroup, i3, parameters, iArr[i3], z, predicate, i2));
            }
            return builder.build();
        }

        private AudioTrackInfo(int i, TrackGroup trackGroup, int i2, Parameters parameters, int i3, boolean z, Predicate<Format> predicate, int i4) {
            int i5;
            int iColorUtils;
            int iColorUtils2;
            super(i, trackGroup, i2);
            this.ArtificialStackFrames = parameters;
            int i6 = parameters.ITrustedWebActivityCallback ? 24 : 16;
            int i7 = 1;
            int i8 = 0;
            this.IsEnabledMessageCompanion = parameters.IEngagementSignalsCallbackStub && (i4 & i6) != 0;
            this.WakelockPlusApiCodec = DefaultTrackSelector.IsEnabledMessageCompanion(this.IsEnabledMessage.INotificationSideChannel_Parcel);
            this.WakelockPlusApiCompanioncodec2 = RendererCapabilities.CC.ColorUtilsCompanion(i3, false);
            int i9 = 0;
            while (true) {
                i5 = Integer.MAX_VALUE;
                if (i9 >= parameters._BOUNDARY.size()) {
                    iColorUtils = 0;
                    i9 = Integer.MAX_VALUE;
                    break;
                } else {
                    iColorUtils = DefaultTrackSelector.ColorUtils(this.IsEnabledMessage, parameters._BOUNDARY.get(i9), false);
                    if (iColorUtils > 0) {
                        break;
                    } else {
                        i9++;
                    }
                }
            }
            this.CoroutineDebuggingKt = i9;
            this._CREATION = iColorUtils;
            this.ICustomTabsCallbackDefault = DefaultTrackSelector.IsEnabledMessage(this.IsEnabledMessage.write, parameters.ICustomTabsServiceDefault);
            this.ToggleMessageCompanion = this.IsEnabledMessage.write == 0 || (this.IsEnabledMessage.write & 1) != 0;
            this.WakelockPlusApi = (this.IsEnabledMessage.MediaBrowserCompatCallbackHandler & 1) != 0;
            this.Messages_gKt = this.IsEnabledMessage.IPostMessageService;
            this.ICustomTabsCallback = this.IsEnabledMessage.AudioAttributesImplBaseParcelizer;
            this.ToggleMessage = this.IsEnabledMessage.IEngagementSignalsCallbackStubProxy;
            this.WakelockPlusApiCompanion = (this.IsEnabledMessage.IEngagementSignalsCallbackStubProxy == -1 || this.IsEnabledMessage.IEngagementSignalsCallbackStubProxy <= parameters.ToggleMessage) && (this.IsEnabledMessage.IPostMessageService == -1 || this.IsEnabledMessage.IPostMessageService <= parameters.WakelockPlusApi) && predicate.apply(this.IsEnabledMessage);
            String[] strArrIsEnabledMessage = Util.IsEnabledMessage();
            int i10 = 0;
            while (true) {
                if (i10 >= strArrIsEnabledMessage.length) {
                    iColorUtils2 = 0;
                    i10 = Integer.MAX_VALUE;
                    break;
                } else {
                    iColorUtils2 = DefaultTrackSelector.ColorUtils(this.IsEnabledMessage, strArrIsEnabledMessage[i10], false);
                    if (iColorUtils2 > 0) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i10;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = iColorUtils2;
            int i11 = 0;
            while (true) {
                if (i11 < parameters.ICustomTabsCallbackStub.size()) {
                    if (this.IsEnabledMessage.MediaBrowserCompatApi21Impl != null && this.IsEnabledMessage.MediaBrowserCompatApi21Impl.equals(parameters.ICustomTabsCallbackStub.get(i11))) {
                        i5 = i11;
                        break;
                    }
                    i11++;
                } else {
                    break;
                }
            }
            this._BOUNDARY = i5;
            this.ICustomTabsCallbackStubProxy = RendererCapabilities.CC.FlutterError(i3) == 128;
            this.ICustomTabsCallbackStub = RendererCapabilities.CC.WakelockPlusApi(i3) == 64;
            if (RendererCapabilities.CC.ColorUtilsCompanion(i3, this.ArtificialStackFrames.ITrustedWebActivityCallback_Parcel) && ((this.WakelockPlusApiCompanion || this.ArtificialStackFrames.ITrustedWebActivityCallbackStub) && (this.ArtificialStackFrames.ColorUtilsCompanion.IsEnabledMessage != 2 || DefaultTrackSelector.ColorUtilsCompanion(this.ArtificialStackFrames, i3, this.IsEnabledMessage)))) {
                if (RendererCapabilities.CC.ColorUtilsCompanion(i3, false) && this.WakelockPlusApiCompanion && this.IsEnabledMessage.IEngagementSignalsCallbackStubProxy != -1 && !this.ArtificialStackFrames.IsEnabledMessageCompanion && !this.ArtificialStackFrames.WakelockPlusApiCompanion && ((this.ArtificialStackFrames.IPostMessageServiceStub || !z) && this.ArtificialStackFrames.ColorUtilsCompanion.IsEnabledMessage != 2 && (i6 & i3) != 0)) {
                    i7 = 2;
                }
                i8 = i7;
            }
            this.ICustomTabsCallback_Parcel = i8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
        public int compareTo(AudioTrackInfo audioTrackInfo) {
            Ordering orderingReverse = (this.WakelockPlusApiCompanion && this.WakelockPlusApiCompanioncodec2) ? DefaultTrackSelector.ColorUtilsCompanion : DefaultTrackSelector.ColorUtilsCompanion.reverse();
            ComparisonChain comparisonChainCompare = ComparisonChain.start().compareFalseFirst(this.WakelockPlusApiCompanioncodec2, audioTrackInfo.WakelockPlusApiCompanioncodec2).compare(Integer.valueOf(this.CoroutineDebuggingKt), Integer.valueOf(audioTrackInfo.CoroutineDebuggingKt), Ordering.natural().reverse()).compare(this._CREATION, audioTrackInfo._CREATION).compare(this.ICustomTabsCallbackDefault, audioTrackInfo.ICustomTabsCallbackDefault).compareFalseFirst(this.WakelockPlusApi, audioTrackInfo.WakelockPlusApi).compareFalseFirst(this.ToggleMessageCompanion, audioTrackInfo.ToggleMessageCompanion).compare(Integer.valueOf(this.WakelockPlusApiCompanionExternalSyntheticLambda1), Integer.valueOf(audioTrackInfo.WakelockPlusApiCompanionExternalSyntheticLambda1), Ordering.natural().reverse()).compare(this.WakelockPlusApiCompanionExternalSyntheticLambda0, audioTrackInfo.WakelockPlusApiCompanionExternalSyntheticLambda0).compareFalseFirst(this.WakelockPlusApiCompanion, audioTrackInfo.WakelockPlusApiCompanion).compare(Integer.valueOf(this._BOUNDARY), Integer.valueOf(audioTrackInfo._BOUNDARY), Ordering.natural().reverse());
            if (this.ArtificialStackFrames.WakelockPlusApiCompanion) {
                comparisonChainCompare = comparisonChainCompare.compare(Integer.valueOf(this.ToggleMessage), Integer.valueOf(audioTrackInfo.ToggleMessage), DefaultTrackSelector.ColorUtilsCompanion.reverse());
            }
            ComparisonChain comparisonChainCompare2 = comparisonChainCompare.compareFalseFirst(this.ICustomTabsCallbackStubProxy, audioTrackInfo.ICustomTabsCallbackStubProxy).compareFalseFirst(this.ICustomTabsCallbackStub, audioTrackInfo.ICustomTabsCallbackStub).compare(Integer.valueOf(this.Messages_gKt), Integer.valueOf(audioTrackInfo.Messages_gKt), orderingReverse).compare(Integer.valueOf(this.ICustomTabsCallback), Integer.valueOf(audioTrackInfo.ICustomTabsCallback), orderingReverse);
            if (Util.IsEnabledMessageCompanion(this.WakelockPlusApiCodec, audioTrackInfo.WakelockPlusApiCodec)) {
                comparisonChainCompare2 = comparisonChainCompare2.compare(Integer.valueOf(this.ToggleMessage), Integer.valueOf(audioTrackInfo.ToggleMessage), orderingReverse);
            }
            return comparisonChainCompare2.result();
        }

        public static int ColorUtilsCompanion(List<AudioTrackInfo> list, List<AudioTrackInfo> list2) {
            return ((AudioTrackInfo) Collections.max(list)).compareTo((AudioTrackInfo) Collections.max(list2));
        }

        @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo
        public final int ColorUtils() {
            return this.ICustomTabsCallback_Parcel;
        }
    }

    static final class TextTrackInfo extends TrackInfo<TextTrackInfo> implements Comparable<TextTrackInfo> {
        private final int ArtificialStackFrames;
        private final boolean IsEnabledMessageCompanion;
        private final int Messages_gKt;
        private final int ToggleMessage;
        private final boolean ToggleMessageCompanion;
        private final boolean WakelockPlusApi;
        private final int WakelockPlusApiCodec;
        private final boolean WakelockPlusApiCompanion;
        private final int WakelockPlusApiCompanionExternalSyntheticLambda1;

        @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo
        public final /* bridge */ /* synthetic */ boolean ColorUtils(TrackInfo trackInfo) {
            return false;
        }

        public static ImmutableList<TextTrackInfo> ColorUtils(int i, TrackGroup trackGroup, Parameters parameters, int[] iArr, String str) {
            ImmutableList.Builder builder = ImmutableList.builder();
            for (int i2 = 0; i2 < trackGroup.IsEnabledMessage; i2++) {
                builder.add(new TextTrackInfo(i, trackGroup, i2, parameters, iArr[i2], str));
            }
            return builder.build();
        }

        private TextTrackInfo(int i, TrackGroup trackGroup, int i2, Parameters parameters, int i3, String str) {
            ImmutableList<String> immutableListOf;
            int iColorUtils;
            super(i, trackGroup, i2);
            int i4 = 0;
            this.ToggleMessageCompanion = RendererCapabilities.CC.ColorUtilsCompanion(i3, false);
            int i5 = this.IsEnabledMessage.MediaBrowserCompatCallbackHandler & (~parameters.ToggleMessageCompanion);
            this.WakelockPlusApiCompanion = (i5 & 1) != 0;
            this.WakelockPlusApi = (i5 & 2) != 0;
            if (parameters.ICustomTabsCallbackStubProxy.isEmpty()) {
                immutableListOf = ImmutableList.of("");
            } else {
                immutableListOf = parameters.ICustomTabsCallbackStubProxy;
            }
            int i6 = 0;
            while (true) {
                if (i6 >= immutableListOf.size()) {
                    i6 = Integer.MAX_VALUE;
                    iColorUtils = 0;
                    break;
                } else {
                    iColorUtils = DefaultTrackSelector.ColorUtils(this.IsEnabledMessage, immutableListOf.get(i6), parameters.ICustomTabsServiceStubProxy);
                    if (iColorUtils > 0) {
                        break;
                    } else {
                        i6++;
                    }
                }
            }
            this.Messages_gKt = i6;
            this.ToggleMessage = iColorUtils;
            int iIsEnabledMessage = DefaultTrackSelector.IsEnabledMessage(this.IsEnabledMessage.write, parameters.ICustomTabsCallback_Parcel);
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = iIsEnabledMessage;
            this.IsEnabledMessageCompanion = (this.IsEnabledMessage.write & 1088) != 0;
            int iColorUtils2 = DefaultTrackSelector.ColorUtils(this.IsEnabledMessage, str, DefaultTrackSelector.IsEnabledMessageCompanion(str) == null);
            this.WakelockPlusApiCodec = iColorUtils2;
            boolean z = iColorUtils > 0 || (parameters.ICustomTabsCallbackStubProxy.isEmpty() && iIsEnabledMessage > 0) || this.WakelockPlusApiCompanion || (this.WakelockPlusApi && iColorUtils2 > 0);
            if (RendererCapabilities.CC.ColorUtilsCompanion(i3, parameters.ITrustedWebActivityCallback_Parcel) && z) {
                i4 = 1;
            }
            this.ArtificialStackFrames = i4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public int compareTo(TextTrackInfo textTrackInfo) {
            ComparisonChain comparisonChainCompare = ComparisonChain.start().compareFalseFirst(this.ToggleMessageCompanion, textTrackInfo.ToggleMessageCompanion).compare(Integer.valueOf(this.Messages_gKt), Integer.valueOf(textTrackInfo.Messages_gKt), Ordering.natural().reverse()).compare(this.ToggleMessage, textTrackInfo.ToggleMessage).compare(this.WakelockPlusApiCompanionExternalSyntheticLambda1, textTrackInfo.WakelockPlusApiCompanionExternalSyntheticLambda1).compareFalseFirst(this.WakelockPlusApiCompanion, textTrackInfo.WakelockPlusApiCompanion).compare(Boolean.valueOf(this.WakelockPlusApi), Boolean.valueOf(textTrackInfo.WakelockPlusApi), this.ToggleMessage == 0 ? Ordering.natural() : Ordering.natural().reverse()).compare(this.WakelockPlusApiCodec, textTrackInfo.WakelockPlusApiCodec);
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 == 0) {
                comparisonChainCompare = comparisonChainCompare.compareTrueFirst(this.IsEnabledMessageCompanion, textTrackInfo.IsEnabledMessageCompanion);
            }
            return comparisonChainCompare.result();
        }

        public static int IsEnabledMessage(List<TextTrackInfo> list, List<TextTrackInfo> list2) {
            return list.get(0).compareTo(list2.get(0));
        }

        @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo
        public final int ColorUtils() {
            return this.ArtificialStackFrames;
        }
    }

    static final class ImageTrackInfo extends TrackInfo<ImageTrackInfo> implements Comparable<ImageTrackInfo> {
        private final int IsEnabledMessageCompanion;
        private final int Messages_gKt;

        @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo
        public final /* bridge */ /* synthetic */ boolean ColorUtils(TrackInfo trackInfo) {
            return false;
        }

        @Override // java.lang.Comparable
        public final /* synthetic */ int compareTo(ImageTrackInfo imageTrackInfo) {
            return Integer.compare(this.IsEnabledMessageCompanion, imageTrackInfo.IsEnabledMessageCompanion);
        }

        public static ImmutableList<ImageTrackInfo> FlutterError(int i, TrackGroup trackGroup, Parameters parameters, int[] iArr) {
            ImmutableList.Builder builder = ImmutableList.builder();
            for (int i2 = 0; i2 < trackGroup.IsEnabledMessage; i2++) {
                builder.add(new ImageTrackInfo(i, trackGroup, i2, parameters, iArr[i2]));
            }
            return builder.build();
        }

        private ImageTrackInfo(int i, TrackGroup trackGroup, int i2, Parameters parameters, int i3) {
            super(i, trackGroup, i2);
            this.Messages_gKt = RendererCapabilities.CC.ColorUtilsCompanion(i3, parameters.ITrustedWebActivityCallback_Parcel) ? 1 : 0;
            this.IsEnabledMessageCompanion = this.IsEnabledMessage.IsEnabledMessageCompanion();
        }

        public static int ColorUtils(List<ImageTrackInfo> list, List<ImageTrackInfo> list2) {
            return Integer.compare(list.get(0).IsEnabledMessageCompanion, list2.get(0).IsEnabledMessageCompanion);
        }

        @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo
        public final int ColorUtils() {
            return this.Messages_gKt;
        }
    }

    static final class OtherTrackScore implements Comparable<OtherTrackScore> {
        private final boolean ColorUtils;
        private final boolean ColorUtilsCompanion;

        public OtherTrackScore(Format format, int i) {
            this.ColorUtilsCompanion = (format.MediaBrowserCompatCallbackHandler & 1) != 0;
            this.ColorUtils = RendererCapabilities.CC.ColorUtilsCompanion(i, false);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
        public final int compareTo(OtherTrackScore otherTrackScore) {
            return ComparisonChain.start().compareFalseFirst(this.ColorUtils, otherTrackScore.ColorUtils).compareFalseFirst(this.ColorUtilsCompanion, otherTrackScore.ColorUtilsCompanion).result();
        }
    }

    static class SpatializerWrapperV32 {
        final Spatializer ColorUtils;
        Handler ColorUtilsCompanion;
        Spatializer$OnSpatializerStateChangedListener FlutterError;
        final boolean IsEnabledMessage;

        public static SpatializerWrapperV32 ColorUtils(Context context) {
            AudioManager audioManager = (AudioManager) context.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
            if (audioManager == null) {
                return null;
            }
            return new SpatializerWrapperV32(audioManager.getSpatializer());
        }

        private SpatializerWrapperV32(Spatializer spatializer) {
            this.ColorUtils = spatializer;
            this.IsEnabledMessage = spatializer.getImmersiveAudioLevel() != 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static /* synthetic */ int ColorUtils(androidx.media3.common.TrackGroup r10, int r11, int r12, boolean r13) {
        /*
            r0 = 2147483647(0x7fffffff, float:NaN)
            if (r11 == r0) goto L6c
            if (r12 != r0) goto L9
            goto L6c
        L9:
            r1 = 0
            r2 = r1
        Lb:
            int r3 = r10.IsEnabledMessage
            if (r2 >= r3) goto L6c
            androidx.media3.common.Format[] r3 = r10.IsEnabledMessageCompanion
            r3 = r3[r2]
            int r4 = r3.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal
            if (r4 <= 0) goto L69
            int r4 = r3.INotificationSideChannel
            if (r4 <= 0) goto L69
            int r4 = r3.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal
            int r5 = r3.INotificationSideChannel
            if (r13 == 0) goto L30
            r6 = 1
            if (r4 <= r5) goto L26
            r7 = r6
            goto L27
        L26:
            r7 = r1
        L27:
            if (r11 > r12) goto L2a
            r6 = r1
        L2a:
            if (r7 != r6) goto L2d
            goto L30
        L2d:
            r6 = r11
            r7 = r12
            goto L32
        L30:
            r7 = r11
            r6 = r12
        L32:
            int r8 = r4 * r6
            int r9 = r5 * r7
            if (r8 < r9) goto L42
            android.graphics.Point r5 = new android.graphics.Point
            int r4 = androidx.media3.common.util.Util.FlutterError(r9, r4)
            r5.<init>(r7, r4)
            goto L4c
        L42:
            android.graphics.Point r4 = new android.graphics.Point
            int r5 = androidx.media3.common.util.Util.FlutterError(r8, r5)
            r4.<init>(r5, r6)
            r5 = r4
        L4c:
            int r4 = r3.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal
            int r6 = r3.INotificationSideChannel
            int r4 = r4 * r6
            int r6 = r3.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal
            int r7 = r5.x
            float r7 = (float) r7
            r8 = 1065017672(0x3f7ae148, float:0.98)
            float r7 = r7 * r8
            int r7 = (int) r7
            if (r6 < r7) goto L69
            int r3 = r3.INotificationSideChannel
            int r5 = r5.y
            float r5 = (float) r5
            float r5 = r5 * r8
            int r5 = (int) r5
            if (r3 < r5) goto L69
            if (r4 >= r0) goto L69
            r0 = r4
        L69:
            int r2 = r2 + 1
            goto Lb
        L6c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.trackselection.DefaultTrackSelector.ColorUtils(androidx.media3.common.TrackGroup, int, int, boolean):int");
    }

    static /* synthetic */ int IsEnabledMessage(int i, int i2) {
        if (i == 0 || i != i2) {
            return Integer.bitCount(i & i2);
        }
        return Integer.MAX_VALUE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static /* synthetic */ int ColorUtilsCompanion(java.lang.String r6) {
        /*
            r0 = 0
            if (r6 != 0) goto L4
            return r0
        L4:
            r6.hashCode()
            int r1 = r6.hashCode()
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            switch(r1) {
                case -1851077871: goto L3b;
                case -1662735862: goto L31;
                case -1662541442: goto L27;
                case 1331836730: goto L1d;
                case 1599127257: goto L13;
                default: goto L12;
            }
        L12:
            goto L45
        L13:
            java.lang.String r1 = "video/x-vnd.on2.vp9"
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L45
            r6 = r2
            goto L46
        L1d:
            java.lang.String r1 = "video/avc"
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L45
            r6 = r3
            goto L46
        L27:
            java.lang.String r1 = "video/hevc"
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L45
            r6 = r4
            goto L46
        L31:
            java.lang.String r1 = "video/av01"
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L45
            r6 = r5
            goto L46
        L3b:
            java.lang.String r1 = "video/dolby-vision"
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L45
            r6 = r0
            goto L46
        L45:
            r6 = -1
        L46:
            if (r6 == 0) goto L55
            if (r6 == r5) goto L54
            if (r6 == r4) goto L53
            if (r6 == r3) goto L52
            if (r6 == r2) goto L51
            return r0
        L51:
            return r4
        L52:
            return r5
        L53:
            return r3
        L54:
            return r2
        L55:
            r6 = 5
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.trackselection.DefaultTrackSelector.ColorUtilsCompanion(java.lang.String):int");
    }
}
