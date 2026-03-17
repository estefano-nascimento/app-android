package androidx.compose.material3;

import java.text.DateFormat;
import java.text.DateFormatSymbols;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 '2\u00020\u0001:\u0001'B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\n\u0010\n\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u000e\u001a\u00020\u00102\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u0011J\u0017\u0010\u000e\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u0013J\u0017\u0010\u000b\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u000b\u0010\u0015J\u001f\u0010\u000b\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u000b\u0010\u0017J\u0017\u0010\u000b\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\u0018J!\u0010\u000b\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0004\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u000b\u001a\u00020\u00168\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0014\u0010\u001f\u001a\u00020\r8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010!R,\u0010&\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0#0\"8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u001f\u0010$\u001a\u0004\b\u001a\u0010%"}, d2 = {"Landroidx/compose/material3/LegacyCalendarModelImpl;", "Landroidx/compose/material3/CalendarModel;", "Ljava/util/Locale;", "Landroidx/compose/material3/ColorUtilsCompanion;", "p0", "<init>", "(Ljava/util/Locale;)V", "", "", "p1", "p2", "IsEnabledMessageCompanion", "(JLjava/lang/String;Ljava/util/Locale;)Ljava/lang/String;", "Landroidx/compose/material3/CalendarDate;", "ColorUtils", "(J)Landroidx/compose/material3/CalendarDate;", "Landroidx/compose/material3/DateInputFormat;", "(Ljava/util/Locale;)Landroidx/compose/material3/DateInputFormat;", "Landroidx/compose/material3/CalendarMonth;", "(Landroidx/compose/material3/CalendarDate;)Landroidx/compose/material3/CalendarMonth;", "Ljava/util/Calendar;", "(Ljava/util/Calendar;)Landroidx/compose/material3/CalendarMonth;", "", "(II)Landroidx/compose/material3/CalendarMonth;", "(J)Landroidx/compose/material3/CalendarMonth;", "(Ljava/lang/String;Ljava/lang/String;)Landroidx/compose/material3/CalendarDate;", "ColorUtilsCompanion", "(Landroidx/compose/material3/CalendarMonth;I)Landroidx/compose/material3/CalendarMonth;", "toString", "()Ljava/lang/String;", "I", "FlutterError", "()I", "()Landroidx/compose/material3/CalendarDate;", "", "Lkotlin/Pair;", "Ljava/util/List;", "()Ljava/util/List;", "IsEnabledMessage", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LegacyCalendarModelImpl extends CalendarModel {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final List<Pair<String, String>> IsEnabledMessage;
    private final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int IsEnabledMessage = 8;
    private static final TimeZone ColorUtils = TimeZone.getTimeZone("UTC");

    public LegacyCalendarModelImpl(Locale locale) {
        super(locale);
        int firstDayOfWeek = (Calendar.getInstance(locale).getFirstDayOfWeek() + 6) % 7;
        this.IsEnabledMessageCompanion = firstDayOfWeek != 0 ? firstDayOfWeek : 7;
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        String[] weekdays = new DateFormatSymbols(locale).getWeekdays();
        String[] shortWeekdays = new DateFormatSymbols(locale).getShortWeekdays();
        List listDrop = ArraysKt.drop(weekdays, 2);
        int size = listDrop.size();
        for (int i = 0; i < size; i++) {
            listCreateListBuilder.add(new Pair((String) listDrop.get(i), shortWeekdays[i + 2]));
        }
        listCreateListBuilder.add(new Pair(weekdays[1], shortWeekdays[1]));
        this.IsEnabledMessage = CollectionsKt.build(listCreateListBuilder);
    }

    @Override // androidx.compose.material3.CalendarModel
    public final CalendarDate ColorUtils() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        int i = calendar.get(15);
        int i2 = calendar.get(16);
        return new CalendarDate(calendar.get(1), calendar.get(2) + 1, calendar.get(5), calendar.getTimeInMillis() + ((long) (i + i2)));
    }

    @Override // androidx.compose.material3.CalendarModel
    public final DateInputFormat ColorUtils(Locale p0) {
        DateFormat dateInstance = DateFormat.getDateInstance(3, p0);
        Intrinsics.checkNotNull(dateInstance, "");
        return CalendarModelKt.ColorUtilsCompanion(((SimpleDateFormat) dateInstance).toPattern());
    }

    @Override // androidx.compose.material3.CalendarModel
    public final CalendarDate ColorUtils(long p0) {
        Calendar calendar = Calendar.getInstance(ColorUtils);
        calendar.setTimeInMillis(p0);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return new CalendarDate(calendar.get(1), calendar.get(2) + 1, calendar.get(5), calendar.getTimeInMillis());
    }

    @Override // androidx.compose.material3.CalendarModel
    public final CalendarMonth IsEnabledMessageCompanion(long p0) {
        Calendar calendar = Calendar.getInstance(ColorUtils);
        calendar.setTimeInMillis(p0);
        calendar.set(5, 1);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return IsEnabledMessageCompanion(calendar);
    }

    @Override // androidx.compose.material3.CalendarModel
    public final CalendarMonth ColorUtils(CalendarDate p0) {
        return IsEnabledMessageCompanion(p0.getFlutterError(), p0.getIsEnabledMessage());
    }

    @Override // androidx.compose.material3.CalendarModel
    public final CalendarMonth IsEnabledMessageCompanion(int p0, int p1) {
        Calendar calendar = Calendar.getInstance(ColorUtils);
        calendar.clear();
        calendar.set(1, p0);
        calendar.set(2, p1 - 1);
        calendar.set(5, 1);
        return IsEnabledMessageCompanion(calendar);
    }

    @Override // androidx.compose.material3.CalendarModel
    public final CalendarMonth ColorUtilsCompanion(CalendarMonth p0, int p1) {
        if (p1 <= 0) {
            return p0;
        }
        Calendar calendar = Calendar.getInstance(ColorUtils);
        calendar.setTimeInMillis(p0.getIsEnabledMessageCompanion());
        calendar.add(2, p1);
        return IsEnabledMessageCompanion(calendar);
    }

    @Override // androidx.compose.material3.CalendarModel
    public final String IsEnabledMessageCompanion(long p0, String p1, Locale p2) {
        return Companion.IsEnabledMessageCompanion(p0, p1, p2, IsEnabledMessageCompanion());
    }

    @Override // androidx.compose.material3.CalendarModel
    public final CalendarDate IsEnabledMessageCompanion(String p0, String p1) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(p1);
        TimeZone timeZone = ColorUtils;
        simpleDateFormat.setTimeZone(timeZone);
        simpleDateFormat.setLenient(false);
        try {
            Date date = simpleDateFormat.parse(p0);
            if (date == null) {
                return null;
            }
            Calendar calendar = Calendar.getInstance(timeZone);
            calendar.setTime(date);
            return new CalendarDate(calendar.get(1), calendar.get(2) + 1, calendar.get(5), calendar.getTimeInMillis());
        } catch (ParseException unused) {
            return null;
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\u0010\n\u001a\u00060\bj\u0002`\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\r\u001a\u00020\u000f8\u0001X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Landroidx/compose/material3/LegacyCalendarModelImpl$Companion;", "", "<init>", "()V", "", "p0", "", "p1", "Ljava/util/Locale;", "Landroidx/compose/material3/ColorUtilsCompanion;", "p2", "", "p3", "IsEnabledMessageCompanion", "(JLjava/lang/String;Ljava/util/Locale;Ljava/util/Map;)Ljava/lang/String;", "Ljava/util/TimeZone;", "ColorUtils", "Ljava/util/TimeZone;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static String IsEnabledMessageCompanion(long p0, String p1, Locale p2, Map<String, Object> p3) {
            StringBuilder sb = new StringBuilder();
            sb.append(p1);
            sb.append(p2.toLanguageTag());
            String string = sb.toString();
            Object obj = p3.get(string);
            Object obj2 = obj;
            if (obj == null) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(p1, p2);
                Companion companion = LegacyCalendarModelImpl.INSTANCE;
                simpleDateFormat.setTimeZone(LegacyCalendarModelImpl.ColorUtils);
                p3.put(string, simpleDateFormat);
                obj2 = simpleDateFormat;
            }
            Calendar calendar = Calendar.getInstance(LegacyCalendarModelImpl.ColorUtils);
            calendar.setTimeInMillis(p0);
            return ((SimpleDateFormat) obj2).format(Long.valueOf(calendar.getTimeInMillis()));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final CalendarMonth IsEnabledMessageCompanion(Calendar p0) {
        int i = (p0.get(7) + 6) % 7;
        int isEnabledMessageCompanion = (i != 0 ? i : 7) - getIsEnabledMessageCompanion();
        if (isEnabledMessageCompanion < 0) {
            isEnabledMessageCompanion += 7;
        }
        return new CalendarMonth(p0.get(1), p0.get(2) + 1, p0.getActualMaximum(5), isEnabledMessageCompanion, p0.getTimeInMillis());
    }

    public final String toString() {
        return "LegacyCalendarModel";
    }

    @Override // androidx.compose.material3.CalendarModel
    public final List<Pair<String, String>> ColorUtilsCompanion() {
        return this.IsEnabledMessage;
    }

    @Override // androidx.compose.material3.CalendarModel
    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final int getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
