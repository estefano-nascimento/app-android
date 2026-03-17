package androidx.compose.animation.core;

import androidx.collection.IntObjectMapKt;
import androidx.collection.MutableIntObjectMap;
import androidx.compose.animation.core.KeyframeBaseEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u000e\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0004B\t\b\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00028\u00012\u0006\u0010\u0007\u001a\u00028\u0000H ¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\u000b\u001a\u00028\u0001*\u00028\u00012\u0006\u0010\u0007\u001a\u00020\nH\u0086\u0004¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u000f\u001a\u00020\r8G@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\b\u0010\u000eR\u0016\u0010\u0011\u001a\u00020\r8G@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u00128\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0013\u001a\u0004\b\u000f\u0010\u0014\u0082\u0001\u0002\u0015\u0016"}, d2 = {"Landroidx/compose/animation/core/KeyframesSpecBaseConfig;", "T", "Landroidx/compose/animation/core/KeyframeBaseEntity;", "E", "", "<init>", "()V", "p0", "FlutterError", "(Ljava/lang/Object;)Landroidx/compose/animation/core/KeyframeBaseEntity;", "Landroidx/compose/animation/core/Easing;", "IsEnabledMessage", "(Landroidx/compose/animation/core/KeyframeBaseEntity;Landroidx/compose/animation/core/Easing;)Landroidx/compose/animation/core/KeyframeBaseEntity;", "", "I", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "ColorUtils", "Landroidx/collection/MutableIntObjectMap;", "Landroidx/collection/MutableIntObjectMap;", "()Landroidx/collection/MutableIntObjectMap;", "Landroidx/compose/animation/core/KeyframesSpec$KeyframesSpecConfig;", "Landroidx/compose/animation/core/KeyframesWithSplineSpec$KeyframesWithSplineSpecConfig;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class KeyframesSpecBaseConfig<T, E extends KeyframeBaseEntity<T>> {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public int ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final MutableIntObjectMap<E> ColorUtilsCompanion;

    public abstract E FlutterError(T p0);

    private KeyframesSpecBaseConfig() {
        this.ColorUtils = 300;
        this.ColorUtilsCompanion = IntObjectMapKt.IsEnabledMessage();
    }

    public static E IsEnabledMessage(E e, Easing easing) {
        e.IsEnabledMessage = easing;
        return e;
    }

    public final MutableIntObjectMap<E> IsEnabledMessageCompanion() {
        return this.ColorUtilsCompanion;
    }

    public /* synthetic */ KeyframesSpecBaseConfig(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
