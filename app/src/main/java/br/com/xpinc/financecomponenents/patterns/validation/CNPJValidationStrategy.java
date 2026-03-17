package br.com.xpinc.financecomponenents.patterns.validation;

import com.fasterxml.jackson.core.JsonPointer;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\bJ\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\f"}, d2 = {"Lbr/com/xpinc/financecomponenents/patterns/validation/CNPJValidationStrategy;", "", "<init>", "()V", "", "p0", "", "ColorUtils", "(Ljava/lang/String;)Z", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "p1", "(ZLjava/lang/String;)Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CNPJValidationStrategy {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    @Inject
    public CNPJValidationStrategy() {
    }

    public static boolean ColorUtils(String p0) throws IOException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        String str = p0;
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (!CollectionsKt.listOf((Object[]) new Character[]{'.', '-', Character.valueOf(JsonPointer.SEPARATOR)}).contains(Character.valueOf(cCharAt))) {
                int i3 = IsEnabledMessageCompanion + 101;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    sb.append(cCharAt);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        if (!IsEnabledMessageCompanion(string)) {
            return false;
        }
        int i4 = FlutterError + 13;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        if (!ColorUtilsCompanion(string) || (!ColorUtils(true, string))) {
            return false;
        }
        int i6 = FlutterError + 7;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            if (!ColorUtils(false, string)) {
                return false;
            }
        } else if (!ColorUtils(false, string)) {
            return false;
        }
        int i7 = FlutterError + 95;
        IsEnabledMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
        return true;
    }

    private static boolean IsEnabledMessageCompanion(String p0) {
        boolean z;
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (p0.length() == 14) {
            int i4 = FlutterError + 109;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            z = true;
        } else {
            z = false;
        }
        int i6 = IsEnabledMessageCompanion + 87;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean ColorUtils(boolean r10, java.lang.String r11) {
        /*
            r0 = 2
            int r1 = r0 % r0
            r1 = 11
            r2 = 1
            if (r10 != r2) goto La
            r3 = r1
            goto Lc
        La:
            r3 = 12
        Lc:
            r4 = 0
            if (r10 != r2) goto L11
            r10 = r4
            goto L14
        L11:
            if (r10 != 0) goto L71
            r10 = r2
        L14:
            kotlin.ranges.IntProgression r5 = kotlin.ranges.RangesKt.downTo(r3, r4)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
            r6 = r4
        L1f:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L41
            r7 = r5
            kotlin.collections.IntIterator r7 = (kotlin.collections.IntIterator) r7
            int r7 = r7.nextInt()
            char r8 = r11.charAt(r7)
            java.lang.String r8 = java.lang.String.valueOf(r8)
            int r8 = java.lang.Integer.parseInt(r8)
            int r9 = r10 + 11
            int r9 = r9 - r7
            int r9 = r9 % 8
            int r9 = r9 + r0
            int r8 = r8 * r9
            int r6 = r6 + r8
            goto L1f
        L41:
            int r6 = r6 % r1
            if (r6 == 0) goto L5e
            int r10 = br.com.xpinc.financecomponenents.patterns.validation.CNPJValidationStrategy.IsEnabledMessageCompanion
            int r10 = r10 + 119
            int r5 = r10 % 128
            br.com.xpinc.financecomponenents.patterns.validation.CNPJValidationStrategy.FlutterError = r5
            int r10 = r10 % r0
            if (r6 == r2) goto L5e
            int r5 = r5 + 55
            int r10 = r5 % 128
            br.com.xpinc.financecomponenents.patterns.validation.CNPJValidationStrategy.IsEnabledMessageCompanion = r10
            int r5 = r5 % r0
            if (r5 == 0) goto L5b
            int r6 = r6 + 80
            goto L5f
        L5b:
            int r6 = 11 - r6
            goto L5f
        L5e:
            r6 = r4
        L5f:
            int r3 = r3 + r2
            char r10 = r11.charAt(r3)
            java.lang.String r10 = java.lang.String.valueOf(r10)
            int r10 = java.lang.Integer.parseInt(r10)
            if (r6 != r10) goto L6f
            goto L70
        L6f:
            r2 = r4
        L70:
            return r2
        L71:
            kotlin.NoWhenBranchMatchedException r10 = new kotlin.NoWhenBranchMatchedException
            r10.<init>()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financecomponenents.patterns.validation.CNPJValidationStrategy.ColorUtils(boolean, java.lang.String):boolean");
    }

    private static boolean ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        IntRange intRange = new IntRange(0, 9);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
        Iterator<Integer> it = intRange.iterator();
        int i2 = FlutterError + 57;
        while (true) {
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            if (!it.hasNext()) {
                break;
            }
            arrayList.add(StringsKt.repeat(String.valueOf(((IntIterator) it).nextInt()), 14));
            i2 = FlutterError + 13;
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(Boolean.valueOf(Intrinsics.areEqual(p0, (String) it2.next())));
        }
        ArrayList arrayList4 = arrayList3;
        if (!arrayList4.isEmpty()) {
            Iterator it3 = arrayList4.iterator();
            while (it3.hasNext()) {
                int i4 = FlutterError + 59;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                if (!(!((Boolean) it3.next()).booleanValue())) {
                    return false;
                }
            }
        }
        return true;
    }
}
