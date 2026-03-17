package kotlin.ranges;

import io.flutter.embedding.android.KeyboardMap;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.random.URandomKt;
import kotlin.ranges.UIntProgression;
import kotlin.ranges.ULongProgression;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\u001a\u0019\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\u0004\u001a\u00020\b*\u00020\b2\u0006\u0010\u0001\u001a\u00020\b¢\u0006\u0004\b\t\u0010\n\u001a\u0019\u0010\u0004\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\r\u001a\u0019\u0010\u0010\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0000¢\u0006\u0004\b\u000f\u0010\u0003\u001a\u0019\u0010\u0010\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b\u0011\u0010\u0007\u001a\u0019\u0010\u0010\u001a\u00020\b*\u00020\b2\u0006\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\n\u001a\u0019\u0010\u0010\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\r\u001a!\u0010\u0016\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a!\u0010\u0016\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001f\u0010\u0016\u001a\u00020\u0005*\u00020\u00052\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u0019¢\u0006\u0004\b\u001b\u0010\u001c\u001a!\u0010\u0016\u001a\u00020\b*\u00020\b2\u0006\u0010\u0001\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001f\u0010\u0016\u001a\u00020\b*\u00020\b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u0019¢\u0006\u0004\b\u001f\u0010 \u001a!\u0010\u0016\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b!\u0010\"\u001a\u001c\u0010(\u001a\u00020%*\u00020#2\u0006\u0010$\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b&\u0010'\u001a\u001e\u0010(\u001a\u00020%*\u00020#2\b\u0010)\u001a\u0004\u0018\u00010\u0005H\u0086\n¢\u0006\u0004\b*\u0010+\u001a\u001c\u0010(\u001a\u00020%*\u00020#2\u0006\u0010$\u001a\u00020\bH\u0086\u0002¢\u0006\u0004\b,\u0010-\u001a\u001c\u0010(\u001a\u00020%*\u00020#2\u0006\u0010$\u001a\u00020\u000bH\u0086\u0002¢\u0006\u0004\b.\u0010/\u001a\u001c\u0010(\u001a\u00020%*\u0002002\u0006\u0010$\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b1\u00102\u001a\u001c\u0010(\u001a\u00020%*\u0002002\u0006\u0010$\u001a\u00020\u0005H\u0086\u0002¢\u0006\u0004\b3\u00104\u001a\u001e\u0010(\u001a\u00020%*\u0002002\b\u0010)\u001a\u0004\u0018\u00010\bH\u0086\n¢\u0006\u0004\b5\u00106\u001a\u001c\u0010(\u001a\u00020%*\u0002002\u0006\u0010$\u001a\u00020\u000bH\u0086\u0002¢\u0006\u0004\b7\u00108\u001a\u001c\u0010=\u001a\u00020:*\u00020\u00002\u0006\u00109\u001a\u00020\u0000H\u0086\u0004¢\u0006\u0004\b;\u0010<\u001a\u001c\u0010=\u001a\u00020:*\u00020\u00052\u0006\u00109\u001a\u00020\u0005H\u0086\u0004¢\u0006\u0004\b>\u0010?\u001a\u001c\u0010=\u001a\u00020@*\u00020\b2\u0006\u00109\u001a\u00020\bH\u0086\u0004¢\u0006\u0004\bA\u0010B\u001a\u001c\u0010=\u001a\u00020:*\u00020\u000b2\u0006\u00109\u001a\u00020\u000bH\u0086\u0004¢\u0006\u0004\bC\u0010D\u001a\u0011\u0010E\u001a\u00020\u0005*\u00020:¢\u0006\u0004\bE\u0010F\u001a\u0011\u0010E\u001a\u00020\b*\u00020@¢\u0006\u0004\bE\u0010G\u001a\u0013\u0010H\u001a\u0004\u0018\u00010\u0005*\u00020:¢\u0006\u0004\bH\u0010I\u001a\u0013\u0010H\u001a\u0004\u0018\u00010\b*\u00020@¢\u0006\u0004\bH\u0010J\u001a\u0011\u0010K\u001a\u00020\u0005*\u00020:¢\u0006\u0004\bK\u0010F\u001a\u0011\u0010K\u001a\u00020\b*\u00020@¢\u0006\u0004\bK\u0010G\u001a\u0013\u0010L\u001a\u0004\u0018\u00010\u0005*\u00020:¢\u0006\u0004\bL\u0010I\u001a\u0013\u0010L\u001a\u0004\u0018\u00010\b*\u00020@¢\u0006\u0004\bL\u0010J\u001a\u0014\u0010M\u001a\u00020\u0005*\u00020#H\u0086\b¢\u0006\u0004\bM\u0010N\u001a\u0019\u0010M\u001a\u00020\u0005*\u00020#2\u0006\u0010M\u001a\u00020O¢\u0006\u0004\bM\u0010P\u001a\u0014\u0010M\u001a\u00020\b*\u000200H\u0086\b¢\u0006\u0004\bM\u0010Q\u001a\u0019\u0010M\u001a\u00020\b*\u0002002\u0006\u0010M\u001a\u00020O¢\u0006\u0004\bM\u0010R\u001a\u0016\u0010S\u001a\u0004\u0018\u00010\u0005*\u00020#H\u0086\b¢\u0006\u0004\bS\u0010T\u001a\u001b\u0010S\u001a\u0004\u0018\u00010\u0005*\u00020#2\u0006\u0010M\u001a\u00020O¢\u0006\u0004\bS\u0010U\u001a\u0016\u0010S\u001a\u0004\u0018\u00010\b*\u000200H\u0086\b¢\u0006\u0004\bS\u0010V\u001a\u001b\u0010S\u001a\u0004\u0018\u00010\b*\u0002002\u0006\u0010M\u001a\u00020O¢\u0006\u0004\bS\u0010W\u001a\u0011\u0010X\u001a\u00020:*\u00020:¢\u0006\u0004\bX\u0010Y\u001a\u0011\u0010X\u001a\u00020@*\u00020@¢\u0006\u0004\bX\u0010Z\u001a\u001c\u0010\\\u001a\u00020:*\u00020:2\u0006\u0010\\\u001a\u00020[H\u0086\u0004¢\u0006\u0004\b\\\u0010]\u001a\u001c\u0010\\\u001a\u00020@*\u00020@2\u0006\u0010\\\u001a\u00020^H\u0086\u0004¢\u0006\u0004\b\\\u0010_\u001a\u001c\u0010b\u001a\u00020#*\u00020\u00002\u0006\u00109\u001a\u00020\u0000H\u0086\u0004¢\u0006\u0004\b`\u0010a\u001a\u001c\u0010b\u001a\u00020#*\u00020\u00052\u0006\u00109\u001a\u00020\u0005H\u0086\u0004¢\u0006\u0004\bc\u0010d\u001a\u001c\u0010b\u001a\u000200*\u00020\b2\u0006\u00109\u001a\u00020\bH\u0086\u0004¢\u0006\u0004\be\u0010f\u001a\u001c\u0010b\u001a\u00020#*\u00020\u000b2\u0006\u00109\u001a\u00020\u000bH\u0086\u0004¢\u0006\u0004\bg\u0010h"}, d2 = {"Lkotlin/UByte;", "minimumValue", "coerceAtLeast-Kr8caGY", "(BB)B", "coerceAtLeast", "Lkotlin/UInt;", "coerceAtLeast-J1ME1BU", "(II)I", "Lkotlin/ULong;", "coerceAtLeast-eb3DHEI", "(JJ)J", "Lkotlin/UShort;", "coerceAtLeast-5PvTz6A", "(SS)S", "maximumValue", "coerceAtMost-Kr8caGY", "coerceAtMost", "coerceAtMost-J1ME1BU", "coerceAtMost-eb3DHEI", "coerceAtMost-5PvTz6A", "coerceIn-b33U2AM", "(BBB)B", "coerceIn", "coerceIn-WZ9TVnA", "(III)I", "Lkotlin/ranges/ClosedRange;", "range", "coerceIn-wuiCnnA", "(ILkotlin/ranges/ClosedRange;)I", "coerceIn-sambcqE", "(JJJ)J", "coerceIn-JPwROB0", "(JLkotlin/ranges/ClosedRange;)J", "coerceIn-VKSA0NQ", "(SSS)S", "Lkotlin/ranges/UIntRange;", "value", "", "contains-68kG9v0", "(Lkotlin/ranges/UIntRange;B)Z", "contains", "element", "contains-biwQdVI", "(Lkotlin/ranges/UIntRange;Lkotlin/UInt;)Z", "contains-fz5IDCE", "(Lkotlin/ranges/UIntRange;J)Z", "contains-ZsK3CEQ", "(Lkotlin/ranges/UIntRange;S)Z", "Lkotlin/ranges/ULongRange;", "contains-ULb-yJY", "(Lkotlin/ranges/ULongRange;B)Z", "contains-Gab390E", "(Lkotlin/ranges/ULongRange;I)Z", "contains-GYNo2lE", "(Lkotlin/ranges/ULongRange;Lkotlin/ULong;)Z", "contains-uhHAxoY", "(Lkotlin/ranges/ULongRange;S)Z", "to", "Lkotlin/ranges/UIntProgression;", "downTo-Kr8caGY", "(BB)Lkotlin/ranges/UIntProgression;", "downTo", "downTo-J1ME1BU", "(II)Lkotlin/ranges/UIntProgression;", "Lkotlin/ranges/ULongProgression;", "downTo-eb3DHEI", "(JJ)Lkotlin/ranges/ULongProgression;", "downTo-5PvTz6A", "(SS)Lkotlin/ranges/UIntProgression;", "first", "(Lkotlin/ranges/UIntProgression;)I", "(Lkotlin/ranges/ULongProgression;)J", "firstOrNull", "(Lkotlin/ranges/UIntProgression;)Lkotlin/UInt;", "(Lkotlin/ranges/ULongProgression;)Lkotlin/ULong;", "last", "lastOrNull", "random", "(Lkotlin/ranges/UIntRange;)I", "Lkotlin/random/Random;", "(Lkotlin/ranges/UIntRange;Lkotlin/random/Random;)I", "(Lkotlin/ranges/ULongRange;)J", "(Lkotlin/ranges/ULongRange;Lkotlin/random/Random;)J", "randomOrNull", "(Lkotlin/ranges/UIntRange;)Lkotlin/UInt;", "(Lkotlin/ranges/UIntRange;Lkotlin/random/Random;)Lkotlin/UInt;", "(Lkotlin/ranges/ULongRange;)Lkotlin/ULong;", "(Lkotlin/ranges/ULongRange;Lkotlin/random/Random;)Lkotlin/ULong;", "reversed", "(Lkotlin/ranges/UIntProgression;)Lkotlin/ranges/UIntProgression;", "(Lkotlin/ranges/ULongProgression;)Lkotlin/ranges/ULongProgression;", "", "step", "(Lkotlin/ranges/UIntProgression;I)Lkotlin/ranges/UIntProgression;", "", "(Lkotlin/ranges/ULongProgression;J)Lkotlin/ranges/ULongProgression;", "until-Kr8caGY", "(BB)Lkotlin/ranges/UIntRange;", "until", "until-J1ME1BU", "(II)Lkotlin/ranges/UIntRange;", "until-eb3DHEI", "(JJ)Lkotlin/ranges/ULongRange;", "until-5PvTz6A", "(SS)Lkotlin/ranges/UIntRange;"}, k = 5, mv = {1, 9, 0}, xi = 49, xs = "kotlin/ranges/URangesKt")
public class URangesKt___URangesKt {
    public static final int first(UIntProgression uIntProgression) {
        Intrinsics.checkNotNullParameter(uIntProgression, "");
        if (uIntProgression.isEmpty()) {
            StringBuilder sb = new StringBuilder("Progression ");
            sb.append(uIntProgression);
            sb.append(" is empty.");
            throw new NoSuchElementException(sb.toString());
        }
        return uIntProgression.getFirst();
    }

