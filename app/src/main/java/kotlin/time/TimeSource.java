package kotlin.time;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.ComparableTimeMark;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000 \u00052\u00020\u0001:\u0003\u0005\u0006\u0007J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/time/TimeSource;", "", "Lkotlin/time/TimeMark;", "markNow", "()Lkotlin/time/TimeMark;", "Companion", "Monotonic", "WithComparableMarks"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface TimeSource {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/time/TimeSource$WithComparableMarks;", "Lkotlin/time/TimeSource;", "Lkotlin/time/ComparableTimeMark;", "markNow", "()Lkotlin/time/ComparableTimeMark;"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface WithComparableMarks extends TimeSource {
        @Override // kotlin.time.TimeSource
        ComparableTimeMark markNow();
    }

    TimeMark markNow();

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0007\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Lkotlin/time/TimeSource$Monotonic;", "Lkotlin/time/TimeSource$WithComparableMarks;", "<init>", "()V", "Lkotlin/time/TimeSource$Monotonic$ValueTimeMark;", "markNow-z9LOYto", "()J", "markNow", "", "toString", "()Ljava/lang/String;", "ValueTimeMark"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Monotonic implements WithComparableMarks {
        public static final Monotonic INSTANCE = new Monotonic();

        private Monotonic() {
        }

        @Override // kotlin.time.TimeSource.WithComparableMarks, kotlin.time.TimeSource
        public final /* synthetic */ ComparableTimeMark markNow() {
            return ValueTimeMark.m3358boximpl(m3357markNowz9LOYto());
        }

        @Override // kotlin.time.TimeSource
        public final /* synthetic */ TimeMark markNow() {
            return ValueTimeMark.m3358boximpl(m3357markNowz9LOYto());
        }

        /* JADX INFO: renamed from: markNow-z9LOYto, reason: not valid java name */
        public final long m3357markNowz9LOYto() {
            return MonotonicTimeSource.INSTANCE.m3352markNowz9LOYto();
        }

        public final String toString() {
            return MonotonicTimeSource.INSTANCE.toString();
        }

        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u00002\u00020\u0001B\u0015\b\u0000\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000e\u001a\u00020\fH\u0016ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u0006J\u001a\u0010\u0013\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0016\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0015J\u0010\u0010\u001b\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0001H\u0096\u0002ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\fH\u0096\u0002¢\u0006\u0004\b \u0010!J\u0018\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\"\u0010!J\u0018\u0010$\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\fH\u0096\u0002¢\u0006\u0004\b#\u0010!J\u0010\u0010(\u001a\u00020%HÖ\u0001¢\u0006\u0004\b&\u0010'R\u0018\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010)\u0088\u0001\u0004\u0092\u0001\u00060\u0002j\u0002`\u0003\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Lkotlin/time/TimeSource$Monotonic$ValueTimeMark;", "Lkotlin/time/ComparableTimeMark;", "", "Lkotlin/time/ValueTimeMarkReading;", "reading", "constructor-impl", "(J)J", "other", "", "compareTo-6eNON_k", "(JJ)I", "compareTo", "Lkotlin/time/Duration;", "elapsedNow-UwyO8pc", "elapsedNow", "", "", "equals-impl", "(JLjava/lang/Object;)Z", "equals", "hasNotPassedNow-impl", "(J)Z", "hasNotPassedNow", "hasPassedNow-impl", "hasPassedNow", "hashCode-impl", "(J)I", "hashCode", "minus-UwyO8pc", "(JLkotlin/time/ComparableTimeMark;)J", "minus", "duration", "minus-LRDsOJo", "(JJ)J", "minus-6eNON_k", "plus-LRDsOJo", "plus", "", "toString-impl", "(J)Ljava/lang/String;", "toString", "J"}, k = 1, mv = {1, 9, 0}, xi = 48)
        @JvmInline
        public static final class ValueTimeMark implements ComparableTimeMark {
            private final long reading;

            /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
            public static long m3361constructorimpl(long j) {
                return j;
            }

            /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
            public static final boolean m3364equalsimpl0(long j, long j2) {
                return j == j2;
            }

            @Override // java.lang.Comparable
            public final int compareTo(ComparableTimeMark comparableTimeMark) {
                return ComparableTimeMark.DefaultImpls.compareTo(this, comparableTimeMark);
            }

            @Override // kotlin.time.ComparableTimeMark, kotlin.time.TimeMark
            /* JADX INFO: renamed from: minus-LRDsOJo */
            public final /* synthetic */ ComparableTimeMark mo3209minusLRDsOJo(long j) {
                return m3358boximpl(m3373minusLRDsOJo(j));
            }

            @Override // kotlin.time.TimeMark
            /* JADX INFO: renamed from: minus-LRDsOJo */
            public final /* synthetic */ TimeMark mo3209minusLRDsOJo(long j) {
                return m3358boximpl(m3373minusLRDsOJo(j));
            }

            @Override // kotlin.time.ComparableTimeMark, kotlin.time.TimeMark
            /* JADX INFO: renamed from: plus-LRDsOJo */
            public final /* synthetic */ ComparableTimeMark mo3211plusLRDsOJo(long j) {
                return m3358boximpl(m3374plusLRDsOJo(j));
            }

            @Override // kotlin.time.TimeMark
            /* JADX INFO: renamed from: plus-LRDsOJo */
            public final /* synthetic */ TimeMark mo3211plusLRDsOJo(long j) {
                return m3358boximpl(m3374plusLRDsOJo(j));
            }

            private /* synthetic */ ValueTimeMark(long j) {
                this.reading = j;
            }

            /* JADX INFO: renamed from: compareTo-impl, reason: not valid java name */
            public static int m3360compareToimpl(long j, ComparableTimeMark comparableTimeMark) {
                Intrinsics.checkNotNullParameter(comparableTimeMark, "");
                return m3358boximpl(j).compareTo(comparableTimeMark);
            }

            /* JADX INFO: renamed from: elapsedNow-UwyO8pc, reason: not valid java name */
            public static long m3362elapsedNowUwyO8pc(long j) {
                return MonotonicTimeSource.INSTANCE.m3351elapsedFrom6eNON_k(j);
            }

            @Override // kotlin.time.TimeMark
            /* JADX INFO: renamed from: elapsedNow-UwyO8pc */
            public final long mo3208elapsedNowUwyO8pc() {
                return m3362elapsedNowUwyO8pc(this.reading);
            }

            /* JADX INFO: renamed from: plus-LRDsOJo, reason: not valid java name */
            public static long m3371plusLRDsOJo(long j, long j2) {
                return MonotonicTimeSource.INSTANCE.m3349adjustReading6QKq23U(j, j2);
            }

            /* JADX INFO: renamed from: plus-LRDsOJo, reason: not valid java name */
            public final long m3374plusLRDsOJo(long j) {
                return m3371plusLRDsOJo(this.reading, j);
            }

            /* JADX INFO: renamed from: minus-LRDsOJo, reason: not valid java name */
            public static long m3369minusLRDsOJo(long j, long j2) {
                return MonotonicTimeSource.INSTANCE.m3349adjustReading6QKq23U(j, Duration.m3271unaryMinusUwyO8pc(j2));
            }

            /* JADX INFO: renamed from: minus-LRDsOJo, reason: not valid java name */
            public final long m3373minusLRDsOJo(long j) {
                return m3369minusLRDsOJo(this.reading, j);
            }

            /* JADX INFO: renamed from: hasPassedNow-impl, reason: not valid java name */
            public static boolean m3366hasPassedNowimpl(long j) {
                return !Duration.m3251isNegativeimpl(m3362elapsedNowUwyO8pc(j));
            }

            @Override // kotlin.time.TimeMark
            public final boolean hasPassedNow() {
                return m3366hasPassedNowimpl(this.reading);
            }

            /* JADX INFO: renamed from: hasNotPassedNow-impl, reason: not valid java name */
            public static boolean m3365hasNotPassedNowimpl(long j) {
                return Duration.m3251isNegativeimpl(m3362elapsedNowUwyO8pc(j));
            }

            @Override // kotlin.time.TimeMark
            public final boolean hasNotPassedNow() {
                return m3365hasNotPassedNowimpl(this.reading);
            }

            @Override // kotlin.time.ComparableTimeMark
            /* JADX INFO: renamed from: minus-UwyO8pc */
            public final long mo3210minusUwyO8pc(ComparableTimeMark comparableTimeMark) {
                Intrinsics.checkNotNullParameter(comparableTimeMark, "");
                return m3370minusUwyO8pc(this.reading, comparableTimeMark);
            }

            /* JADX INFO: renamed from: minus-UwyO8pc, reason: not valid java name */
            public static long m3370minusUwyO8pc(long j, ComparableTimeMark comparableTimeMark) {
                Intrinsics.checkNotNullParameter(comparableTimeMark, "");
                if (!(comparableTimeMark instanceof ValueTimeMark)) {
                    StringBuilder sb = new StringBuilder("Subtracting or comparing time marks from different time sources is not possible: ");
                    sb.append((Object) m3372toStringimpl(j));
                    sb.append(" and ");
                    sb.append(comparableTimeMark);
                    throw new IllegalArgumentException(sb.toString());
                }
                return m3368minus6eNON_k(j, ((ValueTimeMark) comparableTimeMark).getReading());
            }

            /* JADX INFO: renamed from: minus-6eNON_k, reason: not valid java name */
            public static final long m3368minus6eNON_k(long j, long j2) {
                return MonotonicTimeSource.INSTANCE.m3350differenceBetweenfRLX17w(j, j2);
            }

            /* JADX INFO: renamed from: compareTo-6eNON_k, reason: not valid java name */
            public static final int m3359compareTo6eNON_k(long j, long j2) {
                return Duration.m3217compareToLRDsOJo(m3368minus6eNON_k(j, j2), Duration.INSTANCE.m3321getZEROUwyO8pc());
            }

            /* JADX INFO: renamed from: unbox-impl, reason: not valid java name and from getter */
            public final /* synthetic */ long getReading() {
                return this.reading;
            }

            public final String toString() {
                return m3372toStringimpl(this.reading);
            }

            @Override // kotlin.time.ComparableTimeMark
            public final int hashCode() {
                return m3367hashCodeimpl(this.reading);
            }

            @Override // kotlin.time.ComparableTimeMark
            public final boolean equals(Object obj) {
                return m3363equalsimpl(this.reading, obj);
            }

            /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
            public static String m3372toStringimpl(long j) {
                StringBuilder sb = new StringBuilder("ValueTimeMark(reading=");
                sb.append(j);
                sb.append(')');
                return sb.toString();
            }

            /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
            public static int m3367hashCodeimpl(long j) {
                return UByte$$ExternalSyntheticBackport0.m(j);
            }

            /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
            public static boolean m3363equalsimpl(long j, Object obj) {
                return (obj instanceof ValueTimeMark) && j == ((ValueTimeMark) obj).getReading();
            }

            /* JADX INFO: renamed from: box-impl, reason: not valid java name */
            public static final /* synthetic */ ValueTimeMark m3358boximpl(long j) {
                return new ValueTimeMark(j);
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlin/time/TimeSource$Companion;", "", "<init>", "()V"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }
    }
}
