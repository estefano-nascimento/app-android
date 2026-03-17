package br.com.xpinc.mobile.filters.category.util;

import android.app.DatePickerDialog;
import android.content.Context;
import br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO;
import br.com.xpinc.mobile.filters.category.model.PeriodType;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\"\u0012\u0019\u0010\u0006\u001a\u0015\u0012\u000b\u0012\t\u0018\u00010\u0003¢\u0006\u0002\b\u0004\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ1\u0010\u0011\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000b\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\f\u001a\u00020\u00172\u0006\u0010\u0006\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\u0018R)\u0010\u001a\u001a\u0015\u0012\u000b\u0012\t\u0018\u00010\u0003¢\u0006\u0002\b\u0004\u0012\u0004\u0012\u00020\u00050\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0019R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001f\u001a\u0006*\u00020\u001d0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001eR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010!"}, d2 = {"Lbr/com/xpinc/mobile/filters/category/util/DatePickerDialogHelper;", "Landroid/app/DatePickerDialog$OnDateSetListener;", "Lkotlin/Function1;", "Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterItemVO;", "Lkotlin/ParameterName;", "", "p0", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/content/Context;", "", "p1", "ColorUtilsCompanion", "(Landroid/content/Context;I)Lbr/com/xpinc/mobile/filters/category/util/DatePickerDialogHelper;", "Landroid/widget/DatePicker;", "p2", "p3", "onDateSet", "(Landroid/widget/DatePicker;III)V", "Lbr/com/xpinc/mobile/filters/category/model/PeriodType;", "Landroid/app/DatePickerDialog;", "FlutterError", "(Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterItemVO;Lbr/com/xpinc/mobile/filters/category/model/PeriodType;)Landroid/app/DatePickerDialog;", "", "(III)Ljava/lang/String;", "Lkotlin/jvm/functions/Function1;", "IsEnabledMessage", "ColorUtils", "Landroid/app/DatePickerDialog;", "Ljava/util/Calendar;", "Ljava/util/Calendar;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterItemVO;", "Lbr/com/xpinc/mobile/filters/category/model/PeriodType;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DatePickerDialogHelper implements DatePickerDialog.OnDateSetListener {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private DatePickerDialog FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Function1<? super SomaXpCategoryFilterItemVO, Unit> IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Calendar IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private PeriodType ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private SomaXpCategoryFilterItemVO ColorUtils;

    public DatePickerDialogHelper(Function1<? super SomaXpCategoryFilterItemVO, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.IsEnabledMessage = function1;
        this.IsEnabledMessageCompanion = Calendar.getInstance();
    }

    public final DatePickerDialogHelper ColorUtilsCompanion(Context p0, int p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 15;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        DatePickerDialog datePickerDialog = this.FlutterError;
        if (datePickerDialog == null) {
            datePickerDialog = new DatePickerDialog(p0, p1, this, this.IsEnabledMessageCompanion.get(1), this.IsEnabledMessageCompanion.get(2), this.IsEnabledMessageCompanion.get(5));
            int i4 = WakelockPlusApiCompanion + 63;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        this.FlutterError = datePickerDialog;
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003a A[PHI: r0
      0x003a: PHI (r0v10 br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO) = 
      (r0v9 br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO)
      (r0v11 br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO)
     binds: [B:16:0x0038, B:13:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.app.DatePickerDialog.OnDateSetListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onDateSet(android.widget.DatePicker r4, int r5, int r6, int r7) {
        /*
            r3 = this;
            r4 = 2
            int r0 = r4 % r4
            br.com.xpinc.mobile.filters.category.model.PeriodType r0 = r3.ColorUtilsCompanion
            r1 = -1
            if (r0 != 0) goto L13
            int r0 = br.com.xpinc.mobile.filters.category.util.DatePickerDialogHelper.WakelockPlusApiCompanion
            int r0 = r0 + 113
            int r2 = r0 % 128
            br.com.xpinc.mobile.filters.category.util.DatePickerDialogHelper.ToggleMessageCompanion = r2
            int r0 = r0 % r4
            r0 = r1
            goto L1b
        L13:
            int[] r2 = br.com.xpinc.mobile.filters.category.util.DatePickerDialogHelper.WhenMappings.$EnumSwitchMapping$0
            int r0 = r0.ordinal()
            r0 = r2[r0]
        L1b:
            if (r0 == r1) goto L5c
            r1 = 1
            if (r0 == r1) goto L48
            if (r0 != r4) goto L42
            int r0 = br.com.xpinc.mobile.filters.category.util.DatePickerDialogHelper.WakelockPlusApiCompanion
            int r0 = r0 + 119
            int r1 = r0 % 128
            br.com.xpinc.mobile.filters.category.util.DatePickerDialogHelper.ToggleMessageCompanion = r1
            int r0 = r0 % r4
            if (r0 == 0) goto L36
            br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO r0 = r3.ColorUtils
            r1 = 25
            int r1 = r1 / 0
            if (r0 == 0) goto L5c
            goto L3a
        L36:
            br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO r0 = r3.ColorUtils
            if (r0 == 0) goto L5c
        L3a:
            java.lang.String r5 = r3.ColorUtilsCompanion(r5, r6, r7)
            r0.setFinalDate(r5)
            goto L5c
        L42:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        L48:
            br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO r0 = r3.ColorUtils
            if (r0 == 0) goto L5c
            int r1 = br.com.xpinc.mobile.filters.category.util.DatePickerDialogHelper.ToggleMessageCompanion
            int r1 = r1 + 55
            int r2 = r1 % 128
            br.com.xpinc.mobile.filters.category.util.DatePickerDialogHelper.WakelockPlusApiCompanion = r2
            int r1 = r1 % r4
            java.lang.String r5 = r3.ColorUtilsCompanion(r5, r6, r7)
            r0.setInitialDate(r5)
        L5c:
            kotlin.jvm.functions.Function1<? super br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO, kotlin.Unit> r5 = r3.IsEnabledMessage
            if (r5 == 0) goto L7a
            int r6 = br.com.xpinc.mobile.filters.category.util.DatePickerDialogHelper.WakelockPlusApiCompanion
            int r6 = r6 + 93
            int r7 = r6 % 128
            br.com.xpinc.mobile.filters.category.util.DatePickerDialogHelper.ToggleMessageCompanion = r7
            int r6 = r6 % r4
            if (r6 == 0) goto L75
            br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO r4 = r3.ColorUtils
            r5.invoke(r4)
            r4 = 84
            int r4 = r4 / 0
            goto L7a
        L75:
            br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO r4 = r3.ColorUtils
            r5.invoke(r4)
        L7a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.filters.category.util.DatePickerDialogHelper.onDateSet(android.widget.DatePicker, int, int, int):void");
    }

    private final String ColorUtilsCompanion(int p0, int p1, int p2) {
        int i = 2 % 2;
        this.IsEnabledMessageCompanion.set(p0, p1, p2);
        String str = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(this.IsEnabledMessageCompanion.getTime());
        Intrinsics.checkNotNullExpressionValue(str, "");
        int i2 = WakelockPlusApiCompanion + 73;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 53 / 0;
        }
        return str;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        static {
            int[] iArr = new int[PeriodType.values().length];
            try {
                iArr[PeriodType.INITIAL.ordinal()] = 1;
                int i = ColorUtilsCompanion + 113;
                IsEnabledMessage = i % 128;
                if (i % 2 != 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PeriodType.FINAL.ordinal()] = 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i4 = ColorUtilsCompanion + 61;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public final DatePickerDialog FlutterError(SomaXpCategoryFilterItemVO p0, PeriodType p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 81;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        this.ColorUtils = p0;
        this.ColorUtilsCompanion = p1;
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        DatePickerDialog datePickerDialog = this.FlutterError;
        int i4 = ToggleMessageCompanion + 89;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return datePickerDialog;
    }
}
