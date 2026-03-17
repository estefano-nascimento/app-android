package androidx.compose.ui.focus;

import androidx.compose.ui.focus.FocusRequester;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0007\u001a\u00020\u00048\u0017@\u0017X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\t\u001a\u00020\u000b8\u0017@\u0016X\u0097\f¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u0005\u0010\u000eR\u001c\u0010\u0005\u001a\u00020\u000b8\u0017@\u0016X\u0097\f¢\u0006\f\n\u0004\b\t\u0010\r\u001a\u0004\b\t\u0010\u000eR.\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000b0\u000f8\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0005\u0010\u0014R.\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000b0\u000f8\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\f\u0010\u0013\"\u0004\b\t\u0010\u0014R\u001c\u0010\u0016\u001a\u00020\u000b8\u0017@\u0016X\u0097\f¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0015\u0010\u000eR\u001c\u0010\u0018\u001a\u00020\u000b8\u0017@\u0016X\u0097\f¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u000eR\u001c\u0010\u0019\u001a\u00020\u000b8\u0017@\u0016X\u0097\f¢\u0006\f\n\u0004\b\u0019\u0010\r\u001a\u0004\b\u0019\u0010\u000eR\u001c\u0010\u0015\u001a\u00020\u000b8\u0017@\u0016X\u0097\f¢\u0006\f\n\u0004\b\u0018\u0010\r\u001a\u0004\b\u0017\u0010\u000eR\u001c\u0010\u0017\u001a\u00020\u000b8\u0017@\u0016X\u0097\f¢\u0006\f\n\u0004\b\u0016\u0010\r\u001a\u0004\b\u0016\u0010\u000eR\u001c\u0010\u001c\u001a\u00020\u000b8\u0017@\u0016X\u0097\f¢\u0006\f\n\u0004\b\u001a\u0010\r\u001a\u0004\b\u001b\u0010\u000e"}, d2 = {"Landroidx/compose/ui/focus/FocusPropertiesImpl;", "Landroidx/compose/ui/focus/FocusProperties;", "<init>", "()V", "", "ColorUtilsCompanion", "Z", "IsEnabledMessageCompanion", "()Z", "IsEnabledMessage", "(Z)V", "Landroidx/compose/ui/focus/FocusRequester;", "ColorUtils", "Landroidx/compose/ui/focus/FocusRequester;", "()Landroidx/compose/ui/focus/FocusRequester;", "Lkotlin/Function1;", "Landroidx/compose/ui/focus/FocusDirection;", "FlutterError", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "(Lkotlin/jvm/functions/Function1;)V", "Messages_gKt", "ToggleMessage", "WakelockPlusApi", "ToggleMessageCompanion", "WakelockPlusApiCompanion", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCodec"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FocusPropertiesImpl implements FocusProperties {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private FocusRequester IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private boolean IsEnabledMessageCompanion = true;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private Function1<? super FocusDirection, FocusRequester> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private FocusRequester ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private Function1<? super FocusDirection, FocusRequester> FlutterError;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private FocusRequester ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private FocusRequester WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private FocusRequester Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private FocusRequester ToggleMessageCompanion;
    private FocusRequester WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private FocusRequester WakelockPlusApiCodec;

    public FocusPropertiesImpl() {
        FocusRequester.Companion companion = FocusRequester.INSTANCE;
        this.ToggleMessageCompanion = FocusRequester.Companion.IsEnabledMessage();
        FocusRequester.Companion companion2 = FocusRequester.INSTANCE;
        this.WakelockPlusApiCompanion = FocusRequester.Companion.IsEnabledMessage();
        FocusRequester.Companion companion3 = FocusRequester.INSTANCE;
        this.WakelockPlusApiCodec = FocusRequester.Companion.IsEnabledMessage();
        FocusRequester.Companion companion4 = FocusRequester.INSTANCE;
        this.IsEnabledMessage = FocusRequester.Companion.IsEnabledMessage();
        FocusRequester.Companion companion5 = FocusRequester.INSTANCE;
        this.ToggleMessage = FocusRequester.Companion.IsEnabledMessage();
        FocusRequester.Companion companion6 = FocusRequester.INSTANCE;
        this.Messages_gKt = FocusRequester.Companion.IsEnabledMessage();
        FocusRequester.Companion companion7 = FocusRequester.INSTANCE;
        this.WakelockPlusApi = FocusRequester.Companion.IsEnabledMessage();
        FocusRequester.Companion companion8 = FocusRequester.INSTANCE;
        this.ColorUtilsCompanion = FocusRequester.Companion.IsEnabledMessage();
        this.ColorUtils = new Function1<FocusDirection, FocusRequester>() { // from class: androidx.compose.ui.focus.FocusPropertiesImpl$enter$1
            public final FocusRequester FlutterError(int i) {
                FocusRequester.Companion companion9 = FocusRequester.INSTANCE;
                return FocusRequester.Companion.IsEnabledMessage();
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ FocusRequester invoke(FocusDirection focusDirection) {
                return FlutterError(focusDirection.FlutterError);
            }
        };
        this.FlutterError = new Function1<FocusDirection, FocusRequester>() { // from class: androidx.compose.ui.focus.FocusPropertiesImpl$exit$1
            public final FocusRequester IsEnabledMessage(int i) {
                FocusRequester.Companion companion9 = FocusRequester.INSTANCE;
                return FocusRequester.Companion.IsEnabledMessage();
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ FocusRequester invoke(FocusDirection focusDirection) {
                return IsEnabledMessage(focusDirection.FlutterError);
            }
        };
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    public final void IsEnabledMessage(Function1<? super FocusDirection, FocusRequester> function1) {
        this.FlutterError = function1;
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    public final void ColorUtilsCompanion(Function1<? super FocusDirection, FocusRequester> function1) {
        this.ColorUtils = function1;
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    public final void IsEnabledMessage(boolean z) {
        this.IsEnabledMessageCompanion = z;
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from getter */
    public final FocusRequester getWakelockPlusApiCodec() {
        return this.WakelockPlusApiCodec;
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    /* JADX INFO: renamed from: ToggleMessage, reason: from getter */
    public final FocusRequester getWakelockPlusApi() {
        return this.WakelockPlusApi;
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
    public final FocusRequester getMessages_gKt() {
        return this.Messages_gKt;
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from getter */
    public final FocusRequester getWakelockPlusApiCompanion() {
        return this.WakelockPlusApiCompanion;
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from getter */
    public final FocusRequester getToggleMessageCompanion() {
        return this.ToggleMessageCompanion;
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    /* JADX INFO: renamed from: Messages_gKt, reason: from getter */
    public final FocusRequester getToggleMessage() {
        return this.ToggleMessage;
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    public final Function1<FocusDirection, FocusRequester> ColorUtils() {
        return this.FlutterError;
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    public final Function1<FocusDirection, FocusRequester> FlutterError() {
        return this.ColorUtils;
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final FocusRequester getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final FocusRequester getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final boolean getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
