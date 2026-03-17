package androidx.compose.runtime;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000b\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00028\u0000H&¢\u0006\u0004\b\u0004\u0010\u0007J\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\b2\u0006\u0010\t\u001a\u00028\u0000H&¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\f\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0003H&¢\u0006\u0004\b\u000e\u0010\u0005J\u000f\u0010\u000f\u001a\u00020\u0003H&¢\u0006\u0004\b\u000f\u0010\u0005J\u001f\u0010\f\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0003H&¢\u0006\u0004\b\u0011\u0010\u0005R\u0014\u0010\u0004\u001a\u00028\u00008'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/Applier;", CoreConstants.Wrapper.Type.NONE, "", "", "ColorUtils", "()V", "p0", "(Ljava/lang/Object;)V", "", "p1", "(ILjava/lang/Object;)V", "p2", "IsEnabledMessage", "(III)V", "ColorUtilsCompanion", "WakelockPlusApiCompanion", "(II)V", "WakelockPlusApi", "IsEnabledMessageCompanion", "()Ljava/lang/Object;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface Applier<N> {

    /* JADX INFO: renamed from: androidx.compose.runtime.Applier$-CC, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    public final /* synthetic */ class CC {
        public static void IsEnabledMessage() {
        }

        public static void IsEnabledMessageCompanion() {
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    void ColorUtils();

    void ColorUtils(int p0, N p1);

    void ColorUtils(N p0);

    void ColorUtilsCompanion();

    void IsEnabledMessage(int p0, int p1);

    void IsEnabledMessage(int p0, int p1, int p2);

    N IsEnabledMessageCompanion();

    void WakelockPlusApi();

    void WakelockPlusApiCompanion();
}
