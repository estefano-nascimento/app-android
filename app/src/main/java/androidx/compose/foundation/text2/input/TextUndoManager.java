package androidx.compose.foundation.text2.input;

import androidx.compose.foundation.text2.input.internal.undo.TextUndoOperation;
import androidx.compose.foundation.text2.input.internal.undo.UndoManager;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.snapshots.Snapshot;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B#\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\u000bR/\u0010\u0010\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00028C@CX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\f\u0010\u000bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011"}, d2 = {"Landroidx/compose/foundation/text2/input/TextUndoManager;", "", "Landroidx/compose/foundation/text2/input/internal/undo/TextUndoOperation;", "p0", "Landroidx/compose/foundation/text2/input/internal/undo/UndoManager;", "p1", "<init>", "(Landroidx/compose/foundation/text2/input/internal/undo/TextUndoOperation;Landroidx/compose/foundation/text2/input/internal/undo/UndoManager;)V", "", "FlutterError", "()V", "(Landroidx/compose/foundation/text2/input/internal/undo/TextUndoOperation;)V", "ColorUtils", "Landroidx/compose/runtime/MutableState;", "ColorUtilsCompanion", "()Landroidx/compose/foundation/text2/input/internal/undo/TextUndoOperation;", "IsEnabledMessageCompanion", "Landroidx/compose/foundation/text2/input/internal/undo/UndoManager;", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextUndoManager {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final MutableState IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public final UndoManager<TextUndoOperation> ColorUtilsCompanion;
    public static final int ColorUtilsCompanion = 8;

    public TextUndoManager(TextUndoOperation textUndoOperation, UndoManager<TextUndoOperation> undoManager) {
        this.ColorUtilsCompanion = undoManager;
        this.IsEnabledMessageCompanion = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(textUndoOperation, null, 2, null);
    }

    public /* synthetic */ TextUndoManager(TextUndoOperation textUndoOperation, UndoManager undoManager, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : textUndoOperation, (i & 2) != 0 ? new UndoManager(null, null, 100, 3, null) : undoManager);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final TextUndoOperation ColorUtilsCompanion() {
        return (TextUndoOperation) this.IsEnabledMessageCompanion.getIsEnabledMessage();
    }

    public final void FlutterError(TextUndoOperation p0) {
        Snapshot.Companion companion = Snapshot.INSTANCE;
        Snapshot snapshotFlutterError = Snapshot.Companion.FlutterError();
        try {
            Snapshot snapshot_CREATION = snapshotFlutterError._CREATION();
            try {
                TextUndoOperation textUndoOperationColorUtilsCompanion = ColorUtilsCompanion();
                if (textUndoOperationColorUtilsCompanion == null) {
                    ColorUtils(p0);
                    return;
                }
                TextUndoOperation textUndoOperationIsEnabledMessageCompanion = TextUndoManagerKt.IsEnabledMessageCompanion(textUndoOperationColorUtilsCompanion, p0);
                if (textUndoOperationIsEnabledMessageCompanion != null) {
                    ColorUtils(textUndoOperationIsEnabledMessageCompanion);
                } else {
                    FlutterError();
                    ColorUtils(p0);
                }
            } finally {
                Snapshot.ColorUtilsCompanion(snapshot_CREATION);
            }
        } finally {
            snapshotFlutterError.ColorUtilsCompanion();
        }
    }

    public final void FlutterError() {
        Snapshot.Companion companion = Snapshot.INSTANCE;
        Snapshot snapshotFlutterError = Snapshot.Companion.FlutterError();
        try {
            Snapshot snapshot_CREATION = snapshotFlutterError._CREATION();
            try {
                TextUndoOperation textUndoOperationColorUtilsCompanion = ColorUtilsCompanion();
                if (textUndoOperationColorUtilsCompanion != null) {
                    UndoManager<TextUndoOperation> undoManager = this.ColorUtilsCompanion;
                    undoManager.ColorUtilsCompanion.clear();
                    while (undoManager.ColorUtils.size() + undoManager.ColorUtilsCompanion.size() > undoManager.IsEnabledMessageCompanion - 1) {
                        CollectionsKt.removeFirst(undoManager.ColorUtils);
                    }
                    undoManager.ColorUtils.add(textUndoOperationColorUtilsCompanion);
                }
                ColorUtils((TextUndoOperation) null);
            } finally {
                Snapshot.ColorUtilsCompanion(snapshot_CREATION);
            }
        } finally {
            snapshotFlutterError.ColorUtilsCompanion();
        }
    }

    final void ColorUtils(TextUndoOperation textUndoOperation) {
        this.IsEnabledMessageCompanion.IsEnabledMessage(textUndoOperation);
    }

    public TextUndoManager() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
