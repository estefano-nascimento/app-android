package androidx.compose.animation.core;

import androidx.collection.IntList;
import androidx.collection.IntObjectMap;
import androidx.compose.animation.core.AnimationVector;
import androidx.compose.animation.core.VectorizedAnimationSpec;
import androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec;
import androidx.compose.animation.core.VectorizedFiniteAnimationSpec;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B/\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ'\u0010\u000e\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u000e\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\b8\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001a\u0010\u000e\u001a\u00020\b8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0014\u001a\u0004\b\u0016\u0010\u0015R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0010\u001a\u00028\u00008\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0019R\u0016\u0010\u0017\u001a\u00028\u00008\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u000e\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010 \u001a\u00028\u00008\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u001f\u0010\u0019R\u0016\u0010!\u001a\u00028\u00008\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b!\u0010\u0019"}, d2 = {"Landroidx/compose/animation/core/VectorizedMonoSplineKeyframesSpec;", "Landroidx/compose/animation/core/AnimationVector;", "V", "Landroidx/compose/animation/core/VectorizedDurationBasedAnimationSpec;", "Landroidx/collection/IntList;", "p0", "Landroidx/collection/IntObjectMap;", "p1", "", "p2", "p3", "<init>", "(Landroidx/collection/IntList;Landroidx/collection/IntObjectMap;II)V", "", "IsEnabledMessageCompanion", "(JLandroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)Landroidx/compose/animation/core/AnimationVector;", "IsEnabledMessage", "", "(Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)V", "FlutterError", "I", "()I", "ColorUtilsCompanion", "ColorUtils", "Landroidx/collection/IntObjectMap;", "Landroidx/compose/animation/core/AnimationVector;", "Landroidx/compose/animation/core/MonoSpline;", "WakelockPlusApiCompanion", "Landroidx/compose/animation/core/MonoSpline;", "Messages_gKt", "Landroidx/collection/IntList;", "WakelockPlusApi", "ToggleMessage", "ToggleMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class VectorizedMonoSplineKeyframesSpec<V extends AnimationVector> implements VectorizedDurationBasedAnimationSpec<V> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IntObjectMap<V> ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private V IsEnabledMessage;
    private final int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private V ColorUtils;
    private final IntList Messages_gKt;
    private V ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private V ToggleMessage;
    private MonoSpline WakelockPlusApiCompanion;

    public VectorizedMonoSplineKeyframesSpec(IntList intList, IntObjectMap<V> intObjectMap, int i, int i2) {
        this.Messages_gKt = intList;
        this.ColorUtilsCompanion = intObjectMap;
        this.IsEnabledMessageCompanion = i;
        this.FlutterError = i2;
    }

    private final void IsEnabledMessageCompanion(V p0, V p1, V p2) {
        if (this.ToggleMessage == null) {
            this.ToggleMessage = (V) AnimationVectorsKt.FlutterError(p0);
            this.ToggleMessageCompanion = (V) AnimationVectorsKt.FlutterError(p2);
        }
        if (this.WakelockPlusApiCompanion != null) {
            V v = this.IsEnabledMessage;
            V v2 = null;
            if (v == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                v = null;
            }
            if (Intrinsics.areEqual(v, p0)) {
                V v3 = this.ColorUtils;
                if (v3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                } else {
                    v2 = v3;
                }
                if (Intrinsics.areEqual(v2, p1)) {
                    return;
                }
            }
        }
        this.IsEnabledMessage = p0;
        this.ColorUtils = p1;
        int i = this.ColorUtilsCompanion.IsEnabledMessage;
        int i2 = i + 2;
        float[] fArr = new float[i2];
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            arrayList.add(new float[p0.getFlutterError()]);
        }
        ArrayList arrayList2 = arrayList;
        fArr[0] = 0.0f;
        int i4 = i + 1;
        fArr[i4] = getIsEnabledMessageCompanion() / 1000.0f;
        float[] fArr2 = (float[]) arrayList2.get(0);
        float[] fArr3 = (float[]) arrayList2.get(i4);
        int flutterError = p0.getFlutterError();
        for (int i5 = 0; i5 < flutterError; i5++) {
            fArr2[i5] = p0.FlutterError(i5);
            fArr3[i5] = p1.FlutterError(i5);
        }
        IntList intList = this.Messages_gKt;
        int[] iArr = intList.IsEnabledMessage;
        int i6 = intList.IsEnabledMessageCompanion;
        int i7 = 0;
        while (i7 < i6) {
            int i8 = iArr[i7];
            V vColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion(i8);
            Intrinsics.checkNotNull(vColorUtilsCompanion);
            V v4 = vColorUtilsCompanion;
            i7++;
            fArr[i7] = i8 / 1000.0f;
            float[] fArr4 = (float[]) arrayList2.get(i7);
            int length = fArr4.length;
            for (int i9 = 0; i9 < length; i9++) {
                fArr4[i9] = v4.FlutterError(i9);
            }
        }
        this.WakelockPlusApiCompanion = new MonoSpline(fArr, arrayList2);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00ea  */
    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final V IsEnabledMessageCompanion(long r22, V r24, V r25, V r26) {
        /*
            Method dump skipped, instruction units count: 397
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.VectorizedMonoSplineKeyframesSpec.IsEnabledMessageCompanion(long, androidx.compose.animation.core.AnimationVector, androidx.compose.animation.core.AnimationVector, androidx.compose.animation.core.AnimationVector):androidx.compose.animation.core.AnimationVector");
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public final V IsEnabledMessage(long p0, V p1, V p2, V p3) {
        long jColorUtils = VectorizedAnimationSpecKt.ColorUtils(this, p0 / 1000000);
        if (jColorUtils < 0) {
            return p3;
        }
        IsEnabledMessageCompanion(p1, p2, p3);
        MonoSpline monoSpline = this.WakelockPlusApiCompanion;
        if (monoSpline == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            monoSpline = null;
        }
        float f = jColorUtils / 1000.0f;
        V v = this.ToggleMessageCompanion;
        if (v == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            v = null;
        }
        int length = monoSpline.IsEnabledMessageCompanion.length;
        int length2 = monoSpline.IsEnabledMessage.get(0).length;
        float[] fArr = monoSpline.IsEnabledMessageCompanion;
        float f2 = fArr[0];
        if (f <= f2) {
            f = f2;
        } else {
            float f3 = fArr[length - 1];
            if (f >= f3) {
                f = f3;
            }
        }
        int i = 0;
        while (true) {
            if (i >= length - 1) {
                break;
            }
            float[] fArr2 = monoSpline.IsEnabledMessageCompanion;
            int i2 = i + 1;
            float f4 = fArr2[i2];
            if (f <= f4) {
                float f5 = fArr2[i];
                float f6 = f4 - f5;
                float f7 = (f - f5) / f6;
                for (int i3 = 0; i3 < length2; i3++) {
                    v.FlutterError(i3, MonoSpline.FlutterError(f6, f7, monoSpline.IsEnabledMessage.get(i)[i3], monoSpline.IsEnabledMessage.get(i2)[i3], monoSpline.ColorUtilsCompanion.get(i)[i3], monoSpline.ColorUtilsCompanion.get(i2)[i3]) / f6);
                }
            } else {
                i = i2;
            }
        }
        V v2 = this.ToggleMessageCompanion;
        if (v2 != null) {
            return v2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public final /* synthetic */ boolean ColorUtils() {
        return VectorizedFiniteAnimationSpec.CC.FlutterError();
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public final /* synthetic */ AnimationVector ColorUtils(AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        return VectorizedAnimationSpec.CC.IsEnabledMessage(this, animationVector, animationVector2, animationVector3);
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public final /* synthetic */ long ColorUtilsCompanion(AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        return VectorizedDurationBasedAnimationSpec.CC.FlutterError(this);
    }

    @Override // androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec
    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final int getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec
    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final int getFlutterError() {
        return this.FlutterError;
    }
}
