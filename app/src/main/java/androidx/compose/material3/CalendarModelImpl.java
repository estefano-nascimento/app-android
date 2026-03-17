package androidx.compose.material3;

import androidx.compose.ui.graphics.Api26Bitmap$$ExternalSyntheticApiModelOutline0;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.chrono.Chronology;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.DateTimeParseException;
import java.time.format.DecimalStyle;
import java.time.format.FormatStyle;
import java.time.format.TextStyle;
import java.time.temporal.WeekFields;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 (2\u00020\u0001:\u0001(B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\n\u0010\n\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u000e\u001a\u00020\u00102\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u0011J\u0017\u0010\u000e\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u000b\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u000b\u0010\u0018J\u0017\u0010\u000b\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\u0019J!\u0010\u000b\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0004\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u000b\u001a\u00020\u00178\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001f\u001a\u0004\b \u0010!R\u0014\u0010#\u001a\u00020\r8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\"R,\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0%0$8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b#\u0010&\u001a\u0004\b\u001b\u0010'"}, d2 = {"Landroidx/compose/material3/CalendarModelImpl;", "Landroidx/compose/material3/CalendarModel;", "Ljava/util/Locale;", "Landroidx/compose/material3/ColorUtilsCompanion;", "p0", "<init>", "(Ljava/util/Locale;)V", "", "", "p1", "p2", "IsEnabledMessageCompanion", "(JLjava/lang/String;Ljava/util/Locale;)Ljava/lang/String;", "Landroidx/compose/material3/CalendarDate;", "ColorUtils", "(J)Landroidx/compose/material3/CalendarDate;", "Landroidx/compose/material3/DateInputFormat;", "(Ljava/util/Locale;)Landroidx/compose/material3/DateInputFormat;", "Landroidx/compose/material3/CalendarMonth;", "(Landroidx/compose/material3/CalendarDate;)Landroidx/compose/material3/CalendarMonth;", "Ljava/time/LocalDate;", "cY_", "(Ljava/time/LocalDate;)Landroidx/compose/material3/CalendarMonth;", "", "(II)Landroidx/compose/material3/CalendarMonth;", "(J)Landroidx/compose/material3/CalendarMonth;", "(Ljava/lang/String;Ljava/lang/String;)Landroidx/compose/material3/CalendarDate;", "ColorUtilsCompanion", "(Landroidx/compose/material3/CalendarMonth;I)Landroidx/compose/material3/CalendarMonth;", "toString", "()Ljava/lang/String;", "I", "FlutterError", "()I", "()Landroidx/compose/material3/CalendarDate;", "IsEnabledMessage", "", "Lkotlin/Pair;", "Ljava/util/List;", "()Ljava/util/List;", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CalendarModelImpl extends CalendarModel {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final List<Pair<String, String>> ColorUtils;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int IsEnabledMessageCompanion = 8;
    private static final ZoneId ColorUtilsCompanion = ZoneId.of("UTC");

    public CalendarModelImpl(Locale locale) {
        super(locale);
        this.IsEnabledMessageCompanion = WeekFields.of(locale).getFirstDayOfWeek().getValue();
        DayOfWeek[] dayOfWeekArrValues = DayOfWeek.values();
        ArrayList arrayList = new ArrayList(dayOfWeekArrValues.length);
        for (DayOfWeek dayOfWeek : dayOfWeekArrValues) {
            arrayList.add(TuplesKt.to(dayOfWeek.getDisplayName(TextStyle.FULL, locale), dayOfWeek.getDisplayName(TextStyle.NARROW, locale)));
        }
        this.ColorUtils = arrayList;
    }

    @Override // androidx.compose.material3.CalendarModel
    public final CalendarDate ColorUtils() {
        LocalDate localDateNow = LocalDate.now();
        return new CalendarDate(localDateNow.getYear(), localDateNow.getMonthValue(), localDateNow.getDayOfMonth(), localDateNow.atTime(LocalTime.MIDNIGHT).atZone(ColorUtilsCompanion).toInstant().toEpochMilli());
    }

    @Override // androidx.compose.material3.CalendarModel
    public final DateInputFormat ColorUtils(Locale p0) {
        return CalendarModelKt.ColorUtilsCompanion(DateTimeFormatterBuilder.getLocalizedDateTimePattern(FormatStyle.SHORT, null, Chronology.ofLocale(p0), p0));
    }

    @Override // androidx.compose.material3.CalendarModel
    public final CalendarDate ColorUtils(long p0) {
        LocalDate localDate = Instant.ofEpochMilli(p0).atZone(ColorUtilsCompanion).toLocalDate();
        return new CalendarDate(localDate.getYear(), localDate.getMonthValue(), localDate.getDayOfMonth(), 1000 * localDate.atStartOfDay().toEpochSecond(ZoneOffset.UTC));
    }

    @Override // androidx.compose.material3.CalendarModel
    public final CalendarMonth IsEnabledMessageCompanion(long p0) {
        return cY_(Instant.ofEpochMilli(p0).atZone(ColorUtilsCompanion).withDayOfMonth(1).toLocalDate());
    }

    @Override // androidx.compose.material3.CalendarModel
    public final CalendarMonth ColorUtils(CalendarDate p0) {
        return cY_(LocalDate.of(p0.getFlutterError(), p0.getIsEnabledMessage(), 1));
    }

    @Override // androidx.compose.material3.CalendarModel
    public final CalendarMonth IsEnabledMessageCompanion(int p0, int p1) {
        return cY_(LocalDate.of(p0, p1, 1));
    }

    @Override // androidx.compose.material3.CalendarModel
    public final String IsEnabledMessageCompanion(long p0, String p1, Locale p2) {
        return Companion.FlutterError(p0, p1, p2, IsEnabledMessageCompanion());
    }

    @Override // androidx.compose.material3.CalendarModel
    public final CalendarDate IsEnabledMessageCompanion(String p0, String p1) {
        try {
            LocalDate localDate = LocalDate.parse(p0, DateTimeFormatter.ofPattern(p1));
            return new CalendarDate(localDate.getYear(), localDate.getMonth().getValue(), localDate.getDayOfMonth(), localDate.atTime(LocalTime.MIDNIGHT).atZone(ColorUtilsCompanion).toInstant().toEpochMilli());
        } catch (DateTimeParseException unused) {
            return null;
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\u0010\n\u001a\u00060\bj\u0002`\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8\u0001X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Landroidx/compose/material3/CalendarModelImpl$Companion;", "", "<init>", "()V", "", "p0", "", "p1", "Ljava/util/Locale;", "Landroidx/compose/material3/ColorUtilsCompanion;", "p2", "", "p3", "FlutterError", "(JLjava/lang/String;Ljava/util/Locale;Ljava/util/Map;)Ljava/lang/String;", "Ljava/time/ZoneId;", "ColorUtilsCompanion", "Ljava/time/ZoneId;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static String FlutterError(long p0, String p1, Locale p2, Map<String, Object> p3) {
            StringBuilder sb = new StringBuilder("P:");
            sb.append(p1);
            sb.append(p2.toLanguageTag());
            String string = sb.toString();
            Object objWithDecimalStyle = p3.get(string);
            if (objWithDecimalStyle == null) {
                objWithDecimalStyle = DateTimeFormatter.ofPattern(p1, p2).withDecimalStyle(DecimalStyle.of(p2));
                p3.put(string, objWithDecimalStyle);
            }
            Intrinsics.checkNotNull(objWithDecimalStyle, "");
            return Instant.ofEpochMilli(p0).atZone(CalendarModelImpl.ColorUtilsCompanion).toLocalDate().format(Api26Bitmap$$ExternalSyntheticApiModelOutline0.dK_(objWithDecimalStyle));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final CalendarMonth cY_(LocalDate p0) {
        int value = p0.getDayOfWeek().getValue() - getIsEnabledMessageCompanion();
        if (value < 0) {
            value += 7;
        }
        return new CalendarMonth(p0.getYear(), p0.getMonthValue(), p0.lengthOfMonth(), value, p0.atTime(LocalTime.MIDNIGHT).atZone(ColorUtilsCompanion).toInstant().toEpochMilli());
    }

    @Override // androidx.compose.material3.CalendarModel
    public final CalendarMonth ColorUtilsCompanion(CalendarMonth p0, int p1) {
        return p1 <= 0 ? p0 : cY_(Instant.ofEpochMilli(p0.getIsEnabledMessageCompanion()).atZone(ColorUtilsCompanion).toLocalDate().plusMonths(p1));
    }

    public final String toString() {
        return "CalendarModel";
    }

    @Override // androidx.compose.material3.CalendarModel
    public final List<Pair<String, String>> ColorUtilsCompanion() {
        return this.ColorUtils;
    }

    @Override // androidx.compose.material3.CalendarModel
    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final int getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