    public static final long first(ULongProgression uLongProgression) {
        Intrinsics.checkNotNullParameter(uLongProgression, "");
        if (uLongProgression.isEmpty()) {
            StringBuilder sb = new StringBuilder("Progression ");
            sb.append(uLongProgression);
            sb.append(" is empty.");
            throw new NoSuchElementException(sb.toString());
        }
        return uLongProgression.getFirst();
    }

    public static final UInt firstOrNull(UIntProgression uIntProgression) {
        Intrinsics.checkNotNullParameter(uIntProgression, "");
        if (uIntProgression.isEmpty()) {
            return null;
        }
        return UInt.m1965boximpl(uIntProgression.getFirst());
    }

    public static final ULong firstOrNull(ULongProgression uLongProgression) {
        Intrinsics.checkNotNullParameter(uLongProgression, "");
        if (uLongProgression.isEmpty()) {
            return null;
        }
        return ULong.m2044boximpl(uLongProgression.getFirst());
    }

    public static final int last(UIntProgression uIntProgression) {
        Intrinsics.checkNotNullParameter(uIntProgression, "");
        if (uIntProgression.isEmpty()) {
            StringBuilder sb = new StringBuilder("Progression ");
            sb.append(uIntProgression);
            sb.append(" is empty.");
            throw new NoSuchElementException(sb.toString());
        }
        return uIntProgression.getLast();
    }

