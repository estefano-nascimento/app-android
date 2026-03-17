package kotlin.time;

import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.common.primitives.Longs;
import io.flutter.plugins.firebase.analytics.Constants;
import io.ktor.util.date.GMTDateParser;
import kotlin.Deprecated;
import kotlin.DeprecatedSinceKotlin;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b?\b\u0087@\u0018\u0000 §\u00012\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002§\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\n\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0002ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\fH\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0015J\u0018\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001c\u001a\u00020\u00192\b\u0010\u000b\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001f\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\"\u001a\u00020\u0019¢\u0006\u0004\b \u0010!J\u000f\u0010$\u001a\u00020\u0019H\u0002¢\u0006\u0004\b#\u0010!J\u000f\u0010&\u001a\u00020\u0019H\u0002¢\u0006\u0004\b%\u0010!J\r\u0010(\u001a\u00020\u0019¢\u0006\u0004\b'\u0010!J\r\u0010*\u001a\u00020\u0019¢\u0006\u0004\b)\u0010!J\r\u0010,\u001a\u00020\u0019¢\u0006\u0004\b+\u0010!J\u0018\u0010/\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b-\u0010.J\u0018\u00101\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b0\u0010.J\u001b\u00103\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b2\u0010\u0013J\u001b\u00103\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\fH\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b2\u0010\u0015J\u009d\u0001\u0010@\u001a\u00028\u0000\"\u0004\b\u0000\u001042u\u0010=\u001aq\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(8\u0012\u0013\u0012\u00110\f¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(9\u0012\u0013\u0012\u00110\f¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(:\u0012\u0013\u0012\u00110\f¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(;\u0012\u0013\u0012\u00110\f¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(<\u0012\u0004\u0012\u00028\u000005H\u0086\bø\u0001\u0001\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b>\u0010?J\u0088\u0001\u0010@\u001a\u00028\u0000\"\u0004\b\u0000\u001042`\u0010=\u001a\\\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(9\u0012\u0013\u0012\u00110\f¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(:\u0012\u0013\u0012\u00110\f¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(;\u0012\u0013\u0012\u00110\f¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(<\u0012\u0004\u0012\u00028\u00000AH\u0086\bø\u0001\u0001\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b>\u0010BJs\u0010@\u001a\u00028\u0000\"\u0004\b\u0000\u001042K\u0010=\u001aG\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(:\u0012\u0013\u0012\u00110\f¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(;\u0012\u0013\u0012\u00110\f¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(<\u0012\u0004\u0012\u00028\u00000CH\u0086\bø\u0001\u0001\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b>\u0010DJ^\u0010@\u001a\u00028\u0000\"\u0004\b\u0000\u0010426\u0010=\u001a2\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(;\u0012\u0013\u0012\u00110\f¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(<\u0012\u0004\u0012\u00028\u00000EH\u0086\bø\u0001\u0001\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b>\u0010FJ\u0015\u0010K\u001a\u00020\u00102\u0006\u0010H\u001a\u00020G¢\u0006\u0004\bI\u0010JJ\u0015\u0010N\u001a\u00020\f2\u0006\u0010H\u001a\u00020G¢\u0006\u0004\bL\u0010MJ\r\u0010R\u001a\u00020O¢\u0006\u0004\bP\u0010QJ\u0015\u0010U\u001a\u00020\u00022\u0006\u0010H\u001a\u00020G¢\u0006\u0004\bS\u0010TJ\u000f\u0010W\u001a\u00020\u0002H\u0007¢\u0006\u0004\bV\u0010\u0005J\u000f\u0010Y\u001a\u00020\u0002H\u0007¢\u0006\u0004\bX\u0010\u0005J\u000f\u0010[\u001a\u00020OH\u0016¢\u0006\u0004\bZ\u0010QJ\u001f\u0010[\u001a\u00020O2\u0006\u0010H\u001a\u00020G2\b\b\u0002\u0010\\\u001a\u00020\f¢\u0006\u0004\bZ\u0010]J\u001a\u0010_\u001a\u00020\u00002\u0006\u0010H\u001a\u00020GH\u0000ø\u0001\u0000¢\u0006\u0004\b^\u0010TJ\u0013\u0010a\u001a\u00020\u0000H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b`\u0010\u0005J?\u0010k\u001a\u00020h*\u00060bj\u0002`c2\u0006\u0010d\u001a\u00020\f2\u0006\u0010e\u001a\u00020\f2\u0006\u0010f\u001a\u00020\f2\u0006\u0010H\u001a\u00020O2\u0006\u0010g\u001a\u00020\u0019H\u0002¢\u0006\u0004\bi\u0010jR\u0014\u0010m\u001a\u00020\u00008Gø\u0001\u0000¢\u0006\u0006\u001a\u0004\bl\u0010\u0005R\u001a\u0010q\u001a\u00020\f8AX\u0080\u0004¢\u0006\f\u0012\u0004\bo\u0010p\u001a\u0004\bn\u0010\u001eR\u001a\u0010u\u001a\u00020\u00108GX\u0087\u0004¢\u0006\f\u0012\u0004\bt\u0010p\u001a\u0004\br\u0010sR\u001a\u0010x\u001a\u00020\u00108GX\u0087\u0004¢\u0006\f\u0012\u0004\bw\u0010p\u001a\u0004\bv\u0010sR\u001a\u0010{\u001a\u00020\u00108GX\u0087\u0004¢\u0006\f\u0012\u0004\bz\u0010p\u001a\u0004\by\u0010sR\u001a\u0010~\u001a\u00020\u00108GX\u0087\u0004¢\u0006\f\u0012\u0004\b}\u0010p\u001a\u0004\b|\u0010sR\u001c\u0010\u0081\u0001\u001a\u00020\u00108GX\u0087\u0004¢\u0006\r\u0012\u0005\b\u0080\u0001\u0010p\u001a\u0004\b\u007f\u0010sR\u001d\u0010\u0084\u0001\u001a\u00020\u00108GX\u0087\u0004¢\u0006\u000e\u0012\u0005\b\u0083\u0001\u0010p\u001a\u0005\b\u0082\u0001\u0010sR\u001d\u0010\u0087\u0001\u001a\u00020\u00108GX\u0087\u0004¢\u0006\u000e\u0012\u0005\b\u0086\u0001\u0010p\u001a\u0005\b\u0085\u0001\u0010sR\u0013\u0010\u0089\u0001\u001a\u00020\u00028G¢\u0006\u0007\u001a\u0005\b\u0088\u0001\u0010\u0005R\u0013\u0010\u008b\u0001\u001a\u00020\u00028G¢\u0006\u0007\u001a\u0005\b\u008a\u0001\u0010\u0005R\u0013\u0010\u008d\u0001\u001a\u00020\u00028G¢\u0006\u0007\u001a\u0005\b\u008c\u0001\u0010\u0005R\u0013\u0010\u008f\u0001\u001a\u00020\u00028G¢\u0006\u0007\u001a\u0005\b\u008e\u0001\u0010\u0005R\u0013\u0010\u0091\u0001\u001a\u00020\u00028G¢\u0006\u0007\u001a\u0005\b\u0090\u0001\u0010\u0005R\u0013\u0010\u0093\u0001\u001a\u00020\u00028G¢\u0006\u0007\u001a\u0005\b\u0092\u0001\u0010\u0005R\u0013\u0010\u0095\u0001\u001a\u00020\u00028G¢\u0006\u0007\u001a\u0005\b\u0094\u0001\u0010\u0005R\u001d\u0010\u0098\u0001\u001a\u00020\f8AX\u0080\u0004¢\u0006\u000e\u0012\u0005\b\u0097\u0001\u0010p\u001a\u0005\b\u0096\u0001\u0010\u001eR\u001d\u0010\u009b\u0001\u001a\u00020\f8AX\u0080\u0004¢\u0006\u000e\u0012\u0005\b\u009a\u0001\u0010p\u001a\u0005\b\u0099\u0001\u0010\u001eR\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010\u009c\u0001R\u001d\u0010\u009f\u0001\u001a\u00020\f8AX\u0080\u0004¢\u0006\u000e\u0012\u0005\b\u009e\u0001\u0010p\u001a\u0005\b\u009d\u0001\u0010\u001eR\u0017\u0010¢\u0001\u001a\u00020G8CX\u0082\u0004¢\u0006\b\u001a\u0006\b \u0001\u0010¡\u0001R\u0017\u0010¤\u0001\u001a\u00020\f8Ã\u0002X\u0082\u0004¢\u0006\u0007\u001a\u0005\b£\u0001\u0010\u001eR\u0016\u0010¦\u0001\u001a\u00020\u00028CX\u0082\u0004¢\u0006\u0007\u001a\u0005\b¥\u0001\u0010\u0005\u0088\u0001\u0003\u0092\u0001\u00020\u0002\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u009920\u0001"}, d2 = {"Lkotlin/time/Duration;", "", "", "rawValue", "constructor-impl", "(J)J", "thisMillis", "otherNanos", "addValuesMixedRanges-UwyO8pc", "(JJJ)J", "addValuesMixedRanges", "other", "", "compareTo-LRDsOJo", "(JJ)I", "compareTo", "", "scale", "div-UwyO8pc", "(JD)J", TtmlNode.TAG_DIV, "(JI)J", "div-LRDsOJo", "(JJ)D", "", "", "equals-impl", "(JLjava/lang/Object;)Z", "equals", "hashCode-impl", "(J)I", "hashCode", "isFinite-impl", "(J)Z", "isFinite", "isInMillis-impl", "isInMillis", "isInNanos-impl", "isInNanos", "isInfinite-impl", "isInfinite", "isNegative-impl", "isNegative", "isPositive-impl", "isPositive", "minus-LRDsOJo", "(JJ)J", "minus", "plus-LRDsOJo", "plus", "times-UwyO8pc", "times", "T", "Lkotlin/Function5;", "Lkotlin/ParameterName;", "name", "days", "hours", "minutes", "seconds", "nanoseconds", "action", "toComponents-impl", "(JLkotlin/jvm/functions/Function5;)Ljava/lang/Object;", "toComponents", "Lkotlin/Function4;", "(JLkotlin/jvm/functions/Function4;)Ljava/lang/Object;", "Lkotlin/Function3;", "(JLkotlin/jvm/functions/Function3;)Ljava/lang/Object;", "Lkotlin/Function2;", "(JLkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "Lkotlin/time/DurationUnit;", "unit", "toDouble-impl", "(JLkotlin/time/DurationUnit;)D", "toDouble", "toInt-impl", "(JLkotlin/time/DurationUnit;)I", "toInt", "", "toIsoString-impl", "(J)Ljava/lang/String;", "toIsoString", "toLong-impl", "(JLkotlin/time/DurationUnit;)J", "toLong", "toLongMilliseconds-impl", "toLongMilliseconds", "toLongNanoseconds-impl", "toLongNanoseconds", "toString-impl", "toString", "decimals", "(JLkotlin/time/DurationUnit;I)Ljava/lang/String;", "truncateTo-UwyO8pc$kotlin_stdlib", "truncateTo", "unaryMinus-UwyO8pc", "unaryMinus", "Ljava/lang/StringBuilder;", "Lkotlin/text/ColorUtils;", "whole", "fractional", "fractionalSize", "isoZeroes", "", "appendFractional-impl", "(JLjava/lang/StringBuilder;IIILjava/lang/String;Z)V", "appendFractional", "getAbsoluteValue-UwyO8pc", "absoluteValue", "getHoursComponent-impl", "getHoursComponent$annotations", "()V", "hoursComponent", "getInDays-impl", "(J)D", "getInDays$annotations", "inDays", "getInHours-impl", "getInHours$annotations", "inHours", "getInMicroseconds-impl", "getInMicroseconds$annotations", "inMicroseconds", "getInMilliseconds-impl", "getInMilliseconds$annotations", "inMilliseconds", "getInMinutes-impl", "getInMinutes$annotations", "inMinutes", "getInNanoseconds-impl", "getInNanoseconds$annotations", "inNanoseconds", "getInSeconds-impl", "getInSeconds$annotations", "inSeconds", "getInWholeDays-impl", "inWholeDays", "getInWholeHours-impl", "inWholeHours", "getInWholeMicroseconds-impl", "inWholeMicroseconds", "getInWholeMilliseconds-impl", "inWholeMilliseconds", "getInWholeMinutes-impl", "inWholeMinutes", "getInWholeNanoseconds-impl", "inWholeNanoseconds", "getInWholeSeconds-impl", "inWholeSeconds", "getMinutesComponent-impl", "getMinutesComponent$annotations", "minutesComponent", "getNanosecondsComponent-impl", "getNanosecondsComponent$annotations", "nanosecondsComponent", "J", "getSecondsComponent-impl", "getSecondsComponent$annotations", "secondsComponent", "getStorageUnit-impl", "(J)Lkotlin/time/DurationUnit;", "storageUnit", "getUnitDiscriminator-impl", "unitDiscriminator", "getValue-impl", "value", "Companion"}, k = 1, mv = {1, 9, 0}, xi = 48)
@JvmInline
public final class Duration implements Comparable<Duration> {
    private final long rawValue;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final long ZERO = m3218constructorimpl(0);
    private static final long INFINITE = DurationKt.durationOfMillis(DurationKt.MAX_MILLIS);
    private static final long NEG_INFINITE = DurationKt.durationOfMillis(-4611686018427387903L);

    /* JADX INFO: renamed from: equals-impl0 */
    public static final boolean m3223equalsimpl0(long j, long j2) {
        return j == j2;
    }

    public static /* synthetic */ void getHoursComponent$annotations() {
    }

    @Deprecated(message = "Use inWholeDays property instead or convert toDouble(DAYS) if a double value is required.", replaceWith = @ReplaceWith(expression = "toDouble(DurationUnit.DAYS)", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getInDays$annotations() {
    }

    @Deprecated(message = "Use inWholeHours property instead or convert toDouble(HOURS) if a double value is required.", replaceWith = @ReplaceWith(expression = "toDouble(DurationUnit.HOURS)", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getInHours$annotations() {
    }

    @Deprecated(message = "Use inWholeMicroseconds property instead or convert toDouble(MICROSECONDS) if a double value is required.", replaceWith = @ReplaceWith(expression = "toDouble(DurationUnit.MICROSECONDS)", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getInMicroseconds$annotations() {
    }

    @Deprecated(message = "Use inWholeMilliseconds property instead or convert toDouble(MILLISECONDS) if a double value is required.", replaceWith = @ReplaceWith(expression = "toDouble(DurationUnit.MILLISECONDS)", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getInMilliseconds$annotations() {
    }

    @Deprecated(message = "Use inWholeMinutes property instead or convert toDouble(MINUTES) if a double value is required.", replaceWith = @ReplaceWith(expression = "toDouble(DurationUnit.MINUTES)", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getInMinutes$annotations() {
    }

    @Deprecated(message = "Use inWholeNanoseconds property instead or convert toDouble(NANOSECONDS) if a double value is required.", replaceWith = @ReplaceWith(expression = "toDouble(DurationUnit.NANOSECONDS)", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getInNanoseconds$annotations() {
    }

    @Deprecated(message = "Use inWholeSeconds property instead or convert toDouble(SECONDS) if a double value is required.", replaceWith = @ReplaceWith(expression = "toDouble(DurationUnit.SECONDS)", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.5")
    public static /* synthetic */ void getInSeconds$annotations() {
    }

    public static /* synthetic */ void getMinutesComponent$annotations() {
    }

    public static /* synthetic */ void getNanosecondsComponent$annotations() {
    }

    public static /* synthetic */ void getSecondsComponent$annotations() {
    }

    /* JADX INFO: renamed from: getUnitDiscriminator-impl */
    private static final int m3244getUnitDiscriminatorimpl(long j) {
        return ((int) j) & 1;
    }

    /* JADX INFO: renamed from: getValue-impl */
    private static final long m3245getValueimpl(long j) {
        return j >> 1;
    }

    /* JADX INFO: renamed from: isInMillis-impl */
    private static final boolean m3248isInMillisimpl(long j) {
        return (((int) j) & 1) == 1;
    }

    /* JADX INFO: renamed from: isInNanos-impl */
    private static final boolean m3249isInNanosimpl(long j) {
        return (((int) j) & 1) == 0;
    }

    /* JADX INFO: renamed from: isNegative-impl */
    public static final boolean m3251isNegativeimpl(long j) {
        return j < 0;
    }

    /* JADX INFO: renamed from: isPositive-impl */
    public static final boolean m3252isPositiveimpl(long j) {
        return j > 0;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Duration duration) {
        return m3272compareToLRDsOJo(duration.getRawValue());
    }

    private /* synthetic */ Duration(long j) {
        this.rawValue = j;
    }

    /* JADX INFO: renamed from: getStorageUnit-impl */
    private static final DurationUnit m3243getStorageUnitimpl(long j) {
        return m3249isInNanosimpl(j) ? DurationUnit.NANOSECONDS : DurationUnit.MILLISECONDS;
    }

    /* JADX INFO: renamed from: constructor-impl */
    public static long m3218constructorimpl(long j) {
        if (DurationJvmKt.getDurationAssertionsEnabled()) {
            if (m3249isInNanosimpl(j)) {
                long jM3245getValueimpl = m3245getValueimpl(j);
                if (-4611686018426999999L > jM3245getValueimpl || jM3245getValueimpl >= 4611686018427000000L) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(m3245getValueimpl(j));
                    sb.append(" ns is out of nanoseconds range");
                    throw new AssertionError(sb.toString());
                }
            } else {
                long jM3245getValueimpl2 = m3245getValueimpl(j);
                if (-4611686018427387903L > jM3245getValueimpl2 || jM3245getValueimpl2 >= Longs.MAX_POWER_OF_TWO) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(m3245getValueimpl(j));
                    sb2.append(" ms is out of milliseconds range");
                    throw new AssertionError(sb2.toString());
                }
                long jM3245getValueimpl3 = m3245getValueimpl(j);
                if (-4611686018426L <= jM3245getValueimpl3 && jM3245getValueimpl3 < 4611686018427L) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(m3245getValueimpl(j));
                    sb3.append(" ms is denormalized");
                    throw new AssertionError(sb3.toString());
                }
            }
        }
        return j;
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b%\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u000fH\u0007ø\u0001\u0000¢\u0006\u0004\b\f\u0010\u0010J\u001a\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0011H\u0007ø\u0001\u0000¢\u0006\u0004\b\f\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\rJ\u001a\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u000fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0011H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\rJ\u001a\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u000fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0010J\u001a\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0011H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0012J\u001a\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\rJ\u001a\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u000fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0010J\u001a\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0011H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0012J\u001a\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\rJ\u001a\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u000fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u0010J\u001a\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0011H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u0012J\u001a\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\rJ\u001a\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u000fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u0010J\u001a\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0011H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u0012J\u0018\u0010 \u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u001dø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010\"\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u001dø\u0001\u0000¢\u0006\u0004\b!\u0010\u001fJ\u001a\u0010%\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u001dø\u0001\u0000¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u001dø\u0001\u0000¢\u0006\u0004\b&\u0010$J\u001a\u0010)\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b(\u0010\rJ\u001a\u0010)\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u000fH\u0007ø\u0001\u0000¢\u0006\u0004\b(\u0010\u0010J\u001a\u0010)\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0011H\u0007ø\u0001\u0000¢\u0006\u0004\b(\u0010\u0012R\u001d\u0010*\u001a\u00020\u000b8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001d\u0010.\u001a\u00020\u000b8\u0001X\u0081\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b.\u0010+\u001a\u0004\b/\u0010-R\u001d\u00100\u001a\u00020\u000b8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b0\u0010+\u001a\u0004\b1\u0010-R\u001f\u0010\u000e\u001a\u00020\u000b*\u00020\u00048Ç\u0002ø\u0001\u0000¢\u0006\f\u0012\u0004\b3\u00104\u001a\u0004\b2\u0010\rR\u001f\u0010\u000e\u001a\u00020\u000b*\u00020\u000f8Ç\u0002ø\u0001\u0000¢\u0006\f\u0012\u0004\b3\u00105\u001a\u0004\b2\u0010\u0010R\u001f\u0010\u000e\u001a\u00020\u000b*\u00020\u00118Ç\u0002ø\u0001\u0000¢\u0006\f\u0012\u0004\b3\u00106\u001a\u0004\b2\u0010\u0012R\u001f\u0010\u0014\u001a\u00020\u000b*\u00020\u00048Ç\u0002ø\u0001\u0000¢\u0006\f\u0012\u0004\b8\u00104\u001a\u0004\b7\u0010\rR\u001f\u0010\u0014\u001a\u00020\u000b*\u00020\u000f8Ç\u0002ø\u0001\u0000¢\u0006\f\u0012\u0004\b8\u00105\u001a\u0004\b7\u0010\u0010R\u001f\u0010\u0014\u001a\u00020\u000b*\u00020\u00118Ç\u0002ø\u0001\u0000¢\u0006\f\u0012\u0004\b8\u00106\u001a\u0004\b7\u0010\u0012R\u001f\u0010\u0016\u001a\u00020\u000b*\u00020\u00048Ç\u0002ø\u0001\u0000¢\u0006\f\u0012\u0004\b:\u00104\u001a\u0004\b9\u0010\rR\u001f\u0010\u0016\u001a\u00020\u000b*\u00020\u000f8Ç\u0002ø\u0001\u0000¢\u0006\f\u0012\u0004\b:\u00105\u001a\u0004\b9\u0010\u0010R\u001f\u0010\u0016\u001a\u00020\u000b*\u00020\u00118Ç\u0002ø\u0001\u0000¢\u0006\f\u0012\u0004\b:\u00106\u001a\u0004\b9\u0010\u0012R\u001f\u0010\u0018\u001a\u00020\u000b*\u00020\u00048Ç\u0002ø\u0001\u0000¢\u0006\f\u0012\u0004\b<\u00104\u001a\u0004\b;\u0010\rR\u001f\u0010\u0018\u001a\u00020\u000b*\u00020\u000f8Ç\u0002ø\u0001\u0000¢\u0006\f\u0012\u0004\b<\u00105\u001a\u0004\b;\u0010\u0010R\u001f\u0010\u0018\u001a\u00020\u000b*\u00020\u00118Ç\u0002ø\u0001\u0000¢\u0006\f\u0012\u0004\b<\u00106\u001a\u0004\b;\u0010\u0012R\u001f\u0010\u001a\u001a\u00020\u000b*\u00020\u00048Ç\u0002ø\u0001\u0000¢\u0006\f\u0012\u0004\b>\u00104\u001a\u0004\b=\u0010\rR\u001f\u0010\u001a\u001a\u00020\u000b*\u00020\u000f8Ç\u0002ø\u0001\u0000¢\u0006\f\u0012\u0004\b>\u00105\u001a\u0004\b=\u0010\u0010R\u001f\u0010\u001a\u001a\u00020\u000b*\u00020\u00118Ç\u0002ø\u0001\u0000¢\u0006\f\u0012\u0004\b>\u00106\u001a\u0004\b=\u0010\u0012R\u001f\u0010\u001c\u001a\u00020\u000b*\u00020\u00048Ç\u0002ø\u0001\u0000¢\u0006\f\u0012\u0004\b@\u00104\u001a\u0004\b?\u0010\rR\u001f\u0010\u001c\u001a\u00020\u000b*\u00020\u000f8Ç\u0002ø\u0001\u0000¢\u0006\f\u0012\u0004\b@\u00105\u001a\u0004\b?\u0010\u0010R\u001f\u0010\u001c\u001a\u00020\u000b*\u00020\u00118Ç\u0002ø\u0001\u0000¢\u0006\f\u0012\u0004\b@\u00106\u001a\u0004\b?\u0010\u0012R\u001f\u0010)\u001a\u00020\u000b*\u00020\u00048Ç\u0002ø\u0001\u0000¢\u0006\f\u0012\u0004\bB\u00104\u001a\u0004\bA\u0010\rR\u001f\u0010)\u001a\u00020\u000b*\u00020\u000f8Ç\u0002ø\u0001\u0000¢\u0006\f\u0012\u0004\bB\u00105\u001a\u0004\bA\u0010\u0010R\u001f\u0010)\u001a\u00020\u000b*\u00020\u00118Ç\u0002ø\u0001\u0000¢\u0006\f\u0012\u0004\bB\u00106\u001a\u0004\bA\u0010\u0012\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Lkotlin/time/Duration$Companion;", "", "<init>", "()V", "", "value", "Lkotlin/time/DurationUnit;", "sourceUnit", "targetUnit", "convert", "(DLkotlin/time/DurationUnit;Lkotlin/time/DurationUnit;)D", "Lkotlin/time/Duration;", "days-UwyO8pc", "(D)J", "days", "", "(I)J", "", "(J)J", "hours-UwyO8pc", "hours", "microseconds-UwyO8pc", "microseconds", "milliseconds-UwyO8pc", Constants.MILLISECONDS, "minutes-UwyO8pc", "minutes", "nanoseconds-UwyO8pc", "nanoseconds", "", "parse-UwyO8pc", "(Ljava/lang/String;)J", "parse", "parseIsoString-UwyO8pc", "parseIsoString", "parseIsoStringOrNull-FghU774", "(Ljava/lang/String;)Lkotlin/time/Duration;", "parseIsoStringOrNull", "parseOrNull-FghU774", "parseOrNull", "seconds-UwyO8pc", "seconds", "INFINITE", "J", "getINFINITE-UwyO8pc", "()J", "NEG_INFINITE", "getNEG_INFINITE-UwyO8pc$kotlin_stdlib", "ZERO", "getZERO-UwyO8pc", "getDays-UwyO8pc", "getDays-UwyO8pc$annotations", "(D)V", "(I)V", "(J)V", "getHours-UwyO8pc", "getHours-UwyO8pc$annotations", "getMicroseconds-UwyO8pc", "getMicroseconds-UwyO8pc$annotations", "getMilliseconds-UwyO8pc", "getMilliseconds-UwyO8pc$annotations", "getMinutes-UwyO8pc", "getMinutes-UwyO8pc$annotations", "getNanoseconds-UwyO8pc", "getNanoseconds-UwyO8pc$annotations", "getSeconds-UwyO8pc", "getSeconds-UwyO8pc$annotations"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        /* JADX INFO: renamed from: getDays-UwyO8pc$annotations */
        public static /* synthetic */ void m3277getDaysUwyO8pc$annotations(double d) {
        }

        /* JADX INFO: renamed from: getDays-UwyO8pc$annotations */
        public static /* synthetic */ void m3278getDaysUwyO8pc$annotations(int i) {
        }

        /* JADX INFO: renamed from: getDays-UwyO8pc$annotations */
        public static /* synthetic */ void m3279getDaysUwyO8pc$annotations(long j) {
        }

        /* JADX INFO: renamed from: getHours-UwyO8pc$annotations */
        public static /* synthetic */ void m3283getHoursUwyO8pc$annotations(double d) {
        }

        /* JADX INFO: renamed from: getHours-UwyO8pc$annotations */
        public static /* synthetic */ void m3284getHoursUwyO8pc$annotations(int i) {
        }

        /* JADX INFO: renamed from: getHours-UwyO8pc$annotations */
        public static /* synthetic */ void m3285getHoursUwyO8pc$annotations(long j) {
        }

        /* JADX INFO: renamed from: getMicroseconds-UwyO8pc$annotations */
        public static /* synthetic */ void m3289getMicrosecondsUwyO8pc$annotations(double d) {
        }

        /* JADX INFO: renamed from: getMicroseconds-UwyO8pc$annotations */
        public static /* synthetic */ void m3290getMicrosecondsUwyO8pc$annotations(int i) {
        }

        /* JADX INFO: renamed from: getMicroseconds-UwyO8pc$annotations */
        public static /* synthetic */ void m3291getMicrosecondsUwyO8pc$annotations(long j) {
        }

        /* JADX INFO: renamed from: getMilliseconds-UwyO8pc$annotations */
        public static /* synthetic */ void m3295getMillisecondsUwyO8pc$annotations(double d) {
        }

        /* JADX INFO: renamed from: getMilliseconds-UwyO8pc$annotations */
        public static /* synthetic */ void m3296getMillisecondsUwyO8pc$annotations(int i) {
        }

        /* JADX INFO: renamed from: getMilliseconds-UwyO8pc$annotations */
        public static /* synthetic */ void m3297getMillisecondsUwyO8pc$annotations(long j) {
        }

        /* JADX INFO: renamed from: getMinutes-UwyO8pc$annotations */
        public static /* synthetic */ void m3301getMinutesUwyO8pc$annotations(double d) {
        }

        /* JADX INFO: renamed from: getMinutes-UwyO8pc$annotations */
        public static /* synthetic */ void m3302getMinutesUwyO8pc$annotations(int i) {
        }

        /* JADX INFO: renamed from: getMinutes-UwyO8pc$annotations */
        public static /* synthetic */ void m3303getMinutesUwyO8pc$annotations(long j) {
        }

        /* JADX INFO: renamed from: getNanoseconds-UwyO8pc$annotations */
        public static /* synthetic */ void m3307getNanosecondsUwyO8pc$annotations(double d) {
        }

        /* JADX INFO: renamed from: getNanoseconds-UwyO8pc$annotations */
        public static /* synthetic */ void m3308getNanosecondsUwyO8pc$annotations(int i) {
        }

        /* JADX INFO: renamed from: getNanoseconds-UwyO8pc$annotations */
        public static /* synthetic */ void m3309getNanosecondsUwyO8pc$annotations(long j) {
        }

        /* JADX INFO: renamed from: getSeconds-UwyO8pc$annotations */
        public static /* synthetic */ void m3313getSecondsUwyO8pc$annotations(double d) {
        }

        /* JADX INFO: renamed from: getSeconds-UwyO8pc$annotations */
        public static /* synthetic */ void m3314getSecondsUwyO8pc$annotations(int i) {
        }

        /* JADX INFO: renamed from: getSeconds-UwyO8pc$annotations */
        public static /* synthetic */ void m3315getSecondsUwyO8pc$annotations(long j) {
        }

        private Companion() {
        }

        /* JADX INFO: renamed from: getZERO-UwyO8pc */
        public final long m3321getZEROUwyO8pc() {
            return Duration.ZERO;
        }

        /* JADX INFO: renamed from: getINFINITE-UwyO8pc */
        public final long m3319getINFINITEUwyO8pc() {
            return Duration.INFINITE;
        }

        /* JADX INFO: renamed from: getNEG_INFINITE-UwyO8pc$kotlin_stdlib */
        public final long m3320getNEG_INFINITEUwyO8pc$kotlin_stdlib() {
            return Duration.NEG_INFINITE;
        }

        public final double convert(double value, DurationUnit sourceUnit, DurationUnit targetUnit) {
            Intrinsics.checkNotNullParameter(sourceUnit, "");
            Intrinsics.checkNotNullParameter(targetUnit, "");
            return DurationUnitKt.convertDurationUnit(value, sourceUnit, targetUnit);
        }

        /* JADX INFO: renamed from: getNanoseconds-UwyO8pc */
        private final long m3305getNanosecondsUwyO8pc(int i) {
            return DurationKt.toDuration(i, DurationUnit.NANOSECONDS);
        }

        /* JADX INFO: renamed from: getNanoseconds-UwyO8pc */
        private final long m3306getNanosecondsUwyO8pc(long j) {
            return DurationKt.toDuration(j, DurationUnit.NANOSECONDS);
        }

        /* JADX INFO: renamed from: getNanoseconds-UwyO8pc */
        private final long m3304getNanosecondsUwyO8pc(double d) {
            return DurationKt.toDuration(d, DurationUnit.NANOSECONDS);
        }

        /* JADX INFO: renamed from: getMicroseconds-UwyO8pc */
        private final long m3287getMicrosecondsUwyO8pc(int i) {
            return DurationKt.toDuration(i, DurationUnit.MICROSECONDS);
        }

        /* JADX INFO: renamed from: getMicroseconds-UwyO8pc */
        private final long m3288getMicrosecondsUwyO8pc(long j) {
            return DurationKt.toDuration(j, DurationUnit.MICROSECONDS);
        }

        /* JADX INFO: renamed from: getMicroseconds-UwyO8pc */
        private final long m3286getMicrosecondsUwyO8pc(double d) {
            return DurationKt.toDuration(d, DurationUnit.MICROSECONDS);
        }

        /* JADX INFO: renamed from: getMilliseconds-UwyO8pc */
        private final long m3293getMillisecondsUwyO8pc(int i) {
            return DurationKt.toDuration(i, DurationUnit.MILLISECONDS);
        }

        /* JADX INFO: renamed from: getMilliseconds-UwyO8pc */
        private final long m3294getMillisecondsUwyO8pc(long j) {
            return DurationKt.toDuration(j, DurationUnit.MILLISECONDS);
        }

        /* JADX INFO: renamed from: getMilliseconds-UwyO8pc */
        private final long m3292getMillisecondsUwyO8pc(double d) {
            return DurationKt.toDuration(d, DurationUnit.MILLISECONDS);
        }

        /* JADX INFO: renamed from: getSeconds-UwyO8pc */
        private final long m3311getSecondsUwyO8pc(int i) {
            return DurationKt.toDuration(i, DurationUnit.SECONDS);
        }

        /* JADX INFO: renamed from: getSeconds-UwyO8pc */
        private final long m3312getSecondsUwyO8pc(long j) {
            return DurationKt.toDuration(j, DurationUnit.SECONDS);
        }

        /* JADX INFO: renamed from: getSeconds-UwyO8pc */
        private final long m3310getSecondsUwyO8pc(double d) {
            return DurationKt.toDuration(d, DurationUnit.SECONDS);
        }

        /* JADX INFO: renamed from: getMinutes-UwyO8pc */
        private final long m3299getMinutesUwyO8pc(int i) {
            return DurationKt.toDuration(i, DurationUnit.MINUTES);
        }

        /* JADX INFO: renamed from: getMinutes-UwyO8pc */
        private final long m3300getMinutesUwyO8pc(long j) {
            return DurationKt.toDuration(j, DurationUnit.MINUTES);
        }

        /* JADX INFO: renamed from: getMinutes-UwyO8pc */
        private final long m3298getMinutesUwyO8pc(double d) {
            return DurationKt.toDuration(d, DurationUnit.MINUTES);
        }

        /* JADX INFO: renamed from: getHours-UwyO8pc */
        private final long m3281getHoursUwyO8pc(int i) {
            return DurationKt.toDuration(i, DurationUnit.HOURS);
        }

        /* JADX INFO: renamed from: getHours-UwyO8pc */
        private final long m3282getHoursUwyO8pc(long j) {
            return DurationKt.toDuration(j, DurationUnit.HOURS);
        }

        /* JADX INFO: renamed from: getHours-UwyO8pc */
        private final long m3280getHoursUwyO8pc(double d) {
            return DurationKt.toDuration(d, DurationUnit.HOURS);
        }

        /* JADX INFO: renamed from: getDays-UwyO8pc */
        private final long m3275getDaysUwyO8pc(int i) {
            return DurationKt.toDuration(i, DurationUnit.DAYS);
        }

        /* JADX INFO: renamed from: getDays-UwyO8pc */
        private final long m3276getDaysUwyO8pc(long j) {
            return DurationKt.toDuration(j, DurationUnit.DAYS);
        }

        /* JADX INFO: renamed from: getDays-UwyO8pc */
        private final long m3274getDaysUwyO8pc(double d) {
            return DurationKt.toDuration(d, DurationUnit.DAYS);
        }

        @Deprecated(message = "Use 'Int.nanoseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.nanoseconds", imports = {"kotlin.time.Duration.Companion.nanoseconds"}))
        @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.6")
        /* JADX INFO: renamed from: nanoseconds-UwyO8pc */
        public final /* synthetic */ long m3335nanosecondsUwyO8pc(int value) {
            return DurationKt.toDuration(value, DurationUnit.NANOSECONDS);
        }

        @Deprecated(message = "Use 'Long.nanoseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.nanoseconds", imports = {"kotlin.time.Duration.Companion.nanoseconds"}))
        @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.6")
        /* JADX INFO: renamed from: nanoseconds-UwyO8pc */
        public final /* synthetic */ long m3336nanosecondsUwyO8pc(long value) {
            return DurationKt.toDuration(value, DurationUnit.NANOSECONDS);
        }

        @Deprecated(message = "Use 'Double.nanoseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.nanoseconds", imports = {"kotlin.time.Duration.Companion.nanoseconds"}))
        @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.6")
        /* JADX INFO: renamed from: nanoseconds-UwyO8pc */
        public final /* synthetic */ long m3334nanosecondsUwyO8pc(double value) {
            return DurationKt.toDuration(value, DurationUnit.NANOSECONDS);
        }

        @Deprecated(message = "Use 'Int.microseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.microseconds", imports = {"kotlin.time.Duration.Companion.microseconds"}))
        @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.6")
        /* JADX INFO: renamed from: microseconds-UwyO8pc */
        public final /* synthetic */ long m3326microsecondsUwyO8pc(int value) {
            return DurationKt.toDuration(value, DurationUnit.MICROSECONDS);
        }

        @Deprecated(message = "Use 'Long.microseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.microseconds", imports = {"kotlin.time.Duration.Companion.microseconds"}))
        @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.6")
        /* JADX INFO: renamed from: microseconds-UwyO8pc */
        public final /* synthetic */ long m3327microsecondsUwyO8pc(long value) {
            return DurationKt.toDuration(value, DurationUnit.MICROSECONDS);
        }

        @Deprecated(message = "Use 'Double.microseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.microseconds", imports = {"kotlin.time.Duration.Companion.microseconds"}))
        @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.6")
        /* JADX INFO: renamed from: microseconds-UwyO8pc */
        public final /* synthetic */ long m3325microsecondsUwyO8pc(double value) {
            return DurationKt.toDuration(value, DurationUnit.MICROSECONDS);
        }

        @Deprecated(message = "Use 'Int.milliseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.milliseconds", imports = {"kotlin.time.Duration.Companion.milliseconds"}))
        @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.6")
        /* JADX INFO: renamed from: milliseconds-UwyO8pc */
        public final /* synthetic */ long m3329millisecondsUwyO8pc(int value) {
            return DurationKt.toDuration(value, DurationUnit.MILLISECONDS);
        }

        @Deprecated(message = "Use 'Long.milliseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.milliseconds", imports = {"kotlin.time.Duration.Companion.milliseconds"}))
        @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.6")
        /* JADX INFO: renamed from: milliseconds-UwyO8pc */
        public final /* synthetic */ long m3330millisecondsUwyO8pc(long value) {
            return DurationKt.toDuration(value, DurationUnit.MILLISECONDS);
        }

        @Deprecated(message = "Use 'Double.milliseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.milliseconds", imports = {"kotlin.time.Duration.Companion.milliseconds"}))
        @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.6")
        /* JADX INFO: renamed from: milliseconds-UwyO8pc */
        public final /* synthetic */ long m3328millisecondsUwyO8pc(double value) {
            return DurationKt.toDuration(value, DurationUnit.MILLISECONDS);
        }

        @Deprecated(message = "Use 'Int.seconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.seconds", imports = {"kotlin.time.Duration.Companion.seconds"}))
        @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.6")
        /* JADX INFO: renamed from: seconds-UwyO8pc */
        public final /* synthetic */ long m3342secondsUwyO8pc(int value) {
            return DurationKt.toDuration(value, DurationUnit.SECONDS);
        }

        @Deprecated(message = "Use 'Long.seconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.seconds", imports = {"kotlin.time.Duration.Companion.seconds"}))
        @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.6")
        /* JADX INFO: renamed from: seconds-UwyO8pc */
        public final /* synthetic */ long m3343secondsUwyO8pc(long value) {
            return DurationKt.toDuration(value, DurationUnit.SECONDS);
        }

        @Deprecated(message = "Use 'Double.seconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.seconds", imports = {"kotlin.time.Duration.Companion.seconds"}))
        @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.6")
        /* JADX INFO: renamed from: seconds-UwyO8pc */
        public final /* synthetic */ long m3341secondsUwyO8pc(double value) {
            return DurationKt.toDuration(value, DurationUnit.SECONDS);
        }

        @Deprecated(message = "Use 'Int.minutes' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.minutes", imports = {"kotlin.time.Duration.Companion.minutes"}))
        @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.6")
        /* JADX INFO: renamed from: minutes-UwyO8pc */
        public final /* synthetic */ long m3332minutesUwyO8pc(int value) {
            return DurationKt.toDuration(value, DurationUnit.MINUTES);
        }

        @Deprecated(message = "Use 'Long.minutes' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.minutes", imports = {"kotlin.time.Duration.Companion.minutes"}))
        @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.6")
        /* JADX INFO: renamed from: minutes-UwyO8pc */
        public final /* synthetic */ long m3333minutesUwyO8pc(long value) {
            return DurationKt.toDuration(value, DurationUnit.MINUTES);
        }

        @Deprecated(message = "Use 'Double.minutes' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.minutes", imports = {"kotlin.time.Duration.Companion.minutes"}))
        @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.6")
        /* JADX INFO: renamed from: minutes-UwyO8pc */
        public final /* synthetic */ long m3331minutesUwyO8pc(double value) {
            return DurationKt.toDuration(value, DurationUnit.MINUTES);
        }

        @Deprecated(message = "Use 'Int.hours' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.hours", imports = {"kotlin.time.Duration.Companion.hours"}))
        @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.6")
        /* JADX INFO: renamed from: hours-UwyO8pc */
        public final /* synthetic */ long m3323hoursUwyO8pc(int value) {
            return DurationKt.toDuration(value, DurationUnit.HOURS);
        }

        @Deprecated(message = "Use 'Long.hours' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.hours", imports = {"kotlin.time.Duration.Companion.hours"}))
        @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.6")
        /* JADX INFO: renamed from: hours-UwyO8pc */
        public final /* synthetic */ long m3324hoursUwyO8pc(long value) {
            return DurationKt.toDuration(value, DurationUnit.HOURS);
        }

        @Deprecated(message = "Use 'Double.hours' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.hours", imports = {"kotlin.time.Duration.Companion.hours"}))
        @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.6")
        /* JADX INFO: renamed from: hours-UwyO8pc */
        public final /* synthetic */ long m3322hoursUwyO8pc(double value) {
            return DurationKt.toDuration(value, DurationUnit.HOURS);
        }

        @Deprecated(message = "Use 'Int.days' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.days", imports = {"kotlin.time.Duration.Companion.days"}))
        @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.6")
        /* JADX INFO: renamed from: days-UwyO8pc */
        public final /* synthetic */ long m3317daysUwyO8pc(int value) {
            return DurationKt.toDuration(value, DurationUnit.DAYS);
        }

        @Deprecated(message = "Use 'Long.days' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.days", imports = {"kotlin.time.Duration.Companion.days"}))
        @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.6")
        /* JADX INFO: renamed from: days-UwyO8pc */
        public final /* synthetic */ long m3318daysUwyO8pc(long value) {
            return DurationKt.toDuration(value, DurationUnit.DAYS);
        }

        @Deprecated(message = "Use 'Double.days' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.days", imports = {"kotlin.time.Duration.Companion.days"}))
        @DeprecatedSinceKotlin(errorSince = "1.8", hiddenSince = "1.9", warningSince = "1.6")
        /* JADX INFO: renamed from: days-UwyO8pc */
        public final /* synthetic */ long m3316daysUwyO8pc(double value) {
            return DurationKt.toDuration(value, DurationUnit.DAYS);
        }

        /* JADX INFO: renamed from: parse-UwyO8pc */
        public final long m3337parseUwyO8pc(String value) {
            Intrinsics.checkNotNullParameter(value, "");
            try {
                return DurationKt.parseDuration(value, false);
            } catch (IllegalArgumentException e) {
                StringBuilder sb = new StringBuilder("Invalid duration string format: '");
                sb.append(value);
                sb.append("'.");
                throw new IllegalArgumentException(sb.toString(), e);
            }
        }

        /* JADX INFO: renamed from: parseIsoString-UwyO8pc */
        public final long m3338parseIsoStringUwyO8pc(String value) {
            Intrinsics.checkNotNullParameter(value, "");
            try {
                return DurationKt.parseDuration(value, true);
            } catch (IllegalArgumentException e) {
                StringBuilder sb = new StringBuilder("Invalid ISO duration string format: '");
                sb.append(value);
                sb.append("'.");
                throw new IllegalArgumentException(sb.toString(), e);
            }
        }

        /* JADX INFO: renamed from: parseOrNull-FghU774 */
        public final Duration m3340parseOrNullFghU774(String value) {
            Intrinsics.checkNotNullParameter(value, "");
            try {
                return Duration.m3216boximpl(DurationKt.parseDuration(value, false));
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        /* JADX INFO: renamed from: parseIsoStringOrNull-FghU774 */
        public final Duration m3339parseIsoStringOrNullFghU774(String value) {
            Intrinsics.checkNotNullParameter(value, "");
            try {
                return Duration.m3216boximpl(DurationKt.parseDuration(value, true));
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: unaryMinus-UwyO8pc */
    public static final long m3271unaryMinusUwyO8pc(long j) {
        return DurationKt.durationOf(-m3245getValueimpl(j), ((int) j) & 1);
    }

    /* JADX INFO: renamed from: plus-LRDsOJo */
    public static final long m3254plusLRDsOJo(long j, long j2) {
        if (m3250isInfiniteimpl(j)) {
            if (m3247isFiniteimpl(j2) || (j2 ^ j) >= 0) {
                return j;
            }
            throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
        }
        if (m3250isInfiniteimpl(j2)) {
            return j2;
        }
        if ((((int) j) & 1) == (((int) j2) & 1)) {
            long jM3245getValueimpl = m3245getValueimpl(j) + m3245getValueimpl(j2);
            return m3249isInNanosimpl(j) ? DurationKt.durationOfNanosNormalized(jM3245getValueimpl) : DurationKt.durationOfMillisNormalized(jM3245getValueimpl);
        }
        if (m3248isInMillisimpl(j)) {
            return m3214addValuesMixedRangesUwyO8pc(j, m3245getValueimpl(j), m3245getValueimpl(j2));
        }
        return m3214addValuesMixedRangesUwyO8pc(j, m3245getValueimpl(j2), m3245getValueimpl(j));
    }

    /* JADX INFO: renamed from: addValuesMixedRanges-UwyO8pc */
    private static final long m3214addValuesMixedRangesUwyO8pc(long j, long j2, long j3) {
        long jNanosToMillis = DurationKt.nanosToMillis(j3);
        long j4 = j2 + jNanosToMillis;
        if (-4611686018426L > j4 || j4 >= 4611686018427L) {
            return DurationKt.durationOfMillis(RangesKt.coerceIn(j4, -4611686018427387903L, DurationKt.MAX_MILLIS));
        }
        return DurationKt.durationOfNanos(DurationKt.millisToNanos(j4) + (j3 - DurationKt.millisToNanos(jNanosToMillis)));
    }

    /* JADX INFO: renamed from: minus-LRDsOJo */
    public static final long m3253minusLRDsOJo(long j, long j2) {
        return m3254plusLRDsOJo(j, m3271unaryMinusUwyO8pc(j2));
    }

    /* JADX INFO: renamed from: times-UwyO8pc */
    public static final long m3256timesUwyO8pc(long j, int i) {
        if (m3250isInfiniteimpl(j)) {
            if (i != 0) {
                return i <= 0 ? m3271unaryMinusUwyO8pc(j) : j;
            }
            throw new IllegalArgumentException("Multiplying infinite duration by zero yields an undefined result.");
        }
        if (i == 0) {
            return ZERO;
        }
        long jM3245getValueimpl = m3245getValueimpl(j);
        long j2 = i;
        long j3 = jM3245getValueimpl * j2;
        if (!m3249isInNanosimpl(j)) {
            if (j3 / j2 == jM3245getValueimpl) {
                return DurationKt.durationOfMillis(RangesKt.coerceIn(j3, new LongRange(-4611686018427387903L, DurationKt.MAX_MILLIS)));
            }
            return MathKt.getSign(jM3245getValueimpl) * MathKt.getSign(i) > 0 ? INFINITE : NEG_INFINITE;
        }
        if (-2147483647L <= jM3245getValueimpl && jM3245getValueimpl < 2147483648L) {
            return DurationKt.durationOfNanos(j3);
        }
        if (j3 / j2 == jM3245getValueimpl) {
            return DurationKt.durationOfNanosNormalized(j3);
        }
        long jNanosToMillis = DurationKt.nanosToMillis(jM3245getValueimpl);
        long j4 = jNanosToMillis * j2;
        long jNanosToMillis2 = DurationKt.nanosToMillis((jM3245getValueimpl - DurationKt.millisToNanos(jNanosToMillis)) * j2) + j4;
        if (j4 / j2 != jNanosToMillis || (jNanosToMillis2 ^ j4) < 0) {
            return MathKt.getSign(jM3245getValueimpl) * MathKt.getSign(i) > 0 ? INFINITE : NEG_INFINITE;
        }
        return DurationKt.durationOfMillis(RangesKt.coerceIn(jNanosToMillis2, new LongRange(-4611686018427387903L, DurationKt.MAX_MILLIS)));
    }

    /* JADX INFO: renamed from: times-UwyO8pc */
    public static final long m3255timesUwyO8pc(long j, double d) {
        int iRoundToInt = MathKt.roundToInt(d);
        if (iRoundToInt == d) {
            return m3256timesUwyO8pc(j, iRoundToInt);
        }
        DurationUnit durationUnitM3243getStorageUnitimpl = m3243getStorageUnitimpl(j);
        return DurationKt.toDuration(m3261toDoubleimpl(j, durationUnitM3243getStorageUnitimpl) * d, durationUnitM3243getStorageUnitimpl);
    }

    /* JADX INFO: renamed from: div-UwyO8pc */
    public static final long m3221divUwyO8pc(long j, int i) {
        if (i == 0) {
            if (m3252isPositiveimpl(j)) {
                return INFINITE;
            }
            if (m3251isNegativeimpl(j)) {
                return NEG_INFINITE;
            }
            throw new IllegalArgumentException("Dividing zero duration by zero yields an undefined result.");
        }
        if (m3249isInNanosimpl(j)) {
            return DurationKt.durationOfNanos(m3245getValueimpl(j) / ((long) i));
        }
        if (m3250isInfiniteimpl(j)) {
            return m3256timesUwyO8pc(j, MathKt.getSign(i));
        }
        long j2 = i;
        long jM3245getValueimpl = m3245getValueimpl(j) / j2;
        if (-4611686018426L > jM3245getValueimpl || jM3245getValueimpl >= 4611686018427L) {
            return DurationKt.durationOfMillis(jM3245getValueimpl);
        }
        return DurationKt.durationOfNanos(DurationKt.millisToNanos(jM3245getValueimpl) + (DurationKt.millisToNanos(m3245getValueimpl(j) - (jM3245getValueimpl * j2)) / j2));
    }

    /* JADX INFO: renamed from: div-UwyO8pc */
    public static final long m3220divUwyO8pc(long j, double d) {
        int iRoundToInt = MathKt.roundToInt(d);
        if (iRoundToInt == d && iRoundToInt != 0) {
            return m3221divUwyO8pc(j, iRoundToInt);
        }
        DurationUnit durationUnitM3243getStorageUnitimpl = m3243getStorageUnitimpl(j);
        return DurationKt.toDuration(m3261toDoubleimpl(j, durationUnitM3243getStorageUnitimpl) / d, durationUnitM3243getStorageUnitimpl);
    }

    /* JADX INFO: renamed from: div-LRDsOJo */
    public static final double m3219divLRDsOJo(long j, long j2) {
        DurationUnit durationUnit = (DurationUnit) ComparisonsKt.maxOf(m3243getStorageUnitimpl(j), m3243getStorageUnitimpl(j2));
        return m3261toDoubleimpl(j, durationUnit) / m3261toDoubleimpl(j2, durationUnit);
    }

    /* JADX INFO: renamed from: truncateTo-UwyO8pc$kotlin_stdlib */
    public static final long m3270truncateToUwyO8pc$kotlin_stdlib(long j, DurationUnit durationUnit) {
        Intrinsics.checkNotNullParameter(durationUnit, "");
        DurationUnit durationUnitM3243getStorageUnitimpl = m3243getStorageUnitimpl(j);
        if (durationUnit.compareTo(durationUnitM3243getStorageUnitimpl) <= 0 || m3250isInfiniteimpl(j)) {
            return j;
        }
        return DurationKt.toDuration(m3245getValueimpl(j) - (m3245getValueimpl(j) % DurationUnitKt.convertDurationUnit(1L, durationUnit, durationUnitM3243getStorageUnitimpl)), durationUnitM3243getStorageUnitimpl);
    }

    /* JADX INFO: renamed from: isFinite-impl */
    public static final boolean m3247isFiniteimpl(long j) {
        return !m3250isInfiniteimpl(j);
    }

    /* JADX INFO: renamed from: getAbsoluteValue-UwyO8pc */
    public static final long m3224getAbsoluteValueUwyO8pc(long j) {
        return m3251isNegativeimpl(j) ? m3271unaryMinusUwyO8pc(j) : j;
    }

    /* JADX INFO: renamed from: compareTo-LRDsOJo */
    public final int m3272compareToLRDsOJo(long j) {
        return m3217compareToLRDsOJo(this.rawValue, j);
    }

    /* JADX INFO: renamed from: compareTo-LRDsOJo */
    public static int m3217compareToLRDsOJo(long j, long j2) {
        long j3 = j ^ j2;
        if (j3 < 0 || (((int) j3) & 1) == 0) {
            return Intrinsics.compare(j, j2);
        }
        int i = (((int) j) & 1) - (((int) j2) & 1);
        return m3251isNegativeimpl(j) ? -i : i;
    }

    /* JADX INFO: renamed from: toComponents-impl */
    public static final <T> T m3260toComponentsimpl(long j, Function5<? super Long, ? super Integer, ? super Integer, ? super Integer, ? super Integer, ? extends T> function5) {
        Intrinsics.checkNotNullParameter(function5, "");
        return function5.invoke(Long.valueOf(m3233getInWholeDaysimpl(j)), Integer.valueOf(m3225getHoursComponentimpl(j)), Integer.valueOf(m3240getMinutesComponentimpl(j)), Integer.valueOf(m3242getSecondsComponentimpl(j)), Integer.valueOf(m3241getNanosecondsComponentimpl(j)));
    }

    /* JADX INFO: renamed from: toComponents-impl */
    public static final <T> T m3259toComponentsimpl(long j, Function4<? super Long, ? super Integer, ? super Integer, ? super Integer, ? extends T> function4) {
        Intrinsics.checkNotNullParameter(function4, "");
        return function4.invoke(Long.valueOf(m3234getInWholeHoursimpl(j)), Integer.valueOf(m3240getMinutesComponentimpl(j)), Integer.valueOf(m3242getSecondsComponentimpl(j)), Integer.valueOf(m3241getNanosecondsComponentimpl(j)));
    }

    /* JADX INFO: renamed from: toComponents-impl */
    public static final <T> T m3258toComponentsimpl(long j, Function3<? super Long, ? super Integer, ? super Integer, ? extends T> function3) {
        Intrinsics.checkNotNullParameter(function3, "");
        return function3.invoke(Long.valueOf(m3237getInWholeMinutesimpl(j)), Integer.valueOf(m3242getSecondsComponentimpl(j)), Integer.valueOf(m3241getNanosecondsComponentimpl(j)));
    }

    /* JADX INFO: renamed from: toComponents-impl */
    public static final <T> T m3257toComponentsimpl(long j, Function2<? super Long, ? super Integer, ? extends T> function2) {
        Intrinsics.checkNotNullParameter(function2, "");
        return function2.invoke(Long.valueOf(m3239getInWholeSecondsimpl(j)), Integer.valueOf(m3241getNanosecondsComponentimpl(j)));
    }

    /* JADX INFO: renamed from: getHoursComponent-impl */
    public static final int m3225getHoursComponentimpl(long j) {
        if (m3250isInfiniteimpl(j)) {
            return 0;
        }
        return (int) (m3234getInWholeHoursimpl(j) % 24);
    }

    /* JADX INFO: renamed from: getMinutesComponent-impl */
    public static final int m3240getMinutesComponentimpl(long j) {
        if (m3250isInfiniteimpl(j)) {
            return 0;
        }
        return (int) (m3237getInWholeMinutesimpl(j) % 60);
    }

    /* JADX INFO: renamed from: getSecondsComponent-impl */
    public static final int m3242getSecondsComponentimpl(long j) {
        if (m3250isInfiniteimpl(j)) {
            return 0;
        }
        return (int) (m3239getInWholeSecondsimpl(j) % 60);
    }

    /* JADX INFO: renamed from: getNanosecondsComponent-impl */
    public static final int m3241getNanosecondsComponentimpl(long j) {
        long jM3245getValueimpl;
        if (m3250isInfiniteimpl(j)) {
            return 0;
        }
        if (m3248isInMillisimpl(j)) {
            jM3245getValueimpl = DurationKt.millisToNanos(m3245getValueimpl(j) % 1000);
        } else {
            jM3245getValueimpl = m3245getValueimpl(j) % C.NANOS_PER_SECOND;
        }
        return (int) jM3245getValueimpl;
    }

    /* JADX INFO: renamed from: toDouble-impl */
    public static final double m3261toDoubleimpl(long j, DurationUnit durationUnit) {
        Intrinsics.checkNotNullParameter(durationUnit, "");
        if (j == INFINITE) {
            return Double.POSITIVE_INFINITY;
        }
        if (j == NEG_INFINITE) {
            return Double.NEGATIVE_INFINITY;
        }
        return DurationUnitKt.convertDurationUnit(m3245getValueimpl(j), m3243getStorageUnitimpl(j), durationUnit);
    }

    /* JADX INFO: renamed from: toLong-impl */
    public static final long m3264toLongimpl(long j, DurationUnit durationUnit) {
        Intrinsics.checkNotNullParameter(durationUnit, "");
        if (j == INFINITE) {
            return Long.MAX_VALUE;
        }
        if (j == NEG_INFINITE) {
            return Long.MIN_VALUE;
        }
        return DurationUnitKt.convertDurationUnit(m3245getValueimpl(j), m3243getStorageUnitimpl(j), durationUnit);
    }

    /* JADX INFO: renamed from: toInt-impl */
    public static final int m3262toIntimpl(long j, DurationUnit durationUnit) {
        Intrinsics.checkNotNullParameter(durationUnit, "");
        return (int) RangesKt.coerceIn(m3264toLongimpl(j, durationUnit), -2147483648L, 2147483647L);
    }

    /* JADX INFO: renamed from: getInWholeDays-impl */
    public static final long m3233getInWholeDaysimpl(long j) {
        return m3264toLongimpl(j, DurationUnit.DAYS);
    }

    /* JADX INFO: renamed from: getInWholeHours-impl */
    public static final long m3234getInWholeHoursimpl(long j) {
        return m3264toLongimpl(j, DurationUnit.HOURS);
    }

    /* JADX INFO: renamed from: getInWholeMinutes-impl */
    public static final long m3237getInWholeMinutesimpl(long j) {
        return m3264toLongimpl(j, DurationUnit.MINUTES);
    }

    /* JADX INFO: renamed from: getInWholeSeconds-impl */
    public static final long m3239getInWholeSecondsimpl(long j) {
        return m3264toLongimpl(j, DurationUnit.SECONDS);
    }

    /* JADX INFO: renamed from: getInWholeMilliseconds-impl */
    public static final long m3236getInWholeMillisecondsimpl(long j) {
        return (m3248isInMillisimpl(j) && m3247isFiniteimpl(j)) ? m3245getValueimpl(j) : m3264toLongimpl(j, DurationUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: getInWholeMicroseconds-impl */
    public static final long m3235getInWholeMicrosecondsimpl(long j) {
        return m3264toLongimpl(j, DurationUnit.MICROSECONDS);
    }

    /* JADX INFO: renamed from: getInWholeNanoseconds-impl */
    public static final long m3238getInWholeNanosecondsimpl(long j) {
        long jM3245getValueimpl = m3245getValueimpl(j);
        if (m3249isInNanosimpl(j)) {
            return jM3245getValueimpl;
        }
        if (jM3245getValueimpl > 9223372036854L) {
            return Long.MAX_VALUE;
        }
        if (jM3245getValueimpl < -9223372036854L) {
            return Long.MIN_VALUE;
        }
        return DurationKt.millisToNanos(jM3245getValueimpl);
    }

    public final String toString() {
        return m3267toStringimpl(this.rawValue);
    }

    /* JADX INFO: renamed from: toString-impl */
    public static String m3267toStringimpl(long j) {
        if (j == 0) {
            return "0s";
        }
        if (j == INFINITE) {
            return "Infinity";
        }
        if (j == NEG_INFINITE) {
            return "-Infinity";
        }
        boolean zM3251isNegativeimpl = m3251isNegativeimpl(j);
        StringBuilder sb = new StringBuilder();
        if (zM3251isNegativeimpl) {
            sb.append('-');
        }
        long jM3224getAbsoluteValueUwyO8pc = m3224getAbsoluteValueUwyO8pc(j);
        long jM3233getInWholeDaysimpl = m3233getInWholeDaysimpl(jM3224getAbsoluteValueUwyO8pc);
        int iM3225getHoursComponentimpl = m3225getHoursComponentimpl(jM3224getAbsoluteValueUwyO8pc);
        int iM3240getMinutesComponentimpl = m3240getMinutesComponentimpl(jM3224getAbsoluteValueUwyO8pc);
        int iM3242getSecondsComponentimpl = m3242getSecondsComponentimpl(jM3224getAbsoluteValueUwyO8pc);
        int iM3241getNanosecondsComponentimpl = m3241getNanosecondsComponentimpl(jM3224getAbsoluteValueUwyO8pc);
        int i = 0;
        boolean z = jM3233getInWholeDaysimpl != 0;
        boolean z2 = iM3225getHoursComponentimpl != 0;
        boolean z3 = iM3240getMinutesComponentimpl != 0;
        boolean z4 = (iM3242getSecondsComponentimpl == 0 && iM3241getNanosecondsComponentimpl == 0) ? false : true;
        if (z) {
            sb.append(jM3233getInWholeDaysimpl);
            sb.append(GMTDateParser.DAY_OF_MONTH);
            i = 1;
        }
        if (z2 || (z && (z3 || z4))) {
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(iM3225getHoursComponentimpl);
            sb.append(GMTDateParser.HOURS);
            i++;
        }
        if (z3 || (z4 && (z2 || z))) {
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(iM3240getMinutesComponentimpl);
            sb.append(GMTDateParser.MINUTES);
            i++;
        }
        if (z4) {
            if (i > 0) {
                sb.append(' ');
            }
            if (iM3242getSecondsComponentimpl != 0 || z || z2 || z3) {
                m3215appendFractionalimpl(j, sb, iM3242getSecondsComponentimpl, iM3241getNanosecondsComponentimpl, 9, "s", false);
            } else if (iM3241getNanosecondsComponentimpl >= 1000000) {
                m3215appendFractionalimpl(j, sb, iM3241getNanosecondsComponentimpl / 1000000, iM3241getNanosecondsComponentimpl % 1000000, 6, "ms", false);
            } else if (iM3241getNanosecondsComponentimpl >= 1000) {
                m3215appendFractionalimpl(j, sb, iM3241getNanosecondsComponentimpl / 1000, iM3241getNanosecondsComponentimpl % 1000, 3, "us", false);
            } else {
                sb.append(iM3241getNanosecondsComponentimpl);
                sb.append("ns");
            }
            i++;
        }
        if (zM3251isNegativeimpl && i > 1) {
            sb.insert(1, '(').append(')');
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    /* JADX INFO: renamed from: appendFractional-impl */
    private static final void m3215appendFractionalimpl(long j, StringBuilder sb, int i, int i2, int i3, String str, boolean z) {
        sb.append(i);
        if (i2 != 0) {
            sb.append('.');
            String strPadStart = StringsKt.padStart(String.valueOf(i2), i3, '0');
            int length = strPadStart.length() - 1;
            int i4 = -1;
            if (length >= 0) {
                while (true) {
                    int i5 = length - 1;
                    if (strPadStart.charAt(length) != '0') {
                        i4 = length;
                        break;
                    } else if (i5 < 0) {
                        break;
                    } else {
                        length = i5;
                    }
                }
            }
            int i6 = i4 + 1;
            if (!z && i6 < 3) {
                sb.append((CharSequence) strPadStart, 0, i6);
                Intrinsics.checkNotNullExpressionValue(sb, "");
            } else {
                sb.append((CharSequence) strPadStart, 0, ((i4 + 3) / 3) * 3);
                Intrinsics.checkNotNullExpressionValue(sb, "");
            }
        }
        sb.append(str);
    }

    /* JADX INFO: renamed from: toString-impl$default */
    public static /* synthetic */ String m3269toStringimpl$default(long j, DurationUnit durationUnit, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return m3268toStringimpl(j, durationUnit, i);
    }

    /* JADX INFO: renamed from: toString-impl */
    public static final String m3268toStringimpl(long j, DurationUnit durationUnit, int i) {
        Intrinsics.checkNotNullParameter(durationUnit, "");
        if (i < 0) {
            StringBuilder sb = new StringBuilder("decimals must be not negative, but was ");
            sb.append(i);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        double dM3261toDoubleimpl = m3261toDoubleimpl(j, durationUnit);
        if (Double.isInfinite(dM3261toDoubleimpl)) {
            return String.valueOf(dM3261toDoubleimpl);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(DurationJvmKt.formatToExactDecimals(dM3261toDoubleimpl, RangesKt.coerceAtMost(i, 12)));
        sb2.append(DurationUnitKt.shortName(durationUnit));
        return sb2.toString();
    }

    /* JADX INFO: renamed from: toIsoString-impl */
    public static final String m3263toIsoStringimpl(long j) {
        StringBuilder sb = new StringBuilder();
        if (m3251isNegativeimpl(j)) {
            sb.append('-');
        }
        sb.append("PT");
        long jM3224getAbsoluteValueUwyO8pc = m3224getAbsoluteValueUwyO8pc(j);
        long jM3234getInWholeHoursimpl = m3234getInWholeHoursimpl(jM3224getAbsoluteValueUwyO8pc);
        int iM3240getMinutesComponentimpl = m3240getMinutesComponentimpl(jM3224getAbsoluteValueUwyO8pc);
        int iM3242getSecondsComponentimpl = m3242getSecondsComponentimpl(jM3224getAbsoluteValueUwyO8pc);
        int iM3241getNanosecondsComponentimpl = m3241getNanosecondsComponentimpl(jM3224getAbsoluteValueUwyO8pc);
        if (m3250isInfiniteimpl(j)) {
            jM3234getInWholeHoursimpl = 9999999999999L;
        }
        boolean z = false;
        boolean z2 = jM3234getInWholeHoursimpl != 0;
        boolean z3 = (iM3242getSecondsComponentimpl == 0 && iM3241getNanosecondsComponentimpl == 0) ? false : true;
        if (iM3240getMinutesComponentimpl != 0 || (z3 && z2)) {
            z = true;
        }
        if (z2) {
            sb.append(jM3234getInWholeHoursimpl);
            sb.append('H');
        }
        if (z) {
            sb.append(iM3240getMinutesComponentimpl);
            sb.append(GMTDateParser.MONTH);
        }
        if (z3 || (!z2 && !z)) {
            m3215appendFractionalimpl(j, sb, iM3242getSecondsComponentimpl, iM3241getNanosecondsComponentimpl, 9, "S", true);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    /* JADX INFO: renamed from: unbox-impl, reason: from getter */
    public final /* synthetic */ long getRawValue() {
        return this.rawValue;
    }

    public final int hashCode() {
        return m3246hashCodeimpl(this.rawValue);
    }

    public final boolean equals(Object obj) {
        return m3222equalsimpl(this.rawValue, obj);
    }

    /* JADX INFO: renamed from: isInfinite-impl */
    public static final boolean m3250isInfiniteimpl(long j) {
        return j == INFINITE || j == NEG_INFINITE;
    }

    /* JADX INFO: renamed from: hashCode-impl */
    public static int m3246hashCodeimpl(long j) {
        return UByte$$ExternalSyntheticBackport0.m(j);
    }

    /* JADX INFO: renamed from: equals-impl */
    public static boolean m3222equalsimpl(long j, Object obj) {
        return (obj instanceof Duration) && j == ((Duration) obj).getRawValue();
    }

    /* JADX INFO: renamed from: box-impl */
    public static final /* synthetic */ Duration m3216boximpl(long j) {
        return new Duration(j);
    }
}
