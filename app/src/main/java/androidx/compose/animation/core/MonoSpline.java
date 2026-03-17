package androidx.compose.animation.core;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J?\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\r\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u0010R\u0014\u0010\r\u001a\u00020\u00118\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R$\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0017j\b\u0012\u0004\u0012\u00020\u0002`\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0019R\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0015R$\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0017j\b\u0012\u0004\u0012\u00020\u0002`\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0019"}, d2 = {"Landroidx/compose/animation/core/MonoSpline;", "", "", "p0", "", "p1", "<init>", "([FLjava/util/List;)V", "", "p2", "p3", "p4", "p5", "FlutterError", "(FFFFFF)F", "", "(F[F)V", "", "IsEnabledMessageCompanion", "Z", "ColorUtilsCompanion", "[F", "ColorUtils", "Ljava/util/ArrayList;", "Lkotlin/collections/ColorUtilsCompanion;", "Ljava/util/ArrayList;", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MonoSpline {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final ArrayList<float[]> IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final float[] ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final ArrayList<float[]> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final float[] IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final boolean FlutterError = true;

    static float FlutterError(float p0, float p1, float p2, float p3, float p4, float p5) {
        float f = p1 * p1;
        float f2 = p1 * 6.0f;
        float f3 = 3.0f * p0;
        return ((((((((((-6.0f) * f) * p3) + (p3 * f2)) + ((6.0f * f) * p2)) - (f2 * p2)) + ((f3 * p5) * f)) + ((f3 * p4) * f)) - (((2.0f * p0) * p5) * p1)) - (((4.0f * p0) * p4) * p1)) + (p0 * p4);
    }

    public MonoSpline(float[] fArr, List<float[]> list) {
        int i;
        int length = fArr.length;
        int i2 = 0;
        int length2 = list.get(0).length;
        this.ColorUtils = new float[length2];
        int i3 = length - 1;
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < i3; i4++) {
            arrayList.add(new float[length2]);
        }
        ArrayList<float[]> arrayList2 = new ArrayList<>();
        for (int i5 = 0; i5 < length; i5++) {
            arrayList2.add(new float[length2]);
        }
        for (int i6 = 0; i6 < length2; i6++) {
            int i7 = 0;
            while (i7 < i3) {
                int i8 = i7 + 1;
                ((float[]) arrayList.get(i7))[i6] = (list.get(i8)[i6] - list.get(i7)[i6]) / (fArr[i8] - fArr[i7]);
                if (i7 == 0) {
                    arrayList2.get(i7)[i6] = ((float[]) arrayList.get(i7))[i6];
                } else {
                    arrayList2.get(i7)[i6] = (((float[]) arrayList.get(i7 - 1))[i6] + ((float[]) arrayList.get(i7))[i6]) * 0.5f;
                }
                i7 = i8;
            }
            arrayList2.get(i3)[i6] = ((float[]) arrayList.get(length - 2))[i6];
        }
        int i9 = 0;
        while (i9 < i3) {
            int i10 = i2;
            while (i10 < length2) {
                if (((float[]) arrayList.get(i9))[i10] == 0.0f) {
                    arrayList2.get(i9)[i10] = 0.0f;
                    arrayList2.get(i9 + 1)[i10] = 0.0f;
                    i = length2;
                } else {
                    float f = arrayList2.get(i9)[i10] / ((float[]) arrayList.get(i9))[i10];
                    int i11 = i9 + 1;
                    float f2 = arrayList2.get(i11)[i10] / ((float[]) arrayList.get(i9))[i10];
                    i = length2;
                    float fHypot = (float) Math.hypot(f, f2);
                    if (fHypot > 9.0d) {
                        float f3 = 3.0f / fHypot;
                        arrayList2.get(i9)[i10] = f * f3 * ((float[]) arrayList.get(i9))[i10];
                        arrayList2.get(i11)[i10] = f3 * f2 * ((float[]) arrayList.get(i9))[i10];
                    }
                }
                i10++;
                length2 = i;
            }
            i9++;
            i2 = 0;
        }
        this.IsEnabledMessageCompanion = fArr;
        ArrayList<float[]> arrayList3 = new ArrayList<>();
        arrayList3.addAll(list);
        this.IsEnabledMessage = arrayList3;
        this.ColorUtilsCompanion = arrayList2;
    }

    public final void FlutterError(float p0, float[] p1) {
        int length = this.IsEnabledMessageCompanion.length;
        int length2 = this.IsEnabledMessage.get(0).length;
        float[] fArr = this.IsEnabledMessageCompanion;
        float f = fArr[0];
        if (p0 <= f) {
            p0 = f;
        } else {
            float f2 = fArr[length - 1];
            if (p0 >= f2) {
                p0 = f2;
            }
        }
        int i = 0;
        while (i < length - 1) {
            float[] fArr2 = this.IsEnabledMessageCompanion;
            int i2 = i + 1;
            float f3 = fArr2[i2];
            if (p0 <= f3) {
                float f4 = fArr2[i];
                float f5 = f3 - f4;
                float f6 = (p0 - f4) / f5;
                for (int i3 = 0; i3 < length2; i3++) {
                    p1[i3] = FlutterError(f5, f6, this.IsEnabledMessage.get(i)[i3], this.IsEnabledMessage.get(i2)[i3], this.ColorUtilsCompanion.get(i)[i3], this.ColorUtilsCompanion.get(i2)[i3]) / f5;
                }
                return;
            }
            i = i2;
        }
    }
}