    public static final long last(ULongProgression uLongProgression) {
        Intrinsics.checkNotNullParameter(uLongProgression, "");
        if (uLongProgression.isEmpty()) {
            StringBuilder sb = new StringBuilder("Progression ");
            sb.append(uLongProgression);
            sb.append(" is empty.");
            throw new NoSuchElementException(sb.toString());
        }
        return uLongProgression.getLast();
    }

    public static final UInt lastOrNull(UIntProgression uIntProgression) {
        Intrinsics.checkNotNullParameter(uIntProgression, "");
        if (uIntProgression.isEmpty()) {
            return null;
        }
        return UInt.m1965boximpl(uIntProgression.getLast());
    }

    public static final ULong lastOrNull(ULongProgression uLongProgression) {
        Intrinsics.checkNotNullParameter(uLongProgression, "");
        if (uLongProgression.isEmpty()) {
            return null;
        }
        return ULong.m2044boximpl(uLongProgression.getLast());
    }

    private static final int random(UIntRange uIntRange) {
        Intrinsics.checkNotNullParameter(uIntRange, "");
        return URangesKt.random(uIntRange, Random.INSTANCE);
    }

    private static final long random(ULongRange uLongRange) {
        Intrinsics.checkNotNullParameter(uLongRange, "");
        return URangesKt.random(uLongRange, Random.INSTANCE);
    }

