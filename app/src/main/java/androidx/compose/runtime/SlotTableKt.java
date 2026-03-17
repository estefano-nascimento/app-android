package androidx.compose.runtime;

import com.appsamurai.storyly.exoplayer2.common.C;
import java.util.ArrayList;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a3\u0010\b\u001a\u00020\u0000*\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\b\u0010\t"}, d2 = {"", "p0", "ColorUtils", "(I)I", "Ljava/util/ArrayList;", "Landroidx/compose/runtime/Anchor;", "Lkotlin/collections/ColorUtilsCompanion;", "p1", "ColorUtilsCompanion", "(Ljava/util/ArrayList;II)I"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SlotTableKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final int ColorUtils(int i) {
        switch (i) {
            case 0:
                return 0;
            case 1:
            case 2:
            case 4:
                return 1;
            case 3:
            case 5:
            case 6:
                return 2;
            default:
                return 3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int ColorUtilsCompanion(ArrayList<Anchor> arrayList, int i, int i2) {
        int size = arrayList.size() - 1;
        int i3 = 0;
        while (i3 <= size) {
            int i4 = (i3 + size) >>> 1;
            int i5 = arrayList.get(i4).ColorUtilsCompanion;
            if (i5 < 0) {
                i5 += i2;
            }
            int iCompare = Intrinsics.compare(i5, i);
            if (iCompare < 0) {
                i3 = i4 + 1;
            } else {
                if (iCompare <= 0) {
                    return i4;
                }
                size = i4 - 1;
            }
        }
        return -(i3 + 1);
    }

    public static final /* synthetic */ int FlutterError(int[] iArr, int i) {
        int i2 = i * 5;
        if (i2 >= iArr.length) {
            return iArr.length;
        }
        return ColorUtils(iArr[i2 + 1] >> 29) + iArr[i2 + 4];
    }

    public static final /* synthetic */ boolean ColorUtilsCompanion(int[] iArr, int i) {
        return (iArr[(i * 5) + 1] & 201326592) != 0;
    }

    public static final /* synthetic */ boolean ColorUtils(int[] iArr, int i) {
        return (iArr[(i * 5) + 1] & 67108864) != 0;
    }

    public static final /* synthetic */ int IsEnabledMessage(int[] iArr, int i) {
        return iArr[(i * 5) + 4];
    }

    public static final /* synthetic */ Anchor IsEnabledMessage(ArrayList arrayList, int i, int i2) {
        int iColorUtilsCompanion = ColorUtilsCompanion((ArrayList<Anchor>) arrayList, i, i2);
        if (iColorUtilsCompanion >= 0) {
            return (Anchor) arrayList.get(iColorUtilsCompanion);
        }
        return null;
    }

    public static final /* synthetic */ int IsEnabledMessageCompanion(int[] iArr, int i) {
        return iArr[(i * 5) + 1];
    }

    public static final /* synthetic */ int WakelockPlusApi(int[] iArr, int i) {
        return iArr[(i * 5) + 3];
    }

    public static final /* synthetic */ boolean ToggleMessage(int[] iArr, int i) {
        return (iArr[(i * 5) + 1] & 268435456) != 0;
    }

    public static final /* synthetic */ boolean WakelockPlusApiCompanion(int[] iArr, int i) {
        return (iArr[(i * 5) + 1] & C.BUFFER_FLAG_FIRST_SAMPLE) != 0;
    }

    public static final /* synthetic */ boolean ToggleMessageCompanion(int[] iArr, int i) {
        return (iArr[(i * 5) + 1] & 536870912) != 0;
    }

    public static final /* synthetic */ void FlutterError(int[] iArr, int i, int i2, boolean z, boolean z2, boolean z3, int i3, int i4) {
        int i5 = z ? 1073741824 : 0;
        int i6 = z2 ? 536870912 : 0;
        int i7 = z3 ? 268435456 : 0;
        int i8 = i * 5;
        iArr[i8] = i2;
        iArr[i8 + 1] = i5 | i6 | i7;
        iArr[i8 + 2] = i3;
        iArr[i8 + 3] = 0;
        iArr[i8 + 4] = i4;
    }

    public static final /* synthetic */ boolean Messages_gKt(int[] iArr, int i) {
        return (iArr[(i * 5) + 1] & 1073741824) != 0;
    }

    public static final /* synthetic */ int WakelockPlusApiCompanionExternalSyntheticLambda1(int[] iArr, int i) {
        return iArr[i * 5];
    }

    public static final /* synthetic */ int IsEnabledMessageCompanion(ArrayList arrayList, int i, int i2) {
        int iColorUtilsCompanion = ColorUtilsCompanion((ArrayList<Anchor>) arrayList, i, i2);
        return iColorUtilsCompanion < 0 ? -(iColorUtilsCompanion + 1) : iColorUtilsCompanion;
    }

    public static final /* synthetic */ int WakelockPlusApiCompanionExternalSyntheticLambda0(int[] iArr, int i) {
        return iArr[(i * 5) + 1] & 67108863;
    }

    public static final /* synthetic */ int WakelockPlusApiCodec(int[] iArr, int i) {
        return iArr[(i * 5) + 4];
    }

    public static final /* synthetic */ int WakelockPlusApiCompanioncodec2(int[] iArr, int i) {
        int i2 = i * 5;
        return iArr[i2 + 4] + ColorUtils(iArr[i2 + 1] >> 30);
    }

    public static final /* synthetic */ int ArtificialStackFrames(int[] iArr, int i) {
        return iArr[(i * 5) + 2];
    }

    public static final /* synthetic */ int ICustomTabsCallback(int[] iArr, int i) {
        int i2 = i * 5;
        return iArr[i2 + 4] + ColorUtils(iArr[i2 + 1] >> 28);
    }

    public static final /* synthetic */ void ColorUtilsCompanion(int[] iArr, int i, boolean z) {
        int i2 = (i * 5) + 1;
        if (z) {
            iArr[i2] = iArr[i2] | 67108864;
        } else {
            iArr[i2] = iArr[i2] & (-67108865);
        }
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(int[] iArr, int i, int i2) {
        iArr[(i * 5) + 4] = i2;
    }

    public static final /* synthetic */ void ColorUtils(int[] iArr, int i, int i2) {
        if (i2 >= 0) {
            iArr[(i * 5) + 3] = i2;
        } else {
            ComposerKt.IsEnabledMessage("Check failed".toString());
            throw new KotlinNothingValueException();
        }
    }

    public static final /* synthetic */ void ICustomTabsCallbackDefault(int[] iArr, int i) {
        int i2 = (i * 5) + 1;
        iArr[i2] = iArr[i2] | C.BUFFER_FLAG_FIRST_SAMPLE;
    }

    public static final /* synthetic */ void FlutterError(int[] iArr, int i, int i2) {
        if (i2 >= 0 && i2 < 67108863) {
            int i3 = (i * 5) + 1;
            iArr[i3] = i2 | (iArr[i3] & (-67108864));
        } else {
            ComposerKt.IsEnabledMessage("Check failed".toString());
            throw new KotlinNothingValueException();
        }
    }

    public static final /* synthetic */ void ColorUtilsCompanion(int[] iArr, int i, int i2) {
        iArr[(i * 5) + 2] = i2;
    }
}
