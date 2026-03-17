package androidx.compose.foundation.text;

import androidx.compose.ui.input.key.Key_androidKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\u00020\u00048\u0007ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u001d\u0010\n\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\u0007R\u001d\u0010\u000b\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\b\u0010\u0006\u001a\u0004\b\t\u0010\u0007R\u001d\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\b\u0010\u0007R\u001d\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\u000b\u0010\u0007R\u001d\u0010\f\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\u0007R\u001d\u0010\u000e\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0010\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0010\u0010\u0007R\u001d\u0010\u000f\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\f\u0010\u0007R\u001d\u0010\r\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\r\u0010\u0007R\u001d\u0010\u0011\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0012\u0010\u0006\u001a\u0004\b\u0013\u0010\u0007R\u001d\u0010\u0013\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0012\u0010\u0007R\u001d\u0010\u0015\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0011\u0010\u0007R\u001d\u0010\u0012\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0015\u0010\u0007R\u001d\u0010\u0014\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0014\u0010\u0007R\u001d\u0010\u0019\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\u0007R\u001d\u0010\u001a\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u0016\u0010\u0007R\u001d\u0010\u0018\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u001a\u0010\u0006\u001a\u0004\b\u001a\u0010\u0007R\u001d\u0010\u0016\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0018\u0010\u0006\u001a\u0004\b\u0017\u0010\u0007R\u001d\u0010\u0017\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u0019\u0010\u0007R\u001d\u0010\u001b\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u001c\u0010\u0006\u001a\u0004\b\u001d\u0010\u0007R\u001d\u0010\u001c\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u001e\u0010\u0006\u001a\u0004\b\u001b\u0010\u0007R\u001d\u0010\u001f\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u001d\u0010\u0006\u001a\u0004\b\u001e\u0010\u0007R\u001d\u0010\u001d\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u001f\u0010\u0006\u001a\u0004\b\u001c\u0010\u0007\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/text/MappedKeys;", "", "<init>", "()V", "Landroidx/compose/ui/input/key/Key;", "IsEnabledMessageCompanion", "J", "()J", "ColorUtilsCompanion", "ColorUtils", "IsEnabledMessage", "FlutterError", "WakelockPlusApiCompanion", "ToggleMessageCompanion", "Messages_gKt", "WakelockPlusApi", "ToggleMessage", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCodec", "WakelockPlusApiCompanioncodec2", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda1", "ICustomTabsCallbackDefault", "ICustomTabsCallback", "_BOUNDARY", "CoroutineDebuggingKt", "_CREATION", "ICustomTabsServiceDefault", "ICustomTabsCallback_Parcel", "ICustomTabsCallbackStub", "ICustomTabsService", "ICustomTabsCallbackStubProxy"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MappedKeys {
    public static final MappedKeys INSTANCE = new MappedKeys();

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private static final long ColorUtilsCompanion = Key_androidKt.IsEnabledMessageCompanion(29);

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private static final long ColorUtils = Key_androidKt.IsEnabledMessageCompanion(31);

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private static final long WakelockPlusApiCompanionExternalSyntheticLambda1 = Key_androidKt.IsEnabledMessageCompanion(36);

    /* JADX INFO: renamed from: ICustomTabsCallback_Parcel, reason: from kotlin metadata */
    private static final long ICustomTabsServiceDefault = Key_androidKt.IsEnabledMessageCompanion(50);

    /* JADX INFO: renamed from: ICustomTabsCallbackStub, reason: from kotlin metadata */
    private static final long ICustomTabsCallbackStubProxy = Key_androidKt.IsEnabledMessageCompanion(53);

    /* JADX INFO: renamed from: ICustomTabsService, reason: from kotlin metadata */
    private static final long ICustomTabsCallback_Parcel = Key_androidKt.IsEnabledMessageCompanion(52);

    /* JADX INFO: renamed from: ICustomTabsCallbackStubProxy, reason: from kotlin metadata */
    private static final long ICustomTabsCallbackStub = Key_androidKt.IsEnabledMessageCompanion(54);

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private static final long IsEnabledMessage = Key_androidKt.IsEnabledMessageCompanion(73);

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private static final long WakelockPlusApi = Key_androidKt.IsEnabledMessageCompanion(21);

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private static final long ToggleMessageCompanion = Key_androidKt.IsEnabledMessageCompanion(22);

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private static final long WakelockPlusApiCompanionExternalSyntheticLambda0 = Key_androidKt.IsEnabledMessageCompanion(19);
    private static final long ToggleMessage = Key_androidKt.IsEnabledMessageCompanion(20);

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private static final long _BOUNDARY = Key_androidKt.IsEnabledMessageCompanion(92);

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private static final long _CREATION = Key_androidKt.IsEnabledMessageCompanion(93);

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private static final long CoroutineDebuggingKt = Key_androidKt.IsEnabledMessageCompanion(122);

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private static final long ArtificialStackFrames = Key_androidKt.IsEnabledMessageCompanion(123);

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private static final long WakelockPlusApiCodec = Key_androidKt.IsEnabledMessageCompanion(124);
    private static final long WakelockPlusApiCompanioncodec2 = Key_androidKt.IsEnabledMessageCompanion(66);

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private static final long FlutterError = Key_androidKt.IsEnabledMessageCompanion(67);

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private static final long Messages_gKt = Key_androidKt.IsEnabledMessageCompanion(112);

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private static final long ICustomTabsCallbackDefault = Key_androidKt.IsEnabledMessageCompanion(279);

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private static final long WakelockPlusApiCompanion = Key_androidKt.IsEnabledMessageCompanion(277);

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private static final long IsEnabledMessageCompanion = Key_androidKt.IsEnabledMessageCompanion(278);

    /* JADX INFO: renamed from: ICustomTabsServiceDefault, reason: from kotlin metadata */
    private static final long ICustomTabsCallback = Key_androidKt.IsEnabledMessageCompanion(61);

    private MappedKeys() {
    }

    public static long ICustomTabsCallback_Parcel() {
        return ICustomTabsCallbackStub;
    }

    public static long ICustomTabsService() {
        return ICustomTabsCallbackStubProxy;
    }

    public static long ICustomTabsServiceDefault() {
        return ICustomTabsCallback_Parcel;
    }

    public static long ICustomTabsCallbackStub() {
        return ICustomTabsServiceDefault;
    }

    public static long CoroutineDebuggingKt() {
        return ICustomTabsCallback;
    }

    public static long ICustomTabsCallback() {
        return ICustomTabsCallbackDefault;
    }

    public static long _CREATION() {
        return _BOUNDARY;
    }

    public static long ICustomTabsCallbackDefault() {
        return _CREATION;
    }

    public static long _BOUNDARY() {
        return CoroutineDebuggingKt;
    }

    public static long ArtificialStackFrames() {
        return ArtificialStackFrames;
    }

    public static long WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return WakelockPlusApiCodec;
    }

    public static long WakelockPlusApiCompanionExternalSyntheticLambda0() {
        return WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    public static long WakelockPlusApiCodec() {
        return WakelockPlusApiCompanioncodec2;
    }

    public static long WakelockPlusApiCompanioncodec2() {
        return WakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    public static long ToggleMessageCompanion() {
        return ToggleMessageCompanion;
    }

    public static long WakelockPlusApiCompanion() {
        return WakelockPlusApi;
    }

    public static long ToggleMessage() {
        return ToggleMessage;
    }

    public static long WakelockPlusApi() {
        return Messages_gKt;
    }

    public static long Messages_gKt() {
        return WakelockPlusApiCompanion;
    }

    public static long FlutterError() {
        return IsEnabledMessageCompanion;
    }

    public static long ColorUtilsCompanion() {
        return ColorUtils;
    }

    public static long ColorUtils() {
        return FlutterError;
    }

    public static long IsEnabledMessage() {
        return IsEnabledMessage;
    }

    public static long IsEnabledMessageCompanion() {
        return ColorUtilsCompanion;
    }
}
