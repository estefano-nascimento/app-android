package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap;

import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.EndOfChain;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0007B#\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\tR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u001a\u0010\u000f\u001a\u00028\u00008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u0010\u0010\r"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedMap/LinkedValue;", "V", "", "p0", "<init>", "(Ljava/lang/Object;)V", "p1", "(Ljava/lang/Object;Ljava/lang/Object;)V", "p2", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", "IsEnabledMessageCompanion", "Ljava/lang/Object;", "ColorUtilsCompanion", "()Ljava/lang/Object;", "ColorUtils", "FlutterError", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LinkedValue<V> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final V FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final Object IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final Object ColorUtils;

    public LinkedValue(V v, Object obj, Object obj2) {
        this.FlutterError = v;
        this.IsEnabledMessage = obj;
        this.ColorUtils = obj2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LinkedValue(V v) {
        EndOfChain endOfChain = EndOfChain.INSTANCE;
        this(v, endOfChain, endOfChain);
    }

    public LinkedValue(V v, Object obj) {
        this(v, obj, EndOfChain.INSTANCE);
    }

    public final V IsEnabledMessage() {
        return this.FlutterError;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final Object getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final Object getColorUtils() {
        return this.ColorUtils;
    }
}
