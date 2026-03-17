package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.LayoutDirection;
import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0014\b\u0000\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011¢\u0006\u0004\b\u0014\u0010\u0015J9\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u00122\b\u0010\u0005\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0007\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ/\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u001b2\u0006\u0010\u0007\u001a\u00020\u001b2\u0006\u0010\t\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ0\u0010!\u001a\u00020 2\u0006\u0010\u0003\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u001f2\u0006\u0010\u0007\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\u0017ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J-\u0010%\u001a\u00020$2\u0006\u0010\u0003\u001a\u00020#2\u0006\u0010\u0005\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\u0018¢\u0006\u0004\b%\u0010&R\u001a\u0010\u0019\u001a\u00020\b8\u0007ø\u0001\u0001¢\u0006\f\n\u0004\b\u001d\u0010'\u001a\u0004\b(\u0010)R\u0014\u0010!\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b%\u0010*R\u0014\u0010\u001d\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010+R\u0016\u0010%\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b(\u0010,R \u0010(\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010-\u001a\u0004\b!\u0010.R\u0014\u0010/\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b/\u00100R\"\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00118\u0007X\u0087\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b\u001d\u00103R\u001c\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00118\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00108\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b4\u00107\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/layout/RowColumnMeasurementHelper;", "", "Landroidx/compose/foundation/layout/LayoutOrientation;", "p0", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "p1", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "p2", "Landroidx/compose/ui/unit/Dp;", "p3", "Landroidx/compose/foundation/layout/SizeMode;", "p4", "Landroidx/compose/foundation/layout/CrossAxisAlignment;", "p5", "", "Landroidx/compose/ui/layout/Measurable;", "p6", "", "Landroidx/compose/ui/layout/Placeable;", "p7", "<init>", "(Landroidx/compose/foundation/layout/LayoutOrientation;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;FLandroidx/compose/foundation/layout/SizeMode;Landroidx/compose/foundation/layout/CrossAxisAlignment;Ljava/util/List;[Landroidx/compose/ui/layout/Placeable;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/foundation/layout/RowColumnParentData;", "", "Landroidx/compose/ui/unit/LayoutDirection;", "ColorUtilsCompanion", "(Landroidx/compose/ui/layout/Placeable;Landroidx/compose/foundation/layout/RowColumnParentData;ILandroidx/compose/ui/unit/LayoutDirection;I)I", "", "Landroidx/compose/ui/layout/MeasureScope;", "FlutterError", "(I[I[ILandroidx/compose/ui/layout/MeasureScope;)[I", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/foundation/layout/RowColumnMeasureHelperResult;", "IsEnabledMessage", "(Landroidx/compose/ui/layout/MeasureScope;JII)Landroidx/compose/foundation/layout/RowColumnMeasureHelperResult;", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/layout/Placeable$PlacementScope;Landroidx/compose/foundation/layout/RowColumnMeasureHelperResult;ILandroidx/compose/ui/unit/LayoutDirection;)V", CoreConstants.Wrapper.Type.FLUTTER, "ColorUtils", "()F", "Landroidx/compose/foundation/layout/CrossAxisAlignment;", "Landroidx/compose/foundation/layout/SizeMode;", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "Ljava/util/List;", "()Ljava/util/List;", "WakelockPlusApi", "Landroidx/compose/foundation/layout/LayoutOrientation;", "ToggleMessage", "[Landroidx/compose/ui/layout/Placeable;", "()[Landroidx/compose/ui/layout/Placeable;", "ToggleMessageCompanion", "WakelockPlusApiCompanion", "[Landroidx/compose/foundation/layout/RowColumnParentData;", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "Messages_gKt"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RowColumnMeasurementHelper {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Arrangement.Horizontal IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SizeMode FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final float ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final List<Measurable> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final CrossAxisAlignment IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Placeable[] ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Arrangement.Vertical Messages_gKt;
    private final LayoutOrientation WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final RowColumnParentData[] ToggleMessage;

    /* JADX WARN: Multi-variable type inference failed */
    private RowColumnMeasurementHelper(LayoutOrientation layoutOrientation, Arrangement.Horizontal horizontal, Arrangement.Vertical vertical, float f, SizeMode sizeMode, CrossAxisAlignment crossAxisAlignment, List<? extends Measurable> list, Placeable[] placeableArr) {
        this.WakelockPlusApi = layoutOrientation;
        this.IsEnabledMessageCompanion = horizontal;
        this.Messages_gKt = vertical;
        this.ColorUtilsCompanion = f;
        this.FlutterError = sizeMode;
        this.IsEnabledMessage = crossAxisAlignment;
        this.ColorUtils = list;
        this.ToggleMessageCompanion = placeableArr;
        int size = list.size();
        RowColumnParentData[] rowColumnParentDataArr = new RowColumnParentData[size];
        for (int i = 0; i < size; i++) {
            rowColumnParentDataArr[i] = RowColumnImplKt.ColorUtils(this.ColorUtils.get(i));
        }
        this.ToggleMessage = rowColumnParentDataArr;
    }

    public final RowColumnMeasureHelperResult IsEnabledMessage(MeasureScope p0, long p1, int p2, int p3) {
        int iWakelockPlusApi;
        int iMax;
        int i;
        int i2;
        int iCoerceIn;
        float f;
        int i3;
        int i4;
        int i5;
        int i6;
        int iMax2;
        int i7;
        int iMax3;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        Measurable measurable;
        long j;
        int iCoerceAtLeast;
        int i17 = p3;
        long jColorUtilsCompanion = OrientationIndependentConstraints.ColorUtilsCompanion(p1, this.WakelockPlusApi);
        long jColorUtils = p0.ColorUtils(this.ColorUtilsCompanion);
        int i18 = i17 - p2;
        float f2 = 0.0f;
        int i19 = p2;
        float f3 = 0.0f;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        long j2 = 0;
        boolean z = false;
        while (true) {
            boolean z2 = true;
            if (i19 >= i17) {
                break;
            }
            Measurable measurable2 = this.ColorUtils.get(i19);
            RowColumnParentData rowColumnParentData = this.ToggleMessage[i19];
            float fIsEnabledMessage = RowColumnImplKt.IsEnabledMessage(rowColumnParentData);
            if (fIsEnabledMessage > f2) {
                f3 += fIsEnabledMessage;
                i22++;
                i12 = i19;
            } else {
                int iWakelockPlusApiCompanion = Constraints.WakelockPlusApiCompanion(jColorUtilsCompanion);
                Placeable placeableColorUtilsCompanion = this.ToggleMessageCompanion[i19];
                if (placeableColorUtilsCompanion == null) {
                    if (iWakelockPlusApiCompanion == Integer.MAX_VALUE) {
                        iCoerceAtLeast = Integer.MAX_VALUE;
                        measurable = measurable2;
                        j = 0;
                    } else {
                        measurable = measurable2;
                        j = 0;
                        iCoerceAtLeast = (int) RangesKt.coerceAtLeast(((long) iWakelockPlusApiCompanion) - j2, 0L);
                    }
                    i11 = i21;
                    i12 = i19;
                    i13 = iWakelockPlusApiCompanion;
                    placeableColorUtilsCompanion = measurable.ColorUtilsCompanion(OrientationIndependentConstraints.ColorUtils(OrientationIndependentConstraints.IsEnabledMessage(jColorUtilsCompanion, 0, iCoerceAtLeast, 0, 0, 8), this.WakelockPlusApi));
                } else {
                    i11 = i21;
                    i12 = i19;
                    i13 = iWakelockPlusApiCompanion;
                }
                int i23 = (int) jColorUtils;
                long j3 = i13;
                if (this.WakelockPlusApi == LayoutOrientation.Horizontal) {
                    i14 = placeableColorUtilsCompanion.Messages_gKt;
                } else {
                    i14 = placeableColorUtilsCompanion.IsEnabledMessage;
                }
                int iMin = Math.min(i23, (int) RangesKt.coerceAtLeast((j3 - j2) - ((long) i14), 0L));
                if (this.WakelockPlusApi == LayoutOrientation.Horizontal) {
                    i15 = placeableColorUtilsCompanion.Messages_gKt;
                } else {
                    i15 = placeableColorUtilsCompanion.IsEnabledMessage;
                }
                j2 += (long) (i15 + iMin);
                if (this.WakelockPlusApi == LayoutOrientation.Horizontal) {
                    i16 = placeableColorUtilsCompanion.IsEnabledMessage;
                } else {
                    i16 = placeableColorUtilsCompanion.Messages_gKt;
                }
                int iMax4 = Math.max(i11, i16);
                if (!z && !RowColumnImplKt.FlutterError(rowColumnParentData)) {
                    z2 = false;
                }
                this.ToggleMessageCompanion[i12] = placeableColorUtilsCompanion;
                i20 = iMin;
                i21 = iMax4;
                z = z2;
            }
            i19 = i12 + 1;
            f2 = 0.0f;
        }
        int i24 = i21;
        if (i22 == 0) {
            j2 -= (long) i20;
            i = i18;
            iMax = i24;
            i2 = 0;
            iCoerceIn = 0;
        } else {
            if (f3 > 0.0f && Constraints.WakelockPlusApiCompanion(jColorUtilsCompanion) != Integer.MAX_VALUE) {
                iWakelockPlusApi = Constraints.WakelockPlusApiCompanion(jColorUtilsCompanion);
            } else {
                iWakelockPlusApi = Constraints.WakelockPlusApi(jColorUtilsCompanion);
            }
            long j4 = jColorUtils * ((long) (i22 - 1));
            long jCoerceAtLeast = RangesKt.coerceAtLeast((((long) iWakelockPlusApi) - j2) - j4, 0L);
            float f4 = f3 > 0.0f ? jCoerceAtLeast / f3 : 0.0f;
            Iterator<Integer> it = RangesKt.until(p2, p3).iterator();
            int iRoundToInt = 0;
            while (it.hasNext()) {
                iRoundToInt += MathKt.roundToInt(RowColumnImplKt.IsEnabledMessage(this.ToggleMessage[((IntIterator) it).nextInt()]) * f4);
            }
            int i25 = p2;
            long j5 = jCoerceAtLeast - ((long) iRoundToInt);
            iMax = i24;
            int i26 = 0;
            while (i25 < i17) {
                if (this.ToggleMessageCompanion[i25] == null) {
                    Measurable measurable3 = this.ColorUtils.get(i25);
                    RowColumnParentData rowColumnParentData2 = this.ToggleMessage[i25];
                    float fIsEnabledMessage2 = RowColumnImplKt.IsEnabledMessage(rowColumnParentData2);
                    if (fIsEnabledMessage2 <= 0.0f) {
                        throw new IllegalStateException("All weights <= 0 should have placeables".toString());
                    }
                    int sign = MathKt.getSign(j5);
                    i3 = i18;
                    long j6 = j5 - ((long) sign);
                    int iMax5 = Math.max(0, MathKt.roundToInt(fIsEnabledMessage2 * f4) + sign);
                    if (!RowColumnImplKt.ColorUtils(rowColumnParentData2) || iMax5 == Integer.MAX_VALUE) {
                        f = f4;
                        i4 = 0;
                    } else {
                        f = f4;
                        i4 = iMax5;
                    }
                    Placeable placeableColorUtilsCompanion2 = measurable3.ColorUtilsCompanion(OrientationIndependentConstraints.ColorUtils(OrientationIndependentConstraints.ColorUtils(i4, iMax5, 0, Constraints.Messages_gKt(jColorUtilsCompanion)), this.WakelockPlusApi));
                    if (this.WakelockPlusApi == LayoutOrientation.Horizontal) {
                        i5 = placeableColorUtilsCompanion2.Messages_gKt;
                    } else {
                        i5 = placeableColorUtilsCompanion2.IsEnabledMessage;
                    }
                    i26 += i5;
                    if (this.WakelockPlusApi == LayoutOrientation.Horizontal) {
                        i6 = placeableColorUtilsCompanion2.IsEnabledMessage;
                    } else {
                        i6 = placeableColorUtilsCompanion2.Messages_gKt;
                    }
                    iMax = Math.max(iMax, i6);
                    boolean z3 = z || RowColumnImplKt.FlutterError(rowColumnParentData2);
                    this.ToggleMessageCompanion[i25] = placeableColorUtilsCompanion2;
                    z = z3;
                    j5 = j6;
                } else {
                    f = f4;
                    i3 = i18;
                }
                i25++;
                i18 = i3;
                i17 = p3;
                f4 = f;
            }
            i = i18;
            i2 = 0;
            iCoerceIn = (int) RangesKt.coerceIn(((long) i26) + j4, 0L, ((long) Constraints.WakelockPlusApiCompanion(jColorUtilsCompanion)) - j2);
        }
        if (z) {
            int iMax6 = i2;
            iMax2 = iMax6;
            for (int i27 = p2; i27 < p3; i27++) {
                Placeable placeable = this.ToggleMessageCompanion[i27];
                Intrinsics.checkNotNull(placeable);
                CrossAxisAlignment crossAxisAlignmentIsEnabledMessageCompanion = RowColumnImplKt.IsEnabledMessageCompanion(this.ToggleMessage[i27]);
                Integer numFlutterError = crossAxisAlignmentIsEnabledMessageCompanion != null ? crossAxisAlignmentIsEnabledMessageCompanion.FlutterError(placeable) : null;
                if (numFlutterError != null) {
                    Integer num = numFlutterError;
                    int iIntValue = num.intValue();
                    if (iIntValue == Integer.MIN_VALUE) {
                        iIntValue = i2;
                    }
                    iMax6 = Math.max(iMax6, iIntValue);
                    if (this.WakelockPlusApi == LayoutOrientation.Horizontal) {
                        i9 = placeable.IsEnabledMessage;
                    } else {
                        i9 = placeable.Messages_gKt;
                    }
                    int iIntValue2 = num.intValue();
                    if (iIntValue2 == Integer.MIN_VALUE) {
                        if (this.WakelockPlusApi == LayoutOrientation.Horizontal) {
                            i10 = placeable.IsEnabledMessage;
                        } else {
                            i10 = placeable.Messages_gKt;
                        }
                        iIntValue2 = i10;
                    }
                    iMax2 = Math.max(iMax2, i9 - iIntValue2);
                }
            }
            i7 = iMax6;
        } else {
            iMax2 = i2;
            i7 = iMax2;
        }
        int iMax7 = Math.max((int) RangesKt.coerceAtLeast(j2 + ((long) iCoerceIn), 0L), Constraints.WakelockPlusApi(jColorUtilsCompanion));
        if (Constraints.Messages_gKt(jColorUtilsCompanion) == Integer.MAX_VALUE || this.FlutterError != SizeMode.Expand) {
            iMax3 = Math.max(iMax, Math.max(Constraints.ToggleMessage(jColorUtilsCompanion), iMax2 + i7));
        } else {
            iMax3 = Constraints.Messages_gKt(jColorUtilsCompanion);
        }
        int i28 = iMax3;
        int i29 = i;
        int[] iArr = new int[i29];
        for (int i30 = i2; i30 < i29; i30++) {
            iArr[i30] = i2;
        }
        int[] iArr2 = new int[i29];
        for (int i31 = i2; i31 < i29; i31++) {
            Placeable placeable2 = this.ToggleMessageCompanion[i31 + p2];
            Intrinsics.checkNotNull(placeable2);
            if (this.WakelockPlusApi == LayoutOrientation.Horizontal) {
                i8 = placeable2.Messages_gKt;
            } else {
                i8 = placeable2.IsEnabledMessage;
            }
            iArr2[i31] = i8;
        }
        return new RowColumnMeasureHelperResult(i28, iMax7, p2, p3, i7, FlutterError(iMax7, iArr2, iArr, p0));
    }

    private final int[] FlutterError(int p0, int[] p1, int[] p2, MeasureScope p3) {
        if (this.WakelockPlusApi == LayoutOrientation.Vertical) {
            Arrangement.Vertical vertical = this.Messages_gKt;
            if (vertical == null) {
                throw new IllegalArgumentException("null verticalArrangement in Column".toString());
            }
            vertical.IsEnabledMessageCompanion(p3, p0, p1, p2);
        } else {
            Arrangement.Horizontal horizontal = this.IsEnabledMessageCompanion;
            if (horizontal == null) {
                throw new IllegalArgumentException("null horizontalArrangement in Row".toString());
            }
            horizontal.ColorUtils(p3, p0, p1, p3.getColorUtilsCompanion(), p2);
        }
        return p2;
    }

    public final void IsEnabledMessageCompanion(Placeable.PlacementScope p0, RowColumnMeasureHelperResult p1, int p2, LayoutDirection p3) {
        int isEnabledMessage = p1.getIsEnabledMessage();
        for (int wakelockPlusApi = p1.getWakelockPlusApi(); wakelockPlusApi < isEnabledMessage; wakelockPlusApi++) {
            Placeable placeable = this.ToggleMessageCompanion[wakelockPlusApi];
            Intrinsics.checkNotNull(placeable);
            int[] colorUtilsCompanion = p1.getColorUtilsCompanion();
            Object objFlutterError = this.ColorUtils.get(wakelockPlusApi).getICustomTabsServiceDefault();
            int iColorUtilsCompanion = ColorUtilsCompanion(placeable, objFlutterError instanceof RowColumnParentData ? (RowColumnParentData) objFlutterError : null, p1.getFlutterError(), p3, p1.getIsEnabledMessageCompanion()) + p2;
            if (this.WakelockPlusApi == LayoutOrientation.Horizontal) {
                Placeable.PlacementScope.IsEnabledMessage(placeable, colorUtilsCompanion[wakelockPlusApi - p1.getWakelockPlusApi()], iColorUtilsCompanion, 0.0f);
            } else {
                Placeable.PlacementScope.IsEnabledMessage(placeable, iColorUtilsCompanion, colorUtilsCompanion[wakelockPlusApi - p1.getWakelockPlusApi()], 0.0f);
            }
        }
    }

    private final int ColorUtilsCompanion(Placeable p0, RowColumnParentData p1, int p2, LayoutDirection p3, int p4) {
        CrossAxisAlignment crossAxisAlignment;
        int i;
        if (p1 == null || (crossAxisAlignment = p1.ColorUtils) == null) {
            crossAxisAlignment = this.IsEnabledMessage;
        }
        if (this.WakelockPlusApi == LayoutOrientation.Horizontal) {
            i = p0.IsEnabledMessage;
        } else {
            i = p0.Messages_gKt;
        }
        if (this.WakelockPlusApi == LayoutOrientation.Horizontal) {
            p3 = LayoutDirection.Ltr;
        }
        return crossAxisAlignment.IsEnabledMessageCompanion(p2 - i, p3, p0, p4);
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final Placeable[] getToggleMessageCompanion() {
        return this.ToggleMessageCompanion;
    }

    public final List<Measurable> IsEnabledMessage() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final float getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    public /* synthetic */ RowColumnMeasurementHelper(LayoutOrientation layoutOrientation, Arrangement.Horizontal horizontal, Arrangement.Vertical vertical, float f, SizeMode sizeMode, CrossAxisAlignment crossAxisAlignment, List list, Placeable[] placeableArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(layoutOrientation, horizontal, vertical, f, sizeMode, crossAxisAlignment, list, placeableArr);
    }
}
