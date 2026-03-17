package androidx.compose.runtime;

import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\bv\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004J\"\u0010\n\u001a\u00020\u00022\u0011\u0010\t\u001a\r\u0012\u0004\u0012\u00020\u00020\u0007¢\u0006\u0002\b\bH&¢\u0006\u0004\b\n\u0010\u000bJ5\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\f2\b\u0010\t\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H&¢\u0006\u0004\b\n\u0010\u0010J\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0011H&¢\u0006\u0004\b\u0005\u0010\u0012J+\u0010\u0003\u001a\u00020\u00022\u001a\u0010\t\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00140\u0013H&¢\u0006\u0004\b\u0003\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0002H&¢\u0006\u0004\b\u0017\u0010\u0004J\u001d\u0010\u0003\u001a\u00020\u001a2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H&¢\u0006\u0004\b\u0003\u0010\u001bJ\u001d\u0010\u0005\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H&¢\u0006\u0004\b\u0005\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u001aH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\u001f\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H&¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0019H&¢\u0006\u0004\b!\u0010\"J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0019H&¢\u0006\u0004\b\n\u0010\"R\u0014\u0010\u0003\u001a\u00020\u001a8'X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u001e\u0082\u0001\u0001$ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/runtime/ControlledComposition;", "Landroidx/compose/runtime/Composition;", "", "ColorUtils", "()V", "IsEnabledMessage", "WakelockPlusApi", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "p0", "IsEnabledMessageCompanion", "(Lkotlin/jvm/functions/Function2;)V", CoreConstants.Wrapper.Type.REACT_NATIVE, "", "p1", "p2", "(Landroidx/compose/runtime/ControlledComposition;ILkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Landroidx/compose/runtime/MovableContentState;", "(Landroidx/compose/runtime/MovableContentState;)V", "", "Lkotlin/Pair;", "Landroidx/compose/runtime/MovableContentStateReference;", "(Ljava/util/List;)V", "WakelockPlusApiCompanion", "", "", "", "(Ljava/util/Set;)Z", "(Lkotlin/jvm/functions/Function0;)V", "WakelockPlusApiCodec", "()Z", "ColorUtilsCompanion", "(Ljava/util/Set;)V", "FlutterError", "(Ljava/lang/Object;)V", "ToggleMessage", "Landroidx/compose/runtime/CompositionImpl;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface ControlledComposition extends Composition {
    void ColorUtils();

    void ColorUtils(List<Pair<MovableContentStateReference, MovableContentStateReference>> p0);

    boolean ColorUtils(Set<? extends Object> p0);

    void ColorUtilsCompanion(Set<? extends Object> p0);

    void FlutterError(Object p0);

    void IsEnabledMessage();

    void IsEnabledMessage(MovableContentState p0);

    void IsEnabledMessage(Function0<Unit> p0);

    <R> R IsEnabledMessageCompanion(ControlledComposition p0, int p1, Function0<? extends R> p2);

    void IsEnabledMessageCompanion(Object p0);

    void IsEnabledMessageCompanion(Function2<? super Composer, ? super Integer, Unit> p0);

    boolean ToggleMessage();

    void WakelockPlusApi();

    boolean WakelockPlusApiCodec();

    void WakelockPlusApiCompanion();
}
