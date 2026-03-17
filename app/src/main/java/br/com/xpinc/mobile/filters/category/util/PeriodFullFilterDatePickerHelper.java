package br.com.xpinc.mobile.filters.category.util;

import android.app.DatePickerDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO;
import br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO;
import br.com.xpinc.mobile.filters.category.model.PeriodType;
import br.com.xpinc.mobile.soma.filters.R;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.internal.location.zzct;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.xpinc.soma.textfield.SomaEditText;
import com.xpinc.soma.typography.SomaTextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ&\u0010\r\u001a\u00020\u00002\u0017\u0010\u0003\u001a\u0013\u0012\t\u0012\u00070\n¢\u0006\u0002\b\u000b\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0010\u001a\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\f0\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\bJ\u0015\u0010\r\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0014¢\u0006\u0004\b\r\u0010\u0015J\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0016¢\u0006\u0004\b\u0010\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u0010\u001a\u00020\u0000¢\u0006\u0004\b\u0010\u0010\u0013J\u001f\u0010\u0019\u001a\u00020\u001d2\u0006\u0010\u0003\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u0019\u0010\u001eJ\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u0012\u0010\u001fJ\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u0019\u0010\u001fJ\u0019\u0010\u0007\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u0007\u0010\u001fR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 R\u001b\u0010\u0012\u001a\u00020!8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\"\u001a\u0004\b\u0007\u0010#R\u001b\u0010\u0010\u001a\u00020!8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\"\u001a\u0004\b\r\u0010#R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010$R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\r\u0010$R\u0018\u0010'\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u001e\u0010*\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b(\u0010)R)\u0010,\u001a\u0015\u0012\t\u0012\u00070\n¢\u0006\u0002\b\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\t8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b'\u0010+"}, d2 = {"Lbr/com/xpinc/mobile/filters/category/util/PeriodFullFilterDatePickerHelper;", "", "Landroid/content/Context;", "p0", "<init>", "(Landroid/content/Context;)V", "Lcom/xpinc/soma/textfield/SomaEditText;", "IsEnabledMessageCompanion", "(Lcom/xpinc/soma/textfield/SomaEditText;)Lbr/com/xpinc/mobile/filters/category/util/PeriodFullFilterDatePickerHelper;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "", "ColorUtils", "(Lkotlin/jvm/functions/Function1;)Lbr/com/xpinc/mobile/filters/category/util/PeriodFullFilterDatePickerHelper;", "Lkotlin/Function0;", "IsEnabledMessage", "(Lkotlin/jvm/functions/Function0;)Lbr/com/xpinc/mobile/filters/category/util/PeriodFullFilterDatePickerHelper;", "FlutterError", "()Lbr/com/xpinc/mobile/filters/category/util/PeriodFullFilterDatePickerHelper;", "Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterVO;", "(Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterVO;)Lbr/com/xpinc/mobile/filters/category/util/PeriodFullFilterDatePickerHelper;", "Lcom/google/android/material/chip/ChipGroup;", "(Lcom/google/android/material/chip/ChipGroup;)Lbr/com/xpinc/mobile/filters/category/util/PeriodFullFilterDatePickerHelper;", "Lcom/xpinc/soma/typography/SomaTextView;", "ColorUtilsCompanion", "(Lcom/xpinc/soma/typography/SomaTextView;)Lbr/com/xpinc/mobile/filters/category/util/PeriodFullFilterDatePickerHelper;", "Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterItemVO;", "p1", "Lcom/google/android/material/chip/Chip;", "(Lcom/google/android/material/chip/ChipGroup;Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterItemVO;)Lcom/google/android/material/chip/Chip;", "(Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterItemVO;)V", "Landroid/content/Context;", "Lbr/com/xpinc/mobile/filters/category/util/DatePickerDialogHelper;", "Lkotlin/Lazy;", "()Lbr/com/xpinc/mobile/filters/category/util/DatePickerDialogHelper;", "Lcom/xpinc/soma/textfield/SomaEditText;", "WakelockPlusApi", "Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterVO;", "Messages_gKt", "ToggleMessage", "Lkotlin/jvm/functions/Function0;", "ToggleMessageCompanion", "Lkotlin/jvm/functions/Function1;", "WakelockPlusApiCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PeriodFullFilterDatePickerHelper {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private SomaEditText ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private SomaEditText IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Context ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private Function1<? super Boolean, Unit> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private Function0<Unit> ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private SomaXpCategoryFilterVO Messages_gKt;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i2;
        int i8 = ~i5;
        int i9 = ~(i7 | i8);
        int i10 = ~i3;
        int i11 = ~(i8 | i10);
        int i12 = i9 | i11;
        int i13 = (~(i3 | i8 | i2)) | (~(i7 | i5)) | (~(i10 | i7));
        int i14 = i2 + i5 + i + ((-1336646162) * i6) + (1706069763 * i4);
        int i15 = i14 * i14;
        int i16 = ((i2 * (-1709230891)) - 203685888) + ((-1709230891) * i5) + ((-1137600936) * i12) + (568800468 * i11) + ((-568800468) * i13) + (2016935936 * i) + ((-602931200) * i6) + ((-1331167232) * i4) + ((-1604583424) * i15);
        int i17 = ((i2 * 112646815) - 831444653) + (i5 * 112646815) + (i12 * 520) + (i11 * (-260)) + (i13 * 260) + (i * 112647075) + (i6 * (-2078048118)) + (i4 * (-2015059991)) + (i15 * (-829161472));
        int i18 = i16 + (i17 * i17 * (-1266417664));
        return i18 != 1 ? i18 != 2 ? i18 != 3 ? i18 != 4 ? IsEnabledMessageCompanion(objArr) : ColorUtilsCompanion(objArr) : FlutterError(objArr) : ColorUtils(objArr) : IsEnabledMessage(objArr);
    }

    public PeriodFullFilterDatePickerHelper(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtils = context;
        this.FlutterError = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                DatePickerDialogHelper datePickerDialogHelperIsEnabledMessageCompanion;
                int i = 2 % 2;
                int i2 = FlutterError + 31;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    datePickerDialogHelperIsEnabledMessageCompanion = PeriodFullFilterDatePickerHelper.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion);
                    int i3 = 9 / 0;
                } else {
                    datePickerDialogHelperIsEnabledMessageCompanion = PeriodFullFilterDatePickerHelper.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion);
                }
                int i4 = FlutterError + 45;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 36 / 0;
                }
                return datePickerDialogHelperIsEnabledMessageCompanion;
            }
        });
        this.IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                DatePickerDialogHelper datePickerDialogHelper;
                int i = 2 % 2;
                int i2 = FlutterError + 39;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    Object[] objArr = {this.IsEnabledMessageCompanion};
                    datePickerDialogHelper = (DatePickerDialogHelper) PeriodFullFilterDatePickerHelper.ColorUtils(zzct.ColorUtils(), -1103207323, zzct.ColorUtils(), zzct.ColorUtils(), 1103207326, objArr, zzct.ColorUtils());
                    int i3 = 68 / 0;
                } else {
                    Object[] objArr2 = {this.IsEnabledMessageCompanion};
                    datePickerDialogHelper = (DatePickerDialogHelper) PeriodFullFilterDatePickerHelper.ColorUtils(zzct.ColorUtils(), -1103207323, zzct.ColorUtils(), zzct.ColorUtils(), 1103207326, objArr2, zzct.ColorUtils());
                }
                int i4 = ColorUtils + 13;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 95 / 0;
                }
                return datePickerDialogHelper;
            }
        });
    }

    public static final /* synthetic */ void FlutterError(PeriodFullFilterDatePickerHelper periodFullFilterDatePickerHelper, SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 83;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        periodFullFilterDatePickerHelper.IsEnabledMessageCompanion(somaXpCategoryFilterItemVO);
        int i4 = ToggleMessageCompanion + 93;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 69 / 0;
        }
    }

    private static final DatePickerDialogHelper ColorUtilsCompanion(PeriodFullFilterDatePickerHelper periodFullFilterDatePickerHelper) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(periodFullFilterDatePickerHelper, "");
        DatePickerDialogHelper datePickerDialogHelper = new DatePickerDialogHelper(new PeriodFullFilterDatePickerHelper$initialDatePickerDialogHelper$2$1(periodFullFilterDatePickerHelper));
        int i2 = WakelockPlusApiCompanion + 107;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 79 / 0;
        }
        return datePickerDialogHelper;
    }

    private final DatePickerDialogHelper IsEnabledMessageCompanion() {
        DatePickerDialogHelper datePickerDialogHelper;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 107;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            datePickerDialogHelper = (DatePickerDialogHelper) this.FlutterError.getValue();
            int i3 = 62 / 0;
        } else {
            datePickerDialogHelper = (DatePickerDialogHelper) this.FlutterError.getValue();
        }
        int i4 = WakelockPlusApiCompanion + 29;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return datePickerDialogHelper;
        }
        throw null;
    }

    private final DatePickerDialogHelper ColorUtils() {
        DatePickerDialogHelper datePickerDialogHelper;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 85;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            datePickerDialogHelper = (DatePickerDialogHelper) this.IsEnabledMessage.getValue();
            int i3 = 47 / 0;
        } else {
            datePickerDialogHelper = (DatePickerDialogHelper) this.IsEnabledMessage.getValue();
        }
        int i4 = WakelockPlusApiCompanion + 95;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return datePickerDialogHelper;
    }

    private static final DatePickerDialogHelper FlutterError(PeriodFullFilterDatePickerHelper periodFullFilterDatePickerHelper) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(periodFullFilterDatePickerHelper, "");
        DatePickerDialogHelper datePickerDialogHelper = new DatePickerDialogHelper(new PeriodFullFilterDatePickerHelper$finalDatePickerDialogHelper$2$1(periodFullFilterDatePickerHelper));
        int i2 = ToggleMessageCompanion + 51;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 6 / 0;
        }
        return datePickerDialogHelper;
    }

    private static final void IsEnabledMessage(PeriodFullFilterDatePickerHelper periodFullFilterDatePickerHelper, SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 97;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(periodFullFilterDatePickerHelper, "");
            Intrinsics.checkNotNullParameter(somaXpCategoryFilterItemVO, "");
            periodFullFilterDatePickerHelper.IsEnabledMessageCompanion().ColorUtilsCompanion(periodFullFilterDatePickerHelper.ColorUtils, R.style.ColorUtilsCompanion).FlutterError(somaXpCategoryFilterItemVO, PeriodType.INITIAL);
            throw null;
        }
        Intrinsics.checkNotNullParameter(periodFullFilterDatePickerHelper, "");
        Intrinsics.checkNotNullParameter(somaXpCategoryFilterItemVO, "");
        DatePickerDialog datePickerDialogFlutterError = periodFullFilterDatePickerHelper.IsEnabledMessageCompanion().ColorUtilsCompanion(periodFullFilterDatePickerHelper.ColorUtils, R.style.ColorUtilsCompanion).FlutterError(somaXpCategoryFilterItemVO, PeriodType.INITIAL);
        if (datePickerDialogFlutterError != null) {
            datePickerDialogFlutterError.show();
            int i3 = WakelockPlusApiCompanion + 49;
            ToggleMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 4 % 2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005d A[PHI: r0
      0x005d: PHI (r0v2 com.xpinc.soma.textfield.SomaEditText) = (r0v1 com.xpinc.soma.textfield.SomaEditText), (r0v4 com.xpinc.soma.textfield.SomaEditText) binds: [B:24:0x005b, B:21:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper FlutterError() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO r1 = r5.Messages_gKt
            r2 = 0
            if (r1 == 0) goto L43
            int r3 = br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper.WakelockPlusApiCompanion
            int r3 = r3 + 69
            int r4 = r3 % 128
            br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper.ToggleMessageCompanion = r4
            int r3 = r3 % r0
            if (r3 == 0) goto L3f
            java.util.List r1 = r1.getItems()
            if (r1 == 0) goto L43
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L1f:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L3c
            int r3 = br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper.WakelockPlusApiCompanion
            int r3 = r3 + 73
            int r4 = r3 % 128
            br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper.ToggleMessageCompanion = r4
            int r3 = r3 % r0
            java.lang.Object r3 = r1.next()
            r4 = r3
            br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO r4 = (br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO) r4
            boolean r4 = r4.isDatePicker()
            if (r4 == 0) goto L1f
            r2 = r3
        L3c:
            br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO r2 = (br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO) r2
            goto L43
        L3f:
            r1.getItems()
            throw r2
        L43:
            if (r2 == 0) goto L71
            int r1 = br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper.ToggleMessageCompanion
            int r1 = r1 + 5
            int r3 = r1 % 128
            br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper.WakelockPlusApiCompanion = r3
            int r1 = r1 % r0
            if (r1 == 0) goto L59
            com.xpinc.soma.textfield.SomaEditText r0 = r5.IsEnabledMessageCompanion
            r1 = 57
            int r1 = r1 / 0
            if (r0 == 0) goto L65
            goto L5d
        L59:
            com.xpinc.soma.textfield.SomaEditText r0 = r5.IsEnabledMessageCompanion
            if (r0 == 0) goto L65
        L5d:
            br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper$$ExternalSyntheticLambda2 r1 = new br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper$$ExternalSyntheticLambda2
            r1.<init>()
            r0.setOnClickListener(r1)
        L65:
            com.xpinc.soma.textfield.SomaEditText r0 = r5.ColorUtilsCompanion
            if (r0 == 0) goto L71
            br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper$$ExternalSyntheticLambda3 r1 = new br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper$$ExternalSyntheticLambda3
            r1.<init>()
            r0.setOnClickListener(r1)
        L71:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper.FlutterError():br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper");
    }

    private static final void ColorUtilsCompanion(PeriodFullFilterDatePickerHelper periodFullFilterDatePickerHelper, SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(periodFullFilterDatePickerHelper, "");
        Intrinsics.checkNotNullParameter(somaXpCategoryFilterItemVO, "");
        DatePickerDialog datePickerDialogFlutterError = periodFullFilterDatePickerHelper.ColorUtils().ColorUtilsCompanion(periodFullFilterDatePickerHelper.ColorUtils, R.style.ColorUtilsCompanion).FlutterError(somaXpCategoryFilterItemVO, PeriodType.FINAL);
        if (datePickerDialogFlutterError != null) {
            int i2 = WakelockPlusApiCompanion + 107;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            datePickerDialogFlutterError.show();
            int i4 = ToggleMessageCompanion + 95;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ColorUtilsCompanion(java.lang.Object[] r6) {
        /*
            r0 = 0
            r1 = r6[r0]
            br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper r1 = (br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper) r1
            r2 = 1
            r6 = r6[r2]
            com.xpinc.soma.typography.SomaTextView r6 = (com.xpinc.soma.typography.SomaTextView) r6
            r2 = 2
            int r3 = r2 % r2
            int r3 = br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper.ToggleMessageCompanion
            int r3 = r3 + 73
            int r4 = r3 % 128
            br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper.WakelockPlusApiCompanion = r4
            int r3 = r3 % r2
            java.lang.String r3 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r3)
            br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO r3 = r1.Messages_gKt
            if (r3 == 0) goto L3c
            java.lang.Integer r3 = r3.getLabelRes()
            if (r3 == 0) goto L3c
            int r4 = br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper.ToggleMessageCompanion
            int r4 = r4 + 7
            int r5 = r4 % 128
            br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper.WakelockPlusApiCompanion = r5
            int r4 = r4 % r2
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            android.content.Context r4 = r1.ColorUtils
            java.lang.String r3 = r4.getString(r3)
            if (r3 != 0) goto L46
        L3c:
            br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO r3 = r1.Messages_gKt
            if (r3 == 0) goto L45
            java.lang.String r3 = r3.getLabel()
            goto L46
        L45:
            r3 = 0
        L46:
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            r6.setText(r3)
            int r6 = br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper.WakelockPlusApiCompanion
            int r6 = r6 + 115
            int r3 = r6 % 128
            br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper.ToggleMessageCompanion = r3
            int r6 = r6 % r2
            if (r6 != 0) goto L59
            r6 = 74
            int r6 = r6 / r0
        L59:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper.ColorUtilsCompanion(java.lang.Object[]):java.lang.Object");
    }

    public final PeriodFullFilterDatePickerHelper IsEnabledMessage() {
        ArrayList<SomaXpCategoryFilterItemVO> arrayList;
        SomaEditText somaEditText;
        List<SomaXpCategoryFilterItemVO> items;
        int i = 2 % 2;
        SomaXpCategoryFilterVO somaXpCategoryFilterVO = this.Messages_gKt;
        if (somaXpCategoryFilterVO == null || (items = somaXpCategoryFilterVO.getItems()) == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : items) {
                SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO = (SomaXpCategoryFilterItemVO) obj;
                if (somaXpCategoryFilterItemVO.isSelected()) {
                    int i2 = WakelockPlusApiCompanion + 121;
                    ToggleMessageCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    if (somaXpCategoryFilterItemVO.isDatePicker()) {
                        arrayList2.add(obj);
                        int i4 = ToggleMessageCompanion + 105;
                        WakelockPlusApiCompanion = i4 % 128;
                        int i5 = i4 % 2;
                    }
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList != null) {
            for (SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO2 : arrayList) {
                String initialDate = somaXpCategoryFilterItemVO2.getInitialDate();
                if (initialDate != null) {
                    int i6 = WakelockPlusApiCompanion + 49;
                    ToggleMessageCompanion = i6 % 128;
                    if (i6 % 2 == 0) {
                        throw null;
                    }
                    SomaEditText somaEditText2 = this.IsEnabledMessageCompanion;
                    if (somaEditText2 != null) {
                        somaEditText2.setText(initialDate);
                    }
                }
                String finalDate = somaXpCategoryFilterItemVO2.getFinalDate();
                if (finalDate != null && (somaEditText = this.ColorUtilsCompanion) != null) {
                    int i7 = WakelockPlusApiCompanion + 3;
                    ToggleMessageCompanion = i7 % 128;
                    int i8 = i7 % 2;
                    somaEditText.setText(finalDate);
                }
            }
        }
        return this;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        final PeriodFullFilterDatePickerHelper periodFullFilterDatePickerHelper = (PeriodFullFilterDatePickerHelper) objArr[0];
        ChipGroup chipGroup = (ChipGroup) objArr[1];
        final SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO = (SomaXpCategoryFilterItemVO) objArr[2];
        int i = 2 % 2;
        View viewInflate = LayoutInflater.from(periodFullFilterDatePickerHelper.ColorUtils).inflate(R.layout.IsEnabledMessageCompanion, (ViewGroup) chipGroup, false);
        Intrinsics.checkNotNull(viewInflate, "");
        Chip chip = (Chip) viewInflate;
        chip.setId(View.generateViewId());
        chip.setText(somaXpCategoryFilterItemVO.getLabel());
        chip.setChecked(somaXpCategoryFilterItemVO.isSelected());
        chip.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 81;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                PeriodFullFilterDatePickerHelper.ColorUtils(somaXpCategoryFilterItemVO, periodFullFilterDatePickerHelper, compoundButton, z);
                int i5 = ColorUtils + 43;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        int i2 = ToggleMessageCompanion + 107;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 14 / 0;
        }
        return chip;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void IsEnabledMessageCompanion(br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO r12, br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper r13, android.widget.CompoundButton r14, boolean r15) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r14, r1)
            com.google.android.material.chip.Chip r14 = (com.google.android.material.chip.Chip) r14
            r14.setCloseIconVisible(r15)
            r12.setSelected(r15)
            boolean r1 = r12.isDatePicker()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r3 = 0
            if (r1 == 0) goto L63
            int r1 = br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper.ToggleMessageCompanion
            int r1 = r1 + 49
            int r4 = r1 % 128
            br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper.WakelockPlusApiCompanion = r4
            int r1 = r1 % r0
            r4 = 1
            if (r1 == 0) goto L31
            r1 = 40
            int r1 = r1 / r3
            if (r15 != 0) goto L63
            goto L36
        L31:
            r1 = r15 ^ 1
            if (r1 == r4) goto L36
            goto L63
        L36:
            boolean r1 = r14.isShown()
            if (r1 == 0) goto L63
            java.lang.Object[] r10 = new java.lang.Object[r0]
            r10[r3] = r13
            r10[r4] = r12
            int r7 = com.google.android.gms.internal.location.zzct.ColorUtils()
            int r5 = com.google.android.gms.internal.location.zzct.ColorUtils()
            int r11 = com.google.android.gms.internal.location.zzct.ColorUtils()
            int r8 = com.google.android.gms.internal.location.zzct.ColorUtils()
            r6 = -422618847(0xffffffffe6cf5921, float:-4.89587E23)
            r9 = 422618847(0x1930a6df, float:9.132686E-24)
            ColorUtils(r5, r6, r7, r8, r9, r10, r11)
            kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r12 = r13.WakelockPlusApiCompanion
            if (r12 == 0) goto L99
            r12.invoke(r2)
            return
        L63:
            boolean r1 = r12.isDatePicker()
            if (r1 == 0) goto L7e
            if (r15 == 0) goto L7e
            boolean r15 = r14.isShown()
            if (r15 == 0) goto L7e
            int r14 = br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper.WakelockPlusApiCompanion
            int r14 = r14 + 33
            int r15 = r14 % 128
            br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper.ToggleMessageCompanion = r15
            int r14 = r14 % r0
            r13.ColorUtilsCompanion(r12)
            return
        L7e:
            boolean r12 = r14.isShown()
            if (r12 == 0) goto L99
            kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r12 = r13.WakelockPlusApiCompanion
            if (r12 == 0) goto L99
            int r13 = br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper.ToggleMessageCompanion
            int r13 = r13 + 49
            int r14 = r13 % 128
            br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper.WakelockPlusApiCompanion = r14
            int r13 = r13 % r0
            r12.invoke(r2)
            if (r13 == 0) goto L99
            r12 = 74
            int r12 = r12 / r3
        L99:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper.IsEnabledMessageCompanion(br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO, br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper, android.widget.CompoundButton, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002b A[PHI: r3
      0x002b: PHI (r3v5 com.xpinc.soma.textfield.SomaEditText) = (r3v4 com.xpinc.soma.textfield.SomaEditText), (r3v6 com.xpinc.soma.textfield.SomaEditText) binds: [B:8:0x0029, B:5:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object IsEnabledMessageCompanion(java.lang.Object[] r6) {
        /*
            r0 = 0
            r1 = r6[r0]
            br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper r1 = (br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper) r1
            r2 = 1
            r6 = r6[r2]
            br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO r6 = (br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO) r6
            r2 = 2
            int r3 = r2 % r2
            int r3 = br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper.ToggleMessageCompanion
            int r3 = r3 + 43
            int r4 = r3 % 128
            br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper.WakelockPlusApiCompanion = r4
            int r3 = r3 % r2
            r4 = 0
            if (r3 == 0) goto L24
            r6.setInitialDate(r4)
            com.xpinc.soma.textfield.SomaEditText r3 = r1.IsEnabledMessageCompanion
            r5 = 45
            int r5 = r5 / r0
            if (r3 == 0) goto L2e
            goto L2b
        L24:
            r6.setInitialDate(r4)
            com.xpinc.soma.textfield.SomaEditText r3 = r1.IsEnabledMessageCompanion
            if (r3 == 0) goto L2e
        L2b:
            r3.setText(r4)
        L2e:
            r6.setFinalDate(r4)
            com.xpinc.soma.textfield.SomaEditText r6 = r1.ColorUtilsCompanion
            if (r6 == 0) goto L41
            int r0 = br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper.ToggleMessageCompanion
            int r0 = r0 + 25
            int r1 = r0 % 128
            br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper.WakelockPlusApiCompanion = r1
            int r0 = r0 % r2
            r6.setText(r4)
        L41:
            int r6 = br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper.WakelockPlusApiCompanion
            int r6 = r6 + 43
            int r0 = r6 % 128
            br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper.ToggleMessageCompanion = r0
            int r6 = r6 % r2
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper.IsEnabledMessageCompanion(java.lang.Object[]):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0023 A[PHI: r1
      0x0023: PHI (r1v6 java.lang.String) = (r1v5 java.lang.String), (r1v14 java.lang.String) binds: [B:8:0x0021, B:5:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtilsCompanion(br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper.WakelockPlusApiCompanion
            int r1 = r1 + 105
            int r2 = r1 % 128
            br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L1b
            java.lang.String r1 = r5.getInitialDate()
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r3 = 20
            int r3 = r3 / r2
            if (r1 == 0) goto L39
            goto L23
        L1b:
            java.lang.String r1 = r5.getInitialDate()
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            if (r1 == 0) goto L39
        L23:
            boolean r1 = kotlin.text.StringsKt.isBlank(r1)
            if (r1 == 0) goto L2a
            goto L39
        L2a:
            java.lang.String r5 = r5.getFinalDate()
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            if (r5 == 0) goto L39
            boolean r5 = kotlin.text.StringsKt.isBlank(r5)
            if (r5 != 0) goto L39
            r2 = 1
        L39:
            kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r5 = r4.WakelockPlusApiCompanion
            if (r5 == 0) goto L5a
            int r1 = br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper.WakelockPlusApiCompanion
            int r1 = r1 + 109
            int r3 = r1 % 128
            br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper.ToggleMessageCompanion = r3
            int r1 = r1 % r0
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r2)
            r5.invoke(r1)
            int r5 = br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper.WakelockPlusApiCompanion
            int r5 = r5 + 39
            int r1 = r5 % 128
            br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper.ToggleMessageCompanion = r1
            int r5 = r5 % r0
            if (r5 != 0) goto L5a
            int r0 = r0 % 5
        L5a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper.ColorUtilsCompanion(br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessageCompanion(br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper.ToggleMessageCompanion
            int r1 = r1 + 71
            int r2 = r1 % 128
            br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            r3 = 0
            if (r1 != 0) goto L66
            if (r5 == 0) goto L1d
            int r2 = r2 + 109
            int r1 = r2 % 128
            br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper.ToggleMessageCompanion = r1
            int r2 = r2 % r0
            java.lang.String r1 = r5.getInitialDate()
            goto L1e
        L1d:
            r1 = r3
        L1e:
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r2 = 1
            if (r1 == 0) goto L44
            boolean r1 = kotlin.text.StringsKt.isBlank(r1)
            if (r1 != 0) goto L44
            if (r5 == 0) goto L38
            int r1 = br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper.ToggleMessageCompanion
            int r1 = r1 + 61
            int r3 = r1 % 128
            br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper.WakelockPlusApiCompanion = r3
            int r1 = r1 % r0
            java.lang.String r3 = r5.getFinalDate()
        L38:
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            if (r3 == 0) goto L44
            boolean r1 = kotlin.text.StringsKt.isBlank(r3)
            if (r1 != 0) goto L44
            r1 = r2
            goto L45
        L44:
            r1 = 0
        L45:
            if (r5 == 0) goto L4a
            r5.setSelected(r2)
        L4a:
            kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r5 = r4.WakelockPlusApiCompanion
            if (r5 == 0) goto L55
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r5.invoke(r1)
        L55:
            kotlin.jvm.functions.Function0<kotlin.Unit> r5 = r4.ToggleMessageCompanion
            if (r5 == 0) goto L65
            r5.invoke()
            int r5 = br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper.ToggleMessageCompanion
            int r5 = r5 + 59
            int r1 = r5 % 128
            br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper.WakelockPlusApiCompanion = r1
            int r5 = r5 % r0
        L65:
            return
        L66:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper.IsEnabledMessageCompanion(br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO):void");
    }

    public final PeriodFullFilterDatePickerHelper IsEnabledMessage(ChipGroup p0) {
        List<SomaXpCategoryFilterItemVO> items;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 43;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.setSingleSelection(true);
        p0.clearCheck();
        p0.removeAllViews();
        SomaXpCategoryFilterVO somaXpCategoryFilterVO = this.Messages_gKt;
        if (somaXpCategoryFilterVO != null && (items = somaXpCategoryFilterVO.getItems()) != null) {
            List<SomaXpCategoryFilterItemVO> list = items;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add((Chip) ColorUtils(zzct.ColorUtils(), 1913109042, zzct.ColorUtils(), zzct.ColorUtils(), -1913109040, new Object[]{this, p0, (SomaXpCategoryFilterItemVO) it.next()}, zzct.ColorUtils()));
            }
            ArrayList arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                p0.addView((Chip) it2.next());
                arrayList3.add(Unit.INSTANCE);
            }
            int i4 = WakelockPlusApiCompanion + 61;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        int i6 = ToggleMessageCompanion + 49;
        WakelockPlusApiCompanion = i6 % 128;
        int i7 = i6 % 2;
        return this;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        PeriodFullFilterDatePickerHelper periodFullFilterDatePickerHelper = (PeriodFullFilterDatePickerHelper) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 9;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        DatePickerDialogHelper datePickerDialogHelperFlutterError = FlutterError(periodFullFilterDatePickerHelper);
        int i4 = WakelockPlusApiCompanion + 117;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return datePickerDialogHelperFlutterError;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        PeriodFullFilterDatePickerHelper periodFullFilterDatePickerHelper = (PeriodFullFilterDatePickerHelper) objArr[0];
        SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO = (SomaXpCategoryFilterItemVO) objArr[1];
        View view = (View) objArr[2];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 117;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtilsCompanion(periodFullFilterDatePickerHelper, somaXpCategoryFilterItemVO);
            Callback.onClick_exit();
            int i4 = ToggleMessageCompanion + 111;
            WakelockPlusApiCompanion = i4 % 128;
            Object obj = null;
            if (i4 % 2 == 0) {
                return null;
            }
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public final PeriodFullFilterDatePickerHelper ColorUtilsCompanion(SomaTextView p0) {
        Object[] objArr = {this, p0};
        return (PeriodFullFilterDatePickerHelper) ColorUtils(zzct.ColorUtils(), -1435486408, zzct.ColorUtils(), zzct.ColorUtils(), 1435486412, objArr, zzct.ColorUtils());
    }

    public final PeriodFullFilterDatePickerHelper IsEnabledMessage(Function0<Unit> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (this.ToggleMessageCompanion == null) {
            this.ToggleMessageCompanion = p0;
            int i2 = WakelockPlusApiCompanion + 39;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 4 / 5;
            }
        }
        int i4 = ToggleMessageCompanion + 99;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return this;
    }

    public final PeriodFullFilterDatePickerHelper ColorUtils(Function1<? super Boolean, Unit> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (this.WakelockPlusApiCompanion == null) {
            int i2 = WakelockPlusApiCompanion + 45;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            this.WakelockPlusApiCompanion = p0;
            if (i3 == 0) {
                throw null;
            }
        }
        int i4 = WakelockPlusApiCompanion + 79;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return this;
    }

    public final PeriodFullFilterDatePickerHelper ColorUtils(SomaXpCategoryFilterVO p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (this.Messages_gKt == null) {
            int i2 = ToggleMessageCompanion + 15;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            this.Messages_gKt = p0;
        }
        int i4 = ToggleMessageCompanion + 15;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 75 / 0;
        }
        return this;
    }

    public final PeriodFullFilterDatePickerHelper IsEnabledMessageCompanion(SomaEditText p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 79;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (this.IsEnabledMessageCompanion == null) {
            int i4 = ToggleMessageCompanion + 21;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            this.IsEnabledMessageCompanion = p0;
            if (i5 != 0) {
                throw null;
            }
        }
        return this;
    }

    public final PeriodFullFilterDatePickerHelper IsEnabledMessage(SomaEditText p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 7;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (this.ColorUtilsCompanion == null) {
            int i4 = ToggleMessageCompanion + 39;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            this.ColorUtilsCompanion = p0;
            if (i5 != 0) {
                throw null;
            }
        }
        return this;
    }

    private final void FlutterError(SomaXpCategoryFilterItemVO p0) {
        int iColorUtils = zzct.ColorUtils();
        ColorUtils(zzct.ColorUtils(), -422618847, iColorUtils, zzct.ColorUtils(), 422618847, new Object[]{this, p0}, zzct.ColorUtils());
    }

    private static /* synthetic */ void ColorUtilsCompanion(PeriodFullFilterDatePickerHelper periodFullFilterDatePickerHelper, SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO, View view) {
        int iColorUtils = zzct.ColorUtils();
        ColorUtils(zzct.ColorUtils(), 746499291, iColorUtils, zzct.ColorUtils(), -746499290, new Object[]{periodFullFilterDatePickerHelper, somaXpCategoryFilterItemVO, view}, zzct.ColorUtils());
    }

    private static /* synthetic */ void FlutterError(PeriodFullFilterDatePickerHelper periodFullFilterDatePickerHelper, SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 51;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessage(periodFullFilterDatePickerHelper, somaXpCategoryFilterItemVO);
            Callback.onClick_exit();
            int i4 = WakelockPlusApiCompanion + 37;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private final Chip ColorUtilsCompanion(ChipGroup p0, SomaXpCategoryFilterItemVO p1) {
        Object[] objArr = {this, p0, p1};
        return (Chip) ColorUtils(zzct.ColorUtils(), 1913109042, zzct.ColorUtils(), zzct.ColorUtils(), -1913109040, objArr, zzct.ColorUtils());
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(PeriodFullFilterDatePickerHelper periodFullFilterDatePickerHelper, SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 39;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(periodFullFilterDatePickerHelper, somaXpCategoryFilterItemVO, view);
        if (i3 == 0) {
            throw null;
        }
        int i4 = ToggleMessageCompanion + 61;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ColorUtils(SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO, PeriodFullFilterDatePickerHelper periodFullFilterDatePickerHelper, CompoundButton compoundButton, boolean z) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 73;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(somaXpCategoryFilterItemVO, periodFullFilterDatePickerHelper, compoundButton, z);
        if (i3 == 0) {
            int i4 = 72 / 0;
        }
    }

    public static /* synthetic */ void ColorUtils(PeriodFullFilterDatePickerHelper periodFullFilterDatePickerHelper, SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 17;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = zzct.ColorUtils();
        ColorUtils(zzct.ColorUtils(), 746499291, iColorUtils, zzct.ColorUtils(), -746499290, new Object[]{periodFullFilterDatePickerHelper, somaXpCategoryFilterItemVO, view}, zzct.ColorUtils());
        int i4 = WakelockPlusApiCompanion + 5;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ DatePickerDialogHelper IsEnabledMessage(PeriodFullFilterDatePickerHelper periodFullFilterDatePickerHelper) {
        Object[] objArr = {periodFullFilterDatePickerHelper};
        return (DatePickerDialogHelper) ColorUtils(zzct.ColorUtils(), -1103207323, zzct.ColorUtils(), zzct.ColorUtils(), 1103207326, objArr, zzct.ColorUtils());
    }

    public static /* synthetic */ DatePickerDialogHelper IsEnabledMessageCompanion(PeriodFullFilterDatePickerHelper periodFullFilterDatePickerHelper) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 93;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        DatePickerDialogHelper datePickerDialogHelperColorUtilsCompanion = ColorUtilsCompanion(periodFullFilterDatePickerHelper);
        if (i3 == 0) {
            int i4 = 97 / 0;
        }
        return datePickerDialogHelperColorUtilsCompanion;
    }
}
