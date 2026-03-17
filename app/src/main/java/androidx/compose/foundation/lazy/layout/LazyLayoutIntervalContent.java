package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.lazy.layout.IntervalList;
import androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent.Interval;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0001\u0002B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\tR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\f"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutIntervalContent;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutIntervalContent$Interval;", "Interval", "", "<init>", "()V", "", "p0", "ColorUtilsCompanion", "(I)Ljava/lang/Object;", "ColorUtils", "Landroidx/compose/foundation/lazy/layout/IntervalList;", "()Landroidx/compose/foundation/lazy/layout/IntervalList;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class LazyLayoutIntervalContent<Interval extends Interval> {
    public abstract IntervalList<Interval> ColorUtilsCompanion();

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R'\u0010\u0007\u001a\u0015\u0012\t\u0012\u00070\u0003¢\u0006\u0002\b\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00028WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R'\u0010\b\u001a\u0015\u0012\t\u0012\u00070\u0003¢\u0006\u0002\b\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00028WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutIntervalContent$Interval;", "", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "ColorUtilsCompanion", "()Lkotlin/jvm/functions/Function1;", "FlutterError", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface Interval {
        Function1<Integer, Object> ColorUtilsCompanion();

        Function1<Integer, Object> FlutterError();

        /* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent$Interval$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static Function1 ColorUtils() {
                return new Function1() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent$Interval$type$1
                    public final Void ColorUtils(int i) {
                        return null;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Object invoke(Object obj) {
                        return ColorUtils(((Number) obj).intValue());
                    }
                };
            }
        }
    }

    public final Object ColorUtils(int p0) {
        Object objInvoke;
        IntervalList.Interval<Interval> intervalIsEnabledMessageCompanion = ColorUtilsCompanion().IsEnabledMessageCompanion(p0);
        int colorUtils = intervalIsEnabledMessageCompanion.getColorUtils();
        Function1<Integer, Object> function1ColorUtilsCompanion = intervalIsEnabledMessageCompanion.ColorUtils().ColorUtilsCompanion();
        return (function1ColorUtilsCompanion == null || (objInvoke = function1ColorUtilsCompanion.invoke(Integer.valueOf(p0 - colorUtils))) == null) ? Lazy_androidKt.IsEnabledMessage(p0) : objInvoke;
    }

    public final Object ColorUtilsCompanion(int p0) {
        IntervalList.Interval<Interval> intervalIsEnabledMessageCompanion = ColorUtilsCompanion().IsEnabledMessageCompanion(p0);
        return intervalIsEnabledMessageCompanion.ColorUtils().FlutterError().invoke(Integer.valueOf(p0 - intervalIsEnabledMessageCompanion.getColorUtils()));
    }
}
