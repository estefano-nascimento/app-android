package androidx.compose.foundation.text;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.graphics.AndroidPaint_androidKt;
import androidx.compose.ui.graphics.Paint;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.input.EditProcessor;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.TextInputSession;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\u0018\u0010\r\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR+\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u000e8G@GX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u0011\"\u0004\b\u0012\u0010\u0013R+\u0010\u000b\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00148G@GX\u0087\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\r\u0010\u0018R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0007@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR+\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00148G@GX\u0087\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u0010\u001a\u0004\b\u001d\u0010\u0017\"\u0004\b\u0016\u0010\u0018R\u001e\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00148\u0007@BX\u0087\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001eR\u0014\u0010\"\u001a\u00020 8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010!R\u001c\u0010&\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u0012\u0010%R\u001c\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0'8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0010R.\u0010-\u001a\u00020)2\u0006\u0010\u0003\u001a\u00020)8G@GX\u0087\u008e\u0002ø\u0001\u0000¢\u0006\u0012\n\u0004\b*\u0010\u0010\u001a\u0004\b\u000b\u0010+\"\u0004\b\u0012\u0010,R&\u0010*\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u0002000.8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u00101\u001a\u0004\b\u001a\u00102R&\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u0002000.8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b4\u00101\u001a\u0004\b&\u00102R\"\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u0002000.8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\"\u00101R\u001a\u0010#\u001a\u0002058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b-\u00108R\u001a\u0010\u0015\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b\u000f\u0010;R\u001a\u00104\u001a\u00020<8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010=\u001a\u0004\b\u001f\u0010>R+\u00106\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00148G@GX\u0087\u008e\u0002¢\u0006\u0012\n\u0004\b?\u0010\u0010\u001a\u0004\b\"\u0010\u0017\"\u0004\b\u000b\u0010\u0018R+\u0010?\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00148G@GX\u0087\u008e\u0002¢\u0006\u0012\n\u0004\b@\u0010\u0010\u001a\u0004\b*\u0010\u0017\"\u0004\b\u001a\u0010\u0018R+\u00109\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00148G@GX\u0087\u008e\u0002¢\u0006\u0012\n\u0004\bA\u0010\u0010\u001a\u0004\b#\u0010\u0017\"\u0004\b\u0012\u0010\u0018R+\u0010@\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00148G@GX\u0087\u008e\u0002¢\u0006\u0012\n\u0004\bB\u0010\u0010\u001a\u0004\b\u001c\u0010\u0017\"\u0004\b-\u0010\u0018R\u0016\u0010D\u001a\u00020\u00028\u0007@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b-\u0010CR\u0018\u0010B\u001a\u0004\u0018\u00010E8\u0007@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u001f\u0010F\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/text/TextFieldState;", "", "Landroidx/compose/foundation/text/TextDelegate;", "p0", "Landroidx/compose/runtime/RecomposeScope;", "p1", "Landroidx/compose/ui/platform/SoftwareKeyboardController;", "p2", "<init>", "(Landroidx/compose/foundation/text/TextDelegate;Landroidx/compose/runtime/RecomposeScope;Landroidx/compose/ui/platform/SoftwareKeyboardController;)V", "Landroidx/compose/ui/layout/LayoutCoordinates;", "ColorUtils", "Landroidx/compose/ui/layout/LayoutCoordinates;", "IsEnabledMessage", "Landroidx/compose/foundation/text/HandleState;", "WakelockPlusApiCompanion", "Landroidx/compose/runtime/MutableState;", "()Landroidx/compose/foundation/text/HandleState;", "FlutterError", "(Landroidx/compose/foundation/text/HandleState;)V", "", "WakelockPlusApiCompanionExternalSyntheticLambda1", "ColorUtilsCompanion", "()Z", "(Z)V", "Landroidx/compose/ui/text/input/TextInputSession;", "IsEnabledMessageCompanion", "Landroidx/compose/ui/text/input/TextInputSession;", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Z", "WakelockPlusApi", "Landroidx/compose/foundation/text/KeyboardActionRunner;", "Landroidx/compose/foundation/text/KeyboardActionRunner;", "ToggleMessage", "WakelockPlusApiCompanioncodec2", "Landroidx/compose/ui/platform/SoftwareKeyboardController;", "()Landroidx/compose/ui/platform/SoftwareKeyboardController;", "ToggleMessageCompanion", "Landroidx/compose/runtime/MutableState;", "Landroidx/compose/foundation/text/TextLayoutResultProxy;", "Landroidx/compose/ui/unit/Dp;", "WakelockPlusApiCodec", "()F", "(F)V", "Messages_gKt", "Lkotlin/Function1;", "Landroidx/compose/ui/text/input/ImeAction;", "", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "Landroidx/compose/ui/text/input/TextFieldValue;", "_CREATION", "Landroidx/compose/ui/text/input/EditProcessor;", "_BOUNDARY", "Landroidx/compose/ui/text/input/EditProcessor;", "()Landroidx/compose/ui/text/input/EditProcessor;", "ICustomTabsCallbackDefault", "Landroidx/compose/runtime/RecomposeScope;", "()Landroidx/compose/runtime/RecomposeScope;", "Landroidx/compose/ui/graphics/Paint;", "Landroidx/compose/ui/graphics/Paint;", "()Landroidx/compose/ui/graphics/Paint;", "CoroutineDebuggingKt", "ICustomTabsCallback", "ICustomTabsCallbackStub", "ICustomTabsCallback_Parcel", "Landroidx/compose/foundation/text/TextDelegate;", "ICustomTabsServiceDefault", "Landroidx/compose/ui/text/AnnotatedString;", "Landroidx/compose/ui/text/AnnotatedString;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextFieldState {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final MutableState ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public LayoutCoordinates IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final KeyboardActionRunner ToggleMessage;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private final MutableState _BOUNDARY;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public boolean WakelockPlusApi;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private final MutableState CoroutineDebuggingKt;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private final RecomposeScope WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: ICustomTabsCallbackStub, reason: from kotlin metadata */
    private final MutableState ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: ICustomTabsCallback_Parcel, reason: from kotlin metadata */
    private final MutableState ICustomTabsCallback;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final MutableState<TextLayoutResultProxy> WakelockPlusApiCompanion;
    TextInputSession IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    public TextDelegate ICustomTabsServiceDefault;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    Function1<? super TextFieldValue, Unit> ArtificialStackFrames;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    final Paint _CREATION;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    AnnotatedString ICustomTabsCallback_Parcel;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final MutableState Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final MutableState FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final Function1<ImeAction, Unit> WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final MutableState ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final SoftwareKeyboardController ToggleMessageCompanion;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private final EditProcessor WakelockPlusApiCompanioncodec2 = new EditProcessor();

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private final Function1<TextFieldValue, Unit> WakelockPlusApiCompanionExternalSyntheticLambda0;

    public TextFieldState(TextDelegate textDelegate, RecomposeScope recomposeScope, SoftwareKeyboardController softwareKeyboardController) {
        this.ICustomTabsServiceDefault = textDelegate;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = recomposeScope;
        this.ToggleMessageCompanion = softwareKeyboardController;
        Boolean bool = Boolean.FALSE;
        this.ColorUtils = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(bool, null, 2, null);
        this.Messages_gKt = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Dp.IsEnabledMessageCompanion(Dp.FlutterError(0.0f)), null, 2, null);
        this.WakelockPlusApiCompanion = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(null, null, 2, null);
        this.FlutterError = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(HandleState.None, null, 2, null);
        this.CoroutineDebuggingKt = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(bool, null, 2, null);
        this.ICustomTabsCallback = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(bool, null, 2, null);
        this.ICustomTabsCallbackDefault = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(bool, null, 2, null);
        this._BOUNDARY = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(bool, null, 2, null);
        this.WakelockPlusApi = true;
        this.ColorUtilsCompanion = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Boolean.TRUE, null, 2, null);
        this.ToggleMessage = new KeyboardActionRunner(softwareKeyboardController);
        this.ArtificialStackFrames = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.TextFieldState$onValueChangeOriginal$1
            public final void ColorUtilsCompanion(TextFieldValue textFieldValue) {
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
                ColorUtilsCompanion(textFieldValue);
                return Unit.INSTANCE;
            }
        };
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.TextFieldState$onValueChange$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
                FlutterError(textFieldValue);
                return Unit.INSTANCE;
            }

            public final void FlutterError(TextFieldValue textFieldValue) {
                String colorUtils = textFieldValue.ColorUtilsCompanion.getColorUtils();
                AnnotatedString annotatedString = this.ColorUtilsCompanion.ICustomTabsCallback_Parcel;
                if (!Intrinsics.areEqual(colorUtils, annotatedString != null ? annotatedString.getColorUtils() : null)) {
                    this.ColorUtilsCompanion.FlutterError(HandleState.None);
                }
                this.ColorUtilsCompanion.ArtificialStackFrames.invoke(textFieldValue);
                this.ColorUtilsCompanion.getWakelockPlusApiCompanionExternalSyntheticLambda1().ColorUtilsCompanion();
            }

            {
                super(1);
            }
        };
        this.WakelockPlusApiCodec = new Function1<ImeAction, Unit>() { // from class: androidx.compose.foundation.text.TextFieldState$onImeActionPerformed$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(ImeAction imeAction) {
                IsEnabledMessageCompanion(imeAction.IsEnabledMessage);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessageCompanion(int i) {
                Function1<KeyboardActionScope, Unit> function1ToggleMessage;
                KeyboardActionRunner keyboardActionRunner = this.IsEnabledMessageCompanion.ToggleMessage;
                ImeAction.Companion companion = ImeAction.INSTANCE;
                Unit unit = null;
                if (ImeAction.FlutterError(i, ImeAction.Companion.ColorUtilsCompanion())) {
                    KeyboardActions keyboardActions = keyboardActionRunner.ColorUtilsCompanion;
                    if (keyboardActions == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("");
                        keyboardActions = null;
                    }
                    function1ToggleMessage = keyboardActions.ColorUtils();
                } else {
                    ImeAction.Companion companion2 = ImeAction.INSTANCE;
                    if (ImeAction.FlutterError(i, ImeAction.Companion.IsEnabledMessageCompanion())) {
                        KeyboardActions keyboardActions2 = keyboardActionRunner.ColorUtilsCompanion;
                        if (keyboardActions2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("");
                            keyboardActions2 = null;
                        }
                        function1ToggleMessage = keyboardActions2.IsEnabledMessageCompanion();
                    } else {
                        ImeAction.Companion companion3 = ImeAction.INSTANCE;
                        if (ImeAction.FlutterError(i, ImeAction.Companion.IsEnabledMessage())) {
                            KeyboardActions keyboardActions3 = keyboardActionRunner.ColorUtilsCompanion;
                            if (keyboardActions3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("");
                                keyboardActions3 = null;
                            }
                            function1ToggleMessage = keyboardActions3.FlutterError();
                        } else {
                            ImeAction.Companion companion4 = ImeAction.INSTANCE;
                            if (ImeAction.FlutterError(i, ImeAction.Companion.WakelockPlusApiCompanion())) {
                                KeyboardActions keyboardActions4 = keyboardActionRunner.ColorUtilsCompanion;
                                if (keyboardActions4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("");
                                    keyboardActions4 = null;
                                }
                                function1ToggleMessage = keyboardActions4.IsEnabledMessage();
                            } else {
                                ImeAction.Companion companion5 = ImeAction.INSTANCE;
                                if (ImeAction.FlutterError(i, ImeAction.Companion.Messages_gKt())) {
                                    KeyboardActions keyboardActions5 = keyboardActionRunner.ColorUtilsCompanion;
                                    if (keyboardActions5 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("");
                                        keyboardActions5 = null;
                                    }
                                    function1ToggleMessage = keyboardActions5.WakelockPlusApiCompanion();
                                } else {
                                    ImeAction.Companion companion6 = ImeAction.INSTANCE;
                                    if (ImeAction.FlutterError(i, ImeAction.Companion.ToggleMessage())) {
                                        KeyboardActions keyboardActions6 = keyboardActionRunner.ColorUtilsCompanion;
                                        if (keyboardActions6 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("");
                                            keyboardActions6 = null;
                                        }
                                        function1ToggleMessage = keyboardActions6.ToggleMessage();
                                    } else {
                                        ImeAction.Companion companion7 = ImeAction.INSTANCE;
                                        if (!ImeAction.FlutterError(i, ImeAction.Companion.FlutterError())) {
                                            ImeAction.Companion companion8 = ImeAction.INSTANCE;
                                            if (!ImeAction.FlutterError(i, ImeAction.Companion.ColorUtils())) {
                                                throw new IllegalStateException("invalid ImeAction".toString());
                                            }
                                        }
                                        function1ToggleMessage = null;
                                    }
                                }
                            }
                        }
                    }
                }
                if (function1ToggleMessage != null) {
                    function1ToggleMessage.invoke(keyboardActionRunner);
                    unit = Unit.INSTANCE;
                }
                if (unit == null) {
                    keyboardActionRunner.ColorUtilsCompanion(i);
                }
            }

            {
                super(1);
            }
        };
        this._CREATION = AndroidPaint_androidKt.ColorUtilsCompanion();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean ColorUtilsCompanion() {
        return ((Boolean) this.ColorUtils.getIsEnabledMessage()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final float ColorUtils() {
        return ((Dp) this.Messages_gKt.getIsEnabledMessage()).FlutterError;
    }

    public final void FlutterError(float f) {
        this.Messages_gKt.IsEnabledMessage(Dp.IsEnabledMessageCompanion(f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final HandleState IsEnabledMessage() {
        return (HandleState) this.FlutterError.getIsEnabledMessage();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean WakelockPlusApiCodec() {
        return ((Boolean) this.CoroutineDebuggingKt.getIsEnabledMessage()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean ArtificialStackFrames() {
        return ((Boolean) this.ICustomTabsCallback.getIsEnabledMessage()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean WakelockPlusApiCompanioncodec2() {
        return ((Boolean) this.ICustomTabsCallbackDefault.getIsEnabledMessage()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean ToggleMessage() {
        return ((Boolean) this._BOUNDARY.getIsEnabledMessage()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean WakelockPlusApiCompanionExternalSyntheticLambda0() {
        return ((Boolean) this.ColorUtilsCompanion.getIsEnabledMessage()).booleanValue();
    }

    public final void IsEnabledMessage(boolean z) {
        this.ColorUtils.IsEnabledMessage(Boolean.valueOf(z));
    }

    public final void FlutterError(HandleState handleState) {
        this.FlutterError.IsEnabledMessage(handleState);
    }

    public final void IsEnabledMessageCompanion(boolean z) {
        this.CoroutineDebuggingKt.IsEnabledMessage(Boolean.valueOf(z));
    }

    public final void Messages_gKt(boolean z) {
        this.ICustomTabsCallback.IsEnabledMessage(Boolean.valueOf(z));
    }

    public final void FlutterError(boolean z) {
        this.ICustomTabsCallbackDefault.IsEnabledMessage(Boolean.valueOf(z));
    }

    public final void ColorUtils(boolean z) {
        this._BOUNDARY.IsEnabledMessage(Boolean.valueOf(z));
    }

    public final void ColorUtilsCompanion(boolean z) {
        this.ColorUtilsCompanion.IsEnabledMessage(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
    public final Paint get_CREATION() {
        return this._CREATION;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from getter */
    public final RecomposeScope getWakelockPlusApiCompanionExternalSyntheticLambda1() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    /* JADX INFO: renamed from: Messages_gKt, reason: from getter */
    public final EditProcessor getWakelockPlusApiCompanioncodec2() {
        return this.WakelockPlusApiCompanioncodec2;
    }

    public final Function1<TextFieldValue, Unit> ToggleMessageCompanion() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    public final Function1<ImeAction, Unit> IsEnabledMessageCompanion() {
        return this.WakelockPlusApiCodec;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final SoftwareKeyboardController getToggleMessageCompanion() {
        return this.ToggleMessageCompanion;
    }
}
