package androidx.compose.foundation.text2.input.internal.selection;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.TextFieldCursorKt;
import androidx.compose.foundation.text.selection.Selection;
import androidx.compose.foundation.text.selection.SelectionAdjustment;
import androidx.compose.foundation.text.selection.SelectionLayout;
import androidx.compose.foundation.text.selection.SelectionLayoutKt;
import androidx.compose.foundation.text.selection.SelectionManagerKt;
import androidx.compose.foundation.text.selection.TextSelectionDelegateKt;
import androidx.compose.foundation.text2.input.TextFieldCharSequence;
import androidx.compose.foundation.text2.input.TextFieldCharSequenceKt;
import androidx.compose.foundation.text2.input.internal.TextLayoutState;
import androidx.compose.foundation.text2.input.internal.TextLayoutStateKt;
import androidx.compose.foundation.text2.input.internal.TransformedTextFieldState;
import androidx.compose.foundation.text2.input.internal.selection.TextFieldHandleState;
import androidx.compose.foundation.text2.input.internal.undo.TextFieldEditUndoBehavior;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.HapticFeedbackType;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.platform.ClipboardManager;
import androidx.compose.ui.platform.TextToolbar;
import androidx.compose.ui.platform.TextToolbarStatus;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0002\u0010\fJ\b\u0010Z\u001a\u00020[H\u0002J\u0010\u0010\\\u001a\u00020[2\b\b\u0002\u0010]\u001a\u00020\tJ\u0006\u0010^\u001a\u00020[J\u0006\u0010_\u001a\u00020[J\u0006\u0010`\u001a\u00020[J\b\u0010a\u001a\u00020\u001eH\u0002J\u001d\u0010b\u001a\u00020\u00102\u0006\u0010c\u001a\u00020\tH\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bd\u0010eJ\u0010\u0010f\u001a\u00020\u00142\u0006\u0010c\u001a\u00020\tH\u0002J<\u0010g\u001a\u00020h2\u0006\u0010i\u001a\u00020:2\u0006\u0010j\u001a\u00020:2\b\u0010k\u001a\u0004\u0018\u00010h2\u0006\u0010c\u001a\u00020\t2\u0006\u0010l\u001a\u00020mH\u0002ø\u0001\u0000¢\u0006\u0004\bn\u0010oJ\b\u0010p\u001a\u00020[H\u0002J\b\u0010q\u001a\u00020[H\u0002J\u000e\u0010r\u001a\u00020[H\u0086@¢\u0006\u0002\u0010sJ\u000e\u0010t\u001a\u00020[H\u0082@¢\u0006\u0002\u0010sJ\u000e\u0010u\u001a\u00020[H\u0082@¢\u0006\u0002\u0010sJ\u0006\u0010v\u001a\u00020[J\u0010\u0010w\u001a\u00020[2\u0006\u0010x\u001a\u00020\u001eH\u0002J6\u0010y\u001a\u00020[2\u0006\u00102\u001a\u0002032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010Q\u001a\u00020R2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tJ\"\u0010z\u001a\u00020[2\u0006\u0010{\u001a\u00020#2\u0006\u0010|\u001a\u00020\u0010H\u0002ø\u0001\u0000¢\u0006\u0004\b}\u0010~JN\u0010\u007f\u001a\u00020h2\b\u0010\u0080\u0001\u001a\u00030\u0081\u00012\u0007\u0010\u0082\u0001\u001a\u00020:2\u0007\u0010\u0083\u0001\u001a\u00020:2\u0006\u0010c\u001a\u00020\t2\u0006\u0010l\u001a\u00020m2\t\b\u0002\u0010\u0084\u0001\u001a\u00020\tH\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u000f\u0010\u0087\u0001\u001a\u00020[2\u0006\u0010T\u001a\u00020SJ\u0015\u0010\u0088\u0001\u001a\u00020[*\u00030\u0089\u0001H\u0086@¢\u0006\u0003\u0010\u008a\u0001J\u0015\u0010\u008b\u0001\u001a\u00020[*\u00030\u0089\u0001H\u0082@¢\u0006\u0003\u0010\u008a\u0001J\u001d\u0010\u008c\u0001\u001a\u00020[*\u00030\u0089\u00012\u0006\u0010c\u001a\u00020\tH\u0082@¢\u0006\u0003\u0010\u008d\u0001J%\u0010\u008e\u0001\u001a\u00020[*\u00030\u0089\u00012\u000e\u0010\u008f\u0001\u001a\t\u0012\u0004\u0012\u00020[0\u0090\u0001H\u0082@¢\u0006\u0003\u0010\u0091\u0001J5\u0010\u0092\u0001\u001a\u00020[*\u00030\u0089\u00012\u000e\u0010\u008f\u0001\u001a\t\u0012\u0004\u0012\u00020[0\u0090\u00012\u000e\u0010\u0093\u0001\u001a\t\u0012\u0004\u0012\u00020[0\u0090\u0001H\u0082@¢\u0006\u0003\u0010\u0094\u0001J\u0015\u0010\u0095\u0001\u001a\u00020[*\u00030\u0089\u0001H\u0082@¢\u0006\u0003\u0010\u008a\u0001J\u001d\u0010\u0096\u0001\u001a\u00020[*\u00030\u0089\u00012\u0006\u0010c\u001a\u00020\tH\u0086@¢\u0006\u0003\u0010\u008d\u0001J5\u0010\u0097\u0001\u001a\u00020[*\u00030\u0089\u00012\u000e\u0010\u008f\u0001\u001a\t\u0012\u0004\u0012\u00020[0\u0090\u00012\u000e\u0010\u0093\u0001\u001a\t\u0012\u0004\u0012\u00020[0\u0090\u0001H\u0086@¢\u0006\u0003\u0010\u0094\u0001R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u00020\u00108BX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0013\u001a\u00020\u00148FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0019\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010\u001d\u001a\u00020\u001e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u0018\u001a\u0004\b\u001f\u0010 R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R/\u0010$\u001a\u0004\u0018\u00010#2\b\u0010\"\u001a\u0004\u0018\u00010#8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0014\u0010+\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010\u001bR\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010-\u001a\u00020\u00148FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b/\u0010\u0018\u001a\u0004\b.\u0010\u0016R\u0017\u00100\u001a\u00020\u00108Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b1\u0010\u0012R\u0010\u00102\u001a\u0004\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u001b\"\u0004\b4\u00105R+\u00106\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\t8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b8\u0010*\u001a\u0004\b6\u0010\u001b\"\u0004\b7\u00105R\u000e\u00109\u001a\u00020:X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010;\u001a\u0004\u0018\u00010<X\u0082\u000e¢\u0006\u0002\n\u0000R1\u0010=\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u00108B@BX\u0082\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bA\u0010*\u001a\u0004\b>\u0010\u0012\"\u0004\b?\u0010@R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010B\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\t8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bE\u0010*\u001a\u0004\bC\u0010\u001b\"\u0004\bD\u00105R1\u0010F\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u00108B@BX\u0082\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bI\u0010*\u001a\u0004\bG\u0010\u0012\"\u0004\bH\u0010@R\u001b\u0010J\u001a\u00020\u00148FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bL\u0010\u0018\u001a\u0004\bK\u0010\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010M\u001a\u0004\u0018\u00010N8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bO\u0010PR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010Q\u001a\u0004\u0018\u00010RX\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010T\u001a\u00020S2\u0006\u0010\"\u001a\u00020S8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bY\u0010*\u001a\u0004\bU\u0010V\"\u0004\bW\u0010X\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0098\u0001"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/selection/TextFieldSelectionState;", "", "textFieldState", "Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;", "textLayoutState", "Landroidx/compose/foundation/text2/input/internal/TextLayoutState;", "density", "Landroidx/compose/ui/unit/Density;", "enabled", "", "readOnly", "isFocused", "(Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text2/input/internal/TextLayoutState;Landroidx/compose/ui/unit/Density;ZZZ)V", "clipboardManager", "Landroidx/compose/ui/platform/ClipboardManager;", "currentContentVisibleOffset", "Landroidx/compose/ui/geometry/Offset;", "getCurrentContentVisibleOffset-F1C5BW0", "()J", "cursorHandle", "Landroidx/compose/foundation/text2/input/internal/selection/TextFieldHandleState;", "getCursorHandle", "()Landroidx/compose/foundation/text2/input/internal/selection/TextFieldHandleState;", "cursorHandle$delegate", "Landroidx/compose/runtime/State;", "cursorHandleInBounds", "getCursorHandleInBounds", "()Z", "cursorHandleInBounds$delegate", "cursorRect", "Landroidx/compose/ui/geometry/Rect;", "getCursorRect", "()Landroidx/compose/ui/geometry/Rect;", "cursorRect$delegate", "<set-?>", "Landroidx/compose/foundation/text/Handle;", "draggingHandle", "getDraggingHandle", "()Landroidx/compose/foundation/text/Handle;", "setDraggingHandle", "(Landroidx/compose/foundation/text/Handle;)V", "draggingHandle$delegate", "Landroidx/compose/runtime/MutableState;", "editable", "getEditable", "endSelectionHandle", "getEndSelectionHandle", "endSelectionHandle$delegate", "handleDragPosition", "getHandleDragPosition-F1C5BW0", "hapticFeedBack", "Landroidx/compose/ui/hapticfeedback/HapticFeedback;", "setFocused", "(Z)V", "isInTouchMode", "setInTouchMode", "isInTouchMode$delegate", "previousRawDragOffset", "", "previousSelectionLayout", "Landroidx/compose/foundation/text/selection/SelectionLayout;", "rawHandleDragPosition", "getRawHandleDragPosition-F1C5BW0", "setRawHandleDragPosition-k-4lQ0M", "(J)V", "rawHandleDragPosition$delegate", "showCursorHandle", "getShowCursorHandle", "setShowCursorHandle", "showCursorHandle$delegate", "startContentVisibleOffset", "getStartContentVisibleOffset-F1C5BW0", "setStartContentVisibleOffset-k-4lQ0M", "startContentVisibleOffset$delegate", "startSelectionHandle", "getStartSelectionHandle", "startSelectionHandle$delegate", "textLayoutCoordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "getTextLayoutCoordinates", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "textToolbar", "Landroidx/compose/ui/platform/TextToolbar;", "Landroidx/compose/foundation/text2/input/internal/selection/TextToolbarState;", "textToolbarState", "getTextToolbarState", "()Landroidx/compose/foundation/text2/input/internal/selection/TextToolbarState;", "setTextToolbarState", "(Landroidx/compose/foundation/text2/input/internal/selection/TextToolbarState;)V", "textToolbarState$delegate", "clearHandleDragging", "", "copy", "cancelSelection", "cut", "deselect", "dispose", "getContentRect", "getHandlePosition", "isStartHandle", "getHandlePosition-tuRUvjQ", "(Z)J", "getSelectionHandleState", "getTextFieldSelection", "Landroidx/compose/ui/text/TextRange;", "rawStartOffset", "rawEndOffset", "previousSelection", "adjustment", "Landroidx/compose/foundation/text/selection/SelectionAdjustment;", "getTextFieldSelection-qeG_v_k", "(IILandroidx/compose/ui/text/TextRange;ZLandroidx/compose/foundation/text/selection/SelectionAdjustment;)J", "hideTextToolbar", "markStartContentVisibleOffset", "observeChanges", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeTextChanges", "observeTextToolbarVisibility", "paste", "showTextToolbar", "contentRect", "update", "updateHandleDragging", "handle", "position", "updateHandleDragging-Uv8p0NA", "(Landroidx/compose/foundation/text/Handle;J)V", "updateSelection", "textFieldCharSequence", "Landroidx/compose/foundation/text2/input/TextFieldCharSequence;", "startOffset", "endOffset", "allowPreviousSelectionCollapsed", "updateSelection-QNhciaU", "(Landroidx/compose/foundation/text2/input/TextFieldCharSequence;IIZLandroidx/compose/foundation/text/selection/SelectionAdjustment;Z)J", "updateTextToolbarState", "cursorHandleGestures", "Landroidx/compose/ui/input/pointer/PointerInputScope;", "(Landroidx/compose/ui/input/pointer/PointerInputScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "detectCursorHandleDragGestures", "detectSelectionHandleDragGestures", "(Landroidx/compose/ui/input/pointer/PointerInputScope;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "detectTextFieldLongPressAndAfterDrag", "requestFocus", "Lkotlin/Function0;", "(Landroidx/compose/ui/input/pointer/PointerInputScope;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "detectTextFieldTapGestures", "showKeyboard", "(Landroidx/compose/ui/input/pointer/PointerInputScope;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "detectTouchMode", "selectionHandleGestures", "textFieldGestures", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextFieldSelectionState {
    private int ArtificialStackFrames;
    public HapticFeedback ColorUtils;
    public ClipboardManager ColorUtilsCompanion;
    private final MutableState CoroutineDebuggingKt;
    public Density FlutterError;
    private final State ICustomTabsCallback;
    private final MutableState ICustomTabsCallbackDefault;
    private final TextLayoutState ICustomTabsCallback_Parcel;
    private final MutableState ICustomTabsService;
    public boolean IsEnabledMessage;
    public boolean IsEnabledMessageCompanion;
    public boolean Messages_gKt;
    private final State ToggleMessage;
    private final State ToggleMessageCompanion;
    public TextToolbar WakelockPlusApi;
    private final State WakelockPlusApiCodec;
    public final TransformedTextFieldState WakelockPlusApiCompanion;
    private final MutableState WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final MutableState WakelockPlusApiCompanionExternalSyntheticLambda1 = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Boolean.TRUE, null, 2, null);
    private final State WakelockPlusApiCompanioncodec2;
    private SelectionLayout _BOUNDARY;
    private final MutableState _CREATION;

    public TextFieldSelectionState(TransformedTextFieldState transformedTextFieldState, TextLayoutState textLayoutState, Density density, boolean z, boolean z2, boolean z3) {
        this.WakelockPlusApiCompanion = transformedTextFieldState;
        this.ICustomTabsCallback_Parcel = textLayoutState;
        this.FlutterError = density;
        this.IsEnabledMessage = z;
        this.Messages_gKt = z2;
        this.IsEnabledMessageCompanion = z3;
        Offset.Companion companion = Offset.ColorUtilsCompanion;
        this.CoroutineDebuggingKt = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Offset.ColorUtilsCompanion(Offset.Companion.ColorUtilsCompanion()), null, 2, null);
        Offset.Companion companion2 = Offset.ColorUtilsCompanion;
        this.ICustomTabsCallbackDefault = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Offset.ColorUtilsCompanion(Offset.Companion.ColorUtilsCompanion()), null, 2, null);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(null, null, 2, null);
        this._CREATION = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Boolean.FALSE, null, 2, null);
        this.ICustomTabsService = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(TextToolbarState.None, null, 2, null);
        this.ArtificialStackFrames = -1;
        this.ToggleMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(new Function0<TextFieldHandleState>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$cursorHandle$2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
            public final TextFieldHandleState invoke() {
                TextFieldCharSequence textFieldCharSequenceColorUtils = this.IsEnabledMessageCompanion.WakelockPlusApiCompanion.ColorUtils();
                if (!this.IsEnabledMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda0() || !TextRange.ColorUtils(textFieldCharSequenceColorUtils.getColorUtilsCompanion()) || textFieldCharSequenceColorUtils.length() <= 0 || (this.IsEnabledMessageCompanion.ColorUtils() != Handle.Cursor && !this.IsEnabledMessageCompanion.WakelockPlusApiCompanioncodec2())) {
                    TextFieldHandleState.Companion companion3 = TextFieldHandleState.INSTANCE;
                    return TextFieldHandleState.Companion.FlutterError();
                }
                Rect rectColorUtilsCompanion = this.IsEnabledMessageCompanion.ColorUtilsCompanion();
                return new TextFieldHandleState(true, OffsetKt.ColorUtils(rectColorUtilsCompanion.ColorUtils + ((rectColorUtilsCompanion.IsEnabledMessageCompanion - rectColorUtilsCompanion.ColorUtils) / 2.0f), rectColorUtilsCompanion.IsEnabledMessage), ResolvedTextDirection.Ltr, false, null);
            }

            {
                super(0);
            }
        });
        this.ToggleMessage = SnapshotStateKt.IsEnabledMessageCompanion(SnapshotStateKt.WakelockPlusApiCompanion(), new Function0<Boolean>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$cursorHandleInBounds$2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                Rect rectColorUtilsCompanion;
                Snapshot.Companion companion3 = Snapshot.INSTANCE;
                TextFieldSelectionState textFieldSelectionState = this.FlutterError;
                Snapshot snapshotFlutterError = Snapshot.Companion.FlutterError();
                try {
                    Snapshot snapshot_CREATION = snapshotFlutterError._CREATION();
                    try {
                        Rect rectColorUtilsCompanion2 = textFieldSelectionState.ColorUtilsCompanion();
                        long jColorUtils = OffsetKt.ColorUtils(rectColorUtilsCompanion2.ColorUtils + ((rectColorUtilsCompanion2.IsEnabledMessageCompanion - rectColorUtilsCompanion2.ColorUtils) / 2.0f), rectColorUtilsCompanion2.IsEnabledMessage);
                        snapshotFlutterError.ColorUtilsCompanion();
                        LayoutCoordinates layoutCoordinatesMessages_gKt = TextFieldSelectionState.Messages_gKt(this.FlutterError);
                        return Boolean.valueOf((layoutCoordinatesMessages_gKt == null || (rectColorUtilsCompanion = SelectionManagerKt.ColorUtilsCompanion(layoutCoordinatesMessages_gKt)) == null) ? false : SelectionManagerKt.ColorUtils(rectColorUtilsCompanion, jColorUtils));
                    } finally {
                        Snapshot.ColorUtilsCompanion(snapshot_CREATION);
                    }
                } catch (Throwable th) {
                    snapshotFlutterError.ColorUtilsCompanion();
                    throw th;
                }
            }

            {
                super(0);
            }
        });
        this.WakelockPlusApiCodec = SnapshotStateKt.IsEnabledMessageCompanion(new Function0<Rect>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$cursorRect$2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
            public final Rect invoke() {
                float isEnabledMessageCompanion;
                TextLayoutResult textLayoutResultIsEnabledMessageCompanion = this.IsEnabledMessageCompanion.ICustomTabsCallback_Parcel.IsEnabledMessageCompanion();
                if (textLayoutResultIsEnabledMessageCompanion == null) {
                    Rect.Companion companion3 = Rect.INSTANCE;
                    return Rect.Companion.ColorUtilsCompanion();
                }
                TextFieldCharSequence textFieldCharSequenceColorUtils = this.IsEnabledMessageCompanion.WakelockPlusApiCompanion.ColorUtils();
                if (!TextRange.ColorUtils(textFieldCharSequenceColorUtils.getColorUtilsCompanion())) {
                    Rect.Companion companion4 = Rect.INSTANCE;
                    return Rect.Companion.ColorUtilsCompanion();
                }
                Rect rectIsEnabledMessageCompanion = textLayoutResultIsEnabledMessageCompanion.FlutterError.IsEnabledMessageCompanion(TextRange.Messages_gKt(textFieldCharSequenceColorUtils.getColorUtilsCompanion()));
                float fIsEnabledMessageCompanion = this.IsEnabledMessageCompanion.FlutterError.IsEnabledMessageCompanion(TextFieldCursorKt.IsEnabledMessageCompanion());
                if (textLayoutResultIsEnabledMessageCompanion.getIsEnabledMessageCompanion().getColorUtils() == LayoutDirection.Ltr) {
                    isEnabledMessageCompanion = rectIsEnabledMessageCompanion.getColorUtils() + (fIsEnabledMessageCompanion / 2.0f);
                } else {
                    isEnabledMessageCompanion = rectIsEnabledMessageCompanion.getIsEnabledMessageCompanion() - (fIsEnabledMessageCompanion / 2.0f);
                }
                float f = fIsEnabledMessageCompanion / 2.0f;
                float fCoerceAtLeast = RangesKt.coerceAtLeast(RangesKt.coerceAtMost(isEnabledMessageCompanion, IntSize.ColorUtilsCompanion(textLayoutResultIsEnabledMessageCompanion.getToggleMessageCompanion()) - f), f);
                return new Rect(fCoerceAtLeast - f, rectIsEnabledMessageCompanion.getFlutterError(), fCoerceAtLeast + f, rectIsEnabledMessageCompanion.getIsEnabledMessage());
            }

            {
                super(0);
            }
        });
        this.ICustomTabsCallback = SnapshotStateKt.IsEnabledMessageCompanion(new Function0<TextFieldHandleState>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$startSelectionHandle$2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
            public final TextFieldHandleState invoke() {
                return TextFieldSelectionState.ColorUtilsCompanion(this.IsEnabledMessage, true);
            }

            {
                super(0);
            }
        });
        this.WakelockPlusApiCompanioncodec2 = SnapshotStateKt.IsEnabledMessageCompanion(new Function0<TextFieldHandleState>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$endSelectionHandle$2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
            public final TextFieldHandleState invoke() {
                return TextFieldSelectionState.ColorUtilsCompanion(this.FlutterError, false);
            }

            {
                super(0);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ androidx.compose.ui.geometry.Rect ColorUtilsCompanion(androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState r11) {
        /*
            Method dump skipped, instruction units count: 315
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.ColorUtilsCompanion(androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState):androidx.compose.ui.geometry.Rect");
    }

    public static final /* synthetic */ void FlutterError(final TextFieldSelectionState textFieldSelectionState, Rect rect) {
        ClipboardManager clipboardManager;
        long colorUtilsCompanion = textFieldSelectionState.WakelockPlusApiCompanion.ColorUtils().getColorUtilsCompanion();
        Function0<Unit> function0 = ((textFieldSelectionState.IsEnabledMessage && !textFieldSelectionState.Messages_gKt) && (clipboardManager = textFieldSelectionState.ColorUtilsCompanion) != null && clipboardManager.ColorUtilsCompanion()) ? new Function0<Unit>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$showTextToolbar$paste$1
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                ColorUtilsCompanion();
                return Unit.INSTANCE;
            }

            public final void ColorUtilsCompanion() {
                this.IsEnabledMessage.ToggleMessage();
                this.IsEnabledMessage.ColorUtilsCompanion(TextToolbarState.None);
            }

            {
                super(0);
            }
        } : null;
        Function0<Unit> function02 = !TextRange.ColorUtils(colorUtilsCompanion) ? new Function0<Unit>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$showTextToolbar$copy$1
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                FlutterError();
                return Unit.INSTANCE;
            }

            public final void FlutterError() {
                this.ColorUtilsCompanion.ColorUtils(true);
                this.ColorUtilsCompanion.ColorUtilsCompanion(TextToolbarState.None);
            }

            {
                super(0);
            }
        } : null;
        Function0<Unit> function03 = (TextRange.ColorUtils(colorUtilsCompanion) || !textFieldSelectionState.IsEnabledMessage || textFieldSelectionState.Messages_gKt) ? null : new Function0<Unit>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$showTextToolbar$cut$1
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                IsEnabledMessage();
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessage() {
                this.IsEnabledMessageCompanion.FlutterError();
                this.IsEnabledMessageCompanion.ColorUtilsCompanion(TextToolbarState.None);
            }

            {
                super(0);
            }
        };
        Function0<Unit> function04 = TextRange.FlutterError(colorUtilsCompanion) != textFieldSelectionState.WakelockPlusApiCompanion.ColorUtils().length() ? new Function0<Unit>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$showTextToolbar$selectAll$1
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                ColorUtils();
                return Unit.INSTANCE;
            }

            /* JADX WARN: Removed duplicated region for block: B:8:0x0057  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void ColorUtils() {
                /*
                    r8 = this;
                    androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState r0 = r8.FlutterError
                    androidx.compose.foundation.text2.input.internal.TransformedTextFieldState r0 = androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.WakelockPlusApi(r0)
                    androidx.compose.foundation.text2.input.TextFieldState r1 = r0.IsEnabledMessageCompanion
                    androidx.compose.foundation.text2.input.InputTransformation r0 = r0.ColorUtilsCompanion
                    androidx.compose.foundation.text2.input.internal.undo.TextFieldEditUndoBehavior r2 = androidx.compose.foundation.text2.input.internal.undo.TextFieldEditUndoBehavior.MergeIfPossible
                    androidx.compose.foundation.text2.input.TextFieldCharSequence r3 = r1.FlutterError()
                    androidx.compose.foundation.text2.input.internal.EditingBuffer r4 = r1.IsEnabledMessage
                    androidx.compose.foundation.text2.input.internal.ChangeTracker r4 = r4.getFlutterError()
                    androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.text2.input.internal.ChangeTracker$Change> r4 = r4.IsEnabledMessage
                    r4.FlutterError()
                    androidx.compose.foundation.text2.input.internal.EditingBuffer r4 = r1.IsEnabledMessage
                    androidx.compose.foundation.text2.input.internal.PartialGapBuffer r5 = r4.ColorUtils
                    int r5 = r5.length()
                    r6 = 0
                    r4.ColorUtilsCompanion(r6, r5)
                    androidx.compose.foundation.text2.input.internal.EditingBuffer r4 = r1.IsEnabledMessage
                    androidx.compose.foundation.text2.input.internal.ChangeTracker r4 = r4.getFlutterError()
                    androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.text2.input.internal.ChangeTracker$Change> r4 = r4.IsEnabledMessage
                    int r4 = r4.ColorUtils
                    if (r4 != 0) goto L57
                    long r4 = r3.getColorUtilsCompanion()
                    androidx.compose.foundation.text2.input.internal.EditingBuffer r6 = r1.IsEnabledMessage
                    int r7 = r6.WakelockPlusApiCompanion
                    int r6 = r6.Messages_gKt
                    long r6 = androidx.compose.ui.text.TextRangeKt.FlutterError(r7, r6)
                    boolean r4 = androidx.compose.ui.text.TextRange.ColorUtils(r4, r6)
                    if (r4 == 0) goto L57
                    androidx.compose.ui.text.TextRange r4 = r3.getIsEnabledMessageCompanion()
                    androidx.compose.foundation.text2.input.internal.EditingBuffer r5 = r1.IsEnabledMessage
                    androidx.compose.ui.text.TextRange r5 = r5.IsEnabledMessage()
                    boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
                    if (r4 != 0) goto L5b
                L57:
                    r4 = 1
                    androidx.compose.foundation.text2.input.TextFieldState.IsEnabledMessage(r1, r3, r0, r4, r2)
                L5b:
                    androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState r0 = r8.FlutterError
                    androidx.compose.foundation.text2.input.internal.selection.TextToolbarState r1 = androidx.compose.foundation.text2.input.internal.selection.TextToolbarState.Selection
                    r0.ColorUtilsCompanion(r1)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$showTextToolbar$selectAll$1.ColorUtils():void");
            }

            {
                super(0);
            }
        } : null;
        TextToolbar textToolbar = textFieldSelectionState.WakelockPlusApi;
        if (textToolbar != null) {
            textToolbar.IsEnabledMessageCompanion(rect, function02, function0, function03, function04);
        }
    }

    public static final /* synthetic */ LayoutCoordinates Messages_gKt(TextFieldSelectionState textFieldSelectionState) {
        LayoutCoordinates layoutCoordinatesIsEnabledMessage = textFieldSelectionState.ICustomTabsCallback_Parcel.IsEnabledMessage();
        if (layoutCoordinatesIsEnabledMessage == null || !layoutCoordinatesIsEnabledMessage.Messages_gKt()) {
            return null;
        }
        return layoutCoordinatesIsEnabledMessage;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean ToggleMessageCompanion() {
        return ((Boolean) this.WakelockPlusApiCompanionExternalSyntheticLambda1.getIsEnabledMessage()).booleanValue();
    }

    private final void ColorUtilsCompanion(long j) {
        this.CoroutineDebuggingKt.IsEnabledMessage(Offset.ColorUtilsCompanion(j));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final long WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return ((Offset) this.CoroutineDebuggingKt.getIsEnabledMessage()).ColorUtils;
    }

    private final long WakelockPlusApiCodec() {
        Rect rectColorUtilsCompanion;
        LayoutCoordinates layoutCoordinatesIsEnabledMessage = this.ICustomTabsCallback_Parcel.IsEnabledMessage();
        if (layoutCoordinatesIsEnabledMessage == null || !layoutCoordinatesIsEnabledMessage.Messages_gKt()) {
            layoutCoordinatesIsEnabledMessage = null;
        }
        if (layoutCoordinatesIsEnabledMessage == null || (rectColorUtilsCompanion = SelectionManagerKt.ColorUtilsCompanion(layoutCoordinatesIsEnabledMessage)) == null) {
            Offset.Companion companion = Offset.ColorUtilsCompanion;
            return Offset.Companion.ColorUtilsCompanion();
        }
        return OffsetKt.ColorUtils(rectColorUtilsCompanion.ColorUtils, rectColorUtilsCompanion.FlutterError);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final long ArtificialStackFrames() {
        return ((Offset) this.ICustomTabsCallbackDefault.getIsEnabledMessage()).ColorUtils;
    }

    private final void IsEnabledMessageCompanion(long j) {
        this.ICustomTabsCallbackDefault.IsEnabledMessage(Offset.ColorUtilsCompanion(j));
    }

    public final long Messages_gKt() {
        if (OffsetKt.ColorUtilsCompanion(ArtificialStackFrames())) {
            Offset.Companion companion = Offset.ColorUtilsCompanion;
            return Offset.Companion.ColorUtilsCompanion();
        }
        if (OffsetKt.ColorUtilsCompanion(WakelockPlusApiCompanionExternalSyntheticLambda1())) {
            return TextLayoutStateKt.IsEnabledMessageCompanion(this.ICustomTabsCallback_Parcel, ArtificialStackFrames());
        }
        return Offset.ColorUtilsCompanion(Offset.ColorUtils(ArtificialStackFrames(), WakelockPlusApiCodec()), WakelockPlusApiCompanionExternalSyntheticLambda1());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Handle ColorUtils() {
        return (Handle) this.WakelockPlusApiCompanionExternalSyntheticLambda0.getIsEnabledMessage();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean WakelockPlusApiCompanionExternalSyntheticLambda0() {
        return ((Boolean) this._CREATION.getIsEnabledMessage()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final TextToolbarState _BOUNDARY() {
        return (TextToolbarState) this.ICustomTabsService.getIsEnabledMessage();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ColorUtils(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r6 instanceof androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$observeChanges$1
            if (r0 == 0) goto L14
            r0 = r6
            androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$observeChanges$1 r0 = (androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$observeChanges$1) r0
            int r1 = r0.ColorUtils
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.ColorUtils
            int r6 = r6 + r2
            r0.ColorUtils = r6
            goto L19
        L14:
            androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$observeChanges$1 r0 = new androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$observeChanges$1
            r0.<init>(r5, r6)
        L19:
            java.lang.Object r6 = r0.FlutterError
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.ColorUtils
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 != r4) goto L31
            java.lang.Object r0 = r0.ColorUtilsCompanion
            androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState r0 = (androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState) r0
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L2f
            goto L50
        L2f:
            r6 = move-exception
            goto L63
        L31:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L39:
            kotlin.ResultKt.throwOnFailure(r6)
            androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$observeChanges$2 r6 = new androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$observeChanges$2     // Catch: java.lang.Throwable -> L61
            r2 = 0
            r6.<init>(r5, r2)     // Catch: java.lang.Throwable -> L61
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6     // Catch: java.lang.Throwable -> L61
            r0.ColorUtilsCompanion = r5     // Catch: java.lang.Throwable -> L61
            r0.ColorUtils = r4     // Catch: java.lang.Throwable -> L61
            java.lang.Object r6 = kotlinx.coroutines.CoroutineScopeKt.IsEnabledMessageCompanion(r6, r0)     // Catch: java.lang.Throwable -> L61
            if (r6 != r1) goto L4f
            return r1
        L4f:
            r0 = r5
        L50:
            r0.FlutterError(r3)
            androidx.compose.foundation.text2.input.internal.selection.TextToolbarState r6 = r0._BOUNDARY()
            androidx.compose.foundation.text2.input.internal.selection.TextToolbarState r1 = androidx.compose.foundation.text2.input.internal.selection.TextToolbarState.None
            if (r6 == r1) goto L5e
            r0.IsEnabledMessageCompanion()
        L5e:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L61:
            r6 = move-exception
            r0 = r5
        L63:
            r0.FlutterError(r3)
            androidx.compose.foundation.text2.input.internal.selection.TextToolbarState r1 = r0._BOUNDARY()
            androidx.compose.foundation.text2.input.internal.selection.TextToolbarState r2 = androidx.compose.foundation.text2.input.internal.selection.TextToolbarState.None
            if (r1 == r2) goto L71
            r0.IsEnabledMessageCompanion()
        L71:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.ColorUtils(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object IsEnabledMessageCompanion(androidx.compose.ui.input.pointer.PointerInputScope r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) throws java.lang.Throwable {
        /*
            r9 = this;
            boolean r0 = r11 instanceof androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$1
            if (r0 == 0) goto L14
            r0 = r11
            androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$1 r0 = (androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$1) r0
            int r1 = r0.FlutterError
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r11 = r0.FlutterError
            int r11 = r11 + r2
            r0.FlutterError = r11
            goto L19
        L14:
            androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$1 r0 = new androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$1
            r0.<init>(r9, r11)
        L19:
            r6 = r0
            java.lang.Object r11 = r6.IsEnabledMessage
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.FlutterError
            r2 = 1
            if (r1 == 0) goto L42
            if (r1 != r2) goto L3a
            java.lang.Object r10 = r6.ColorUtils
            kotlin.jvm.internal.Ref$LongRef r10 = (kotlin.jvm.internal.Ref.LongRef) r10
            java.lang.Object r0 = r6.IsEnabledMessageCompanion
            kotlin.jvm.internal.Ref$LongRef r0 = (kotlin.jvm.internal.Ref.LongRef) r0
            java.lang.Object r1 = r6.ColorUtilsCompanion
            androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState r1 = (androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState) r1
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Throwable -> L37
            goto L96
        L37:
            r11 = move-exception
            goto La1
        L3a:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L42:
            kotlin.ResultKt.throwOnFailure(r11)
            kotlin.jvm.internal.Ref$LongRef r11 = new kotlin.jvm.internal.Ref$LongRef
            r11.<init>()
            androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.ColorUtilsCompanion
            long r3 = androidx.compose.ui.geometry.Offset.Companion.ColorUtilsCompanion()
            r11.element = r3
            kotlin.jvm.internal.Ref$LongRef r7 = new kotlin.jvm.internal.Ref$LongRef
            r7.<init>()
            androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.ColorUtilsCompanion
            long r3 = androidx.compose.ui.geometry.Offset.Companion.ColorUtilsCompanion()
            r7.element = r3
            androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$2 r1 = new androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$2     // Catch: java.lang.Throwable -> L9c
            r1.<init>()     // Catch: java.lang.Throwable -> L9c
            r3 = r1
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3     // Catch: java.lang.Throwable -> L9c
            androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$3 r1 = new androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$3     // Catch: java.lang.Throwable -> L9c
            r1.<init>()     // Catch: java.lang.Throwable -> L9c
            r4 = r1
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4     // Catch: java.lang.Throwable -> L9c
            androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$4 r1 = new androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$4     // Catch: java.lang.Throwable -> L9c
            r1.<init>()     // Catch: java.lang.Throwable -> L9c
            r5 = r1
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5     // Catch: java.lang.Throwable -> L9c
            androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$5 r1 = new androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$5     // Catch: java.lang.Throwable -> L9c
            r1.<init>()     // Catch: java.lang.Throwable -> L9c
            r8 = r1
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8     // Catch: java.lang.Throwable -> L9c
            r6.ColorUtilsCompanion = r9     // Catch: java.lang.Throwable -> L9c
            r6.IsEnabledMessageCompanion = r11     // Catch: java.lang.Throwable -> L9c
            r6.ColorUtils = r7     // Catch: java.lang.Throwable -> L9c
            r6.FlutterError = r2     // Catch: java.lang.Throwable -> L9c
            r1 = r10
            r2 = r3
            r3 = r4
            r4 = r5
            r5 = r8
            java.lang.Object r10 = androidx.compose.foundation.gestures.DragGestureDetectorKt.IsEnabledMessageCompanion(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L9c
            if (r10 != r0) goto L93
            return r0
        L93:
            r1 = r9
            r0 = r11
            r10 = r7
        L96:
            ColorUtils(r0, r10, r1)
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        L9c:
            r10 = move-exception
            r1 = r9
            r0 = r11
            r11 = r10
            r10 = r7
        La1:
            ColorUtils(r0, r10, r1)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.IsEnabledMessageCompanion(androidx.compose.ui.input.pointer.PointerInputScope, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ColorUtils(Ref.LongRef longRef, Ref.LongRef longRef2, TextFieldSelectionState textFieldSelectionState) {
        if (OffsetKt.IsEnabledMessage(longRef.element)) {
            Offset.Companion companion = Offset.ColorUtilsCompanion;
            longRef.element = Offset.Companion.ColorUtilsCompanion();
            Offset.Companion companion2 = Offset.ColorUtilsCompanion;
            longRef2.element = Offset.Companion.ColorUtilsCompanion();
            textFieldSelectionState.ColorUtils((Handle) null);
            Offset.Companion companion3 = Offset.ColorUtilsCompanion;
            textFieldSelectionState.IsEnabledMessageCompanion(Offset.Companion.ColorUtilsCompanion());
            Offset.Companion companion4 = Offset.ColorUtilsCompanion;
            textFieldSelectionState.ColorUtilsCompanion(Offset.Companion.ColorUtilsCompanion());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object IsEnabledMessage(androidx.compose.ui.input.pointer.PointerInputScope r18, final boolean r19, kotlin.coroutines.Continuation<? super kotlin.Unit> r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 239
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState.IsEnabledMessage(androidx.compose.ui.input.pointer.PointerInputScope, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ColorUtils(Ref.LongRef longRef, TextFieldSelectionState textFieldSelectionState, Ref.LongRef longRef2) {
        if (OffsetKt.IsEnabledMessage(longRef.element)) {
            textFieldSelectionState.ColorUtils((Handle) null);
            Offset.Companion companion = Offset.ColorUtilsCompanion;
            textFieldSelectionState.IsEnabledMessageCompanion(Offset.Companion.ColorUtilsCompanion());
            Offset.Companion companion2 = Offset.ColorUtilsCompanion;
            textFieldSelectionState.ColorUtilsCompanion(Offset.Companion.ColorUtilsCompanion());
            Offset.Companion companion3 = Offset.ColorUtilsCompanion;
            longRef.element = Offset.Companion.ColorUtilsCompanion();
            Offset.Companion companion4 = Offset.ColorUtilsCompanion;
            longRef2.element = Offset.Companion.IsEnabledMessageCompanion();
            textFieldSelectionState.ArtificialStackFrames = -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long ColorUtilsCompanion(boolean z) {
        int iIsEnabledMessage;
        TextLayoutResult textLayoutResultIsEnabledMessageCompanion = this.ICustomTabsCallback_Parcel.IsEnabledMessageCompanion();
        if (textLayoutResultIsEnabledMessageCompanion == null) {
            Offset.Companion companion = Offset.ColorUtilsCompanion;
            return Offset.Companion.IsEnabledMessageCompanion();
        }
        long colorUtilsCompanion = this.WakelockPlusApiCompanion.ColorUtils().getColorUtilsCompanion();
        if (z) {
            iIsEnabledMessage = TextRange.Messages_gKt(colorUtilsCompanion);
        } else {
            iIsEnabledMessage = TextRange.IsEnabledMessage(colorUtilsCompanion);
        }
        return TextSelectionDelegateKt.IsEnabledMessageCompanion(textLayoutResultIsEnabledMessageCompanion, iIsEnabledMessage, z, TextRange.WakelockPlusApi(colorUtilsCompanion));
    }

    public final void FlutterError() {
        TextFieldCharSequence textFieldCharSequenceColorUtils = this.WakelockPlusApiCompanion.ColorUtils();
        if (TextRange.ColorUtils(textFieldCharSequenceColorUtils.getColorUtilsCompanion())) {
            return;
        }
        ClipboardManager clipboardManager = this.ColorUtilsCompanion;
        if (clipboardManager != null) {
            clipboardManager.FlutterError(new AnnotatedString(TextFieldCharSequenceKt.ColorUtilsCompanion(textFieldCharSequenceColorUtils).toString(), null, null, 6, null));
        }
        this.WakelockPlusApiCompanion.IsEnabledMessageCompanion();
    }

    public final void ColorUtils(boolean z) {
        TextFieldCharSequence textFieldCharSequenceColorUtils = this.WakelockPlusApiCompanion.ColorUtils();
        if (TextRange.ColorUtils(textFieldCharSequenceColorUtils.getColorUtilsCompanion())) {
            return;
        }
        ClipboardManager clipboardManager = this.ColorUtilsCompanion;
        if (clipboardManager != null) {
            clipboardManager.FlutterError(new AnnotatedString(TextFieldCharSequenceKt.ColorUtilsCompanion(textFieldCharSequenceColorUtils).toString(), null, null, 6, null));
        }
        if (z) {
            this.WakelockPlusApiCompanion.IsEnabledMessage();
        }
    }

    public final void ToggleMessage() {
        AnnotatedString annotatedStringColorUtils;
        String colorUtils;
        ClipboardManager clipboardManager = this.ColorUtilsCompanion;
        if (clipboardManager == null || (annotatedStringColorUtils = clipboardManager.ColorUtils()) == null || (colorUtils = annotatedStringColorUtils.getColorUtils()) == null) {
            return;
        }
        TransformedTextFieldState.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion, colorUtils, false, TextFieldEditUndoBehavior.NeverMerge, 2);
    }

    public final void IsEnabledMessageCompanion() {
        TextToolbar textToolbar;
        TextToolbar textToolbar2 = this.WakelockPlusApi;
        if ((textToolbar2 != null ? textToolbar2.getColorUtilsCompanion() : null) != TextToolbarStatus.Shown || (textToolbar = this.WakelockPlusApi) == null) {
            return;
        }
        textToolbar.ColorUtilsCompanion();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long FlutterError(TextFieldCharSequence textFieldCharSequence, int i, int i2, boolean z, SelectionAdjustment selectionAdjustment, boolean z2) {
        HapticFeedback hapticFeedback;
        TextRange textRangeColorUtilsCompanion = TextRange.ColorUtilsCompanion(textFieldCharSequence.getColorUtilsCompanion());
        if (TextRange.ColorUtils(textRangeColorUtilsCompanion.Messages_gKt)) {
            textRangeColorUtilsCompanion = null;
        }
        long jFlutterError = FlutterError(i, i2, textRangeColorUtilsCompanion, z, selectionAdjustment);
        if (TextRange.ColorUtils(jFlutterError, textFieldCharSequence.getColorUtilsCompanion())) {
            return jFlutterError;
        }
        boolean z3 = TextRange.WakelockPlusApi(jFlutterError) != TextRange.WakelockPlusApi(textFieldCharSequence.getColorUtilsCompanion()) && TextRange.ColorUtils(TextRangeKt.FlutterError(TextRange.IsEnabledMessage(jFlutterError), TextRange.Messages_gKt(jFlutterError)), textFieldCharSequence.getColorUtilsCompanion());
        if (ToggleMessageCompanion() && !z3 && (hapticFeedback = this.ColorUtils) != null) {
            HapticFeedbackType.Companion companion = HapticFeedbackType.INSTANCE;
            hapticFeedback.FlutterError(HapticFeedbackType.Companion.ColorUtils());
        }
        return jFlutterError;
    }

    private final long FlutterError(int i, int i2, TextRange textRange, boolean z, SelectionAdjustment selectionAdjustment) {
        long jFlutterError;
        TextLayoutResult textLayoutResultIsEnabledMessageCompanion = this.ICustomTabsCallback_Parcel.IsEnabledMessageCompanion();
        if (textLayoutResultIsEnabledMessageCompanion == null) {
            TextRange.Companion companion = TextRange.INSTANCE;
            return TextRange.Companion.FlutterError();
        }
        if (textRange == null) {
            SelectionAdjustment.Companion companion2 = SelectionAdjustment.INSTANCE;
            if (Intrinsics.areEqual(selectionAdjustment, SelectionAdjustment.Companion.ColorUtils())) {
                return TextRangeKt.FlutterError(i, i2);
            }
        }
        int i3 = this.ArtificialStackFrames;
        if (textRange == null) {
            TextRange.Companion companion3 = TextRange.INSTANCE;
            jFlutterError = TextRange.Companion.FlutterError();
        } else {
            jFlutterError = textRange.Messages_gKt;
        }
        SelectionLayout selectionLayoutFlutterError = SelectionLayoutKt.FlutterError(textLayoutResultIsEnabledMessageCompanion, i, i2, i3, jFlutterError, textRange == null, z);
        if (textRange == null || selectionLayoutFlutterError.IsEnabledMessage(this._BOUNDARY)) {
            Selection selectionIsEnabledMessage = selectionAdjustment.IsEnabledMessage(selectionLayoutFlutterError);
            long jFlutterError2 = TextRangeKt.FlutterError(selectionIsEnabledMessage.FlutterError.getColorUtilsCompanion(), selectionIsEnabledMessage.ColorUtilsCompanion.getColorUtilsCompanion());
            this._BOUNDARY = selectionLayoutFlutterError;
            if (!z) {
                i = i2;
            }
            this.ArtificialStackFrames = i;
            return jFlutterError2;
        }
        return textRange.Messages_gKt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void IsEnabledMessage(boolean z) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage(Boolean.valueOf(z));
    }

    public final void ColorUtils(Handle handle) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage(handle);
    }

    public final void FlutterError(boolean z) {
        this._CREATION.IsEnabledMessage(Boolean.valueOf(z));
    }

    public final void ColorUtilsCompanion(TextToolbarState textToolbarState) {
        this.ICustomTabsService.IsEnabledMessage(textToolbarState);
    }

    public final TextFieldHandleState IsEnabledMessage() {
        return (TextFieldHandleState) this.ToggleMessageCompanion.getIsEnabledMessage();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean WakelockPlusApiCompanioncodec2() {
        return ((Boolean) this.ToggleMessage.getIsEnabledMessage()).booleanValue();
    }

    public final Rect ColorUtilsCompanion() {
        return (Rect) this.WakelockPlusApiCodec.getIsEnabledMessage();
    }

    public final TextFieldHandleState WakelockPlusApiCompanion() {
        return (TextFieldHandleState) this.ICustomTabsCallback.getIsEnabledMessage();
    }

    public final TextFieldHandleState WakelockPlusApi() {
        return (TextFieldHandleState) this.WakelockPlusApiCompanioncodec2.getIsEnabledMessage();
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(TextFieldSelectionState textFieldSelectionState) {
        textFieldSelectionState.ColorUtils((Handle) null);
        Offset.Companion companion = Offset.ColorUtilsCompanion;
        textFieldSelectionState.IsEnabledMessageCompanion(Offset.Companion.ColorUtilsCompanion());
        Offset.Companion companion2 = Offset.ColorUtilsCompanion;
        textFieldSelectionState.ColorUtilsCompanion(Offset.Companion.ColorUtilsCompanion());
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, androidx.compose.foundation.text.Handle] */
    public static final /* synthetic */ Object IsEnabledMessage(final TextFieldSelectionState textFieldSelectionState, PointerInputScope pointerInputScope, final Function0 function0, Continuation continuation) {
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = -1;
        final Ref.LongRef longRef = new Ref.LongRef();
        Offset.Companion companion = Offset.ColorUtilsCompanion;
        longRef.element = Offset.Companion.ColorUtilsCompanion();
        final Ref.LongRef longRef2 = new Ref.LongRef();
        Offset.Companion companion2 = Offset.ColorUtilsCompanion;
        longRef2.element = Offset.Companion.IsEnabledMessageCompanion();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = Handle.SelectionEnd;
        Object objColorUtils = DragGestureDetectorKt.ColorUtils(pointerInputScope, new Function1<Offset, Unit>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectTextFieldLongPressAndAfterDrag$2
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Offset offset) {
                IsEnabledMessage(offset.ColorUtils);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessage(final long j) {
                new Function0<String>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectTextFieldLongPressAndAfterDrag$2.1
                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
                    public final String invoke() {
                        StringBuilder sb = new StringBuilder("onDragStart after longPress ");
                        sb.append((Object) Offset.ArtificialStackFrames(j));
                        return sb.toString();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }
                };
                TextFieldSelectionStateKt.ColorUtils();
                function0.invoke();
                TextFieldSelectionState.IsEnabledMessageCompanion(textFieldSelectionState, objectRef.element, j);
                longRef.element = j;
                Ref.LongRef longRef3 = longRef2;
                Offset.Companion companion3 = Offset.ColorUtilsCompanion;
                longRef3.element = Offset.Companion.IsEnabledMessageCompanion();
                textFieldSelectionState.ArtificialStackFrames = -1;
                if (textFieldSelectionState.ICustomTabsCallback_Parcel.ColorUtils(j)) {
                    if (textFieldSelectionState.WakelockPlusApiCompanion.ColorUtils().length() == 0) {
                        return;
                    }
                    int iIsEnabledMessage = textFieldSelectionState.ICustomTabsCallback_Parcel.IsEnabledMessage(j, true);
                    TextFieldSelectionState textFieldSelectionState2 = textFieldSelectionState;
                    TextFieldCharSequence textFieldCharSequenceColorUtils = textFieldSelectionState2.WakelockPlusApiCompanion.ColorUtils();
                    TextRange.Companion companion4 = TextRange.INSTANCE;
                    TextFieldCharSequence textFieldCharSequenceIsEnabledMessageCompanion = TextFieldCharSequenceKt.IsEnabledMessageCompanion(textFieldCharSequenceColorUtils, TextRange.Companion.FlutterError());
                    SelectionAdjustment.Companion companion5 = SelectionAdjustment.INSTANCE;
                    long jFlutterError = textFieldSelectionState2.FlutterError(textFieldCharSequenceIsEnabledMessageCompanion, iIsEnabledMessage, iIsEnabledMessage, false, SelectionAdjustment.Companion.FlutterError(), false);
                    TransformedTextFieldState transformedTextFieldState = textFieldSelectionState.WakelockPlusApiCompanion;
                    transformedTextFieldState.FlutterError(transformedTextFieldState.IsEnabledMessageCompanion(jFlutterError));
                    textFieldSelectionState.ColorUtilsCompanion(TextToolbarState.Selection);
                    intRef.element = TextRange.Messages_gKt(jFlutterError);
                    return;
                }
                int iIsEnabledMessage2 = textFieldSelectionState.ICustomTabsCallback_Parcel.IsEnabledMessage(j, true);
                HapticFeedback hapticFeedback = textFieldSelectionState.ColorUtils;
                if (hapticFeedback != null) {
                    HapticFeedbackType.Companion companion6 = HapticFeedbackType.INSTANCE;
                    hapticFeedback.FlutterError(HapticFeedbackType.Companion.ColorUtils());
                }
                TransformedTextFieldState transformedTextFieldState2 = textFieldSelectionState.WakelockPlusApiCompanion;
                transformedTextFieldState2.FlutterError(transformedTextFieldState2.IsEnabledMessageCompanion(TextRangeKt.FlutterError(iIsEnabledMessage2)));
                textFieldSelectionState.FlutterError(true);
                textFieldSelectionState.ColorUtilsCompanion(TextToolbarState.Cursor);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        }, new Function0<Unit>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectTextFieldLongPressAndAfterDrag$3
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                FlutterError();
                return Unit.INSTANCE;
            }

            public final void FlutterError() {
                TextFieldSelectionState.IsEnabledMessageCompanion(longRef, textFieldSelectionState, intRef, longRef2);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }
        }, new Function0<Unit>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectTextFieldLongPressAndAfterDrag$4
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                IsEnabledMessageCompanion();
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessageCompanion() {
                TextFieldSelectionState.IsEnabledMessageCompanion(longRef, textFieldSelectionState, intRef, longRef2);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }
        }, new Function2<PointerInputChange, Offset, Unit>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectTextFieldLongPressAndAfterDrag$5
            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Unit invoke(PointerInputChange pointerInputChange, Offset offset) {
                FlutterError(pointerInputChange, offset.ColorUtils);
                return Unit.INSTANCE;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final void FlutterError(PointerInputChange pointerInputChange, long j) {
                int iIntValue;
                int iIsEnabledMessage;
                SelectionAdjustment selectionAdjustmentIsEnabledMessageCompanion;
                T t;
                if (this.IsEnabledMessage.WakelockPlusApiCompanion.ColorUtils().length() == 0) {
                    return;
                }
                Ref.LongRef longRef3 = longRef2;
                longRef3.element = Offset.ColorUtils(longRef3.element, j);
                final long jColorUtils = Offset.ColorUtils(longRef.element, longRef2.element);
                new Function0<String>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectTextFieldLongPressAndAfterDrag$5.1
                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
                    public final String invoke() {
                        StringBuilder sb = new StringBuilder("onDrag after longPress ");
                        sb.append((Object) Offset.ArtificialStackFrames(jColorUtils));
                        return sb.toString();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }
                };
                TextFieldSelectionStateKt.ColorUtils();
                if (intRef.element < 0 && !this.IsEnabledMessage.ICustomTabsCallback_Parcel.ColorUtils(jColorUtils)) {
                    iIntValue = this.IsEnabledMessage.ICustomTabsCallback_Parcel.IsEnabledMessage(longRef.element, true);
                    iIsEnabledMessage = this.IsEnabledMessage.ICustomTabsCallback_Parcel.IsEnabledMessage(jColorUtils, true);
                    if (iIntValue == iIsEnabledMessage) {
                        SelectionAdjustment.Companion companion3 = SelectionAdjustment.INSTANCE;
                        selectionAdjustmentIsEnabledMessageCompanion = SelectionAdjustment.Companion.ColorUtilsCompanion();
                    } else {
                        SelectionAdjustment.Companion companion4 = SelectionAdjustment.INSTANCE;
                        selectionAdjustmentIsEnabledMessageCompanion = SelectionAdjustment.Companion.IsEnabledMessageCompanion();
                    }
                } else {
                    Integer numValueOf = Integer.valueOf(intRef.element);
                    if (numValueOf.intValue() < 0) {
                        numValueOf = null;
                    }
                    iIntValue = numValueOf != null ? numValueOf.intValue() : this.IsEnabledMessage.ICustomTabsCallback_Parcel.IsEnabledMessage(longRef.element, false);
                    iIsEnabledMessage = this.IsEnabledMessage.ICustomTabsCallback_Parcel.IsEnabledMessage(jColorUtils, false);
                    if (intRef.element < 0 && iIntValue == iIsEnabledMessage) {
                        return;
                    }
                    SelectionAdjustment.Companion companion5 = SelectionAdjustment.INSTANCE;
                    selectionAdjustmentIsEnabledMessageCompanion = SelectionAdjustment.Companion.IsEnabledMessageCompanion();
                }
                long colorUtilsCompanion = this.IsEnabledMessage.WakelockPlusApiCompanion.ColorUtils().getColorUtilsCompanion();
                TextFieldSelectionState textFieldSelectionState2 = this.IsEnabledMessage;
                long jFlutterError = textFieldSelectionState2.FlutterError(textFieldSelectionState2.WakelockPlusApiCompanion.ColorUtils(), iIntValue, iIsEnabledMessage, false, selectionAdjustmentIsEnabledMessageCompanion, false);
                if (TextRange.WakelockPlusApi(jFlutterError)) {
                    jFlutterError = TextRangeKt.FlutterError(TextRange.IsEnabledMessage(jFlutterError), TextRange.Messages_gKt(jFlutterError));
                }
                if (intRef.element == -1 && !TextRange.ColorUtils(jFlutterError)) {
                    intRef.element = TextRange.Messages_gKt(jFlutterError);
                }
                if (!TextRange.ColorUtils(jFlutterError, colorUtilsCompanion)) {
                    Ref.ObjectRef<Handle> objectRef2 = objectRef;
                    if ((TextRange.Messages_gKt(jFlutterError) == TextRange.Messages_gKt(colorUtilsCompanion) || TextRange.IsEnabledMessage(jFlutterError) != TextRange.IsEnabledMessage(colorUtilsCompanion)) && ((TextRange.Messages_gKt(jFlutterError) == TextRange.Messages_gKt(colorUtilsCompanion) && TextRange.IsEnabledMessage(jFlutterError) != TextRange.IsEnabledMessage(colorUtilsCompanion)) || (TextRange.Messages_gKt(jFlutterError) + TextRange.IsEnabledMessage(jFlutterError)) / 2.0f > (TextRange.Messages_gKt(colorUtilsCompanion) + TextRange.IsEnabledMessage(colorUtilsCompanion)) / 2.0f)) {
                        t = Handle.SelectionEnd;
                    } else {
                        t = Handle.SelectionStart;
                    }
                    objectRef2.element = t;
                }
                if (TextRange.ColorUtils(colorUtilsCompanion) || !TextRange.ColorUtils(jFlutterError)) {
                    TransformedTextFieldState transformedTextFieldState = this.IsEnabledMessage.WakelockPlusApiCompanion;
                    transformedTextFieldState.FlutterError(transformedTextFieldState.IsEnabledMessageCompanion(jFlutterError));
                }
                TextFieldSelectionState.IsEnabledMessageCompanion(this.IsEnabledMessage, objectRef.element, jColorUtils);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }
        }, continuation);
        return objColorUtils == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objColorUtils : Unit.INSTANCE;
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(Ref.LongRef longRef, TextFieldSelectionState textFieldSelectionState, Ref.IntRef intRef, Ref.LongRef longRef2) {
        if (OffsetKt.IsEnabledMessage(longRef.element)) {
            textFieldSelectionState.ColorUtils((Handle) null);
            Offset.Companion companion = Offset.ColorUtilsCompanion;
            textFieldSelectionState.IsEnabledMessageCompanion(Offset.Companion.ColorUtilsCompanion());
            Offset.Companion companion2 = Offset.ColorUtilsCompanion;
            textFieldSelectionState.ColorUtilsCompanion(Offset.Companion.ColorUtilsCompanion());
            intRef.element = -1;
            Offset.Companion companion3 = Offset.ColorUtilsCompanion;
            longRef.element = Offset.Companion.ColorUtilsCompanion();
            Offset.Companion companion4 = Offset.ColorUtilsCompanion;
            longRef2.element = Offset.Companion.IsEnabledMessageCompanion();
            textFieldSelectionState.ArtificialStackFrames = -1;
        }
    }

    public static final /* synthetic */ Object IsEnabledMessage(final TextFieldSelectionState textFieldSelectionState, PointerInputScope pointerInputScope, final Function0 function0, final Function0 function02, Continuation continuation) {
        Object objIsEnabledMessageCompanion = TapAndDoubleTapGestureKt.IsEnabledMessageCompanion(pointerInputScope, new TapOnPosition() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectTextFieldTapGestures$2
            @Override // androidx.compose.foundation.text2.input.internal.selection.TapOnPosition
            /* JADX INFO: renamed from: onEvent-k-4lQ0M */
            public final void mo2onEventk4lQ0M(long j) {
                AnonymousClass1 anonymousClass1 = new Function0<String>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectTextFieldTapGestures$2.1
                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
                    public final String invoke() {
                        return "onTapTextField";
                    }
                };
                TextFieldSelectionStateKt.ColorUtils();
                function0.invoke();
                if (TextFieldSelectionState.ColorUtils(textFieldSelectionState) && textFieldSelectionState.IsEnabledMessageCompanion) {
                    function02.invoke();
                    if (textFieldSelectionState.WakelockPlusApiCompanion.ColorUtils().length() > 0) {
                        textFieldSelectionState.FlutterError(true);
                    }
                    textFieldSelectionState.ColorUtilsCompanion(TextToolbarState.None);
                    int iIsEnabledMessage = textFieldSelectionState.ICustomTabsCallback_Parcel.IsEnabledMessage(j, true);
                    if (iIsEnabledMessage >= 0) {
                        TransformedTextFieldState transformedTextFieldState = textFieldSelectionState.WakelockPlusApiCompanion;
                        transformedTextFieldState.FlutterError(transformedTextFieldState.IsEnabledMessageCompanion(TextRangeKt.FlutterError(iIsEnabledMessage)));
                    }
                }
            }
        }, new TapOnPosition() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectTextFieldTapGestures$3
            @Override // androidx.compose.foundation.text2.input.internal.selection.TapOnPosition
            /* JADX INFO: renamed from: onEvent-k-4lQ0M */
            public final void mo2onEventk4lQ0M(long j) {
                AnonymousClass1 anonymousClass1 = new Function0<String>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectTextFieldTapGestures$3.1
                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
                    public final String invoke() {
                        return "onDoubleTapTextField";
                    }
                };
                TextFieldSelectionStateKt.ColorUtils();
                this.FlutterError.FlutterError(false);
                this.FlutterError.ColorUtilsCompanion(TextToolbarState.Selection);
                int iIsEnabledMessage = this.FlutterError.ICustomTabsCallback_Parcel.IsEnabledMessage(j, true);
                TextFieldSelectionState textFieldSelectionState2 = this.FlutterError;
                TextFieldCharSequence textFieldCharSequenceColorUtils = textFieldSelectionState2.WakelockPlusApiCompanion.ColorUtils();
                TextRange.Companion companion = TextRange.INSTANCE;
                TextFieldCharSequence textFieldCharSequenceIsEnabledMessageCompanion = TextFieldCharSequenceKt.IsEnabledMessageCompanion(textFieldCharSequenceColorUtils, TextRange.Companion.FlutterError());
                SelectionAdjustment.Companion companion2 = SelectionAdjustment.INSTANCE;
                long jFlutterError = textFieldSelectionState2.FlutterError(textFieldCharSequenceIsEnabledMessageCompanion, iIsEnabledMessage, iIsEnabledMessage, false, SelectionAdjustment.Companion.IsEnabledMessageCompanion(), false);
                TransformedTextFieldState transformedTextFieldState = this.FlutterError.WakelockPlusApiCompanion;
                transformedTextFieldState.FlutterError(transformedTextFieldState.IsEnabledMessageCompanion(jFlutterError));
            }
        }, continuation);
        return objIsEnabledMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIsEnabledMessageCompanion : Unit.INSTANCE;
    }

    public static final /* synthetic */ Object ColorUtilsCompanion(TextFieldSelectionState textFieldSelectionState, PointerInputScope pointerInputScope, Continuation continuation) {
        Object objFlutterError = pointerInputScope.FlutterError(new TextFieldSelectionState$detectTouchMode$2(textFieldSelectionState, null), continuation);
        return objFlutterError == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFlutterError : Unit.INSTANCE;
    }

    public static final /* synthetic */ boolean ColorUtils(TextFieldSelectionState textFieldSelectionState) {
        return textFieldSelectionState.IsEnabledMessage && !textFieldSelectionState.Messages_gKt;
    }

    public static final /* synthetic */ TextFieldHandleState ColorUtilsCompanion(TextFieldSelectionState textFieldSelectionState, boolean z) {
        Rect rectColorUtilsCompanion;
        Rect rectColorUtilsCompanion2;
        Handle handle = z ? Handle.SelectionStart : Handle.SelectionEnd;
        TextLayoutResult textLayoutResultIsEnabledMessageCompanion = textFieldSelectionState.ICustomTabsCallback_Parcel.IsEnabledMessageCompanion();
        if (textLayoutResultIsEnabledMessageCompanion == null) {
            TextFieldHandleState.Companion companion = TextFieldHandleState.INSTANCE;
            return TextFieldHandleState.Companion.FlutterError();
        }
        long colorUtilsCompanion = textFieldSelectionState.WakelockPlusApiCompanion.ColorUtils().getColorUtilsCompanion();
        if (TextRange.ColorUtils(colorUtilsCompanion)) {
            TextFieldHandleState.Companion companion2 = TextFieldHandleState.INSTANCE;
            return TextFieldHandleState.Companion.FlutterError();
        }
        long jColorUtilsCompanion = textFieldSelectionState.ColorUtilsCompanion(z);
        LayoutCoordinates layoutCoordinates = null;
        if (textFieldSelectionState.ColorUtils() != handle) {
            LayoutCoordinates layoutCoordinatesIsEnabledMessage = textFieldSelectionState.ICustomTabsCallback_Parcel.IsEnabledMessage();
            if (layoutCoordinatesIsEnabledMessage == null || !layoutCoordinatesIsEnabledMessage.Messages_gKt()) {
                layoutCoordinatesIsEnabledMessage = null;
            }
            if (layoutCoordinatesIsEnabledMessage == null || (rectColorUtilsCompanion2 = SelectionManagerKt.ColorUtilsCompanion(layoutCoordinatesIsEnabledMessage)) == null || !SelectionManagerKt.ColorUtils(rectColorUtilsCompanion2, jColorUtilsCompanion)) {
                TextFieldHandleState.Companion companion3 = TextFieldHandleState.INSTANCE;
                return TextFieldHandleState.Companion.FlutterError();
            }
        }
        ResolvedTextDirection resolvedTextDirectionColorUtilsCompanion = textLayoutResultIsEnabledMessageCompanion.FlutterError.ColorUtilsCompanion(z ? TextRange.Messages_gKt(colorUtilsCompanion) : Math.max(TextRange.IsEnabledMessage(colorUtilsCompanion) - 1, 0));
        boolean zWakelockPlusApi = TextRange.WakelockPlusApi(colorUtilsCompanion);
        LayoutCoordinates layoutCoordinatesIsEnabledMessage2 = textFieldSelectionState.ICustomTabsCallback_Parcel.IsEnabledMessage();
        if (layoutCoordinatesIsEnabledMessage2 != null && layoutCoordinatesIsEnabledMessage2.Messages_gKt()) {
            layoutCoordinates = layoutCoordinatesIsEnabledMessage2;
        }
        if (layoutCoordinates != null && (rectColorUtilsCompanion = SelectionManagerKt.ColorUtilsCompanion(layoutCoordinates)) != null) {
            jColorUtilsCompanion = TextLayoutStateKt.ColorUtils(jColorUtilsCompanion, rectColorUtilsCompanion);
        }
        return new TextFieldHandleState(true, jColorUtilsCompanion, resolvedTextDirectionColorUtilsCompanion, zWakelockPlusApi, null);
    }

    public static final /* synthetic */ void ArtificialStackFrames(TextFieldSelectionState textFieldSelectionState) {
        long jColorUtilsCompanion;
        Rect rectColorUtilsCompanion;
        LayoutCoordinates layoutCoordinatesIsEnabledMessage = textFieldSelectionState.ICustomTabsCallback_Parcel.IsEnabledMessage();
        if (layoutCoordinatesIsEnabledMessage == null || !layoutCoordinatesIsEnabledMessage.Messages_gKt()) {
            layoutCoordinatesIsEnabledMessage = null;
        }
        if (layoutCoordinatesIsEnabledMessage == null || (rectColorUtilsCompanion = SelectionManagerKt.ColorUtilsCompanion(layoutCoordinatesIsEnabledMessage)) == null) {
            Offset.Companion companion = Offset.ColorUtilsCompanion;
            jColorUtilsCompanion = Offset.Companion.ColorUtilsCompanion();
        } else {
            jColorUtilsCompanion = OffsetKt.ColorUtils(rectColorUtilsCompanion.ColorUtils, rectColorUtilsCompanion.FlutterError);
        }
        textFieldSelectionState.ColorUtilsCompanion(jColorUtilsCompanion);
    }

    public static final /* synthetic */ Object ColorUtilsCompanion(final TextFieldSelectionState textFieldSelectionState, Continuation continuation) {
        Object objCollect = FlowKt.FlutterError(FlowKt.ColorUtils(SnapshotStateKt.ColorUtilsCompanion(new Function0<TextFieldCharSequence>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$observeTextChanges$2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
            public final TextFieldCharSequence invoke() {
                return this.ColorUtils.WakelockPlusApiCompanion.ColorUtils();
            }

            {
                super(0);
            }
        }), TextFieldSelectionState$observeTextChanges$3.FlutterError), 1).collect(new FlowCollector() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$observeTextChanges$4
            @Override // kotlinx.coroutines.flow.FlowCollector
            /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
            public final Object emit(TextFieldCharSequence textFieldCharSequence, Continuation<? super Unit> continuation2) {
                this.IsEnabledMessage.FlutterError(false);
                this.IsEnabledMessage.ColorUtilsCompanion(TextToolbarState.None);
                return Unit.INSTANCE;
            }
        }, continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public static final /* synthetic */ Object IsEnabledMessage(final TextFieldSelectionState textFieldSelectionState, Continuation continuation) {
        Object objCollect = SnapshotStateKt.ColorUtilsCompanion(new Function0<Rect>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$observeTextToolbarVisibility$2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
            public final Rect invoke() {
                boolean zColorUtils = TextRange.ColorUtils(this.IsEnabledMessage.WakelockPlusApiCompanion.ColorUtils().getColorUtilsCompanion());
                if (((!zColorUtils || this.IsEnabledMessage._BOUNDARY() != TextToolbarState.Cursor) && (zColorUtils || this.IsEnabledMessage._BOUNDARY() != TextToolbarState.Selection)) || this.IsEnabledMessage.ColorUtils() != null || !this.IsEnabledMessage.ToggleMessageCompanion()) {
                    Rect.Companion companion = Rect.INSTANCE;
                    return Rect.Companion.ColorUtilsCompanion();
                }
                LayoutCoordinates layoutCoordinatesMessages_gKt = TextFieldSelectionState.Messages_gKt(this.IsEnabledMessage);
                Rect rectColorUtilsCompanion = layoutCoordinatesMessages_gKt != null ? SelectionManagerKt.ColorUtilsCompanion(layoutCoordinatesMessages_gKt) : null;
                if (rectColorUtilsCompanion != null) {
                    LayoutCoordinates layoutCoordinatesMessages_gKt2 = TextFieldSelectionState.Messages_gKt(this.IsEnabledMessage);
                    Offset offsetColorUtilsCompanion = layoutCoordinatesMessages_gKt2 != null ? Offset.ColorUtilsCompanion(layoutCoordinatesMessages_gKt2.IsEnabledMessage(OffsetKt.ColorUtils(rectColorUtilsCompanion.ColorUtils, rectColorUtilsCompanion.FlutterError))) : null;
                    Intrinsics.checkNotNull(offsetColorUtilsCompanion);
                    Rect rectColorUtilsCompanion2 = RectKt.ColorUtilsCompanion(offsetColorUtilsCompanion.ColorUtils, SizeKt.ColorUtils(rectColorUtilsCompanion.IsEnabledMessageCompanion - rectColorUtilsCompanion.ColorUtils, rectColorUtilsCompanion.IsEnabledMessage - rectColorUtilsCompanion.FlutterError));
                    Rect rectColorUtilsCompanion3 = TextFieldSelectionState.ColorUtilsCompanion(this.IsEnabledMessage);
                    Rect rect = rectColorUtilsCompanion2.FlutterError(rectColorUtilsCompanion3) ? rectColorUtilsCompanion3 : null;
                    if (rect != null) {
                        return rect.IsEnabledMessage(rectColorUtilsCompanion2);
                    }
                    Rect.Companion companion2 = Rect.INSTANCE;
                    return Rect.Companion.ColorUtilsCompanion();
                }
                Rect.Companion companion3 = Rect.INSTANCE;
                return Rect.Companion.ColorUtilsCompanion();
            }

            {
                super(0);
            }
        }).collect(new FlowCollector() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$observeTextToolbarVisibility$3
            @Override // kotlinx.coroutines.flow.FlowCollector
            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
            public final Object emit(Rect rect, Continuation<? super Unit> continuation2) {
                Rect.Companion companion = Rect.INSTANCE;
                if (Intrinsics.areEqual(rect, Rect.Companion.ColorUtilsCompanion())) {
                    this.FlutterError.IsEnabledMessageCompanion();
                } else {
                    TextFieldSelectionState.FlutterError(this.FlutterError, rect);
                }
                return Unit.INSTANCE;
            }
        }, continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(TextFieldSelectionState textFieldSelectionState, Handle handle, long j) {
        textFieldSelectionState.ColorUtils(handle);
        textFieldSelectionState.IsEnabledMessageCompanion(j);
    }
}
