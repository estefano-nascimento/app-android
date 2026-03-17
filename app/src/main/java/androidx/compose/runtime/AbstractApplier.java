package androidx.compose.runtime;

import androidx.compose.runtime.Applier;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0000\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H$¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\bR\u001c\u0010\u000e\u001a\u00028\u00008\u0017@UX\u0097\f¢\u0006\f\n\u0004\b\u0007\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\f\u001a\u00028\u00008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00108\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0011"}, d2 = {"Landroidx/compose/runtime/AbstractApplier;", "T", "Landroidx/compose/runtime/Applier;", "p0", "<init>", "(Ljava/lang/Object;)V", "", "ColorUtils", "()V", "FlutterError", "WakelockPlusApi", "Ljava/lang/Object;", "IsEnabledMessageCompanion", "()Ljava/lang/Object;", "ColorUtilsCompanion", "IsEnabledMessage", "", "Ljava/util/List;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class AbstractApplier<T> implements Applier<T> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private T ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final T IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final List<T> IsEnabledMessage = new ArrayList();

    protected abstract void FlutterError();

    public AbstractApplier(T t) {
        this.IsEnabledMessageCompanion = t;
        this.ColorUtilsCompanion = t;
    }

    @Override // androidx.compose.runtime.Applier
    public final void WakelockPlusApi() {
        if (!(!this.IsEnabledMessage.isEmpty())) {
            throw new IllegalStateException("empty stack".toString());
        }
        this.ColorUtilsCompanion = this.IsEnabledMessage.remove(r0.size() - 1);
    }

    @Override // androidx.compose.runtime.Applier
    public final void ColorUtils() {
        this.IsEnabledMessage.clear();
        this.ColorUtilsCompanion = this.IsEnabledMessageCompanion;
        FlutterError();
    }

    @Override // androidx.compose.runtime.Applier
    public final void ColorUtils(T p0) {
        this.IsEnabledMessage.add(this.ColorUtilsCompanion);
        this.ColorUtilsCompanion = p0;
    }

    @Override // androidx.compose.runtime.Applier
    public /* synthetic */ void WakelockPlusApiCompanion() {
        Applier.CC.IsEnabledMessageCompanion();
    }

    @Override // androidx.compose.runtime.Applier
    public final /* synthetic */ void ColorUtilsCompanion() {
        Applier.CC.IsEnabledMessage();
    }

    public final T IsEnabledMessage() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // androidx.compose.runtime.Applier
    public final T IsEnabledMessageCompanion() {
        return this.ColorUtilsCompanion;
    }
}
