package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.selection.Selection;
import androidx.compose.foundation.text2.input.internal.TextLayoutStateKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.HapticFeedbackType;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.platform.ClipboardManager;
import androidx.compose.ui.platform.TextToolbar;
import androidx.compose.ui.platform.TextToolbarStatus;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.unit.IntSize;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0004\b\r\u0010\u000eJ*\u0010\u0007\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\bJ\u000f\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\bJ2\u0010\u0007\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u001fH\u0000ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010!J\u000f\u0010\"\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010\bR\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00110#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010$R\u001c\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010$R\u0018\u0010\"\u001a\u0004\u0018\u00010&8\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\"\u0010'R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00188\u0007@GX\u0086\f¢\u0006\u0006\n\u0004\b%\u0010(R2\u0010\u001c\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000f8G@CX\u0086\u008e\u0002ø\u0001\u0001¢\u0006\u0012\n\u0004\b\n\u0010$\u001a\u0004\b%\u0010)\"\u0004\b\u001c\u0010*R.\u0010-\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000f8A@CX\u0081\u008e\u0002ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0017\u0010$\u001a\u0004\b\u001c\u0010+\"\u0004\b\u0007\u0010,R.\u0010/\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000f8A@CX\u0081\u008e\u0002ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0015\u0010$\u001a\u0004\b.\u0010+\"\u0004\b\"\u0010,R/\u00104\u001a\u0004\u0018\u0001002\b\u0010\u0003\u001a\u0004\u0018\u0001008G@CX\u0087\u008e\u0002¢\u0006\u0012\n\u0004\b1\u0010$\u001a\u0004\b-\u00102\"\u0004\b\"\u00103R2\u0010.\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000f8G@CX\u0087\u008e\u0002ø\u0001\u0001¢\u0006\u0012\n\u0004\b5\u0010$\u001a\u0004\b6\u0010)\"\u0004\b\"\u0010*R\u0016\u00106\u001a\u0002078\u0007@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u0007\u00108R\u0018\u0010\r\u001a\u0004\u0018\u0001098\u0006@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b6\u0010:R+\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00118G@GX\u0087\u008e\u0002¢\u0006\u0012\n\u0004\b;\u0010$\u001a\u0004\b/\u0010\u0016\"\u0004\b\u0007\u0010<R\u001e\u0010\n\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00118G@GX\u0086\u000e¢\u0006\u0006\"\u0004\b\u001c\u0010<R$\u0010\u0015\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\u0004\u0012\u00020\u00060=8\u0007@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b4\u0010>R\u001b\u0010\u0017\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0083\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b/\u0010?R\u0018\u0010;\u001a\u0004\u0018\u00010\u00138\u0000@\u0000X\u0081\f¢\u0006\u0006\n\u0004\b-\u0010@R\u0014\u0010B\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b.\u0010AR\u0016\u00105\u001a\u00020\u00118\u0000@AX\u0081\f¢\u0006\u0006\n\u0004\b\r\u0010CR2\u00101\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000f8G@CX\u0087\u008e\u0002ø\u0001\u0001¢\u0006\u0012\n\u0004\bD\u0010$\u001a\u0004\b4\u0010)\"\u0004\b\u001e\u0010*R\u0018\u0010D\u001a\u0004\u0018\u00010E8\u0006@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b\u0019\u0010F\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/text/selection/SelectionManager;", "", "Landroidx/compose/foundation/text/selection/SelectionRegistrarImpl;", "p0", "<init>", "(Landroidx/compose/foundation/text/selection/SelectionRegistrarImpl;)V", "", "IsEnabledMessage", "()V", "Landroidx/compose/ui/geometry/Rect;", "WakelockPlusApiCompanioncodec2", "()Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/text/AnnotatedString;", "ArtificialStackFrames", "()Landroidx/compose/ui/text/AnnotatedString;", "Landroidx/compose/ui/geometry/Offset;", "p1", "", "p2", "Landroidx/compose/foundation/text/selection/SelectionLayout;", "(JJZ)Landroidx/compose/foundation/text/selection/SelectionLayout;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()Z", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Landroidx/compose/ui/layout/LayoutCoordinates;", "WakelockPlusApiCodec", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "Landroidx/compose/foundation/text/selection/Selection;", "ColorUtils", "(Landroidx/compose/foundation/text/selection/SelectionLayout;Landroidx/compose/foundation/text/selection/Selection;)V", "FlutterError", "Landroidx/compose/foundation/text/selection/SelectionAdjustment;", "p3", "(JJZLandroidx/compose/foundation/text/selection/SelectionAdjustment;)Z", "IsEnabledMessageCompanion", "Landroidx/compose/runtime/MutableState;", "Landroidx/compose/runtime/MutableState;", "ColorUtilsCompanion", "Landroidx/compose/ui/platform/ClipboardManager;", "Landroidx/compose/ui/platform/ClipboardManager;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "()Landroidx/compose/ui/geometry/Offset;", "(Landroidx/compose/ui/geometry/Offset;)V", "()J", "(J)V", "WakelockPlusApiCompanion", "Messages_gKt", "ToggleMessage", "Landroidx/compose/foundation/text/Handle;", "CoroutineDebuggingKt", "()Landroidx/compose/foundation/text/Handle;", "(Landroidx/compose/foundation/text/Handle;)V", "WakelockPlusApi", "ICustomTabsCallbackDefault", "ToggleMessageCompanion", "Landroidx/compose/ui/focus/FocusRequester;", "Landroidx/compose/ui/focus/FocusRequester;", "Landroidx/compose/ui/hapticfeedback/HapticFeedback;", "Landroidx/compose/ui/hapticfeedback/HapticFeedback;", "_CREATION", "(Z)V", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "Landroidx/compose/ui/geometry/Offset;", "Landroidx/compose/foundation/text/selection/SelectionLayout;", "Landroidx/compose/foundation/text/selection/SelectionRegistrarImpl;", "_BOUNDARY", "Z", "ICustomTabsCallback", "Landroidx/compose/ui/platform/TextToolbar;", "Landroidx/compose/ui/platform/TextToolbar;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SelectionManager {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    boolean ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    LayoutCoordinates IsEnabledMessage;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private final MutableState WakelockPlusApi;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private final MutableState CoroutineDebuggingKt;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private final MutableState Messages_gKt;
    ClipboardManager IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    final SelectionRegistrarImpl _BOUNDARY;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    Offset WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    HapticFeedback ArtificialStackFrames;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    TextToolbar ICustomTabsCallback;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    public SelectionLayout _CREATION;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final MutableState WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final MutableState ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final MutableState ColorUtils;
    final MutableState<Selection> FlutterError = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(null, null, 2, null);

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final MutableState<Boolean> ColorUtilsCompanion = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Boolean.TRUE, null, 2, null);

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    Function1<? super Selection, Unit> WakelockPlusApiCompanionExternalSyntheticLambda1 = new Function1<Selection, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionManager$onSelectionChange$1
        public final void FlutterError(Selection selection) {
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(Selection selection) {
            FlutterError(selection);
            return Unit.INSTANCE;
        }
    };

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    FocusRequester ToggleMessageCompanion = new FocusRequester();

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private final MutableState WakelockPlusApiCodec = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Boolean.FALSE, null, 2, null);

    public SelectionManager(SelectionRegistrarImpl selectionRegistrarImpl) {
        this._BOUNDARY = selectionRegistrarImpl;
        Offset.Companion companion = Offset.ColorUtilsCompanion;
        this.WakelockPlusApiCompanion = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Offset.ColorUtilsCompanion(Offset.Companion.IsEnabledMessageCompanion()), null, 2, null);
        Offset.Companion companion2 = Offset.ColorUtilsCompanion;
        this.ToggleMessage = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Offset.ColorUtilsCompanion(Offset.Companion.IsEnabledMessageCompanion()), null, 2, null);
        this.CoroutineDebuggingKt = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(null, null, 2, null);
        this.Messages_gKt = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(null, null, 2, null);
        this.WakelockPlusApi = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(null, null, 2, null);
        this.ColorUtils = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(null, null, 2, null);
        selectionRegistrarImpl.IsEnabledMessageCompanion = new Function1<Long, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionManager.1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Long l) {
                ColorUtilsCompanion(l.longValue());
                return Unit.INSTANCE;
            }

            public final void ColorUtilsCompanion(long j) {
                if (SelectionManager.this._BOUNDARY.IsEnabledMessageCompanion().containsKey(Long.valueOf(j))) {
                    SelectionManager.this.FlutterError();
                    SelectionManager.this.IsEnabledMessageCompanion();
                }
            }

            {
                super(1);
            }
        };
        selectionRegistrarImpl.WakelockPlusApiCompanion = new Function4<Boolean, LayoutCoordinates, Offset, SelectionAdjustment, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionManager.2
            @Override // kotlin.jvm.functions.Function4
            public final /* synthetic */ Unit invoke(Boolean bool, LayoutCoordinates layoutCoordinates, Offset offset, SelectionAdjustment selectionAdjustment) {
                FlutterError(bool.booleanValue(), layoutCoordinates, offset.ColorUtils, selectionAdjustment);
                return Unit.INSTANCE;
            }

            public final void FlutterError(boolean z, LayoutCoordinates layoutCoordinates, long j, SelectionAdjustment selectionAdjustment) {
                long jToggleMessageCompanion = layoutCoordinates.ToggleMessageCompanion();
                Rect rect = new Rect(0.0f, 0.0f, IntSize.ColorUtilsCompanion(jToggleMessageCompanion), IntSize.IsEnabledMessageCompanion(jToggleMessageCompanion));
                if (!SelectionManagerKt.ColorUtils(rect, j)) {
                    j = TextLayoutStateKt.ColorUtils(j, rect);
                }
                long jColorUtils = SelectionManager.ColorUtils(SelectionManager.this, layoutCoordinates, j);
                if (OffsetKt.IsEnabledMessage(jColorUtils)) {
                    SelectionManager.this.ColorUtils(z);
                    SelectionManager.ColorUtilsCompanion(SelectionManager.this, jColorUtils, selectionAdjustment);
                    SelectionManager.this.ToggleMessageCompanion.IsEnabledMessage();
                    SelectionManager selectionManager = SelectionManager.this;
                    selectionManager.ICustomTabsCallbackDefault = false;
                    selectionManager.IsEnabledMessageCompanion();
                }
            }

            {
                super(4);
            }
        };
        selectionRegistrarImpl.ToggleMessage = new Function2<Boolean, Long, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionManager.3
            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Unit invoke(Boolean bool, Long l) {
                ColorUtils(bool.booleanValue(), l.longValue());
                return Unit.INSTANCE;
            }

            public final void ColorUtils(boolean z, long j) {
                HapticFeedback hapticFeedback;
                SelectionManager selectionManager = SelectionManager.this;
                Selection isEnabledMessage = selectionManager.FlutterError.getIsEnabledMessage();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                List<Selectable> listColorUtilsCompanion = selectionManager._BOUNDARY.ColorUtilsCompanion(selectionManager.WakelockPlusApiCodec());
                int size = listColorUtilsCompanion.size();
                Selection selectionIsEnabledMessage = null;
                for (int i = 0; i < size; i++) {
                    Selectable selectable = listColorUtilsCompanion.get(i);
                    Selection selectionColorUtils = selectable.IsEnabledMessage() == j ? selectable.ColorUtils() : null;
                    if (selectionColorUtils != null) {
                        linkedHashMap.put(Long.valueOf(selectable.IsEnabledMessage()), selectionColorUtils);
                    }
                    selectionIsEnabledMessage = SelectionManagerKt.IsEnabledMessage(selectionIsEnabledMessage, selectionColorUtils);
                }
                if (selectionManager.ColorUtilsCompanion.getIsEnabledMessage().booleanValue() && !Intrinsics.areEqual(selectionIsEnabledMessage, isEnabledMessage) && (hapticFeedback = selectionManager.ArtificialStackFrames) != null) {
                    HapticFeedbackType.Companion companion3 = HapticFeedbackType.INSTANCE;
                    hapticFeedback.FlutterError(HapticFeedbackType.Companion.ColorUtils());
                }
                Pair pair = new Pair(selectionIsEnabledMessage, linkedHashMap);
                Selection selection = (Selection) pair.component1();
                Map<Long, Selection> map = (Map) pair.component2();
                if (!Intrinsics.areEqual(selection, SelectionManager.this.FlutterError.getIsEnabledMessage())) {
                    SelectionManager.this._BOUNDARY.IsEnabledMessage(map);
                    SelectionManager.this.WakelockPlusApiCompanionExternalSyntheticLambda1.invoke(selection);
                }
                SelectionManager.this.ColorUtils(z);
                SelectionManager.this.ToggleMessageCompanion.IsEnabledMessage();
                SelectionManager selectionManager2 = SelectionManager.this;
                selectionManager2.ICustomTabsCallbackDefault = false;
                selectionManager2.IsEnabledMessageCompanion();
            }

            {
                super(2);
            }
        };
        selectionRegistrarImpl.ToggleMessageCompanion = new Function6<Boolean, LayoutCoordinates, Offset, Offset, Boolean, SelectionAdjustment, Boolean>() { // from class: androidx.compose.foundation.text.selection.SelectionManager.4
            @Override // kotlin.jvm.functions.Function6
            public final /* synthetic */ Boolean invoke(Boolean bool, LayoutCoordinates layoutCoordinates, Offset offset, Offset offset2, Boolean bool2, SelectionAdjustment selectionAdjustment) {
                return IsEnabledMessageCompanion(bool.booleanValue(), layoutCoordinates, offset.ColorUtils, offset2.ColorUtils, bool2.booleanValue(), selectionAdjustment);
            }

            public final Boolean IsEnabledMessageCompanion(boolean z, LayoutCoordinates layoutCoordinates, long j, long j2, boolean z2, SelectionAdjustment selectionAdjustment) {
                long jColorUtils = SelectionManager.ColorUtils(SelectionManager.this, layoutCoordinates, j);
                long jColorUtils2 = SelectionManager.ColorUtils(SelectionManager.this, layoutCoordinates, j2);
                SelectionManager.this.ColorUtils(z);
                return Boolean.valueOf(SelectionManager.this.IsEnabledMessage(Offset.ColorUtilsCompanion(jColorUtils).ColorUtils, jColorUtils2, z2, selectionAdjustment));
            }

            {
                super(6);
            }
        };
        selectionRegistrarImpl.Messages_gKt = new Function0<Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionManager.5
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                IsEnabledMessageCompanion();
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessageCompanion() {
                SelectionManager selectionManager = SelectionManager.this;
                selectionManager.ICustomTabsCallbackDefault = true;
                selectionManager.IsEnabledMessageCompanion();
                SelectionManager.this.IsEnabledMessageCompanion((Handle) null);
                SelectionManager.this.ColorUtils((Offset) null);
            }

            {
                super(0);
            }
        };
        selectionRegistrarImpl.WakelockPlusApi = new Function1<Long, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionManager.6
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Long l) {
                FlutterError(l.longValue());
                return Unit.INSTANCE;
            }

            public final void FlutterError(long j) {
                if (SelectionManager.this._BOUNDARY.IsEnabledMessageCompanion().containsKey(Long.valueOf(j))) {
                    SelectionManager.this.WakelockPlusApiCompanionExternalSyntheticLambda0();
                    SelectionManager.this.FlutterError.IsEnabledMessage(null);
                }
            }

            {
                super(1);
            }
        };
        selectionRegistrarImpl.ColorUtils = new Function1<Long, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionManager.7
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Long l) {
                ColorUtils(l.longValue());
                return Unit.INSTANCE;
            }

            public final void ColorUtils(long j) {
                Selection.AnchorInfo colorUtilsCompanion;
                Selection.AnchorInfo flutterError;
                Selection isEnabledMessage = SelectionManager.this.FlutterError.getIsEnabledMessage();
                if (isEnabledMessage != null && (flutterError = isEnabledMessage.getFlutterError()) != null && j == flutterError.getIsEnabledMessage()) {
                    SelectionManager.this.FlutterError((Offset) null);
                }
                Selection isEnabledMessage2 = SelectionManager.this.FlutterError.getIsEnabledMessage();
                if (isEnabledMessage2 != null && (colorUtilsCompanion = isEnabledMessage2.getColorUtilsCompanion()) != null && j == colorUtilsCompanion.getIsEnabledMessage()) {
                    SelectionManager.this.IsEnabledMessageCompanion((Offset) null);
                }
                if (SelectionManager.this._BOUNDARY.IsEnabledMessageCompanion().containsKey(Long.valueOf(j))) {
                    SelectionManager.this.IsEnabledMessageCompanion();
                }
            }

            {
                super(1);
            }
        };
    }

    public static final /* synthetic */ long ColorUtils(SelectionManager selectionManager, LayoutCoordinates layoutCoordinates, long j) {
        LayoutCoordinates layoutCoordinates2 = selectionManager.IsEnabledMessage;
        if (layoutCoordinates2 == null || !layoutCoordinates2.Messages_gKt()) {
            Offset.Companion companion = Offset.ColorUtilsCompanion;
            return Offset.Companion.ColorUtilsCompanion();
        }
        return selectionManager.WakelockPlusApiCodec().IsEnabledMessage(layoutCoordinates, j);
    }

    public static final /* synthetic */ void ColorUtilsCompanion(SelectionManager selectionManager, long j, SelectionAdjustment selectionAdjustment) {
        selectionManager._CREATION = null;
        Offset.Companion companion = Offset.ColorUtilsCompanion;
        selectionManager.IsEnabledMessage(j, Offset.Companion.ColorUtilsCompanion(), false, selectionAdjustment);
    }

    public final void ColorUtils(boolean z) {
        if (this.ColorUtilsCompanion.getIsEnabledMessage().booleanValue() != z) {
            this.ColorUtilsCompanion.IsEnabledMessage(Boolean.valueOf(z));
            IsEnabledMessageCompanion();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean ToggleMessage() {
        return ((Boolean) this.WakelockPlusApiCodec.getIsEnabledMessage()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void IsEnabledMessage(long j) {
        this.WakelockPlusApiCompanion.IsEnabledMessage(Offset.ColorUtilsCompanion(j));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long ColorUtils() {
        return ((Offset) this.WakelockPlusApiCompanion.getIsEnabledMessage()).ColorUtils;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void IsEnabledMessageCompanion(long j) {
        this.ToggleMessage.IsEnabledMessage(Offset.ColorUtilsCompanion(j));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long Messages_gKt() {
        return ((Offset) this.ToggleMessage.getIsEnabledMessage()).ColorUtils;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Offset WakelockPlusApi() {
        return (Offset) this.CoroutineDebuggingKt.getIsEnabledMessage();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Offset ToggleMessageCompanion() {
        return (Offset) this.Messages_gKt.getIsEnabledMessage();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Handle WakelockPlusApiCompanion() {
        return (Handle) this.WakelockPlusApi.getIsEnabledMessage();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Offset ColorUtilsCompanion() {
        return (Offset) this.ColorUtils.getIsEnabledMessage();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void FlutterError() {
        /*
            r11 = this;
            androidx.compose.runtime.MutableState<androidx.compose.foundation.text.selection.Selection> r0 = r11.FlutterError
            java.lang.Object r0 = r0.getIsEnabledMessage()
            androidx.compose.foundation.text.selection.Selection r0 = (androidx.compose.foundation.text.selection.Selection) r0
            androidx.compose.ui.layout.LayoutCoordinates r1 = r11.IsEnabledMessage
            r2 = 0
            if (r0 == 0) goto L26
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r3 = r0.getFlutterError()
            if (r3 == 0) goto L26
            androidx.compose.foundation.text.selection.SelectionRegistrarImpl r4 = r11._BOUNDARY
            java.util.Map<java.lang.Long, androidx.compose.foundation.text.selection.Selectable> r4 = r4.IsEnabledMessage
            long r5 = r3.getIsEnabledMessage()
            java.lang.Long r3 = java.lang.Long.valueOf(r5)
            java.lang.Object r3 = r4.get(r3)
            androidx.compose.foundation.text.selection.Selectable r3 = (androidx.compose.foundation.text.selection.Selectable) r3
            goto L27
        L26:
            r3 = r2
        L27:
            if (r0 == 0) goto L42
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r4 = r0.getColorUtilsCompanion()
            if (r4 == 0) goto L42
            androidx.compose.foundation.text.selection.SelectionRegistrarImpl r5 = r11._BOUNDARY
            java.util.Map<java.lang.Long, androidx.compose.foundation.text.selection.Selectable> r5 = r5.IsEnabledMessage
            long r6 = r4.getIsEnabledMessage()
            java.lang.Long r4 = java.lang.Long.valueOf(r6)
            java.lang.Object r4 = r5.get(r4)
            androidx.compose.foundation.text.selection.Selectable r4 = (androidx.compose.foundation.text.selection.Selectable) r4
            goto L43
        L42:
            r4 = r2
        L43:
            if (r3 == 0) goto L4a
            androidx.compose.ui.layout.LayoutCoordinates r5 = r3.ColorUtilsCompanion()
            goto L4b
        L4a:
            r5 = r2
        L4b:
            if (r4 == 0) goto L52
            androidx.compose.ui.layout.LayoutCoordinates r6 = r4.ColorUtilsCompanion()
            goto L53
        L52:
            r6 = r2
        L53:
            if (r0 == 0) goto Lba
            if (r1 == 0) goto Lba
            boolean r7 = r1.Messages_gKt()
            if (r7 == 0) goto Lba
            if (r5 != 0) goto L61
            if (r6 == 0) goto Lba
        L61:
            androidx.compose.ui.geometry.Rect r7 = androidx.compose.foundation.text.selection.SelectionManagerKt.ColorUtilsCompanion(r1)
            if (r5 == 0) goto L8b
            r8 = 1
            long r8 = r3.ColorUtils(r0, r8)
            boolean r3 = androidx.compose.ui.geometry.OffsetKt.ColorUtilsCompanion(r8)
            if (r3 != 0) goto L8b
            long r8 = r1.IsEnabledMessage(r5, r8)
            androidx.compose.ui.geometry.Offset r3 = androidx.compose.ui.geometry.Offset.ColorUtilsCompanion(r8)
            long r8 = r3.ColorUtils
            androidx.compose.foundation.text.Handle r5 = r11.WakelockPlusApiCompanion()
            androidx.compose.foundation.text.Handle r10 = androidx.compose.foundation.text.Handle.SelectionStart
            if (r5 == r10) goto L8c
            boolean r5 = androidx.compose.foundation.text.selection.SelectionManagerKt.ColorUtils(r7, r8)
            if (r5 == 0) goto L8b
            goto L8c
        L8b:
            r3 = r2
        L8c:
            r11.FlutterError(r3)
            if (r6 == 0) goto Lb6
            r3 = 0
            long r3 = r4.ColorUtils(r0, r3)
            boolean r0 = androidx.compose.ui.geometry.OffsetKt.ColorUtilsCompanion(r3)
            if (r0 == 0) goto L9d
            goto Lb6
        L9d:
            long r0 = r1.IsEnabledMessage(r6, r3)
            androidx.compose.ui.geometry.Offset r0 = androidx.compose.ui.geometry.Offset.ColorUtilsCompanion(r0)
            long r3 = r0.ColorUtils
            androidx.compose.foundation.text.Handle r1 = r11.WakelockPlusApiCompanion()
            androidx.compose.foundation.text.Handle r5 = androidx.compose.foundation.text.Handle.SelectionEnd
            if (r1 == r5) goto Lb5
            boolean r1 = androidx.compose.foundation.text.selection.SelectionManagerKt.ColorUtils(r7, r3)
            if (r1 == 0) goto Lb6
        Lb5:
            r2 = r0
        Lb6:
            r11.IsEnabledMessageCompanion(r2)
            return
        Lba:
            r11.FlutterError(r2)
            r11.IsEnabledMessageCompanion(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.SelectionManager.FlutterError():void");
    }

    public final LayoutCoordinates WakelockPlusApiCodec() {
        LayoutCoordinates layoutCoordinates = this.IsEnabledMessage;
        if (layoutCoordinates == null) {
            throw new IllegalArgumentException("null coordinates".toString());
        }
        if (layoutCoordinates.Messages_gKt()) {
            return layoutCoordinates;
        }
        throw new IllegalArgumentException("unattached coordinates".toString());
    }

    private boolean WakelockPlusApiCompanionExternalSyntheticLambda1() {
        Selection isEnabledMessage = this.FlutterError.getIsEnabledMessage();
        if (isEnabledMessage == null || Intrinsics.areEqual(isEnabledMessage.getFlutterError(), isEnabledMessage.getColorUtilsCompanion())) {
            return false;
        }
        if (isEnabledMessage.getFlutterError().getIsEnabledMessage() == isEnabledMessage.getColorUtilsCompanion().getIsEnabledMessage()) {
            return true;
        }
        List<Selectable> listColorUtilsCompanion = this._BOUNDARY.ColorUtilsCompanion(WakelockPlusApiCodec());
        int size = listColorUtilsCompanion.size();
        for (int i = 0; i < size; i++) {
            Selection selection = this._BOUNDARY.IsEnabledMessageCompanion().get(Long.valueOf(listColorUtilsCompanion.get(i).IsEnabledMessage()));
            if (selection != null && selection.getFlutterError().getColorUtilsCompanion() != selection.getColorUtilsCompanion().getColorUtilsCompanion()) {
                return true;
            }
        }
        return false;
    }

    private AnnotatedString ArtificialStackFrames() {
        AnnotatedString annotatedStringSubSequence;
        if (this.FlutterError.getIsEnabledMessage() == null || this._BOUNDARY.IsEnabledMessageCompanion().isEmpty()) {
            return null;
        }
        AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, null);
        List<Selectable> listColorUtilsCompanion = this._BOUNDARY.ColorUtilsCompanion(WakelockPlusApiCodec());
        int size = listColorUtilsCompanion.size();
        for (int i = 0; i < size; i++) {
            Selectable selectable = listColorUtilsCompanion.get(i);
            Selection selection = this._BOUNDARY.IsEnabledMessageCompanion().get(Long.valueOf(selectable.IsEnabledMessage()));
            if (selection != null) {
                AnnotatedString annotatedStringIsEnabledMessageCompanion = selectable.IsEnabledMessageCompanion();
                if (selection.getIsEnabledMessageCompanion()) {
                    annotatedStringSubSequence = annotatedStringIsEnabledMessageCompanion.subSequence(selection.getColorUtilsCompanion().getColorUtilsCompanion(), selection.getFlutterError().getColorUtilsCompanion());
                } else {
                    annotatedStringSubSequence = annotatedStringIsEnabledMessageCompanion.subSequence(selection.getFlutterError().getColorUtilsCompanion(), selection.getColorUtilsCompanion().getColorUtilsCompanion());
                }
                builder.ColorUtils(annotatedStringSubSequence);
            }
        }
        return builder.ColorUtilsCompanion();
    }

    public final void IsEnabledMessage() {
        ClipboardManager clipboardManager;
        AnnotatedString annotatedStringArtificialStackFrames = ArtificialStackFrames();
        if (annotatedStringArtificialStackFrames != null) {
            if (annotatedStringArtificialStackFrames.length() <= 0) {
                annotatedStringArtificialStackFrames = null;
            }
            if (annotatedStringArtificialStackFrames == null || (clipboardManager = this.IsEnabledMessageCompanion) == null) {
                return;
            }
            clipboardManager.FlutterError(annotatedStringArtificialStackFrames);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void IsEnabledMessageCompanion() {
        TextToolbar textToolbar;
        if (ToggleMessage() && (textToolbar = this.ICustomTabsCallback) != null) {
            if (this.ICustomTabsCallbackDefault && this.ColorUtilsCompanion.getIsEnabledMessage().booleanValue() && WakelockPlusApiCompanionExternalSyntheticLambda1()) {
                Rect rectWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2();
                if (rectWakelockPlusApiCompanioncodec2 == null) {
                    return;
                }
                textToolbar.IsEnabledMessageCompanion(rectWakelockPlusApiCompanioncodec2, new SelectionManager$updateSelectionToolbar$1(this), null, null, null);
                return;
            }
            if (textToolbar.getColorUtilsCompanion() == TextToolbarStatus.Shown) {
                textToolbar.ColorUtilsCompanion();
            }
        }
    }

    private final Rect WakelockPlusApiCompanioncodec2() {
        LayoutCoordinates layoutCoordinates;
        if (this.FlutterError.getIsEnabledMessage() == null || (layoutCoordinates = this.IsEnabledMessage) == null || !layoutCoordinates.Messages_gKt()) {
            return null;
        }
        List<Selectable> listColorUtilsCompanion = this._BOUNDARY.ColorUtilsCompanion(WakelockPlusApiCodec());
        ArrayList arrayList = new ArrayList(listColorUtilsCompanion.size());
        int size = listColorUtilsCompanion.size();
        for (int i = 0; i < size; i++) {
            Selectable selectable = listColorUtilsCompanion.get(i);
            Selection selection = this._BOUNDARY.IsEnabledMessageCompanion().get(Long.valueOf(selectable.IsEnabledMessage()));
            Pair pair = selection != null ? TuplesKt.to(selectable, selection) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        List listIsEnabledMessageCompanion = SelectionManagerKt.IsEnabledMessageCompanion(arrayList);
        if (listIsEnabledMessageCompanion.isEmpty()) {
            return null;
        }
        Rect rectIsEnabledMessageCompanion = SelectionManagerKt.IsEnabledMessageCompanion(listIsEnabledMessageCompanion, layoutCoordinates);
        if (Intrinsics.areEqual(rectIsEnabledMessageCompanion, SelectionManagerKt.FlutterError)) {
            return null;
        }
        Rect rectIsEnabledMessage = SelectionManagerKt.ColorUtilsCompanion(layoutCoordinates).IsEnabledMessage(rectIsEnabledMessageCompanion);
        if (rectIsEnabledMessage.IsEnabledMessageCompanion - rectIsEnabledMessage.ColorUtils < 0.0f || rectIsEnabledMessage.IsEnabledMessage - rectIsEnabledMessage.FlutterError < 0.0f) {
            return null;
        }
        return Rect.IsEnabledMessageCompanion(rectIsEnabledMessage.ColorUtils(LayoutCoordinatesKt.ColorUtilsCompanion(layoutCoordinates)), 0.0f, 0.0f, 0.0f, rectIsEnabledMessage.getIsEnabledMessage() + (SelectionHandlesKt.ColorUtils() * 4.0f), 7);
    }

    public final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        HapticFeedback hapticFeedback;
        this._BOUNDARY.IsEnabledMessage(MapsKt.emptyMap());
        this.ICustomTabsCallbackDefault = false;
        IsEnabledMessageCompanion();
        if (this.FlutterError.getIsEnabledMessage() != null) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.invoke(null);
            if (!this.ColorUtilsCompanion.getIsEnabledMessage().booleanValue() || (hapticFeedback = this.ArtificialStackFrames) == null) {
                return;
            }
            HapticFeedbackType.Companion companion = HapticFeedbackType.INSTANCE;
            hapticFeedback.FlutterError(HapticFeedbackType.Companion.ColorUtils());
        }
    }

    public final boolean IsEnabledMessage(long p0, long p1, boolean p2, SelectionAdjustment p3) {
        IsEnabledMessageCompanion(p2 ? Handle.SelectionStart : Handle.SelectionEnd);
        ColorUtils(Offset.ColorUtilsCompanion(p0));
        SelectionLayout selectionLayoutIsEnabledMessage = IsEnabledMessage(p0, p1, p2);
        if (!selectionLayoutIsEnabledMessage.IsEnabledMessage(this._CREATION)) {
            return false;
        }
        Selection selectionIsEnabledMessage = p3.IsEnabledMessage(selectionLayoutIsEnabledMessage);
        if (!Intrinsics.areEqual(selectionIsEnabledMessage, this.FlutterError.getIsEnabledMessage())) {
            ColorUtils(selectionLayoutIsEnabledMessage, selectionIsEnabledMessage);
        }
        this._CREATION = selectionLayoutIsEnabledMessage;
        return true;
    }

    private final SelectionLayout IsEnabledMessage(long p0, long p1, boolean p2) {
        LayoutCoordinates layoutCoordinatesWakelockPlusApiCodec = WakelockPlusApiCodec();
        List<Selectable> listColorUtilsCompanion = this._BOUNDARY.ColorUtilsCompanion(layoutCoordinatesWakelockPlusApiCodec);
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = listColorUtilsCompanion.size();
        for (int i = 0; i < size; i++) {
            linkedHashMap.put(Long.valueOf(listColorUtilsCompanion.get(i).IsEnabledMessage()), Integer.valueOf(i));
        }
        SelectionLayoutBuilder selectionLayoutBuilder = new SelectionLayoutBuilder(p0, p1, layoutCoordinatesWakelockPlusApiCodec, p2, OffsetKt.ColorUtilsCompanion(p1) ? null : this.FlutterError.getIsEnabledMessage(), new Comparator() { // from class: androidx.compose.foundation.text.selection.SelectionManager$getSelectionLayout-Wko1d7g$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues((Comparable) linkedHashMap.get(Long.valueOf(((Number) t).longValue())), (Comparable) linkedHashMap.get(Long.valueOf(((Number) t2).longValue())));
            }
        }, null);
        int size2 = listColorUtilsCompanion.size();
        for (int i2 = 0; i2 < size2; i2++) {
            listColorUtilsCompanion.get(i2).IsEnabledMessageCompanion(selectionLayoutBuilder);
        }
        int i3 = selectionLayoutBuilder.FlutterError + 1;
        int size3 = selectionLayoutBuilder.ColorUtils.size();
        if (size3 == 0) {
            throw new IllegalStateException("SelectionLayout must not be empty.");
        }
        if (size3 == 1) {
            SelectableInfo selectableInfo = (SelectableInfo) CollectionsKt.single((List) selectionLayoutBuilder.ColorUtils);
            int i4 = selectionLayoutBuilder.WakelockPlusApiCompanionExternalSyntheticLambda1;
            int i5 = i4 == -1 ? i3 : i4;
            int i6 = selectionLayoutBuilder.IsEnabledMessageCompanion;
            return new SingleSelectionLayout(selectionLayoutBuilder.WakelockPlusApi, i5, i6 != -1 ? i6 : i3, selectionLayoutBuilder.ToggleMessageCompanion, selectableInfo);
        }
        Map<Long, Integer> map = selectionLayoutBuilder.Messages_gKt;
        List<SelectableInfo> list = selectionLayoutBuilder.ColorUtils;
        int i7 = selectionLayoutBuilder.WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i8 = i7 == -1 ? i3 : i7;
        int i9 = selectionLayoutBuilder.IsEnabledMessageCompanion;
        return new MultiSelectionLayout(map, list, i8, i9 != -1 ? i9 : i3, selectionLayoutBuilder.WakelockPlusApi, selectionLayoutBuilder.ToggleMessageCompanion);
    }

    public final void IsEnabledMessage(boolean z) {
        this.WakelockPlusApiCodec.IsEnabledMessage(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void FlutterError(Offset offset) {
        this.CoroutineDebuggingKt.IsEnabledMessage(offset);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void IsEnabledMessageCompanion(Offset offset) {
        this.Messages_gKt.IsEnabledMessage(offset);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void IsEnabledMessageCompanion(Handle handle) {
        this.WakelockPlusApi.IsEnabledMessage(handle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ColorUtils(Offset offset) {
        this.ColorUtils.IsEnabledMessage(offset);
    }

    public static final /* synthetic */ Object ColorUtilsCompanion(PointerInputScope pointerInputScope, Function1 function1, Continuation continuation) {
        Object objIsEnabledMessageCompanion = ForEachGestureKt.IsEnabledMessageCompanion(pointerInputScope, new SelectionManager$detectNonConsumingTap$2(function1, null), continuation);
        return objIsEnabledMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIsEnabledMessageCompanion : Unit.INSTANCE;
    }

    public static final /* synthetic */ void FlutterError(SelectionManager selectionManager) {
        selectionManager.IsEnabledMessage();
        selectionManager.WakelockPlusApiCompanionExternalSyntheticLambda0();
    }

    private final void ColorUtils(SelectionLayout p0, Selection p1) {
        if (this.ColorUtilsCompanion.getIsEnabledMessage().booleanValue()) {
            List<Selectable> list = this._BOUNDARY.FlutterError;
            int size = list.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                if (list.get(i).IsEnabledMessageCompanion().length() > 0) {
                    HapticFeedback hapticFeedback = this.ArtificialStackFrames;
                    if (hapticFeedback != null) {
                        HapticFeedbackType.Companion companion = HapticFeedbackType.INSTANCE;
                        hapticFeedback.FlutterError(HapticFeedbackType.Companion.ColorUtils());
                    }
                } else {
                    i++;
                }
            }
        }
        this._BOUNDARY.IsEnabledMessage(p0.ColorUtilsCompanion(p1));
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.invoke(p1);
    }
}
