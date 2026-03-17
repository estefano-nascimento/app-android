package androidx.compose.ui.graphics;

import android.graphics.Shader;
import android.os.Build;
import androidx.compose.ui.geometry.Offset;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001aL\u0010\f\u001a\u00060\nj\u0002`\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\bH\u0000ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001aL\u0010\f\u001a\u00060\nj\u0002`\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\bH\u0000ø\u0001\u0000¢\u0006\u0004\b\f\u0010\u000e\u001a<\u0010\u000f\u001a\u00060\nj\u0002`\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003H\u0000ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001d\u0010\u0012\u001a\u00020\u00112\f\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a%\u0010\u0012\u001a\u00020\u00142\f\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0002\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0012\u0010\u0015\u001a7\u0010\u0012\u001a\u0004\u0018\u00010\u00162\u000e\u0010\u0001\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0012\u0010\u0017\u001a-\u0010\u0019\u001a\u00020\u00182\f\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u0019\u0010\u001a*\n\u0010\u0019\"\u00020\n2\u00020\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/geometry/Offset;", "p0", "p1", "", "Landroidx/compose/ui/graphics/Color;", "p2", "", "p3", "Landroidx/compose/ui/graphics/TileMode;", "p4", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/ColorUtils;", "IsEnabledMessage", "(JJLjava/util/List;Ljava/util/List;I)Landroid/graphics/Shader;", "(JFLjava/util/List;Ljava/util/List;I)Landroid/graphics/Shader;", "IsEnabledMessageCompanion", "(JLjava/util/List;Ljava/util/List;)Landroid/graphics/Shader;", "", "ColorUtilsCompanion", "(Ljava/util/List;)I", "", "(Ljava/util/List;I)[I", "", "(Ljava/util/List;Ljava/util/List;I)[F", "", "ColorUtils", "(Ljava/util/List;Ljava/util/List;)V"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AndroidShader_androidKt {
    public static final Shader IsEnabledMessage(long j, long j2, List<Color> list, List<Float> list2, int i) {
        ColorUtils(list, list2);
        int iColorUtilsCompanion = ColorUtilsCompanion(list);
        return new android.graphics.LinearGradient(Offset.ToggleMessage(j), Offset.Messages_gKt(j), Offset.ToggleMessage(j2), Offset.Messages_gKt(j2), ColorUtilsCompanion(list, iColorUtilsCompanion), ColorUtilsCompanion(list2, list, iColorUtilsCompanion), AndroidTileMode_androidKt.FlutterError(i));
    }

    public static final Shader IsEnabledMessage(long j, float f, List<Color> list, List<Float> list2, int i) {
        ColorUtils(list, list2);
        int iColorUtilsCompanion = ColorUtilsCompanion(list);
        return new android.graphics.RadialGradient(Offset.ToggleMessage(j), Offset.Messages_gKt(j), f, ColorUtilsCompanion(list, iColorUtilsCompanion), ColorUtilsCompanion(list2, list, iColorUtilsCompanion), AndroidTileMode_androidKt.FlutterError(i));
    }

    public static final Shader IsEnabledMessageCompanion(long j, List<Color> list, List<Float> list2) {
        ColorUtils(list, list2);
        int iColorUtilsCompanion = ColorUtilsCompanion(list);
        return new android.graphics.SweepGradient(Offset.ToggleMessage(j), Offset.Messages_gKt(j), ColorUtilsCompanion(list, iColorUtilsCompanion), ColorUtilsCompanion(list2, list, iColorUtilsCompanion));
    }

    private static int ColorUtilsCompanion(List<Color> list) {
        int i = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            return 0;
        }
        int lastIndex = CollectionsKt.getLastIndex(list);
        for (int i2 = 1; i2 < lastIndex; i2++) {
            if (Color.ToggleMessage(list.get(i2).Messages_gKt) == 0.0f) {
                i++;
            }
        }
        return i;
    }

    private static int[] ColorUtilsCompanion(List<Color> list, int i) {
        int i2;
        int i3 = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            int size = list.size();
            int[] iArr = new int[size];
            while (i3 < size) {
                iArr[i3] = ColorKt.FlutterError(list.get(i3).Messages_gKt);
                i3++;
            }
            return iArr;
        }
        int[] iArr2 = new int[list.size() + i];
        int lastIndex = CollectionsKt.getLastIndex(list);
        int size2 = list.size();
        int i4 = 0;
        while (i3 < size2) {
            long j = list.get(i3).Messages_gKt;
            if (Color.ToggleMessage(j) == 0.0f) {
                if (i3 == 0) {
                    i2 = i4 + 1;
                    iArr2[i4] = ColorKt.FlutterError(Color.FlutterError(list.get(1).Messages_gKt, 0.0f));
                } else if (i3 == lastIndex) {
                    i2 = i4 + 1;
                    iArr2[i4] = ColorKt.FlutterError(Color.FlutterError(list.get(i3 - 1).Messages_gKt, 0.0f));
                } else {
                    iArr2[i4] = ColorKt.FlutterError(Color.FlutterError(list.get(i3 - 1).Messages_gKt, 0.0f));
                    iArr2[i4 + 1] = ColorKt.FlutterError(Color.FlutterError(list.get(i3 + 1).Messages_gKt, 0.0f));
                    i4 += 2;
                }
                i4 = i2;
            } else {
                iArr2[i4] = ColorKt.FlutterError(j);
                i4++;
            }
            i3++;
        }
        return iArr2;
    }

    private static float[] ColorUtilsCompanion(List<Float> list, List<Color> list2, int i) {
        if (i == 0) {
            if (list != null) {
                return CollectionsKt.toFloatArray(list);
            }
            return null;
        }
        float[] fArr = new float[list2.size() + i];
        fArr[0] = list != null ? list.get(0).floatValue() : 0.0f;
        int lastIndex = CollectionsKt.getLastIndex(list2);
        int i2 = 1;
        for (int i3 = 1; i3 < lastIndex; i3++) {
            long j = list2.get(i3).Messages_gKt;
            float fFloatValue = list != null ? list.get(i3).floatValue() : i3 / CollectionsKt.getLastIndex(list2);
            int i4 = i2 + 1;
            fArr[i2] = fFloatValue;
            if (Color.ToggleMessage(j) == 0.0f) {
                i2 += 2;
                fArr[i4] = fFloatValue;
            } else {
                i2 = i4;
            }
        }
        fArr[i2] = list != null ? list.get(CollectionsKt.getLastIndex(list2)).floatValue() : 1.0f;
        return fArr;
    }

    private static final void ColorUtils(List<Color> list, List<Float> list2) {
        if (list2 == null) {
            if (list.size() < 2) {
                throw new IllegalArgumentException("colors must have length of at least 2 if colorStops is omitted.");
            }
        } else if (list.size() != list2.size()) {
            throw new IllegalArgumentException("colors and colorStops arguments must have equal length.");
        }
    }
}
