package androidx.compose.foundation.text;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000b\n\u0002\b6\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\n\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\bj\u0002\b\u001dj\u0002\b\nj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8"}, d2 = {"Landroidx/compose/foundation/text/KeyCommand;", "", "", "p0", "<init>", "(Ljava/lang/String;IZ)V", "ITrustedWebActivityServiceStub", "Z", "IsEnabledMessageCompanion", "()Z", "FlutterError", "WakelockPlusApiCompanionExternalSyntheticLambda0", "IEngagementSignalsCallbackDefault", "ICustomTabsService_Parcel", "WakelockPlusApiCompanioncodec2", "ICustomTabsCallbackStub", "ICustomTabsService", "_CREATION", "ICustomTabsCallback", "CoroutineDebuggingKt", "ICustomTabsCallbackDefault", "ITrustedWebActivityService_Parcel", "WakelockPlusApiCodec", "ICustomTabsCallback_Parcel", "ICustomTabsCallbackStubProxy", "WakelockPlusApiCompanionExternalSyntheticLambda1", "ArtificialStackFrames", "ColorUtils", "ICustomTabsServiceDefault", "WakelockPlusApiCompanion", "Messages_gKt", "ToggleMessageCompanion", "ColorUtilsCompanion", "WakelockPlusApi", "IEngagementSignalsCallback", "IEngagementSignalsCallback_Parcel", "ITrustedWebActivityServiceDefault", "ITrustedWebActivityService", "ICustomTabsServiceStub", "ITrustedWebActivityCallback_Parcel", "IPostMessageServiceStub", "IEngagementSignalsCallbackStub", "IEngagementSignalsCallbackStubProxy", "IPostMessageServiceDefault", "ITrustedWebActivityCallbackStub", "ITrustedWebActivityCallbackDefault", "ITrustedWebActivityCallbackStubProxy", "ITrustedWebActivityCallback", "IPostMessageService", "IPostMessageServiceStubProxy", "IPostMessageService_Parcel", "ToggleMessage", "_BOUNDARY", "INotificationSideChannelDefault", "INotificationSideChannel", "ICustomTabsServiceStubProxy", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public enum KeyCommand {
    LEFT_CHAR(false),
    RIGHT_CHAR(false),
    RIGHT_WORD(false),
    LEFT_WORD(false),
    NEXT_PARAGRAPH(false),
    PREV_PARAGRAPH(false),
    LINE_START(false),
    LINE_END(false),
    LINE_LEFT(false),
    LINE_RIGHT(false),
    UP(false),
    DOWN(false),
    PAGE_UP(false),
    PAGE_DOWN(false),
    HOME(false),
    END(false),
    COPY(false),
    PASTE(true),
    CUT(true),
    DELETE_PREV_CHAR(true),
    DELETE_NEXT_CHAR(true),
    DELETE_PREV_WORD(true),
    DELETE_NEXT_WORD(true),
    DELETE_FROM_LINE_START(true),
    DELETE_TO_LINE_END(true),
    SELECT_ALL(false),
    SELECT_LEFT_CHAR(false),
    SELECT_RIGHT_CHAR(false),
    SELECT_UP(false),
    SELECT_DOWN(false),
    SELECT_PAGE_UP(false),
    SELECT_PAGE_DOWN(false),
    SELECT_HOME(false),
    SELECT_END(false),
    SELECT_LEFT_WORD(false),
    SELECT_RIGHT_WORD(false),
    SELECT_NEXT_PARAGRAPH(false),
    SELECT_PREV_PARAGRAPH(false),
    SELECT_LINE_START(false),
    SELECT_LINE_END(false),
    SELECT_LINE_LEFT(false),
    SELECT_LINE_RIGHT(false),
    DESELECT(false),
    NEW_LINE(true),
    TAB(true),
    UNDO(true),
    REDO(true),
    CHARACTER_PALETTE(true);


    /* JADX INFO: renamed from: ITrustedWebActivityServiceStub, reason: from kotlin metadata */
    private final boolean FlutterError;

    KeyCommand(boolean z) {
        this.FlutterError = z;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final boolean getFlutterError() {
        return this.FlutterError;
    }
}
