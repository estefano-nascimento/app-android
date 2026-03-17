package androidx.compose.runtime;

import androidx.compose.runtime.tooling.CompositionData;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0011\u0010\t\u001a\r\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH ¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\fH ¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0010¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0010H\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\fH ¢\u0006\u0004\b\u0013\u0010\u000eJ\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H ¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0016H ¢\u0006\u0004\b\u0013\u0010\u0017J\u0019\u0010\n\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0005\u001a\u00020\fH\u0010¢\u0006\u0004\b\n\u0010\u0018J\u001d\u0010\u0013\u001a\u00020\u00072\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0010¢\u0006\u0004\b\u0013\u0010\u001bJ\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u001cH\u0010¢\u0006\u0004\b\r\u0010\u001dJ\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H ¢\u0006\u0004\b\r\u0010\u0015J\u000f\u0010\u001e\u001a\u00020\u0007H\u0010¢\u0006\u0004\b\u001e\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u001cH\u0010¢\u0006\u0004\b\u0014\u0010\u001dJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H ¢\u0006\u0004\b\n\u0010\u0015R\u0014\u0010\r\u001a\u00020\u001f8!X \u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010 R\u0014\u0010\u0014\u001a\u00020\u001f8!X \u0004¢\u0006\u0006\u001a\u0004\b\r\u0010 R\u0014\u0010\n\u001a\u00020!8!X \u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0014\u0010\u0013\u001a\u00020$8'X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0016\u0010\u000f\u001a\u0004\u0018\u00010'8QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0014\u0010\u0011\u001a\u00020$8!X \u0004¢\u0006\u0006\u001a\u0004\b*\u0010&"}, d2 = {"Landroidx/compose/runtime/CompositionContext;", "", "<init>", "()V", "Landroidx/compose/runtime/ControlledComposition;", "p0", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "p1", "IsEnabledMessageCompanion", "(Landroidx/compose/runtime/ControlledComposition;Lkotlin/jvm/functions/Function2;)V", "Landroidx/compose/runtime/MovableContentStateReference;", "IsEnabledMessage", "(Landroidx/compose/runtime/MovableContentStateReference;)V", "ColorUtilsCompanion", "Landroidx/compose/runtime/PersistentCompositionLocalMap;", "WakelockPlusApi", "()Landroidx/compose/runtime/PersistentCompositionLocalMap;", "FlutterError", "ColorUtils", "(Landroidx/compose/runtime/ControlledComposition;)V", "Landroidx/compose/runtime/MovableContentState;", "(Landroidx/compose/runtime/MovableContentStateReference;Landroidx/compose/runtime/MovableContentState;)V", "(Landroidx/compose/runtime/MovableContentStateReference;)Landroidx/compose/runtime/MovableContentState;", "", "Landroidx/compose/runtime/tooling/CompositionData;", "(Ljava/util/Set;)V", "Landroidx/compose/runtime/Composer;", "(Landroidx/compose/runtime/Composer;)V", "ArtificialStackFrames", "", "()Z", "", "ToggleMessageCompanion", "()I", "Lkotlin/coroutines/CoroutineContext;", "Messages_gKt", "()Lkotlin/coroutines/CoroutineContext;", "Landroidx/compose/runtime/CompositionObserverHolder;", "ToggleMessage", "()Landroidx/compose/runtime/CompositionObserverHolder;", "WakelockPlusApiCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class CompositionContext {
    public void ArtificialStackFrames() {
    }

    public void ColorUtils(Composer p0) {
    }

    public abstract void ColorUtils(ControlledComposition p0);

    public void ColorUtilsCompanion() {
    }

    public abstract void FlutterError(MovableContentStateReference p0);

    public abstract void FlutterError(MovableContentStateReference p0, MovableContentState p1);

    public void FlutterError(Set<CompositionData> p0) {
    }

    public abstract boolean FlutterError();

    public void IsEnabledMessage(Composer p0) {
    }

    public abstract void IsEnabledMessage(ControlledComposition p0);

    public abstract void IsEnabledMessage(MovableContentStateReference p0);

    public abstract boolean IsEnabledMessage();

    public MovableContentState IsEnabledMessageCompanion(MovableContentStateReference p0) {
        return null;
    }

    public abstract void IsEnabledMessageCompanion(ControlledComposition p0);

    public abstract void IsEnabledMessageCompanion(ControlledComposition p0, Function2<? super Composer, ? super Integer, Unit> p1);

    /* JADX INFO: renamed from: Messages_gKt */
    public abstract CoroutineContext getICustomTabsServiceDefault();

    public CompositionObserverHolder ToggleMessage() {
        return null;
    }

    public abstract int ToggleMessageCompanion();

    public abstract CoroutineContext WakelockPlusApiCompanion();

    public PersistentCompositionLocalMap WakelockPlusApi() {
        return CompositionContextKt.ColorUtilsCompanion;
    }
}
