package androidx.compose.animation.core;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\n\u001a\u00020\u00048\u0001@\u0001X\u0081\f¢\u0006\u0006\n\u0004\b\b\u0010\tR\u001a\u0010\u000e\u001a\u00028\u00008\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\u0082\u0001\u0001\u000f"}, d2 = {"Landroidx/compose/animation/core/KeyframeBaseEntity;", "T", "", "p0", "Landroidx/compose/animation/core/Easing;", "p1", "<init>", "(Ljava/lang/Object;Landroidx/compose/animation/core/Easing;)V", "IsEnabledMessageCompanion", "Landroidx/compose/animation/core/Easing;", "IsEnabledMessage", "Ljava/lang/Object;", "FlutterError", "()Ljava/lang/Object;", "ColorUtilsCompanion", "Landroidx/compose/animation/core/KeyframesSpec$KeyframeEntity;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class KeyframeBaseEntity<T> {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final T ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    Easing IsEnabledMessage;

    private KeyframeBaseEntity(T t, Easing easing) {
        this.ColorUtilsCompanion = t;
        this.IsEnabledMessage = easing;
    }

    public final T FlutterError() {
        return this.ColorUtilsCompanion;
    }

    public /* synthetic */ KeyframeBaseEntity(Object obj, Easing easing, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, easing);
    }
}