    public static final int random(UIntRange uIntRange, Random random) {
        Intrinsics.checkNotNullParameter(uIntRange, "");
        Intrinsics.checkNotNullParameter(random, "");
        try {
            return URandomKt.nextUInt(random, uIntRange);
        } catch (IllegalArgumentException e) {
            throw new NoSuchElementException(e.getMessage());
        }
    }

    public static final long random(ULongRange uLongRange, Random random) {
        Intrinsics.checkNotNullParameter(uLongRange, "");
        Intrinsics.checkNotNullParameter(random, "");
        try {
            return URandomKt.nextULong(random, uLongRange);
        } catch (IllegalArgumentException e) {
            throw new NoSuchElementException(e.getMessage());
        }
    }

    private static final UInt randomOrNull(UIntRange uIntRange) {
        Intrinsics.checkNotNullParameter(uIntRange, "");
        return URangesKt.randomOrNull(uIntRange, Random.INSTANCE);
    }

    private static final ULong randomOrNull(ULongRange uLongRange) {
        Intrinsics.checkNotNullParameter(uLongRange, "");
        return URangesKt.randomOrNull(uLongRange, Random.INSTANCE);
    }

    public static final UInt randomOrNull(UIntRange uIntRange, Random random) {
        Intrinsics.checkNotNullParameter(uIntRange, "");
        Intrinsics.checkNotNullParameter(random, "");
        if (uIntRange.isEmpty()) {
            return null;
        }
        return UInt.m1965boximpl(URandomKt.nextUInt(random, uIntRange));
    }

