package androidx.compose.animation.core;

import androidx.compose.animation.core.AnimationVector;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\bf\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0004J\u0017\u0010\u0007\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00028\u00012\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\t\u001a\u00020\u00058gX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u000e\u001a\u00020\u000b8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0010R\u0014\u0010\u0011\u001a\u00028\u00008'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00138'X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0014ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0003"}, d2 = {"Landroidx/compose/animation/core/Animation;", "T", "Landroidx/compose/animation/core/AnimationVector;", "V", "", "", "p0", "ColorUtilsCompanion", "(J)Ljava/lang/Object;", "IsEnabledMessageCompanion", "(J)Landroidx/compose/animation/core/AnimationVector;", "", "ColorUtils", "(J)Z", "IsEnabledMessage", "()J", "()Z", "FlutterError", "()Ljava/lang/Object;", "Landroidx/compose/animation/core/TwoWayConverter;", "()Landroidx/compose/animation/core/TwoWayConverter;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface Animation<T, V extends AnimationVector> {

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    boolean ColorUtils();

    boolean ColorUtils(long p0);

    T ColorUtilsCompanion(long p0);

    T FlutterError();

    long IsEnabledMessage();

    V IsEnabledMessageCompanion(long p0);

    TwoWayConverter<T, V> IsEnabledMessageCompanion();

    /* JADX INFO: renamed from: androidx.compose.animation.core.Animation$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static boolean ColorUtils(Animation animation, long j) {
            return j >= animation.IsEnabledMessage();
        }
    }
}
