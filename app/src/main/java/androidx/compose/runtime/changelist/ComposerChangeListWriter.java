package androidx.compose.runtime.changelist;

import androidx.compose.runtime.Anchor;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.IntStack;
import androidx.compose.runtime.SlotReader;
import androidx.compose.runtime.SlotTableKt;
import androidx.compose.runtime.Stack;
import androidx.compose.runtime.changelist.Operation;
import androidx.compose.runtime.changelist.Operations;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import io.ktor.http.LinkHeader;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 |2\u00020\u0001:\u0001|B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001e\u0010!\u001a\u00020\"2\u000e\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010$2\u0006\u0010%\u001a\u00020&J(\u0010'\u001a\u00020\"2\b\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020-J\u0006\u0010/\u001a\u00020\"J\u0016\u00100\u001a\u00020\"2\u0006\u00101\u001a\u00020&2\u0006\u00102\u001a\u000203J\"\u00104\u001a\u00020\"2\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\"062\u0006\u00108\u001a\u000207J\u0006\u00109\u001a\u00020\"J\u0006\u0010:\u001a\u00020\"J\u0006\u0010;\u001a\u00020\"J\u0016\u0010<\u001a\u00020\"2\u0006\u0010=\u001a\u00020\u00122\u0006\u0010>\u001a\u00020\u0012J\u0006\u0010?\u001a\u00020\"J\u0010\u0010@\u001a\u00020\"2\u0006\u00102\u001a\u000203H\u0002J\b\u0010A\u001a\u00020\"H\u0002J\u0006\u0010B\u001a\u00020\"J\u001a\u0010C\u001a\u00020\"2\u0006\u0010D\u001a\u00020\u00052\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&J\u0016\u0010E\u001a\u00020\"2\u0006\u00102\u001a\u0002032\u0006\u0010,\u001a\u00020FJ\u001e\u0010E\u001a\u00020\"2\u0006\u00102\u001a\u0002032\u0006\u0010,\u001a\u00020F2\u0006\u0010G\u001a\u00020HJ\u000e\u0010I\u001a\u00020\"2\u0006\u0010J\u001a\u00020\u0012J\u0010\u0010K\u001a\u00020\"2\b\u0010L\u001a\u0004\u0018\u00010\u0001J\u001e\u0010M\u001a\u00020\"2\u0006\u0010,\u001a\u00020\u00122\u0006\u0010.\u001a\u00020\u00122\u0006\u0010N\u001a\u00020\u0012J\u000e\u0010O\u001a\u00020\"2\u0006\u0010P\u001a\u00020\u0012J\u000e\u0010Q\u001a\u00020\"2\u0006\u0010P\u001a\u00020\u0012J\u0006\u0010R\u001a\u00020\"J\b\u0010S\u001a\u00020\"H\u0002J\b\u0010T\u001a\u00020\"H\u0002J\b\u0010U\u001a\u00020\"H\u0002J\u0012\u0010V\u001a\u00020\"2\b\b\u0002\u0010W\u001a\u00020\fH\u0002J \u0010X\u001a\u00020\"2\u0006\u0010.\u001a\u00020\u00122\u0006\u0010,\u001a\u00020\u00122\u0006\u0010N\u001a\u00020\u0012H\u0002J\b\u0010Y\u001a\u00020\"H\u0002J\u0012\u0010Z\u001a\u00020\"2\b\b\u0002\u0010[\u001a\u00020\fH\u0002J\u0018\u0010\\\u001a\u00020\"2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0006\u0010]\u001a\u00020\"J\u0006\u0010^\u001a\u00020\"J\u001e\u0010_\u001a\u00020\"2\u0006\u00108\u001a\u00020`2\u0006\u0010*\u001a\u00020+2\u0006\u0010a\u001a\u00020-J\u000e\u0010b\u001a\u00020\"2\u0006\u0010c\u001a\u00020dJ\u0006\u0010e\u001a\u00020\"J\u0016\u0010f\u001a\u00020\"2\u0006\u0010=\u001a\u00020\u00122\u0006\u0010N\u001a\u00020\u0012J\u0006\u0010g\u001a\u00020\"J\u0006\u0010h\u001a\u00020\"J\u0014\u0010i\u001a\u00020\"2\f\u0010j\u001a\b\u0012\u0004\u0012\u00020\"0kJ\u0006\u0010l\u001a\u00020\"J\u0010\u0010m\u001a\u00020\"2\b\u0010n\u001a\u0004\u0018\u00010\u0001J>\u0010o\u001a\u00020\"\"\u0004\b\u0000\u0010p\"\u0004\b\u0001\u0010q2\u0006\u0010c\u001a\u0002Hq2\u001d\u0010r\u001a\u0019\u0012\u0004\u0012\u0002Hp\u0012\u0004\u0012\u0002Hq\u0012\u0004\u0012\u00020\"0s¢\u0006\u0002\bt¢\u0006\u0002\u0010uJ\u0018\u0010v\u001a\u00020\"2\b\u0010c\u001a\u0004\u0018\u00010\u00012\u0006\u0010w\u001a\u00020\u0012J\u0010\u0010x\u001a\u00020\"2\b\u0010L\u001a\u0004\u0018\u00010\u0001J\u001f\u0010y\u001a\u00020\"2\u0006\u0010z\u001a\u00020\u00052\f\u0010r\u001a\b\u0012\u0004\u0012\u00020\"0kH\u0086\bJ\u0017\u0010{\u001a\u00020\"2\f\u0010r\u001a\b\u0012\u0004\u0012\u00020\"0kH\u0086\bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006}"}, d2 = {"Landroidx/compose/runtime/changelist/ComposerChangeListWriter;", "", "composer", "Landroidx/compose/runtime/ComposerImpl;", "changeList", "Landroidx/compose/runtime/changelist/ChangeList;", "(Landroidx/compose/runtime/ComposerImpl;Landroidx/compose/runtime/changelist/ChangeList;)V", "getChangeList", "()Landroidx/compose/runtime/changelist/ChangeList;", "setChangeList", "(Landroidx/compose/runtime/changelist/ChangeList;)V", "implicitRootStart", "", "getImplicitRootStart", "()Z", "setImplicitRootStart", "(Z)V", "moveCount", "", "moveFrom", "moveTo", "pendingDownNodes", "Landroidx/compose/runtime/Stack;", "pendingUps", "reader", "Landroidx/compose/runtime/SlotReader;", "getReader", "()Landroidx/compose/runtime/SlotReader;", "removeFrom", "startedGroup", "startedGroups", "Landroidx/compose/runtime/IntStack;", "writersReaderDelta", "copyNodesToNewAnchorLocation", "", "nodes", "", "effectiveNodeIndex", "Landroidx/compose/runtime/internal/IntRef;", "copySlotTableToAnchorLocation", "resolvedState", "Landroidx/compose/runtime/MovableContentState;", "parentContext", "Landroidx/compose/runtime/CompositionContext;", Constants.MessagePayloadKeys.FROM, "Landroidx/compose/runtime/MovableContentStateReference;", "to", "deactivateCurrentGroup", "determineMovableContentNodeIndex", "effectiveNodeIndexOut", LinkHeader.Parameters.Anchor, "Landroidx/compose/runtime/Anchor;", "endCompositionScope", "action", "Lkotlin/Function1;", "Landroidx/compose/runtime/Composition;", "composition", "endCurrentGroup", "endMovableContentPlacement", "endNodeMovement", "endNodeMovementAndDeleteNode", "nodeIndex", "group", "endRoot", "ensureGroupStarted", "ensureRootStarted", "finalizeComposition", "includeOperationsIn", "other", "insertSlots", "Landroidx/compose/runtime/SlotTable;", "fixups", "Landroidx/compose/runtime/changelist/FixupList;", "moveCurrentGroup", "offset", "moveDown", "node", "moveNode", "count", "moveReaderRelativeTo", FirebaseAnalytics.Param.LOCATION, "moveReaderToAbsolute", "moveUp", "pushApplierOperationPreamble", "pushPendingUpsAndDowns", "pushSlotEditingOperationPreamble", "pushSlotTableOperationPreamble", "useParentSlot", "realizeMoveNode", "realizeNodeMovementOperations", "realizeOperationLocation", "forParent", "realizeRemoveNode", "recordSlotEditing", "releaseMovableContent", "releaseMovableGroupAtCurrent", "Landroidx/compose/runtime/ControlledComposition;", "reference", "remember", "value", "Landroidx/compose/runtime/RememberObserver;", "removeCurrentGroup", "removeNode", "resetSlots", "resetTransientState", "sideEffect", "effect", "Lkotlin/Function0;", "skipToEndOfCurrentGroup", "updateAuxData", "data", "updateNode", "T", "V", "block", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "updateValue", "groupSlotIndex", "useNode", "withChangeList", "newChangeList", "withoutImplicitRootStart", "Companion", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ComposerChangeListWriter {
    public static final Companion ColorUtils = new Companion(null);
    public static final int FlutterError = 8;
    private int ArtificialStackFrames;
    public final ComposerImpl ColorUtilsCompanion;
    public ChangeList IsEnabledMessage;
    public int WakelockPlusApi;
    public boolean WakelockPlusApiCompanion;
    public int WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final IntStack WakelockPlusApiCompanionExternalSyntheticLambda0 = new IntStack();
    public boolean IsEnabledMessageCompanion = true;
    public Stack<Object> ToggleMessageCompanion = new Stack<>();
    private int WakelockPlusApiCompanioncodec2 = -1;
    public int Messages_gKt = -1;
    public int ToggleMessage = -1;

    public ComposerChangeListWriter(ComposerImpl composerImpl, ChangeList changeList) {
        this.ColorUtilsCompanion = composerImpl;
        this.IsEnabledMessage = changeList;
    }

    public final void ColorUtilsCompanion() {
        if (this.ColorUtilsCompanion.ITrustedWebActivityService.ToggleMessageCompanion > 0) {
            SlotReader slotReader = this.ColorUtilsCompanion.ITrustedWebActivityService;
            int i = slotReader.ToggleMessage;
            IntStack intStack = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            if ((intStack.ColorUtilsCompanion > 0 ? intStack.IsEnabledMessageCompanion[intStack.ColorUtilsCompanion - 1] : -2) != i) {
                WakelockPlusApi();
                if (i > 0) {
                    Anchor anchorIsEnabledMessage = slotReader.IsEnabledMessage(i);
                    this.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError(i);
                    ColorUtilsCompanion(anchorIsEnabledMessage);
                }
            }
        }
    }

    public final void FlutterError(boolean z) {
        int i;
        if (z) {
            i = this.ColorUtilsCompanion.ITrustedWebActivityService.ToggleMessage;
        } else {
            i = this.ColorUtilsCompanion.ITrustedWebActivityService.ColorUtils;
        }
        int i2 = i - this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (i2 < 0) {
            ComposerKt.IsEnabledMessage("Tried to seek backward".toString());
            throw new KotlinNothingValueException();
        }
        if (i2 > 0) {
            this.IsEnabledMessage.ColorUtilsCompanion(i2);
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i;
        }
    }

    public final void FlutterError(int i, int i2) {
        if (i2 > 0) {
            if (i < 0) {
                StringBuilder sb = new StringBuilder("Invalid remove index ");
                sb.append(i);
                ComposerKt.IsEnabledMessage(sb.toString().toString());
                throw new KotlinNothingValueException();
            }
            if (this.WakelockPlusApiCompanioncodec2 == i) {
                this.WakelockPlusApi += i2;
                return;
            }
            IsEnabledMessageCompanion();
            this.WakelockPlusApiCompanioncodec2 = i;
            this.WakelockPlusApi = i2;
        }
    }

    public final void IsEnabledMessage() {
        int i = this.ArtificialStackFrames;
        if (i > 0) {
            this.IsEnabledMessage.IsEnabledMessage(i);
            this.ArtificialStackFrames = 0;
        }
        if (!this.ToggleMessageCompanion.IsEnabledMessageCompanion.isEmpty()) {
            this.IsEnabledMessage.FlutterError(this.ToggleMessageCompanion.IsEnabledMessage());
            this.ToggleMessageCompanion.IsEnabledMessageCompanion.clear();
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/runtime/changelist/ComposerChangeListWriter$Companion;", "", "<init>", "()V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final void ColorUtilsCompanion(Anchor anchor) {
        FlutterError(false);
        Operations operations = this.IsEnabledMessage.ColorUtils;
        Operation.EnsureGroupStarted ensureGroupStarted = Operation.EnsureGroupStarted.INSTANCE;
        operations.IsEnabledMessageCompanion(ensureGroupStarted);
        Operations operationsColorUtilsCompanion = Operations.WriteScope.ColorUtilsCompanion(operations);
        Operation.EnsureGroupStarted ensureGroupStarted2 = Operation.EnsureGroupStarted.INSTANCE;
        Operations.WriteScope.FlutterError(operationsColorUtilsCompanion, Operation.ObjectParameter.FlutterError(0), anchor);
        if (operations.ToggleMessage == Operations.ColorUtils(ensureGroupStarted.getColorUtilsCompanion()) && operations.WakelockPlusApi == Operations.ColorUtils(ensureGroupStarted.getIsEnabledMessage())) {
            this.WakelockPlusApiCompanion = true;
            return;
        }
        StringBuilder sb = new StringBuilder();
        int colorUtilsCompanion = ensureGroupStarted.getColorUtilsCompanion();
        int i = 0;
        for (int i2 = 0; i2 < colorUtilsCompanion; i2++) {
            if (((1 << i2) & operations.ToggleMessage) != 0) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(ensureGroupStarted.IsEnabledMessageCompanion(Operation.IntParameter.IsEnabledMessage(i2)));
                i++;
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        StringBuilder sb2 = new StringBuilder();
        int isEnabledMessage = ensureGroupStarted.getIsEnabledMessage();
        int i3 = 0;
        for (int i4 = 0; i4 < isEnabledMessage; i4++) {
            if (((1 << i4) & operations.WakelockPlusApi) != 0) {
                if (i > 0) {
                    sb2.append(", ");
                }
                sb2.append(ensureGroupStarted.ColorUtilsCompanion(Operation.ObjectParameter.FlutterError(i4)));
                i3++;
            }
        }
        String string2 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "");
        StringBuilder sb3 = new StringBuilder("Error while pushing ");
        sb3.append(ensureGroupStarted);
        sb3.append(". Not all arguments were provided. Missing ");
        sb3.append(i);
        sb3.append(" int arguments (");
        sb3.append(string);
        sb3.append(") and ");
        sb3.append(i3);
        sb3.append(" object arguments (");
        sb3.append(string2);
        sb3.append(").");
        throw new IllegalStateException(sb3.toString().toString());
    }

    private final void WakelockPlusApi() {
        if (this.WakelockPlusApiCompanion || !this.IsEnabledMessageCompanion) {
            return;
        }
        FlutterError(false);
        this.IsEnabledMessage.ColorUtils.ColorUtils(Operation.EnsureRootGroupStarted.INSTANCE);
        this.WakelockPlusApiCompanion = true;
    }

    private final void IsEnabledMessageCompanion(int i, int i2, int i3) {
        IsEnabledMessage();
        Operations operations = this.IsEnabledMessage.ColorUtils;
        Operation.MoveNode moveNode = Operation.MoveNode.INSTANCE;
        operations.IsEnabledMessageCompanion(moveNode);
        Operations operationsColorUtilsCompanion = Operations.WriteScope.ColorUtilsCompanion(operations);
        Operation.MoveNode moveNode2 = Operation.MoveNode.INSTANCE;
        Operations.WriteScope.FlutterError(operationsColorUtilsCompanion, Operation.IntParameter.IsEnabledMessage(1), i);
        Operation.MoveNode moveNode3 = Operation.MoveNode.INSTANCE;
        Operations.WriteScope.FlutterError(operationsColorUtilsCompanion, Operation.IntParameter.IsEnabledMessage(0), i2);
        Operation.MoveNode moveNode4 = Operation.MoveNode.INSTANCE;
        Operations.WriteScope.FlutterError(operationsColorUtilsCompanion, Operation.IntParameter.IsEnabledMessage(2), i3);
        if (operations.ToggleMessage == Operations.ColorUtils(moveNode.getColorUtilsCompanion()) && operations.WakelockPlusApi == Operations.ColorUtils(moveNode.getIsEnabledMessage())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int colorUtilsCompanion = moveNode.getColorUtilsCompanion();
        int i4 = 0;
        for (int i5 = 0; i5 < colorUtilsCompanion; i5++) {
            if (((1 << i5) & operations.ToggleMessage) != 0) {
                if (i4 > 0) {
                    sb.append(", ");
                }
                sb.append(moveNode.IsEnabledMessageCompanion(Operation.IntParameter.IsEnabledMessage(i5)));
                i4++;
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        StringBuilder sb2 = new StringBuilder();
        int isEnabledMessage = moveNode.getIsEnabledMessage();
        int i6 = 0;
        for (int i7 = 0; i7 < isEnabledMessage; i7++) {
            if (((1 << i7) & operations.WakelockPlusApi) != 0) {
                if (i4 > 0) {
                    sb2.append(", ");
                }
                sb2.append(moveNode.ColorUtilsCompanion(Operation.ObjectParameter.FlutterError(i7)));
                i6++;
            }
        }
        String string2 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "");
        StringBuilder sb3 = new StringBuilder("Error while pushing ");
        sb3.append(moveNode);
        sb3.append(". Not all arguments were provided. Missing ");
        sb3.append(i4);
        sb3.append(" int arguments (");
        sb3.append(string);
        sb3.append(") and ");
        sb3.append(i6);
        sb3.append(" object arguments (");
        sb3.append(string2);
        sb3.append(").");
        throw new IllegalStateException(sb3.toString().toString());
    }

    public final void IsEnabledMessageCompanion() {
        int i = this.WakelockPlusApi;
        if (i > 0) {
            int i2 = this.WakelockPlusApiCompanioncodec2;
            if (i2 < 0) {
                IsEnabledMessageCompanion(this.ToggleMessage, this.Messages_gKt, i);
                this.Messages_gKt = -1;
                this.ToggleMessage = -1;
            } else {
                IsEnabledMessage();
                this.IsEnabledMessage.FlutterError(i2, i);
                this.WakelockPlusApiCompanioncodec2 = -1;
            }
            this.WakelockPlusApi = 0;
        }
    }

    public final void IsEnabledMessageCompanion(int i, int i2) {
        IsEnabledMessageCompanion();
        IsEnabledMessage();
        int iWakelockPlusApiCompanionExternalSyntheticLambda0 = SlotTableKt.Messages_gKt(this.ColorUtilsCompanion.ITrustedWebActivityService.WakelockPlusApi, i2) ? 1 : SlotTableKt.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ColorUtilsCompanion.ITrustedWebActivityService.WakelockPlusApi, i2);
        if (iWakelockPlusApiCompanionExternalSyntheticLambda0 > 0) {
            FlutterError(i, iWakelockPlusApiCompanionExternalSyntheticLambda0);
        }
    }

    public final void FlutterError() {
        if (this.WakelockPlusApiCompanion) {
            FlutterError(false);
            FlutterError(false);
            this.IsEnabledMessage.ColorUtils.ColorUtils(Operation.EndCurrentGroup.INSTANCE);
            this.WakelockPlusApiCompanion = false;
        }
    }

    public final void ColorUtils() {
        if (!this.ToggleMessageCompanion.IsEnabledMessageCompanion.isEmpty()) {
            this.ToggleMessageCompanion.IsEnabledMessageCompanion.remove(r0.IsEnabledMessageCompanion.size() - 1);
        } else {
            this.ArtificialStackFrames++;
        }
    }
}