    public static final ULong randomOrNull(ULongRange uLongRange, Random random) {
        Intrinsics.checkNotNullParameter(uLongRange, "");
        Intrinsics.checkNotNullParameter(random, "");
        if (uLongRange.isEmpty()) {
            return null;
        }
        return ULong.m2044boximpl(URandomKt.nextULong(random, uLongRange));
    }

    /* JADX INFO: renamed from: contains-biwQdVI */
    private static final boolean m3137containsbiwQdVI(UIntRange uIntRange, UInt uInt) {
        Intrinsics.checkNotNullParameter(uIntRange, "");
        return uInt != null && uIntRange.m3105containsWZ4Q5Ns(uInt.getData());
    }

    /* JADX INFO: renamed from: contains-GYNo2lE */
    private static final boolean m3133containsGYNo2lE(ULongRange uLongRange, ULong uLong) {
        Intrinsics.checkNotNullParameter(uLongRange, "");
        return uLong != null && uLongRange.m3114containsVKZWuLQ(uLong.getData());
    }

    /* JADX INFO: renamed from: contains-68kG9v0 */
    public static final boolean m3132contains68kG9v0(UIntRange uIntRange, byte b) {
        Intrinsics.checkNotNullParameter(uIntRange, "");
        return uIntRange.m3105containsWZ4Q5Ns(UInt.m1971constructorimpl(b & 255));
    }

    /* JADX INFO: renamed from: contains-ULb-yJY */
    public static final boolean m3135containsULbyJY(ULongRange uLongRange, byte b) {
        Intrinsics.checkNotNullParameter(uLongRange, "");
        return uLongRange.m3114containsVKZWuLQ(ULong.m2050constructorimpl(((long) b) & 255));
    }

    /* JADX INFO: renamed from: contains-Gab390E */
    public static final boolean m3134containsGab390E(ULongRange uLongRange, int i) {
        Intrinsics.checkNotNullParameter(uLongRange, "");
        return uLongRange.m3114containsVKZWuLQ(ULong.m2050constructorimpl(((long) i) & KeyboardMap.kValueMask));
    }

    /* JADX INFO: renamed from: contains-fz5IDCE */
    public static final boolean m3138containsfz5IDCE(UIntRange uIntRange, long j) {
        Intrinsics.checkNotNullParameter(uIntRange, "");
        return ULong.m2050constructorimpl(j >>> 32) == 0 && uIntRange.m3105containsWZ4Q5Ns(UInt.m1971constructorimpl((int) j));
    }

    /* JADX INFO: renamed from: contains-ZsK3CEQ */
    public static final boolean m3136containsZsK3CEQ(UIntRange uIntRange, short s) {
        Intrinsics.checkNotNullParameter(uIntRange, "");
        return uIntRange.m3105containsWZ4Q5Ns(UInt.m1971constructorimpl(s & UShort.MAX_VALUE));
    }

    /* JADX INFO: renamed from: contains-uhHAxoY */
    public static final boolean m3139containsuhHAxoY(ULongRange uLongRange, short s) {
        Intrinsics.checkNotNullParameter(uLongRange, "");
        return uLongRange.m3114containsVKZWuLQ(ULong.m2050constructorimpl(((long) s) & 65535));
    }

    /* JADX INFO: renamed from: downTo-Kr8caGY */
    public static final UIntProgression m3142downToKr8caGY(byte b, byte b2) {
        return UIntProgression.INSTANCE.m3102fromClosedRangeNkh28Cs(UInt.m1971constructorimpl(b & 255), UInt.m1971constructorimpl(b2 & 255), -1);
    }

