package androidx.compose.material3;

import java.text.NumberFormat;
import java.util.Locale;
import java.util.WeakHashMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\" \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004*\n\u0010\u0003\"\u00020\u00062\u00020\u0006*\u001e\b\u0000\u0010\t\u001a\u0004\b\u0000\u0010\u0007\"\b\u0012\u0004\u0012\u00028\u00000\b2\b\u0012\u0004\u0012\u00028\u00000\b"}, d2 = {"Ljava/util/WeakHashMap;", "", "Ljava/text/NumberFormat;", "ColorUtilsCompanion", "Ljava/util/WeakHashMap;", "IsEnabledMessage", "Ljava/util/Locale;", "V", "Ljava/util/concurrent/atomic/AtomicReference;", "FlutterError"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ActualJvm_jvmKt {
    private static final WeakHashMap<String, NumberFormat> ColorUtilsCompanion = new WeakHashMap<>();

    public static /* synthetic */ String ColorUtilsCompanion(int i, int i2, int i3, int i4) {
        if ((i4 & 1) != 0) {
            i2 = 1;
        }
        if ((i4 & 2) != 0) {
            i3 = 40;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(i2);
        sb.append('.');
        sb.append(i3);
        sb.append('.');
        sb.append(false);
        sb.append('.');
        sb.append(Locale.getDefault().toLanguageTag());
        String string = sb.toString();
        WeakHashMap<String, NumberFormat> weakHashMap = ColorUtilsCompanion;
        NumberFormat integerInstance = weakHashMap.get(string);
        if (integerInstance == null) {
            integerInstance = NumberFormat.getIntegerInstance();
            integerInstance.setGroupingUsed(false);
            integerInstance.setMinimumIntegerDigits(i2);
            integerInstance.setMaximumIntegerDigits(i3);
            weakHashMap.put(string, integerInstance);
        }
        return integerInstance.format(Integer.valueOf(i));
    }
}
