package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.View;
import androidx.constraintlayout.motion.utils.Easing;
import androidx.constraintlayout.motion.widget.Debug;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Constraints;
import androidx.constraintlayout.widget.R;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintSet {
    private static SparseIntArray ColorUtilsCompanion;
    private static final int[] IsEnabledMessageCompanion = {0, 4, 8};
    public boolean ColorUtils;
    private HashMap<String, ConstraintAttribute> WakelockPlusApiCompanion = new HashMap<>();
    public boolean FlutterError = true;
    public HashMap<Integer, Constraint> IsEnabledMessage = new HashMap<>();

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ColorUtilsCompanion = sparseIntArray;
        sparseIntArray.append(R.styleable.PlaybackStateCompat1, 25);
        ColorUtilsCompanion.append(R.styleable.PlaybackStateCompatCustomActionBuilder, 26);
        ColorUtilsCompanion.append(R.styleable.PlaybackStateCompatApi22Impl, 29);
        ColorUtilsCompanion.append(R.styleable.PlaybackStateCompatBuilder, 30);
        ColorUtilsCompanion.append(R.styleable.PlaybackStateCompatRepeatMode, 36);
        ColorUtilsCompanion.append(R.styleable.PlaybackStateCompatShuffleMode, 35);
        ColorUtilsCompanion.append(R.styleable.MediaSessionCompatMediaSessionImplBase1, 4);
        ColorUtilsCompanion.append(R.styleable.MediaSessionCompatOnActiveChangeListener, 3);
        ColorUtilsCompanion.append(R.styleable.MediaSessionCompatMediaSessionImplApi28, 1);
        ColorUtilsCompanion.append(R.styleable.IResultReceiver2StubProxy, 6);
        ColorUtilsCompanion.append(R.styleable.ResultReceiver, 7);
        ColorUtilsCompanion.append(R.styleable.MediaSessionCompatRegistrationCallbackHandler, 17);
        ColorUtilsCompanion.append(R.styleable.MediaSessionCompatQueueItemApi21Impl, 18);
        ColorUtilsCompanion.append(R.styleable.MediaSessionCompatToken1, 19);
        ColorUtilsCompanion.append(R.styleable.MediaControllerCompatTransportControlsApi21, 27);
        ColorUtilsCompanion.append(R.styleable.PlaybackStateCompatCustomAction1, 32);
        ColorUtilsCompanion.append(R.styleable.IResultReceiver, 33);
        ColorUtilsCompanion.append(R.styleable.MediaSessionCompatQueueItem1, 10);
        ColorUtilsCompanion.append(R.styleable.MediaSessionCompatRegistrationCallback, 9);
        ColorUtilsCompanion.append(R.styleable.ResultReceiver1, 13);
        ColorUtilsCompanion.append(R.styleable.ActivityViewModelLazyKt, 16);
        ColorUtilsCompanion.append(R.styleable.ResultReceiverMyResultReceiver, 14);
        ColorUtilsCompanion.append(R.styleable.IResultReceiver2_Parcel, 11);
        ColorUtilsCompanion.append(R.styleable.ActivityViewModelLazyKtviewModels1, 15);
        ColorUtilsCompanion.append(R.styleable.ResultReceiverMyRunnable, 12);
        ColorUtilsCompanion.append(R.styleable.IResultReceiverDefault, 40);
        ColorUtilsCompanion.append(R.styleable.PlaybackStateCompat, 39);
        ColorUtilsCompanion.append(R.styleable.ParcelableVolumeInfo1, 41);
        ColorUtilsCompanion.append(R.styleable.IResultReceiver_Parcel, 42);
        ColorUtilsCompanion.append(R.styleable.PlaybackStateCompatActions, 20);
        ColorUtilsCompanion.append(R.styleable.IResultReceiverStub, 37);
        ColorUtilsCompanion.append(R.styleable.MediaSessionCompatQueueItem, 5);
        ColorUtilsCompanion.append(R.styleable.PlaybackStateCompatApi21Impl, 82);
        ColorUtilsCompanion.append(R.styleable.PlaybackStateCompatState, 82);
        ColorUtilsCompanion.append(R.styleable.PlaybackStateCompatCustomAction, 82);
        ColorUtilsCompanion.append(R.styleable.MediaSessionCompatMediaSessionImplApi29, 82);
        ColorUtilsCompanion.append(R.styleable.MediaSessionCompatMediaSessionImplBase, 82);
        ColorUtilsCompanion.append(R.styleable.MediaControllerCompatMediaControllerImplApi21, 24);
        ColorUtilsCompanion.append(R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraBinderRequestResultReceiver, 28);
        ColorUtilsCompanion.append(R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraCallback, 31);
        ColorUtilsCompanion.append(R.styleable.MediaControllerCompatMediaControllerImpl, 8);
        ColorUtilsCompanion.append(R.styleable.MediaControllerCompatCallbackStubCompat, 34);
        ColorUtilsCompanion.append(R.styleable.IMediaSession_Parcel, 2);
        ColorUtilsCompanion.append(R.styleable.MediaControllerCompatMediaControllerImplBase, 23);
        ColorUtilsCompanion.append(R.styleable.MediaControllerCompatCallback, 21);
        ColorUtilsCompanion.append(R.styleable.MediaSessionCompatCallback, 22);
        ColorUtilsCompanion.append(R.styleable.MediaControllerCompat, 43);
        ColorUtilsCompanion.append(R.styleable.MediaControllerCompatCallbackMediaControllerCallbackApi21, 44);
        ColorUtilsCompanion.append(R.styleable.MediaControllerCompatMediaControllerImplApi29, 45);
        ColorUtilsCompanion.append(R.styleable.MediaControllerCompatPlaybackInfo, 46);
        ColorUtilsCompanion.append(R.styleable.MediaControllerCompatTransportControls, 60);
        ColorUtilsCompanion.append(R.styleable.MediaControllerCompatTransportControlsBase, 47);
        ColorUtilsCompanion.append(R.styleable.MediaControllerCompatTransportControlsApi29, 48);
        ColorUtilsCompanion.append(R.styleable.MediaControllerCompatTransportControlsApi23, 49);
        ColorUtilsCompanion.append(R.styleable.MediaSessionCompat, 50);
        ColorUtilsCompanion.append(R.styleable.MediaControllerCompatTransportControlsApi24, 51);
        ColorUtilsCompanion.append(R.styleable.MediaSessionCompatCallbackMediaSessionCallbackApi21, 52);
        ColorUtilsCompanion.append(R.styleable.MediaSessionCompat1, 53);
        ColorUtilsCompanion.append(R.styleable.IResultReceiver2, 54);
        ColorUtilsCompanion.append(R.styleable.MediaSessionCompatResultReceiverWrapper, 55);
        ColorUtilsCompanion.append(R.styleable.IResultReceiverStubProxy, 56);
        ColorUtilsCompanion.append(R.styleable.MediaSessionCompatToken, 57);
        ColorUtilsCompanion.append(R.styleable.IResultReceiver2Stub, 58);
        ColorUtilsCompanion.append(R.styleable.MediaSessionCompatResultReceiverWrapper1, 59);
        ColorUtilsCompanion.append(R.styleable.MediaSessionCompatMediaSessionImplBaseMediaSessionStub, 61);
        ColorUtilsCompanion.append(R.styleable.MediaSessionCompatMediaSessionImplBaseCommand, 62);
        ColorUtilsCompanion.append(R.styleable.MediaSessionCompatMediaSessionImplBaseMessageHandler, 63);
        ColorUtilsCompanion.append(R.styleable.MediaSessionCompatCallbackCallbackHandler, 64);
        ColorUtilsCompanion.append(R.styleable.ActivityViewModelLazyKtviewModels3, 65);
        ColorUtilsCompanion.append(R.styleable.MediaSessionCompatMediaSessionImplApi21, 66);
        ColorUtilsCompanion.append(R.styleable.ActivityViewModelLazyKtviewModels4, 67);
        ColorUtilsCompanion.append(R.styleable.ActivityViewModelLazyKtviewModels2, 79);
        ColorUtilsCompanion.append(R.styleable.MediaControllerCompatCallbackMessageHandler, 38);
        ColorUtilsCompanion.append(R.styleable.ActivityViewModelLazyKtviewModelsfactoryPromise1, 68);
        ColorUtilsCompanion.append(R.styleable.IResultReceiver2Default, 69);
        ColorUtilsCompanion.append(R.styleable.ParcelableVolumeInfo, 70);
        ColorUtilsCompanion.append(R.styleable.MediaSessionCompatMediaSessionImplApi19, 71);
        ColorUtilsCompanion.append(R.styleable.MediaSessionCompatMediaSessionImplApi181, 72);
        ColorUtilsCompanion.append(R.styleable.MediaSessionCompatMediaSessionImplApi191, 73);
        ColorUtilsCompanion.append(R.styleable.MediaSessionCompatMediaSessionImplApi18, 74);
        ColorUtilsCompanion.append(R.styleable.MediaSessionCompatMediaSessionImpl, 75);
        ColorUtilsCompanion.append(R.styleable.ActivityViewModelLazyKtviewModelsfactoryPromise2, 76);
        ColorUtilsCompanion.append(R.styleable.PlaybackStateCompatMediaKeyAction, 77);
        ColorUtilsCompanion.append(R.styleable.Api34Impl, 78);
        ColorUtilsCompanion.append(R.styleable.MediaSessionCompatMediaSessionImplApi21ExtraSession, 80);
        ColorUtilsCompanion.append(R.styleable.MediaSessionCompatMediaSessionImplApi22, 81);
    }

    public final void FlutterError(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.FlutterError && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.IsEnabledMessage.containsKey(Integer.valueOf(id))) {
                this.IsEnabledMessage.put(Integer.valueOf(id), new Constraint());
            }
            Constraint constraint = this.IsEnabledMessage.get(Integer.valueOf(id));
            if (!constraint.IsEnabledMessage.IEngagementSignalsCallbackStub) {
                constraint.FlutterError(id, layoutParams);
                if (childAt instanceof ConstraintHelper) {
                    constraint.IsEnabledMessage.ITrustedWebActivityCallbackStub = ((ConstraintHelper) childAt).ColorUtilsCompanion();
                    if (childAt instanceof Barrier) {
                        Barrier barrier = (Barrier) childAt;
                        constraint.IsEnabledMessage.ITrustedWebActivityCallbackDefault = barrier.FlutterError.IsEnabledMessage;
                        constraint.IsEnabledMessage.IPostMessageService_Parcel = barrier.IsEnabledMessage;
                        constraint.IsEnabledMessage.IPostMessageServiceStubProxy = barrier.FlutterError.FlutterError;
                    }
                }
                constraint.IsEnabledMessage.IEngagementSignalsCallbackStub = true;
            }
            if (!constraint.FlutterError.IsEnabledMessage) {
                constraint.FlutterError.IsEnabledMessageCompanion = childAt.getVisibility();
                constraint.FlutterError.ColorUtilsCompanion = childAt.getAlpha();
                constraint.FlutterError.IsEnabledMessage = true;
            }
            if (!constraint.WakelockPlusApi.ColorUtils) {
                constraint.WakelockPlusApi.ColorUtils = true;
                constraint.WakelockPlusApi.IsEnabledMessageCompanion = childAt.getRotation();
                constraint.WakelockPlusApi.IsEnabledMessage = childAt.getRotationX();
                constraint.WakelockPlusApi.ToggleMessageCompanion = childAt.getRotationY();
                constraint.WakelockPlusApi.Messages_gKt = childAt.getScaleX();
                constraint.WakelockPlusApi.ToggleMessage = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || pivotY != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    constraint.WakelockPlusApi.WakelockPlusApi = pivotX;
                    constraint.WakelockPlusApi.WakelockPlusApiCompanion = pivotY;
                }
                constraint.WakelockPlusApi.WakelockPlusApiCodec = childAt.getTranslationX();
                constraint.WakelockPlusApi.WakelockPlusApiCompanionExternalSyntheticLambda1 = childAt.getTranslationY();
                constraint.WakelockPlusApi.WakelockPlusApiCompanionExternalSyntheticLambda0 = childAt.getTranslationZ();
                if (constraint.WakelockPlusApi.FlutterError) {
                    constraint.WakelockPlusApi.ColorUtilsCompanion = childAt.getElevation();
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class Layout {
        private static SparseIntArray AudioAttributesImplBaseParcelizer;
        public int IPostMessageServiceStub;
        public String ITrustedWebActivityCallback;
        public int[] ITrustedWebActivityCallbackStub;
        public int ITrustedWebActivityCallback_Parcel;
        public String ITrustedWebActivityServiceDefault;
        public boolean ITrustedWebActivityService = false;
        public boolean IEngagementSignalsCallbackStub = false;
        public int ICustomTabsCallback_Parcel = -1;
        public int ICustomTabsService = -1;
        public float ICustomTabsCallbackStubProxy = -1.0f;
        public int IPostMessageService = -1;
        public int IPostMessageServiceDefault = -1;
        public int INotificationSideChannel = -1;
        public int ITrustedWebActivityServiceStubProxy = -1;
        public int INotificationSideChannel_Parcel = -1;
        public int INotificationSideChannelStub = -1;
        public int FlutterError = -1;
        public int ColorUtilsCompanion = -1;
        public int IsEnabledMessage = -1;
        public int RemoteActionCompatParcelizer = -1;
        public int read = -1;
        public int WakelockPlusApiCodec = -1;
        public int WakelockPlusApiCompanioncodec2 = -1;
        public float ICustomTabsServiceStub = 0.5f;
        public float AudioAttributesImplApi26Parcelizer = 0.5f;
        public String ToggleMessageCompanion = null;
        public int WakelockPlusApi = -1;
        public int ToggleMessage = 0;
        public float ColorUtils = 0.0f;
        public int WakelockPlusApiCompanionExternalSyntheticLambda0 = -1;
        public int ArtificialStackFrames = -1;
        public int ITrustedWebActivityServiceStub = -1;
        public int IEngagementSignalsCallbackStubProxy = -1;
        public int INotificationSideChannelDefault = -1;
        public int INotificationSideChannelStubProxy = -1;
        public int IsEnabledMessageCompanion = -1;
        public int WakelockPlusApiCompanionExternalSyntheticLambda1 = -1;
        public int ITrustedWebActivityService_Parcel = -1;
        public int _BOUNDARY = -1;
        public int ICustomTabsServiceDefault = -1;
        public int ICustomTabsCallback = -1;
        public int _CREATION = -1;
        public int CoroutineDebuggingKt = -1;
        public int ICustomTabsCallbackDefault = -1;
        public float write = -1.0f;
        public float IEngagementSignalsCallback_Parcel = -1.0f;
        public int IEngagementSignalsCallbackDefault = 0;
        public int IconCompatParcelizer = 0;
        public int AudioAttributesImplApi21Parcelizer = 0;
        public int ICustomTabsCallbackStub = 0;
        public int AudioAttributesCompatParcelizer = -1;
        public int ICustomTabsServiceStubProxy = -1;
        public int MediaBrowserCompatConnectionCallback = -1;
        public int IEngagementSignalsCallback = -1;
        public float MediaBrowserCompatApi21Impl = 1.0f;
        public float ICustomTabsService_Parcel = 1.0f;
        public int IPostMessageService_Parcel = -1;
        public int IPostMessageServiceStubProxy = 0;
        public int ITrustedWebActivityCallbackStubProxy = -1;
        public boolean Messages_gKt = false;
        public boolean WakelockPlusApiCompanion = false;
        public boolean ITrustedWebActivityCallbackDefault = true;

        public final void ColorUtils(Layout layout) {
            this.ITrustedWebActivityService = layout.ITrustedWebActivityService;
            this.ITrustedWebActivityCallback_Parcel = layout.ITrustedWebActivityCallback_Parcel;
            this.IEngagementSignalsCallbackStub = layout.IEngagementSignalsCallbackStub;
            this.IPostMessageServiceStub = layout.IPostMessageServiceStub;
            this.ICustomTabsCallback_Parcel = layout.ICustomTabsCallback_Parcel;
            this.ICustomTabsService = layout.ICustomTabsService;
            this.ICustomTabsCallbackStubProxy = layout.ICustomTabsCallbackStubProxy;
            this.IPostMessageService = layout.IPostMessageService;
            this.IPostMessageServiceDefault = layout.IPostMessageServiceDefault;
            this.INotificationSideChannel = layout.INotificationSideChannel;
            this.ITrustedWebActivityServiceStubProxy = layout.ITrustedWebActivityServiceStubProxy;
            this.INotificationSideChannel_Parcel = layout.INotificationSideChannel_Parcel;
            this.INotificationSideChannelStub = layout.INotificationSideChannelStub;
            this.FlutterError = layout.FlutterError;
            this.ColorUtilsCompanion = layout.ColorUtilsCompanion;
            this.IsEnabledMessage = layout.IsEnabledMessage;
            this.RemoteActionCompatParcelizer = layout.RemoteActionCompatParcelizer;
            this.read = layout.read;
            this.WakelockPlusApiCodec = layout.WakelockPlusApiCodec;
            this.WakelockPlusApiCompanioncodec2 = layout.WakelockPlusApiCompanioncodec2;
            this.ICustomTabsServiceStub = layout.ICustomTabsServiceStub;
            this.AudioAttributesImplApi26Parcelizer = layout.AudioAttributesImplApi26Parcelizer;
            this.ToggleMessageCompanion = layout.ToggleMessageCompanion;
            this.WakelockPlusApi = layout.WakelockPlusApi;
            this.ToggleMessage = layout.ToggleMessage;
            this.ColorUtils = layout.ColorUtils;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = layout.WakelockPlusApiCompanionExternalSyntheticLambda0;
            this.ArtificialStackFrames = layout.ArtificialStackFrames;
            this.ITrustedWebActivityServiceStub = layout.ITrustedWebActivityServiceStub;
            this.IEngagementSignalsCallbackStubProxy = layout.IEngagementSignalsCallbackStubProxy;
            this.INotificationSideChannelDefault = layout.INotificationSideChannelDefault;
            this.INotificationSideChannelStubProxy = layout.INotificationSideChannelStubProxy;
            this.IsEnabledMessageCompanion = layout.IsEnabledMessageCompanion;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = layout.WakelockPlusApiCompanionExternalSyntheticLambda1;
            this.ITrustedWebActivityService_Parcel = layout.ITrustedWebActivityService_Parcel;
            this._BOUNDARY = layout._BOUNDARY;
            this.ICustomTabsServiceDefault = layout.ICustomTabsServiceDefault;
            this.ICustomTabsCallback = layout.ICustomTabsCallback;
            this._CREATION = layout._CREATION;
            this.CoroutineDebuggingKt = layout.CoroutineDebuggingKt;
            this.ICustomTabsCallbackDefault = layout.ICustomTabsCallbackDefault;
            this.write = layout.write;
            this.IEngagementSignalsCallback_Parcel = layout.IEngagementSignalsCallback_Parcel;
            this.IEngagementSignalsCallbackDefault = layout.IEngagementSignalsCallbackDefault;
            this.IconCompatParcelizer = layout.IconCompatParcelizer;
            this.AudioAttributesImplApi21Parcelizer = layout.AudioAttributesImplApi21Parcelizer;
            this.ICustomTabsCallbackStub = layout.ICustomTabsCallbackStub;
            this.AudioAttributesCompatParcelizer = layout.AudioAttributesCompatParcelizer;
            this.ICustomTabsServiceStubProxy = layout.ICustomTabsServiceStubProxy;
            this.MediaBrowserCompatConnectionCallback = layout.MediaBrowserCompatConnectionCallback;
            this.IEngagementSignalsCallback = layout.IEngagementSignalsCallback;
            this.MediaBrowserCompatApi21Impl = layout.MediaBrowserCompatApi21Impl;
            this.ICustomTabsService_Parcel = layout.ICustomTabsService_Parcel;
            this.IPostMessageService_Parcel = layout.IPostMessageService_Parcel;
            this.IPostMessageServiceStubProxy = layout.IPostMessageServiceStubProxy;
            this.ITrustedWebActivityCallbackStubProxy = layout.ITrustedWebActivityCallbackStubProxy;
            this.ITrustedWebActivityCallback = layout.ITrustedWebActivityCallback;
            int[] iArr = layout.ITrustedWebActivityCallbackStub;
            if (iArr != null) {
                this.ITrustedWebActivityCallbackStub = Arrays.copyOf(iArr, iArr.length);
            } else {
                this.ITrustedWebActivityCallbackStub = null;
            }
            this.ITrustedWebActivityServiceDefault = layout.ITrustedWebActivityServiceDefault;
            this.Messages_gKt = layout.Messages_gKt;
            this.WakelockPlusApiCompanion = layout.WakelockPlusApiCompanion;
            this.ITrustedWebActivityCallbackDefault = layout.ITrustedWebActivityCallbackDefault;
        }

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            AudioAttributesImplBaseParcelizer = sparseIntArray;
            sparseIntArray.append(R.styleable.OnBackPressedDispatcher, 24);
            AudioAttributesImplBaseParcelizer.append(R.styleable.setEnabledChangedCallbackactivity_release, 25);
            AudioAttributesImplBaseParcelizer.append(R.styleable.OnBackPressedDispatcher4, 28);
            AudioAttributesImplBaseParcelizer.append(R.styleable.OnBackPressedDispatcherApi33Impl, 29);
            AudioAttributesImplBaseParcelizer.append(R.styleable.OnBackPressedDispatcherOnBackPressedCancellable, 35);
            AudioAttributesImplBaseParcelizer.append(R.styleable.OnBackPressedDispatcheraddCancellableCallback1, 34);
            AudioAttributesImplBaseParcelizer.append(R.styleable.ImmLeaksCleanerValidCleaner, 4);
            AudioAttributesImplBaseParcelizer.append(R.styleable.ImmLeaksCleanerCompanion, 3);
            AudioAttributesImplBaseParcelizer.append(R.styleable.ImmLeaksCleanerFailedInitialization, 1);
            AudioAttributesImplBaseParcelizer.append(R.styleable.PipHintTrackerKttrackPipAnimationHintView2, 6);
            AudioAttributesImplBaseParcelizer.append(R.styleable.PipHintTrackerKt, 7);
            AudioAttributesImplBaseParcelizer.append(R.styleable.removeCancellable, 17);
            AudioAttributesImplBaseParcelizer.append(R.styleable.setEnabled, 18);
            AudioAttributesImplBaseParcelizer.append(R.styleable.isEnabled, 19);
            AudioAttributesImplBaseParcelizer.append(R.styleable.FullyDrawnReporter, 26);
            AudioAttributesImplBaseParcelizer.append(R.styleable.OnBackPressedDispatcher5, 31);
            AudioAttributesImplBaseParcelizer.append(R.styleable.OnBackPressedDispatcherApi33ImplExternalSyntheticLambda0, 32);
            AudioAttributesImplBaseParcelizer.append(R.styleable.getEnabledChangedCallbackactivity_release, 10);
            AudioAttributesImplBaseParcelizer.append(R.styleable.handleOnBackCancelled, 9);
            AudioAttributesImplBaseParcelizer.append(R.styleable.PipHintTrackerKttrackPipAnimationHintViewflow1, 13);
            AudioAttributesImplBaseParcelizer.append(R.styleable.PipHintTrackerKttrackPipAnimationHintViewflow1attachStateChangeListener1, 16);
            AudioAttributesImplBaseParcelizer.append(R.styleable.PipHintTrackerKttrackPipAnimationHintViewflow11, 14);
            AudioAttributesImplBaseParcelizer.append(R.styleable.OnBackPressedDispatcherOwner, 11);
            AudioAttributesImplBaseParcelizer.append(R.styleable.PipHintTrackerKttrackPipAnimationHintViewflow1ExternalSyntheticLambda1, 15);
            AudioAttributesImplBaseParcelizer.append(R.styleable.PipHintTrackerKttrackPipAnimationHintViewflow1ExternalSyntheticLambda0, 12);
            AudioAttributesImplBaseParcelizer.append(R.styleable.OnBackPressedDispatcherKtaddCallbackcallback1, 38);
            AudioAttributesImplBaseParcelizer.append(R.styleable.OnBackPressedDispatcher1, 37);
            AudioAttributesImplBaseParcelizer.append(R.styleable.OnBackPressedDispatcher3, 39);
            AudioAttributesImplBaseParcelizer.append(R.styleable.OnBackPressedDispatcheraddCallback1, 40);
            AudioAttributesImplBaseParcelizer.append(R.styleable.remove, 20);
            AudioAttributesImplBaseParcelizer.append(R.styleable.OnBackPressedDispatcherApi34ImplcreateOnBackAnimationCallback1, 36);
            AudioAttributesImplBaseParcelizer.append(R.styleable.handleOnBackPressed, 5);
            AudioAttributesImplBaseParcelizer.append(R.styleable.OnBackPressedDispatcher2, 76);
            AudioAttributesImplBaseParcelizer.append(R.styleable.OnBackPressedDispatcherLifecycleOnBackPressedCancellable, 76);
            AudioAttributesImplBaseParcelizer.append(R.styleable.OnBackPressedDispatcherApi34Impl, 76);
            AudioAttributesImplBaseParcelizer.append(R.styleable.OnBackPressedCallback, 76);
            AudioAttributesImplBaseParcelizer.append(R.styleable.ImmLeaksCleaner, 76);
            AudioAttributesImplBaseParcelizer.append(R.styleable.EdgeToEdgeApi26, 23);
            AudioAttributesImplBaseParcelizer.append(R.styleable.EdgeToEdgeApi23, 27);
            AudioAttributesImplBaseParcelizer.append(R.styleable.FullyDrawnReporterExternalSyntheticLambda0, 30);
            AudioAttributesImplBaseParcelizer.append(R.styleable.EdgeToEdgeApi29, 8);
            AudioAttributesImplBaseParcelizer.append(R.styleable.EdgeToEdgeApi30, 33);
            AudioAttributesImplBaseParcelizer.append(R.styleable.EdgeToEdgeApi28, 2);
            AudioAttributesImplBaseParcelizer.append(R.styleable.EdgeToEdgeImpl, 22);
            AudioAttributesImplBaseParcelizer.append(R.styleable.EdgeToEdgeApi21, 21);
            AudioAttributesImplBaseParcelizer.append(R.styleable.ImmLeaksCleanerCompanioncleaner2, 61);
            AudioAttributesImplBaseParcelizer.append(R.styleable.handleOnBackProgressed, 62);
            AudioAttributesImplBaseParcelizer.append(R.styleable.addCancellable, 63);
            AudioAttributesImplBaseParcelizer.append(R.styleable.OnBackPressedDispatcherKt, 69);
            AudioAttributesImplBaseParcelizer.append(R.styleable.handleOnBackStarted, 70);
            AudioAttributesImplBaseParcelizer.append(R.styleable.FullyDrawnReporterKt, 71);
            AudioAttributesImplBaseParcelizer.append(R.styleable.FullyDrawnReporterOwner, 72);
            AudioAttributesImplBaseParcelizer.append(R.styleable.ImmLeaksCleanerCleaner, 73);
            AudioAttributesImplBaseParcelizer.append(R.styleable.FullyDrawnReporterKtreportWhenComplete1, 74);
            AudioAttributesImplBaseParcelizer.append(R.styleable.EdgeToEdgeBase, 75);
        }

        final void ColorUtilsCompanion(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.onStop);
            this.IEngagementSignalsCallbackStub = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                int i2 = AudioAttributesImplBaseParcelizer.get(index);
                if (i2 == 80) {
                    this.Messages_gKt = typedArrayObtainStyledAttributes.getBoolean(index, this.Messages_gKt);
                } else if (i2 != 81) {
                    switch (i2) {
                        case 1:
                            this.IsEnabledMessage = ConstraintSet.ColorUtilsCompanion(typedArrayObtainStyledAttributes, index, this.IsEnabledMessage);
                            break;
                        case 2:
                            this.IsEnabledMessageCompanion = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.IsEnabledMessageCompanion);
                            break;
                        case 3:
                            this.ColorUtilsCompanion = ConstraintSet.ColorUtilsCompanion(typedArrayObtainStyledAttributes, index, this.ColorUtilsCompanion);
                            break;
                        case 4:
                            this.FlutterError = ConstraintSet.ColorUtilsCompanion(typedArrayObtainStyledAttributes, index, this.FlutterError);
                            break;
                        case 5:
                            this.ToggleMessageCompanion = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 6:
                            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.WakelockPlusApiCompanionExternalSyntheticLambda0);
                            break;
                        case 7:
                            this.ArtificialStackFrames = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.ArtificialStackFrames);
                            break;
                        case 8:
                            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.WakelockPlusApiCompanionExternalSyntheticLambda1);
                            break;
                        case 9:
                            this.WakelockPlusApiCompanioncodec2 = ConstraintSet.ColorUtilsCompanion(typedArrayObtainStyledAttributes, index, this.WakelockPlusApiCompanioncodec2);
                            break;
                        case 10:
                            this.WakelockPlusApiCodec = ConstraintSet.ColorUtilsCompanion(typedArrayObtainStyledAttributes, index, this.WakelockPlusApiCodec);
                            break;
                        case 11:
                            this._CREATION = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this._CREATION);
                            break;
                        case 12:
                            this.CoroutineDebuggingKt = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.CoroutineDebuggingKt);
                            break;
                        case 13:
                            this._BOUNDARY = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this._BOUNDARY);
                            break;
                        case 14:
                            this.ICustomTabsCallback = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.ICustomTabsCallback);
                            break;
                        case 15:
                            this.ICustomTabsCallbackDefault = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.ICustomTabsCallbackDefault);
                            break;
                        case 16:
                            this.ICustomTabsServiceDefault = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.ICustomTabsServiceDefault);
                            break;
                        case 17:
                            this.ICustomTabsCallback_Parcel = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.ICustomTabsCallback_Parcel);
                            break;
                        case 18:
                            this.ICustomTabsService = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.ICustomTabsService);
                            break;
                        case 19:
                            this.ICustomTabsCallbackStubProxy = typedArrayObtainStyledAttributes.getFloat(index, this.ICustomTabsCallbackStubProxy);
                            break;
                        case 20:
                            this.ICustomTabsServiceStub = typedArrayObtainStyledAttributes.getFloat(index, this.ICustomTabsServiceStub);
                            break;
                        case 21:
                            this.IPostMessageServiceStub = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.IPostMessageServiceStub);
                            break;
                        case 22:
                            this.ITrustedWebActivityCallback_Parcel = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.ITrustedWebActivityCallback_Parcel);
                            break;
                        case 23:
                            this.IEngagementSignalsCallbackStubProxy = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.IEngagementSignalsCallbackStubProxy);
                            break;
                        case 24:
                            this.IPostMessageService = ConstraintSet.ColorUtilsCompanion(typedArrayObtainStyledAttributes, index, this.IPostMessageService);
                            break;
                        case 25:
                            this.IPostMessageServiceDefault = ConstraintSet.ColorUtilsCompanion(typedArrayObtainStyledAttributes, index, this.IPostMessageServiceDefault);
                            break;
                        case 26:
                            this.ITrustedWebActivityServiceStub = typedArrayObtainStyledAttributes.getInt(index, this.ITrustedWebActivityServiceStub);
                            break;
                        case 27:
                            this.INotificationSideChannelDefault = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.INotificationSideChannelDefault);
                            break;
                        case 28:
                            this.INotificationSideChannel = ConstraintSet.ColorUtilsCompanion(typedArrayObtainStyledAttributes, index, this.INotificationSideChannel);
                            break;
                        case 29:
                            this.ITrustedWebActivityServiceStubProxy = ConstraintSet.ColorUtilsCompanion(typedArrayObtainStyledAttributes, index, this.ITrustedWebActivityServiceStubProxy);
                            break;
                        case 30:
                            this.ITrustedWebActivityService_Parcel = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.ITrustedWebActivityService_Parcel);
                            break;
                        case 31:
                            this.RemoteActionCompatParcelizer = ConstraintSet.ColorUtilsCompanion(typedArrayObtainStyledAttributes, index, this.RemoteActionCompatParcelizer);
                            break;
                        case 32:
                            this.read = ConstraintSet.ColorUtilsCompanion(typedArrayObtainStyledAttributes, index, this.read);
                            break;
                        case 33:
                            this.INotificationSideChannelStubProxy = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.INotificationSideChannelStubProxy);
                            break;
                        case 34:
                            this.INotificationSideChannelStub = ConstraintSet.ColorUtilsCompanion(typedArrayObtainStyledAttributes, index, this.INotificationSideChannelStub);
                            break;
                        case 35:
                            this.INotificationSideChannel_Parcel = ConstraintSet.ColorUtilsCompanion(typedArrayObtainStyledAttributes, index, this.INotificationSideChannel_Parcel);
                            break;
                        case 36:
                            this.AudioAttributesImplApi26Parcelizer = typedArrayObtainStyledAttributes.getFloat(index, this.AudioAttributesImplApi26Parcelizer);
                            break;
                        case 37:
                            this.IEngagementSignalsCallback_Parcel = typedArrayObtainStyledAttributes.getFloat(index, this.IEngagementSignalsCallback_Parcel);
                            break;
                        case 38:
                            this.write = typedArrayObtainStyledAttributes.getFloat(index, this.write);
                            break;
                        case 39:
                            this.IEngagementSignalsCallbackDefault = typedArrayObtainStyledAttributes.getInt(index, this.IEngagementSignalsCallbackDefault);
                            break;
                        case 40:
                            this.IconCompatParcelizer = typedArrayObtainStyledAttributes.getInt(index, this.IconCompatParcelizer);
                            break;
                        default:
                            switch (i2) {
                                case 54:
                                    this.AudioAttributesImplApi21Parcelizer = typedArrayObtainStyledAttributes.getInt(index, this.AudioAttributesImplApi21Parcelizer);
                                    break;
                                case 55:
                                    this.ICustomTabsCallbackStub = typedArrayObtainStyledAttributes.getInt(index, this.ICustomTabsCallbackStub);
                                    break;
                                case 56:
                                    this.AudioAttributesCompatParcelizer = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.AudioAttributesCompatParcelizer);
                                    break;
                                case 57:
                                    this.ICustomTabsServiceStubProxy = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.ICustomTabsServiceStubProxy);
                                    break;
                                case 58:
                                    this.MediaBrowserCompatConnectionCallback = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.MediaBrowserCompatConnectionCallback);
                                    break;
                                case 59:
                                    this.IEngagementSignalsCallback = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.IEngagementSignalsCallback);
                                    break;
                                default:
                                    switch (i2) {
                                        case 61:
                                            this.WakelockPlusApi = ConstraintSet.ColorUtilsCompanion(typedArrayObtainStyledAttributes, index, this.WakelockPlusApi);
                                            break;
                                        case 62:
                                            this.ToggleMessage = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.ToggleMessage);
                                            break;
                                        case 63:
                                            this.ColorUtils = typedArrayObtainStyledAttributes.getFloat(index, this.ColorUtils);
                                            break;
                                        default:
                                            switch (i2) {
                                                case 69:
                                                    this.MediaBrowserCompatApi21Impl = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                                    break;
                                                case 70:
                                                    this.ICustomTabsService_Parcel = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                                    break;
                                                case 71:
                                                    break;
                                                case 72:
                                                    this.IPostMessageService_Parcel = typedArrayObtainStyledAttributes.getInt(index, this.IPostMessageService_Parcel);
                                                    break;
                                                case 73:
                                                    this.IPostMessageServiceStubProxy = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.IPostMessageServiceStubProxy);
                                                    break;
                                                case 74:
                                                    this.ITrustedWebActivityServiceDefault = typedArrayObtainStyledAttributes.getString(index);
                                                    break;
                                                case 75:
                                                    this.ITrustedWebActivityCallbackDefault = typedArrayObtainStyledAttributes.getBoolean(index, this.ITrustedWebActivityCallbackDefault);
                                                    break;
                                                case 76:
                                                    AudioAttributesImplBaseParcelizer.get(index);
                                                    break;
                                                case 77:
                                                    this.ITrustedWebActivityCallback = typedArrayObtainStyledAttributes.getString(index);
                                                    break;
                                                default:
                                                    AudioAttributesImplBaseParcelizer.get(index);
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                } else {
                    this.WakelockPlusApiCompanion = typedArrayObtainStyledAttributes.getBoolean(index, this.WakelockPlusApiCompanion);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class Transform {
        private static SparseIntArray WakelockPlusApiCompanioncodec2;
        public boolean ColorUtils = false;
        public float IsEnabledMessageCompanion = 0.0f;
        public float IsEnabledMessage = 0.0f;
        public float ToggleMessageCompanion = 0.0f;
        public float Messages_gKt = 1.0f;
        public float ToggleMessage = 1.0f;
        public float WakelockPlusApi = Float.NaN;
        public float WakelockPlusApiCompanion = Float.NaN;
        public float WakelockPlusApiCodec = 0.0f;
        public float WakelockPlusApiCompanionExternalSyntheticLambda1 = 0.0f;
        public float WakelockPlusApiCompanionExternalSyntheticLambda0 = 0.0f;
        public boolean FlutterError = false;
        public float ColorUtilsCompanion = 0.0f;

        public final void IsEnabledMessageCompanion(Transform transform) {
            this.ColorUtils = transform.ColorUtils;
            this.IsEnabledMessageCompanion = transform.IsEnabledMessageCompanion;
            this.IsEnabledMessage = transform.IsEnabledMessage;
            this.ToggleMessageCompanion = transform.ToggleMessageCompanion;
            this.Messages_gKt = transform.Messages_gKt;
            this.ToggleMessage = transform.ToggleMessage;
            this.WakelockPlusApi = transform.WakelockPlusApi;
            this.WakelockPlusApiCompanion = transform.WakelockPlusApiCompanion;
            this.WakelockPlusApiCodec = transform.WakelockPlusApiCodec;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = transform.WakelockPlusApiCompanionExternalSyntheticLambda1;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = transform.WakelockPlusApiCompanionExternalSyntheticLambda0;
            this.FlutterError = transform.FlutterError;
            this.ColorUtilsCompanion = transform.ColorUtilsCompanion;
        }

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            WakelockPlusApiCompanioncodec2 = sparseIntArray;
            sparseIntArray.append(R.styleable.ActivityResultCallerLauncherresultContract2, 1);
            WakelockPlusApiCompanioncodec2.append(R.styleable.ActivityResultKt, 2);
            WakelockPlusApiCompanioncodec2.append(R.styleable.ActivityResultLauncherKt, 3);
            WakelockPlusApiCompanioncodec2.append(R.styleable.ActivityResultCallerLauncherresultContract21, 4);
            WakelockPlusApiCompanioncodec2.append(R.styleable.ActivityResultLauncher, 5);
            WakelockPlusApiCompanioncodec2.append(R.styleable.ActivityResultRegistryExternalSyntheticLambda0, 6);
            WakelockPlusApiCompanioncodec2.append(R.styleable.ActivityResultRegistryCompanion, 7);
            WakelockPlusApiCompanioncodec2.append(R.styleable.ActivityResultRegistryLifecycleContainer, 8);
            WakelockPlusApiCompanioncodec2.append(R.styleable.ActivityResultRegistry, 9);
            WakelockPlusApiCompanioncodec2.append(R.styleable.ActivityResultRegistryCallbackAndContract, 10);
            WakelockPlusApiCompanioncodec2.append(R.styleable.ActivityResultCallerKtExternalSyntheticLambda1, 11);
        }

        final void FlutterError(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ActivityResultCallerKt);
            this.ColorUtils = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                switch (WakelockPlusApiCompanioncodec2.get(index)) {
                    case 1:
                        this.IsEnabledMessageCompanion = typedArrayObtainStyledAttributes.getFloat(index, this.IsEnabledMessageCompanion);
                        break;
                    case 2:
                        this.IsEnabledMessage = typedArrayObtainStyledAttributes.getFloat(index, this.IsEnabledMessage);
                        break;
                    case 3:
                        this.ToggleMessageCompanion = typedArrayObtainStyledAttributes.getFloat(index, this.ToggleMessageCompanion);
                        break;
                    case 4:
                        this.Messages_gKt = typedArrayObtainStyledAttributes.getFloat(index, this.Messages_gKt);
                        break;
                    case 5:
                        this.ToggleMessage = typedArrayObtainStyledAttributes.getFloat(index, this.ToggleMessage);
                        break;
                    case 6:
                        this.WakelockPlusApi = typedArrayObtainStyledAttributes.getDimension(index, this.WakelockPlusApi);
                        break;
                    case 7:
                        this.WakelockPlusApiCompanion = typedArrayObtainStyledAttributes.getDimension(index, this.WakelockPlusApiCompanion);
                        break;
                    case 8:
                        this.WakelockPlusApiCodec = typedArrayObtainStyledAttributes.getDimension(index, this.WakelockPlusApiCodec);
                        break;
                    case 9:
                        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = typedArrayObtainStyledAttributes.getDimension(index, this.WakelockPlusApiCompanionExternalSyntheticLambda1);
                        break;
                    case 10:
                        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = typedArrayObtainStyledAttributes.getDimension(index, this.WakelockPlusApiCompanionExternalSyntheticLambda0);
                        break;
                    case 11:
                        this.FlutterError = true;
                        this.ColorUtilsCompanion = typedArrayObtainStyledAttributes.getDimension(index, this.ColorUtilsCompanion);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class PropertySet {
        public boolean IsEnabledMessage = false;
        public int IsEnabledMessageCompanion = 0;
        public int ColorUtils = 0;
        public float ColorUtilsCompanion = 1.0f;
        public float FlutterError = Float.NaN;

        public final void IsEnabledMessage(PropertySet propertySet) {
            this.IsEnabledMessage = propertySet.IsEnabledMessage;
            this.IsEnabledMessageCompanion = propertySet.IsEnabledMessageCompanion;
            this.ColorUtilsCompanion = propertySet.ColorUtilsCompanion;
            this.FlutterError = propertySet.FlutterError;
            this.ColorUtils = propertySet.ColorUtils;
        }

        final void ColorUtils(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ReportDrawnKtReportDrawnWhen11invokeinlinedonDispose2);
            this.IsEnabledMessage = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.ReportDrawnKtReportDrawnWhen2) {
                    this.ColorUtilsCompanion = typedArrayObtainStyledAttributes.getFloat(index, this.ColorUtilsCompanion);
                } else if (index == R.styleable.ContextAwareHelper) {
                    this.IsEnabledMessageCompanion = typedArrayObtainStyledAttributes.getInt(index, this.IsEnabledMessageCompanion);
                    this.IsEnabledMessageCompanion = ConstraintSet.IsEnabledMessageCompanion[this.IsEnabledMessageCompanion];
                } else if (index == R.styleable.ReportDrawnKtReportDrawnWhenfullyDrawnReporter1) {
                    this.ColorUtils = typedArrayObtainStyledAttributes.getInt(index, this.ColorUtils);
                } else if (index == R.styleable.ContextAware) {
                    this.FlutterError = typedArrayObtainStyledAttributes.getFloat(index, this.FlutterError);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class Motion {
        private static SparseIntArray WakelockPlusApi;
        public boolean ColorUtilsCompanion = false;
        public int IsEnabledMessageCompanion = -1;
        public String ToggleMessageCompanion = null;
        public int FlutterError = -1;
        public int IsEnabledMessage = 0;
        public float ColorUtils = Float.NaN;
        public float Messages_gKt = Float.NaN;

        public final void IsEnabledMessageCompanion(Motion motion) {
            this.ColorUtilsCompanion = motion.ColorUtilsCompanion;
            this.IsEnabledMessageCompanion = motion.IsEnabledMessageCompanion;
            this.ToggleMessageCompanion = motion.ToggleMessageCompanion;
            this.FlutterError = motion.FlutterError;
            this.IsEnabledMessage = motion.IsEnabledMessage;
            this.Messages_gKt = motion.Messages_gKt;
            this.ColorUtils = motion.ColorUtils;
        }

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            WakelockPlusApi = sparseIntArray;
            sparseIntArray.append(R.styleable.LocalFullyDrawnReporterOwnerLocalFullyDrawnReporterOwner1, 1);
            WakelockPlusApi.append(R.styleable.PredictiveBackHandlerCallback, 2);
            WakelockPlusApi.append(R.styleable.OnBackInstancejob11, 3);
            WakelockPlusApi.append(R.styleable.OnBackInstance, 4);
            WakelockPlusApi.append(R.styleable.LocalOnBackPressedDispatcherOwnerLocalOnBackPressedDispatcherOwner1, 5);
            WakelockPlusApi.append(R.styleable.LocalOnBackPressedDispatcherOwner, 6);
        }

        final void IsEnabledMessage(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ViewTreeOnBackPressedDispatcherOwnerfindViewTreeOnBackPressedDispatcherOwner1);
            this.ColorUtilsCompanion = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                switch (WakelockPlusApi.get(index)) {
                    case 1:
                        this.Messages_gKt = typedArrayObtainStyledAttributes.getFloat(index, this.Messages_gKt);
                        break;
                    case 2:
                        this.FlutterError = typedArrayObtainStyledAttributes.getInt(index, this.FlutterError);
                        break;
                    case 3:
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            this.ToggleMessageCompanion = typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            this.ToggleMessageCompanion = Easing.FlutterError[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                        }
                        break;
                    case 4:
                        this.IsEnabledMessage = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.IsEnabledMessageCompanion = ConstraintSet.ColorUtilsCompanion(typedArrayObtainStyledAttributes, index, this.IsEnabledMessageCompanion);
                        break;
                    case 6:
                        this.ColorUtils = typedArrayObtainStyledAttributes.getFloat(index, this.ColorUtils);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static class Constraint {
        int ColorUtilsCompanion;
        public final PropertySet FlutterError = new PropertySet();
        public final Motion ColorUtils = new Motion();
        public final Layout IsEnabledMessage = new Layout();
        public final Transform WakelockPlusApi = new Transform();
        public HashMap<String, ConstraintAttribute> IsEnabledMessageCompanion = new HashMap<>();

        /* JADX INFO: Access modifiers changed from: private */
        public void ColorUtilsCompanion(int i, Constraints.LayoutParams layoutParams) {
            FlutterError(i, layoutParams);
            this.FlutterError.ColorUtilsCompanion = layoutParams.MediaBrowserCompatItemCallback;
            this.WakelockPlusApi.IsEnabledMessageCompanion = layoutParams.MediaBrowserCompatMediaBrowserImplApi21;
            this.WakelockPlusApi.IsEnabledMessage = layoutParams.MediaBrowserCompatItemReceiver;
            this.WakelockPlusApi.ToggleMessageCompanion = layoutParams.MediaBrowserCompatMediaBrowserImplApi211;
            this.WakelockPlusApi.Messages_gKt = layoutParams.MediaBrowserCompatMediaBrowserImpl;
            this.WakelockPlusApi.ToggleMessage = layoutParams.MediaBrowserCompatItemCallbackItemCallbackApi23;
            this.WakelockPlusApi.WakelockPlusApi = layoutParams.MediaBrowserCompatMediaBrowserImplApi213;
            this.WakelockPlusApi.WakelockPlusApiCompanion = layoutParams.MediaBrowserCompatMediaBrowserImplApi214;
            this.WakelockPlusApi.WakelockPlusApiCodec = layoutParams.MediaBrowserCompatMediaBrowserImplApi212;
            this.WakelockPlusApi.WakelockPlusApiCompanionExternalSyntheticLambda1 = layoutParams.MediaBrowserCompatMediaBrowserImplApi216;
            this.WakelockPlusApi.WakelockPlusApiCompanionExternalSyntheticLambda0 = layoutParams.MediaBrowserCompatMediaBrowserImplApi215;
            this.WakelockPlusApi.ColorUtilsCompanion = layoutParams.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21;
            this.WakelockPlusApi.FlutterError = layoutParams.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void FlutterError(int i, ConstraintLayout.LayoutParams layoutParams) {
            this.ColorUtilsCompanion = i;
            this.IsEnabledMessage.IPostMessageService = layoutParams.IEngagementSignalsCallbackStub;
            this.IsEnabledMessage.IPostMessageServiceDefault = layoutParams.IPostMessageServiceStub;
            this.IsEnabledMessage.INotificationSideChannel = layoutParams.IconCompatParcelizer;
            this.IsEnabledMessage.ITrustedWebActivityServiceStubProxy = layoutParams.AudioAttributesImplApi26Parcelizer;
            this.IsEnabledMessage.INotificationSideChannel_Parcel = layoutParams.MediaBrowserCompatApi21Impl;
            this.IsEnabledMessage.INotificationSideChannelStub = layoutParams.MediaBrowserCompatConnectionCallback;
            this.IsEnabledMessage.FlutterError = layoutParams.FlutterError;
            this.IsEnabledMessage.ColorUtilsCompanion = layoutParams.ColorUtilsCompanion;
            this.IsEnabledMessage.IsEnabledMessage = layoutParams.IsEnabledMessageCompanion;
            this.IsEnabledMessage.RemoteActionCompatParcelizer = layoutParams.AudioAttributesCompatParcelizer;
            this.IsEnabledMessage.read = layoutParams.write;
            this.IsEnabledMessage.WakelockPlusApiCodec = layoutParams._CREATION;
            this.IsEnabledMessage.WakelockPlusApiCompanioncodec2 = layoutParams.WakelockPlusApiCodec;
            this.IsEnabledMessage.ICustomTabsServiceStub = layoutParams.ICustomTabsServiceStub;
            this.IsEnabledMessage.AudioAttributesImplApi26Parcelizer = layoutParams.MediaBrowserCompat;
            this.IsEnabledMessage.ToggleMessageCompanion = layoutParams.ToggleMessage;
            this.IsEnabledMessage.WakelockPlusApi = layoutParams.ColorUtils;
            this.IsEnabledMessage.ToggleMessage = layoutParams.ToggleMessageCompanion;
            this.IsEnabledMessage.ColorUtils = layoutParams.IsEnabledMessage;
            this.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda0 = layoutParams.WakelockPlusApiCompanionExternalSyntheticLambda1;
            this.IsEnabledMessage.ArtificialStackFrames = layoutParams.ArtificialStackFrames;
            this.IsEnabledMessage.ITrustedWebActivityServiceStub = layoutParams.ITrustedWebActivityServiceStub;
            this.IsEnabledMessage.ICustomTabsCallbackStubProxy = layoutParams.ICustomTabsService;
            this.IsEnabledMessage.ICustomTabsCallback_Parcel = layoutParams.ICustomTabsCallback_Parcel;
            this.IsEnabledMessage.ICustomTabsService = layoutParams.ICustomTabsServiceDefault;
            this.IsEnabledMessage.ITrustedWebActivityCallback_Parcel = layoutParams.width;
            this.IsEnabledMessage.IPostMessageServiceStub = layoutParams.height;
            this.IsEnabledMessage.IEngagementSignalsCallbackStubProxy = layoutParams.leftMargin;
            this.IsEnabledMessage.INotificationSideChannelDefault = layoutParams.rightMargin;
            this.IsEnabledMessage.INotificationSideChannelStubProxy = layoutParams.topMargin;
            this.IsEnabledMessage.IsEnabledMessageCompanion = layoutParams.bottomMargin;
            this.IsEnabledMessage.write = layoutParams.MediaBrowserCompatCustomActionCallback;
            this.IsEnabledMessage.IEngagementSignalsCallback_Parcel = layoutParams.ICustomTabsService_Parcel;
            this.IsEnabledMessage.IconCompatParcelizer = layoutParams.AudioAttributesImplBaseParcelizer;
            this.IsEnabledMessage.IEngagementSignalsCallbackDefault = layoutParams.IEngagementSignalsCallback;
            this.IsEnabledMessage.Messages_gKt = layoutParams.WakelockPlusApi;
            this.IsEnabledMessage.WakelockPlusApiCompanion = layoutParams.Messages_gKt;
            this.IsEnabledMessage.AudioAttributesImplApi21Parcelizer = layoutParams.ITrustedWebActivityCallbackDefault;
            this.IsEnabledMessage.ICustomTabsCallbackStub = layoutParams.ITrustedWebActivityCallback;
            this.IsEnabledMessage.AudioAttributesCompatParcelizer = layoutParams.IPostMessageService_Parcel;
            this.IsEnabledMessage.ICustomTabsServiceStubProxy = layoutParams.IPostMessageServiceStubProxy;
            this.IsEnabledMessage.MediaBrowserCompatConnectionCallback = layoutParams.ITrustedWebActivityService;
            this.IsEnabledMessage.IEngagementSignalsCallback = layoutParams.ITrustedWebActivityCallbackStubProxy;
            this.IsEnabledMessage.MediaBrowserCompatApi21Impl = layoutParams.ITrustedWebActivityServiceDefault;
            this.IsEnabledMessage.ICustomTabsService_Parcel = layoutParams.ITrustedWebActivityCallback_Parcel;
            this.IsEnabledMessage.ITrustedWebActivityCallback = layoutParams.WakelockPlusApiCompanion;
            this.IsEnabledMessage.ICustomTabsServiceDefault = layoutParams.ICustomTabsCallbackStub;
            this.IsEnabledMessage._CREATION = layoutParams._BOUNDARY;
            this.IsEnabledMessage._BOUNDARY = layoutParams.CoroutineDebuggingKt;
            this.IsEnabledMessage.ICustomTabsCallback = layoutParams.ICustomTabsCallbackDefault;
            this.IsEnabledMessage.ICustomTabsCallbackDefault = layoutParams.ICustomTabsCallbackStubProxy;
            this.IsEnabledMessage.CoroutineDebuggingKt = layoutParams.ICustomTabsCallback;
            this.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda1 = layoutParams.getMarginEnd();
            this.IsEnabledMessage.ITrustedWebActivityService_Parcel = layoutParams.getMarginStart();
        }

        public final void ColorUtils(ConstraintLayout.LayoutParams layoutParams) {
            layoutParams.IEngagementSignalsCallbackStub = this.IsEnabledMessage.IPostMessageService;
            layoutParams.IPostMessageServiceStub = this.IsEnabledMessage.IPostMessageServiceDefault;
            layoutParams.IconCompatParcelizer = this.IsEnabledMessage.INotificationSideChannel;
            layoutParams.AudioAttributesImplApi26Parcelizer = this.IsEnabledMessage.ITrustedWebActivityServiceStubProxy;
            layoutParams.MediaBrowserCompatApi21Impl = this.IsEnabledMessage.INotificationSideChannel_Parcel;
            layoutParams.MediaBrowserCompatConnectionCallback = this.IsEnabledMessage.INotificationSideChannelStub;
            layoutParams.FlutterError = this.IsEnabledMessage.FlutterError;
            layoutParams.ColorUtilsCompanion = this.IsEnabledMessage.ColorUtilsCompanion;
            layoutParams.IsEnabledMessageCompanion = this.IsEnabledMessage.IsEnabledMessage;
            layoutParams.AudioAttributesCompatParcelizer = this.IsEnabledMessage.RemoteActionCompatParcelizer;
            layoutParams.write = this.IsEnabledMessage.read;
            layoutParams._CREATION = this.IsEnabledMessage.WakelockPlusApiCodec;
            layoutParams.WakelockPlusApiCodec = this.IsEnabledMessage.WakelockPlusApiCompanioncodec2;
            layoutParams.leftMargin = this.IsEnabledMessage.IEngagementSignalsCallbackStubProxy;
            layoutParams.rightMargin = this.IsEnabledMessage.INotificationSideChannelDefault;
            layoutParams.topMargin = this.IsEnabledMessage.INotificationSideChannelStubProxy;
            layoutParams.bottomMargin = this.IsEnabledMessage.IsEnabledMessageCompanion;
            layoutParams.ICustomTabsCallbackStubProxy = this.IsEnabledMessage.ICustomTabsCallbackDefault;
            layoutParams.ICustomTabsCallback = this.IsEnabledMessage.CoroutineDebuggingKt;
            layoutParams.ICustomTabsCallbackStub = this.IsEnabledMessage.ICustomTabsServiceDefault;
            layoutParams._BOUNDARY = this.IsEnabledMessage._CREATION;
            layoutParams.ICustomTabsServiceStub = this.IsEnabledMessage.ICustomTabsServiceStub;
            layoutParams.MediaBrowserCompat = this.IsEnabledMessage.AudioAttributesImplApi26Parcelizer;
            layoutParams.ColorUtils = this.IsEnabledMessage.WakelockPlusApi;
            layoutParams.ToggleMessageCompanion = this.IsEnabledMessage.ToggleMessage;
            layoutParams.IsEnabledMessage = this.IsEnabledMessage.ColorUtils;
            layoutParams.ToggleMessage = this.IsEnabledMessage.ToggleMessageCompanion;
            layoutParams.WakelockPlusApiCompanionExternalSyntheticLambda1 = this.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda0;
            layoutParams.ArtificialStackFrames = this.IsEnabledMessage.ArtificialStackFrames;
            layoutParams.MediaBrowserCompatCustomActionCallback = this.IsEnabledMessage.write;
            layoutParams.ICustomTabsService_Parcel = this.IsEnabledMessage.IEngagementSignalsCallback_Parcel;
            layoutParams.AudioAttributesImplBaseParcelizer = this.IsEnabledMessage.IconCompatParcelizer;
            layoutParams.IEngagementSignalsCallback = this.IsEnabledMessage.IEngagementSignalsCallbackDefault;
            layoutParams.WakelockPlusApi = this.IsEnabledMessage.Messages_gKt;
            layoutParams.Messages_gKt = this.IsEnabledMessage.WakelockPlusApiCompanion;
            layoutParams.ITrustedWebActivityCallbackDefault = this.IsEnabledMessage.AudioAttributesImplApi21Parcelizer;
            layoutParams.ITrustedWebActivityCallback = this.IsEnabledMessage.ICustomTabsCallbackStub;
            layoutParams.IPostMessageService_Parcel = this.IsEnabledMessage.AudioAttributesCompatParcelizer;
            layoutParams.IPostMessageServiceStubProxy = this.IsEnabledMessage.ICustomTabsServiceStubProxy;
            layoutParams.ITrustedWebActivityService = this.IsEnabledMessage.MediaBrowserCompatConnectionCallback;
            layoutParams.ITrustedWebActivityCallbackStubProxy = this.IsEnabledMessage.IEngagementSignalsCallback;
            layoutParams.ITrustedWebActivityServiceDefault = this.IsEnabledMessage.MediaBrowserCompatApi21Impl;
            layoutParams.ITrustedWebActivityCallback_Parcel = this.IsEnabledMessage.ICustomTabsService_Parcel;
            layoutParams.ITrustedWebActivityServiceStub = this.IsEnabledMessage.ITrustedWebActivityServiceStub;
            layoutParams.ICustomTabsService = this.IsEnabledMessage.ICustomTabsCallbackStubProxy;
            layoutParams.ICustomTabsCallback_Parcel = this.IsEnabledMessage.ICustomTabsCallback_Parcel;
            layoutParams.ICustomTabsServiceDefault = this.IsEnabledMessage.ICustomTabsService;
            layoutParams.width = this.IsEnabledMessage.ITrustedWebActivityCallback_Parcel;
            layoutParams.height = this.IsEnabledMessage.IPostMessageServiceStub;
            if (this.IsEnabledMessage.ITrustedWebActivityCallback != null) {
                layoutParams.WakelockPlusApiCompanion = this.IsEnabledMessage.ITrustedWebActivityCallback;
            }
            layoutParams.setMarginStart(this.IsEnabledMessage.ITrustedWebActivityService_Parcel);
            layoutParams.setMarginEnd(this.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda1);
            layoutParams.ColorUtils();
        }

        static /* synthetic */ void ColorUtilsCompanion(Constraint constraint, ConstraintHelper constraintHelper, int i, Constraints.LayoutParams layoutParams) {
            constraint.ColorUtilsCompanion(i, layoutParams);
            if (constraintHelper instanceof Barrier) {
                constraint.IsEnabledMessage.ITrustedWebActivityCallbackStubProxy = 1;
                Barrier barrier = (Barrier) constraintHelper;
                constraint.IsEnabledMessage.IPostMessageService_Parcel = barrier.IsEnabledMessage;
                constraint.IsEnabledMessage.ITrustedWebActivityCallbackStub = barrier.ColorUtilsCompanion();
                constraint.IsEnabledMessage.IPostMessageServiceStubProxy = barrier.FlutterError.FlutterError;
            }
        }

        public /* synthetic */ Object clone() throws CloneNotSupportedException {
            Constraint constraint = new Constraint();
            constraint.IsEnabledMessage.ColorUtils(this.IsEnabledMessage);
            constraint.ColorUtils.IsEnabledMessageCompanion(this.ColorUtils);
            constraint.FlutterError.IsEnabledMessage(this.FlutterError);
            constraint.WakelockPlusApi.IsEnabledMessageCompanion(this.WakelockPlusApi);
            constraint.ColorUtilsCompanion = this.ColorUtilsCompanion;
            return constraint;
        }
    }

    public final void ColorUtils(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.IsEnabledMessage.clear();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.FlutterError && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.IsEnabledMessage.containsKey(Integer.valueOf(id))) {
                this.IsEnabledMessage.put(Integer.valueOf(id), new Constraint());
            }
            Constraint constraint = this.IsEnabledMessage.get(Integer.valueOf(id));
            constraint.IsEnabledMessageCompanion = ConstraintAttribute.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion, childAt);
            constraint.FlutterError(id, layoutParams);
            constraint.FlutterError.IsEnabledMessageCompanion = childAt.getVisibility();
            constraint.FlutterError.ColorUtilsCompanion = childAt.getAlpha();
            constraint.WakelockPlusApi.IsEnabledMessageCompanion = childAt.getRotation();
            constraint.WakelockPlusApi.IsEnabledMessage = childAt.getRotationX();
            constraint.WakelockPlusApi.ToggleMessageCompanion = childAt.getRotationY();
            constraint.WakelockPlusApi.Messages_gKt = childAt.getScaleX();
            constraint.WakelockPlusApi.ToggleMessage = childAt.getScaleY();
            float pivotX = childAt.getPivotX();
            float pivotY = childAt.getPivotY();
            if (pivotX != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || pivotY != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                constraint.WakelockPlusApi.WakelockPlusApi = pivotX;
                constraint.WakelockPlusApi.WakelockPlusApiCompanion = pivotY;
            }
            constraint.WakelockPlusApi.WakelockPlusApiCodec = childAt.getTranslationX();
            constraint.WakelockPlusApi.WakelockPlusApiCompanionExternalSyntheticLambda1 = childAt.getTranslationY();
            constraint.WakelockPlusApi.WakelockPlusApiCompanionExternalSyntheticLambda0 = childAt.getTranslationZ();
            if (constraint.WakelockPlusApi.FlutterError) {
                constraint.WakelockPlusApi.ColorUtilsCompanion = childAt.getElevation();
            }
            if (childAt instanceof Barrier) {
                Barrier barrier = (Barrier) childAt;
                constraint.IsEnabledMessage.ITrustedWebActivityCallbackDefault = barrier.FlutterError.IsEnabledMessage;
                constraint.IsEnabledMessage.ITrustedWebActivityCallbackStub = barrier.ColorUtilsCompanion();
                constraint.IsEnabledMessage.IPostMessageService_Parcel = barrier.IsEnabledMessage;
                constraint.IsEnabledMessage.IPostMessageServiceStubProxy = barrier.FlutterError.FlutterError;
            }
        }
    }

    public final void IsEnabledMessageCompanion(ConstraintLayout constraintLayout) {
        ColorUtilsCompanion(constraintLayout);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    public final void IsEnabledMessage(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            int id = childAt.getId();
            if (!this.IsEnabledMessage.containsKey(Integer.valueOf(id))) {
                Debug.ColorUtils(childAt);
            } else {
                if (this.FlutterError && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (this.IsEnabledMessage.containsKey(Integer.valueOf(id))) {
                    ConstraintAttribute.IsEnabledMessageCompanion(childAt, this.IsEnabledMessage.get(Integer.valueOf(id)).IsEnabledMessageCompanion);
                }
            }
        }
    }

    final void ColorUtilsCompanion(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        HashSet<Integer> hashSet = new HashSet(this.IsEnabledMessage.keySet());
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            int id = childAt.getId();
            if (!this.IsEnabledMessage.containsKey(Integer.valueOf(id))) {
                Debug.ColorUtils(childAt);
            } else {
                if (this.FlutterError && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1 && this.IsEnabledMessage.containsKey(Integer.valueOf(id))) {
                    hashSet.remove(Integer.valueOf(id));
                    Constraint constraint = this.IsEnabledMessage.get(Integer.valueOf(id));
                    if (childAt instanceof Barrier) {
                        constraint.IsEnabledMessage.ITrustedWebActivityCallbackStubProxy = 1;
                    }
                    if (constraint.IsEnabledMessage.ITrustedWebActivityCallbackStubProxy != -1 && constraint.IsEnabledMessage.ITrustedWebActivityCallbackStubProxy == 1) {
                        Barrier barrier = (Barrier) childAt;
                        barrier.setId(id);
                        barrier.setType(constraint.IsEnabledMessage.IPostMessageService_Parcel);
                        barrier.setMargin(constraint.IsEnabledMessage.IPostMessageServiceStubProxy);
                        barrier.setAllowsGoneWidget(constraint.IsEnabledMessage.ITrustedWebActivityCallbackDefault);
                        if (constraint.IsEnabledMessage.ITrustedWebActivityCallbackStub != null) {
                            barrier.setReferencedIds(constraint.IsEnabledMessage.ITrustedWebActivityCallbackStub);
                        } else if (constraint.IsEnabledMessage.ITrustedWebActivityServiceDefault != null) {
                            constraint.IsEnabledMessage.ITrustedWebActivityCallbackStub = ColorUtilsCompanion(barrier, constraint.IsEnabledMessage.ITrustedWebActivityServiceDefault);
                            barrier.setReferencedIds(constraint.IsEnabledMessage.ITrustedWebActivityCallbackStub);
                        }
                    }
                    ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
                    layoutParams.ColorUtils();
                    constraint.ColorUtils(layoutParams);
                    ConstraintAttribute.IsEnabledMessageCompanion(childAt, constraint.IsEnabledMessageCompanion);
                    childAt.setLayoutParams(layoutParams);
                    if (constraint.FlutterError.ColorUtils == 0) {
                        childAt.setVisibility(constraint.FlutterError.IsEnabledMessageCompanion);
                    }
                    childAt.setAlpha(constraint.FlutterError.ColorUtilsCompanion);
                    childAt.setRotation(constraint.WakelockPlusApi.IsEnabledMessageCompanion);
                    childAt.setRotationX(constraint.WakelockPlusApi.IsEnabledMessage);
                    childAt.setRotationY(constraint.WakelockPlusApi.ToggleMessageCompanion);
                    childAt.setScaleX(constraint.WakelockPlusApi.Messages_gKt);
                    childAt.setScaleY(constraint.WakelockPlusApi.ToggleMessage);
                    if (!Float.isNaN(constraint.WakelockPlusApi.WakelockPlusApi)) {
                        childAt.setPivotX(constraint.WakelockPlusApi.WakelockPlusApi);
                    }
                    if (!Float.isNaN(constraint.WakelockPlusApi.WakelockPlusApiCompanion)) {
                        childAt.setPivotY(constraint.WakelockPlusApi.WakelockPlusApiCompanion);
                    }
                    childAt.setTranslationX(constraint.WakelockPlusApi.WakelockPlusApiCodec);
                    childAt.setTranslationY(constraint.WakelockPlusApi.WakelockPlusApiCompanionExternalSyntheticLambda1);
                    childAt.setTranslationZ(constraint.WakelockPlusApi.WakelockPlusApiCompanionExternalSyntheticLambda0);
                    if (constraint.WakelockPlusApi.FlutterError) {
                        childAt.setElevation(constraint.WakelockPlusApi.ColorUtilsCompanion);
                    }
                }
            }
        }
        for (Integer num : hashSet) {
            Constraint constraint2 = this.IsEnabledMessage.get(num);
            if (constraint2.IsEnabledMessage.ITrustedWebActivityCallbackStubProxy != -1 && constraint2.IsEnabledMessage.ITrustedWebActivityCallbackStubProxy == 1) {
                Barrier barrier2 = new Barrier(constraintLayout.getContext());
                barrier2.setId(num.intValue());
                if (constraint2.IsEnabledMessage.ITrustedWebActivityCallbackStub != null) {
                    barrier2.setReferencedIds(constraint2.IsEnabledMessage.ITrustedWebActivityCallbackStub);
                } else if (constraint2.IsEnabledMessage.ITrustedWebActivityServiceDefault != null) {
                    constraint2.IsEnabledMessage.ITrustedWebActivityCallbackStub = ColorUtilsCompanion(barrier2, constraint2.IsEnabledMessage.ITrustedWebActivityServiceDefault);
                    barrier2.setReferencedIds(constraint2.IsEnabledMessage.ITrustedWebActivityCallbackStub);
                }
                barrier2.setType(constraint2.IsEnabledMessage.IPostMessageService_Parcel);
                barrier2.setMargin(constraint2.IsEnabledMessage.IPostMessageServiceStubProxy);
                ConstraintLayout.LayoutParams layoutParamsGenerateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                barrier2.FlutterError();
                constraint2.ColorUtils(layoutParamsGenerateDefaultLayoutParams);
                constraintLayout.addView(barrier2, layoutParamsGenerateDefaultLayoutParams);
            }
            if (constraint2.IsEnabledMessage.ITrustedWebActivityService) {
                View guideline = new Guideline(constraintLayout.getContext());
                guideline.setId(num.intValue());
                ConstraintLayout.LayoutParams layoutParamsGenerateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                constraint2.ColorUtils(layoutParamsGenerateDefaultLayoutParams2);
                constraintLayout.addView(guideline, layoutParamsGenerateDefaultLayoutParams2);
            }
        }
    }

    public final void FlutterError(int i, int i2, int i3, int i4) {
        if (!this.IsEnabledMessage.containsKey(Integer.valueOf(i))) {
            this.IsEnabledMessage.put(Integer.valueOf(i), new Constraint());
        }
        Constraint constraint = this.IsEnabledMessage.get(Integer.valueOf(i));
        switch (i2) {
            case 1:
                if (i4 == 1) {
                    constraint.IsEnabledMessage.IPostMessageService = i3;
                    constraint.IsEnabledMessage.IPostMessageServiceDefault = -1;
                } else if (i4 == 2) {
                    constraint.IsEnabledMessage.IPostMessageServiceDefault = i3;
                    constraint.IsEnabledMessage.IPostMessageService = -1;
                } else {
                    StringBuilder sb = new StringBuilder("Left to ");
                    sb.append(ColorUtilsCompanion(i4));
                    sb.append(" undefined");
                    throw new IllegalArgumentException(sb.toString());
                }
                constraint.IsEnabledMessage.IEngagementSignalsCallbackStubProxy = 0;
                return;
            case 2:
                if (i4 == 1) {
                    constraint.IsEnabledMessage.INotificationSideChannel = i3;
                    constraint.IsEnabledMessage.ITrustedWebActivityServiceStubProxy = -1;
                } else if (i4 == 2) {
                    constraint.IsEnabledMessage.ITrustedWebActivityServiceStubProxy = i3;
                    constraint.IsEnabledMessage.INotificationSideChannel = -1;
                } else {
                    StringBuilder sb2 = new StringBuilder("right to ");
                    sb2.append(ColorUtilsCompanion(i4));
                    sb2.append(" undefined");
                    throw new IllegalArgumentException(sb2.toString());
                }
                constraint.IsEnabledMessage.INotificationSideChannelDefault = 0;
                return;
            case 3:
                if (i4 == 3) {
                    constraint.IsEnabledMessage.INotificationSideChannel_Parcel = i3;
                    constraint.IsEnabledMessage.INotificationSideChannelStub = -1;
                    constraint.IsEnabledMessage.IsEnabledMessage = -1;
                } else if (i4 == 4) {
                    constraint.IsEnabledMessage.INotificationSideChannelStub = i3;
                    constraint.IsEnabledMessage.INotificationSideChannel_Parcel = -1;
                    constraint.IsEnabledMessage.IsEnabledMessage = -1;
                } else {
                    StringBuilder sb3 = new StringBuilder("right to ");
                    sb3.append(ColorUtilsCompanion(i4));
                    sb3.append(" undefined");
                    throw new IllegalArgumentException(sb3.toString());
                }
                constraint.IsEnabledMessage.INotificationSideChannelStubProxy = 0;
                return;
            case 4:
                if (i4 == 4) {
                    constraint.IsEnabledMessage.ColorUtilsCompanion = i3;
                    constraint.IsEnabledMessage.FlutterError = -1;
                    constraint.IsEnabledMessage.IsEnabledMessage = -1;
                } else if (i4 == 3) {
                    constraint.IsEnabledMessage.FlutterError = i3;
                    constraint.IsEnabledMessage.ColorUtilsCompanion = -1;
                    constraint.IsEnabledMessage.IsEnabledMessage = -1;
                } else {
                    StringBuilder sb4 = new StringBuilder("right to ");
                    sb4.append(ColorUtilsCompanion(i4));
                    sb4.append(" undefined");
                    throw new IllegalArgumentException(sb4.toString());
                }
                constraint.IsEnabledMessage.IsEnabledMessageCompanion = 0;
                return;
            case 5:
                if (i4 == 5) {
                    constraint.IsEnabledMessage.IsEnabledMessage = i3;
                    constraint.IsEnabledMessage.ColorUtilsCompanion = -1;
                    constraint.IsEnabledMessage.FlutterError = -1;
                    constraint.IsEnabledMessage.INotificationSideChannel_Parcel = -1;
                    constraint.IsEnabledMessage.INotificationSideChannelStub = -1;
                    return;
                }
                StringBuilder sb5 = new StringBuilder("right to ");
                sb5.append(ColorUtilsCompanion(i4));
                sb5.append(" undefined");
                throw new IllegalArgumentException(sb5.toString());
            case 6:
                if (i4 == 6) {
                    constraint.IsEnabledMessage.read = i3;
                    constraint.IsEnabledMessage.RemoteActionCompatParcelizer = -1;
                } else if (i4 == 7) {
                    constraint.IsEnabledMessage.RemoteActionCompatParcelizer = i3;
                    constraint.IsEnabledMessage.read = -1;
                } else {
                    StringBuilder sb6 = new StringBuilder("right to ");
                    sb6.append(ColorUtilsCompanion(i4));
                    sb6.append(" undefined");
                    throw new IllegalArgumentException(sb6.toString());
                }
                constraint.IsEnabledMessage.ITrustedWebActivityService_Parcel = 0;
                return;
            case 7:
                if (i4 == 7) {
                    constraint.IsEnabledMessage.WakelockPlusApiCompanioncodec2 = i3;
                    constraint.IsEnabledMessage.WakelockPlusApiCodec = -1;
                } else if (i4 == 6) {
                    constraint.IsEnabledMessage.WakelockPlusApiCodec = i3;
                    constraint.IsEnabledMessage.WakelockPlusApiCompanioncodec2 = -1;
                } else {
                    StringBuilder sb7 = new StringBuilder("right to ");
                    sb7.append(ColorUtilsCompanion(i4));
                    sb7.append(" undefined");
                    throw new IllegalArgumentException(sb7.toString());
                }
                constraint.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
                return;
            default:
                StringBuilder sb8 = new StringBuilder();
                sb8.append(ColorUtilsCompanion(i2));
                sb8.append(" to ");
                sb8.append(ColorUtilsCompanion(i4));
                sb8.append(" unknown");
                throw new IllegalArgumentException(sb8.toString());
        }
    }

    public final void IsEnabledMessageCompanion(int i, int i2) {
        if (this.IsEnabledMessage.containsKey(Integer.valueOf(i))) {
            Constraint constraint = this.IsEnabledMessage.get(Integer.valueOf(i));
            switch (i2) {
                case 1:
                    constraint.IsEnabledMessage.IPostMessageServiceDefault = -1;
                    constraint.IsEnabledMessage.IPostMessageService = -1;
                    constraint.IsEnabledMessage.IEngagementSignalsCallbackStubProxy = -1;
                    constraint.IsEnabledMessage._BOUNDARY = -1;
                    return;
                case 2:
                    constraint.IsEnabledMessage.ITrustedWebActivityServiceStubProxy = -1;
                    constraint.IsEnabledMessage.INotificationSideChannel = -1;
                    constraint.IsEnabledMessage.INotificationSideChannelDefault = -1;
                    constraint.IsEnabledMessage.ICustomTabsCallback = -1;
                    return;
                case 3:
                    constraint.IsEnabledMessage.INotificationSideChannelStub = -1;
                    constraint.IsEnabledMessage.INotificationSideChannel_Parcel = -1;
                    constraint.IsEnabledMessage.INotificationSideChannelStubProxy = -1;
                    constraint.IsEnabledMessage.ICustomTabsServiceDefault = -1;
                    return;
                case 4:
                    constraint.IsEnabledMessage.FlutterError = -1;
                    constraint.IsEnabledMessage.ColorUtilsCompanion = -1;
                    constraint.IsEnabledMessage.IsEnabledMessageCompanion = -1;
                    constraint.IsEnabledMessage._CREATION = -1;
                    return;
                case 5:
                    constraint.IsEnabledMessage.IsEnabledMessage = -1;
                    return;
                case 6:
                    constraint.IsEnabledMessage.RemoteActionCompatParcelizer = -1;
                    constraint.IsEnabledMessage.read = -1;
                    constraint.IsEnabledMessage.ITrustedWebActivityService_Parcel = -1;
                    constraint.IsEnabledMessage.ICustomTabsCallbackDefault = -1;
                    return;
                case 7:
                    constraint.IsEnabledMessage.WakelockPlusApiCodec = -1;
                    constraint.IsEnabledMessage.WakelockPlusApiCompanioncodec2 = -1;
                    constraint.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda1 = -1;
                    constraint.IsEnabledMessage.CoroutineDebuggingKt = -1;
                    return;
                default:
                    throw new IllegalArgumentException("unknown constraint");
            }
        }
    }

    public final Constraint IsEnabledMessageCompanion(int i) {
        if (!this.IsEnabledMessage.containsKey(Integer.valueOf(i))) {
            this.IsEnabledMessage.put(Integer.valueOf(i), new Constraint());
        }
        return this.IsEnabledMessage.get(Integer.valueOf(i));
    }

    public final void ColorUtils(Context context, int i) {
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    Constraint constraintColorUtils = ColorUtils(context, Xml.asAttributeSet(xml));
                    if (name.equalsIgnoreCase("Guideline")) {
                        constraintColorUtils.IsEnabledMessage.ITrustedWebActivityService = true;
                    }
                    this.IsEnabledMessage.put(Integer.valueOf(constraintColorUtils.ColorUtilsCompanion), constraintColorUtils);
                } else {
                    continue;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0179, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessage(android.content.Context r9, org.xmlpull.v1.XmlPullParser r10) {
        /*
            Method dump skipped, instruction units count: 448
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintSet.IsEnabledMessage(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }

    private static Constraint ColorUtils(Context context, AttributeSet attributeSet) {
        Constraint constraint = new Constraint();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ICustomTabsCallbackDefault);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index != R.styleable.MediaControllerCompatCallbackMessageHandler && R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraCallback != index && R.styleable.MediaControllerCompatMediaControllerImpl != index) {
                constraint.ColorUtils.ColorUtilsCompanion = true;
                constraint.IsEnabledMessage.IEngagementSignalsCallbackStub = true;
                constraint.FlutterError.IsEnabledMessage = true;
                constraint.WakelockPlusApi.ColorUtils = true;
            }
            switch (ColorUtilsCompanion.get(index)) {
                case 1:
                    Layout layout = constraint.IsEnabledMessage;
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, constraint.IsEnabledMessage.IsEnabledMessage);
                    if (resourceId == -1) {
                        resourceId = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    layout.IsEnabledMessage = resourceId;
                    break;
                case 2:
                    constraint.IsEnabledMessage.IsEnabledMessageCompanion = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, constraint.IsEnabledMessage.IsEnabledMessageCompanion);
                    break;
                case 3:
                    Layout layout2 = constraint.IsEnabledMessage;
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, constraint.IsEnabledMessage.ColorUtilsCompanion);
                    if (resourceId2 == -1) {
                        resourceId2 = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    layout2.ColorUtilsCompanion = resourceId2;
                    break;
                case 4:
                    Layout layout3 = constraint.IsEnabledMessage;
                    int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, constraint.IsEnabledMessage.FlutterError);
                    if (resourceId3 == -1) {
                        resourceId3 = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    layout3.FlutterError = resourceId3;
                    break;
                case 5:
                    constraint.IsEnabledMessage.ToggleMessageCompanion = typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 6:
                    constraint.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, constraint.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda0);
                    break;
                case 7:
                    constraint.IsEnabledMessage.ArtificialStackFrames = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, constraint.IsEnabledMessage.ArtificialStackFrames);
                    break;
                case 8:
                    constraint.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, constraint.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda1);
                    break;
                case 9:
                    Layout layout4 = constraint.IsEnabledMessage;
                    int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, constraint.IsEnabledMessage.WakelockPlusApiCompanioncodec2);
                    if (resourceId4 == -1) {
                        resourceId4 = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    layout4.WakelockPlusApiCompanioncodec2 = resourceId4;
                    break;
                case 10:
                    Layout layout5 = constraint.IsEnabledMessage;
                    int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, constraint.IsEnabledMessage.WakelockPlusApiCodec);
                    if (resourceId5 == -1) {
                        resourceId5 = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    layout5.WakelockPlusApiCodec = resourceId5;
                    break;
                case 11:
                    constraint.IsEnabledMessage._CREATION = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, constraint.IsEnabledMessage._CREATION);
                    break;
                case 12:
                    constraint.IsEnabledMessage.CoroutineDebuggingKt = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, constraint.IsEnabledMessage.CoroutineDebuggingKt);
                    break;
                case 13:
                    constraint.IsEnabledMessage._BOUNDARY = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, constraint.IsEnabledMessage._BOUNDARY);
                    break;
                case 14:
                    constraint.IsEnabledMessage.ICustomTabsCallback = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, constraint.IsEnabledMessage.ICustomTabsCallback);
                    break;
                case 15:
                    constraint.IsEnabledMessage.ICustomTabsCallbackDefault = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, constraint.IsEnabledMessage.ICustomTabsCallbackDefault);
                    break;
                case 16:
                    constraint.IsEnabledMessage.ICustomTabsServiceDefault = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, constraint.IsEnabledMessage.ICustomTabsServiceDefault);
                    break;
                case 17:
                    constraint.IsEnabledMessage.ICustomTabsCallback_Parcel = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, constraint.IsEnabledMessage.ICustomTabsCallback_Parcel);
                    break;
                case 18:
                    constraint.IsEnabledMessage.ICustomTabsService = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, constraint.IsEnabledMessage.ICustomTabsService);
                    break;
                case 19:
                    constraint.IsEnabledMessage.ICustomTabsCallbackStubProxy = typedArrayObtainStyledAttributes.getFloat(index, constraint.IsEnabledMessage.ICustomTabsCallbackStubProxy);
                    break;
                case 20:
                    constraint.IsEnabledMessage.ICustomTabsServiceStub = typedArrayObtainStyledAttributes.getFloat(index, constraint.IsEnabledMessage.ICustomTabsServiceStub);
                    break;
                case 21:
                    constraint.IsEnabledMessage.IPostMessageServiceStub = typedArrayObtainStyledAttributes.getLayoutDimension(index, constraint.IsEnabledMessage.IPostMessageServiceStub);
                    break;
                case 22:
                    constraint.FlutterError.IsEnabledMessageCompanion = typedArrayObtainStyledAttributes.getInt(index, constraint.FlutterError.IsEnabledMessageCompanion);
                    constraint.FlutterError.IsEnabledMessageCompanion = IsEnabledMessageCompanion[constraint.FlutterError.IsEnabledMessageCompanion];
                    break;
                case 23:
                    constraint.IsEnabledMessage.ITrustedWebActivityCallback_Parcel = typedArrayObtainStyledAttributes.getLayoutDimension(index, constraint.IsEnabledMessage.ITrustedWebActivityCallback_Parcel);
                    break;
                case 24:
                    constraint.IsEnabledMessage.IEngagementSignalsCallbackStubProxy = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, constraint.IsEnabledMessage.IEngagementSignalsCallbackStubProxy);
                    break;
                case 25:
                    Layout layout6 = constraint.IsEnabledMessage;
                    int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, constraint.IsEnabledMessage.IPostMessageService);
                    if (resourceId6 == -1) {
                        resourceId6 = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    layout6.IPostMessageService = resourceId6;
                    break;
                case 26:
                    Layout layout7 = constraint.IsEnabledMessage;
                    int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, constraint.IsEnabledMessage.IPostMessageServiceDefault);
                    if (resourceId7 == -1) {
                        resourceId7 = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    layout7.IPostMessageServiceDefault = resourceId7;
                    break;
                case 27:
                    constraint.IsEnabledMessage.ITrustedWebActivityServiceStub = typedArrayObtainStyledAttributes.getInt(index, constraint.IsEnabledMessage.ITrustedWebActivityServiceStub);
                    break;
                case 28:
                    constraint.IsEnabledMessage.INotificationSideChannelDefault = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, constraint.IsEnabledMessage.INotificationSideChannelDefault);
                    break;
                case 29:
                    Layout layout8 = constraint.IsEnabledMessage;
                    int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, constraint.IsEnabledMessage.INotificationSideChannel);
                    if (resourceId8 == -1) {
                        resourceId8 = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    layout8.INotificationSideChannel = resourceId8;
                    break;
                case 30:
                    Layout layout9 = constraint.IsEnabledMessage;
                    int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, constraint.IsEnabledMessage.ITrustedWebActivityServiceStubProxy);
                    if (resourceId9 == -1) {
                        resourceId9 = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    layout9.ITrustedWebActivityServiceStubProxy = resourceId9;
                    break;
                case 31:
                    constraint.IsEnabledMessage.ITrustedWebActivityService_Parcel = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, constraint.IsEnabledMessage.ITrustedWebActivityService_Parcel);
                    break;
                case 32:
                    Layout layout10 = constraint.IsEnabledMessage;
                    int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, constraint.IsEnabledMessage.RemoteActionCompatParcelizer);
                    if (resourceId10 == -1) {
                        resourceId10 = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    layout10.RemoteActionCompatParcelizer = resourceId10;
                    break;
                case 33:
                    Layout layout11 = constraint.IsEnabledMessage;
                    int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, constraint.IsEnabledMessage.read);
                    if (resourceId11 == -1) {
                        resourceId11 = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    layout11.read = resourceId11;
                    break;
                case 34:
                    constraint.IsEnabledMessage.INotificationSideChannelStubProxy = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, constraint.IsEnabledMessage.INotificationSideChannelStubProxy);
                    break;
                case 35:
                    Layout layout12 = constraint.IsEnabledMessage;
                    int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, constraint.IsEnabledMessage.INotificationSideChannelStub);
                    if (resourceId12 == -1) {
                        resourceId12 = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    layout12.INotificationSideChannelStub = resourceId12;
                    break;
                case 36:
                    Layout layout13 = constraint.IsEnabledMessage;
                    int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, constraint.IsEnabledMessage.INotificationSideChannel_Parcel);
                    if (resourceId13 == -1) {
                        resourceId13 = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    layout13.INotificationSideChannel_Parcel = resourceId13;
                    break;
                case 37:
                    constraint.IsEnabledMessage.AudioAttributesImplApi26Parcelizer = typedArrayObtainStyledAttributes.getFloat(index, constraint.IsEnabledMessage.AudioAttributesImplApi26Parcelizer);
                    break;
                case 38:
                    constraint.ColorUtilsCompanion = typedArrayObtainStyledAttributes.getResourceId(index, constraint.ColorUtilsCompanion);
                    break;
                case 39:
                    constraint.IsEnabledMessage.IEngagementSignalsCallback_Parcel = typedArrayObtainStyledAttributes.getFloat(index, constraint.IsEnabledMessage.IEngagementSignalsCallback_Parcel);
                    break;
                case 40:
                    constraint.IsEnabledMessage.write = typedArrayObtainStyledAttributes.getFloat(index, constraint.IsEnabledMessage.write);
                    break;
                case 41:
                    constraint.IsEnabledMessage.IEngagementSignalsCallbackDefault = typedArrayObtainStyledAttributes.getInt(index, constraint.IsEnabledMessage.IEngagementSignalsCallbackDefault);
                    break;
                case 42:
                    constraint.IsEnabledMessage.IconCompatParcelizer = typedArrayObtainStyledAttributes.getInt(index, constraint.IsEnabledMessage.IconCompatParcelizer);
                    break;
                case 43:
                    constraint.FlutterError.ColorUtilsCompanion = typedArrayObtainStyledAttributes.getFloat(index, constraint.FlutterError.ColorUtilsCompanion);
                    break;
                case 44:
                    constraint.WakelockPlusApi.FlutterError = true;
                    constraint.WakelockPlusApi.ColorUtilsCompanion = typedArrayObtainStyledAttributes.getDimension(index, constraint.WakelockPlusApi.ColorUtilsCompanion);
                    break;
                case 45:
                    constraint.WakelockPlusApi.IsEnabledMessage = typedArrayObtainStyledAttributes.getFloat(index, constraint.WakelockPlusApi.IsEnabledMessage);
                    break;
                case 46:
                    constraint.WakelockPlusApi.ToggleMessageCompanion = typedArrayObtainStyledAttributes.getFloat(index, constraint.WakelockPlusApi.ToggleMessageCompanion);
                    break;
                case 47:
                    constraint.WakelockPlusApi.Messages_gKt = typedArrayObtainStyledAttributes.getFloat(index, constraint.WakelockPlusApi.Messages_gKt);
                    break;
                case 48:
                    constraint.WakelockPlusApi.ToggleMessage = typedArrayObtainStyledAttributes.getFloat(index, constraint.WakelockPlusApi.ToggleMessage);
                    break;
                case 49:
                    constraint.WakelockPlusApi.WakelockPlusApi = typedArrayObtainStyledAttributes.getDimension(index, constraint.WakelockPlusApi.WakelockPlusApi);
                    break;
                case 50:
                    constraint.WakelockPlusApi.WakelockPlusApiCompanion = typedArrayObtainStyledAttributes.getDimension(index, constraint.WakelockPlusApi.WakelockPlusApiCompanion);
                    break;
                case 51:
                    constraint.WakelockPlusApi.WakelockPlusApiCodec = typedArrayObtainStyledAttributes.getDimension(index, constraint.WakelockPlusApi.WakelockPlusApiCodec);
                    break;
                case 52:
                    constraint.WakelockPlusApi.WakelockPlusApiCompanionExternalSyntheticLambda1 = typedArrayObtainStyledAttributes.getDimension(index, constraint.WakelockPlusApi.WakelockPlusApiCompanionExternalSyntheticLambda1);
                    break;
                case 53:
                    constraint.WakelockPlusApi.WakelockPlusApiCompanionExternalSyntheticLambda0 = typedArrayObtainStyledAttributes.getDimension(index, constraint.WakelockPlusApi.WakelockPlusApiCompanionExternalSyntheticLambda0);
                    break;
                case 54:
                    constraint.IsEnabledMessage.AudioAttributesImplApi21Parcelizer = typedArrayObtainStyledAttributes.getInt(index, constraint.IsEnabledMessage.AudioAttributesImplApi21Parcelizer);
                    break;
                case 55:
                    constraint.IsEnabledMessage.ICustomTabsCallbackStub = typedArrayObtainStyledAttributes.getInt(index, constraint.IsEnabledMessage.ICustomTabsCallbackStub);
                    break;
                case 56:
                    constraint.IsEnabledMessage.AudioAttributesCompatParcelizer = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, constraint.IsEnabledMessage.AudioAttributesCompatParcelizer);
                    break;
                case 57:
                    constraint.IsEnabledMessage.ICustomTabsServiceStubProxy = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, constraint.IsEnabledMessage.ICustomTabsServiceStubProxy);
                    break;
                case 58:
                    constraint.IsEnabledMessage.MediaBrowserCompatConnectionCallback = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, constraint.IsEnabledMessage.MediaBrowserCompatConnectionCallback);
                    break;
                case 59:
                    constraint.IsEnabledMessage.IEngagementSignalsCallback = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, constraint.IsEnabledMessage.IEngagementSignalsCallback);
                    break;
                case 60:
                    constraint.WakelockPlusApi.IsEnabledMessageCompanion = typedArrayObtainStyledAttributes.getFloat(index, constraint.WakelockPlusApi.IsEnabledMessageCompanion);
                    break;
                case 61:
                    Layout layout14 = constraint.IsEnabledMessage;
                    int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, constraint.IsEnabledMessage.WakelockPlusApi);
                    if (resourceId14 == -1) {
                        resourceId14 = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    layout14.WakelockPlusApi = resourceId14;
                    break;
                case 62:
                    constraint.IsEnabledMessage.ToggleMessage = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, constraint.IsEnabledMessage.ToggleMessage);
                    break;
                case 63:
                    constraint.IsEnabledMessage.ColorUtils = typedArrayObtainStyledAttributes.getFloat(index, constraint.IsEnabledMessage.ColorUtils);
                    break;
                case 64:
                    Motion motion = constraint.ColorUtils;
                    int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, constraint.ColorUtils.IsEnabledMessageCompanion);
                    if (resourceId15 == -1) {
                        resourceId15 = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    motion.IsEnabledMessageCompanion = resourceId15;
                    break;
                case 65:
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        constraint.ColorUtils.ToggleMessageCompanion = typedArrayObtainStyledAttributes.getString(index);
                    } else {
                        constraint.ColorUtils.ToggleMessageCompanion = Easing.FlutterError[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                    }
                    break;
                case 66:
                    constraint.ColorUtils.IsEnabledMessage = typedArrayObtainStyledAttributes.getInt(index, 0);
                    break;
                case 67:
                    constraint.ColorUtils.Messages_gKt = typedArrayObtainStyledAttributes.getFloat(index, constraint.ColorUtils.Messages_gKt);
                    break;
                case 68:
                    constraint.FlutterError.FlutterError = typedArrayObtainStyledAttributes.getFloat(index, constraint.FlutterError.FlutterError);
                    break;
                case 69:
                    constraint.IsEnabledMessage.MediaBrowserCompatApi21Impl = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                    break;
                case 70:
                    constraint.IsEnabledMessage.ICustomTabsService_Parcel = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                    break;
                case 71:
                    break;
                case 72:
                    constraint.IsEnabledMessage.IPostMessageService_Parcel = typedArrayObtainStyledAttributes.getInt(index, constraint.IsEnabledMessage.IPostMessageService_Parcel);
                    break;
                case 73:
                    constraint.IsEnabledMessage.IPostMessageServiceStubProxy = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, constraint.IsEnabledMessage.IPostMessageServiceStubProxy);
                    break;
                case 74:
                    constraint.IsEnabledMessage.ITrustedWebActivityServiceDefault = typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 75:
                    constraint.IsEnabledMessage.ITrustedWebActivityCallbackDefault = typedArrayObtainStyledAttributes.getBoolean(index, constraint.IsEnabledMessage.ITrustedWebActivityCallbackDefault);
                    break;
                case 76:
                    constraint.ColorUtils.FlutterError = typedArrayObtainStyledAttributes.getInt(index, constraint.ColorUtils.FlutterError);
                    break;
                case 77:
                    constraint.IsEnabledMessage.ITrustedWebActivityCallback = typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 78:
                    constraint.FlutterError.ColorUtils = typedArrayObtainStyledAttributes.getInt(index, constraint.FlutterError.ColorUtils);
                    break;
                case 79:
                    constraint.ColorUtils.ColorUtils = typedArrayObtainStyledAttributes.getFloat(index, constraint.ColorUtils.ColorUtils);
                    break;
                case 80:
                    constraint.IsEnabledMessage.Messages_gKt = typedArrayObtainStyledAttributes.getBoolean(index, constraint.IsEnabledMessage.Messages_gKt);
                    break;
                case 81:
                    constraint.IsEnabledMessage.WakelockPlusApiCompanion = typedArrayObtainStyledAttributes.getBoolean(index, constraint.IsEnabledMessage.WakelockPlusApiCompanion);
                    break;
                case 82:
                    ColorUtilsCompanion.get(index);
                    break;
                default:
                    ColorUtilsCompanion.get(index);
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return constraint;
    }

    private static int[] ColorUtilsCompanion(View view, String str) {
        int iIntValue;
        Object designInformation;
        String[] strArrSplit = str.split(",");
        Context context = view.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i = 0;
        int i2 = 0;
        while (i < strArrSplit.length) {
            String strTrim = strArrSplit[i].trim();
            try {
                iIntValue = R.id.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (designInformation = ((ConstraintLayout) view.getParent()).getDesignInformation(0, strTrim)) != null && (designInformation instanceof Integer)) {
                iIntValue = ((Integer) designInformation).intValue();
            }
            iArr[i2] = iIntValue;
            i++;
            i2++;
        }
        return i2 != strArrSplit.length ? Arrays.copyOf(iArr, i2) : iArr;
    }

    static /* synthetic */ int ColorUtilsCompanion(TypedArray typedArray, int i, int i2) {
        int resourceId = typedArray.getResourceId(i, i2);
        return resourceId == -1 ? typedArray.getInt(i, -1) : resourceId;
    }

    private static String ColorUtilsCompanion(int i) {
        switch (i) {
            case 1:
                return TtmlNode.LEFT;
            case 2:
                return TtmlNode.RIGHT;
            case 3:
                return "top";
            case 4:
                return "bottom";
            case 5:
                return "baseline";
            case 6:
                return "start";
            case 7:
                return TtmlNode.END;
            default:
                return "undefined";
        }
    }
}
