package kotlin.time;

import io.flutter.plugin.editing.SpellCheckPlugin;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.Iterator;
import kotlin.Deprecated;
import kotlin.DeprecatedSinceKotlin;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b%\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u000b\u0010\t\u001a\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\r\u0010\t\u001a\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u000f\u0010\t\u001a\u0017\u0010\u0010\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0010\u0010\t\u001a\u0017\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0011\u0010\t\u001a\u001f\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a0\u0010\u001e\u001a\u00020\u0002*\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00022\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00140\u001bH\u0082\b¢\u0006\u0004\b\u001e\u0010\u001f\u001a0\u0010 \u001a\u00020\u0012*\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00022\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00140\u001bH\u0082\b¢\u0006\u0004\b \u0010!\u001a\u001c\u0010&\u001a\u00020\u0004*\u00020\"2\u0006\u0010#\u001a\u00020\u0004H\u0086\n¢\u0006\u0004\b$\u0010%\u001a\u001c\u0010&\u001a\u00020\u0004*\u00020\u00022\u0006\u0010#\u001a\u00020\u0004H\u0086\n¢\u0006\u0004\b'\u0010(\u001a\u0019\u0010+\u001a\u00020\u0004*\u00020\"2\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,\u001a\u0019\u0010+\u001a\u00020\u0004*\u00020\u00022\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010-\u001a\u0019\u0010+\u001a\u00020\u0004*\u00020\u00002\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010.\"\u0014\u0010/\u001a\u00020\u00008\u0000X\u0080T¢\u0006\u0006\n\u0004\b/\u00100\"\u0014\u00101\u001a\u00020\u00008\u0000X\u0080T¢\u0006\u0006\n\u0004\b1\u00100\"\u0014\u00102\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b2\u00100\"\u0014\u00103\u001a\u00020\u00028\u0000X\u0080T¢\u0006\u0006\n\u0004\b3\u00104\"\u001e\u00109\u001a\u00020\u0004*\u00020\"8GX\u0087\u0004¢\u0006\f\u0012\u0004\b7\u00108\u001a\u0004\b5\u00106\"\u001e\u00109\u001a\u00020\u0004*\u00020\u00028GX\u0087\u0004¢\u0006\f\u0012\u0004\b7\u0010;\u001a\u0004\b5\u0010:\"\u001e\u00109\u001a\u00020\u0004*\u00020\u00008GX\u0087\u0004¢\u0006\f\u0012\u0004\b7\u0010<\u001a\u0004\b5\u0010\t\"\u001e\u0010?\u001a\u00020\u0004*\u00020\"8GX\u0087\u0004¢\u0006\f\u0012\u0004\b>\u00108\u001a\u0004\b=\u00106\"\u001e\u0010?\u001a\u00020\u0004*\u00020\u00028GX\u0087\u0004¢\u0006\f\u0012\u0004\b>\u0010;\u001a\u0004\b=\u0010:\"\u001e\u0010?\u001a\u00020\u0004*\u00020\u00008GX\u0087\u0004¢\u0006\f\u0012\u0004\b>\u0010<\u001a\u0004\b=\u0010\t\"\u001e\u0010B\u001a\u00020\u0004*\u00020\"8GX\u0087\u0004¢\u0006\f\u0012\u0004\bA\u00108\u001a\u0004\b@\u00106\"\u001e\u0010B\u001a\u00020\u0004*\u00020\u00028GX\u0087\u0004¢\u0006\f\u0012\u0004\bA\u0010;\u001a\u0004\b@\u0010:\"\u001e\u0010B\u001a\u00020\u0004*\u00020\u00008GX\u0087\u0004¢\u0006\f\u0012\u0004\bA\u0010<\u001a\u0004\b@\u0010\t\"\u001e\u0010E\u001a\u00020\u0004*\u00020\"8GX\u0087\u0004¢\u0006\f\u0012\u0004\bD\u00108\u001a\u0004\bC\u00106\"\u001e\u0010E\u001a\u00020\u0004*\u00020\u00028GX\u0087\u0004¢\u0006\f\u0012\u0004\bD\u0010;\u001a\u0004\bC\u0010:\"\u001e\u0010E\u001a\u00020\u0004*\u00020\u00008GX\u0087\u0004¢\u0006\f\u0012\u0004\bD\u0010<\u001a\u0004\bC\u0010\t\"\u001e\u0010H\u001a\u00020\u0004*\u00020\"8GX\u0087\u0004¢\u0006\f\u0012\u0004\bG\u00108\u001a\u0004\bF\u00106\"\u001e\u0010H\u001a\u00020\u0004*\u00020\u00028GX\u0087\u0004¢\u0006\f\u0012\u0004\bG\u0010;\u001a\u0004\bF\u0010:\"\u001e\u0010H\u001a\u00020\u0004*\u00020\u00008GX\u0087\u0004¢\u0006\f\u0012\u0004\bG\u0010<\u001a\u0004\bF\u0010\t\"\u001e\u0010K\u001a\u00020\u0004*\u00020\"8GX\u0087\u0004¢\u0006\f\u0012\u0004\bJ\u00108\u001a\u0004\bI\u00106\"\u001e\u0010K\u001a\u00020\u0004*\u00020\u00028GX\u0087\u0004¢\u0006\f\u0012\u0004\bJ\u0010;\u001a\u0004\bI\u0010:\"\u001e\u0010K\u001a\u00020\u0004*\u00020\u00008GX\u0087\u0004¢\u0006\f\u0012\u0004\bJ\u0010<\u001a\u0004\bI\u0010\t\"\u001e\u0010N\u001a\u00020\u0004*\u00020\"8GX\u0087\u0004¢\u0006\f\u0012\u0004\bM\u00108\u001a\u0004\bL\u00106\"\u001e\u0010N\u001a\u00020\u0004*\u00020\u00028GX\u0087\u0004¢\u0006\f\u0012\u0004\bM\u0010;\u001a\u0004\bL\u0010:\"\u001e\u0010N\u001a\u00020\u0004*\u00020\u00008GX\u0087\u0004¢\u0006\f\u0012\u0004\bM\u0010<\u001a\u0004\bL\u0010\t"}, d2 = {"", "normalValue", "", "unitDiscriminator", "Lkotlin/time/Duration;", "durationOf", "(JI)J", "normalMillis", "durationOfMillis", "(J)J", "millis", "durationOfMillisNormalized", "normalNanos", "durationOfNanos", "nanos", "durationOfNanosNormalized", "millisToNanos", "nanosToMillis", "", "value", "", "strictIso", "parseDuration", "(Ljava/lang/String;Z)J", "parseOverLongIsoComponent", "(Ljava/lang/String;)J", SpellCheckPlugin.START_INDEX_KEY, "Lkotlin/Function1;", "", "predicate", "skipWhile", "(Ljava/lang/String;ILkotlin/jvm/functions/Function1;)I", "substringWhile", "(Ljava/lang/String;ILkotlin/jvm/functions/Function1;)Ljava/lang/String;", "", "duration", "times-kIfJnKk", "(DJ)J", "times", "times-mvk6XK0", "(IJ)J", "Lkotlin/time/DurationUnit;", "unit", "toDuration", "(DLkotlin/time/DurationUnit;)J", "(ILkotlin/time/DurationUnit;)J", "(JLkotlin/time/DurationUnit;)J", "MAX_MILLIS", "J", "MAX_NANOS", "MAX_NANOS_IN_MILLIS", "NANOS_IN_MILLIS", "I", "getDays", "(D)J", "getDays$annotations", "(D)V", "days", "(I)J", "(I)V", "(J)V", "getHours", "getHours$annotations", "hours", "getMicroseconds", "getMicroseconds$annotations", "microseconds", "getMilliseconds", "getMilliseconds$annotations", Constants.MILLISECONDS, "getMinutes", "getMinutes$annotations", "minutes", "getNanoseconds", "getNanoseconds$annotations", "nanoseconds", "getSeconds", "getSeconds$annotations", "seconds"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class DurationKt {
    public static final long MAX_MILLIS = 4611686018427387903L;
    public static final long MAX_NANOS = 4611686018426999999L;
    private static final long MAX_NANOS_IN_MILLIS = 4611686018426L;
    public static final int NANOS_IN_MILLIS = 1000000;

    @Deprecated(message = "Use 'Double.days' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.days", imports = {"kotlin.time.Duration.Companion.days"}))
    @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getDays$annotations(double d) {
    }

    @Deprecated(message = "Use 'Int.days' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.days", imports = {"kotlin.time.Duration.Companion.days"}))
    @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getDays$annotations(int i) {
    }

    @Deprecated(message = "Use 'Long.days' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.days", imports = {"kotlin.time.Duration.Companion.days"}))
    @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getDays$annotations(long j) {
    }

    @Deprecated(message = "Use 'Double.hours' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.hours", imports = {"kotlin.time.Duration.Companion.hours"}))
    @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getHours$annotations(double d) {
    }

    @Deprecated(message = "Use 'Int.hours' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.hours", imports = {"kotlin.time.Duration.Companion.hours"}))
    @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getHours$annotations(int i) {
    }

    @Deprecated(message = "Use 'Long.hours' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.hours", imports = {"kotlin.time.Duration.Companion.hours"}))
    @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getHours$annotations(long j) {
    }

    @Deprecated(message = "Use 'Double.microseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.microseconds", imports = {"kotlin.time.Duration.Companion.microseconds"}))
    @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getMicroseconds$annotations(double d) {
    }

    @Deprecated(message = "Use 'Int.microseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.microseconds", imports = {"kotlin.time.Duration.Companion.microseconds"}))
    @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getMicroseconds$annotations(int i) {
    }

    @Deprecated(message = "Use 'Long.microseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.microseconds", imports = {"kotlin.time.Duration.Companion.microseconds"}))
    @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getMicroseconds$annotations(long j) {
    }

    @Deprecated(message = "Use 'Double.milliseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.milliseconds", imports = {"kotlin.time.Duration.Companion.milliseconds"}))
    @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getMilliseconds$annotations(double d) {
    }

    @Deprecated(message = "Use 'Int.milliseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.milliseconds", imports = {"kotlin.time.Duration.Companion.milliseconds"}))
    @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getMilliseconds$annotations(int i) {
    }

    @Deprecated(message = "Use 'Long.milliseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.milliseconds", imports = {"kotlin.time.Duration.Companion.milliseconds"}))
    @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getMilliseconds$annotations(long j) {
    }

    @Deprecated(message = "Use 'Double.minutes' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.minutes", imports = {"kotlin.time.Duration.Companion.minutes"}))
    @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getMinutes$annotations(double d) {
    }

    @Deprecated(message = "Use 'Int.minutes' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.minutes", imports = {"kotlin.time.Duration.Companion.minutes"}))
    @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getMinutes$annotations(int i) {
    }

    @Deprecated(message = "Use 'Long.minutes' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.minutes", imports = {"kotlin.time.Duration.Companion.minutes"}))
    @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getMinutes$annotations(long j) {
    }

    @Deprecated(message = "Use 'Double.nanoseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.nanoseconds", imports = {"kotlin.time.Duration.Companion.nanoseconds"}))
    @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getNanoseconds$annotations(double d) {
    }

    @Deprecated(message = "Use 'Int.nanoseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.nanoseconds", imports = {"kotlin.time.Duration.Companion.nanoseconds"}))
    @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getNanoseconds$annotations(int i) {
    }

    @Deprecated(message = "Use 'Long.nanoseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.nanoseconds", imports = {"kotlin.time.Duration.Companion.nanoseconds"}))
    @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getNanoseconds$annotations(long j) {
    }

    @Deprecated(message = "Use 'Double.seconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.seconds", imports = {"kotlin.time.Duration.Companion.seconds"}))
    @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getSeconds$annotations(double d) {
    }

    @Deprecated(message = "Use 'Int.seconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.seconds", imports = {"kotlin.time.Duration.Companion.seconds"}))
    @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getSeconds$annotations(int i) {
    }

    @Deprecated(message = "Use 'Long.seconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "this.seconds", imports = {"kotlin.time.Duration.Companion.seconds"}))
    @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getSeconds$annotations(long j) {
    }

    public static final long millisToNanos(long j) {
        return j * 1000000;
    }

    public static final long toDuration(int i, DurationUnit durationUnit) {
        Intrinsics.checkNotNullParameter(durationUnit, "");
        if (durationUnit.compareTo(DurationUnit.SECONDS) <= 0) {
            return durationOfNanos(DurationUnitKt.convertDurationUnitOverflow(i, durationUnit, DurationUnit.NANOSECONDS));
        }
        return toDuration(i, durationUnit);
    }

    public static final long toDuration(long j, DurationUnit durationUnit) {
        Intrinsics.checkNotNullParameter(durationUnit, "");
        long jConvertDurationUnitOverflow = DurationUnitKt.convertDurationUnitOverflow(MAX_NANOS, DurationUnit.NANOSECONDS, durationUnit);
        if ((-jConvertDurationUnitOverflow) <= j && j <= jConvertDurationUnitOverflow) {
            return durationOfNanos(DurationUnitKt.convertDurationUnitOverflow(j, durationUnit, DurationUnit.NANOSECONDS));
        }
        return durationOfMillis(RangesKt.coerceIn(DurationUnitKt.convertDurationUnit(j, durationUnit, DurationUnit.MILLISECONDS), -4611686018427387903L, MAX_MILLIS));
    }

    public static final long toDuration(double d, DurationUnit durationUnit) {
        Intrinsics.checkNotNullParameter(durationUnit, "");
        double dConvertDurationUnit = DurationUnitKt.convertDurationUnit(d, durationUnit, DurationUnit.NANOSECONDS);
        if (!(!Double.isNaN(dConvertDurationUnit))) {
            throw new IllegalArgumentException("Duration value cannot be NaN.".toString());
        }
        long jRoundToLong = MathKt.roundToLong(dConvertDurationUnit);
        if (-4611686018426999999L <= jRoundToLong && jRoundToLong < 4611686018427000000L) {
            return durationOfNanos(jRoundToLong);
        }
        return durationOfMillisNormalized(MathKt.roundToLong(DurationUnitKt.convertDurationUnit(d, durationUnit, DurationUnit.MILLISECONDS)));
    }

    /* JADX INFO: renamed from: times-mvk6XK0 */
    private static final long m3345timesmvk6XK0(int i, long j) {
        return Duration.m3256timesUwyO8pc(j, i);
    }

    /* JADX INFO: renamed from: times-kIfJnKk */
    private static final long m3344timeskIfJnKk(double d, long j) {
        return Duration.m3255timesUwyO8pc(j, d);
    }

    public static final long parseDuration(String str, boolean z) {
        long jM3254plusLRDsOJo;
        char cCharAt;
        char cCharAt2;
        char cCharAt3;
        String str2 = str;
        int length = str.length();
        if (length == 0) {
            throw new IllegalArgumentException("The string is empty");
        }
        long jM3321getZEROUwyO8pc = Duration.INSTANCE.m3321getZEROUwyO8pc();
        char cCharAt4 = str2.charAt(0);
        int length2 = (cCharAt4 == '+' || cCharAt4 == '-') ? 1 : 0;
        boolean z2 = length2 > 0;
        Object obj = null;
        int i = 2;
        boolean z3 = z2 && StringsKt.startsWith$default((CharSequence) str2, '-', false, 2, (Object) null);
        if (length <= length2) {
            throw new IllegalArgumentException("No components");
        }
        char c = '0';
        if (str2.charAt(length2) == 'P') {
            int i2 = length2 + 1;
            if (i2 == length) {
                throw new IllegalArgumentException();
            }
            boolean z4 = false;
            DurationUnit durationUnit = null;
            while (i2 < length) {
                if (str2.charAt(i2) != 'T') {
                    int i3 = i2;
                    while (i3 < str.length() && ((c <= (cCharAt3 = str2.charAt(i3)) && cCharAt3 < ':') || StringsKt.contains$default((CharSequence) "+-.", cCharAt3, false, i, obj))) {
                        i3++;
                        c = '0';
                    }
                    Intrinsics.checkNotNull(str2, "");
                    String strSubstring = str2.substring(i2, i3);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "");
                    String str3 = strSubstring;
                    if (str3.length() == 0) {
                        throw new IllegalArgumentException();
                    }
                    int length3 = i2 + strSubstring.length();
                    String str4 = str2;
                    if (length3 < 0 || length3 >= str4.length()) {
                        StringBuilder sb = new StringBuilder("Missing unit for value ");
                        sb.append(strSubstring);
                        throw new IllegalArgumentException(sb.toString());
                    }
                    char cCharAt5 = str4.charAt(length3);
                    i2 = length3 + 1;
                    DurationUnit durationUnitDurationUnitByIsoChar = DurationUnitKt.durationUnitByIsoChar(cCharAt5, z4);
                    if (durationUnit != null && durationUnit.compareTo(durationUnitDurationUnitByIsoChar) <= 0) {
                        throw new IllegalArgumentException("Unexpected order of duration components");
                    }
                    int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str3, '.', 0, false, 6, (Object) null);
                    if (durationUnitDurationUnitByIsoChar == DurationUnit.SECONDS && iIndexOf$default > 0) {
                        Intrinsics.checkNotNull(strSubstring, "");
                        String strSubstring2 = strSubstring.substring(0, iIndexOf$default);
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "");
                        long jM3254plusLRDsOJo2 = Duration.m3254plusLRDsOJo(jM3321getZEROUwyO8pc, toDuration(parseOverLongIsoComponent(strSubstring2), durationUnitDurationUnitByIsoChar));
                        Intrinsics.checkNotNull(strSubstring, "");
                        String strSubstring3 = strSubstring.substring(iIndexOf$default);
                        Intrinsics.checkNotNullExpressionValue(strSubstring3, "");
                        jM3321getZEROUwyO8pc = Duration.m3254plusLRDsOJo(jM3254plusLRDsOJo2, toDuration(Double.parseDouble(strSubstring3), durationUnitDurationUnitByIsoChar));
                    } else {
                        jM3321getZEROUwyO8pc = Duration.m3254plusLRDsOJo(jM3321getZEROUwyO8pc, toDuration(parseOverLongIsoComponent(strSubstring), durationUnitDurationUnitByIsoChar));
                    }
                    durationUnit = durationUnitDurationUnitByIsoChar;
                    c = '0';
                    obj = null;
                    i = 2;
                } else {
                    if (z4 || (i2 = i2 + 1) == length) {
                        throw new IllegalArgumentException();
                    }
                    z4 = true;
                }
            }
        } else {
            if (z) {
                throw new IllegalArgumentException();
            }
            String str5 = "";
            if (StringsKt.regionMatches(str, length2, "Infinity", 0, Math.max(length - length2, 8), true)) {
                jM3321getZEROUwyO8pc = Duration.INSTANCE.m3319getINFINITEUwyO8pc();
            } else {
                boolean z5 = !z2;
                if (z2) {
                    if (str2.charAt(1) == '(' && StringsKt.last(str2) == ')') {
                        length--;
                        if (2 == length) {
                            throw new IllegalArgumentException("No components");
                        }
                        length2 = 2;
                        z5 = true;
                    } else {
                        length2 = 1;
                        z5 = false;
                    }
                }
                DurationUnit durationUnit2 = null;
                boolean z6 = false;
                while (length2 < length) {
                    if (z6 && z5) {
                        while (length2 < str.length() && str2.charAt(length2) == ' ') {
                            length2++;
                        }
                    }
                    int i4 = length2;
                    while (i4 < str.length() && (('0' <= (cCharAt2 = str2.charAt(i4)) && cCharAt2 < ':') || cCharAt2 == '.')) {
                        i4++;
                    }
                    String str6 = str5;
                    Intrinsics.checkNotNull(str2, str6);
                    String strSubstring4 = str2.substring(length2, i4);
                    Intrinsics.checkNotNullExpressionValue(strSubstring4, str6);
                    String str7 = strSubstring4;
                    if (str7.length() == 0) {
                        throw new IllegalArgumentException();
                    }
                    int length4 = length2 + strSubstring4.length();
                    int i5 = length4;
                    while (i5 < str.length() && 'a' <= (cCharAt = str2.charAt(i5)) && cCharAt < '{') {
                        i5++;
                    }
                    Intrinsics.checkNotNull(str2, str6);
                    String strSubstring5 = str2.substring(length4, i5);
                    Intrinsics.checkNotNullExpressionValue(strSubstring5, str6);
                    length2 = length4 + strSubstring5.length();
                    DurationUnit durationUnitDurationUnitByShortName = DurationUnitKt.durationUnitByShortName(strSubstring5);
                    if (durationUnit2 != null && durationUnit2.compareTo(durationUnitDurationUnitByShortName) <= 0) {
                        throw new IllegalArgumentException("Unexpected order of duration components");
                    }
                    int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) str7, '.', 0, false, 6, (Object) null);
                    if (iIndexOf$default2 > 0) {
                        Intrinsics.checkNotNull(strSubstring4, str6);
                        String strSubstring6 = strSubstring4.substring(0, iIndexOf$default2);
                        Intrinsics.checkNotNullExpressionValue(strSubstring6, str6);
                        long jM3254plusLRDsOJo3 = Duration.m3254plusLRDsOJo(jM3321getZEROUwyO8pc, toDuration(Long.parseLong(strSubstring6), durationUnitDurationUnitByShortName));
                        Intrinsics.checkNotNull(strSubstring4, str6);
                        String strSubstring7 = strSubstring4.substring(iIndexOf$default2);
                        Intrinsics.checkNotNullExpressionValue(strSubstring7, str6);
                        jM3254plusLRDsOJo = Duration.m3254plusLRDsOJo(jM3254plusLRDsOJo3, toDuration(Double.parseDouble(strSubstring7), durationUnitDurationUnitByShortName));
                        if (length2 < length) {
                            throw new IllegalArgumentException("Fractional component must be last");
                        }
                    } else {
                        jM3254plusLRDsOJo = Duration.m3254plusLRDsOJo(jM3321getZEROUwyO8pc, toDuration(Long.parseLong(strSubstring4), durationUnitDurationUnitByShortName));
                    }
                    jM3321getZEROUwyO8pc = jM3254plusLRDsOJo;
                    str2 = str;
                    z6 = true;
                    str5 = str6;
                    durationUnit2 = durationUnitDurationUnitByShortName;
                }
            }
        }
        return z3 ? Duration.m3271unaryMinusUwyO8pc(jM3321getZEROUwyO8pc) : jM3321getZEROUwyO8pc;
    }

    private static final long parseOverLongIsoComponent(String str) {
        int length = str.length();
        int i = (length <= 0 || !StringsKt.contains$default((CharSequence) "+-", str.charAt(0), false, 2, (Object) null)) ? 0 : 1;
        if (length - i > 16) {
            Iterator<Integer> it = new IntRange(i, StringsKt.getLastIndex(str)).iterator();
            while (it.hasNext()) {
                char cCharAt = str.charAt(((IntIterator) it).nextInt());
                if ('0' > cCharAt || cCharAt >= ':') {
                }
            }
            return str.charAt(0) == '-' ? Long.MIN_VALUE : Long.MAX_VALUE;
        }
        if (StringsKt.startsWith$default(str, "+", false, 2, (Object) null)) {
            str = StringsKt.drop(str, 1);
        }
        return Long.parseLong(str);
    }

    private static final int skipWhile(String str, int i, Function1<? super Character, Boolean> function1) {
        while (i < str.length() && function1.invoke(Character.valueOf(str.charAt(i))).booleanValue()) {
            i++;
        }
        return i;
    }

    public static final long nanosToMillis(long j) {
        return j / 1000000;
    }

    public static final long durationOfNanos(long j) {
        return Duration.m3218constructorimpl(j << 1);
    }

    public static final long durationOfMillis(long j) {
        return Duration.m3218constructorimpl((j << 1) + 1);
    }

    public static final long durationOf(long j, int i) {
        return Duration.m3218constructorimpl((j << 1) + ((long) i));
    }

    public static final long durationOfNanosNormalized(long j) {
        if (-4611686018426999999L <= j && j < 4611686018427000000L) {
            return durationOfNanos(j);
        }
        return durationOfMillis(nanosToMillis(j));
    }

    public static final long durationOfMillisNormalized(long j) {
        if (-4611686018426L <= j && j < 4611686018427L) {
            return durationOfNanos(millisToNanos(j));
        }
        return durationOfMillis(RangesKt.coerceIn(j, -4611686018427387903L, MAX_MILLIS));
    }

    private static final String substringWhile(String str, int i, Function1<? super Character, Boolean> function1) {
        int i2 = i;
        while (i2 < str.length() && function1.invoke(Character.valueOf(str.charAt(i2))).booleanValue()) {
            i2++;
        }
        Intrinsics.checkNotNull(str, "");
        String strSubstring = str.substring(i, i2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "");
        return strSubstring;
    }
}
