package androidx.compose.foundation.lazy.layout;

import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.http.ContentDisposition;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bw\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0001\u0010J6\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00042\u0018\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r\u0012\u0004\u0012\u00020\b0\fH&J\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u000f\u001a\u00020\u0004H¦\u0002R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0001\u0011ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0012À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/layout/IntervalList;", "T", "", ContentDisposition.Parameters.Size, "", "getSize", "()I", "forEach", "", "fromIndex", "toIndex", "block", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/layout/IntervalList$Interval;", "get", FirebaseAnalytics.Param.INDEX, "Interval", "Landroidx/compose/foundation/lazy/layout/MutableIntervalList;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface IntervalList<T> {
    void ColorUtils(int i, int i2, Function1<? super Interval<? extends T>, Unit> function1);

    int IsEnabledMessage();

    Interval<T> IsEnabledMessageCompanion(int i);

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\r\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\u00020\u0002B!\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00028\u0001¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\r\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u000e\u001a\u00020\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\r\u0010\fR\u001a\u0010\u000b\u001a\u00028\u00018\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010"}, d2 = {"Landroidx/compose/foundation/lazy/layout/IntervalList$Interval;", "T", "", "", "p0", "p1", "p2", "<init>", "(IILjava/lang/Object;)V", "FlutterError", "I", "ColorUtilsCompanion", "()I", "IsEnabledMessageCompanion", "ColorUtils", "Ljava/lang/Object;", "()Ljava/lang/Object;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Interval<T> {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final T ColorUtilsCompanion;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final int ColorUtils;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final int IsEnabledMessageCompanion;

        public Interval(int i, int i2, T t) {
            this.ColorUtils = i;
            this.IsEnabledMessageCompanion = i2;
            this.ColorUtilsCompanion = t;
            if (i < 0) {
                StringBuilder sb = new StringBuilder("startIndex should be >= 0, but was ");
                sb.append(i);
                throw new IllegalArgumentException(sb.toString().toString());
            }
            if (i2 > 0) {
                return;
            }
            StringBuilder sb2 = new StringBuilder("size should be >0, but was ");
            sb2.append(i2);
            throw new IllegalArgumentException(sb2.toString().toString());
        }

        public final T ColorUtils() {
            return this.ColorUtilsCompanion;
        }

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
        public final int getColorUtils() {
            return this.ColorUtils;
        }

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
        public final int getIsEnabledMessageCompanion() {
            return this.IsEnabledMessageCompanion;
        }
    }
}
