package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.snapshots.SnapshotContextElement;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.ThreadContextElement;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002R\u0018\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotContextElementImpl;", "Landroidx/compose/runtime/snapshots/SnapshotContextElement;", "Lkotlinx/coroutines/ThreadContextElement;", "Landroidx/compose/runtime/snapshots/Snapshot;", "Lkotlin/coroutines/CoroutineContext$Key;", "getKey", "()Lkotlin/coroutines/CoroutineContext$Key;", "IsEnabledMessage", "Landroidx/compose/runtime/snapshots/Snapshot;", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class SnapshotContextElementImpl implements SnapshotContextElement, ThreadContextElement<Snapshot> {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Snapshot ColorUtilsCompanion;

    @Override // kotlinx.coroutines.ThreadContextElement
    public final /* synthetic */ void ColorUtils(Snapshot snapshot) {
        Snapshot snapshot2 = snapshot;
        Snapshot snapshot3 = this.ColorUtilsCompanion;
        if (SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError() != snapshot3) {
            StringBuilder sb = new StringBuilder("Cannot leave snapshot; ");
            sb.append(snapshot3);
            sb.append(" is not the current snapshot");
            throw new IllegalStateException(sb.toString().toString());
        }
        Snapshot.ColorUtilsCompanion(snapshot2);
    }

    @Override // kotlinx.coroutines.ThreadContextElement
    public final /* synthetic */ Snapshot ColorUtilsCompanion(CoroutineContext coroutineContext) {
        return this.ColorUtilsCompanion._CREATION();
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final <R> R fold(R r, Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
        return (R) SnapshotContextElement.DefaultImpls.ColorUtilsCompanion(this, r, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final <E extends CoroutineContext.Element> E get(CoroutineContext.Key<E> key) {
        return (E) SnapshotContextElement.DefaultImpls.IsEnabledMessage(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final CoroutineContext minusKey(CoroutineContext.Key<?> key) {
        return SnapshotContextElement.DefaultImpls.ColorUtils(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext plus(CoroutineContext coroutineContext) {
        return SnapshotContextElement.DefaultImpls.ColorUtils(this, coroutineContext);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public final CoroutineContext.Key<?> getKey() {
        return SnapshotContextElement.INSTANCE;
    }
}
