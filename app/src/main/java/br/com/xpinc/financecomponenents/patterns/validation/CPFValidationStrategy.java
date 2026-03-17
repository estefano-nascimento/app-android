package br.com.xpinc.financecomponenents.patterns.validation;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\r2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u000e\u0010\u0011J\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\bJ\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\bJ\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\b"}, d2 = {"Lbr/com/xpinc/financecomponenents/patterns/validation/CPFValidationStrategy;", "", "<init>", "()V", "", "p0", "", "ColorUtils", "(Ljava/lang/String;)Z", "ToggleMessageCompanion", "ColorUtilsCompanion", "(Ljava/lang/String;)Ljava/lang/String;", "", "", "FlutterError", "(Ljava/util/List;)I", "p1", "(ILjava/util/List;)I", "IsEnabledMessage", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CPFValidationStrategy {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    @Inject
    public CPFValidationStrategy() {
    }

    public final boolean ColorUtils(String p0) throws IOException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        String str = p0;
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < str.length(); i2++) {
            int i3 = IsEnabledMessage + 19;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            char cCharAt = str.charAt(i2);
            if (!CollectionsKt.listOf((Object[]) new Character[]{'.', '-'}).contains(Character.valueOf(cCharAt))) {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        if (FlutterError(string)) {
            return false;
        }
        int i5 = IsEnabledMessage + 27;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            if (IsEnabledMessage(string)) {
                return true;
            }
        } else if (IsEnabledMessage(string)) {
            return false;
        }
        if (!(!IsEnabledMessageCompanion(string))) {
            return false;
        }
        boolean zToggleMessageCompanion = ToggleMessageCompanion(string);
        int i6 = IsEnabledMessage + 103;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return zToggleMessageCompanion;
    }

    private final boolean ToggleMessageCompanion(String p0) {
        int i = 2 % 2;
        String strSubstring = StringsKt.substring(p0, new IntRange(0, 8));
        boolean zAreEqual = Intrinsics.areEqual(ColorUtilsCompanion(strSubstring), StringsKt.substring(p0, new IntRange(9, 10)));
        int i2 = FlutterError + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return zAreEqual;
    }

    private static String ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        String str = p0;
        ArrayList arrayList = new ArrayList(str.length());
        int i2 = FlutterError + 93;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = 0;
        while (i4 < str.length()) {
            int i5 = IsEnabledMessage + 29;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                arrayList.add(Integer.valueOf(Integer.parseInt(String.valueOf(str.charAt(i4)))));
                i4 += 44;
            } else {
                arrayList.add(Integer.valueOf(Integer.parseInt(String.valueOf(str.charAt(i4)))));
                i4++;
            }
        }
        ArrayList arrayList2 = arrayList;
        int iFlutterError = FlutterError(arrayList2);
        int iFlutterError2 = FlutterError(iFlutterError, arrayList2);
        StringBuilder sb = new StringBuilder();
        sb.append(iFlutterError);
        sb.append(iFlutterError2);
        String string = sb.toString();
        int i6 = FlutterError + 19;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return string;
    }

    private static int FlutterError(List<Integer> p0) {
        List list;
        Iterator it;
        int iIntValue;
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            list = CollectionsKt.toList(RangesKt.downTo(82, 5));
            it = CollectionsKt.withIndex(p0).iterator();
            iIntValue = 1;
        } else {
            list = CollectionsKt.toList(RangesKt.downTo(10, 2));
            it = CollectionsKt.withIndex(p0).iterator();
            iIntValue = 0;
        }
        while (it.hasNext()) {
            IndexedValue indexedValue = (IndexedValue) it.next();
            iIntValue += ((Number) list.get(indexedValue.getIndex())).intValue() * ((Number) indexedValue.component2()).intValue();
        }
        int i3 = iIntValue % 11;
        if (i3 >= 2) {
            int i4 = 11 - i3;
            int i5 = FlutterError + 33;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return i4;
        }
        int i7 = FlutterError + 31;
        IsEnabledMessage = i7 % 128;
        return i7 % 2 != 0 ? 1 : 0;
    }

    private static int FlutterError(int p0, List<Integer> p1) {
        int i = 2 % 2;
        List listPlus = CollectionsKt.plus((Collection<? extends Integer>) p1, Integer.valueOf(p0));
        List list = CollectionsKt.toList(RangesKt.downTo(11, 2));
        int iIntValue = 0;
        for (IndexedValue indexedValue : CollectionsKt.withIndex(listPlus)) {
            iIntValue += ((Number) list.get(indexedValue.getIndex())).intValue() * ((Number) indexedValue.component2()).intValue();
            int i2 = IsEnabledMessage + 91;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
        }
        int i4 = iIntValue % 11;
        if (i4 >= 2) {
            return 11 - i4;
        }
        int i5 = IsEnabledMessage + 49;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return 0;
        }
        int i6 = 4 % 2;
        return 0;
    }

    private static boolean FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = p0;
        int i4 = 0;
        while (i4 < str.length()) {
            int i5 = FlutterError + 7;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                if (!Character.isDigit(str.charAt(i4))) {
                    return true;
                }
                i4++;
                int i6 = FlutterError + 103;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
            } else {
                if (!Character.isDigit(str.charAt(i4))) {
                    return true;
                }
                i4++;
                int i62 = FlutterError + 103;
                IsEnabledMessage = i62 % 128;
                int i72 = i62 % 2;
            }
        }
        return false;
    }

    private static boolean IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int length = p0.length();
        if (i3 == 0 ? length != 11 : length != 75) {
            return true;
        }
        int i4 = FlutterError + 11;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    private static boolean IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean zContains = CollectionsKt.listOf((Object[]) new String[]{"00000000000", "11111111111", "22222222222", "33333333333", "44444444444", "55555555555", "66666666666", "77777777777", "88888888888", "99999999999"}).contains(p0);
        int i4 = FlutterError + 37;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return zContains;
    }
}
