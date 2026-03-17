package br.com.xpinc.stock.commonsui.calendar.component.presentation;

import br.com.xpinc.stock.commonsui.calendar.component.data.model.CalendarVO;
import br.com.xpinc.stock.commonsui.calendar.component.data.model.DayVO;
import br.com.xpinc.stock.commonsui.calendar.component.domain.CalendarViewInteractor;
import br.com.xpinc.stock.commonsui.calendar.component.domain.CalendarViewInteractorImp;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ5\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\u0006\u0010\u0003\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J5\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\u0006\u0010\u0005\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0016JK\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\u0017j\b\u0012\u0004\u0012\u00020\u000e`\u00182\u0006\u0010\u0005\u001a\u00020\u000e2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\u0006\u0010\u000f\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u0012\u0010\u001aJK\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00062\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\u0017j\b\u0012\u0004\u0012\u00020\u000e`\u00182\u0006\u0010\u0005\u001a\u00020\u000e2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\u0006\u0010\u000f\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u0010\u0010\u001aR\u0011\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0012\u0010\u001cR\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001dR\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u001e"}, d2 = {"Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarViewPresenterImp;", "Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarViewPresenter;", "Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/ViewCalendar;", "p0", "Lbr/com/xpinc/stock/commonsui/calendar/component/domain/CalendarViewInteractor;", "p1", "", "Ljava/util/Date;", "p2", "<init>", "(Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/ViewCalendar;Lbr/com/xpinc/stock/commonsui/calendar/component/domain/CalendarViewInteractor;Ljava/util/List;)V", "Lbr/com/xpinc/stock/commonsui/calendar/component/data/model/CalendarVO;", "IsEnabledMessageCompanion", "()Ljava/util/List;", "", "p3", "ColorUtils", "(IIII)Ljava/util/List;", "IsEnabledMessage", "(Ljava/util/Date;Ljava/util/Date;)Ljava/util/List;", "ColorUtilsCompanion", "FlutterError", "(Ljava/util/List;Ljava/util/Date;Ljava/util/Date;)Ljava/util/List;", "Ljava/util/ArrayList;", "Lkotlin/collections/ColorUtilsCompanion;", "", "(Ljava/util/ArrayList;ILjava/util/List;Z)Ljava/util/List;", "Lbr/com/xpinc/stock/commonsui/calendar/component/data/model/DayVO;", "Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/ViewCalendar;", "Lbr/com/xpinc/stock/commonsui/calendar/component/domain/CalendarViewInteractor;", "Ljava/util/List;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CalendarViewPresenterImp implements CalendarViewPresenter {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessageCompanion = 1;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private List<? extends Date> ColorUtils;
    private final CalendarViewInteractor FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ViewCalendar ColorUtilsCompanion;

    private CalendarViewPresenterImp(ViewCalendar viewCalendar, CalendarViewInteractor calendarViewInteractor, List<? extends Date> list) {
        Intrinsics.checkNotNullParameter(viewCalendar, "");
        Intrinsics.checkNotNullParameter(calendarViewInteractor, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.ColorUtilsCompanion = viewCalendar;
        this.FlutterError = calendarViewInteractor;
        this.ColorUtils = list;
    }

    public /* synthetic */ CalendarViewPresenterImp(ViewCalendar viewCalendar, CalendarViewInteractor calendarViewInteractor, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            calendarViewInteractor = new CalendarViewInteractorImp(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
            int i2 = WakelockPlusApiCompanion + 47;
            WakelockPlusApi = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 5 / 5;
            } else {
                int i4 = 2 % 2;
            }
        }
        if ((i & 4) != 0) {
            list = CollectionsKt.emptyList();
            int i5 = WakelockPlusApi + 125;
            WakelockPlusApiCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 2;
            }
        }
        this(viewCalendar, calendarViewInteractor, list);
    }

    @Override // br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarViewPresenter
    public final List<CalendarVO> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 7;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Pair<List<CalendarVO>, List<Date>> pairColorUtilsCompanion = this.FlutterError.ColorUtilsCompanion();
            this.ColorUtils = pairColorUtilsCompanion.getSecond();
            pairColorUtilsCompanion.getFirst();
            obj.hashCode();
            throw null;
        }
        Pair<List<CalendarVO>, List<Date>> pairColorUtilsCompanion2 = this.FlutterError.ColorUtilsCompanion();
        this.ColorUtils = pairColorUtilsCompanion2.getSecond();
        List<CalendarVO> first = pairColorUtilsCompanion2.getFirst();
        int i3 = WakelockPlusApi + 85;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return first;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarViewPresenter
    public final List<CalendarVO> ColorUtils(int p0, int p1, int p2, int p3) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 51;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Pair<List<CalendarVO>, List<Date>> pairColorUtilsCompanion = this.FlutterError.ColorUtilsCompanion(p0, p1, p2, p3);
            this.ColorUtils = pairColorUtilsCompanion.getSecond();
            return pairColorUtilsCompanion.getFirst();
        }
        Pair<List<CalendarVO>, List<Date>> pairColorUtilsCompanion2 = this.FlutterError.ColorUtilsCompanion(p0, p1, p2, p3);
        this.ColorUtils = pairColorUtilsCompanion2.getSecond();
        pairColorUtilsCompanion2.getFirst();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarViewPresenter
    public final List<CalendarVO> IsEnabledMessage(Date p0, Date p1) {
        List<CalendarVO> first;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 119;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Pair<List<CalendarVO>, List<Date>> pairColorUtils = this.FlutterError.ColorUtils(p0, p1);
            this.ColorUtils = pairColorUtils.getSecond();
            first = pairColorUtils.getFirst();
            int i3 = 56 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Pair<List<CalendarVO>, List<Date>> pairColorUtils2 = this.FlutterError.ColorUtils(p0, p1);
            this.ColorUtils = pairColorUtils2.getSecond();
            first = pairColorUtils2.getFirst();
        }
        int i4 = WakelockPlusApiCompanion + 51;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return first;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarViewPresenter
    public final List<CalendarVO> ColorUtilsCompanion(Date p0, Date p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 43;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Pair<Integer, List<CalendarVO>> pairColorUtilsCompanion = this.FlutterError.ColorUtilsCompanion(p0, p1, this.ColorUtils);
        this.ColorUtilsCompanion.FlutterError(pairColorUtilsCompanion.getFirst().intValue());
        List<CalendarVO> second = pairColorUtilsCompanion.getSecond();
        int i4 = WakelockPlusApi + 105;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return second;
    }

    @Override // br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarViewPresenter
    public final List<CalendarVO> FlutterError(List<CalendarVO> p0, Date p1, Date p2) {
        boolean z;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Iterator<T> it = p0.iterator();
        while (it.hasNext()) {
            int i2 = WakelockPlusApiCompanion + 79;
            WakelockPlusApi = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 3 % 3;
            }
            for (DayVO dayVO : ((CalendarVO) it.next()).getDays()) {
                Date date = new Date(dayVO.getTime());
                if (date.after(p1) && (p2 == null || date.before(p2))) {
                    int i4 = WakelockPlusApi + 99;
                    WakelockPlusApiCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    z = true;
                } else {
                    z = false;
                }
                dayVO.setEnabled(z);
            }
        }
        return p0;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x010d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.util.List<br.com.xpinc.stock.commonsui.calendar.component.data.model.CalendarVO> IsEnabledMessage(java.util.ArrayList<java.lang.Integer> r11, int r12, java.util.List<br.com.xpinc.stock.commonsui.calendar.component.data.model.CalendarVO> r13, boolean r14) {
        /*
            Method dump skipped, instruction units count: 439
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarViewPresenterImp.IsEnabledMessage(java.util.ArrayList, int, java.util.List, boolean):java.util.List");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0045, code lost:
    
        if (r4.size() != 1) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0047, code lost:
    
        r6 = r4.get(0).getDaysSelected().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x005b, code lost:
    
        if (r6.hasNext() == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x005d, code lost:
    
        r1 = br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarViewPresenterImp.WakelockPlusApiCompanion + 3;
        br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarViewPresenterImp.WakelockPlusApi = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0067, code lost:
    
        if ((r1 % 2) == 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0069, code lost:
    
        r1 = ((java.lang.Number) r6.next()).intValue();
        r2 = r4.get(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0078, code lost:
    
        r1 = ((java.lang.Number) r6.next()).intValue();
        r2 = r4.get(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0086, code lost:
    
        r5.add(r2.getDays().get(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0094, code lost:
    
        r6 = r4.get(0).getDays();
        r1 = r4.get(0).getDaysSelected().get(0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, "");
        r5.add(r6.get(r1.intValue()));
        r6 = r4.get(1).getDays();
        r4 = r4.get(1).getDaysSelected().get(0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, "");
        r5.add(r6.get(r4.intValue()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00e4, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00e9, code lost:
    
        return kotlin.collections.CollectionsKt.emptyList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0022, code lost:
    
        if (r4.isEmpty() != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0037, code lost:
    
        if ((!r4.isEmpty()) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0039, code lost:
    
        r5 = new java.util.ArrayList();
     */
    @Override // br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarAdapter.CalendarClearList
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<br.com.xpinc.stock.commonsui.calendar.component.data.model.DayVO> ColorUtils(java.util.ArrayList<java.lang.Integer> r4, int r5, java.util.List<br.com.xpinc.stock.commonsui.calendar.component.data.model.CalendarVO> r6, boolean r7) {
        /*
            Method dump skipped, instruction units count: 234
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarViewPresenterImp.ColorUtils(java.util.ArrayList, int, java.util.List, boolean):java.util.List");
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/commonsui/calendar/component/presentation/CalendarViewPresenterImp$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtils + 61;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
