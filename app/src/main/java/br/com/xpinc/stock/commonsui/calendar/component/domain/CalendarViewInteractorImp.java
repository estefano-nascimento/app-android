package br.com.xpinc.stock.commonsui.calendar.component.domain;

import android.os.Build;
import br.com.xp.xpviewcomponents.databinding.ItemRadioBinding;
import br.com.xpinc.stock.commons.extensions.DateExtensionsKt;
import br.com.xpinc.stock.commonsui.calendar.component.data.CalendarViewRepository;
import br.com.xpinc.stock.commonsui.calendar.component.data.CalendarViewRepositoryImp;
import br.com.xpinc.stock.commonsui.calendar.component.data.model.CalendarVO;
import br.com.xpinc.stock.commonsui.calendar.component.data.model.DayVO;
import com.google.firebase.dynamiclinks.DynamicLink;
import java.text.SimpleDateFormat;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010!\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 .2\u00020\u0001:\u0001.B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\f\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\t0\bH\u0016¢\u0006\u0004\b\f\u0010\rJG\u0010\f\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\t0\b2\u0006\u0010\u0003\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\f\u0010\u0011J7\u0010\u0012\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\t0\b2\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J?\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b2\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\tH\u0016¢\u0006\u0004\b\f\u0010\u0014J%\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u000b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u000b0\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0017J+\u0010\u0015\u001a\u00020\u00192\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\n0\u0018H\u0002¢\u0006\u0004\b\u0015\u0010\u001aJ;\u0010\f\u001a\u00020\u00192\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\n0\u00182\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\u001bJ+\u0010\f\u001a\u00020\u00192\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\n0\u00182\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u000b0\tH\u0002¢\u0006\u0004\b\f\u0010\u001aJ;\u0010\u001c\u001a\u00020\u00192\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\n0\u00182\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\u001bJg\u0010$\u001a\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u000e2\u0016\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\u000e0!j\b\u0012\u0004\u0012\u00020\u000e`\"H\u0002¢\u0006\u0004\b$\u0010%J\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020&0\t2\u0006\u0010\u0003\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010'J'\u0010\u0012\u001a\u00020&2\u0006\u0010\u0003\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020)H\u0002¢\u0006\u0004\b\u0012\u0010*J\u0017\u0010$\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u000bH\u0002¢\u0006\u0004\b$\u0010+J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010+R\u0014\u0010$\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010,R\u0014\u0010\u001c\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010-R\u0014\u0010\u0012\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010-R\u0014\u0010\f\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010-"}, d2 = {"Lbr/com/xpinc/stock/commonsui/calendar/component/domain/CalendarViewInteractorImp;", "Lbr/com/xpinc/stock/commonsui/calendar/component/domain/CalendarViewInteractor;", "Lbr/com/xpinc/stock/commonsui/calendar/component/data/CalendarViewRepository;", "p0", "Ljava/util/Locale;", "p1", "<init>", "(Lbr/com/xpinc/stock/commonsui/calendar/component/data/CalendarViewRepository;Ljava/util/Locale;)V", "Lkotlin/Pair;", "", "Lbr/com/xpinc/stock/commonsui/calendar/component/data/model/CalendarVO;", "Ljava/util/Date;", "ColorUtilsCompanion", "()Lkotlin/Pair;", "", "p2", "p3", "(IIII)Lkotlin/Pair;", "ColorUtils", "(Ljava/util/Date;Ljava/util/Date;)Lkotlin/Pair;", "(Ljava/util/Date;Ljava/util/Date;Ljava/util/List;)Lkotlin/Pair;", "IsEnabledMessageCompanion", "(Ljava/util/Date;Ljava/util/List;)I", "(Ljava/util/List;)Ljava/util/List;", "", "", "(Ljava/util/List;Ljava/util/List;)V", "(Ljava/util/List;Ljava/util/List;Ljava/util/Date;Ljava/util/Date;)V", "FlutterError", "p4", "p5", "p6", "p7", "Ljava/util/ArrayList;", "Lkotlin/collections/ColorUtilsCompanion;", "p8", "IsEnabledMessage", "(IIIIIIIILjava/util/ArrayList;)V", "Lbr/com/xpinc/stock/commonsui/calendar/component/data/model/DayVO;", "(Ljava/util/Date;)Ljava/util/List;", "Ljava/text/SimpleDateFormat;", "", "(Ljava/text/SimpleDateFormat;Ljava/util/Date;Z)Lbr/com/xpinc/stock/commonsui/calendar/component/data/model/DayVO;", "(Ljava/util/Date;)I", "Lbr/com/xpinc/stock/commonsui/calendar/component/data/CalendarViewRepository;", "Ljava/text/SimpleDateFormat;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CalendarViewInteractorImp implements CalendarViewInteractor {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final SimpleDateFormat ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SimpleDateFormat ColorUtils;
    private final SimpleDateFormat FlutterError;
    private final CalendarViewRepository IsEnabledMessage;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~i5;
        int i9 = ~(i7 | i8);
        int i10 = ~i;
        int i11 = i9 | (~(i10 | i5));
        int i12 = (~(i5 | i7)) | (~(i8 | i10));
        int i13 = ~(i4 | i);
        int i14 = i12 | i13;
        int i15 = i13 | i11;
        int i16 = i4 + i + i2 + ((-1585779005) * i3) + (640148872 * i6);
        int i17 = i16 * i16;
        int i18 = (i4 * 308833806) + 153878528 + (308833806 * i) + ((-448846874) * i11) + ((-224423437) * i14) + (224423437 * i15) + (84410368 * i2) + (1159200768 * i3) + ((-734003200) * i6) + (2089549824 * i17);
        int i19 = (i4 * (-1291220770)) + 263398195 + (i * (-1291220770)) + (i11 * (-1802)) + (i14 * (-901)) + (i15 * 901) + (i2 * (-1291221671)) + (i3 * (-1079815989)) + (i6 * 669414472) + (i17 * 145489920);
        int i20 = i18 + (i19 * i19 * (-1699479552));
        return i20 != 1 ? i20 != 2 ? IsEnabledMessageCompanion(objArr) : ColorUtilsCompanion(objArr) : IsEnabledMessage(objArr);
    }

    private CalendarViewInteractorImp(CalendarViewRepository calendarViewRepository, Locale locale) {
        Intrinsics.checkNotNullParameter(calendarViewRepository, "");
        Intrinsics.checkNotNullParameter(locale, "");
        this.IsEnabledMessage = calendarViewRepository;
        this.FlutterError = new SimpleDateFormat("d", locale);
        this.ColorUtils = new SimpleDateFormat("MMMM", locale);
        this.ColorUtilsCompanion = new SimpleDateFormat("YYYY", locale);
    }

    public /* synthetic */ CalendarViewInteractorImp(CalendarViewRepository calendarViewRepository, Locale locale, int i, DefaultConstructorMarker defaultConstructorMarker) {
        calendarViewRepository = (i & 1) != 0 ? new CalendarViewRepositoryImp() : calendarViewRepository;
        if ((i & 2) != 0) {
            locale = new Locale(DynamicLink.ItunesConnectAnalyticsParameters.KEY_ITUNES_CONNECT_PT, "BR");
            int i2 = WakelockPlusApi + 15;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
        }
        this(calendarViewRepository, locale);
    }

    @Override // br.com.xpinc.stock.commonsui.calendar.component.domain.CalendarViewInteractor
    public final Pair<List<CalendarVO>, List<Date>> ColorUtilsCompanion() {
        int i = 2 % 2;
        List<Date> listColorUtils = this.IsEnabledMessage.ColorUtils(0, 1, 5, 1);
        Pair<List<CalendarVO>, List<Date>> pair = new Pair<>(ColorUtils(listColorUtils), listColorUtils);
        int i2 = ToggleMessageCompanion + 45;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return pair;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        CalendarViewInteractorImp calendarViewInteractorImp = (CalendarViewInteractorImp) objArr[0];
        int i = 2 % 2;
        List<Date> listColorUtils = calendarViewInteractorImp.IsEnabledMessage.ColorUtils(((Number) objArr[1]).intValue(), ((Number) objArr[2]).intValue(), ((Number) objArr[3]).intValue(), ((Number) objArr[4]).intValue());
        Pair pair = new Pair(calendarViewInteractorImp.ColorUtils(listColorUtils), listColorUtils);
        int i2 = ToggleMessageCompanion + 71;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return pair;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.commonsui.calendar.component.domain.CalendarViewInteractor
    public final Pair<List<CalendarVO>, List<Date>> ColorUtils(Date p0, Date p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        List<Date> listIsEnabledMessageCompanion = this.IsEnabledMessage.IsEnabledMessageCompanion(p0, p1);
        Pair<List<CalendarVO>, List<Date>> pair = new Pair<>(ColorUtils(listIsEnabledMessageCompanion), listIsEnabledMessageCompanion);
        int i2 = WakelockPlusApi + 107;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return pair;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.commonsui.calendar.component.domain.CalendarViewInteractor
    public final Pair<Integer, List<CalendarVO>> ColorUtilsCompanion(Date p0, Date p1, List<? extends Date> p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i2 = WakelockPlusApi + 41;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        for (Object obj : p2) {
            int i4 = ToggleMessageCompanion + 1;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            Integer numValueOf = Integer.valueOf(IsEnabledMessageCompanion((Date) obj));
            Object obj2 = linkedHashMap.get(numValueOf);
            if (obj2 == null) {
                obj2 = (List) new ArrayList();
                linkedHashMap.put(numValueOf, obj2);
            }
            ((List) obj2).add(obj);
        }
        if (Build.VERSION.SDK_INT >= 24) {
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                ColorUtilsCompanion((List<? extends Date>) ((Map.Entry) it.next()).getValue(), arrayList, p0, p1);
            }
        } else {
            Iterator it2 = linkedHashMap.entrySet().iterator();
            int i6 = WakelockPlusApi + 55;
            ToggleMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            while (it2.hasNext()) {
                ColorUtilsCompanion((List<? extends Date>) ((Map.Entry) it2.next()).getValue(), arrayList, p0, p1);
            }
        }
        return new Pair<>(Integer.valueOf(IsEnabledMessageCompanion(p0, arrayList)), arrayList);
    }

    private final int IsEnabledMessageCompanion(Date p0, List<CalendarVO> p1) {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = p1.iterator();
        while (it.hasNext()) {
            int i2 = ToggleMessageCompanion + 115;
            WakelockPlusApi = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.areEqual(((CalendarVO) it.next()).getMonth(), this.ColorUtils.format(p0));
                throw null;
            }
            Object next = it.next();
            CalendarVO calendarVO = (CalendarVO) next;
            if (Intrinsics.areEqual(calendarVO.getMonth(), this.ColorUtils.format(p0)) && Intrinsics.areEqual(calendarVO.getYear(), this.ColorUtilsCompanion.format(p0))) {
                arrayList.add(next);
                int i3 = ToggleMessageCompanion + 81;
                WakelockPlusApi = i3 % 128;
                int i4 = i3 % 2;
            }
        }
        return CollectionsKt.indexOf((List<? extends Object>) p1, CollectionsKt.firstOrNull((List) arrayList));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0060 A[PHI: r3 r5
      0x0060: PHI (r3v15 java.lang.Object) = (r3v11 java.lang.Object), (r3v16 java.lang.Object) binds: [B:11:0x005e, B:8:0x0048] A[DONT_GENERATE, DONT_INLINE]
      0x0060: PHI (r5v3 java.lang.Integer) = (r5v2 java.lang.Integer), (r5v7 java.lang.Integer) binds: [B:11:0x005e, B:8:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.util.List<br.com.xpinc.stock.commonsui.calendar.component.data.model.CalendarVO> ColorUtils(java.util.List<? extends java.util.Date> r15) {
        /*
            Method dump skipped, instruction units count: 283
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.commonsui.calendar.component.domain.CalendarViewInteractorImp.ColorUtils(java.util.List):java.util.List");
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        CalendarViewInteractorImp calendarViewInteractorImp = (CalendarViewInteractorImp) objArr[0];
        List list = (List) objArr[1];
        List<CalendarVO> list2 = (List) objArr[2];
        int i = 2 % 2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        int i2 = ToggleMessageCompanion + 33;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        while (it.hasNext()) {
            int i4 = WakelockPlusApi + 51;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                linkedHashMap.get(Integer.valueOf(((Integer) FlutterError(-1989505001, ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), 1989505002, new Object[]{(Date) it.next()}, ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage())).intValue()));
                throw null;
            }
            Object next = it.next();
            Integer numValueOf = Integer.valueOf(((Integer) FlutterError(-1989505001, ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), 1989505002, new Object[]{(Date) next}, ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage())).intValue());
            Object obj = linkedHashMap.get(numValueOf);
            if (obj == null) {
                obj = (List) new ArrayList();
                linkedHashMap.put(numValueOf, obj);
            }
            ((List) obj).add(next);
        }
        Iterator it2 = linkedHashMap.entrySet().iterator();
        while (it2.hasNext()) {
            calendarViewInteractorImp.ColorUtilsCompanion(list2, (List) ((Map.Entry) it2.next()).getValue());
            int i5 = ToggleMessageCompanion + 19;
            WakelockPlusApi = i5 % 128;
            int i6 = i5 % 2;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x009f A[PHI: r3 r4
      0x009f: PHI (r3v12 java.lang.Object) = (r3v10 java.lang.Object), (r3v13 java.lang.Object) binds: [B:13:0x009d, B:10:0x0067] A[DONT_GENERATE, DONT_INLINE]
      0x009f: PHI (r4v6 java.lang.Integer) = (r4v5 java.lang.Integer), (r4v10 java.lang.Integer) binds: [B:13:0x009d, B:10:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtilsCompanion(java.util.List<? extends java.util.Date> r15, java.util.List<br.com.xpinc.stock.commonsui.calendar.component.data.model.CalendarVO> r16, java.util.Date r17, java.util.Date r18) {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.commonsui.calendar.component.domain.CalendarViewInteractorImp.ColorUtilsCompanion(java.util.List, java.util.List, java.util.Date, java.util.Date):void");
    }

    private final void ColorUtilsCompanion(List<CalendarVO> p0, List<? extends Date> p1) {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(ColorUtils(p1.get(0)));
        List<? extends Date> list = p1;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (!(!it.hasNext())) {
            int i2 = ToggleMessageCompanion + 37;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            Date date = (Date) it.next();
            SimpleDateFormat simpleDateFormat = this.FlutterError;
            Calendar calendar = Calendar.getInstance();
            calendar.set(5, calendar.get(5) - 1);
            Unit unit = Unit.INSTANCE;
            arrayList2.add(ColorUtils(simpleDateFormat, date, date.after(calendar.getTime())));
        }
        arrayList.addAll(arrayList2);
        p0.add(new CalendarVO(this.ColorUtils.format(Long.valueOf(p1.get(0).getTime())), this.ColorUtilsCompanion.format(Long.valueOf(p1.get(0).getTime())), null, null, null, 28, null));
        p0.add(new CalendarVO(null, null, arrayList, null, null, 27, null));
        int i4 = WakelockPlusApi + 75;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 60 / 0;
        }
    }

    private final void FlutterError(List<CalendarVO> p0, List<? extends Date> p1, Date p2, Date p3) {
        long time;
        Date dateColorUtils;
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList();
        List<DayVO> listColorUtils = ColorUtils(p1.get(0));
        arrayList.addAll(listColorUtils);
        List<? extends Date> list = p1;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Date date : list) {
            SimpleDateFormat simpleDateFormat = this.FlutterError;
            Calendar calendar = Calendar.getInstance();
            calendar.set(5, calendar.get(5) - 1);
            Unit unit = Unit.INSTANCE;
            arrayList2.add(ColorUtils(simpleDateFormat, date, date.after(calendar.getTime())));
            int i2 = ToggleMessageCompanion + 19;
            WakelockPlusApi = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 3 % 4;
            }
        }
        arrayList.addAll(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        Date dateColorUtils2 = DateExtensionsKt.ColorUtils(p2);
        long time2 = 0;
        if (dateColorUtils2 != null) {
            int i4 = ToggleMessageCompanion + 27;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            time = dateColorUtils2.getTime();
        } else {
            time = 0;
        }
        Date dateColorUtils3 = DateExtensionsKt.ColorUtils(p3);
        if (dateColorUtils3 != null) {
            int i6 = WakelockPlusApi + 75;
            ToggleMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            time2 = dateColorUtils3.getTime();
            int i8 = ToggleMessageCompanion + 57;
            WakelockPlusApi = i8 % 128;
            int i9 = i8 % 2;
        }
        int i10 = 0;
        for (Object obj : list) {
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Date date2 = (Date) obj;
            Date dateColorUtils4 = DateExtensionsKt.ColorUtils(date2);
            if ((dateColorUtils4 != null && dateColorUtils4.getTime() == time) || ((dateColorUtils = DateExtensionsKt.ColorUtils(date2)) != null && dateColorUtils.getTime() == time2)) {
                int size = listColorUtils.size() + i10;
                arrayList3.add(Integer.valueOf(size));
                arrayList4.add(Integer.valueOf(size));
            }
            i10++;
        }
        IsEnabledMessage(((Integer) FlutterError(-1989505001, ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), 1989505002, new Object[]{p2}, ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage())).intValue(), ((Integer) FlutterError(-1989505001, ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), 1989505002, new Object[]{p3}, ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage())).intValue(), ((Integer) FlutterError(-1989505001, ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), 1989505002, new Object[]{p1.get(0)}, ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage())).intValue(), IsEnabledMessageCompanion(p2), IsEnabledMessageCompanion(p3), IsEnabledMessageCompanion(p1.get(0)), listColorUtils.size(), arrayList.size(), arrayList3);
        p0.add(new CalendarVO(this.ColorUtils.format(Long.valueOf(p1.get(0).getTime())), this.ColorUtilsCompanion.format(Long.valueOf(p1.get(0).getTime())), null, null, null, 28, null));
        p0.add(new CalendarVO(null, null, arrayList, arrayList4, arrayList3, 3, null));
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0094, code lost:
    
        if (r7 < r6) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void IsEnabledMessage(int r5, int r6, int r7, int r8, int r9, int r10, int r11, int r12, java.util.ArrayList<java.lang.Integer> r13) {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.commonsui.calendar.component.domain.CalendarViewInteractorImp.IsEnabledMessage(int, int, int, int, int, int, int, int, java.util.ArrayList):void");
    }

    private static List<DayVO> ColorUtils(Date p0) {
        int i;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 67;
        ToggleMessageCompanion = i3 % 128;
        int i4 = 0;
        int i5 = 1;
        if (i3 % 2 != 0) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(p0);
            switch (calendar.get(20)) {
                case 1:
                default:
                    int i6 = WakelockPlusApi + 31;
                    ToggleMessageCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    break;
                case 2:
                    i4 = 1;
                    i5 = i4;
                    i4 = 1;
                    break;
                case 3:
                    i4 = 1;
                    i5 = i4;
                    i4 = 2;
                    break;
                case 4:
                    i4 = 1;
                    i = 3;
                    i5 = i4;
                    i4 = i;
                    break;
                case 5:
                    i4 = 1;
                    i = 4;
                    i5 = i4;
                    i4 = i;
                    break;
                case 6:
                    i4 = 1;
                    i = 5;
                    i5 = i4;
                    i4 = i;
                    break;
                case 7:
                    i4 = 1;
                    i = 6;
                    i5 = i4;
                    i4 = i;
                    break;
            }
        } else {
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTime(p0);
            switch (calendar2.get(7)) {
                case 1:
                default:
                    i5 = 0;
                    int i62 = WakelockPlusApi + 31;
                    ToggleMessageCompanion = i62 % 128;
                    int i72 = i62 % 2;
                    break;
                case 2:
                    i5 = i4;
                    i4 = 1;
                    break;
                case 3:
                    i5 = i4;
                    i4 = 2;
                    break;
                case 4:
                    i = 3;
                    i5 = i4;
                    i4 = i;
                    break;
                case 5:
                    i = 4;
                    i5 = i4;
                    i4 = i;
                    break;
                case 6:
                    i = 5;
                    i5 = i4;
                    i4 = i;
                    break;
                case 7:
                    i = 6;
                    i5 = i4;
                    i4 = i;
                    break;
            }
        }
        ArrayList arrayList = new ArrayList();
        int i8 = WakelockPlusApi + 31;
        ToggleMessageCompanion = i8 % 128;
        int i9 = i8 % 2;
        while (i5 < i4) {
            arrayList.add(new DayVO("", false, false, 0L, 8, null));
            i5++;
        }
        return arrayList;
    }

    private static DayVO ColorUtils(SimpleDateFormat p0, Date p1, boolean p2) {
        int i = 2 % 2;
        String str = p0.format(p1);
        Intrinsics.checkNotNullExpressionValue(str, "");
        DayVO dayVO = new DayVO(str, false, p2, p1.getTime());
        int i2 = WakelockPlusApi + 27;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return dayVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        int monthValue;
        Date date = (Date) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 37;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0 ? Build.VERSION.SDK_INT < 26 : Build.VERSION.SDK_INT < 124) {
            monthValue = date.getMonth();
        } else {
            int i3 = ToggleMessageCompanion + 83;
            WakelockPlusApi = i3 % 128;
            if (i3 % 2 == 0) {
                date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate().getMonthValue();
                throw null;
            }
            monthValue = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate().getMonthValue();
        }
        return Integer.valueOf(monthValue);
    }

    private static int IsEnabledMessageCompanion(Date p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 85;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0 ? Build.VERSION.SDK_INT < 26 : Build.VERSION.SDK_INT < 75) {
            return p0.getYear();
        }
        int i3 = WakelockPlusApi + 39;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return p0.toInstant().atZone(ZoneId.systemDefault()).toLocalDate().getYear();
        }
        int i4 = 26 / 0;
        return p0.toInstant().atZone(ZoneId.systemDefault()).toLocalDate().getYear();
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/commonsui/calendar/component/domain/CalendarViewInteractorImp$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.stock.commonsui.calendar.component.domain.CalendarViewInteractor
    public final Pair<List<CalendarVO>, List<Date>> ColorUtilsCompanion(int p0, int p1, int p2, int p3) {
        return (Pair) FlutterError(-1298087366, ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), 1298087368, new Object[]{this, Integer.valueOf(p0), Integer.valueOf(p1), Integer.valueOf(p2), Integer.valueOf(p3)}, ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage());
    }

    private final void IsEnabledMessageCompanion(List<? extends Date> p0, List<CalendarVO> p1) {
        FlutterError(-950890863, ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), 950890863, new Object[]{this, p0, p1}, ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage());
    }

    private static int IsEnabledMessage(Date p0) {
        return ((Integer) FlutterError(-1989505001, ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), 1989505002, new Object[]{p0}, ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage())).intValue();
    }

    public CalendarViewInteractorImp() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    static {
        int i = IsEnabledMessageCompanion + 75;
        ToggleMessage = i % 128;
        int i2 = i % 2;
    }
}
