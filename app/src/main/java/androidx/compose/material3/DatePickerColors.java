package androidx.compose.material3;

import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001f\u0018\u00002\u00020\u0001BÏ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0002\u0012\u0006\u0010\u0017\u001a\u00020\u0002\u0012\u0006\u0010\u0018\u001a\u00020\u0002\u0012\u0006\u0010\u0019\u001a\u00020\u0002\u0012\u0006\u0010\u001a\u001a\u00020\u0002\u0012\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$R\u001a\u0010'\u001a\u00020\u00028\u0007ø\u0001\u0000¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010*\u001a\u00020\u00028\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b)\u0010&R\u001a\u0010)\u001a\u00020\u001b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010-\u001a\u00020\u00028\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b/\u0010&R\u001d\u0010/\u001a\u00020\u00028\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b0\u0010&\u001a\u0004\b)\u0010(R\u0017\u00101\u001a\u00020\u00028\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b*\u0010&R\u0017\u00102\u001a\u00020\u00028\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b-\u0010&R\u0017\u00103\u001a\u00020\u00028\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b'\u0010&R\u0017\u00104\u001a\u00020\u00028\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b3\u0010&R\u0017\u00105\u001a\u00020\u00028\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b4\u0010&R\u0017\u00106\u001a\u00020\u00028\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b5\u0010&R\u0017\u00107\u001a\u00020\u00028\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b1\u0010&R\u001d\u00109\u001a\u00020\u00028\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b8\u0010&\u001a\u0004\b*\u0010(R\u001d\u0010;\u001a\u00020\u00028\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b:\u0010&\u001a\u0004\b/\u0010(R\u001d\u0010=\u001a\u00020\u00028\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b<\u0010&\u001a\u0004\b5\u0010(R\u0017\u00100\u001a\u00020\u00028\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b2\u0010&R\u0017\u0010%\u001a\u00020\u00028\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b7\u0010&R\u0017\u00108\u001a\u00020\u00028\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b;\u0010&R\u0017\u0010+\u001a\u00020\u00028\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b9\u0010&R\u001d\u0010:\u001a\u00020\u00028\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b>\u0010&\u001a\u0004\b4\u0010(R\u001d\u0010>\u001a\u00020\u00028\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b?\u0010&\u001a\u0004\b1\u0010(R\u0017\u0010<\u001a\u00020\u00028\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b=\u0010&R\u001d\u0010A\u001a\u00020\u00028\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b@\u0010&\u001a\u0004\b2\u0010(R\u001d\u0010?\u001a\u00020\u00028\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\bA\u0010&\u001a\u0004\b3\u0010(R\u0017\u0010@\u001a\u00020\u00028\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b6\u0010&\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material3/DatePickerColors;", "", "Landroidx/compose/ui/graphics/Color;", "p0", "p1", "p2", "p3", "p4", "p5", "p6", "p7", "p8", "p9", "p10", "p11", "p12", "p13", "p14", "p15", "p16", "p17", "p18", "p19", "p20", "p21", "p22", "p23", "Landroidx/compose/material3/TextFieldColors;", "p24", "<init>", "(JJJJJJJJJJJJJJJJJJJJJJJJLandroidx/compose/material3/TextFieldColors;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "ICustomTabsCallback", "J", "ColorUtils", "()J", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "CoroutineDebuggingKt", "Landroidx/compose/material3/TextFieldColors;", "IsEnabledMessage", "()Landroidx/compose/material3/TextFieldColors;", "FlutterError", "_BOUNDARY", "WakelockPlusApiCompanion", "WakelockPlusApi", "Messages_gKt", "ToggleMessageCompanion", "ToggleMessage", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCompanionExternalSyntheticLambda1", "ICustomTabsCallbackDefault", "WakelockPlusApiCompanionExternalSyntheticLambda0", "_CREATION", "WakelockPlusApiCodec", "ICustomTabsServiceDefault", "ArtificialStackFrames", "ICustomTabsCallbackStubProxy", "ICustomTabsService", "ICustomTabsCallback_Parcel", "ICustomTabsCallbackStub"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DatePickerColors {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    final long ICustomTabsServiceDefault;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final long Messages_gKt;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final long WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private final TextFieldColors IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final long IsEnabledMessage;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private final long ColorUtils;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private final long WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ICustomTabsCallbackStub, reason: from kotlin metadata */
    private final long ICustomTabsService;

    /* JADX INFO: renamed from: ICustomTabsCallbackStubProxy, reason: from kotlin metadata */
    private final long _CREATION;

    /* JADX INFO: renamed from: ICustomTabsCallback_Parcel, reason: from kotlin metadata */
    private final long ICustomTabsCallbackStub;

    /* JADX INFO: renamed from: ICustomTabsService, reason: from kotlin metadata */
    private final long ICustomTabsCallbackStubProxy;

    /* JADX INFO: renamed from: ICustomTabsServiceDefault, reason: from kotlin metadata */
    private final long ArtificialStackFrames;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final long WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final long ColorUtilsCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    final long ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    final long WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    final long ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    final long _BOUNDARY;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    final long ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    final long WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    final long CoroutineDebuggingKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    final long ICustomTabsCallback;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    final long ICustomTabsCallback_Parcel;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private final long FlutterError;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private final long WakelockPlusApiCodec;

    private DatePickerColors(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, TextFieldColors textFieldColors) {
        this.ColorUtils = j;
        this.ICustomTabsCallbackStubProxy = j2;
        this.WakelockPlusApiCodec = j3;
        this.ICustomTabsService = j4;
        this._CREATION = j5;
        this.ArtificialStackFrames = j6;
        this.ICustomTabsCallback_Parcel = j7;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = j8;
        this.ColorUtilsCompanion = j9;
        this.CoroutineDebuggingKt = j10;
        this.WakelockPlusApiCompanioncodec2 = j11;
        this.ICustomTabsCallbackDefault = j12;
        this.ToggleMessage = j13;
        this.IsEnabledMessage = j14;
        this.WakelockPlusApi = j15;
        this.ICustomTabsCallback = j16;
        this.ToggleMessageCompanion = j17;
        this._BOUNDARY = j18;
        this.Messages_gKt = j19;
        this.ICustomTabsServiceDefault = j20;
        this.ICustomTabsCallbackStub = j21;
        this.FlutterError = j22;
        this.WakelockPlusApiCompanion = j23;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = j24;
        this.IsEnabledMessageCompanion = textFieldColors;
    }

    public final boolean equals(Object p0) {
        if (!(p0 instanceof DatePickerColors)) {
            return false;
        }
        DatePickerColors datePickerColors = (DatePickerColors) p0;
        return Color.ColorUtils(this.ColorUtils, datePickerColors.ColorUtils) && Color.ColorUtils(this.ICustomTabsCallbackStubProxy, datePickerColors.ICustomTabsCallbackStubProxy) && Color.ColorUtils(this.WakelockPlusApiCodec, datePickerColors.WakelockPlusApiCodec) && Color.ColorUtils(this.ICustomTabsService, datePickerColors.ICustomTabsService) && Color.ColorUtils(this._CREATION, datePickerColors._CREATION) && Color.ColorUtils(this.ICustomTabsCallback_Parcel, datePickerColors.ICustomTabsCallback_Parcel) && Color.ColorUtils(this.WakelockPlusApiCompanionExternalSyntheticLambda1, datePickerColors.WakelockPlusApiCompanionExternalSyntheticLambda1) && Color.ColorUtils(this.ColorUtilsCompanion, datePickerColors.ColorUtilsCompanion) && Color.ColorUtils(this.CoroutineDebuggingKt, datePickerColors.CoroutineDebuggingKt) && Color.ColorUtils(this.WakelockPlusApiCompanioncodec2, datePickerColors.WakelockPlusApiCompanioncodec2) && Color.ColorUtils(this.ICustomTabsCallbackDefault, datePickerColors.ICustomTabsCallbackDefault) && Color.ColorUtils(this.ToggleMessage, datePickerColors.ToggleMessage) && Color.ColorUtils(this.IsEnabledMessage, datePickerColors.IsEnabledMessage) && Color.ColorUtils(this.WakelockPlusApi, datePickerColors.WakelockPlusApi) && Color.ColorUtils(this.ICustomTabsCallback, datePickerColors.ICustomTabsCallback) && Color.ColorUtils(this.ToggleMessageCompanion, datePickerColors.ToggleMessageCompanion) && Color.ColorUtils(this._BOUNDARY, datePickerColors._BOUNDARY) && Color.ColorUtils(this.Messages_gKt, datePickerColors.Messages_gKt) && Color.ColorUtils(this.ICustomTabsServiceDefault, datePickerColors.ICustomTabsServiceDefault) && Color.ColorUtils(this.ICustomTabsCallbackStub, datePickerColors.ICustomTabsCallbackStub) && Color.ColorUtils(this.FlutterError, datePickerColors.FlutterError) && Color.ColorUtils(this.WakelockPlusApiCompanion, datePickerColors.WakelockPlusApiCompanion);
    }

    public final int hashCode() {
        int iWakelockPlusApiCompanionExternalSyntheticLambda0 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ColorUtils);
        int iWakelockPlusApiCompanionExternalSyntheticLambda02 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ICustomTabsCallbackStubProxy);
        int iWakelockPlusApiCompanionExternalSyntheticLambda03 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApiCodec);
        int iWakelockPlusApiCompanionExternalSyntheticLambda04 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ICustomTabsService);
        int iWakelockPlusApiCompanionExternalSyntheticLambda05 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this._CREATION);
        int iWakelockPlusApiCompanionExternalSyntheticLambda06 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ICustomTabsCallback_Parcel);
        int iWakelockPlusApiCompanionExternalSyntheticLambda07 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        int iWakelockPlusApiCompanionExternalSyntheticLambda08 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ColorUtilsCompanion);
        int iWakelockPlusApiCompanionExternalSyntheticLambda09 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.CoroutineDebuggingKt);
        int iWakelockPlusApiCompanionExternalSyntheticLambda010 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApiCompanioncodec2);
        int iWakelockPlusApiCompanionExternalSyntheticLambda011 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ICustomTabsCallbackDefault);
        int iWakelockPlusApiCompanionExternalSyntheticLambda012 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ToggleMessage);
        int iWakelockPlusApiCompanionExternalSyntheticLambda013 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IsEnabledMessage);
        int iWakelockPlusApiCompanionExternalSyntheticLambda014 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApi);
        int iWakelockPlusApiCompanionExternalSyntheticLambda015 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ICustomTabsCallback);
        int iWakelockPlusApiCompanionExternalSyntheticLambda016 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ToggleMessageCompanion);
        int iWakelockPlusApiCompanionExternalSyntheticLambda017 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this._BOUNDARY);
        int iWakelockPlusApiCompanionExternalSyntheticLambda018 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.Messages_gKt);
        int iWakelockPlusApiCompanionExternalSyntheticLambda019 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ICustomTabsServiceDefault);
        int iWakelockPlusApiCompanionExternalSyntheticLambda020 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ICustomTabsCallbackStub);
        return (((((((((((((((((((((((((((((((((((((((((iWakelockPlusApiCompanionExternalSyntheticLambda0 * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda02) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda03) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda04) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda05) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda06) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda07) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda08) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda09) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda010) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda011) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda012) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda013) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda014) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda015) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda016) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda017) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda018) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda019) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda020) * 31) + Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.FlutterError)) * 31) + Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApiCompanion);
    }

    /* JADX INFO: renamed from: Messages_gKt, reason: from getter */
    public final long getICustomTabsService() {
        return this.ICustomTabsService;
    }

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
    public final long getICustomTabsCallbackStub() {
        return this.ICustomTabsCallbackStub;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from getter */
    public final long getICustomTabsCallbackStubProxy() {
        return this.ICustomTabsCallbackStubProxy;
    }

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from getter */
    public final long get_CREATION() {
        return this._CREATION;
    }

    /* JADX INFO: renamed from: ToggleMessage, reason: from getter */
    public final long getArtificialStackFrames() {
        return this.ArtificialStackFrames;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final long getWakelockPlusApiCodec() {
        return this.WakelockPlusApiCodec;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final long getWakelockPlusApiCompanionExternalSyntheticLambda0() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final long getFlutterError() {
        return this.FlutterError;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final TextFieldColors getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final long getColorUtils() {
        return this.ColorUtils;
    }

    public /* synthetic */ DatePickerColors(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, TextFieldColors textFieldColors, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, textFieldColors);
    }
}
