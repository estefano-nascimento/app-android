package br.com.xpinc.stock.commonsui.calendar.component.presentation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.financecomponenents.comingsoon.analytics.ComingSoonAnalytics$$ExternalSyntheticLambda0;
import br.com.xpinc.stock.commonsui.R;
import br.com.xpinc.stock.commonsui.calendar.component.data.model.CalendarVO;
import br.com.xpinc.stock.commonsui.calendar.component.data.model.DayVO;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.listener.OnScrubEndListener;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.listener.OnScrubStartListener;
import br.com.xpinc.stock.widget.xpviewcomponents.sticky.StickHeaderItemDecoration;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u000212B\u001b\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0010J\u0017\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0019\u0010\u0015J!\u0010\u0018\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0007\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u001bJ\u0017\u0010\u0019\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0019\u0010\u001dR\u0016\u0010 \u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0019\u001a\u00020\u00068\u0007¢\u0006\f\n\u0004\b\u0019\u0010!\u001a\u0004\b\u0018\u0010\"R\u0018\u0010\u0018\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b \u0010$R$\u0010\u001e\u001a\u0004\u0018\u00010%8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b(\u0010*R6\u0010(\u001a\b\u0012\u0004\u0012\u00020,0+2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020,0+8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b \u0010/\"\u0004\b\u0018\u00100"}, d2 = {"Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/sticky/StickHeaderItemDecoration$StickyHeaderInterface;", "Landroid/util/AttributeSet;", "p0", "Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarAdapter$CalendarClearList;", "p1", "<init>", "(Landroid/util/AttributeSet;Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarAdapter$CalendarClearList;)V", "Landroidx/recyclerview/widget/RecyclerView;", "", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "getItemCount", "()I", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "IsEnabledMessage", "ColorUtils", "Landroid/view/View;", "(Landroid/view/View;I)V", "", "(I)Z", "IsEnabledMessageCompanion", "Landroid/util/AttributeSet;", "FlutterError", "Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarAdapter$CalendarClearList;", "()Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarAdapter$CalendarClearList;", "Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/ScrollLayoutManager;", "Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/ScrollLayoutManager;", "Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarAdapter$OnDateSelected;", "ToggleMessageCompanion", "Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarAdapter$OnDateSelected;", "ColorUtilsCompanion", "()Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarAdapter$OnDateSelected;", "(Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarAdapter$OnDateSelected;)V", "", "Lbr/com/xpinc/stock/commonsui/calendar/component/data/model/CalendarVO;", "ToggleMessage", "Ljava/util/List;", "()Ljava/util/List;", "(Ljava/util/List;)V", "OnDateSelected", "CalendarClearList"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CalendarAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements StickHeaderItemDecoration.StickyHeaderInterface {
    public static int ColorUtilsCompanion = 0;
    public static int IsEnabledMessage = 0;
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final CalendarClearList ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private ScrollLayoutManager IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final AttributeSet FlutterError;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private List<CalendarVO> ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private OnDateSelected IsEnabledMessageCompanion;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001JK\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00072\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00042\u0006\u0010\u0006\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarAdapter$CalendarClearList;", "", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ColorUtilsCompanion;", "p0", "p1", "", "Lbr/com/xpinc/stock/commonsui/calendar/component/data/model/CalendarVO;", "p2", "", "p3", "Lbr/com/xpinc/stock/commonsui/calendar/component/data/model/DayVO;", "ColorUtils", "(Ljava/util/ArrayList;ILjava/util/List;Z)Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface CalendarClearList {
        List<DayVO> ColorUtils(ArrayList<Integer> p0, int p1, List<CalendarVO> p2, boolean p3);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarAdapter$OnDateSelected;", "", "", "Lbr/com/xpinc/stock/commonsui/calendar/component/data/model/DayVO;", "p0", "", "ColorUtilsCompanion", "(Ljava/util/List;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnDateSelected {
        void ColorUtilsCompanion(List<DayVO> p0);
    }

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i3;
        int i8 = ~i6;
        int i9 = ~(i7 | i8 | i);
        int i10 = ~((~i) | i8 | i3);
        int i11 = i9 | i10;
        int i12 = ~(i8 | i3);
        int i13 = (~(i | i7)) | (~(i7 | i6)) | i10;
        int i14 = i3 + i6 + i4 + (1787548100 * i2) + (1101416392 * i5);
        int i15 = i14 * i14;
        int i16 = (((-61410478) * i3) - 623378432) + (561581232 * i6) + (i11 * (-311495855)) + ((-311495855) * i12) + (311495855 * i13) + (250085376 * i4) + ((-778043392) * i2) + ((-46137344) * i5) + (324403200 * i15);
        int i17 = (i3 * (-930662234)) + 656878810 + (i6 * (-930660720)) + (i11 * (-757)) + (i12 * (-757)) + (i13 * 757) + (i4 * (-930661477)) + (i2 * 2052861356) + (i5 * 749768216) + (i15 * (-2028863488));
        int i18 = i16 + (i17 * i17 * (-1850081280));
        return i18 != 1 ? i18 != 2 ? ColorUtilsCompanion(objArr) : ColorUtils(objArr) : FlutterError(objArr);
    }

    public static final /* synthetic */ ScrollLayoutManager FlutterError(CalendarAdapter calendarAdapter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 55;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ScrollLayoutManager scrollLayoutManager = calendarAdapter.IsEnabledMessage;
        if (i3 == 0) {
            return scrollLayoutManager;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public CalendarAdapter(AttributeSet attributeSet, CalendarClearList calendarClearList) {
        Intrinsics.checkNotNullParameter(calendarClearList, "");
        this.FlutterError = attributeSet;
        this.ColorUtils = calendarClearList;
        this.ColorUtilsCompanion = new ArrayList();
    }

    public final void IsEnabledMessage(List<CalendarVO> list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 105;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.ColorUtilsCompanion = list;
        notifyDataSetChanged();
        int i4 = Messages_gKt + 57;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 77;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onAttachedToRecyclerView(p0);
        RecyclerView.LayoutManager layoutManager = p0.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "");
        this.IsEnabledMessage = (ScrollLayoutManager) layoutManager;
        int i4 = WakelockPlusApiCompanion + 73;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 53 / 0;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        int i = 0;
        int i2 = 2 % 2;
        if (((CalendarAdapter) objArr[0]).ColorUtilsCompanion.get(((Number) objArr[1]).intValue()).getMonth() != null) {
            i = 1;
        } else {
            int i3 = WakelockPlusApiCompanion + 85;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
        }
        int i5 = WakelockPlusApiCompanion + 95;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return Integer.valueOf(i);
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        CalendarAdapter calendarAdapter = (CalendarAdapter) objArr[0];
        ViewGroup viewGroup = (ViewGroup) objArr[1];
        int i = 2;
        int iIntValue = ((Number) objArr[2]).intValue();
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 19;
        WakelockPlusApiCompanion = i3 % 128;
        AttributeSet attributeSet = null;
        byte b = 0;
        if (i3 % 2 == 0) {
            Intrinsics.checkNotNullParameter(viewGroup, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(viewGroup, "");
        if (iIntValue == 0) {
            Context context = viewGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            return new ViewHolder(new CalendarItemView(context, attributeSet, i, b == true ? 1 : 0));
        }
        if (iIntValue != 1) {
            Context context2 = viewGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "");
            return new ViewHolder(new CalendarItemView(context2, calendarAdapter.FlutterError));
        }
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.FlutterError, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "");
        HeaderViewHolder headerViewHolder = new HeaderViewHolder(viewInflate);
        int i4 = WakelockPlusApiCompanion + 5;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return headerViewHolder;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        CalendarAdapter calendarAdapter = (CalendarAdapter) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 73;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return Integer.valueOf(calendarAdapter.ColorUtilsCompanion.size());
        }
        calendarAdapter.ColorUtilsCompanion.size();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(final RecyclerView.ViewHolder p0, final int p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 51;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0 instanceof ViewHolder) {
            ViewHolder viewHolder = (ViewHolder) p0;
            viewHolder.FlutterError().IsEnabledMessageCompanion().ColorUtilsCompanion(this.ColorUtilsCompanion.get(p1));
            viewHolder.FlutterError().IsEnabledMessageCompanion().ColorUtils(new OnScrubStartListener() { // from class: br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarAdapter.onBindViewHolder.1
                private static int ColorUtils = 0;
                private static int IsEnabledMessage = 1;

                @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.listener.OnScrubStartListener
                public final void IsEnabledMessageCompanion() {
                    ScrollLayoutManager scrollLayoutManagerFlutterError;
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessage + 77;
                    ColorUtils = i5 % 128;
                    if (i5 % 2 != 0) {
                        scrollLayoutManagerFlutterError = CalendarAdapter.FlutterError(CalendarAdapter.this);
                        int i6 = 20 / 0;
                        if (scrollLayoutManagerFlutterError == null) {
                            return;
                        }
                    } else {
                        scrollLayoutManagerFlutterError = CalendarAdapter.FlutterError(CalendarAdapter.this);
                        if (scrollLayoutManagerFlutterError == null) {
                            return;
                        }
                    }
                    scrollLayoutManagerFlutterError.IsEnabledMessageCompanion(false);
                    int i7 = IsEnabledMessage + 115;
                    ColorUtils = i7 % 128;
                    int i8 = i7 % 2;
                }
            });
            viewHolder.FlutterError().IsEnabledMessageCompanion().IsEnabledMessage(new OnScrubEndListener() { // from class: br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarAdapter.onBindViewHolder.2
                private static int ColorUtils = 1;
                private static int IsEnabledMessageCompanion;

                @Override // br.com.xpinc.stock.widget.xpviewcomponents.chart.listener.OnScrubEndListener
                public final void ColorUtils() {
                    int i4 = 2 % 2;
                    ScrollLayoutManager scrollLayoutManagerFlutterError = CalendarAdapter.FlutterError(CalendarAdapter.this);
                    if (scrollLayoutManagerFlutterError != null) {
                        int i5 = ColorUtils + 61;
                        IsEnabledMessageCompanion = i5 % 128;
                        int i6 = i5 % 2;
                        scrollLayoutManagerFlutterError.IsEnabledMessageCompanion(true);
                        int i7 = ColorUtils + 5;
                        IsEnabledMessageCompanion = i7 % 128;
                        int i8 = i7 % 2;
                    }
                }
            });
            viewHolder.FlutterError().IsEnabledMessageCompanion().ColorUtils(new IndexSelectedChangeListener() { // from class: br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarAdapter.onBindViewHolder.3
                private static int ColorUtils = 1;
                private static int IsEnabledMessage;

                /* JADX WARN: Removed duplicated region for block: B:13:0x0078 A[PHI: r3 r4 r5
                  0x0078: PHI (r3v5 br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarAdapter$CalendarClearList) = 
                  (r3v4 br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarAdapter$CalendarClearList)
                  (r3v8 br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarAdapter$CalendarClearList)
                 binds: [B:12:0x0076, B:9:0x0053] A[DONT_GENERATE, DONT_INLINE]
                  0x0078: PHI (r4v2 int) = (r4v1 int), (r4v4 int) binds: [B:12:0x0076, B:9:0x0053] A[DONT_GENERATE, DONT_INLINE]
                  0x0078: PHI (r5v2 java.util.List<br.com.xpinc.stock.commonsui.calendar.component.data.model.CalendarVO>) = 
                  (r5v1 java.util.List<br.com.xpinc.stock.commonsui.calendar.component.data.model.CalendarVO>)
                  (r5v5 java.util.List<br.com.xpinc.stock.commonsui.calendar.component.data.model.CalendarVO>)
                 binds: [B:12:0x0076, B:9:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // br.com.xpinc.stock.commonsui.calendar.component.presentation.IndexSelectedChangeListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final void ColorUtilsCompanion(java.util.ArrayList<java.lang.Integer> r9) {
                    /*
                        r8 = this;
                        r0 = 2
                        int r1 = r0 % r0
                        int r1 = br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarAdapter.AnonymousClass3.ColorUtils
                        int r1 = r1 + 125
                        int r2 = r1 % 128
                        br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarAdapter.AnonymousClass3.IsEnabledMessage = r2
                        int r1 = r1 % r0
                        java.lang.String r1 = ""
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r1)
                        r1 = r9
                        java.util.Collection r1 = (java.util.Collection) r1
                        boolean r1 = r1.isEmpty()
                        r2 = 1
                        r1 = r1 ^ r2
                        if (r1 == 0) goto L85
                        br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarAdapter r1 = br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarAdapter.this
                        br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarAdapter$OnDateSelected r1 = r1.ColorUtilsCompanion()
                        if (r1 == 0) goto L80
                        int r3 = br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarAdapter.AnonymousClass3.IsEnabledMessage
                        int r3 = r3 + 51
                        int r4 = r3 % 128
                        br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarAdapter.AnonymousClass3.ColorUtils = r4
                        int r3 = r3 % r0
                        r0 = 0
                        if (r3 != 0) goto L56
                        br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarAdapter r3 = br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarAdapter.this
                        br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarAdapter$CalendarClearList r3 = r3.IsEnabledMessage()
                        int r4 = r2
                        br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarAdapter r5 = br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarAdapter.this
                        java.util.List r5 = r5.FlutterError()
                        androidx.recyclerview.widget.RecyclerView$ViewHolder r6 = r3
                        br.com.xpinc.stock.commonsui.calendar.component.presentation.ViewHolder r6 = (br.com.xpinc.stock.commonsui.calendar.component.presentation.ViewHolder) r6
                        br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarItemView r6 = r6.FlutterError()
                        br.com.xpinc.stock.commonsui.databinding.ViewCalendarItemBinding r6 = r6.IsEnabledMessageCompanion()
                        br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarView r6 = r6.ColorUtils
                        int r6 = r6.getSelectionType()
                        r7 = 21
                        int r7 = r7 / r0
                        if (r6 == 0) goto L79
                        goto L78
                    L56:
                        br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarAdapter r3 = br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarAdapter.this
                        br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarAdapter$CalendarClearList r3 = r3.IsEnabledMessage()
                        int r4 = r2
                        br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarAdapter r5 = br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarAdapter.this
                        java.util.List r5 = r5.FlutterError()
                        androidx.recyclerview.widget.RecyclerView$ViewHolder r6 = r3
                        br.com.xpinc.stock.commonsui.calendar.component.presentation.ViewHolder r6 = (br.com.xpinc.stock.commonsui.calendar.component.presentation.ViewHolder) r6
                        br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarItemView r6 = r6.FlutterError()
                        br.com.xpinc.stock.commonsui.databinding.ViewCalendarItemBinding r6 = r6.IsEnabledMessageCompanion()
                        br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarView r6 = r6.ColorUtils
                        int r6 = r6.getSelectionType()
                        if (r6 == 0) goto L79
                    L78:
                        r2 = r0
                    L79:
                        java.util.List r9 = r3.ColorUtils(r9, r4, r5, r2)
                        r1.ColorUtilsCompanion(r9)
                    L80:
                        br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarAdapter r9 = br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarAdapter.this
                        r9.notifyDataSetChanged()
                    L85:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarAdapter.AnonymousClass3.ColorUtilsCompanion(java.util.ArrayList):void");
                }
            });
            return;
        }
        if (p0 instanceof HeaderViewHolder) {
            int i4 = Messages_gKt + 57;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            IsEnabledMessage(p0.itemView, p1);
        }
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.sticky.StickHeaderItemDecoration.StickyHeaderInterface
    public final int IsEnabledMessage(int p0) {
        int i = 2 % 2;
        while (p0 >= 0) {
            if (!(!ColorUtils(p0))) {
                return p0;
            }
            int i2 = Messages_gKt + 77;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            p0--;
        }
        int i4 = Messages_gKt + 9;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return 0;
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.sticky.StickHeaderItemDecoration.StickyHeaderInterface
    public final int ColorUtils() {
        int i;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 29;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            i = R.layout.FlutterError;
            int i4 = 34 / 0;
        } else {
            i = R.layout.FlutterError;
        }
        int i5 = Messages_gKt + 111;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return i;
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.sticky.StickHeaderItemDecoration.StickyHeaderInterface
    public final void IsEnabledMessage(View p0, int p1) {
        String strCapitalize;
        int i = 2 % 2;
        if (p0 != null) {
            ((TextView) p0.findViewById(R.id.IPostMessageServiceStubProxy)).setText(this.ColorUtilsCompanion.get(p1).getYear());
            TextView textView = (TextView) p0.findViewById(R.id.IEngagementSignalsCallbackDefault);
            String month = this.ColorUtilsCompanion.get(p1).getMonth();
            if (month != null) {
                int i2 = WakelockPlusApiCompanion + 13;
                Messages_gKt = i2 % 128;
                int i3 = i2 % 2;
                strCapitalize = StringsKt.capitalize(month);
            } else {
                strCapitalize = null;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(strCapitalize);
            sb.append("/");
            textView.setText(sb.toString());
            int i4 = WakelockPlusApiCompanion + 37;
            Messages_gKt = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 4 % 2;
            }
        }
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.sticky.StickHeaderItemDecoration.StickyHeaderInterface
    public final boolean ColorUtils(int p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 95;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (this.ColorUtilsCompanion.get(p0).getMonth() == null) {
            return false;
        }
        int i4 = Messages_gKt + 115;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return true;
    }

    public static int IsEnabledMessageCompanion() {
        int i = IsEnabledMessage;
        int i2 = i % 8269445;
        IsEnabledMessage = i + 1;
        if (i2 != 0) {
            return ColorUtilsCompanion;
        }
        int i3 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().touchscreen;
        ColorUtilsCompanion = i3;
        return i3;
    }

    public final void ColorUtilsCompanion(OnDateSelected onDateSelected) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 15;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        this.IsEnabledMessageCompanion = onDateSelected;
        int i5 = i2 + 65;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup p0, int p1) {
        return (RecyclerView.ViewHolder) IsEnabledMessageCompanion(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 996200784, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), -996200783, new Object[]{this, p0, Integer.valueOf(p1)});
    }

    public final List<CalendarVO> FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 117;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List<CalendarVO> list = this.ColorUtilsCompanion;
        int i4 = i3 + 45;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final OnDateSelected ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 101;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        OnDateSelected onDateSelected = this.IsEnabledMessageCompanion;
        int i5 = i2 + 97;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            return onDateSelected;
        }
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int p0) {
        return ((Integer) IsEnabledMessageCompanion(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), -1483464498, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 1483464498, new Object[]{this, Integer.valueOf(p0)})).intValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((Integer) IsEnabledMessageCompanion(ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 1480108250, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), -1480108248, new Object[]{this})).intValue();
    }

    public final CalendarClearList IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 115;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        CalendarClearList calendarClearList = this.ColorUtils;
        int i5 = i2 + 49;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 52 / 0;
        }
        return calendarClearList;
    }
}
