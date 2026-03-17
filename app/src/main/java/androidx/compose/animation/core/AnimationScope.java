package androidx.compose.animation.core;

import androidx.compose.animation.core.AnimationVector;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0018\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0004B[\b\u0000\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u0006\u0010\b\u001a\u00028\u0001\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00028\u0000\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\t8G@AX\u0086\f¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R+\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\r8G@AX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0016\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001a\u001a\u00020\t8G@AX\u0087\f¢\u0006\u0006\n\u0004\b\u001d\u0010\u0015R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001eR\u001a\u0010\u001d\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u0015\u001a\u0004\b\u0014\u0010 R\u0014\u0010!\u001a\u00028\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R \u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010#R+\u0010\u0017\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u00008G@AX\u0087\u008e\u0002¢\u0006\u0012\n\u0004\b$\u0010\u0018\u001a\u0004\b\u001d\u0010%\"\u0004\b\u001a\u0010&R\u0016\u0010(\u001a\u00028\u00018\u0007@AX\u0087\f¢\u0006\u0006\n\u0004\b\u001c\u0010'"}, d2 = {"Landroidx/compose/animation/core/AnimationScope;", "T", "Landroidx/compose/animation/core/AnimationVector;", "V", "", "p0", "Landroidx/compose/animation/core/TwoWayConverter;", "p1", "p2", "", "p3", "p4", "p5", "", "p6", "Lkotlin/Function0;", "", "p7", "<init>", "(Ljava/lang/Object;Landroidx/compose/animation/core/TwoWayConverter;Landroidx/compose/animation/core/AnimationVector;JLjava/lang/Object;JLkotlin/jvm/functions/Function0;)V", "ColorUtils", "J", "ColorUtilsCompanion", "Messages_gKt", "Landroidx/compose/runtime/MutableState;", "()Z", "IsEnabledMessage", "(Z)V", "IsEnabledMessageCompanion", "FlutterError", "Lkotlin/jvm/functions/Function0;", "ToggleMessageCompanion", "()J", "WakelockPlusApiCompanion", "Ljava/lang/Object;", "Landroidx/compose/animation/core/TwoWayConverter;", "WakelockPlusApi", "()Ljava/lang/Object;", "(Ljava/lang/Object;)V", "Landroidx/compose/animation/core/AnimationVector;", "ToggleMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AnimationScope<T, V extends AnimationVector> {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final TwoWayConverter<T, V> ToggleMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    long IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final Function0<Unit> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public V ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final long FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final MutableState Messages_gKt;
    private final T WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    long ColorUtilsCompanion = Long.MIN_VALUE;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final MutableState IsEnabledMessageCompanion = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Boolean.TRUE, null, 2, null);

    public AnimationScope(T t, TwoWayConverter<T, V> twoWayConverter, V v, long j, T t2, long j2, Function0<Unit> function0) {
        this.ToggleMessageCompanion = twoWayConverter;
        this.WakelockPlusApiCompanion = t2;
        this.FlutterError = j2;
        this.ColorUtils = function0;
        this.Messages_gKt = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(t, null, 2, null);
        this.ToggleMessage = (V) AnimationVectorsKt.IsEnabledMessageCompanion(v);
        this.IsEnabledMessage = j;
    }

    public final T FlutterError() {
        return this.Messages_gKt.IsEnabledMessage();
    }

    public final boolean ColorUtilsCompanion() {
        return ((Boolean) this.IsEnabledMessageCompanion.IsEnabledMessage()).booleanValue();
    }

    public final void IsEnabledMessage(T t) {
        this.Messages_gKt.IsEnabledMessage(t);
    }

    public final void IsEnabledMessage(boolean z) {
        this.IsEnabledMessageCompanion.IsEnabledMessage(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final long getFlutterError() {
        return this.FlutterError;
    }
}
