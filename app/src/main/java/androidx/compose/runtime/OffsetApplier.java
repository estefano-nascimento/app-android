package androidx.compose.runtime;

import androidx.compose.runtime.Applier;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\t\u0010\u000bJ\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\t\u0010\fJ'\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\nR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00028\u00008WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\t\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0017R\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017"}, d2 = {"Landroidx/compose/runtime/OffsetApplier;", CoreConstants.Wrapper.Type.NONE, "Landroidx/compose/runtime/Applier;", "p0", "", "p1", "<init>", "(Landroidx/compose/runtime/Applier;I)V", "", "ColorUtils", "()V", "(Ljava/lang/Object;)V", "(ILjava/lang/Object;)V", "p2", "IsEnabledMessage", "(III)V", "(II)V", "WakelockPlusApi", "ColorUtilsCompanion", "Landroidx/compose/runtime/Applier;", "IsEnabledMessageCompanion", "()Ljava/lang/Object;", "FlutterError", "I"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class OffsetApplier<N> implements Applier<N> {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Applier<N> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private int ColorUtils;

    public OffsetApplier(Applier<N> applier, int i) {
        this.IsEnabledMessageCompanion = applier;
        this.IsEnabledMessage = i;
    }

    @Override // androidx.compose.runtime.Applier
    public final N IsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
    }

    @Override // androidx.compose.runtime.Applier
    public final void ColorUtils(N p0) {
        this.ColorUtils++;
        this.IsEnabledMessageCompanion.ColorUtils(p0);
    }

    @Override // androidx.compose.runtime.Applier
    public final void WakelockPlusApi() {
        int i = this.ColorUtils;
        if (i > 0) {
            this.ColorUtils = i - 1;
            this.IsEnabledMessageCompanion.WakelockPlusApi();
        } else {
            ComposerKt.IsEnabledMessage("OffsetApplier up called with no corresponding down".toString());
            throw new KotlinNothingValueException();
        }
    }

    @Override // androidx.compose.runtime.Applier
    public final void ColorUtils(int p0, N p1) {
        this.IsEnabledMessageCompanion.ColorUtils(p0 + (this.ColorUtils == 0 ? this.IsEnabledMessage : 0), p1);
    }

    @Override // androidx.compose.runtime.Applier
    public final void IsEnabledMessage(int p0, int p1) {
        this.IsEnabledMessageCompanion.IsEnabledMessage(p0 + (this.ColorUtils == 0 ? this.IsEnabledMessage : 0), p1);
    }

    @Override // androidx.compose.runtime.Applier
    public final void IsEnabledMessage(int p0, int p1, int p2) {
        int i = this.ColorUtils == 0 ? this.IsEnabledMessage : 0;
        this.IsEnabledMessageCompanion.IsEnabledMessage(p0 + i, p1 + i, p2);
    }

    @Override // androidx.compose.runtime.Applier
    public final void ColorUtils() {
        ComposerKt.IsEnabledMessage("Clear is not valid on OffsetApplier".toString());
        throw new KotlinNothingValueException();
    }

    @Override // androidx.compose.runtime.Applier
    public final /* synthetic */ void WakelockPlusApiCompanion() {
        Applier.CC.IsEnabledMessageCompanion();
    }

    @Override // androidx.compose.runtime.Applier
    public final /* synthetic */ void ColorUtilsCompanion() {
        Applier.CC.IsEnabledMessage();
    }
}