    /* JADX INFO: renamed from: downTo-J1ME1BU */
    public static final UIntProgression m3141downToJ1ME1BU(int i, int i2) {
        return UIntProgression.INSTANCE.m3102fromClosedRangeNkh28Cs(i, i2, -1);
    }

    /* JADX INFO: renamed from: downTo-eb3DHEI */
    public static final ULongProgression m3143downToeb3DHEI(long j, long j2) {
        return ULongProgression.INSTANCE.m3111fromClosedRange7ftBX0g(j, j2, -1L);
    }

    /* JADX INFO: renamed from: downTo-5PvTz6A */
    public static final UIntProgression m3140downTo5PvTz6A(short s, short s2) {
        return UIntProgression.INSTANCE.m3102fromClosedRangeNkh28Cs(UInt.m1971constructorimpl(s & UShort.MAX_VALUE), UInt.m1971constructorimpl(s2 & UShort.MAX_VALUE), -1);
    }

    public static final UIntProgression reversed(UIntProgression uIntProgression) {
        Intrinsics.checkNotNullParameter(uIntProgression, "");
        return UIntProgression.INSTANCE.m3102fromClosedRangeNkh28Cs(uIntProgression.getLast(), uIntProgression.getFirst(), -uIntProgression.getStep());
    }

    public static final ULongProgression reversed(ULongProgression uLongProgression) {
        Intrinsics.checkNotNullParameter(uLongProgression, "");
        return ULongProgression.INSTANCE.m3111fromClosedRange7ftBX0g(uLongProgression.getLast(), uLongProgression.getFirst(), -uLongProgression.getStep());
    }

    public static final UIntProgression step(UIntProgression uIntProgression, int i) {
        Intrinsics.checkNotNullParameter(uIntProgression, "");
        RangesKt.checkStepIsPositive(i > 0, Integer.valueOf(i));
        UIntProgression.Companion companion = UIntProgression.INSTANCE;
        int first = uIntProgression.getFirst();
        int last = uIntProgression.getLast();
        if (uIntProgression.getStep() <= 0) {
            i = -i;
        }
        return companion.m3102fromClosedRangeNkh28Cs(first, last, i);
    }

    public static final ULongProgression step(ULongProgression uLongProgression, long j) {
        Intrinsics.checkNotNullParameter(uLongProgression, "");
        RangesKt.checkStepIsPositive(j > 0, Long.valueOf(j));
        ULongProgression.Companion companion = ULongProgression.INSTANCE;
        long first = uLongProgression.getFirst();
        long last = uLongProgression.getLast();
        if (uLongProgression.getStep() <= 0) {
            j = -j;
        }
        return companion.m3111fromClosedRange7ftBX0g(first, last, j);
    }

    /* JADX INFO: renamed from: until-Kr8caGY */
    public static final UIntRange m3146untilKr8caGY(byte b, byte b2) {
        return Intrinsics.compare(b2 & 255, 0) <= 0 ? UIntRange.INSTANCE.getEMPTY() : new UIntRange(UInt.m1971constructorimpl(b & 255), UInt.m1971constructorimpl(UInt.m1971constructorimpl(r3) - 1), null);
    }

    /* JADX INFO: renamed from: until-J1ME1BU */
    public static final UIntRange m3145untilJ1ME1BU(int i, int i2) {
        return Integer.compare(i2 ^ Integer.MIN_VALUE, 0 ^ Integer.MIN_VALUE) <= 0 ? UIntRange.INSTANCE.getEMPTY() : new UIntRange(i, UInt.m1971constructorimpl(i2 - 1), null);
    }

    /* JADX INFO: renamed from: until-eb3DHEI */
    public static final ULongRange m3147untileb3DHEI(long j, long j2) {
        return Long.compare(j2 ^ Long.MIN_VALUE, 0 ^ Long.MIN_VALUE) <= 0 ? ULongRange.INSTANCE.getEMPTY() : new ULongRange(j, ULong.m2050constructorimpl(j2 - ULong.m2050constructorimpl(1L)), null);
    }

