package androidx.compose.foundation.text2.input.internal;

import android.view.KeyEvent;
import androidx.compose.foundation.text.KeyboardActionScope;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text2.input.InputTransformation;
import androidx.compose.foundation.text2.input.TextFieldCharSequence;
import androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState;
import androidx.compose.foundation.text2.input.internal.selection.TextToolbarState;
import androidx.compose.ui.focus.FocusEventModifierNode;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.focus.FocusRequesterModifierNode;
import androidx.compose.ui.focus.FocusRequesterModifierNodeKt;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.input.key.KeyInputModifierNode;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.GlobalPositionAwareModifierNode;
import androidx.compose.ui.node.ObserverModifierNode;
import androidx.compose.ui.node.ObserverModifierNodeKt;
import androidx.compose.ui.node.PointerInputModifierNode;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.PlatformTextInputModifierNode;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.platform.WindowInfo;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.ImeAction;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\nBQ\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0013\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001a\u001a\u00020\u0013¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u001dH\u0016¢\u0006\u0004\b \u0010\u001fJ\u000f\u0010!\u001a\u00020\u001dH\u0016¢\u0006\u0004\b!\u0010\u001fJ\u0017\u0010#\u001a\u00020\u001d2\u0006\u0010\f\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010#\u001a\u00020\u001d2\u0006\u0010\f\u001a\u00020%H\u0016¢\u0006\u0004\b#\u0010&J\u001a\u0010(\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020'H\u0016ø\u0001\u0000¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u001dH\u0016¢\u0006\u0004\b*\u0010\u001fJ*\u0010#\u001a\u00020\u001d2\u0006\u0010\f\u001a\u00020+2\u0006\u0010\u000e\u001a\u00020,2\u0006\u0010\u0010\u001a\u00020-H\u0016ø\u0001\u0000¢\u0006\u0004\b#\u0010.J\u001a\u0010/\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020'H\u0016ø\u0001\u0000¢\u0006\u0004\b/\u0010)J\u000f\u00101\u001a\u000200H\u0002¢\u0006\u0004\b1\u00102J\u0013\u0010(\u001a\u00020\u001d*\u000203H\u0016¢\u0006\u0004\b(\u00104R\u0016\u0010/\u001a\u00020\u00138\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u00108\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b#\u00107R\u0018\u0010(\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010:R\u0016\u00105\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00106R\u0014\u0010#\u001a\u00020\u00138CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=R\u0014\u0010!\u001a\u00020>8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b1\u0010?R\u0016\u0010A\u001a\u00020\u00188\u0007@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b/\u0010@R\u001e\u0010C\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\u00168\u0007@BX\u0087\u000e¢\u0006\u0006\n\u0004\b(\u0010BR \u0010 \u001a\u000e\u0012\u0004\u0012\u00020E\u0012\u0004\u0012\u00020\u001d0D8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010J\u001a\u00020H8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bC\u0010IR\u0016\u00101\u001a\u00020\u00138\u0007@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b!\u00106R\u0014\u0010K\u001a\u00020\u00138WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010=R\u0016\u0010;\u001a\u00020\u00138\u0007@\u0006X\u0087\f¢\u0006\u0006\n\u0004\bJ\u00106R\u0014\u0010<\u001a\u00020L8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010F\u001a\u00020\u000f8\u0007@\u0006X\u0087\f¢\u0006\u0006\n\u0004\bA\u0010OR\u0016\u0010Q\u001a\u00020\u000b8\u0007@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b \u0010PR\u0016\u0010S\u001a\u00020\r8\u0007@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b<\u0010RR\u0018\u0010V\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bS\u0010U\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/TextFieldDecoratorModifierNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/platform/PlatformTextInputModifierNode;", "Landroidx/compose/ui/node/SemanticsModifierNode;", "Landroidx/compose/ui/focus/FocusRequesterModifierNode;", "Landroidx/compose/ui/focus/FocusEventModifierNode;", "Landroidx/compose/ui/node/GlobalPositionAwareModifierNode;", "Landroidx/compose/ui/node/PointerInputModifierNode;", "Landroidx/compose/ui/input/key/KeyInputModifierNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/ui/node/ObserverModifierNode;", "Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;", "p0", "Landroidx/compose/foundation/text2/input/internal/TextLayoutState;", "p1", "Landroidx/compose/foundation/text2/input/internal/selection/TextFieldSelectionState;", "p2", "Landroidx/compose/foundation/text2/input/InputTransformation;", "p3", "", "p4", "p5", "Landroidx/compose/foundation/text/KeyboardOptions;", "p6", "Landroidx/compose/foundation/text/KeyboardActions;", "p7", "p8", "<init>", "(Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text2/input/internal/TextLayoutState;Landroidx/compose/foundation/text2/input/internal/selection/TextFieldSelectionState;Landroidx/compose/foundation/text2/input/InputTransformation;ZZLandroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;Z)V", "", "n_", "()V", "ToggleMessageCompanion", "ToggleMessage", "Landroidx/compose/ui/focus/FocusState;", "IsEnabledMessage", "(Landroidx/compose/ui/focus/FocusState;)V", "Landroidx/compose/ui/layout/LayoutCoordinates;", "(Landroidx/compose/ui/layout/LayoutCoordinates;)V", "Landroidx/compose/ui/input/key/KeyEvent;", "IsEnabledMessageCompanion", "(Landroid/view/KeyEvent;)Z", "j_", "Landroidx/compose/ui/input/pointer/PointerEvent;", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "Landroidx/compose/ui/unit/IntSize;", "(Landroidx/compose/ui/input/pointer/PointerEvent;Landroidx/compose/ui/input/pointer/PointerEventPass;J)V", "FlutterError", "Landroidx/compose/ui/platform/SoftwareKeyboardController;", "WakelockPlusApiCompanioncodec2", "()Landroidx/compose/ui/platform/SoftwareKeyboardController;", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)V", "ColorUtils", "Z", "Landroidx/compose/foundation/text2/input/InputTransformation;", "ColorUtilsCompanion", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/Job;", "WakelockPlusApiCodec", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()Z", "Landroidx/compose/foundation/text2/input/internal/TextFieldDecoratorModifierNode$keyboardActionScope$1;", "Landroidx/compose/foundation/text2/input/internal/TextFieldDecoratorModifierNode$keyboardActionScope$1;", "Landroidx/compose/foundation/text/KeyboardActions;", "WakelockPlusApiCompanion", "Landroidx/compose/foundation/text/KeyboardOptions;", "Messages_gKt", "Lkotlin/Function1;", "Landroidx/compose/ui/text/input/ImeAction;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Lkotlin/jvm/functions/Function1;", "Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNode;", "Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNode;", "WakelockPlusApi", "ArtificialStackFrames", "Landroidx/compose/foundation/text2/input/internal/TextFieldKeyEventHandler;", "ICustomTabsCallbackDefault", "Landroidx/compose/foundation/text2/input/internal/TextFieldKeyEventHandler;", "Landroidx/compose/foundation/text2/input/internal/selection/TextFieldSelectionState;", "Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;", "CoroutineDebuggingKt", "Landroidx/compose/foundation/text2/input/internal/TextLayoutState;", "ICustomTabsCallback", "Landroidx/compose/ui/platform/WindowInfo;", "Landroidx/compose/ui/platform/WindowInfo;", "_CREATION"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextFieldDecoratorModifierNode extends DelegatingNode implements PlatformTextInputModifierNode, SemanticsModifierNode, FocusRequesterModifierNode, FocusEventModifierNode, GlobalPositionAwareModifierNode, PointerInputModifierNode, KeyInputModifierNode, CompositionLocalConsumerModifierNode, ObserverModifierNode {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    boolean FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    Job IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    KeyboardActions WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private WindowInfo _CREATION;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private final TextFieldKeyEventHandler WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public InputTransformation ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    KeyboardOptions Messages_gKt;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    final SuspendingPointerInputModifierNode WakelockPlusApi = (SuspendingPointerInputModifierNode) ColorUtils(SuspendingPointerInputFilterKt.IsEnabledMessage(new TextFieldDecoratorModifierNode$pointerInputNode$1(this, null)));

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    boolean WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    TransformedTextFieldState CoroutineDebuggingKt;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    boolean WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private boolean ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    TextFieldSelectionState WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final Function1<ImeAction, Unit> ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    TextLayoutState ICustomTabsCallback;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final TextFieldDecoratorModifierNode$keyboardActionScope$1 ToggleMessage;

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    /* JADX INFO: renamed from: IsEnabledMessageCompanion */
    public final boolean getFlutterError() {
        return true;
    }

    public static final /* synthetic */ void FlutterError(TextFieldDecoratorModifierNode textFieldDecoratorModifierNode) {
        WindowInfo windowInfo = textFieldDecoratorModifierNode._CREATION;
        if (windowInfo != null) {
            if (windowInfo != null && windowInfo.FlutterError() && textFieldDecoratorModifierNode.ColorUtils) {
                textFieldDecoratorModifierNode.IsEnabledMessageCompanion = BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(textFieldDecoratorModifierNode.CoroutineDebuggingKt(), null, null, new TextFieldDecoratorModifierNode$startInputSession$1(textFieldDecoratorModifierNode, null), 3, null);
                return;
            }
            Job job = textFieldDecoratorModifierNode.IsEnabledMessageCompanion;
            if (job != null) {
                job.cancel((CancellationException) null);
            }
            textFieldDecoratorModifierNode.IsEnabledMessageCompanion = null;
        }
    }

    public TextFieldDecoratorModifierNode(TransformedTextFieldState transformedTextFieldState, TextLayoutState textLayoutState, TextFieldSelectionState textFieldSelectionState, InputTransformation inputTransformation, boolean z, boolean z2, KeyboardOptions keyboardOptions, KeyboardActions keyboardActions, boolean z3) {
        this.CoroutineDebuggingKt = transformedTextFieldState;
        this.ICustomTabsCallback = textLayoutState;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = textFieldSelectionState;
        this.ColorUtilsCompanion = inputTransformation;
        this.FlutterError = z;
        this.WakelockPlusApiCompanioncodec2 = z2;
        this.WakelockPlusApiCompanion = keyboardActions;
        this.WakelockPlusApiCodec = z3;
        InputTransformation inputTransformation2 = this.ColorUtilsCompanion;
        this.Messages_gKt = TextFieldDecoratorModifierKt.IsEnabledMessage(keyboardOptions, inputTransformation2 != null ? inputTransformation2.getColorUtilsCompanion() : null);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = TextFieldKeyEventHandler_androidKt.ColorUtils();
        this.ToggleMessage = new TextFieldDecoratorModifierNode$keyboardActionScope$1(this);
        this.ToggleMessageCompanion = new Function1<ImeAction, Unit>() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldDecoratorModifierNode$onImeActionPerformed$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(ImeAction imeAction) {
                FlutterError(imeAction.IsEnabledMessage);
                return Unit.INSTANCE;
            }

            public final void FlutterError(int i) {
                Function1<KeyboardActionScope, Unit> function1ToggleMessage;
                ImeAction.Companion companion = ImeAction.INSTANCE;
                Unit unit = null;
                if (ImeAction.FlutterError(i, ImeAction.Companion.ColorUtilsCompanion())) {
                    function1ToggleMessage = this.IsEnabledMessageCompanion.WakelockPlusApiCompanion.ColorUtils();
                } else {
                    ImeAction.Companion companion2 = ImeAction.INSTANCE;
                    if (ImeAction.FlutterError(i, ImeAction.Companion.IsEnabledMessageCompanion())) {
                        function1ToggleMessage = this.IsEnabledMessageCompanion.WakelockPlusApiCompanion.IsEnabledMessageCompanion();
                    } else {
                        ImeAction.Companion companion3 = ImeAction.INSTANCE;
                        if (ImeAction.FlutterError(i, ImeAction.Companion.IsEnabledMessage())) {
                            function1ToggleMessage = this.IsEnabledMessageCompanion.WakelockPlusApiCompanion.FlutterError();
                        } else {
                            ImeAction.Companion companion4 = ImeAction.INSTANCE;
                            if (ImeAction.FlutterError(i, ImeAction.Companion.WakelockPlusApiCompanion())) {
                                function1ToggleMessage = this.IsEnabledMessageCompanion.WakelockPlusApiCompanion.IsEnabledMessage();
                            } else {
                                ImeAction.Companion companion5 = ImeAction.INSTANCE;
                                if (ImeAction.FlutterError(i, ImeAction.Companion.Messages_gKt())) {
                                    function1ToggleMessage = this.IsEnabledMessageCompanion.WakelockPlusApiCompanion.WakelockPlusApiCompanion();
                                } else {
                                    ImeAction.Companion companion6 = ImeAction.INSTANCE;
                                    if (ImeAction.FlutterError(i, ImeAction.Companion.ToggleMessage())) {
                                        function1ToggleMessage = this.IsEnabledMessageCompanion.WakelockPlusApiCompanion.ToggleMessage();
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
                    function1ToggleMessage.invoke(this.IsEnabledMessageCompanion.ToggleMessage);
                    unit = Unit.INSTANCE;
                }
                if (unit == null) {
                    this.IsEnabledMessageCompanion.ToggleMessage.ColorUtilsCompanion(i);
                }
            }

            {
                super(1);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean WakelockPlusApiCompanionExternalSyntheticLambda1() {
        WindowInfo windowInfo;
        return this.ColorUtils && (windowInfo = this._CREATION) != null && windowInfo.FlutterError();
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public final void IsEnabledMessageCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        TextFieldCharSequence textFieldCharSequenceFlutterError = this.CoroutineDebuggingKt.IsEnabledMessageCompanion.FlutterError();
        long colorUtilsCompanion = textFieldCharSequenceFlutterError.getColorUtilsCompanion();
        SemanticsPropertiesKt.ColorUtilsCompanion(semanticsPropertyReceiver, new AnnotatedString(textFieldCharSequenceFlutterError.toString(), null, null, 6, null));
        SemanticsPropertiesKt.FlutterError(semanticsPropertyReceiver, colorUtilsCompanion);
        SemanticsPropertiesKt.IsEnabledMessage(semanticsPropertyReceiver, new Function1<List<TextLayoutResult>, Boolean>() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldDecoratorModifierNode$applySemantics$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(List<TextLayoutResult> list) {
                TextLayoutResult textLayoutResultIsEnabledMessageCompanion = this.ColorUtils.ICustomTabsCallback.IsEnabledMessageCompanion();
                return Boolean.valueOf(textLayoutResultIsEnabledMessageCompanion != null ? list.add(textLayoutResultIsEnabledMessageCompanion) : false);
            }

            {
                super(1);
            }
        });
        if (!this.FlutterError) {
            SemanticsPropertiesKt.ColorUtilsCompanion(semanticsPropertyReceiver);
        }
        SemanticsPropertiesKt.ToggleMessage(semanticsPropertyReceiver, new Function1<AnnotatedString, Boolean>() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldDecoratorModifierNode$applySemantics$2
            /* JADX WARN: Removed duplicated region for block: B:12:0x0064  */
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Boolean invoke(androidx.compose.ui.text.AnnotatedString r11) {
                /*
                    r10 = this;
                    androidx.compose.foundation.text2.input.internal.TextFieldDecoratorModifierNode r0 = r10.FlutterError
                    boolean r0 = r0.WakelockPlusApiCompanioncodec2
                    if (r0 != 0) goto L6a
                    androidx.compose.foundation.text2.input.internal.TextFieldDecoratorModifierNode r0 = r10.FlutterError
                    boolean r0 = r0.FlutterError
                    if (r0 == 0) goto L6a
                    androidx.compose.foundation.text2.input.internal.TextFieldDecoratorModifierNode r0 = r10.FlutterError
                    androidx.compose.foundation.text2.input.internal.TransformedTextFieldState r0 = r0.CoroutineDebuggingKt
                    java.lang.CharSequence r11 = (java.lang.CharSequence) r11
                    androidx.compose.foundation.text2.input.TextFieldState r1 = r0.IsEnabledMessageCompanion
                    androidx.compose.foundation.text2.input.InputTransformation r0 = r0.ColorUtilsCompanion
                    androidx.compose.foundation.text2.input.internal.undo.TextFieldEditUndoBehavior r2 = androidx.compose.foundation.text2.input.internal.undo.TextFieldEditUndoBehavior.MergeIfPossible
                    androidx.compose.foundation.text2.input.TextFieldCharSequence r3 = r1.FlutterError()
                    androidx.compose.foundation.text2.input.internal.EditingBuffer r4 = r1.IsEnabledMessage
                    androidx.compose.foundation.text2.input.internal.ChangeTracker r4 = r4.getFlutterError()
                    androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.text2.input.internal.ChangeTracker$Change> r4 = r4.IsEnabledMessage
                    r4.FlutterError()
                    androidx.compose.foundation.text2.input.internal.EditingBuffer r4 = r1.IsEnabledMessage
                    androidx.compose.foundation.text2.input.internal.EditCommandKt.IsEnabledMessageCompanion(r4)
                    java.lang.String r11 = r11.toString()
                    r5 = 1
                    androidx.compose.foundation.text2.input.internal.EditCommandKt.IsEnabledMessage(r4, r11, r5)
                    androidx.compose.foundation.text2.input.internal.EditingBuffer r11 = r1.IsEnabledMessage
                    androidx.compose.foundation.text2.input.internal.ChangeTracker r11 = r11.getFlutterError()
                    androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.text2.input.internal.ChangeTracker$Change> r11 = r11.IsEnabledMessage
                    int r11 = r11.ColorUtils
                    if (r11 != 0) goto L64
                    long r6 = r3.getColorUtilsCompanion()
                    androidx.compose.foundation.text2.input.internal.EditingBuffer r11 = r1.IsEnabledMessage
                    int r4 = r11.WakelockPlusApiCompanion
                    int r11 = r11.Messages_gKt
                    long r8 = androidx.compose.ui.text.TextRangeKt.FlutterError(r4, r11)
                    boolean r11 = androidx.compose.ui.text.TextRange.ColorUtils(r6, r8)
                    if (r11 == 0) goto L64
                    androidx.compose.ui.text.TextRange r11 = r3.getIsEnabledMessageCompanion()
                    androidx.compose.foundation.text2.input.internal.EditingBuffer r4 = r1.IsEnabledMessage
                    androidx.compose.ui.text.TextRange r4 = r4.IsEnabledMessage()
                    boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r4)
                    if (r11 != 0) goto L67
                L64:
                    androidx.compose.foundation.text2.input.TextFieldState.IsEnabledMessage(r1, r3, r0, r5, r2)
                L67:
                    java.lang.Boolean r11 = java.lang.Boolean.TRUE
                    return r11
                L6a:
                    java.lang.Boolean r11 = java.lang.Boolean.FALSE
                    return r11
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text2.input.internal.TextFieldDecoratorModifierNode$applySemantics$2.invoke(androidx.compose.ui.text.AnnotatedString):java.lang.Boolean");
            }

            {
                super(1);
            }
        });
        SemanticsPropertiesKt.ColorUtilsCompanion(semanticsPropertyReceiver, new Function3<Integer, Integer, Boolean, Boolean>() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldDecoratorModifierNode$applySemantics$3
            @Override // kotlin.jvm.functions.Function3
            public final /* synthetic */ Boolean invoke(Integer num, Integer num2, Boolean bool) {
                return ColorUtils(num.intValue(), num2.intValue(), bool.booleanValue());
            }

            public final Boolean ColorUtils(int i, int i2, boolean z) {
                TextFieldCharSequence textFieldCharSequenceColorUtils;
                if (!z) {
                    textFieldCharSequenceColorUtils = this.IsEnabledMessage.CoroutineDebuggingKt.ColorUtils();
                } else {
                    textFieldCharSequenceColorUtils = this.IsEnabledMessage.CoroutineDebuggingKt.IsEnabledMessageCompanion.FlutterError();
                }
                long colorUtilsCompanion2 = textFieldCharSequenceColorUtils.getColorUtilsCompanion();
                if (!this.IsEnabledMessage.FlutterError || Math.min(i, i2) < 0 || Math.max(i, i2) > textFieldCharSequenceColorUtils.length()) {
                    return Boolean.FALSE;
                }
                if (i == TextRange.Messages_gKt(colorUtilsCompanion2) && i2 == TextRange.IsEnabledMessage(colorUtilsCompanion2)) {
                    return Boolean.TRUE;
                }
                long jFlutterError = TextRangeKt.FlutterError(i, i2);
                if (!z && i != i2) {
                    this.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion(TextToolbarState.Selection);
                } else {
                    this.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion(TextToolbarState.None);
                }
                if (z) {
                    this.IsEnabledMessage.CoroutineDebuggingKt.FlutterError(jFlutterError);
                } else {
                    TransformedTextFieldState transformedTextFieldState = this.IsEnabledMessage.CoroutineDebuggingKt;
                    transformedTextFieldState.FlutterError(transformedTextFieldState.IsEnabledMessageCompanion(jFlutterError));
                }
                return Boolean.TRUE;
            }

            {
                super(3);
            }
        });
        SemanticsPropertiesKt.IsEnabledMessageCompanion(semanticsPropertyReceiver, new Function1<AnnotatedString, Boolean>() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldDecoratorModifierNode$applySemantics$4
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(AnnotatedString annotatedString) {
                if (this.IsEnabledMessage.WakelockPlusApiCompanioncodec2 || !this.IsEnabledMessage.FlutterError) {
                    return Boolean.FALSE;
                }
                TransformedTextFieldState.IsEnabledMessageCompanion(this.IsEnabledMessage.CoroutineDebuggingKt, annotatedString, true, null, 4);
                return Boolean.TRUE;
            }

            {
                super(1);
            }
        });
        SemanticsPropertiesKt.IsEnabledMessageCompanion(semanticsPropertyReceiver, this.Messages_gKt.getIsEnabledMessage(), new Function0<Boolean>() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldDecoratorModifierNode$applySemantics$5
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                this.IsEnabledMessage.ToggleMessageCompanion.invoke(ImeAction.FlutterError(this.IsEnabledMessage.Messages_gKt.getIsEnabledMessage()));
                return Boolean.TRUE;
            }

            {
                super(0);
            }
        });
        SemanticsPropertiesKt.ToggleMessageCompanion(semanticsPropertyReceiver, new Function0<Boolean>() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldDecoratorModifierNode$applySemantics$6
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                if (!this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
                    FocusRequesterModifierNodeKt.FlutterError(this.ColorUtilsCompanion);
                } else if (!this.ColorUtilsCompanion.WakelockPlusApiCompanioncodec2) {
                    this.ColorUtilsCompanion.WakelockPlusApiCompanioncodec2().IsEnabledMessage();
                }
                return Boolean.TRUE;
            }

            {
                super(0);
            }
        });
        SemanticsPropertiesKt.WakelockPlusApi(semanticsPropertyReceiver, new Function0<Boolean>() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldDecoratorModifierNode$applySemantics$7
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                if (!this.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
                    FocusRequesterModifierNodeKt.FlutterError(this.IsEnabledMessage);
                }
                this.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion(TextToolbarState.Selection);
                return Boolean.TRUE;
            }

            {
                super(0);
            }
        });
        if (!TextRange.ColorUtils(colorUtilsCompanion)) {
            SemanticsPropertiesKt.IsEnabledMessageCompanion(semanticsPropertyReceiver, new Function0<Boolean>() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldDecoratorModifierNode$applySemantics$8
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke() {
                    this.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils(true);
                    return Boolean.TRUE;
                }

                {
                    super(0);
                }
            });
            if (this.FlutterError && !this.WakelockPlusApiCompanioncodec2) {
                SemanticsPropertiesKt.ColorUtils(semanticsPropertyReceiver, new Function0<Boolean>() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldDecoratorModifierNode$applySemantics$9
                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke() {
                        this.ColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError();
                        return Boolean.TRUE;
                    }

                    {
                        super(0);
                    }
                });
            }
        }
        if (!this.FlutterError || this.WakelockPlusApiCompanioncodec2) {
            return;
        }
        SemanticsPropertiesKt.WakelockPlusApiCompanioncodec2(semanticsPropertyReceiver, new Function0<Boolean>() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldDecoratorModifierNode$applySemantics$10
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessage();
                return Boolean.TRUE;
            }

            {
                super(0);
            }
        });
    }

    @Override // androidx.compose.ui.focus.FocusEventModifierNode
    public final void IsEnabledMessage(FocusState p0) {
        if (this.ColorUtils == p0.IsEnabledMessage()) {
            return;
        }
        this.ColorUtils = p0.IsEnabledMessage();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion = WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (p0.IsEnabledMessage()) {
            if (!this.FlutterError || this.WakelockPlusApiCompanioncodec2) {
                return;
            }
            this.IsEnabledMessageCompanion = BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(CoroutineDebuggingKt(), null, null, new TextFieldDecoratorModifierNode$startInputSession$1(this, null), 3, null);
            return;
        }
        Job job = this.IsEnabledMessageCompanion;
        if (job != null) {
            job.cancel((CancellationException) null);
        }
        this.IsEnabledMessageCompanion = null;
        this.CoroutineDebuggingKt.IsEnabledMessage();
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void ToggleMessage() {
        Job job = this.IsEnabledMessageCompanion;
        if (job != null) {
            job.cancel((CancellationException) null);
        }
        this.IsEnabledMessageCompanion = null;
    }

    @Override // androidx.compose.ui.node.GlobalPositionAwareModifierNode
    public final void IsEnabledMessage(LayoutCoordinates p0) {
        this.ICustomTabsCallback.ColorUtilsCompanion(p0);
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final void IsEnabledMessage(PointerEvent p0, PointerEventPass p1, long p2) {
        this.WakelockPlusApi.IsEnabledMessage(p0, p1, p2);
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final void ToggleMessageCompanion() {
        this.WakelockPlusApi.ToggleMessageCompanion();
    }

    @Override // androidx.compose.ui.input.key.KeyInputModifierNode
    public final boolean FlutterError(KeyEvent p0) {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion(p0, this.CoroutineDebuggingKt, this.WakelockPlusApiCompanionExternalSyntheticLambda0, (FocusManager) CompositionLocalConsumerModifierNodeKt.ColorUtils(this, CompositionLocalsKt.ColorUtilsCompanion()), WakelockPlusApiCompanioncodec2());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:101:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x05c9  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02e3  */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // androidx.compose.ui.input.key.KeyInputModifierNode
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean IsEnabledMessageCompanion(android.view.KeyEvent r14) {
        /*
            Method dump skipped, instruction units count: 1594
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text2.input.internal.TextFieldDecoratorModifierNode.IsEnabledMessageCompanion(android.view.KeyEvent):boolean");
    }

    @Override // androidx.compose.ui.node.ObserverModifierNode
    public final void j_() {
        ObserverModifierNodeKt.ColorUtils(this, new TextFieldDecoratorModifierNode$onObservedReadsChanged$1(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SoftwareKeyboardController WakelockPlusApiCompanioncodec2() {
        SoftwareKeyboardController softwareKeyboardController = (SoftwareKeyboardController) CompositionLocalConsumerModifierNodeKt.ColorUtils(this, CompositionLocalsKt.ToggleMessageCompanion());
        if (softwareKeyboardController != null) {
            return softwareKeyboardController;
        }
        throw new IllegalStateException("No software keyboard controller".toString());
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void n_() {
        ObserverModifierNodeKt.ColorUtils(this, new TextFieldDecoratorModifierNode$onObservedReadsChanged$1(this));
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final /* synthetic */ boolean WakelockPlusApi() {
        return PointerInputModifierNode.CC.ColorUtils();
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final /* synthetic */ void WakelockPlusApiCompanion() {
        PointerInputModifierNode.CC.ColorUtilsCompanion(this);
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final /* synthetic */ void Messages_gKt() {
        PointerInputModifierNode.CC.IsEnabledMessageCompanion(this);
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final /* synthetic */ boolean k_() {
        return PointerInputModifierNode.CC.ColorUtilsCompanion();
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    /* JADX INFO: renamed from: o_ */
    public final /* synthetic */ boolean getColorUtils() {
        return SemanticsModifierNode.CC.ColorUtilsCompanion();
    }
}
