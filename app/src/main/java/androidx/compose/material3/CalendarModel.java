package androidx.compose.material3;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b \u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\n\u0010\n\u001a\u00060\u0002j\u0002`\u0003H&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0007H&¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u000e\u001a\u00020\u00102\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H&¢\u0006\u0004\b\u000e\u0010\u0011J\u0017\u0010\u000e\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u0013J\u001f\u0010\u000b\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\u0014H&¢\u0006\u0004\b\u000b\u0010\u0015J\u0017\u0010\u000b\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u0007H&¢\u0006\u0004\b\u000b\u0010\u0016J!\u0010\u000b\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0004\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u0014H&¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u000b\u001a\u00020\u00148'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR&\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u001c8\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001d\u001a\u0004\b\u000b\u0010\u001eR\u0018\u0010\u0018\u001a\u00060\u0002j\u0002`\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001fR\u0014\u0010!\u001a\u00020\r8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010 R&\u0010\u001a\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0#0\"8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010$"}, d2 = {"Landroidx/compose/material3/CalendarModel;", "", "Ljava/util/Locale;", "Landroidx/compose/material3/ColorUtilsCompanion;", "p0", "<init>", "(Ljava/util/Locale;)V", "", "", "p1", "p2", "IsEnabledMessageCompanion", "(JLjava/lang/String;Ljava/util/Locale;)Ljava/lang/String;", "Landroidx/compose/material3/CalendarDate;", "ColorUtils", "(J)Landroidx/compose/material3/CalendarDate;", "Landroidx/compose/material3/DateInputFormat;", "(Ljava/util/Locale;)Landroidx/compose/material3/DateInputFormat;", "Landroidx/compose/material3/CalendarMonth;", "(Landroidx/compose/material3/CalendarDate;)Landroidx/compose/material3/CalendarMonth;", "", "(II)Landroidx/compose/material3/CalendarMonth;", "(J)Landroidx/compose/material3/CalendarMonth;", "(Ljava/lang/String;Ljava/lang/String;)Landroidx/compose/material3/CalendarDate;", "ColorUtilsCompanion", "(Landroidx/compose/material3/CalendarMonth;I)Landroidx/compose/material3/CalendarMonth;", "FlutterError", "()I", "", "Ljava/util/Map;", "()Ljava/util/Map;", "Ljava/util/Locale;", "()Landroidx/compose/material3/CalendarDate;", "IsEnabledMessage", "", "Lkotlin/Pair;", "()Ljava/util/List;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class CalendarModel {
    private final Map<String, Object> ColorUtils = new LinkedHashMap();
    private final Locale ColorUtilsCompanion;

    public abstract CalendarDate ColorUtils();

    public abstract CalendarDate ColorUtils(long p0);

    public abstract CalendarMonth ColorUtils(CalendarDate p0);

    public abstract DateInputFormat ColorUtils(Locale p0);

    public abstract CalendarMonth ColorUtilsCompanion(CalendarMonth p0, int p1);

    public abstract List<Pair<String, String>> ColorUtilsCompanion();

    /* JADX INFO: renamed from: FlutterError */
    public abstract int getIsEnabledMessageCompanion();

    public abstract CalendarDate IsEnabledMessageCompanion(String p0, String p1);

    public abstract CalendarMonth IsEnabledMessageCompanion(int p0, int p1);

    public abstract CalendarMonth IsEnabledMessageCompanion(long p0);

    public abstract String IsEnabledMessageCompanion(long p0, String p1, Locale p2);

    public CalendarModel(Locale locale) {
        this.ColorUtilsCompanion = locale;
    }

    public final Map<String, Object> IsEnabledMessageCompanion() {
        return this.ColorUtils;
    }
}
