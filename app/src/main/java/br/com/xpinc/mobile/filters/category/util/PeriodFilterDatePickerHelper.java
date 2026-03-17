package br.com.xpinc.mobile.filters.category.util;

import android.app.DatePickerDialog;
import android.content.Context;
import android.view.View;
import br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO;
import br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO;
import br.com.xpinc.mobile.filters.category.model.PeriodType;
import br.com.xpinc.mobile.soma.filters.R;
import com.dynatrace.android.callback.Callback;
import com.google.crypto.tink.util.SecretBytes;
import com.xpinc.soma.textfield.SomaEditText;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\u00020\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0010¢\u0006\u0004\b\u000e\u0010\u0012J\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u0013J\r\u0010\t\u001a\u00020\u0000¢\u0006\u0004\b\t\u0010\u0014J\r\u0010\u0011\u001a\u00020\u0000¢\u0006\u0004\b\u0011\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0019R\u001b\u0010\u0011\u001a\u00020\u001a8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0017\u0010\u001dR\u001b\u0010\u0015\u001a\u00020\u001a8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u001c\u001a\u0004\b\u0015\u0010\u001dR\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u001eR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001eR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R$\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b!\u0010\""}, d2 = {"Lbr/com/xpinc/mobile/filters/category/util/PeriodFilterDatePickerHelper;", "", "Landroid/content/Context;", "p0", "Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterVO;", "p1", "<init>", "(Landroid/content/Context;Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterVO;)V", "Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterItemVO;", "IsEnabledMessage", "(Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterItemVO;)Lbr/com/xpinc/mobile/filters/category/util/PeriodFilterDatePickerHelper;", "Lkotlin/Function1;", "", "", "IsEnabledMessageCompanion", "(Lkotlin/jvm/functions/Function1;)Lbr/com/xpinc/mobile/filters/category/util/PeriodFilterDatePickerHelper;", "Lcom/xpinc/soma/textfield/SomaEditText;", "FlutterError", "(Lcom/xpinc/soma/textfield/SomaEditText;)Lbr/com/xpinc/mobile/filters/category/util/PeriodFilterDatePickerHelper;", "()V", "()Lbr/com/xpinc/mobile/filters/category/util/PeriodFilterDatePickerHelper;", "ColorUtils", "(Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterItemVO;)V", "ColorUtilsCompanion", "Landroid/content/Context;", "Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterVO;", "Lbr/com/xpinc/mobile/filters/category/util/DatePickerDialogHelper;", "ToggleMessageCompanion", "Lkotlin/Lazy;", "()Lbr/com/xpinc/mobile/filters/category/util/DatePickerDialogHelper;", "Lcom/xpinc/soma/textfield/SomaEditText;", "WakelockPlusApiCompanion", "Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterItemVO;", "WakelockPlusApi", "Lkotlin/jvm/functions/Function1;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PeriodFilterDatePickerHelper {
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private SomaEditText ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Context IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private SomaEditText ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SomaXpCategoryFilterVO IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Lazy FlutterError;
    private Function1<? super Boolean, Unit> WakelockPlusApi;
    private SomaXpCategoryFilterItemVO WakelockPlusApiCompanion;

    public static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i6;
        int i9 = ~(i7 | i8);
        int i10 = (~(i7 | i4)) | i9;
        int i11 = (~((~i4) | i7 | i6)) | (~(i8 | i2));
        int i12 = i2 + i6 + i3 + (531708263 * i) + ((-608630064) * i5);
        int i13 = i12 * i12;
        int i14 = (i2 * (-228234701)) + 730857472 + ((-228234701) * i6) + (i9 * (-1010133554)) + (i10 * (-1010133554)) + ((-1010133554) * i11) + ((-1238368256) * i3) + ((-45088768) * i) + ((-419430400) * i5) + ((-1471938560) * i13);
        int i15 = ((i2 * (-1679524527)) - 150938974) + (i6 * (-1679524527)) + (i9 * 282) + (i10 * 282) + (i11 * 282) + (i3 * (-1679524245)) + (i * (-166744051)) + (i5 * 2062148848) + (i13 * (-865337344));
        int i16 = i14 + (i15 * i15 * (-1617166336));
        return i16 != 1 ? i16 != 2 ? i16 != 3 ? IsEnabledMessageCompanion(objArr) : ColorUtilsCompanion(objArr) : FlutterError(objArr) : ColorUtils(objArr);
    }

    public PeriodFilterDatePickerHelper(Context context, SomaXpCategoryFilterVO somaXpCategoryFilterVO) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(somaXpCategoryFilterVO, "");
        this.IsEnabledMessageCompanion = context;
        this.IsEnabledMessage = somaXpCategoryFilterVO;
        this.FlutterError = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.filters.category.util.PeriodFilterDatePickerHelper$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 79;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    PeriodFilterDatePickerHelper.FlutterError(this.IsEnabledMessageCompanion);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                DatePickerDialogHelper datePickerDialogHelperFlutterError = PeriodFilterDatePickerHelper.FlutterError(this.IsEnabledMessageCompanion);
                int i3 = ColorUtilsCompanion + 105;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 73 / 0;
                }
                return datePickerDialogHelperFlutterError;
            }
        });
        this.ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.filters.category.util.PeriodFilterDatePickerHelper$$ExternalSyntheticLambda3
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 97;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                PeriodFilterDatePickerHelper periodFilterDatePickerHelper = this.ColorUtils;
                if (i3 != 0) {
                    return PeriodFilterDatePickerHelper.IsEnabledMessageCompanion(periodFilterDatePickerHelper);
                }
                PeriodFilterDatePickerHelper.IsEnabledMessageCompanion(periodFilterDatePickerHelper);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    public static final /* synthetic */ void ColorUtilsCompanion(PeriodFilterDatePickerHelper periodFilterDatePickerHelper, SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 79;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        periodFilterDatePickerHelper.ColorUtils(somaXpCategoryFilterItemVO);
        if (i3 == 0) {
            throw null;
        }
    }

    private static final DatePickerDialogHelper ColorUtils(PeriodFilterDatePickerHelper periodFilterDatePickerHelper) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(periodFilterDatePickerHelper, "");
        DatePickerDialogHelper datePickerDialogHelper = new DatePickerDialogHelper(new PeriodFilterDatePickerHelper$initialDatePickerDialogHelper$2$1(periodFilterDatePickerHelper));
        int i2 = Messages_gKt + 49;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return datePickerDialogHelper;
        }
        throw null;
    }

    private final DatePickerDialogHelper ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 93;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return (DatePickerDialogHelper) this.FlutterError.getValue();
        }
        int i3 = 57 / 0;
        return (DatePickerDialogHelper) this.FlutterError.getValue();
    }

    private final DatePickerDialogHelper ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 19;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return (DatePickerDialogHelper) this.ColorUtils.getValue();
        }
        int i3 = 96 / 0;
        return (DatePickerDialogHelper) this.ColorUtils.getValue();
    }

    private static final DatePickerDialogHelper ColorUtilsCompanion(PeriodFilterDatePickerHelper periodFilterDatePickerHelper) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(periodFilterDatePickerHelper, "");
        DatePickerDialogHelper datePickerDialogHelper = new DatePickerDialogHelper(new PeriodFilterDatePickerHelper$finalDatePickerDialogHelper$2$1(periodFilterDatePickerHelper));
        int i2 = Messages_gKt + 15;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 89 / 0;
        }
        return datePickerDialogHelper;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        PeriodFilterDatePickerHelper periodFilterDatePickerHelper = (PeriodFilterDatePickerHelper) objArr[0];
        int i = 2 % 2;
        SomaEditText somaEditText = periodFilterDatePickerHelper.ColorUtilsCompanion;
        if (somaEditText != null) {
            int i2 = Messages_gKt + 99;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO = periodFilterDatePickerHelper.WakelockPlusApiCompanion;
            somaEditText.setText(somaXpCategoryFilterItemVO != null ? somaXpCategoryFilterItemVO.getInitialDate() : null);
        }
        SomaEditText somaEditText2 = periodFilterDatePickerHelper.ToggleMessageCompanion;
        if (somaEditText2 != null) {
            int i4 = Messages_gKt + 61;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO2 = periodFilterDatePickerHelper.WakelockPlusApiCompanion;
            somaEditText2.setText(somaXpCategoryFilterItemVO2 != null ? somaXpCategoryFilterItemVO2.getFinalDate() : null);
            int i6 = ToggleMessage + 109;
            Messages_gKt = i6 % 128;
            int i7 = i6 % 2;
        }
        return null;
    }

    public final PeriodFilterDatePickerHelper IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 121;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        SomaEditText somaEditText = this.ColorUtilsCompanion;
        if (somaEditText != null) {
            somaEditText.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.filters.category.util.PeriodFilterDatePickerHelper$$ExternalSyntheticLambda0
                private static int ColorUtils = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessageCompanion + 69;
                    ColorUtils = i5 % 128;
                    if (i5 % 2 != 0) {
                        PeriodFilterDatePickerHelper.ColorUtilsCompanion(this.ColorUtilsCompanion, view);
                        throw null;
                    }
                    PeriodFilterDatePickerHelper.ColorUtilsCompanion(this.ColorUtilsCompanion, view);
                    int i6 = ColorUtils + 29;
                    IsEnabledMessageCompanion = i6 % 128;
                    int i7 = i6 % 2;
                }
            });
            int i4 = Messages_gKt + 13;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
        }
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x004b A[PHI: r5
      0x004b: PHI (r5v5 android.app.DatePickerDialog) = (r5v4 android.app.DatePickerDialog), (r5v11 android.app.DatePickerDialog) binds: [B:8:0x0049, B:5:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object IsEnabledMessageCompanion(java.lang.Object[] r5) {
        /*
            r0 = 0
            r5 = r5[r0]
            br.com.xpinc.mobile.filters.category.util.PeriodFilterDatePickerHelper r5 = (br.com.xpinc.mobile.filters.category.util.PeriodFilterDatePickerHelper) r5
            r1 = 2
            int r2 = r1 % r1
            int r2 = br.com.xpinc.mobile.filters.category.util.PeriodFilterDatePickerHelper.ToggleMessage
            int r2 = r2 + 83
            int r3 = r2 % 128
            br.com.xpinc.mobile.filters.category.util.PeriodFilterDatePickerHelper.Messages_gKt = r3
            int r2 = r2 % r1
            java.lang.String r3 = ""
            if (r2 == 0) goto L32
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            br.com.xpinc.mobile.filters.category.util.DatePickerDialogHelper r2 = r5.ColorUtilsCompanion()
            android.content.Context r3 = r5.IsEnabledMessageCompanion
            int r4 = br.com.xpinc.mobile.soma.filters.R.style.ColorUtilsCompanion
            br.com.xpinc.mobile.filters.category.util.DatePickerDialogHelper r2 = r2.ColorUtilsCompanion(r3, r4)
            br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO r5 = r5.WakelockPlusApiCompanion
            br.com.xpinc.mobile.filters.category.model.PeriodType r3 = br.com.xpinc.mobile.filters.category.model.PeriodType.INITIAL
            android.app.DatePickerDialog r5 = r2.FlutterError(r5, r3)
            r2 = 94
            int r2 = r2 / r0
            if (r5 == 0) goto L57
            goto L4b
        L32:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            br.com.xpinc.mobile.filters.category.util.DatePickerDialogHelper r0 = r5.ColorUtilsCompanion()
            android.content.Context r2 = r5.IsEnabledMessageCompanion
            int r3 = br.com.xpinc.mobile.soma.filters.R.style.ColorUtilsCompanion
            br.com.xpinc.mobile.filters.category.util.DatePickerDialogHelper r0 = r0.ColorUtilsCompanion(r2, r3)
            br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO r5 = r5.WakelockPlusApiCompanion
            br.com.xpinc.mobile.filters.category.model.PeriodType r2 = br.com.xpinc.mobile.filters.category.model.PeriodType.INITIAL
            android.app.DatePickerDialog r5 = r0.FlutterError(r5, r2)
            if (r5 == 0) goto L57
        L4b:
            int r0 = br.com.xpinc.mobile.filters.category.util.PeriodFilterDatePickerHelper.ToggleMessage
            int r0 = r0 + 101
            int r2 = r0 % 128
            br.com.xpinc.mobile.filters.category.util.PeriodFilterDatePickerHelper.Messages_gKt = r2
            int r0 = r0 % r1
            r5.show()
        L57:
            int r5 = br.com.xpinc.mobile.filters.category.util.PeriodFilterDatePickerHelper.Messages_gKt
            int r5 = r5 + 11
            int r0 = r5 % 128
            br.com.xpinc.mobile.filters.category.util.PeriodFilterDatePickerHelper.ToggleMessage = r0
            int r5 = r5 % r1
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.filters.category.util.PeriodFilterDatePickerHelper.IsEnabledMessageCompanion(java.lang.Object[]):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001b A[PHI: r1
      0x001b: PHI (r1v5 com.xpinc.soma.textfield.SomaEditText) = (r1v4 com.xpinc.soma.textfield.SomaEditText), (r1v12 com.xpinc.soma.textfield.SomaEditText) binds: [B:8:0x0019, B:5:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.mobile.filters.category.util.PeriodFilterDatePickerHelper FlutterError() {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.filters.category.util.PeriodFilterDatePickerHelper.Messages_gKt
            int r1 = r1 + 55
            int r2 = r1 % 128
            br.com.xpinc.mobile.filters.category.util.PeriodFilterDatePickerHelper.ToggleMessage = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L17
            com.xpinc.soma.textfield.SomaEditText r1 = r3.ToggleMessageCompanion
            r2 = 39
            int r2 = r2 / 0
            if (r1 == 0) goto L2c
            goto L1b
        L17:
            com.xpinc.soma.textfield.SomaEditText r1 = r3.ToggleMessageCompanion
            if (r1 == 0) goto L2c
        L1b:
            br.com.xpinc.mobile.filters.category.util.PeriodFilterDatePickerHelper$$ExternalSyntheticLambda1 r2 = new br.com.xpinc.mobile.filters.category.util.PeriodFilterDatePickerHelper$$ExternalSyntheticLambda1
            r2.<init>()
            r1.setOnClickListener(r2)
            int r1 = br.com.xpinc.mobile.filters.category.util.PeriodFilterDatePickerHelper.ToggleMessage
            int r1 = r1 + 69
            int r2 = r1 % 128
            br.com.xpinc.mobile.filters.category.util.PeriodFilterDatePickerHelper.Messages_gKt = r2
            int r1 = r1 % r0
        L2c:
            int r1 = br.com.xpinc.mobile.filters.category.util.PeriodFilterDatePickerHelper.ToggleMessage
            int r1 = r1 + 121
            int r2 = r1 % 128
            br.com.xpinc.mobile.filters.category.util.PeriodFilterDatePickerHelper.Messages_gKt = r2
            int r1 = r1 % r0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.filters.category.util.PeriodFilterDatePickerHelper.FlutterError():br.com.xpinc.mobile.filters.category.util.PeriodFilterDatePickerHelper");
    }

    private static final void IsEnabledMessage(PeriodFilterDatePickerHelper periodFilterDatePickerHelper) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 67;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(periodFilterDatePickerHelper, "");
        DatePickerDialog datePickerDialogFlutterError = periodFilterDatePickerHelper.ColorUtils().ColorUtilsCompanion(periodFilterDatePickerHelper.IsEnabledMessageCompanion, R.style.ColorUtilsCompanion).FlutterError(periodFilterDatePickerHelper.WakelockPlusApiCompanion, PeriodType.FINAL);
        if (datePickerDialogFlutterError != null) {
            int i4 = Messages_gKt + 43;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            datePickerDialogFlutterError.show();
            if (i5 == 0) {
                int i6 = 5 / 0;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtils(br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO r8) {
        /*
            r7 = this;
            r0 = 2
            int r1 = r0 % r0
            r1 = 0
            if (r8 == 0) goto Lb
            java.lang.String r2 = r8.getInitialDate()
            goto Lc
        Lb:
            r2 = r1
        Lc:
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L50
            int r5 = br.com.xpinc.mobile.filters.category.util.PeriodFilterDatePickerHelper.Messages_gKt
            int r5 = r5 + 95
            int r6 = r5 % 128
            br.com.xpinc.mobile.filters.category.util.PeriodFilterDatePickerHelper.ToggleMessage = r6
            int r5 = r5 % r0
            if (r5 != 0) goto L28
            boolean r2 = kotlin.text.StringsKt.isBlank(r2)
            r5 = 20
            int r5 = r5 / r4
            r2 = r2 ^ r3
            if (r2 == 0) goto L50
            goto L2e
        L28:
            boolean r2 = kotlin.text.StringsKt.isBlank(r2)
            if (r2 != 0) goto L50
        L2e:
            int r2 = br.com.xpinc.mobile.filters.category.util.PeriodFilterDatePickerHelper.Messages_gKt
            int r5 = r2 + 73
            int r6 = r5 % 128
            br.com.xpinc.mobile.filters.category.util.PeriodFilterDatePickerHelper.ToggleMessage = r6
            int r5 = r5 % r0
            if (r8 == 0) goto L44
            int r2 = r2 + 43
            int r1 = r2 % 128
            br.com.xpinc.mobile.filters.category.util.PeriodFilterDatePickerHelper.ToggleMessage = r1
            int r2 = r2 % r0
            java.lang.String r1 = r8.getFinalDate()
        L44:
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            if (r1 == 0) goto L50
            boolean r0 = kotlin.text.StringsKt.isBlank(r1)
            if (r0 != 0) goto L50
            r0 = r3
            goto L51
        L50:
            r0 = r4
        L51:
            br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO r1 = r7.IsEnabledMessage
            java.util.List r1 = r1.getItems()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L5d:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L6d
            java.lang.Object r2 = r1.next()
            br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO r2 = (br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO) r2
            r2.setSelected(r4)
            goto L5d
        L6d:
            if (r8 == 0) goto L72
            r8.setSelected(r3)
        L72:
            kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r8 = r7.WakelockPlusApi
            if (r8 == 0) goto L7d
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r8.invoke(r0)
        L7d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.filters.category.util.PeriodFilterDatePickerHelper.ColorUtils(br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO):void");
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        PeriodFilterDatePickerHelper periodFilterDatePickerHelper = (PeriodFilterDatePickerHelper) objArr[0];
        SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO = (SomaXpCategoryFilterItemVO) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 21;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaXpCategoryFilterItemVO, "");
        if (i3 != 0) {
            SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO2 = periodFilterDatePickerHelper.WakelockPlusApiCompanion;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (periodFilterDatePickerHelper.WakelockPlusApiCompanion == null) {
            int i4 = ToggleMessage + 23;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            periodFilterDatePickerHelper.WakelockPlusApiCompanion = somaXpCategoryFilterItemVO;
            if (i5 != 0) {
                int i6 = 72 / 0;
            }
        }
        return periodFilterDatePickerHelper;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        PeriodFilterDatePickerHelper periodFilterDatePickerHelper = (PeriodFilterDatePickerHelper) objArr[0];
        Function1<? super Boolean, Unit> function1 = (Function1) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        if (periodFilterDatePickerHelper.WakelockPlusApi == null) {
            int i2 = ToggleMessage + 45;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            periodFilterDatePickerHelper.WakelockPlusApi = function1;
            if (i3 != 0) {
                int i4 = 56 / 0;
            }
        }
        int i5 = ToggleMessage + 95;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            return periodFilterDatePickerHelper;
        }
        throw null;
    }

    public final void IsEnabledMessageCompanion() {
        ColorUtilsCompanion(new Object[]{this}, SecretBytes.ColorUtils(), -1001249643, SecretBytes.ColorUtils(), SecretBytes.ColorUtils(), SecretBytes.ColorUtils(), 1001249645);
    }

    public final PeriodFilterDatePickerHelper IsEnabledMessageCompanion(Function1<? super Boolean, Unit> p0) {
        return (PeriodFilterDatePickerHelper) ColorUtilsCompanion(new Object[]{this, p0}, SecretBytes.ColorUtils(), -1915862208, SecretBytes.ColorUtils(), SecretBytes.ColorUtils(), SecretBytes.ColorUtils(), 1915862209);
    }

    public final PeriodFilterDatePickerHelper IsEnabledMessage(SomaXpCategoryFilterItemVO p0) {
        return (PeriodFilterDatePickerHelper) ColorUtilsCompanion(new Object[]{this, p0}, SecretBytes.ColorUtils(), -513961608, SecretBytes.ColorUtils(), SecretBytes.ColorUtils(), SecretBytes.ColorUtils(), 513961611);
    }

    public final PeriodFilterDatePickerHelper FlutterError(SomaEditText p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (this.ColorUtilsCompanion == null) {
            int i2 = Messages_gKt + 111;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            this.ColorUtilsCompanion = p0;
            if (i3 == 0) {
                throw null;
            }
        }
        int i4 = Messages_gKt + 119;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.mobile.filters.category.util.PeriodFilterDatePickerHelper IsEnabledMessageCompanion(com.xpinc.soma.textfield.SomaEditText r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.filters.category.util.PeriodFilterDatePickerHelper.Messages_gKt
            int r1 = r1 + 91
            int r2 = r1 % 128
            br.com.xpinc.mobile.filters.category.util.PeriodFilterDatePickerHelper.ToggleMessage = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            if (r1 != 0) goto L1c
            com.xpinc.soma.textfield.SomaEditText r1 = r3.ToggleMessageCompanion
            r2 = 51
            int r2 = r2 / 0
            if (r1 != 0) goto L2b
            goto L20
        L1c:
            com.xpinc.soma.textfield.SomaEditText r1 = r3.ToggleMessageCompanion
            if (r1 != 0) goto L2b
        L20:
            int r1 = br.com.xpinc.mobile.filters.category.util.PeriodFilterDatePickerHelper.Messages_gKt
            int r1 = r1 + 57
            int r2 = r1 % 128
            br.com.xpinc.mobile.filters.category.util.PeriodFilterDatePickerHelper.ToggleMessage = r2
            int r1 = r1 % r0
            r3.ToggleMessageCompanion = r4
        L2b:
            int r4 = br.com.xpinc.mobile.filters.category.util.PeriodFilterDatePickerHelper.ToggleMessage
            int r4 = r4 + 15
            int r1 = r4 % 128
            br.com.xpinc.mobile.filters.category.util.PeriodFilterDatePickerHelper.Messages_gKt = r1
            int r4 = r4 % r0
            if (r4 == 0) goto L3a
            r4 = 55
            int r4 = r4 / 0
        L3a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.filters.category.util.PeriodFilterDatePickerHelper.IsEnabledMessageCompanion(com.xpinc.soma.textfield.SomaEditText):br.com.xpinc.mobile.filters.category.util.PeriodFilterDatePickerHelper");
    }

    private static final void WakelockPlusApi(PeriodFilterDatePickerHelper periodFilterDatePickerHelper) {
        ColorUtilsCompanion(new Object[]{periodFilterDatePickerHelper}, SecretBytes.ColorUtils(), -541534477, SecretBytes.ColorUtils(), SecretBytes.ColorUtils(), SecretBytes.ColorUtils(), 541534477);
    }

    private static /* synthetic */ void FlutterError(PeriodFilterDatePickerHelper periodFilterDatePickerHelper, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 43;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtilsCompanion(new Object[]{periodFilterDatePickerHelper}, SecretBytes.ColorUtils(), -541534477, SecretBytes.ColorUtils(), SecretBytes.ColorUtils(), SecretBytes.ColorUtils(), 541534477);
            Callback.onClick_exit();
            int i4 = Messages_gKt + 59;
            ToggleMessage = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void IsEnabledMessage(PeriodFilterDatePickerHelper periodFilterDatePickerHelper, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 97;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessage(periodFilterDatePickerHelper);
            Callback.onClick_exit();
            int i4 = ToggleMessage + 63;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(PeriodFilterDatePickerHelper periodFilterDatePickerHelper, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 45;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(periodFilterDatePickerHelper, view);
        if (i3 == 0) {
            int i4 = 4 / 0;
        }
        int i5 = ToggleMessage + 69;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
    }

    public static /* synthetic */ void ColorUtilsCompanion(PeriodFilterDatePickerHelper periodFilterDatePickerHelper, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 69;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(periodFilterDatePickerHelper, view);
        int i4 = Messages_gKt + 23;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ DatePickerDialogHelper IsEnabledMessageCompanion(PeriodFilterDatePickerHelper periodFilterDatePickerHelper) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 115;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        DatePickerDialogHelper datePickerDialogHelperColorUtilsCompanion = ColorUtilsCompanion(periodFilterDatePickerHelper);
        int i4 = Messages_gKt + 79;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return datePickerDialogHelperColorUtilsCompanion;
    }

    public static /* synthetic */ DatePickerDialogHelper FlutterError(PeriodFilterDatePickerHelper periodFilterDatePickerHelper) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 85;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(periodFilterDatePickerHelper);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        DatePickerDialogHelper datePickerDialogHelperColorUtils = ColorUtils(periodFilterDatePickerHelper);
        int i3 = Messages_gKt + 83;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return datePickerDialogHelperColorUtils;
    }
}
