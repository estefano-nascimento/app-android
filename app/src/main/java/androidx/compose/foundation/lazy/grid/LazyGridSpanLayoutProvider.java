package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider;
import androidx.compose.foundation.lazy.layout.IntervalList;
import androidx.compose.foundation.lazy.layout.MutableIntervalList;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001:\u0003!\"#B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\u0011R$\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u00130\u0012j\b\u0012\u0004\u0012\u00020\u0013`\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\u0016\u0010\u0018\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u000e\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0019R\u001c\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00068\u0007@GX\u0086\f¢\u0006\u0006\n\u0004\b\u001e\u0010\u0019"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider;", "", "Landroidx/compose/foundation/lazy/grid/LazyGridIntervalContent;", "p0", "<init>", "(Landroidx/compose/foundation/lazy/grid/LazyGridIntervalContent;)V", "", "", "Landroidx/compose/foundation/lazy/grid/GridItemSpan;", "ColorUtils", "(I)Ljava/util/List;", "Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider$LineConfiguration;", "IsEnabledMessage", "(I)Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider$LineConfiguration;", "ColorUtilsCompanion", "(I)I", "p1", "(II)I", "Ljava/util/ArrayList;", "Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider$Bucket;", "Lkotlin/collections/ColorUtilsCompanion;", "Ljava/util/ArrayList;", "", "Ljava/util/List;", "IsEnabledMessageCompanion", "I", "WakelockPlusApiCompanion", "Landroidx/compose/foundation/lazy/grid/LazyGridIntervalContent;", "FlutterError", "Messages_gKt", "ToggleMessage", "WakelockPlusApi", "ToggleMessageCompanion", "Bucket", "LazyGridItemSpanScopeImpl", "LineConfiguration"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LazyGridSpanLayoutProvider {
    final List<Integer> ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final ArrayList<Bucket> IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    int ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    int Messages_gKt;
    int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    int ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private List<GridItemSpan> ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final LazyGridIntervalContent FlutterError;

    public LazyGridSpanLayoutProvider(LazyGridIntervalContent lazyGridIntervalContent) {
        this.FlutterError = lazyGridIntervalContent;
        ArrayList<Bucket> arrayList = new ArrayList<>();
        int i = 0;
        arrayList.add(new Bucket(i, i, 2, null));
        this.IsEnabledMessage = arrayList;
        this.IsEnabledMessageCompanion = -1;
        this.ColorUtils = new ArrayList();
        this.ToggleMessageCompanion = CollectionsKt.emptyList();
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider$LineConfiguration;", "", "", "p0", "", "Landroidx/compose/foundation/lazy/grid/GridItemSpan;", "p1", "<init>", "(ILjava/util/List;)V", "FlutterError", "I", "ColorUtilsCompanion", "()I", "IsEnabledMessage", "Ljava/util/List;", "()Ljava/util/List;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class LineConfiguration {
        private final int FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final List<GridItemSpan> ColorUtils;

        public LineConfiguration(int i, List<GridItemSpan> list) {
            this.FlutterError = i;
            this.ColorUtils = list;
        }

        public final List<GridItemSpan> IsEnabledMessage() {
            return this.ColorUtils;
        }

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
        public final int getFlutterError() {
            return this.FlutterError;
        }
    }

    private final List<GridItemSpan> ColorUtils(int p0) {
        if (p0 == this.ToggleMessageCompanion.size()) {
            return this.ToggleMessageCompanion;
        }
        ArrayList arrayList = new ArrayList(p0);
        for (int i = 0; i < p0; i++) {
            arrayList.add(GridItemSpan.FlutterError(LazyGridSpanKt.ColorUtilsCompanion(1)));
        }
        ArrayList arrayList2 = arrayList;
        this.ToggleMessageCompanion = arrayList2;
        return arrayList2;
    }

    public final int ColorUtilsCompanion(final int p0) {
        int i = 0;
        if (this.FlutterError.ColorUtilsCompanion().IsEnabledMessage <= 0) {
            return 0;
        }
        if (p0 >= this.FlutterError.ColorUtilsCompanion().IsEnabledMessage) {
            throw new IllegalArgumentException("ItemIndex > total count".toString());
        }
        if (!this.FlutterError.FlutterError) {
            return p0 / this.WakelockPlusApiCompanion;
        }
        int iBinarySearch$default = CollectionsKt.binarySearch$default(this.IsEnabledMessage, 0, 0, new Function1<Bucket, Integer>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider$getLineIndexOfItem$lowerBoundBucket$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
            public final Integer invoke(LazyGridSpanLayoutProvider.Bucket bucket) {
                return Integer.valueOf(bucket.getFlutterError() - p0);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        }, 3, (Object) null);
        int i2 = 2;
        if (iBinarySearch$default < 0) {
            iBinarySearch$default = (-iBinarySearch$default) - 2;
        }
        int iSqrt = (((int) Math.sqrt((((double) this.FlutterError.ColorUtilsCompanion().IsEnabledMessage) * 1.0d) / ((double) this.WakelockPlusApiCompanion))) + 1) * iBinarySearch$default;
        int flutterError = this.IsEnabledMessage.get(iBinarySearch$default).getFlutterError();
        if (flutterError > p0) {
            throw new IllegalArgumentException("currentItemIndex > itemIndex".toString());
        }
        int i3 = 0;
        while (flutterError < p0) {
            int i4 = flutterError + 1;
            int iIsEnabledMessage = IsEnabledMessage(flutterError, this.WakelockPlusApiCompanion - i3);
            i3 += iIsEnabledMessage;
            int i5 = this.WakelockPlusApiCompanion;
            if (i3 >= i5) {
                iSqrt++;
                i3 = i3 == i5 ? 0 : iIsEnabledMessage;
            }
            if (iSqrt % (((int) Math.sqrt((((double) this.FlutterError.ColorUtilsCompanion().IsEnabledMessage) * 1.0d) / ((double) this.WakelockPlusApiCompanion))) + 1) == 0 && iSqrt / (((int) Math.sqrt((((double) this.FlutterError.ColorUtilsCompanion().IsEnabledMessage) * 1.0d) / ((double) this.WakelockPlusApiCompanion))) + 1) >= this.IsEnabledMessage.size()) {
                this.IsEnabledMessage.add(new Bucket(i4 - (i3 > 0 ? 1 : 0), i, i2, null));
            }
            flutterError = i4;
        }
        return i3 + IsEnabledMessage(p0, this.WakelockPlusApiCompanion - i3) > this.WakelockPlusApiCompanion ? iSqrt + 1 : iSqrt;
    }

    public final int IsEnabledMessage(int p0, int p1) {
        LazyGridItemSpanScopeImpl lazyGridItemSpanScopeImpl = LazyGridItemSpanScopeImpl.INSTANCE;
        LazyGridItemSpanScopeImpl.IsEnabledMessageCompanion(p1);
        LazyGridItemSpanScopeImpl.FlutterError(this.WakelockPlusApiCompanion);
        MutableIntervalList<LazyGridInterval> mutableIntervalListColorUtilsCompanion = this.FlutterError.ColorUtilsCompanion();
        mutableIntervalListColorUtilsCompanion.ColorUtils(p0);
        IntervalList.Interval<LazyGridInterval> intervalIsEnabledMessage = mutableIntervalListColorUtilsCompanion.IsEnabledMessage(p0);
        return GridItemSpan.IsEnabledMessageCompanion(intervalIsEnabledMessage.ColorUtils().IsEnabledMessage().invoke(lazyGridItemSpanScopeImpl, Integer.valueOf(p0 - intervalIsEnabledMessage.getColorUtils())).ColorUtils);
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u000b\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\n"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider$Bucket;", "", "", "p0", "p1", "<init>", "(II)V", "ColorUtils", "I", "IsEnabledMessage", "()I", "FlutterError", "IsEnabledMessageCompanion", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class Bucket {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final int FlutterError;
        private final int IsEnabledMessageCompanion;

        public Bucket(int i, int i2) {
            this.FlutterError = i;
            this.IsEnabledMessageCompanion = i2;
        }

        public /* synthetic */ Bucket(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, (i3 & 2) != 0 ? 0 : i2);
        }

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
        public final int getIsEnabledMessageCompanion() {
            return this.IsEnabledMessageCompanion;
        }

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final int getFlutterError() {
            return this.FlutterError;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\t\u001a\u00020\u00048\u0016@\u0017X\u0096\u000e¢\u0006\f\n\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\n\u001a\u00020\u00048\u0016@\u0017X\u0097\u000e¢\u0006\f\n\u0004\b\u0007\u0010\u0006\"\u0004\b\t\u0010\b"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider$LazyGridItemSpanScopeImpl;", "Landroidx/compose/foundation/lazy/grid/LazyGridItemSpanScope;", "<init>", "()V", "", "IsEnabledMessage", "I", "IsEnabledMessageCompanion", "(I)V", "FlutterError", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class LazyGridItemSpanScopeImpl implements LazyGridItemSpanScope {
        public static final LazyGridItemSpanScopeImpl INSTANCE = new LazyGridItemSpanScopeImpl();

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private static int FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private static int ColorUtilsCompanion;

        private LazyGridItemSpanScopeImpl() {
        }

        public static void FlutterError(int i) {
            ColorUtilsCompanion = i;
        }

        public static void IsEnabledMessageCompanion(int i) {
            FlutterError = i;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider.LineConfiguration IsEnabledMessage(int r15) {
        /*
            Method dump skipped, instruction units count: 457
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider.IsEnabledMessage(int):androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider$LineConfiguration");
    }
}
