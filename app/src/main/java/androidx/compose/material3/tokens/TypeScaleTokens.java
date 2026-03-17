package androidx.compose.material3.tokens;

import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.font.GenericFontFamily;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\bI\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\u0005\u0010\fR\u001d\u0010\r\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0007\u0010\u000b\u001a\u0004\b\n\u0010\fR\u001d\u0010\u000e\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000e\u0010\fR\u001a\u0010\u0007\u001a\u00020\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\r\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u001d\u0010\u0015\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0010\u0010\fR\u001d\u0010\u0016\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0014\u0010\u000b\u001a\u0004\b\u0015\u0010\fR\u001d\u0010\u0010\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0016\u0010\u000b\u001a\u0004\b\u0016\u0010\fR\u001a\u0010\u0014\u001a\u00020\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u0013\u0010\u0012R\u001a\u0010\u0018\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0006\u001a\u0004\b\u0019\u0010\bR\u001d\u0010\u001b\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u001a\u0010\u000b\u001a\u0004\b\u001b\u0010\fR\u001d\u0010\u0019\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0019\u0010\u000b\u001a\u0004\b\u0017\u0010\fR\u001d\u0010\u0017\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u001b\u0010\u000b\u001a\u0004\b\u001a\u0010\fR\u001a\u0010\u001a\u001a\u00020\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0011\u001a\u0004\b\u0018\u0010\u0012R\u001a\u0010\u001d\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0006\u001a\u0004\b\u001e\u0010\bR\u001d\u0010 \u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u001f\u0010\u000b\u001a\u0004\b\u001d\u0010\fR\u001d\u0010\u001e\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u001e\u0010\u000b\u001a\u0004\b\u001c\u0010\fR\u001d\u0010\u001c\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b \u0010\u000b\u001a\u0004\b \u0010\fR\u001a\u0010\u001f\u001a\u00020\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\u0011\u001a\u0004\b\u001f\u0010\u0012R\u001a\u0010\"\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010\u0006\u001a\u0004\b#\u0010\bR\u001d\u0010$\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b$\u0010\u000b\u001a\u0004\b!\u0010\fR\u001d\u0010#\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b#\u0010\u000b\u001a\u0004\b\"\u0010\fR\u001d\u0010!\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b%\u0010\u000b\u001a\u0004\b%\u0010\fR\u001a\u0010%\u001a\u00020\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010\u0011\u001a\u0004\b$\u0010\u0012R\u001a\u0010'\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010\u0006\u001a\u0004\b&\u0010\bR\u001d\u0010(\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b(\u0010\u000b\u001a\u0004\b)\u0010\fR\u001d\u0010*\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b*\u0010\u000b\u001a\u0004\b*\u0010\fR\u001d\u0010)\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b)\u0010\u000b\u001a\u0004\b'\u0010\fR\u001a\u0010&\u001a\u00020\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010\u0011\u001a\u0004\b(\u0010\u0012R\u001a\u0010,\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010\u0006\u001a\u0004\b,\u0010\bR\u001d\u0010+\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b-\u0010\u000b\u001a\u0004\b.\u0010\fR\u001d\u0010.\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b.\u0010\u000b\u001a\u0004\b-\u0010\fR\u001d\u0010/\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b/\u0010\u000b\u001a\u0004\b+\u0010\fR\u001a\u0010-\u001a\u00020\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b0\u0010\u0011\u001a\u0004\b/\u0010\u0012R\u001a\u00103\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b1\u0010\u0006\u001a\u0004\b2\u0010\bR\u001d\u00100\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b2\u0010\u000b\u001a\u0004\b3\u0010\fR\u001d\u00102\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b3\u0010\u000b\u001a\u0004\b0\u0010\fR\u001d\u00101\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b4\u0010\u000b\u001a\u0004\b1\u0010\fR\u001a\u00104\u001a\u00020\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b5\u0010\u0011\u001a\u0004\b4\u0010\u0012R\u001a\u00108\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b6\u0010\u0006\u001a\u0004\b7\u0010\bR\u001d\u00105\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b9\u0010\u000b\u001a\u0004\b6\u0010\fR\u001d\u00109\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b7\u0010\u000b\u001a\u0004\b8\u0010\fR\u001d\u00106\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b8\u0010\u000b\u001a\u0004\b9\u0010\fR\u001a\u00107\u001a\u00020\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b:\u0010\u0011\u001a\u0004\b5\u0010\u0012R\u001a\u0010<\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b;\u0010\u0006\u001a\u0004\b<\u0010\bR\u001d\u0010;\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b<\u0010\u000b\u001a\u0004\b=\u0010\fR\u001d\u0010=\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b>\u0010\u000b\u001a\u0004\b>\u0010\fR\u001d\u0010:\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b=\u0010\u000b\u001a\u0004\b;\u0010\fR\u001a\u0010>\u001a\u00020\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b?\u0010\u0011\u001a\u0004\b:\u0010\u0012R\u001a\u0010A\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b@\u0010\u0006\u001a\u0004\b?\u0010\bR\u001d\u0010C\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\bB\u0010\u000b\u001a\u0004\bC\u0010\fR\u001d\u0010@\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\bA\u0010\u000b\u001a\u0004\bA\u0010\fR\u001d\u0010?\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\bC\u0010\u000b\u001a\u0004\b@\u0010\fR\u001a\u0010B\u001a\u00020\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\bD\u0010\u0011\u001a\u0004\bB\u0010\u0012R\u001a\u0010E\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\bE\u0010\u0006\u001a\u0004\bF\u0010\bR\u001d\u0010H\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\bG\u0010\u000b\u001a\u0004\bH\u0010\fR\u001d\u0010D\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\bH\u0010\u000b\u001a\u0004\bE\u0010\fR\u001d\u0010G\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\bF\u0010\u000b\u001a\u0004\bG\u0010\fR\u001a\u0010F\u001a\u00020\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\bI\u0010\u0011\u001a\u0004\bD\u0010\u0012R\u001a\u0010I\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\bJ\u0010\u0006\u001a\u0004\bK\u0010\bR\u001d\u0010K\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\bL\u0010\u000b\u001a\u0004\bM\u0010\fR\u001d\u0010M\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\bM\u0010\u000b\u001a\u0004\bI\u0010\fR\u001d\u0010J\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\bK\u0010\u000b\u001a\u0004\bJ\u0010\fR\u001a\u0010L\u001a\u00020\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\bN\u0010\u0011\u001a\u0004\bL\u0010\u0012R\u001a\u0010N\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\bO\u0010\u0006\u001a\u0004\bP\u0010\bR\u001d\u0010P\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\bQ\u0010\u000b\u001a\u0004\bR\u0010\fR\u001d\u0010O\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\bP\u0010\u000b\u001a\u0004\bN\u0010\fR\u001d\u0010R\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\bR\u0010\u000b\u001a\u0004\bQ\u0010\fR\u001a\u0010Q\u001a\u00020\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\bS\u0010\u0011\u001a\u0004\bO\u0010\u0012R\u001a\u0010U\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\bT\u0010\u0006\u001a\u0004\bS\u0010\bR\u001d\u0010T\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\bV\u0010\u000b\u001a\u0004\bW\u0010\fR\u001d\u0010V\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\bW\u0010\u000b\u001a\u0004\bV\u0010\fR\u001d\u0010S\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\bU\u0010\u000b\u001a\u0004\bU\u0010\fR\u001a\u0010W\u001a\u00020\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\bX\u0010\u0011\u001a\u0004\bT\u0010\u0012\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material3/tokens/TypeScaleTokens;", "", "<init>", "()V", "Landroidx/compose/ui/text/font/GenericFontFamily;", "IsEnabledMessage", "Landroidx/compose/ui/text/font/GenericFontFamily;", "ColorUtils", "()Landroidx/compose/ui/text/font/GenericFontFamily;", "Landroidx/compose/ui/unit/TextUnit;", "ColorUtilsCompanion", "J", "()J", "FlutterError", "IsEnabledMessageCompanion", "Landroidx/compose/ui/text/font/FontWeight;", "ToggleMessage", "Landroidx/compose/ui/text/font/FontWeight;", "()Landroidx/compose/ui/text/font/FontWeight;", "ToggleMessageCompanion", "Messages_gKt", "WakelockPlusApiCompanion", "WakelockPlusApi", "ArtificialStackFrames", "WakelockPlusApiCodec", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCompanionExternalSyntheticLambda1", "_CREATION", "ICustomTabsCallback", "CoroutineDebuggingKt", "_BOUNDARY", "ICustomTabsCallbackDefault", "ICustomTabsServiceDefault", "ICustomTabsCallbackStub", "ICustomTabsCallbackStubProxy", "ICustomTabsCallback_Parcel", "ICustomTabsService", "ICustomTabsServiceStubProxy", "IEngagementSignalsCallback", "ICustomTabsService_Parcel", "IEngagementSignalsCallbackDefault", "ICustomTabsServiceStub", "IEngagementSignalsCallback_Parcel", "IPostMessageService", "IEngagementSignalsCallbackStubProxy", "IEngagementSignalsCallbackStub", "IPostMessageServiceDefault", "IPostMessageServiceStubProxy", "IPostMessageService_Parcel", "ITrustedWebActivityCallback", "ITrustedWebActivityCallbackDefault", "IPostMessageServiceStub", "ITrustedWebActivityCallback_Parcel", "ITrustedWebActivityService", "ITrustedWebActivityCallbackStub", "ITrustedWebActivityCallbackStubProxy", "ITrustedWebActivityServiceDefault", "ITrustedWebActivityServiceStub", "ITrustedWebActivityServiceStubProxy", "INotificationSideChannelDefault", "ITrustedWebActivityService_Parcel", "INotificationSideChannel", "read", "INotificationSideChannelStubProxy", "RemoteActionCompatParcelizer", "INotificationSideChannel_Parcel", "INotificationSideChannelStub", "AudioAttributesImplApi26Parcelizer", "IconCompatParcelizer", "write", "AudioAttributesCompatParcelizer", "AudioAttributesImplApi21Parcelizer", "MediaBrowserCompatConnectionCallback", "MediaBrowserCompatCallbackHandler", "MediaBrowserCompatApi21Impl", "MediaBrowserCompat", "AudioAttributesImplBaseParcelizer", "MediaBrowserCompatCustomActionResultReceiver", "MediaBrowserCompatConnectionCallbackConnectionCallbackInternal", "MediaBrowserCompatConnectionCallbackConnectionCallbackApi21", "MediaBrowserCompatItemCallback", "MediaBrowserCompatCustomActionCallback", "MediaBrowserCompatMediaBrowserImplApi211", "MediaBrowserCompatItemCallbackItemCallbackApi23", "MediaBrowserCompatMediaBrowserImpl", "MediaBrowserCompatItemReceiver", "MediaBrowserCompatMediaBrowserImplApi21", "MediaBrowserCompatMediaBrowserImplApi212"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TypeScaleTokens {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private static final FontWeight Messages_gKt;

    /* JADX INFO: renamed from: AudioAttributesCompatParcelizer, reason: from kotlin metadata */
    private static final long AudioAttributesImplApi21Parcelizer;

    /* JADX INFO: renamed from: AudioAttributesImplApi21Parcelizer, reason: from kotlin metadata */
    private static final long AudioAttributesImplApi26Parcelizer;

    /* JADX INFO: renamed from: AudioAttributesImplApi26Parcelizer, reason: from kotlin metadata */
    private static final FontWeight INotificationSideChannel_Parcel;
    private static final long AudioAttributesImplBaseParcelizer;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private static final long FlutterError;
    private static final long ColorUtilsCompanion;
    private static final long CoroutineDebuggingKt;
    private static final GenericFontFamily ICustomTabsCallback;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private static final long _CREATION;
    private static final GenericFontFamily ICustomTabsCallbackStub;
    private static final long ICustomTabsCallbackStubProxy;
    private static final long ICustomTabsCallback_Parcel;

    /* JADX INFO: renamed from: ICustomTabsService, reason: from kotlin metadata */
    private static final long ICustomTabsServiceDefault;

    /* JADX INFO: renamed from: ICustomTabsServiceDefault, reason: from kotlin metadata */
    private static final FontWeight _BOUNDARY;
    private static final long ICustomTabsServiceStub;

    /* JADX INFO: renamed from: ICustomTabsServiceStubProxy, reason: from kotlin metadata */
    private static final FontWeight ICustomTabsService;
    private static final long ICustomTabsService_Parcel;
    private static final GenericFontFamily IEngagementSignalsCallback;
    private static final long IEngagementSignalsCallbackDefault;
    private static final long IEngagementSignalsCallbackStub;

    /* JADX INFO: renamed from: IEngagementSignalsCallbackStubProxy, reason: from kotlin metadata */
    private static final long IEngagementSignalsCallback_Parcel;

    /* JADX INFO: renamed from: IEngagementSignalsCallback_Parcel, reason: from kotlin metadata */
    private static final FontWeight ICustomTabsServiceStubProxy;
    public static final TypeScaleTokens INSTANCE = new TypeScaleTokens();

    /* JADX INFO: renamed from: INotificationSideChannel, reason: from kotlin metadata */
    private static final long ITrustedWebActivityService_Parcel;

    /* JADX INFO: renamed from: INotificationSideChannelDefault, reason: from kotlin metadata */
    private static final long ITrustedWebActivityServiceStubProxy;

    /* JADX INFO: renamed from: INotificationSideChannelStub, reason: from kotlin metadata */
    private static final long read;

    /* JADX INFO: renamed from: INotificationSideChannelStubProxy, reason: from kotlin metadata */
    private static final GenericFontFamily RemoteActionCompatParcelizer;

    /* JADX INFO: renamed from: INotificationSideChannel_Parcel, reason: from kotlin metadata */
    private static final long INotificationSideChannelStub;
    private static final GenericFontFamily IPostMessageService;
    private static final long IPostMessageServiceDefault;

    /* JADX INFO: renamed from: IPostMessageServiceStub, reason: from kotlin metadata */
    private static final long IPostMessageService_Parcel;

    /* JADX INFO: renamed from: IPostMessageServiceStubProxy, reason: from kotlin metadata */
    private static final FontWeight IEngagementSignalsCallbackStubProxy;

    /* JADX INFO: renamed from: IPostMessageService_Parcel, reason: from kotlin metadata */
    private static final GenericFontFamily ITrustedWebActivityCallbackDefault;

    /* JADX INFO: renamed from: ITrustedWebActivityCallback, reason: from kotlin metadata */
    private static final long IPostMessageServiceStubProxy;

    /* JADX INFO: renamed from: ITrustedWebActivityCallbackDefault, reason: from kotlin metadata */
    private static final long ITrustedWebActivityCallback;

    /* JADX INFO: renamed from: ITrustedWebActivityCallbackStub, reason: from kotlin metadata */
    private static final long ITrustedWebActivityServiceDefault;

    /* JADX INFO: renamed from: ITrustedWebActivityCallbackStubProxy, reason: from kotlin metadata */
    private static final long ITrustedWebActivityService;

    /* JADX INFO: renamed from: ITrustedWebActivityCallback_Parcel, reason: from kotlin metadata */
    private static final FontWeight IPostMessageServiceStub;

    /* JADX INFO: renamed from: ITrustedWebActivityService, reason: from kotlin metadata */
    private static final GenericFontFamily ITrustedWebActivityCallbackStubProxy;

    /* JADX INFO: renamed from: ITrustedWebActivityServiceDefault, reason: from kotlin metadata */
    private static final long ITrustedWebActivityCallback_Parcel;

    /* JADX INFO: renamed from: ITrustedWebActivityServiceStub, reason: from kotlin metadata */
    private static final FontWeight ITrustedWebActivityCallbackStub;

    /* JADX INFO: renamed from: ITrustedWebActivityServiceStubProxy, reason: from kotlin metadata */
    private static final GenericFontFamily INotificationSideChannelDefault;

    /* JADX INFO: renamed from: ITrustedWebActivityService_Parcel, reason: from kotlin metadata */
    private static final long ITrustedWebActivityServiceStub;
    private static final GenericFontFamily IconCompatParcelizer;
    private static final GenericFontFamily IsEnabledMessage;
    private static final long IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: MediaBrowserCompat, reason: from kotlin metadata */
    private static final long MediaBrowserCompatApi21Impl;

    /* JADX INFO: renamed from: MediaBrowserCompatApi21Impl, reason: from kotlin metadata */
    private static final long MediaBrowserCompatCallbackHandler;

    /* JADX INFO: renamed from: MediaBrowserCompatCallbackHandler, reason: from kotlin metadata */
    private static final GenericFontFamily MediaBrowserCompatConnectionCallback;

    /* JADX INFO: renamed from: MediaBrowserCompatConnectionCallback, reason: from kotlin metadata */
    private static final FontWeight write;

    /* JADX INFO: renamed from: MediaBrowserCompatConnectionCallbackConnectionCallbackApi21, reason: from kotlin metadata */
    private static final long MediaBrowserCompatConnectionCallbackConnectionCallbackInternal;

    /* JADX INFO: renamed from: MediaBrowserCompatConnectionCallbackConnectionCallbackInternal, reason: from kotlin metadata */
    private static final GenericFontFamily MediaBrowserCompatCustomActionResultReceiver;
    private static final long MediaBrowserCompatCustomActionCallback;

    /* JADX INFO: renamed from: MediaBrowserCompatCustomActionResultReceiver, reason: from kotlin metadata */
    private static final FontWeight MediaBrowserCompat;

    /* JADX INFO: renamed from: MediaBrowserCompatItemCallback, reason: from kotlin metadata */
    private static final long MediaBrowserCompatConnectionCallbackConnectionCallbackApi21;

    /* JADX INFO: renamed from: MediaBrowserCompatItemCallbackItemCallbackApi23, reason: from kotlin metadata */
    private static final GenericFontFamily MediaBrowserCompatMediaBrowserImpl;

    /* JADX INFO: renamed from: MediaBrowserCompatItemReceiver, reason: from kotlin metadata */
    private static final long MediaBrowserCompatItemCallbackItemCallbackApi23;

    /* JADX INFO: renamed from: MediaBrowserCompatMediaBrowserImpl, reason: from kotlin metadata */
    private static final long MediaBrowserCompatMediaBrowserImplApi211;

    /* JADX INFO: renamed from: MediaBrowserCompatMediaBrowserImplApi21, reason: from kotlin metadata */
    private static final long MediaBrowserCompatItemReceiver;

    /* JADX INFO: renamed from: MediaBrowserCompatMediaBrowserImplApi211, reason: from kotlin metadata */
    private static final FontWeight MediaBrowserCompatItemCallback;

    /* JADX INFO: renamed from: MediaBrowserCompatMediaBrowserImplApi212, reason: from kotlin metadata */
    private static final FontWeight MediaBrowserCompatMediaBrowserImplApi21;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private static final long WakelockPlusApi;

    /* JADX INFO: renamed from: RemoteActionCompatParcelizer, reason: from kotlin metadata */
    private static final long INotificationSideChannelStubProxy;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private static final FontWeight ColorUtils;
    private static final GenericFontFamily ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private static final long ToggleMessage;
    private static final GenericFontFamily WakelockPlusApiCodec;
    private static final long WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private static final long WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private static final long ArtificialStackFrames;
    private static final long WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private static final long ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private static final FontWeight WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: read, reason: from kotlin metadata */
    private static final FontWeight INotificationSideChannel;

    /* JADX INFO: renamed from: write, reason: from kotlin metadata */
    private static final long AudioAttributesCompatParcelizer;

    private TypeScaleTokens() {
    }

    static {
        TypefaceTokens typefaceTokens = TypefaceTokens.INSTANCE;
        IsEnabledMessage = TypefaceTokens.IsEnabledMessageCompanion();
        ColorUtilsCompanion = TextUnitKt.ColorUtils(24.0d);
        FlutterError = TextUnitKt.ColorUtilsCompanion(16);
        IsEnabledMessageCompanion = TextUnitKt.ColorUtils(0.5d);
        TypefaceTokens typefaceTokens2 = TypefaceTokens.INSTANCE;
        ColorUtils = TypefaceTokens.ColorUtils();
        TypefaceTokens typefaceTokens3 = TypefaceTokens.INSTANCE;
        ToggleMessageCompanion = TypefaceTokens.IsEnabledMessageCompanion();
        WakelockPlusApiCompanion = TextUnitKt.ColorUtils(20.0d);
        WakelockPlusApi = TextUnitKt.ColorUtilsCompanion(14);
        ToggleMessage = TextUnitKt.ColorUtils(0.2d);
        TypefaceTokens typefaceTokens4 = TypefaceTokens.INSTANCE;
        Messages_gKt = TypefaceTokens.ColorUtils();
        TypefaceTokens typefaceTokens5 = TypefaceTokens.INSTANCE;
        WakelockPlusApiCodec = TypefaceTokens.IsEnabledMessageCompanion();
        WakelockPlusApiCompanionExternalSyntheticLambda1 = TextUnitKt.ColorUtils(16.0d);
        WakelockPlusApiCompanioncodec2 = TextUnitKt.ColorUtilsCompanion(12);
        ArtificialStackFrames = TextUnitKt.ColorUtils(0.4d);
        TypefaceTokens typefaceTokens6 = TypefaceTokens.INSTANCE;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = TypefaceTokens.ColorUtils();
        TypefaceTokens typefaceTokens7 = TypefaceTokens.INSTANCE;
        ICustomTabsCallback = TypefaceTokens.FlutterError();
        ICustomTabsCallbackDefault = TextUnitKt.ColorUtils(64.0d);
        CoroutineDebuggingKt = TextUnitKt.ColorUtilsCompanion(57);
        long jColorUtils = TextUnitKt.ColorUtils(0.2d);
        TextUnitKt.FlutterError(jColorUtils);
        _CREATION = TextUnitKt.FlutterError(TextUnit.FlutterError(jColorUtils), -TextUnit.IsEnabledMessage(jColorUtils));
        TypefaceTokens typefaceTokens8 = TypefaceTokens.INSTANCE;
        _BOUNDARY = TypefaceTokens.ColorUtils();
        TypefaceTokens typefaceTokens9 = TypefaceTokens.INSTANCE;
        ICustomTabsCallbackStub = TypefaceTokens.FlutterError();
        ICustomTabsCallback_Parcel = TextUnitKt.ColorUtils(52.0d);
        ICustomTabsCallbackStubProxy = TextUnitKt.ColorUtilsCompanion(45);
        ICustomTabsServiceDefault = TextUnitKt.ColorUtils(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        TypefaceTokens typefaceTokens10 = TypefaceTokens.INSTANCE;
        ICustomTabsService = TypefaceTokens.ColorUtils();
        TypefaceTokens typefaceTokens11 = TypefaceTokens.INSTANCE;
        IEngagementSignalsCallback = TypefaceTokens.FlutterError();
        ICustomTabsService_Parcel = TextUnitKt.ColorUtils(44.0d);
        ICustomTabsServiceStub = TextUnitKt.ColorUtilsCompanion(36);
        IEngagementSignalsCallbackDefault = TextUnitKt.ColorUtils(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        TypefaceTokens typefaceTokens12 = TypefaceTokens.INSTANCE;
        ICustomTabsServiceStubProxy = TypefaceTokens.ColorUtils();
        TypefaceTokens typefaceTokens13 = TypefaceTokens.INSTANCE;
        IPostMessageService = TypefaceTokens.FlutterError();
        IEngagementSignalsCallback_Parcel = TextUnitKt.ColorUtils(40.0d);
        IEngagementSignalsCallbackStub = TextUnitKt.ColorUtilsCompanion(32);
        IPostMessageServiceDefault = TextUnitKt.ColorUtils(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        TypefaceTokens typefaceTokens14 = TypefaceTokens.INSTANCE;
        IEngagementSignalsCallbackStubProxy = TypefaceTokens.ColorUtils();
        TypefaceTokens typefaceTokens15 = TypefaceTokens.INSTANCE;
        ITrustedWebActivityCallbackDefault = TypefaceTokens.FlutterError();
        IPostMessageServiceStubProxy = TextUnitKt.ColorUtils(36.0d);
        ITrustedWebActivityCallback = TextUnitKt.ColorUtilsCompanion(28);
        IPostMessageService_Parcel = TextUnitKt.ColorUtils(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        TypefaceTokens typefaceTokens16 = TypefaceTokens.INSTANCE;
        IPostMessageServiceStub = TypefaceTokens.ColorUtils();
        TypefaceTokens typefaceTokens17 = TypefaceTokens.INSTANCE;
        ITrustedWebActivityCallbackStubProxy = TypefaceTokens.FlutterError();
        ITrustedWebActivityCallback_Parcel = TextUnitKt.ColorUtils(32.0d);
        ITrustedWebActivityServiceDefault = TextUnitKt.ColorUtilsCompanion(24);
        ITrustedWebActivityService = TextUnitKt.ColorUtils(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        TypefaceTokens typefaceTokens18 = TypefaceTokens.INSTANCE;
        ITrustedWebActivityCallbackStub = TypefaceTokens.ColorUtils();
        TypefaceTokens typefaceTokens19 = TypefaceTokens.INSTANCE;
        INotificationSideChannelDefault = TypefaceTokens.IsEnabledMessageCompanion();
        ITrustedWebActivityServiceStubProxy = TextUnitKt.ColorUtils(20.0d);
        ITrustedWebActivityService_Parcel = TextUnitKt.ColorUtilsCompanion(14);
        ITrustedWebActivityServiceStub = TextUnitKt.ColorUtils(0.1d);
        TypefaceTokens typefaceTokens20 = TypefaceTokens.INSTANCE;
        INotificationSideChannel = TypefaceTokens.IsEnabledMessage();
        TypefaceTokens typefaceTokens21 = TypefaceTokens.INSTANCE;
        RemoteActionCompatParcelizer = TypefaceTokens.IsEnabledMessageCompanion();
        INotificationSideChannelStub = TextUnitKt.ColorUtils(16.0d);
        INotificationSideChannelStubProxy = TextUnitKt.ColorUtilsCompanion(12);
        read = TextUnitKt.ColorUtils(0.5d);
        TypefaceTokens typefaceTokens22 = TypefaceTokens.INSTANCE;
        INotificationSideChannel_Parcel = TypefaceTokens.IsEnabledMessage();
        TypefaceTokens typefaceTokens23 = TypefaceTokens.INSTANCE;
        IconCompatParcelizer = TypefaceTokens.IsEnabledMessageCompanion();
        AudioAttributesImplApi21Parcelizer = TextUnitKt.ColorUtils(16.0d);
        AudioAttributesImplApi26Parcelizer = TextUnitKt.ColorUtilsCompanion(11);
        AudioAttributesCompatParcelizer = TextUnitKt.ColorUtils(0.5d);
        TypefaceTokens typefaceTokens24 = TypefaceTokens.INSTANCE;
        write = TypefaceTokens.IsEnabledMessage();
        TypefaceTokens typefaceTokens25 = TypefaceTokens.INSTANCE;
        MediaBrowserCompatConnectionCallback = TypefaceTokens.FlutterError();
        MediaBrowserCompatApi21Impl = TextUnitKt.ColorUtils(28.0d);
        AudioAttributesImplBaseParcelizer = TextUnitKt.ColorUtilsCompanion(22);
        MediaBrowserCompatCallbackHandler = TextUnitKt.ColorUtils(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        TypefaceTokens typefaceTokens26 = TypefaceTokens.INSTANCE;
        MediaBrowserCompat = TypefaceTokens.ColorUtils();
        TypefaceTokens typefaceTokens27 = TypefaceTokens.INSTANCE;
        MediaBrowserCompatCustomActionResultReceiver = TypefaceTokens.IsEnabledMessageCompanion();
        MediaBrowserCompatConnectionCallbackConnectionCallbackApi21 = TextUnitKt.ColorUtils(24.0d);
        MediaBrowserCompatConnectionCallbackConnectionCallbackInternal = TextUnitKt.ColorUtilsCompanion(16);
        MediaBrowserCompatCustomActionCallback = TextUnitKt.ColorUtils(0.2d);
        TypefaceTokens typefaceTokens28 = TypefaceTokens.INSTANCE;
        MediaBrowserCompatItemCallback = TypefaceTokens.IsEnabledMessage();
        TypefaceTokens typefaceTokens29 = TypefaceTokens.INSTANCE;
        MediaBrowserCompatMediaBrowserImpl = TypefaceTokens.IsEnabledMessageCompanion();
        MediaBrowserCompatItemCallbackItemCallbackApi23 = TextUnitKt.ColorUtils(20.0d);
        MediaBrowserCompatItemReceiver = TextUnitKt.ColorUtilsCompanion(14);
        MediaBrowserCompatMediaBrowserImplApi211 = TextUnitKt.ColorUtils(0.1d);
        TypefaceTokens typefaceTokens30 = TypefaceTokens.INSTANCE;
        MediaBrowserCompatMediaBrowserImplApi21 = TypefaceTokens.IsEnabledMessage();
    }

    public static FontWeight MediaBrowserCompatItemCallbackItemCallbackApi23() {
        return MediaBrowserCompatMediaBrowserImplApi21;
    }

    public static long MediaBrowserCompatMediaBrowserImpl() {
        return MediaBrowserCompatMediaBrowserImplApi211;
    }

    public static long MediaBrowserCompatItemReceiver() {
        return MediaBrowserCompatItemReceiver;
    }

    public static long MediaBrowserCompatMediaBrowserImplApi21() {
        return MediaBrowserCompatItemCallbackItemCallbackApi23;
    }

    public static GenericFontFamily MediaBrowserCompatMediaBrowserImplApi211() {
        return MediaBrowserCompatMediaBrowserImpl;
    }

    public static FontWeight MediaBrowserCompatConnectionCallbackConnectionCallbackInternal() {
        return MediaBrowserCompatItemCallback;
    }

    public static long MediaBrowserCompatItemCallback() {
        return MediaBrowserCompatCustomActionCallback;
    }

    public static long MediaBrowserCompatCustomActionResultReceiver() {
        return MediaBrowserCompatConnectionCallbackConnectionCallbackInternal;
    }

    public static long MediaBrowserCompatCustomActionCallback() {
        return MediaBrowserCompatConnectionCallbackConnectionCallbackApi21;
    }

    public static GenericFontFamily MediaBrowserCompatConnectionCallbackConnectionCallbackApi21() {
        return MediaBrowserCompatCustomActionResultReceiver;
    }

    public static FontWeight MediaBrowserCompat() {
        return MediaBrowserCompat;
    }

    public static long MediaBrowserCompatCallbackHandler() {
        return MediaBrowserCompatCallbackHandler;
    }

    public static long MediaBrowserCompatConnectionCallback() {
        return AudioAttributesImplBaseParcelizer;
    }

    public static long AudioAttributesImplBaseParcelizer() {
        return MediaBrowserCompatApi21Impl;
    }

    public static GenericFontFamily MediaBrowserCompatApi21Impl() {
        return MediaBrowserCompatConnectionCallback;
    }

    public static FontWeight AudioAttributesImplApi26Parcelizer() {
        return write;
    }

    public static long AudioAttributesCompatParcelizer() {
        return AudioAttributesCompatParcelizer;
    }

    public static long IconCompatParcelizer() {
        return AudioAttributesImplApi26Parcelizer;
    }

    public static long AudioAttributesImplApi21Parcelizer() {
        return AudioAttributesImplApi21Parcelizer;
    }

    public static GenericFontFamily write() {
        return IconCompatParcelizer;
    }

    public static FontWeight INotificationSideChannel_Parcel() {
        return INotificationSideChannel_Parcel;
    }

    public static long INotificationSideChannelStubProxy() {
        return read;
    }

    public static long RemoteActionCompatParcelizer() {
        return INotificationSideChannelStubProxy;
    }

    public static long INotificationSideChannelStub() {
        return INotificationSideChannelStub;
    }

    public static GenericFontFamily read() {
        return RemoteActionCompatParcelizer;
    }

    public static FontWeight ITrustedWebActivityServiceStub() {
        return INotificationSideChannel;
    }

    public static long ITrustedWebActivityServiceStubProxy() {
        return ITrustedWebActivityServiceStub;
    }

    public static long INotificationSideChannel() {
        return ITrustedWebActivityService_Parcel;
    }

    public static long ITrustedWebActivityService_Parcel() {
        return ITrustedWebActivityServiceStubProxy;
    }

    public static GenericFontFamily INotificationSideChannelDefault() {
        return INotificationSideChannelDefault;
    }

    public static FontWeight ITrustedWebActivityCallback_Parcel() {
        return ITrustedWebActivityCallbackStub;
    }

    public static long ITrustedWebActivityServiceDefault() {
        return ITrustedWebActivityService;
    }

    public static long ITrustedWebActivityCallbackStubProxy() {
        return ITrustedWebActivityServiceDefault;
    }

    public static long ITrustedWebActivityService() {
        return ITrustedWebActivityCallback_Parcel;
    }

    public static GenericFontFamily ITrustedWebActivityCallbackStub() {
        return ITrustedWebActivityCallbackStubProxy;
    }

    public static FontWeight IPostMessageServiceStub() {
        return IPostMessageServiceStub;
    }

    public static long IPostMessageService_Parcel() {
        return IPostMessageService_Parcel;
    }

    public static long IPostMessageServiceStubProxy() {
        return ITrustedWebActivityCallback;
    }

    public static long ITrustedWebActivityCallbackDefault() {
        return IPostMessageServiceStubProxy;
    }

    public static GenericFontFamily ITrustedWebActivityCallback() {
        return ITrustedWebActivityCallbackDefault;
    }

    public static FontWeight IPostMessageServiceDefault() {
        return IEngagementSignalsCallbackStubProxy;
    }

    public static long IEngagementSignalsCallback_Parcel() {
        return IPostMessageServiceDefault;
    }

    public static long IEngagementSignalsCallbackStubProxy() {
        return IEngagementSignalsCallbackStub;
    }

    public static long IEngagementSignalsCallbackStub() {
        return IEngagementSignalsCallback_Parcel;
    }

    public static GenericFontFamily IPostMessageService() {
        return IPostMessageService;
    }

    public static FontWeight ICustomTabsService_Parcel() {
        return ICustomTabsServiceStubProxy;
    }

    public static long IEngagementSignalsCallback() {
        return IEngagementSignalsCallbackDefault;
    }

    public static long ICustomTabsServiceStub() {
        return ICustomTabsServiceStub;
    }

    public static long IEngagementSignalsCallbackDefault() {
        return ICustomTabsService_Parcel;
    }

    public static GenericFontFamily ICustomTabsServiceStubProxy() {
        return IEngagementSignalsCallback;
    }

    public static FontWeight ICustomTabsCallback_Parcel() {
        return ICustomTabsService;
    }

    public static long ICustomTabsService() {
        return ICustomTabsServiceDefault;
    }

    public static long ICustomTabsCallbackStub() {
        return ICustomTabsCallbackStubProxy;
    }

    public static long ICustomTabsServiceDefault() {
        return ICustomTabsCallback_Parcel;
    }

    public static GenericFontFamily ICustomTabsCallbackStubProxy() {
        return ICustomTabsCallbackStub;
    }

    public static FontWeight _BOUNDARY() {
        return _BOUNDARY;
    }

    public static long ICustomTabsCallbackDefault() {
        return _CREATION;
    }

    public static long _CREATION() {
        return CoroutineDebuggingKt;
    }

    public static long ICustomTabsCallback() {
        return ICustomTabsCallbackDefault;
    }

    public static GenericFontFamily CoroutineDebuggingKt() {
        return ICustomTabsCallback;
    }

    public static FontWeight WakelockPlusApiCodec() {
        return WakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    public static long WakelockPlusApiCompanionExternalSyntheticLambda0() {
        return ArtificialStackFrames;
    }

    public static long ArtificialStackFrames() {
        return WakelockPlusApiCompanioncodec2;
    }

    public static long WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    public static GenericFontFamily WakelockPlusApiCompanioncodec2() {
        return WakelockPlusApiCodec;
    }

    public static FontWeight ToggleMessageCompanion() {
        return Messages_gKt;
    }

    public static long WakelockPlusApi() {
        return ToggleMessage;
    }

    public static long WakelockPlusApiCompanion() {
        return WakelockPlusApi;
    }

    public static long ToggleMessage() {
        return WakelockPlusApiCompanion;
    }

    public static GenericFontFamily Messages_gKt() {
        return ToggleMessageCompanion;
    }

    public static FontWeight FlutterError() {
        return ColorUtils;
    }

    public static long IsEnabledMessageCompanion() {
        return IsEnabledMessageCompanion;
    }

    public static long ColorUtilsCompanion() {
        return FlutterError;
    }

    public static long IsEnabledMessage() {
        return ColorUtilsCompanion;
    }

    public static GenericFontFamily ColorUtils() {
        return IsEnabledMessage;
    }
}
