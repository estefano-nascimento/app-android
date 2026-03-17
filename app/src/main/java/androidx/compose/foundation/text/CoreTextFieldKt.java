package androidx.compose.foundation.text;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.relocation.BringIntoViewRequester;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.TextFieldDelegate;
import androidx.compose.foundation.text.TextFieldState;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.foundation.text.selection.SelectionHandleAnchor;
import androidx.compose.foundation.text.selection.SelectionHandleInfo;
import androidx.compose.foundation.text.selection.SelectionHandlesKt;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.foundation.text.selection.TextFieldSelectionManagerKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.HapticFeedbackType;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.semantics.AppendedSemanticsElement;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.TextInputService;
import androidx.compose.ui.text.input.TextInputSession;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSize;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aî\u0001\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00030\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00012\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u00012\b\b\u0002\u0010\u001d\u001a\u00020\u000123\b\u0002\u0010\u001e\u001a-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00030\u001f¢\u0006\u0002\b ¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0002\b H\u0001¢\u0006\u0002\u0010$\u001a0\u0010%\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010&\u001a\u00020'2\u0011\u0010(\u001a\r\u0012\u0004\u0012\u00020\u00030\u001f¢\u0006\u0002\b H\u0003¢\u0006\u0002\u0010)\u001a\u001d\u0010*\u001a\u00020\u00032\u0006\u0010&\u001a\u00020'2\u0006\u0010+\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010,\u001a\u0015\u0010-\u001a\u00020\u00032\u0006\u0010&\u001a\u00020'H\u0001¢\u0006\u0002\u0010.\u001a\u0010\u0010/\u001a\u00020\u00032\u0006\u00100\u001a\u000201H\u0002\u001a\u0010\u00102\u001a\u00020\u00012\u0006\u00103\u001a\u000204H\u0000\u001a \u00105\u001a\u00020\u00032\u0006\u00100\u001a\u0002012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u00106\u001a\u000207H\u0002\u001a0\u00108\u001a\u00020\u00032\u0006\u00109\u001a\u00020:2\u0006\u00100\u001a\u0002012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u00106\u001a\u000207H\u0002\u001a \u0010;\u001a\u00020\u00032\u0006\u00100\u001a\u0002012\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u0001H\u0002\u001a2\u0010?\u001a\u00020\u0003*\u00020@2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020\u000f2\u0006\u00106\u001a\u000207H\u0080@¢\u0006\u0002\u0010D\u001a\u001c\u0010E\u001a\u00020\t*\u00020\t2\u0006\u00100\u001a\u0002012\u0006\u0010&\u001a\u00020'H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006F²\u0006\n\u0010G\u001a\u00020\u0001X\u008a\u0084\u0002"}, d2 = {"USE_WINDOW_FOCUS_ENABLED", "", "CoreTextField", "", "value", "Landroidx/compose/ui/text/input/TextFieldValue;", "onValueChange", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "visualTransformation", "Landroidx/compose/ui/text/input/VisualTransformation;", "onTextLayout", "Landroidx/compose/ui/text/TextLayoutResult;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "cursorBrush", "Landroidx/compose/ui/graphics/Brush;", "softWrap", "maxLines", "", "minLines", "imeOptions", "Landroidx/compose/ui/text/input/ImeOptions;", "keyboardActions", "Landroidx/compose/foundation/text/KeyboardActions;", "enabled", "readOnly", "decorationBox", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ParameterName;", "name", "innerTextField", "(Landroidx/compose/ui/text/input/TextFieldValue;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/input/VisualTransformation;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;ZIILandroidx/compose/ui/text/input/ImeOptions;Landroidx/compose/foundation/text/KeyboardActions;ZZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "CoreTextFieldRootBox", "manager", "Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;", "content", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "SelectionToolbarAndHandles", "show", "(Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;ZLandroidx/compose/runtime/Composer;I)V", "TextFieldCursorHandle", "(Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;Landroidx/compose/runtime/Composer;I)V", "endInputSession", "state", "Landroidx/compose/foundation/text/TextFieldState;", "isWindowFocusedBehindFlag", "windowInfo", "Landroidx/compose/ui/platform/WindowInfo;", "notifyFocusedRect", "offsetMapping", "Landroidx/compose/ui/text/input/OffsetMapping;", "startInputSession", "textInputService", "Landroidx/compose/ui/text/input/TextInputService;", "tapToFocus", "focusRequester", "Landroidx/compose/ui/focus/FocusRequester;", "allowKeyboard", "bringSelectionEndIntoView", "Landroidx/compose/foundation/relocation/BringIntoViewRequester;", "textDelegate", "Landroidx/compose/foundation/text/TextDelegate;", "textLayoutResult", "(Landroidx/compose/foundation/relocation/BringIntoViewRequester;Landroidx/compose/ui/text/input/TextFieldValue;Landroidx/compose/foundation/text/TextDelegate;Landroidx/compose/ui/text/TextLayoutResult;Landroidx/compose/ui/text/input/OffsetMapping;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "previewKeyEventToDeselectOnBack", "foundation_release", "writeable"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CoreTextFieldKt {
    public static final boolean ColorUtils() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0543 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:275:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x05b0  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0616  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0641  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x067e  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x06af  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0745  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x077f  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0782  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x07e5  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x07e9  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x07f2  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0874  */
    /* JADX WARN: Removed duplicated region for block: B:326:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x012c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void FlutterError(final androidx.compose.ui.text.input.TextFieldValue r44, final kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.TextFieldValue, kotlin.Unit> r45, androidx.compose.ui.Modifier r46, androidx.compose.ui.text.TextStyle r47, androidx.compose.ui.text.input.VisualTransformation r48, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit> r49, androidx.compose.foundation.interaction.MutableInteractionSource r50, androidx.compose.ui.graphics.Brush r51, boolean r52, int r53, int r54, androidx.compose.ui.text.input.ImeOptions r55, androidx.compose.foundation.text.KeyboardActions r56, boolean r57, boolean r58, kotlin.jvm.functions.Function3<? super kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r59, androidx.compose.runtime.Composer r60, final int r61, final int r62, final int r63) {
        /*
            Method dump skipped, instruction units count: 2193
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.CoreTextFieldKt.FlutterError(androidx.compose.ui.text.input.TextFieldValue, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, androidx.compose.ui.text.TextStyle, androidx.compose.ui.text.input.VisualTransformation, kotlin.jvm.functions.Function1, androidx.compose.foundation.interaction.MutableInteractionSource, androidx.compose.ui.graphics.Brush, boolean, int, int, androidx.compose.ui.text.input.ImeOptions, androidx.compose.foundation.text.KeyboardActions, boolean, boolean, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ColorUtilsCompanion(final Modifier modifier, final TextFieldSelectionManager textFieldSelectionManager, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        Composer composerFlutterError = composer.FlutterError(-20551815);
        composerFlutterError.IsEnabledMessage(733328855);
        Alignment.Companion companion = Alignment.INSTANCE;
        MeasurePolicy measurePolicyColorUtilsCompanion = BoxKt.ColorUtilsCompanion(Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda0(), true, composerFlutterError);
        composerFlutterError.IsEnabledMessage(-1323940314);
        int iFlutterError = ComposablesKt.FlutterError(composerFlutterError);
        CompositionLocalMap compositionLocalMapCoroutineDebuggingKt = composerFlutterError.CoroutineDebuggingKt();
        ComposeUiNode.Companion companion2 = ComposeUiNode.IsEnabledMessage;
        Function0<ComposeUiNode> function0IsEnabledMessageCompanion = ComposeUiNode.Companion.IsEnabledMessageCompanion();
        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils = LayoutKt.ColorUtils(modifier);
        if (!(composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
            ComposablesKt.IsEnabledMessageCompanion();
        }
        composerFlutterError.ICustomTabsServiceStubProxy();
        if (composerFlutterError.getICustomTabsCallbackStub()) {
            composerFlutterError.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion);
        } else {
            composerFlutterError.IEngagementSignalsCallback();
        }
        Composer composerColorUtils = Updater.ColorUtils(composerFlutterError);
        ComposeUiNode.Companion companion3 = ComposeUiNode.IsEnabledMessage;
        Updater.ColorUtilsCompanion(composerColorUtils, measurePolicyColorUtilsCompanion, ComposeUiNode.Companion.ColorUtilsCompanion());
        ComposeUiNode.Companion companion4 = ComposeUiNode.IsEnabledMessage;
        Updater.ColorUtilsCompanion(composerColorUtils, compositionLocalMapCoroutineDebuggingKt, ComposeUiNode.Companion.ToggleMessageCompanion());
        ComposeUiNode.Companion companion5 = ComposeUiNode.IsEnabledMessage;
        Function2<ComposeUiNode, Integer, Unit> function2FlutterError = ComposeUiNode.Companion.FlutterError();
        if (composerColorUtils.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError))) {
            composerColorUtils.FlutterError(Integer.valueOf(iFlutterError));
            composerColorUtils.ColorUtilsCompanion(Integer.valueOf(iFlutterError), function2FlutterError);
        }
        function3ColorUtils.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composerFlutterError)), composerFlutterError, 0);
        composerFlutterError.IsEnabledMessage(2058660585);
        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
        composerFlutterError.IsEnabledMessage(-1985516685);
        function2.invoke(composerFlutterError, Integer.valueOf(((((i >> 3) & 112) | 8) >> 3) & 14));
        composerFlutterError.Messages_gKt();
        composerFlutterError.Messages_gKt();
        composerFlutterError.ToggleMessageCompanion();
        composerFlutterError.Messages_gKt();
        composerFlutterError.Messages_gKt();
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextFieldRootBox$2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    CoreTextFieldKt.ColorUtilsCompanion(modifier, textFieldSelectionManager, function2, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }
            });
        }
    }

    public static final Object IsEnabledMessage(BringIntoViewRequester bringIntoViewRequester, TextFieldValue textFieldValue, TextDelegate textDelegate, TextLayoutResult textLayoutResult, OffsetMapping offsetMapping, Continuation<? super Unit> continuation) {
        Rect rect;
        int iIsEnabledMessageCompanion = offsetMapping.IsEnabledMessageCompanion(TextRange.ToggleMessage(textFieldValue.getIsEnabledMessage()));
        if (iIsEnabledMessageCompanion < textLayoutResult.getIsEnabledMessageCompanion().getWakelockPlusApiCodec().length()) {
            rect = textLayoutResult.FlutterError.FlutterError(iIsEnabledMessageCompanion);
        } else if (iIsEnabledMessageCompanion == 0) {
            rect = new Rect(0.0f, 0.0f, 1.0f, IntSize.IsEnabledMessageCompanion(TextFieldDelegateKt.FlutterError(textDelegate.getWakelockPlusApi(), textDelegate.getIsEnabledMessageCompanion(), textDelegate.getColorUtilsCompanion(), TextFieldDelegateKt.FlutterError, 1)));
        } else {
            rect = textLayoutResult.FlutterError.FlutterError(iIsEnabledMessageCompanion - 1);
        }
        Object objColorUtilsCompanion = bringIntoViewRequester.ColorUtilsCompanion(rect, continuation);
        return objColorUtilsCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objColorUtilsCompanion : Unit.INSTANCE;
    }

    public static final void FlutterError(final TextFieldSelectionManager textFieldSelectionManager, Composer composer, final int i) {
        TextDelegate textDelegate;
        Composer composerFlutterError = composer.FlutterError(-1436003720);
        TextFieldState textFieldState = textFieldSelectionManager.ToggleMessageCompanion;
        if (textFieldState != null && textFieldState.ToggleMessage()) {
            TextFieldState textFieldState2 = textFieldSelectionManager.ToggleMessageCompanion;
            AnnotatedString wakelockPlusApiCompanionExternalSyntheticLambda1 = (textFieldState2 == null || (textDelegate = textFieldState2.ICustomTabsServiceDefault) == null) ? null : textDelegate.getWakelockPlusApiCompanionExternalSyntheticLambda1();
            if (wakelockPlusApiCompanionExternalSyntheticLambda1 != null && wakelockPlusApiCompanionExternalSyntheticLambda1.length() > 0) {
                composerFlutterError.IsEnabledMessage(1157296644);
                boolean zIsEnabledMessageCompanion = composerFlutterError.IsEnabledMessageCompanion(textFieldSelectionManager);
                TextDragObserver textDragObserverICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
                if (zIsEnabledMessageCompanion || textDragObserverICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                    textDragObserverICustomTabsCallback_Parcel = new TextDragObserver() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager$cursorDragObserver$1
                        @Override // androidx.compose.foundation.text.TextDragObserver
                        public final void ColorUtilsCompanion() {
                        }

                        @Override // androidx.compose.foundation.text.TextDragObserver
                        public final void FlutterError() {
                        }

                        @Override // androidx.compose.foundation.text.TextDragObserver
                        public final void IsEnabledMessage() {
                            textFieldSelectionManager.ColorUtilsCompanion((Handle) null);
                            textFieldSelectionManager.IsEnabledMessage((Offset) null);
                        }

                        @Override // androidx.compose.foundation.text.TextDragObserver
                        public final void ColorUtils(long p0) {
                            TextLayoutResultProxy isEnabledMessage;
                            long jIsEnabledMessage = SelectionHandlesKt.IsEnabledMessage(textFieldSelectionManager.IsEnabledMessage(true));
                            TextFieldState textFieldState3 = textFieldSelectionManager.ToggleMessageCompanion;
                            if (textFieldState3 == null || (isEnabledMessage = textFieldState3.WakelockPlusApiCompanion.getIsEnabledMessage()) == null) {
                                return;
                            }
                            long jColorUtilsCompanion = isEnabledMessage.ColorUtilsCompanion(jIsEnabledMessage);
                            textFieldSelectionManager.ArtificialStackFrames = jColorUtilsCompanion;
                            textFieldSelectionManager.IsEnabledMessage(Offset.ColorUtilsCompanion(jColorUtilsCompanion));
                            TextFieldSelectionManager textFieldSelectionManager2 = textFieldSelectionManager;
                            Offset.Companion companion = Offset.ColorUtilsCompanion;
                            textFieldSelectionManager2.WakelockPlusApiCompanionExternalSyntheticLambda1 = Offset.Companion.IsEnabledMessageCompanion();
                            textFieldSelectionManager.ColorUtilsCompanion(Handle.Cursor);
                            TextFieldSelectionManager.ColorUtils(textFieldSelectionManager, false);
                        }

                        @Override // androidx.compose.foundation.text.TextDragObserver
                        public final void FlutterError(long p0) {
                            TextLayoutResultProxy isEnabledMessage;
                            HapticFeedback hapticFeedback;
                            TextFieldSelectionManager textFieldSelectionManager2 = textFieldSelectionManager;
                            textFieldSelectionManager2.WakelockPlusApiCompanionExternalSyntheticLambda1 = Offset.ColorUtils(textFieldSelectionManager2.WakelockPlusApiCompanionExternalSyntheticLambda1, p0);
                            TextFieldState textFieldState3 = textFieldSelectionManager.ToggleMessageCompanion;
                            if (textFieldState3 == null || (isEnabledMessage = textFieldState3.WakelockPlusApiCompanion.getIsEnabledMessage()) == null) {
                                return;
                            }
                            TextFieldSelectionManager textFieldSelectionManager3 = textFieldSelectionManager;
                            textFieldSelectionManager3.IsEnabledMessage(Offset.ColorUtilsCompanion(Offset.ColorUtils(textFieldSelectionManager3.ArtificialStackFrames, textFieldSelectionManager3.WakelockPlusApiCompanionExternalSyntheticLambda1)));
                            OffsetMapping offsetMapping = textFieldSelectionManager3.FlutterError;
                            Offset offsetColorUtilsCompanion = textFieldSelectionManager3.ColorUtilsCompanion();
                            Intrinsics.checkNotNull(offsetColorUtilsCompanion);
                            int iIsEnabledMessage = offsetMapping.IsEnabledMessage(isEnabledMessage.IsEnabledMessage(offsetColorUtilsCompanion.ColorUtils, true));
                            long jFlutterError = TextRangeKt.FlutterError(iIsEnabledMessage, iIsEnabledMessage);
                            if (TextRange.ColorUtils(jFlutterError, textFieldSelectionManager3.ToggleMessage().getIsEnabledMessage())) {
                                return;
                            }
                            TextFieldState textFieldState4 = textFieldSelectionManager3.ToggleMessageCompanion;
                            if ((textFieldState4 == null || textFieldState4.WakelockPlusApiCompanionExternalSyntheticLambda0()) && (hapticFeedback = textFieldSelectionManager3.ColorUtilsCompanion) != null) {
                                HapticFeedbackType.Companion companion = HapticFeedbackType.INSTANCE;
                                hapticFeedback.FlutterError(HapticFeedbackType.Companion.ColorUtils());
                            }
                            textFieldSelectionManager3.ToggleMessage.invoke(TextFieldSelectionManager.IsEnabledMessageCompanion(textFieldSelectionManager3.ToggleMessage().getColorUtilsCompanion(), jFlutterError));
                        }

                        @Override // androidx.compose.foundation.text.TextDragObserver
                        public final void IsEnabledMessageCompanion() {
                            textFieldSelectionManager.ColorUtilsCompanion((Handle) null);
                            textFieldSelectionManager.IsEnabledMessage((Offset) null);
                        }
                    };
                    composerFlutterError.FlutterError(textDragObserverICustomTabsCallback_Parcel);
                }
                composerFlutterError.Messages_gKt();
                TextDragObserver textDragObserver = (TextDragObserver) textDragObserverICustomTabsCallback_Parcel;
                Density density = (Density) composerFlutterError.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.IsEnabledMessage());
                int iIsEnabledMessageCompanion = textFieldSelectionManager.FlutterError.IsEnabledMessageCompanion(TextRange.Messages_gKt(textFieldSelectionManager.ToggleMessage().getIsEnabledMessage()));
                TextFieldState textFieldState3 = textFieldSelectionManager.ToggleMessageCompanion;
                TextLayoutResultProxy isEnabledMessage = textFieldState3 != null ? textFieldState3.WakelockPlusApiCompanion.getIsEnabledMessage() : null;
                Intrinsics.checkNotNull(isEnabledMessage);
                TextLayoutResult colorUtilsCompanion = isEnabledMessage.getColorUtilsCompanion();
                Rect rectIsEnabledMessageCompanion = colorUtilsCompanion.FlutterError.IsEnabledMessageCompanion(RangesKt.coerceIn(iIsEnabledMessageCompanion, 0, colorUtilsCompanion.getIsEnabledMessageCompanion().getWakelockPlusApiCodec().length()));
                final long jColorUtils = OffsetKt.ColorUtils(rectIsEnabledMessageCompanion.getColorUtils() + (density.IsEnabledMessageCompanion(TextFieldCursorKt.IsEnabledMessageCompanion()) / 2.0f), rectIsEnabledMessageCompanion.getIsEnabledMessage());
                Modifier modifierColorUtils = SuspendingPointerInputFilterKt.ColorUtils(Modifier.INSTANCE, textDragObserver, new CoreTextFieldKt$TextFieldCursorHandle$1(textDragObserver, textFieldSelectionManager, null));
                composerFlutterError.IsEnabledMessage(-272875135);
                boolean zIsEnabledMessageCompanion2 = composerFlutterError.IsEnabledMessageCompanion(jColorUtils);
                Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
                if (zIsEnabledMessageCompanion2 || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                    objICustomTabsCallback_Parcel = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1
                        @Override // kotlin.jvm.functions.Function1
                        public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            ColorUtilsCompanion(semanticsPropertyReceiver);
                            return Unit.INSTANCE;
                        }

                        public final void ColorUtilsCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            semanticsPropertyReceiver.ColorUtilsCompanion(SelectionHandlesKt.IsEnabledMessage(), new SelectionHandleInfo(Handle.Cursor, jColorUtils, SelectionHandleAnchor.Middle, true, null));
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }
                    };
                    composerFlutterError.FlutterError(objICustomTabsCallback_Parcel);
                }
                composerFlutterError.Messages_gKt();
                AndroidCursorHandle_androidKt.ColorUtils(jColorUtils, modifierColorUtils.FlutterError(new AppendedSemanticsElement(false, (Function1) objICustomTabsCallback_Parcel)), null, composerFlutterError, 384);
            }
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$3
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    CoreTextFieldKt.FlutterError(textFieldSelectionManager, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ColorUtils(TextFieldState textFieldState, TextFieldValue textFieldValue, OffsetMapping offsetMapping) {
        Snapshot.Companion companion = Snapshot.INSTANCE;
        Snapshot snapshotFlutterError = Snapshot.Companion.FlutterError();
        try {
            Snapshot snapshot_CREATION = snapshotFlutterError._CREATION();
            try {
                TextLayoutResultProxy isEnabledMessage = textFieldState.WakelockPlusApiCompanion.getIsEnabledMessage();
                if (isEnabledMessage == null) {
                    return;
                }
                TextInputSession textInputSession = textFieldState.IsEnabledMessageCompanion;
                if (textInputSession == null) {
                    return;
                }
                LayoutCoordinates layoutCoordinates = textFieldState.IsEnabledMessage;
                if (layoutCoordinates == null || !layoutCoordinates.Messages_gKt()) {
                    layoutCoordinates = null;
                }
                LayoutCoordinates layoutCoordinates2 = layoutCoordinates;
                if (layoutCoordinates2 == null) {
                    return;
                }
                TextFieldDelegate.Companion companion2 = TextFieldDelegate.INSTANCE;
                TextFieldDelegate.Companion.ColorUtilsCompanion(textFieldValue, textFieldState.ICustomTabsServiceDefault, isEnabledMessage.getColorUtilsCompanion(), layoutCoordinates2, textInputSession, textFieldState.ColorUtilsCompanion(), offsetMapping);
                Unit unit = Unit.INSTANCE;
            } finally {
                Snapshot.ColorUtilsCompanion(snapshot_CREATION);
            }
        } finally {
            snapshotFlutterError.ColorUtilsCompanion();
        }
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(final TextFieldSelectionManager textFieldSelectionManager, final boolean z, Composer composer, final int i) {
        TextLayoutResultProxy isEnabledMessage;
        TextLayoutResult colorUtilsCompanion;
        Composer composerFlutterError = composer.FlutterError(626339208);
        if (!z) {
            textFieldSelectionManager.WakelockPlusApiCompanion();
        } else {
            TextFieldState textFieldState = textFieldSelectionManager.ToggleMessageCompanion;
            TextLayoutResult textLayoutResult = null;
            if (textFieldState != null && (isEnabledMessage = textFieldState.WakelockPlusApiCompanion.getIsEnabledMessage()) != null && (colorUtilsCompanion = isEnabledMessage.getColorUtilsCompanion()) != null) {
                if (!(textFieldSelectionManager.ToggleMessageCompanion != null ? r3.WakelockPlusApi : true)) {
                    textLayoutResult = colorUtilsCompanion;
                }
            }
            if (textLayoutResult != null) {
                if (!TextRange.ColorUtils(textFieldSelectionManager.ToggleMessage().getIsEnabledMessage())) {
                    int iIsEnabledMessageCompanion = textFieldSelectionManager.FlutterError.IsEnabledMessageCompanion(TextRange.Messages_gKt(textFieldSelectionManager.ToggleMessage().getIsEnabledMessage()));
                    int iIsEnabledMessageCompanion2 = textFieldSelectionManager.FlutterError.IsEnabledMessageCompanion(TextRange.IsEnabledMessage(textFieldSelectionManager.ToggleMessage().getIsEnabledMessage()));
                    ResolvedTextDirection resolvedTextDirectionColorUtilsCompanion = textLayoutResult.FlutterError.ColorUtilsCompanion(iIsEnabledMessageCompanion);
                    ResolvedTextDirection resolvedTextDirectionColorUtilsCompanion2 = textLayoutResult.FlutterError.ColorUtilsCompanion(Math.max(iIsEnabledMessageCompanion2 - 1, 0));
                    composerFlutterError.IsEnabledMessage(-498386751);
                    TextFieldState textFieldState2 = textFieldSelectionManager.ToggleMessageCompanion;
                    if (textFieldState2 != null && textFieldState2.ArtificialStackFrames()) {
                        TextFieldSelectionManagerKt.ColorUtils(true, resolvedTextDirectionColorUtilsCompanion, textFieldSelectionManager, composerFlutterError, 518);
                    }
                    composerFlutterError.Messages_gKt();
                    TextFieldState textFieldState3 = textFieldSelectionManager.ToggleMessageCompanion;
                    if (textFieldState3 != null && textFieldState3.WakelockPlusApiCompanioncodec2()) {
                        TextFieldSelectionManagerKt.ColorUtils(false, resolvedTextDirectionColorUtilsCompanion2, textFieldSelectionManager, composerFlutterError, 518);
                    }
                }
                TextFieldState textFieldState4 = textFieldSelectionManager.ToggleMessageCompanion;
                if (textFieldState4 != null) {
                    if (!Intrinsics.areEqual(textFieldSelectionManager.IsEnabledMessage.ColorUtilsCompanion.getColorUtils(), textFieldSelectionManager.ToggleMessage().ColorUtilsCompanion.getColorUtils())) {
                        textFieldState4.IsEnabledMessageCompanion(false);
                    }
                    if (textFieldState4.ColorUtilsCompanion()) {
                        if (textFieldState4.WakelockPlusApiCodec()) {
                            textFieldSelectionManager.ToggleMessageCompanion();
                        } else {
                            textFieldSelectionManager.WakelockPlusApiCompanion();
                        }
                    }
                }
            }
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$SelectionToolbarAndHandles$2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    CoreTextFieldKt.IsEnabledMessageCompanion(textFieldSelectionManager, z, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
    }

    public static final /* synthetic */ void FlutterError(TextFieldState textFieldState) {
        TextInputSession textInputSession = textFieldState.IsEnabledMessageCompanion;
        if (textInputSession != null) {
            TextFieldDelegate.Companion companion = TextFieldDelegate.INSTANCE;
            TextFieldDelegate.Companion.IsEnabledMessage(textInputSession, textFieldState.getWakelockPlusApiCompanioncodec2(), textFieldState.ToggleMessageCompanion());
        }
        textFieldState.IsEnabledMessageCompanion = null;
    }

    public static final /* synthetic */ void ColorUtilsCompanion(TextFieldState textFieldState, FocusRequester focusRequester, boolean z) {
        SoftwareKeyboardController toggleMessageCompanion;
        if (!textFieldState.ColorUtilsCompanion()) {
            focusRequester.IsEnabledMessage();
        } else {
            if (!z || (toggleMessageCompanion = textFieldState.getToggleMessageCompanion()) == null) {
                return;
            }
            toggleMessageCompanion.IsEnabledMessage();
        }
    }

    public static final /* synthetic */ void FlutterError(TextInputService textInputService, TextFieldState textFieldState, TextFieldValue textFieldValue, ImeOptions imeOptions, OffsetMapping offsetMapping) {
        TextFieldDelegate.Companion companion = TextFieldDelegate.INSTANCE;
        textFieldState.IsEnabledMessageCompanion = TextFieldDelegate.Companion.IsEnabledMessage(textInputService, textFieldValue, textFieldState.getWakelockPlusApiCompanioncodec2(), imeOptions, textFieldState.ToggleMessageCompanion(), textFieldState.IsEnabledMessageCompanion());
        ColorUtils(textFieldState, textFieldValue, offsetMapping);
    }
}
