package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.HandleState;
import androidx.compose.foundation.text.TextDelegate;
import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.foundation.text.TextFieldState;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.foundation.text.UndoManager;
import androidx.compose.foundation.text.ValidatingOffsetMappingKt;
import androidx.compose.foundation.text.selection.SelectionAdjustment;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.HapticFeedbackType;
import androidx.compose.ui.platform.ClipboardManager;
import androidx.compose.ui.platform.TextToolbar;
import androidx.compose.ui.platform.TextToolbarStatus;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.PasswordVisualTransformation;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.TextFieldValueKt;
import androidx.compose.ui.text.input.VisualTransformation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010n\u001a\u00020B2\u0006\u0010o\u001a\u00020\fø\u0001\u0000¢\u0006\u0004\bp\u0010qJ\u0017\u0010r\u001a\u00020B2\b\b\u0002\u0010s\u001a\u00020!H\u0000¢\u0006\u0002\btJ\"\u0010u\u001a\u00020?2\u0006\u0010v\u001a\u00020[2\u0006\u0010w\u001a\u00020xH\u0002ø\u0001\u0000¢\u0006\u0004\by\u0010zJ\r\u0010{\u001a\u00020WH\u0000¢\u0006\u0002\b|J\r\u0010}\u001a\u00020BH\u0000¢\u0006\u0002\b~J\u001d\u0010\u007f\u001a\u00020B2\n\b\u0002\u0010o\u001a\u0004\u0018\u00010\fH\u0000ø\u0001\u0000¢\u0006\u0003\b\u0080\u0001J\u001a\u0010\u0081\u0001\u001a\u00020B2\t\b\u0002\u0010\u0082\u0001\u001a\u00020!H\u0000¢\u0006\u0003\b\u0083\u0001J\u000f\u0010\u0084\u0001\u001a\u00020BH\u0000¢\u0006\u0003\b\u0085\u0001J\n\u0010\u0086\u0001\u001a\u00030\u0087\u0001H\u0002J\"\u0010\u0088\u0001\u001a\u00020\f2\b\u0010\u0089\u0001\u001a\u00030\u008a\u0001H\u0000ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J!\u0010\u008d\u0001\u001a\u00020\f2\u0007\u0010\u008e\u0001\u001a\u00020!H\u0000ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u0018\u0010\u0091\u0001\u001a\u00020W2\u0007\u0010\u008e\u0001\u001a\u00020!H\u0000¢\u0006\u0003\b\u0092\u0001J\u000f\u0010\u0093\u0001\u001a\u00020BH\u0000¢\u0006\u0003\b\u0094\u0001J\u000f\u0010\u0095\u0001\u001a\u00020!H\u0000¢\u0006\u0003\b\u0096\u0001J\u000f\u0010\u0097\u0001\u001a\u00020BH\u0000¢\u0006\u0003\b\u0098\u0001J\u000f\u0010\u0099\u0001\u001a\u00020BH\u0000¢\u0006\u0003\b\u009a\u0001J\u0013\u0010\u009b\u0001\u001a\u00020B2\b\u0010\u009c\u0001\u001a\u00030\u009d\u0001H\u0002J\u000f\u0010\u009e\u0001\u001a\u00020BH\u0000¢\u0006\u0003\b\u009f\u0001J\u0012\u0010 \u0001\u001a\u00020B2\u0007\u0010¡\u0001\u001a\u00020!H\u0002JK\u0010¢\u0001\u001a\u00020x2\u0006\u0010b\u001a\u00020?2\u0007\u0010£\u0001\u001a\u00020\f2\u0007\u0010¤\u0001\u001a\u00020!2\u0007\u0010\u008e\u0001\u001a\u00020!2\b\u0010¥\u0001\u001a\u00030¦\u00012\u0007\u0010§\u0001\u001a\u00020!H\u0002ø\u0001\u0000¢\u0006\u0006\b¨\u0001\u0010©\u0001R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR5\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\f8F@BX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0016R\u0016\u0010\u0017\u001a\u00020\fX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0018R\u0016\u0010\u0019\u001a\u00020\fX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0018R/\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u000b\u001a\u0004\u0018\u00010\u001a8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b \u0010\u0013\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR+\u0010\"\u001a\u00020!2\u0006\u0010\u000b\u001a\u00020!8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b'\u0010\u0013\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001c\u0010(\u001a\u0004\u0018\u00010)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001c\u0010.\u001a\u0004\u0018\u00010/X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0014\u00104\u001a\u000205X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u001a\u00108\u001a\u000209X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u000e\u0010>\u001a\u00020?X\u0082\u000e¢\u0006\u0002\n\u0000R&\u0010@\u001a\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020B0AX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u000e\u0010G\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010H\u001a\u0004\u0018\u00010IX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010J\u001a\u0004\u0018\u00010KX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u001c\u0010P\u001a\u0004\u0018\u00010QX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u0014\u0010V\u001a\u00020WX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bX\u0010YR\u001c\u0010Z\u001a\u0004\u0018\u00010[8@X\u0080\u0004¢\u0006\f\u0012\u0004\b\\\u0010]\u001a\u0004\b^\u0010_R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b`\u0010aR+\u0010b\u001a\u00020?2\u0006\u0010\u000b\u001a\u00020?8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bg\u0010\u0013\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\u001a\u0010h\u001a\u00020iX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bj\u0010k\"\u0004\bl\u0010m\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006ª\u0001"}, d2 = {"Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;", "", "undoManager", "Landroidx/compose/foundation/text/UndoManager;", "(Landroidx/compose/foundation/text/UndoManager;)V", "clipboardManager", "Landroidx/compose/ui/platform/ClipboardManager;", "getClipboardManager$foundation_release", "()Landroidx/compose/ui/platform/ClipboardManager;", "setClipboardManager$foundation_release", "(Landroidx/compose/ui/platform/ClipboardManager;)V", "<set-?>", "Landroidx/compose/ui/geometry/Offset;", "currentDragPosition", "getCurrentDragPosition-_m7T9-E", "()Landroidx/compose/ui/geometry/Offset;", "setCurrentDragPosition-_kEHs6E", "(Landroidx/compose/ui/geometry/Offset;)V", "currentDragPosition$delegate", "Landroidx/compose/runtime/MutableState;", "dragBeginOffsetInText", "", "Ljava/lang/Integer;", "dragBeginPosition", "J", "dragTotalDistance", "Landroidx/compose/foundation/text/Handle;", "draggingHandle", "getDraggingHandle", "()Landroidx/compose/foundation/text/Handle;", "setDraggingHandle", "(Landroidx/compose/foundation/text/Handle;)V", "draggingHandle$delegate", "", "editable", "getEditable", "()Z", "setEditable", "(Z)V", "editable$delegate", "focusRequester", "Landroidx/compose/ui/focus/FocusRequester;", "getFocusRequester", "()Landroidx/compose/ui/focus/FocusRequester;", "setFocusRequester", "(Landroidx/compose/ui/focus/FocusRequester;)V", "hapticFeedBack", "Landroidx/compose/ui/hapticfeedback/HapticFeedback;", "getHapticFeedBack", "()Landroidx/compose/ui/hapticfeedback/HapticFeedback;", "setHapticFeedBack", "(Landroidx/compose/ui/hapticfeedback/HapticFeedback;)V", "mouseSelectionObserver", "Landroidx/compose/foundation/text/selection/MouseSelectionObserver;", "getMouseSelectionObserver$foundation_release", "()Landroidx/compose/foundation/text/selection/MouseSelectionObserver;", "offsetMapping", "Landroidx/compose/ui/text/input/OffsetMapping;", "getOffsetMapping$foundation_release", "()Landroidx/compose/ui/text/input/OffsetMapping;", "setOffsetMapping$foundation_release", "(Landroidx/compose/ui/text/input/OffsetMapping;)V", "oldValue", "Landroidx/compose/ui/text/input/TextFieldValue;", "onValueChange", "Lkotlin/Function1;", "", "getOnValueChange$foundation_release", "()Lkotlin/jvm/functions/Function1;", "setOnValueChange$foundation_release", "(Lkotlin/jvm/functions/Function1;)V", "previousRawDragOffset", "previousSelectionLayout", "Landroidx/compose/foundation/text/selection/SelectionLayout;", "state", "Landroidx/compose/foundation/text/TextFieldState;", "getState$foundation_release", "()Landroidx/compose/foundation/text/TextFieldState;", "setState$foundation_release", "(Landroidx/compose/foundation/text/TextFieldState;)V", "textToolbar", "Landroidx/compose/ui/platform/TextToolbar;", "getTextToolbar", "()Landroidx/compose/ui/platform/TextToolbar;", "setTextToolbar", "(Landroidx/compose/ui/platform/TextToolbar;)V", "touchSelectionObserver", "Landroidx/compose/foundation/text/TextDragObserver;", "getTouchSelectionObserver$foundation_release", "()Landroidx/compose/foundation/text/TextDragObserver;", "transformedText", "Landroidx/compose/ui/text/AnnotatedString;", "getTransformedText$foundation_release$annotations", "()V", "getTransformedText$foundation_release", "()Landroidx/compose/ui/text/AnnotatedString;", "getUndoManager", "()Landroidx/compose/foundation/text/UndoManager;", "value", "getValue$foundation_release", "()Landroidx/compose/ui/text/input/TextFieldValue;", "setValue$foundation_release", "(Landroidx/compose/ui/text/input/TextFieldValue;)V", "value$delegate", "visualTransformation", "Landroidx/compose/ui/text/input/VisualTransformation;", "getVisualTransformation$foundation_release", "()Landroidx/compose/ui/text/input/VisualTransformation;", "setVisualTransformation$foundation_release", "(Landroidx/compose/ui/text/input/VisualTransformation;)V", "contextMenuOpenAdjustment", "position", "contextMenuOpenAdjustment-k-4lQ0M", "(J)V", "copy", "cancelSelection", "copy$foundation_release", "createTextFieldValue", "annotatedString", "selection", "Landroidx/compose/ui/text/TextRange;", "createTextFieldValue-FDrldGo", "(Landroidx/compose/ui/text/AnnotatedString;J)Landroidx/compose/ui/text/input/TextFieldValue;", "cursorDragObserver", "cursorDragObserver$foundation_release", "cut", "cut$foundation_release", "deselect", "deselect-_kEHs6E$foundation_release", "enterSelectionMode", "showFloatingToolbar", "enterSelectionMode$foundation_release", "exitSelectionMode", "exitSelectionMode$foundation_release", "getContentRect", "Landroidx/compose/ui/geometry/Rect;", "getCursorPosition", "density", "Landroidx/compose/ui/unit/Density;", "getCursorPosition-tuRUvjQ$foundation_release", "(Landroidx/compose/ui/unit/Density;)J", "getHandlePosition", "isStartHandle", "getHandlePosition-tuRUvjQ$foundation_release", "(Z)J", "handleDragObserver", "handleDragObserver$foundation_release", "hideSelectionToolbar", "hideSelectionToolbar$foundation_release", "isTextChanged", "isTextChanged$foundation_release", "paste", "paste$foundation_release", "selectAll", "selectAll$foundation_release", "setHandleState", "handleState", "Landroidx/compose/foundation/text/HandleState;", "showSelectionToolbar", "showSelectionToolbar$foundation_release", "updateFloatingToolbar", "show", "updateSelection", "currentPosition", "isStartOfSelection", "adjustment", "Landroidx/compose/foundation/text/selection/SelectionAdjustment;", "isTouchBasedSelection", "updateSelection-8UEBfa8", "(Landroidx/compose/ui/text/input/TextFieldValue;JZZLandroidx/compose/foundation/text/selection/SelectionAdjustment;Z)J", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextFieldSelectionManager {
    private long ArtificialStackFrames;
    public FocusRequester ColorUtils;
    public HapticFeedback ColorUtilsCompanion;
    private final TextDragObserver CoroutineDebuggingKt;
    public OffsetMapping FlutterError;
    private int ICustomTabsCallback;
    private SelectionLayout ICustomTabsCallbackDefault;
    private final MutableState ICustomTabsCallback_Parcel;
    public TextFieldValue IsEnabledMessage;
    public ClipboardManager IsEnabledMessageCompanion;
    private final MutableState Messages_gKt;
    public Function1<? super TextFieldValue, Unit> ToggleMessage;
    public TextFieldState ToggleMessageCompanion;
    public VisualTransformation WakelockPlusApi;
    private final MutableState WakelockPlusApiCodec;
    public TextToolbar WakelockPlusApiCompanion;
    private final MutableState WakelockPlusApiCompanionExternalSyntheticLambda0;
    private long WakelockPlusApiCompanionExternalSyntheticLambda1;
    private Integer WakelockPlusApiCompanioncodec2;
    private final UndoManager _BOUNDARY;
    private final MouseSelectionObserver _CREATION;

    public TextFieldSelectionManager(UndoManager undoManager) {
        this._BOUNDARY = undoManager;
        this.FlutterError = ValidatingOffsetMappingKt.ColorUtils();
        this.ToggleMessage = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager$onValueChange$1
            public final void ColorUtilsCompanion(TextFieldValue textFieldValue) {
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
                ColorUtilsCompanion(textFieldValue);
                return Unit.INSTANCE;
            }
        };
        this.ICustomTabsCallback_Parcel = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(new TextFieldValue((String) null, 0L, (TextRange) null, 7, (DefaultConstructorMarker) null), null, 2, null);
        VisualTransformation.Companion companion = VisualTransformation.INSTANCE;
        this.WakelockPlusApi = VisualTransformation.Companion.ColorUtils();
        this.WakelockPlusApiCodec = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Boolean.TRUE, null, 2, null);
        Offset.Companion companion2 = Offset.ColorUtilsCompanion;
        this.ArtificialStackFrames = Offset.Companion.IsEnabledMessageCompanion();
        Offset.Companion companion3 = Offset.ColorUtilsCompanion;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = Offset.Companion.IsEnabledMessageCompanion();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(null, null, 2, null);
        this.Messages_gKt = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(null, null, 2, null);
        this.ICustomTabsCallback = -1;
        this.IsEnabledMessage = new TextFieldValue((String) null, 0L, (TextRange) null, 7, (DefaultConstructorMarker) null);
        this.CoroutineDebuggingKt = new TextDragObserver() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager$touchSelectionObserver$1
            @Override // androidx.compose.foundation.text.TextDragObserver
            public final void ColorUtilsCompanion() {
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            public final void FlutterError() {
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            public final void IsEnabledMessage() {
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            public final void ColorUtils(long p0) {
                TextLayoutResultProxy isEnabledMessage;
                TextLayoutResultProxy isEnabledMessage2;
                if (this.ColorUtils.ColorUtils() != null) {
                    return;
                }
                this.ColorUtils.ColorUtilsCompanion(Handle.SelectionEnd);
                this.ColorUtils.ICustomTabsCallback = -1;
                this.ColorUtils.WakelockPlusApiCompanion();
                TextFieldState textFieldState = this.ColorUtils.ToggleMessageCompanion;
                if (textFieldState != null && (isEnabledMessage2 = textFieldState.WakelockPlusApiCompanion.getIsEnabledMessage()) != null && isEnabledMessage2.IsEnabledMessageCompanion(p0)) {
                    if (this.ColorUtils.ToggleMessage().ColorUtilsCompanion.getColorUtils().length() == 0) {
                        return;
                    }
                    this.ColorUtils.ColorUtilsCompanion(false);
                    TextFieldSelectionManager textFieldSelectionManager = this.ColorUtils;
                    TextFieldValue textFieldValueToggleMessage = textFieldSelectionManager.ToggleMessage();
                    TextRange.Companion companion4 = TextRange.INSTANCE;
                    TextFieldValue textFieldValueFlutterError = TextFieldValue.FlutterError(textFieldValueToggleMessage, null, TextRange.Companion.FlutterError(), null, 5);
                    SelectionAdjustment.Companion companion5 = SelectionAdjustment.INSTANCE;
                    this.ColorUtils.WakelockPlusApiCompanioncodec2 = Integer.valueOf(TextRange.Messages_gKt(TextFieldSelectionManager.IsEnabledMessage(textFieldSelectionManager, textFieldValueFlutterError, p0, true, false, SelectionAdjustment.Companion.FlutterError(), true)));
                } else {
                    TextFieldState textFieldState2 = this.ColorUtils.ToggleMessageCompanion;
                    if (textFieldState2 != null && (isEnabledMessage = textFieldState2.WakelockPlusApiCompanion.getIsEnabledMessage()) != null) {
                        TextFieldSelectionManager textFieldSelectionManager2 = this.ColorUtils;
                        int iIsEnabledMessage = textFieldSelectionManager2.FlutterError.IsEnabledMessage(isEnabledMessage.IsEnabledMessage(p0, true));
                        TextFieldValue textFieldValueIsEnabledMessageCompanion = TextFieldSelectionManager.IsEnabledMessageCompanion(textFieldSelectionManager2.ToggleMessage().getColorUtilsCompanion(), TextRangeKt.FlutterError(iIsEnabledMessage, iIsEnabledMessage));
                        textFieldSelectionManager2.ColorUtilsCompanion(false);
                        TextFieldSelectionManager.IsEnabledMessage(textFieldSelectionManager2, HandleState.Cursor);
                        HapticFeedback hapticFeedback = textFieldSelectionManager2.ColorUtilsCompanion;
                        if (hapticFeedback != null) {
                            HapticFeedbackType.Companion companion6 = HapticFeedbackType.INSTANCE;
                            hapticFeedback.FlutterError(HapticFeedbackType.Companion.ColorUtils());
                        }
                        textFieldSelectionManager2.ToggleMessage.invoke(textFieldValueIsEnabledMessageCompanion);
                    }
                }
                this.ColorUtils.ArtificialStackFrames = p0;
                TextFieldSelectionManager textFieldSelectionManager3 = this.ColorUtils;
                textFieldSelectionManager3.IsEnabledMessage(Offset.ColorUtilsCompanion(textFieldSelectionManager3.ArtificialStackFrames));
                TextFieldSelectionManager textFieldSelectionManager4 = this.ColorUtils;
                Offset.Companion companion7 = Offset.ColorUtilsCompanion;
                textFieldSelectionManager4.WakelockPlusApiCompanionExternalSyntheticLambda1 = Offset.Companion.IsEnabledMessageCompanion();
            }

            /* JADX WARN: Removed duplicated region for block: B:18:0x00a3  */
            @Override // androidx.compose.foundation.text.TextDragObserver
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void FlutterError(long r9) {
                /*
                    Method dump skipped, instruction units count: 239
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.TextFieldSelectionManager$touchSelectionObserver$1.FlutterError(long):void");
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            public final void IsEnabledMessageCompanion() {
                this.ColorUtils.ColorUtilsCompanion((Handle) null);
                this.ColorUtils.IsEnabledMessage((Offset) null);
                TextFieldSelectionManager.ColorUtils(this.ColorUtils, true);
                this.ColorUtils.WakelockPlusApiCompanioncodec2 = null;
            }
        };
        this._CREATION = new MouseSelectionObserver() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager$mouseSelectionObserver$1
            @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
            public final void ColorUtils() {
            }

            @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
            public final boolean IsEnabledMessageCompanion(long p0) {
                TextFieldState textFieldState;
                if (this.ColorUtils.ToggleMessage().ColorUtilsCompanion.getColorUtils().length() == 0 || (textFieldState = this.ColorUtils.ToggleMessageCompanion) == null || textFieldState.WakelockPlusApiCompanion.getIsEnabledMessage() == null) {
                    return false;
                }
                TextFieldSelectionManager textFieldSelectionManager = this.ColorUtils;
                TextFieldValue textFieldValueToggleMessage = textFieldSelectionManager.ToggleMessage();
                SelectionAdjustment.Companion companion4 = SelectionAdjustment.INSTANCE;
                TextFieldSelectionManager.IsEnabledMessage(textFieldSelectionManager, textFieldValueToggleMessage, p0, false, false, SelectionAdjustment.Companion.ColorUtilsCompanion(), false);
                return true;
            }

            @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
            public final boolean IsEnabledMessageCompanion(long p0, SelectionAdjustment p1) {
                TextFieldState textFieldState;
                if (this.ColorUtils.ToggleMessage().ColorUtilsCompanion.getColorUtils().length() == 0 || (textFieldState = this.ColorUtils.ToggleMessageCompanion) == null || textFieldState.WakelockPlusApiCompanion.getIsEnabledMessage() == null) {
                    return false;
                }
                FocusRequester focusRequester = this.ColorUtils.ColorUtils;
                if (focusRequester != null) {
                    focusRequester.IsEnabledMessage();
                }
                this.ColorUtils.ArtificialStackFrames = p0;
                this.ColorUtils.ICustomTabsCallback = -1;
                this.ColorUtils.ColorUtilsCompanion(true);
                TextFieldSelectionManager textFieldSelectionManager = this.ColorUtils;
                TextFieldSelectionManager.IsEnabledMessage(textFieldSelectionManager, textFieldSelectionManager.ToggleMessage(), this.ColorUtils.ArtificialStackFrames, true, false, p1, false);
                return true;
            }

            @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
            public final boolean ColorUtilsCompanion(long p0, SelectionAdjustment p1) {
                TextFieldState textFieldState;
                if (this.ColorUtils.ToggleMessage().ColorUtilsCompanion.getColorUtils().length() == 0 || (textFieldState = this.ColorUtils.ToggleMessageCompanion) == null || textFieldState.WakelockPlusApiCompanion.getIsEnabledMessage() == null) {
                    return false;
                }
                TextFieldSelectionManager textFieldSelectionManager = this.ColorUtils;
                TextFieldSelectionManager.IsEnabledMessage(textFieldSelectionManager, textFieldSelectionManager.ToggleMessage(), p0, false, false, p1, false);
                return true;
            }
        };
    }

    public /* synthetic */ TextFieldSelectionManager(UndoManager undoManager, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : undoManager);
    }

    public static final /* synthetic */ void ColorUtils(TextFieldSelectionManager textFieldSelectionManager, boolean z) {
        TextFieldState textFieldState = textFieldSelectionManager.ToggleMessageCompanion;
        if (textFieldState != null) {
            textFieldState.IsEnabledMessageCompanion(z);
        }
        if (z) {
            textFieldSelectionManager.ToggleMessageCompanion();
        } else {
            textFieldSelectionManager.WakelockPlusApiCompanion();
        }
    }

    public static final /* synthetic */ long IsEnabledMessage(TextFieldSelectionManager textFieldSelectionManager, TextFieldValue textFieldValue, long j, boolean z, boolean z2, SelectionAdjustment selectionAdjustment, boolean z3) {
        TextLayoutResultProxy isEnabledMessage;
        HapticFeedback hapticFeedback;
        int i;
        TextFieldState textFieldState = textFieldSelectionManager.ToggleMessageCompanion;
        if (textFieldState == null || (isEnabledMessage = textFieldState.WakelockPlusApiCompanion.getIsEnabledMessage()) == null) {
            TextRange.Companion companion = TextRange.INSTANCE;
            return TextRange.Companion.FlutterError();
        }
        long jFlutterError = TextRangeKt.FlutterError(textFieldSelectionManager.FlutterError.IsEnabledMessageCompanion(TextRange.Messages_gKt(textFieldValue.getIsEnabledMessage())), textFieldSelectionManager.FlutterError.IsEnabledMessageCompanion(TextRange.IsEnabledMessage(textFieldValue.getIsEnabledMessage())));
        int iIsEnabledMessage = isEnabledMessage.IsEnabledMessage(j, false);
        int iMessages_gKt = (z2 || z) ? iIsEnabledMessage : TextRange.Messages_gKt(jFlutterError);
        int iIsEnabledMessage2 = (!z2 || z) ? iIsEnabledMessage : TextRange.IsEnabledMessage(jFlutterError);
        SelectionLayout selectionLayout = textFieldSelectionManager.ICustomTabsCallbackDefault;
        int i2 = -1;
        if (!z && selectionLayout != null && (i = textFieldSelectionManager.ICustomTabsCallback) != -1) {
            i2 = i;
        }
        SelectionLayout selectionLayoutFlutterError = SelectionLayoutKt.FlutterError(isEnabledMessage.getColorUtilsCompanion(), iMessages_gKt, iIsEnabledMessage2, i2, jFlutterError, z, z2);
        if (!selectionLayoutFlutterError.IsEnabledMessage(selectionLayout)) {
            return textFieldValue.getIsEnabledMessage();
        }
        textFieldSelectionManager.ICustomTabsCallbackDefault = selectionLayoutFlutterError;
        textFieldSelectionManager.ICustomTabsCallback = iIsEnabledMessage;
        Selection selectionIsEnabledMessage = selectionAdjustment.IsEnabledMessage(selectionLayoutFlutterError);
        long jFlutterError2 = TextRangeKt.FlutterError(textFieldSelectionManager.FlutterError.IsEnabledMessage(selectionIsEnabledMessage.getFlutterError().getColorUtilsCompanion()), textFieldSelectionManager.FlutterError.IsEnabledMessage(selectionIsEnabledMessage.getColorUtilsCompanion().getColorUtilsCompanion()));
        if (TextRange.ColorUtils(jFlutterError2, textFieldValue.getIsEnabledMessage())) {
            return textFieldValue.getIsEnabledMessage();
        }
        boolean z4 = TextRange.WakelockPlusApi(jFlutterError2) != TextRange.WakelockPlusApi(textFieldValue.getIsEnabledMessage()) && TextRange.ColorUtils(TextRangeKt.FlutterError(TextRange.IsEnabledMessage(jFlutterError2), TextRange.Messages_gKt(jFlutterError2)), textFieldValue.getIsEnabledMessage());
        boolean z5 = TextRange.ColorUtils(jFlutterError2) && TextRange.ColorUtils(textFieldValue.getIsEnabledMessage());
        if (z3 && textFieldValue.ColorUtilsCompanion.getColorUtils().length() > 0 && !z4 && !z5 && (hapticFeedback = textFieldSelectionManager.ColorUtilsCompanion) != null) {
            HapticFeedbackType.Companion companion2 = HapticFeedbackType.INSTANCE;
            hapticFeedback.FlutterError(HapticFeedbackType.Companion.ColorUtils());
        }
        TextFieldValue textFieldValue2 = new TextFieldValue(textFieldValue.getColorUtilsCompanion(), jFlutterError2, (TextRange) null, 4, (DefaultConstructorMarker) null);
        textFieldSelectionManager.ToggleMessage.invoke(textFieldValue2);
        HandleState handleState = TextRange.ColorUtils(textFieldValue2.getIsEnabledMessage()) ? HandleState.Cursor : HandleState.Selection;
        TextFieldState textFieldState2 = textFieldSelectionManager.ToggleMessageCompanion;
        if (textFieldState2 != null) {
            if (textFieldState2.IsEnabledMessage() == handleState) {
                textFieldState2 = null;
            }
            if (textFieldState2 != null) {
                textFieldState2.FlutterError(handleState);
            }
        }
        TextFieldState textFieldState3 = textFieldSelectionManager.ToggleMessageCompanion;
        if (textFieldState3 != null) {
            textFieldState3.ColorUtilsCompanion(z3);
        }
        TextFieldState textFieldState4 = textFieldSelectionManager.ToggleMessageCompanion;
        if (textFieldState4 != null) {
            textFieldState4.Messages_gKt(TextFieldSelectionManagerKt.IsEnabledMessage(textFieldSelectionManager, true));
        }
        TextFieldState textFieldState5 = textFieldSelectionManager.ToggleMessageCompanion;
        if (textFieldState5 != null) {
            textFieldState5.FlutterError(TextFieldSelectionManagerKt.IsEnabledMessage(textFieldSelectionManager, false));
        }
        return jFlutterError2;
    }

    public static final /* synthetic */ void IsEnabledMessage(TextFieldSelectionManager textFieldSelectionManager, HandleState handleState) {
        TextFieldState textFieldState = textFieldSelectionManager.ToggleMessageCompanion;
        if (textFieldState != null) {
            if (textFieldState.IsEnabledMessage() == handleState) {
                textFieldState = null;
            }
            if (textFieldState != null) {
                textFieldState.FlutterError(handleState);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final TextFieldValue ToggleMessage() {
        return (TextFieldValue) this.ICustomTabsCallback_Parcel.getIsEnabledMessage();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean FlutterError() {
        return ((Boolean) this.WakelockPlusApiCodec.getIsEnabledMessage()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Handle ColorUtils() {
        return (Handle) this.WakelockPlusApiCompanionExternalSyntheticLambda0.getIsEnabledMessage();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Offset ColorUtilsCompanion() {
        return (Offset) this.Messages_gKt.getIsEnabledMessage();
    }

    public final void ColorUtilsCompanion(boolean z) {
        FocusRequester focusRequester;
        TextFieldState textFieldState = this.ToggleMessageCompanion;
        if (textFieldState != null && !textFieldState.ColorUtilsCompanion() && (focusRequester = this.ColorUtils) != null) {
            focusRequester.IsEnabledMessage();
        }
        this.IsEnabledMessage = ToggleMessage();
        TextFieldState textFieldState2 = this.ToggleMessageCompanion;
        if (textFieldState2 != null) {
            textFieldState2.IsEnabledMessageCompanion(z);
        }
        if (z) {
            ToggleMessageCompanion();
        } else {
            WakelockPlusApiCompanion();
        }
        HandleState handleState = HandleState.Selection;
        TextFieldState textFieldState3 = this.ToggleMessageCompanion;
        if (textFieldState3 != null) {
            if (textFieldState3.IsEnabledMessage() == handleState) {
                textFieldState3 = null;
            }
            if (textFieldState3 != null) {
                textFieldState3.FlutterError(handleState);
            }
        }
    }

    public final void IsEnabledMessageCompanion(Offset offset) {
        HandleState handleState;
        int iToggleMessage;
        if (!TextRange.ColorUtils(ToggleMessage().getIsEnabledMessage())) {
            TextFieldState textFieldState = this.ToggleMessageCompanion;
            TextLayoutResultProxy isEnabledMessage = textFieldState != null ? textFieldState.WakelockPlusApiCompanion.getIsEnabledMessage() : null;
            if (offset != null && isEnabledMessage != null) {
                iToggleMessage = this.FlutterError.IsEnabledMessage(isEnabledMessage.IsEnabledMessage(offset.ColorUtils, true));
            } else {
                iToggleMessage = TextRange.ToggleMessage(ToggleMessage().getIsEnabledMessage());
            }
            this.ToggleMessage.invoke(TextFieldValue.FlutterError(ToggleMessage(), null, TextRangeKt.FlutterError(iToggleMessage), null, 5));
        }
        if (offset != null && ToggleMessage().ColorUtilsCompanion.getColorUtils().length() > 0) {
            handleState = HandleState.Cursor;
        } else {
            handleState = HandleState.None;
        }
        TextFieldState textFieldState2 = this.ToggleMessageCompanion;
        if (textFieldState2 != null) {
            TextFieldState textFieldState3 = textFieldState2.IsEnabledMessage() != handleState ? textFieldState2 : null;
            if (textFieldState3 != null) {
                textFieldState3.FlutterError(handleState);
            }
        }
        TextFieldState textFieldState4 = this.ToggleMessageCompanion;
        if (textFieldState4 != null) {
            textFieldState4.IsEnabledMessageCompanion(false);
        }
        WakelockPlusApiCompanion();
    }

    public final void ColorUtils(boolean z) {
        if (TextRange.ColorUtils(ToggleMessage().getIsEnabledMessage())) {
            return;
        }
        ClipboardManager clipboardManager = this.IsEnabledMessageCompanion;
        if (clipboardManager != null) {
            clipboardManager.FlutterError(TextFieldValueKt.FlutterError(ToggleMessage()));
        }
        if (z) {
            int iToggleMessage = TextRange.ToggleMessage(ToggleMessage().getIsEnabledMessage());
            this.ToggleMessage.invoke(new TextFieldValue(ToggleMessage().getColorUtilsCompanion(), TextRangeKt.FlutterError(iToggleMessage, iToggleMessage), (TextRange) null, 4, (DefaultConstructorMarker) null));
            HandleState handleState = HandleState.None;
            TextFieldState textFieldState = this.ToggleMessageCompanion;
            if (textFieldState != null) {
                if (textFieldState.IsEnabledMessage() == handleState) {
                    textFieldState = null;
                }
                if (textFieldState != null) {
                    textFieldState.FlutterError(handleState);
                }
            }
        }
    }

    public final void WakelockPlusApi() {
        AnnotatedString annotatedStringColorUtils;
        ClipboardManager clipboardManager = this.IsEnabledMessageCompanion;
        if (clipboardManager == null || (annotatedStringColorUtils = clipboardManager.ColorUtils()) == null) {
            return;
        }
        AnnotatedString.Builder builder = new AnnotatedString.Builder(TextFieldValueKt.IsEnabledMessageCompanion(ToggleMessage(), ToggleMessage().ColorUtilsCompanion.getColorUtils().length()));
        builder.ColorUtils(annotatedStringColorUtils);
        AnnotatedString annotatedStringColorUtilsCompanion = builder.ColorUtilsCompanion();
        AnnotatedString annotatedStringColorUtils2 = TextFieldValueKt.ColorUtils(ToggleMessage(), ToggleMessage().ColorUtilsCompanion.getColorUtils().length());
        AnnotatedString.Builder builder2 = new AnnotatedString.Builder(annotatedStringColorUtilsCompanion);
        builder2.ColorUtils(annotatedStringColorUtils2);
        AnnotatedString annotatedStringColorUtilsCompanion2 = builder2.ColorUtilsCompanion();
        int iToggleMessageCompanion = TextRange.ToggleMessageCompanion(ToggleMessage().getIsEnabledMessage()) + annotatedStringColorUtils.length();
        this.ToggleMessage.invoke(new TextFieldValue(annotatedStringColorUtilsCompanion2, TextRangeKt.FlutterError(iToggleMessageCompanion, iToggleMessageCompanion), (TextRange) null, 4, (DefaultConstructorMarker) null));
        HandleState handleState = HandleState.None;
        TextFieldState textFieldState = this.ToggleMessageCompanion;
        if (textFieldState != null) {
            if (textFieldState.IsEnabledMessage() == handleState) {
                textFieldState = null;
            }
            if (textFieldState != null) {
                textFieldState.FlutterError(handleState);
            }
        }
        UndoManager undoManager = this._BOUNDARY;
        if (undoManager != null) {
            undoManager.ColorUtilsCompanion = true;
        }
    }

    public final void IsEnabledMessageCompanion() {
        if (TextRange.ColorUtils(ToggleMessage().getIsEnabledMessage())) {
            return;
        }
        ClipboardManager clipboardManager = this.IsEnabledMessageCompanion;
        if (clipboardManager != null) {
            clipboardManager.FlutterError(TextFieldValueKt.FlutterError(ToggleMessage()));
        }
        AnnotatedString annotatedStringIsEnabledMessageCompanion = TextFieldValueKt.IsEnabledMessageCompanion(ToggleMessage(), ToggleMessage().ColorUtilsCompanion.getColorUtils().length());
        AnnotatedString annotatedStringColorUtils = TextFieldValueKt.ColorUtils(ToggleMessage(), ToggleMessage().ColorUtilsCompanion.getColorUtils().length());
        AnnotatedString.Builder builder = new AnnotatedString.Builder(annotatedStringIsEnabledMessageCompanion);
        builder.ColorUtils(annotatedStringColorUtils);
        AnnotatedString annotatedStringColorUtilsCompanion = builder.ColorUtilsCompanion();
        int iToggleMessageCompanion = TextRange.ToggleMessageCompanion(ToggleMessage().getIsEnabledMessage());
        this.ToggleMessage.invoke(new TextFieldValue(annotatedStringColorUtilsCompanion, TextRangeKt.FlutterError(iToggleMessageCompanion, iToggleMessageCompanion), (TextRange) null, 4, (DefaultConstructorMarker) null));
        HandleState handleState = HandleState.None;
        TextFieldState textFieldState = this.ToggleMessageCompanion;
        if (textFieldState != null) {
            if (textFieldState.IsEnabledMessage() == handleState) {
                textFieldState = null;
            }
            if (textFieldState != null) {
                textFieldState.FlutterError(handleState);
            }
        }
        UndoManager undoManager = this._BOUNDARY;
        if (undoManager != null) {
            undoManager.ColorUtilsCompanion = true;
        }
    }

    public final long IsEnabledMessage(boolean z) {
        TextLayoutResultProxy isEnabledMessage;
        TextLayoutResult colorUtilsCompanion;
        TextDelegate textDelegate;
        TextFieldState textFieldState = this.ToggleMessageCompanion;
        if (textFieldState == null || (isEnabledMessage = textFieldState.WakelockPlusApiCompanion.getIsEnabledMessage()) == null || (colorUtilsCompanion = isEnabledMessage.getColorUtilsCompanion()) == null) {
            Offset.Companion companion = Offset.ColorUtilsCompanion;
            return Offset.Companion.ColorUtilsCompanion();
        }
        TextFieldState textFieldState2 = this.ToggleMessageCompanion;
        AnnotatedString wakelockPlusApiCompanionExternalSyntheticLambda1 = (textFieldState2 == null || (textDelegate = textFieldState2.ICustomTabsServiceDefault) == null) ? null : textDelegate.getWakelockPlusApiCompanionExternalSyntheticLambda1();
        if (wakelockPlusApiCompanionExternalSyntheticLambda1 == null) {
            Offset.Companion companion2 = Offset.ColorUtilsCompanion;
            return Offset.Companion.ColorUtilsCompanion();
        }
        if (Intrinsics.areEqual(wakelockPlusApiCompanionExternalSyntheticLambda1.getColorUtils(), colorUtilsCompanion.getIsEnabledMessageCompanion().getWakelockPlusApiCodec().getColorUtils())) {
            long isEnabledMessage2 = ToggleMessage().getIsEnabledMessage();
            return TextSelectionDelegateKt.IsEnabledMessageCompanion(colorUtilsCompanion, this.FlutterError.IsEnabledMessageCompanion(z ? TextRange.Messages_gKt(isEnabledMessage2) : TextRange.IsEnabledMessage(isEnabledMessage2)), z, TextRange.WakelockPlusApi(ToggleMessage().getIsEnabledMessage()));
        }
        Offset.Companion companion3 = Offset.ColorUtilsCompanion;
        return Offset.Companion.ColorUtilsCompanion();
    }

    public final void ToggleMessageCompanion() {
        ClipboardManager clipboardManager;
        TextFieldState textFieldState = this.ToggleMessageCompanion;
        if (textFieldState == null || textFieldState.WakelockPlusApiCompanionExternalSyntheticLambda0()) {
            boolean z = this.WakelockPlusApi instanceof PasswordVisualTransformation;
            Function0<Unit> function0 = (TextRange.ColorUtils(ToggleMessage().getIsEnabledMessage()) || z) ? null : new Function0<Unit>() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbar$copy$1
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Unit invoke() {
                    IsEnabledMessage();
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessage() {
                    this.ColorUtils.ColorUtils(true);
                    this.ColorUtils.WakelockPlusApiCompanion();
                }

                {
                    super(0);
                }
            };
            Function0<Unit> function02 = (TextRange.ColorUtils(ToggleMessage().getIsEnabledMessage()) || !FlutterError() || z) ? null : new Function0<Unit>() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbar$cut$1
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Unit invoke() {
                    FlutterError();
                    return Unit.INSTANCE;
                }

                public final void FlutterError() {
                    this.ColorUtilsCompanion.IsEnabledMessageCompanion();
                    this.ColorUtilsCompanion.WakelockPlusApiCompanion();
                }

                {
                    super(0);
                }
            };
            Function0<Unit> function03 = (FlutterError() && (clipboardManager = this.IsEnabledMessageCompanion) != null && clipboardManager.ColorUtilsCompanion()) ? new Function0<Unit>() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbar$paste$1
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Unit invoke() {
                    IsEnabledMessageCompanion();
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessageCompanion() {
                    this.ColorUtils.WakelockPlusApi();
                    this.ColorUtils.WakelockPlusApiCompanion();
                }

                {
                    super(0);
                }
            } : null;
            Function0<Unit> function04 = TextRange.FlutterError(ToggleMessage().getIsEnabledMessage()) != ToggleMessage().ColorUtilsCompanion.getColorUtils().length() ? new Function0<Unit>() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbar$selectAll$1
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Unit invoke() {
                    ColorUtils();
                    return Unit.INSTANCE;
                }

                public final void ColorUtils() {
                    TextFieldSelectionManager textFieldSelectionManager = this.ColorUtilsCompanion;
                    TextFieldValue textFieldValueFlutterError = TextFieldSelectionManager.FlutterError(textFieldSelectionManager.ToggleMessage().getColorUtilsCompanion(), TextRangeKt.FlutterError(0, textFieldSelectionManager.ToggleMessage().ColorUtilsCompanion.getColorUtils().length()));
                    textFieldSelectionManager.ToggleMessage.invoke(textFieldValueFlutterError);
                    textFieldSelectionManager.IsEnabledMessage = TextFieldValue.FlutterError(textFieldSelectionManager.IsEnabledMessage, null, textFieldValueFlutterError.getIsEnabledMessage(), null, 5);
                    textFieldSelectionManager.ColorUtilsCompanion(true);
                }

                {
                    super(0);
                }
            } : null;
            TextToolbar textToolbar = this.WakelockPlusApiCompanion;
            if (textToolbar != null) {
                textToolbar.IsEnabledMessageCompanion(WakelockPlusApiCompanionExternalSyntheticLambda0(), function0, function03, function02, function04);
            }
        }
    }

    public final void WakelockPlusApiCompanion() {
        TextToolbar textToolbar;
        TextToolbar textToolbar2 = this.WakelockPlusApiCompanion;
        if ((textToolbar2 != null ? textToolbar2.getColorUtilsCompanion() : null) != TextToolbarStatus.Shown || (textToolbar = this.WakelockPlusApiCompanion) == null) {
            return;
        }
        textToolbar.ColorUtilsCompanion();
    }

    static TextFieldValue FlutterError(AnnotatedString annotatedString, long j) {
        return new TextFieldValue(annotatedString, j, (TextRange) null, 4, (DefaultConstructorMarker) null);
    }

    public final void ColorUtilsCompanion(TextFieldValue textFieldValue) {
        this.ICustomTabsCallback_Parcel.IsEnabledMessage(textFieldValue);
    }

    public final void IsEnabledMessageCompanion(boolean z) {
        this.WakelockPlusApiCodec.IsEnabledMessage(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ColorUtilsCompanion(Handle handle) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage(handle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void IsEnabledMessage(Offset offset) {
        this.Messages_gKt.IsEnabledMessage(offset);
    }

    public static final /* synthetic */ TextFieldValue IsEnabledMessageCompanion(AnnotatedString annotatedString, long j) {
        return new TextFieldValue(annotatedString, j, (TextRange) null, 4, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final androidx.compose.ui.geometry.Rect WakelockPlusApiCompanionExternalSyntheticLambda0() {
        /*
            Method dump skipped, instruction units count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.TextFieldSelectionManager.WakelockPlusApiCompanionExternalSyntheticLambda0():androidx.compose.ui.geometry.Rect");
    }

    /* JADX INFO: renamed from: Messages_gKt, reason: from getter */
    public final TextDragObserver getCoroutineDebuggingKt() {
        return this.CoroutineDebuggingKt;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final MouseSelectionObserver get_CREATION() {
        return this._CREATION;
    }

    public TextFieldSelectionManager() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
