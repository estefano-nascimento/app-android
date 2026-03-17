package rico.com.br.library.bull.socketsdk.utils;

import android.support.v4.media.session.PlaybackStateCompat;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\t\n\u0002\b#\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\b\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%"}, d2 = {"Lrico/com/br/library/bull/socketsdk/utils/SocketFields;", "", "", "p0", "<init>", "(Ljava/lang/String;IJ)V", "ICustomTabsServiceStub", "J", "IsEnabledMessageCompanion", "Companion", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCodec", "WakelockPlusApiCompanionExternalSyntheticLambda1", "ICustomTabsCallbackStub", "IEngagementSignalsCallback", "ColorUtilsCompanion", "ColorUtils", "IsEnabledMessage", "ArtificialStackFrames", "ICustomTabsServiceStubProxy", "WakelockPlusApiCompanion", "WakelockPlusApiCompanioncodec2", "IEngagementSignalsCallbackDefault", "ToggleMessageCompanion", "ToggleMessage", "FlutterError", "ICustomTabsCallbackDefault", "ICustomTabsService", "ICustomTabsCallbackStubProxy", "ICustomTabsCallback_Parcel", "_BOUNDARY", "ICustomTabsCallback", "Messages_gKt", "CoroutineDebuggingKt", "_CREATION", "ICustomTabsServiceDefault", "WakelockPlusApi", "ICustomTabsService_Parcel"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SocketFields {
    public static final SocketFields ArtificialStackFrames;
    public static final SocketFields ColorUtils;
    public static final SocketFields ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final SocketFields CoroutineDebuggingKt;
    public static final SocketFields FlutterError;
    public static final SocketFields ICustomTabsCallback;
    public static final SocketFields ICustomTabsCallbackDefault;
    public static final SocketFields ICustomTabsCallbackStub;
    public static final SocketFields ICustomTabsCallbackStubProxy;
    public static final SocketFields ICustomTabsCallback_Parcel;
    public static final SocketFields ICustomTabsService;
    public static final SocketFields ICustomTabsServiceDefault;
    public static final SocketFields ICustomTabsServiceStubProxy;
    public static final SocketFields ICustomTabsService_Parcel;
    public static final SocketFields IEngagementSignalsCallback;
    public static final SocketFields IEngagementSignalsCallbackDefault;
    private static final /* synthetic */ SocketFields[] IEngagementSignalsCallbackStub;
    private static final /* synthetic */ EnumEntries IEngagementSignalsCallbackStubProxy;
    public static final SocketFields IsEnabledMessage;
    public static final SocketFields IsEnabledMessageCompanion;
    public static final SocketFields Messages_gKt;
    public static final SocketFields ToggleMessage;
    public static final SocketFields ToggleMessageCompanion;
    public static final SocketFields WakelockPlusApi;
    public static final SocketFields WakelockPlusApiCodec;
    public static final SocketFields WakelockPlusApiCompanion;
    public static final SocketFields WakelockPlusApiCompanionExternalSyntheticLambda0;
    public static final SocketFields WakelockPlusApiCompanionExternalSyntheticLambda1;
    public static final SocketFields WakelockPlusApiCompanioncodec2;
    public static final SocketFields _BOUNDARY;
    public static final SocketFields _CREATION;

    /* JADX INFO: renamed from: ICustomTabsServiceStub, reason: from kotlin metadata */
    final long IsEnabledMessageCompanion;

    private SocketFields(String str, int i, long j) {
        this.IsEnabledMessageCompanion = j;
    }

    static {
        SocketFields socketFields = new SocketFields("LAST_PRICE", 0, 1L);
        WakelockPlusApiCompanionExternalSyntheticLambda0 = socketFields;
        SocketFields socketFields2 = new SocketFields("LAST_QTY", 1, 2L);
        WakelockPlusApiCodec = socketFields2;
        SocketFields socketFields3 = new SocketFields("NET_CHANGE", 2, 4L);
        WakelockPlusApiCompanionExternalSyntheticLambda1 = socketFields3;
        SocketFields socketFields4 = new SocketFields("TICK_DIRECTION", 3, 8L);
        ICustomTabsCallbackStub = socketFields4;
        SocketFields socketFields5 = new SocketFields("TRADE_TIME", 4, 16L);
        IEngagementSignalsCallback = socketFields5;
        SocketFields socketFields6 = new SocketFields("BEST_BUY_QTY", 5, 32L);
        ColorUtilsCompanion = socketFields6;
        SocketFields socketFields7 = new SocketFields("BEST_BUY_PRICE", 6, 64L);
        ColorUtils = socketFields7;
        SocketFields socketFields8 = new SocketFields("BEST_SELL_QTY", 7, 128L);
        IsEnabledMessageCompanion = socketFields8;
        SocketFields socketFields9 = new SocketFields("BEST_SELL_PRICE", 8, 256L);
        IsEnabledMessage = socketFields9;
        SocketFields socketFields10 = new SocketFields("NUMBER_OF_TRADES", 9, 512L);
        ArtificialStackFrames = socketFields10;
        SocketFields socketFields11 = new SocketFields("TRADE_VOLUME", 10, PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID);
        ICustomTabsServiceStubProxy = socketFields11;
        SocketFields socketFields12 = new SocketFields("FINANCIAL_VOLUME", 11, PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH);
        WakelockPlusApiCompanion = socketFields12;
        SocketFields socketFields13 = new SocketFields("LOW", 12, PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM);
        WakelockPlusApiCompanioncodec2 = socketFields13;
        SocketFields socketFields14 = new SocketFields("VWAP", 13, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
        IEngagementSignalsCallbackDefault = socketFields14;
        SocketFields socketFields15 = new SocketFields("HIGH", 14, PlaybackStateCompat.ACTION_PREPARE);
        ToggleMessageCompanion = socketFields15;
        SocketFields socketFields16 = new SocketFields("END_DATE", 15, PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID);
        ToggleMessage = socketFields16;
        SocketFields socketFields17 = new SocketFields("CLOSING", 16, PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH);
        FlutterError = socketFields17;
        SocketFields socketFields18 = new SocketFields("STATUS", 17, PlaybackStateCompat.ACTION_PREPARE_FROM_URI);
        ICustomTabsCallbackDefault = socketFields18;
        SocketFields socketFields19 = new SocketFields("THEORETICAL_OPENING_PRICE", 18, PlaybackStateCompat.ACTION_SET_REPEAT_MODE);
        ICustomTabsService = socketFields19;
        SocketFields socketFields20 = new SocketFields("THEORETICAL_OPENIN_GQTY", 19, PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED);
        ICustomTabsCallbackStubProxy = socketFields20;
        SocketFields socketFields21 = new SocketFields("TRADE_DATE", 20, PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
        ICustomTabsCallback_Parcel = socketFields21;
        SocketFields socketFields22 = new SocketFields("PREVIOUS_CLOSING", 21, PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE);
        _BOUNDARY = socketFields22;
        SocketFields socketFields23 = new SocketFields("OPENING", 22, PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED);
        ICustomTabsCallback = socketFields23;
        SocketFields socketFields24 = new SocketFields("DESCRIPTION", 23, 8388608L);
        Messages_gKt = socketFields24;
        SocketFields socketFields25 = new SocketFields("STRIKE_PRICE", 24, 16777216L);
        CoroutineDebuggingKt = socketFields25;
        SocketFields socketFields26 = new SocketFields("OPTION_MATURITY_DATE", 25, 33554432L);
        _CREATION = socketFields26;
        SocketFields socketFields27 = new SocketFields("TRADE_CONDITION", 26, 67108864L);
        ICustomTabsServiceDefault = socketFields27;
        SocketFields socketFields28 = new SocketFields("IMBALANCE_QTY", 27, 134217728L);
        WakelockPlusApi = socketFields28;
        SocketFields socketFields29 = new SocketFields("TRAD_SES_OPEN_TIME", 28, 268435456L);
        ICustomTabsService_Parcel = socketFields29;
        SocketFields[] socketFieldsArr = {socketFields, socketFields2, socketFields3, socketFields4, socketFields5, socketFields6, socketFields7, socketFields8, socketFields9, socketFields10, socketFields11, socketFields12, socketFields13, socketFields14, socketFields15, socketFields16, socketFields17, socketFields18, socketFields19, socketFields20, socketFields21, socketFields22, socketFields23, socketFields24, socketFields25, socketFields26, socketFields27, socketFields28, socketFields29};
        IEngagementSignalsCallbackStub = socketFieldsArr;
        IEngagementSignalsCallbackStubProxy = EnumEntriesKt.enumEntries(socketFieldsArr);
        INSTANCE = new Companion(null);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lrico/com/br/library/bull/socketsdk/utils/SocketFields$Companion;", "", "<init>", "()V", "", "p0", "Lrico/com/br/library/bull/socketsdk/utils/SocketFields;", "p1", "", "ColorUtils", "(JLrico/com/br/library/bull/socketsdk/utils/SocketFields;)Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static boolean ColorUtils(long p0, SocketFields p1) {
            Intrinsics.checkNotNullParameter(p1, "");
            return (p0 & p1.IsEnabledMessageCompanion) == p1.IsEnabledMessageCompanion;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static SocketFields valueOf(String str) {
        return (SocketFields) Enum.valueOf(SocketFields.class, str);
    }

    public static SocketFields[] values() {
        return (SocketFields[]) IEngagementSignalsCallbackStub.clone();
    }
}