    /* JADX INFO: renamed from: until-5PvTz6A */
    public static final UIntRange m3144until5PvTz6A(short s, short s2) {
        return Intrinsics.compare(s2 & UShort.MAX_VALUE, 0) <= 0 ? UIntRange.INSTANCE.getEMPTY() : new UIntRange(UInt.m1971constructorimpl(s & UShort.MAX_VALUE), UInt.m1971constructorimpl(UInt.m1971constructorimpl(r3) - 1), null);
    }

    /* JADX INFO: renamed from: coerceAtLeast-J1ME1BU */
    public static final int m3119coerceAtLeastJ1ME1BU(int i, int i2) {
        return Integer.compare(i ^ Integer.MIN_VALUE, i2 ^ Integer.MIN_VALUE) < 0 ? i2 : i;
    }

    /* JADX INFO: renamed from: coerceAtLeast-eb3DHEI */
    public static final long m3121coerceAtLeasteb3DHEI(long j, long j2) {
        return Long.compare(j ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE) < 0 ? j2 : j;
    }

    /* JADX INFO: renamed from: coerceAtLeast-Kr8caGY */
    public static final byte m3120coerceAtLeastKr8caGY(byte b, byte b2) {
        return Intrinsics.compare(b & 255, b2 & 255) < 0 ? b2 : b;
    }

    /* JADX INFO: renamed from: coerceAtLeast-5PvTz6A */
    public static final short m3118coerceAtLeast5PvTz6A(short s, short s2) {
        return Intrinsics.compare(s & UShort.MAX_VALUE, 65535 & s2) < 0 ? s2 : s;
    }

    /* JADX INFO: renamed from: coerceAtMost-J1ME1BU */
    public static final int m3123coerceAtMostJ1ME1BU(int i, int i2) {
        return Integer.compare(i ^ Integer.MIN_VALUE, i2 ^ Integer.MIN_VALUE) > 0 ? i2 : i;
    }

    /* JADX INFO: renamed from: coerceAtMost-eb3DHEI */
    public static final long m3125coerceAtMosteb3DHEI(long j, long j2) {
        return Long.compare(j ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE) > 0 ? j2 : j;
    }

    /* JADX INFO: renamed from: coerceAtMost-Kr8caGY */
    public static final byte m3124coerceAtMostKr8caGY(byte b, byte b2) {
        return Intrinsics.compare(b & 255, b2 & 255) > 0 ? b2 : b;
    }

    /* JADX INFO: renamed from: coerceAtMost-5PvTz6A */
    public static final short m3122coerceAtMost5PvTz6A(short s, short s2) {
        return Intrinsics.compare(s & UShort.MAX_VALUE, 65535 & s2) > 0 ? s2 : s;
    }

