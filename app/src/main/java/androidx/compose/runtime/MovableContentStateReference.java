package androidx.compose.runtime;

import androidx.compose.runtime.collection.IdentityArraySet;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u00002\u00020\u0001Be\b\u0000\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012 \u0010\u000f\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\r\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000e0\f0\u000b\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0018\u001a\u00020\t8\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0014\u001a\u00020\u00058\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\"\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00028\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR0\u0010\u001d\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\r\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000e0\f0\u000b8\u0001@\u0001X\u0081\f¢\u0006\u0006\n\u0004\b\u0016\u0010\u001fR\u001a\u0010\u0019\u001a\u00020\u00108\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u001d\u0010 \u001a\u0004\b\u0018\u0010!R\u001c\u0010%\u001a\u0004\u0018\u00010\u00018\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u0014\u0010$R\u001a\u0010&\u001a\u00020\u00078\u0001X\u0081\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)"}, d2 = {"Landroidx/compose/runtime/MovableContentStateReference;", "", "Landroidx/compose/runtime/MovableContent;", "p0", "p1", "Landroidx/compose/runtime/ControlledComposition;", "p2", "Landroidx/compose/runtime/SlotTable;", "p3", "Landroidx/compose/runtime/Anchor;", "p4", "", "Lkotlin/Pair;", "Landroidx/compose/runtime/RecomposeScopeImpl;", "Landroidx/compose/runtime/collection/IdentityArraySet;", "p5", "Landroidx/compose/runtime/PersistentCompositionLocalMap;", "p6", "<init>", "(Landroidx/compose/runtime/MovableContent;Ljava/lang/Object;Landroidx/compose/runtime/ControlledComposition;Landroidx/compose/runtime/SlotTable;Landroidx/compose/runtime/Anchor;Ljava/util/List;Landroidx/compose/runtime/PersistentCompositionLocalMap;)V", "ColorUtilsCompanion", "Landroidx/compose/runtime/Anchor;", "ColorUtils", "()Landroidx/compose/runtime/Anchor;", "IsEnabledMessage", "FlutterError", "Landroidx/compose/runtime/ControlledComposition;", "()Landroidx/compose/runtime/ControlledComposition;", "Landroidx/compose/runtime/MovableContent;", "IsEnabledMessageCompanion", "()Landroidx/compose/runtime/MovableContent;", "Ljava/util/List;", "Landroidx/compose/runtime/PersistentCompositionLocalMap;", "()Landroidx/compose/runtime/PersistentCompositionLocalMap;", "WakelockPlusApiCompanion", "Ljava/lang/Object;", "()Ljava/lang/Object;", "WakelockPlusApi", "ToggleMessage", "Landroidx/compose/runtime/SlotTable;", "Messages_gKt", "()Landroidx/compose/runtime/SlotTable;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MovableContentStateReference {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public List<Pair<RecomposeScopeImpl, IdentityArraySet<Object>>> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Anchor IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ControlledComposition ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final MovableContent<Object> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final PersistentCompositionLocalMap FlutterError;
    private final SlotTable ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Object WakelockPlusApi;

    public MovableContentStateReference(MovableContent<Object> movableContent, Object obj, ControlledComposition controlledComposition, SlotTable slotTable, Anchor anchor, List<Pair<RecomposeScopeImpl, IdentityArraySet<Object>>> list, PersistentCompositionLocalMap persistentCompositionLocalMap) {
        this.ColorUtils = movableContent;
        this.WakelockPlusApi = obj;
        this.ColorUtilsCompanion = controlledComposition;
        this.ToggleMessage = slotTable;
        this.IsEnabledMessage = anchor;
        this.IsEnabledMessageCompanion = list;
        this.FlutterError = persistentCompositionLocalMap;
    }

    /* JADX INFO: renamed from: Messages_gKt, reason: from getter */
    public final SlotTable getToggleMessage() {
        return this.ToggleMessage;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final Object getWakelockPlusApi() {
        return this.WakelockPlusApi;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final PersistentCompositionLocalMap getFlutterError() {
        return this.FlutterError;
    }

    public final MovableContent<Object> IsEnabledMessageCompanion() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final ControlledComposition getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final Anchor getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }
}
