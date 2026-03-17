package androidx.compose.ui.node;

import androidx.compose.ui.focus.FocusProperties;
import androidx.compose.ui.focus.FocusRequester;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\u0003R$\u0010\r\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00048W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\fR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000e"}, d2 = {"Landroidx/compose/ui/node/CanFocusChecker;", "Landroidx/compose/ui/focus/FocusProperties;", "<init>", "()V", "", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()Z", "", "ArtificialStackFrames", "p0", "IsEnabledMessageCompanion", "IsEnabledMessage", "(Z)V", "FlutterError", "Ljava/lang/Boolean;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class CanFocusChecker implements FocusProperties {
    public static final CanFocusChecker INSTANCE = new CanFocusChecker();

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private static Boolean ColorUtils;

    private CanFocusChecker() {
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    /* JADX INFO: renamed from: IsEnabledMessageCompanion */
    public final boolean getIsEnabledMessageCompanion() {
        Boolean bool = ColorUtils;
        if (bool != null) {
            return bool.booleanValue();
        }
        throw new IllegalStateException("canFocus is read before it is written".toString());
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    public final void IsEnabledMessage(boolean z) {
        ColorUtils = Boolean.valueOf(z);
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    public final /* synthetic */ void IsEnabledMessage(Function1 function1) {
        FocusProperties.CC.WakelockPlusApiCompanionExternalSyntheticLambda1();
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    public final /* synthetic */ void ColorUtilsCompanion(Function1 function1) {
        FocusProperties.CC.WakelockPlusApiCodec();
    }

    public static void ArtificialStackFrames() {
        ColorUtils = null;
    }

    public static boolean WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return ColorUtils != null;
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2 */
    public final /* synthetic */ FocusRequester getWakelockPlusApiCodec() {
        return FocusProperties.CC.WakelockPlusApi();
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    /* JADX INFO: renamed from: ToggleMessage */
    public final /* synthetic */ FocusRequester getWakelockPlusApi() {
        return FocusProperties.CC.Messages_gKt();
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    /* JADX INFO: renamed from: WakelockPlusApi */
    public final /* synthetic */ FocusRequester getMessages_gKt() {
        return FocusProperties.CC.WakelockPlusApiCompanion();
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    /* JADX INFO: renamed from: WakelockPlusApiCompanion */
    public final /* synthetic */ FocusRequester getWakelockPlusApiCompanion() {
        return FocusProperties.CC.ToggleMessageCompanion();
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    /* JADX INFO: renamed from: ToggleMessageCompanion */
    public final /* synthetic */ FocusRequester getToggleMessageCompanion() {
        return FocusProperties.CC.ToggleMessage();
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    /* JADX INFO: renamed from: Messages_gKt */
    public final /* synthetic */ FocusRequester getToggleMessage() {
        return FocusProperties.CC.IsEnabledMessage();
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    public final /* synthetic */ Function1 ColorUtils() {
        return FocusProperties.CC.IsEnabledMessageCompanion();
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    public final /* synthetic */ Function1 FlutterError() {
        return FocusProperties.CC.ColorUtilsCompanion();
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    /* JADX INFO: renamed from: IsEnabledMessage */
    public final /* synthetic */ FocusRequester getColorUtilsCompanion() {
        return FocusProperties.CC.FlutterError();
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    /* JADX INFO: renamed from: ColorUtilsCompanion */
    public final /* synthetic */ FocusRequester getIsEnabledMessage() {
        return FocusProperties.CC.ColorUtils();
    }
}