    /* JADX INFO: renamed from: coerceIn-WZ9TVnA */
    public static final int m3128coerceInWZ9TVnA(int i, int i2, int i3) {
        if (Integer.compare(i2 ^ Integer.MIN_VALUE, i3 ^ Integer.MIN_VALUE) <= 0) {
            return Integer.compare(i ^ Integer.MIN_VALUE, i2 ^ Integer.MIN_VALUE) < 0 ? i2 : Integer.compare(i ^ Integer.MIN_VALUE, i3 ^ Integer.MIN_VALUE) > 0 ? i3 : i;
        }
        StringBuilder sb = new StringBuilder("Cannot coerce value to an empty range: maximum ");
        sb.append((Object) UInt.m2017toStringimpl(i3));
        sb.append(" is less than minimum ");
        sb.append((Object) UInt.m2017toStringimpl(i2));
        sb.append('.');
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX INFO: renamed from: coerceIn-sambcqE */
    public static final long m3130coerceInsambcqE(long j, long j2, long j3) {
        if (Long.compare(j2 ^ Long.MIN_VALUE, j3 ^ Long.MIN_VALUE) <= 0) {
            return Long.compare(j ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE) < 0 ? j2 : Long.compare(j ^ Long.MIN_VALUE, j3 ^ Long.MIN_VALUE) > 0 ? j3 : j;
        }
        StringBuilder sb = new StringBuilder("Cannot coerce value to an empty range: maximum ");
        sb.append((Object) ULong.m2096toStringimpl(j3));
        sb.append(" is less than minimum ");
        sb.append((Object) ULong.m2096toStringimpl(j2));
        sb.append('.');
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX INFO: renamed from: coerceIn-b33U2AM */
    public static final byte m3129coerceInb33U2AM(byte b, byte b2, byte b3) {
        int i = b2 & 255;
        int i2 = b3 & 255;
        if (Intrinsics.compare(i, i2) <= 0) {
            int i3 = b & 255;
            return Intrinsics.compare(i3, i) < 0 ? b2 : Intrinsics.compare(i3, i2) > 0 ? b3 : b;
        }
        StringBuilder sb = new StringBuilder("Cannot coerce value to an empty range: maximum ");
        sb.append((Object) UByte.m1934toStringimpl(b3));
        sb.append(" is less than minimum ");
        sb.append((Object) UByte.m1934toStringimpl(b2));
        sb.append('.');
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX INFO: renamed from: coerceIn-VKSA0NQ */
    public static final short m3127coerceInVKSA0NQ(short s, short s2, short s3) {
        int i = s2 & UShort.MAX_VALUE;
        int i2 = s3 & UShort.MAX_VALUE;
        if (Intrinsics.compare(i, i2) <= 0) {
            int i3 = 65535 & s;
            return Intrinsics.compare(i3, i) < 0 ? s2 : Intrinsics.compare(i3, i2) > 0 ? s3 : s;
        }
        StringBuilder sb = new StringBuilder("Cannot coerce value to an empty range: maximum ");
        sb.append((Object) UShort.m2201toStringimpl(s3));
        sb.append(" is less than minimum ");
        sb.append((Object) UShort.m2201toStringimpl(s2));
        sb.append('.');
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX INFO: renamed from: coerceIn-wuiCnnA */
    public static final int m3131coerceInwuiCnnA(int i, ClosedRange<UInt> closedRange) {
        Intrinsics.checkNotNullParameter(closedRange, "");
        if (closedRange instanceof ClosedFloatingPointRange) {
            return ((UInt) RangesKt.coerceIn(UInt.m1965boximpl(i), (ClosedFloatingPointRange<UInt>) closedRange)).getData();
        }
        if (!closedRange.isEmpty()) {
            return Integer.compare(i ^ Integer.MIN_VALUE, ((UInt) closedRange.getStart()).getData() ^ Integer.MIN_VALUE) < 0 ? ((UInt) closedRange.getStart()).getData() : Integer.compare(i ^ Integer.MIN_VALUE, ((UInt) closedRange.getEndInclusive()).getData() ^ Integer.MIN_VALUE) > 0 ? ((UInt) closedRange.getEndInclusive()).getData() : i;
        }
        StringBuilder sb = new StringBuilder("Cannot coerce value to an empty range: ");
        sb.append(closedRange);
        sb.append('.');
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX INFO: renamed from: coerceIn-JPwROB0 */
    public static final long m3126coerceInJPwROB0(long j, ClosedRange<ULong> closedRange) {
        Intrinsics.checkNotNullParameter(closedRange, "");
        if (closedRange instanceof ClosedFloatingPointRange) {
            return ((ULong) RangesKt.coerceIn(ULong.m2044boximpl(j), (ClosedFloatingPointRange<ULong>) closedRange)).getData();
        }
        if (!closedRange.isEmpty()) {
            return Long.compare(j ^ Long.MIN_VALUE, ((ULong) closedRange.getStart()).getData() ^ Long.MIN_VALUE) < 0 ? ((ULong) closedRange.getStart()).getData() : Long.compare(j ^ Long.MIN_VALUE, ((ULong) closedRange.getEndInclusive()).getData() ^ Long.MIN_VALUE) > 0 ? ((ULong) closedRange.getEndInclusive()).getData() : j;
        }
        StringBuilder sb = new StringBuilder("Cannot coerce value to an empty range: ");
        sb.append(closedRange);
        sb.append('.');
        throw new IllegalArgumentException(sb.toString());
    }
}
