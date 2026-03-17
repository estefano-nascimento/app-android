package androidx.collection;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u001a\u0017\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a%\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005¢\u0006\u0004\b\u0002\u0010\u0007\u001a\u0017\u0010\b\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\u0003\u001a\u0017\u0010\t\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\u0003\u001a\u0017\u0010\n\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\n\u0010\u0003\"\u0014\u0010\u0002\u001a\u00020\u000b8\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\f\"\"\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u000e0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000f*\f\b\u0000\u0010\u0011\"\u00020\u00102\u00020\u0010*\f\b\u0000\u0010\u0012\"\u00020\u00102\u00020\u0010*\f\b\u0000\u0010\u0013\"\u00020\u00102\u00020\u0010"}, d2 = {"", "p0", "IsEnabledMessageCompanion", "(I)I", "K", "V", "Landroidx/collection/MutableScatterMap;", "()Landroidx/collection/MutableScatterMap;", "FlutterError", "IsEnabledMessage", "ColorUtils", "", "[J", "", "", "Landroidx/collection/MutableScatterMap;", "", "Bitmask", "Group", "StaticBitmask"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ScatterMapKt {
    public static final long[] IsEnabledMessageCompanion = {-9187201950435737345L, -1};
    private static final MutableScatterMap IsEnabledMessage = new MutableScatterMap(0);

    public static final int FlutterError(int i) {
        if (i == 0) {
            return 6;
        }
        return (i * 2) + 1;
    }

    public static final <K, V> MutableScatterMap<K, V> IsEnabledMessageCompanion() {
        return new MutableScatterMap<>(0, 1, null);
    }

    public static final int IsEnabledMessage(int i) {
        if (i > 0) {
            return (-1) >>> Integer.numberOfLeadingZeros(i);
        }
        return 0;
    }

    public static final int IsEnabledMessageCompanion(int i) {
        if (i == 7) {
            return 6;
        }
        return i - (i / 8);
    }

    public static final int ColorUtils(int i) {
        if (i == 7) {
            return 8;
        }
        return i + ((i - 1) / 7);
    }
}
