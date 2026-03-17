package br.com.xpinc.pix.pix_receipts.base.presentation;

import android.content.res.Resources;
import br.com.xpinc.financecomponenents.success.model.Receipt;
import br.com.xpinc.financecomponenents.success.model.ReceiptVO;
import br.com.xpinc.financecomponenents.success.model.ReceiptVOAction;
import br.com.xpinc.financecomponenents.success.model.ReceiptVOInfo;
import br.com.xpinc.financecomponenents.success.model.ReceiptVOSections;
import br.com.xpinc.financecomponenents.success.model.ReceiptVOStatus;
import br.com.xpinc.financecomponenents.success.model.ReceiptVOStatusIcon;
import br.com.xpinc.financecomponenents.success.model.ReceiptVOText;
import br.com.xpinc.financecomponenents.success.model.Receipts;
import br.com.xpinc.mobile.soma.toggle.BuildConfig;
import br.com.xpinc.pix.pix_receipts.R;
import br.com.xpinc.pix.pix_receipts.base.domain.model.PixReceipt;
import br.com.xpinc.pix.pix_receipts.base.domain.model.PixReceiptPurpose;
import br.com.xpinc.pix.pix_receipts.base.domain.model.PixReceiptStatus;
import br.com.xpinc.pix.pix_receipts.base.domain.model.TransactionType;
import java.util.Iterator;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u0013\u0010\n\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\n\u0010\u000eJ\u001b\u0010\u000f\u001a\u00020\r*\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u000b\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u000b\u0010\u0013J\u0017\u0010\b\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\b\u0010\u0013R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0014"}, d2 = {"Lbr/com/xpinc/pix/pix_receipts/base/presentation/PixReceiptUIModel;", "Lbr/com/xpinc/pix/pix_receipts/base/presentation/IPixReceiptUIModel;", "Landroid/content/res/Resources;", "p0", "<init>", "(Landroid/content/res/Resources;)V", "Lbr/com/xpinc/pix/pix_receipts/base/domain/model/PixReceipt;", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "ColorUtilsCompanion", "(Lbr/com/xpinc/pix/pix_receipts/base/domain/model/PixReceipt;)Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "ColorUtils", "IsEnabledMessageCompanion", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOSections$Builder;", "", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOSections$Builder;)V", "FlutterError", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOSections$Builder;Lbr/com/xpinc/pix/pix_receipts/base/domain/model/PixReceipt;)V", "Lbr/com/xpinc/pix/pix_receipts/base/domain/model/PixReceiptPurpose;", "", "(Lbr/com/xpinc/pix/pix_receipts/base/domain/model/PixReceiptPurpose;)Ljava/lang/String;", "Landroid/content/res/Resources;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixReceiptUIModel implements IPixReceiptUIModel {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Resources ColorUtils;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i;
        int i8 = ~i4;
        int i9 = ~(i7 | i8);
        int i10 = ~(i6 | i4);
        int i11 = i9 | i10;
        int i12 = ~i6;
        int i13 = i9 | (~(i12 | i)) | i10;
        int i14 = (~(i4 | i6 | i)) | (~(i7 | i12 | i8));
        int i15 = i6 + i + i2 + (1322235619 * i3) + (440487356 * i5);
        int i16 = i15 * i15;
        int i17 = (((-1102165783) * i6) - 2100690944) + ((-281430247) * i) + ((-820735536) * i11) + (i13 * 410367768) + (410367768 * i14) + ((-691798016) * i2) + ((-942931968) * i3) + ((-1410334720) * i5) + (1251606528 * i16);
        int i18 = (i6 * 157034417) + 1376579869 + (i * 157036385) + (i11 * (-1968)) + (i13 * 984) + (i14 * 984) + (i2 * 157035401) + (i3 * (-982187909)) + (i5 * (-1869533796)) + (i16 * (-899022848));
        int i19 = i17 + (i18 * i18 * (-511311872));
        if (i19 == 1) {
            return ColorUtils(objArr);
        }
        if (i19 != 2) {
            return i19 != 3 ? i19 != 4 ? IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr) : IsEnabledMessageCompanion(objArr);
        }
        PixReceiptUIModel pixReceiptUIModel = (PixReceiptUIModel) objArr[0];
        ReceiptVOStatus.Builder builder = (ReceiptVOStatus.Builder) objArr[1];
        int i20 = 2 % 2;
        int i21 = IsEnabledMessageCompanion + 67;
        ColorUtilsCompanion = i21 % 128;
        int i22 = i21 % 2;
        Intrinsics.checkNotNullParameter(pixReceiptUIModel, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.setTitle(pixReceiptUIModel.ColorUtils.getString(R.string.WakelockPlusApiCodec));
        builder.setDescription(pixReceiptUIModel.ColorUtils.getString(R.string.CoroutineDebuggingKt));
        builder.setIcon(ReceiptVOStatusIcon.Clock.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i23 = ColorUtilsCompanion + 53;
        IsEnabledMessageCompanion = i23 % 128;
        int i24 = i23 % 2;
        return unit;
    }

    @Inject
    public PixReceiptUIModel(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "");
        this.ColorUtils = resources;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        PixReceiptUIModel pixReceiptUIModel = (PixReceiptUIModel) objArr[0];
        PixReceipt pixReceipt = (PixReceipt) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(pixReceipt, "");
            pixReceipt.getStatus();
            PixReceiptStatus pixReceiptStatus = PixReceiptStatus.Success;
            throw null;
        }
        Intrinsics.checkNotNullParameter(pixReceipt, "");
        if (pixReceipt.getStatus() != PixReceiptStatus.Success) {
            return pixReceiptUIModel.ColorUtils(pixReceipt);
        }
        int i3 = ColorUtilsCompanion + 57;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return (ReceiptVO) ColorUtils(-1028132926, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), 1028132926, new Object[]{pixReceiptUIModel, pixReceipt});
        }
        Object[] objArr2 = {pixReceiptUIModel, pixReceipt};
        int i4 = 9 / 0;
        return (ReceiptVO) ColorUtils(-1028132926, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), 1028132926, objArr2);
    }

    private static final Unit FlutterError(PixReceiptUIModel pixReceiptUIModel, ReceiptVOText.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pixReceiptUIModel, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.setTitleText(pixReceiptUIModel.ColorUtils.getString(R.string.ArtificialStackFrames));
        builder.setHeaderText(pixReceiptUIModel.ColorUtils.getString(R.string.WakelockPlusApiCompanionExternalSyntheticLambda1));
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 73;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit IsEnabledMessage(PixReceipt pixReceipt, ReceiptVOInfo.Builder builder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pixReceipt, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.setText(pixReceipt.getInfo());
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 63;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private static final Unit IsEnabledMessage(final PixReceiptUIModel pixReceiptUIModel, final PixReceipt pixReceipt, ReceiptVOSections.Builder builder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(pixReceiptUIModel, "");
        Intrinsics.checkNotNullParameter(pixReceipt, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.paymentStatus(new Function1() { // from class: br.com.xpinc.pix.pix_receipts.base.presentation.PixReceiptUIModel$$ExternalSyntheticLambda8
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 99;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = PixReceiptUIModel.FlutterError(this.ColorUtils, (ReceiptVOStatus.Builder) obj);
                if (i4 != 0) {
                    int i5 = 70 / 0;
                }
                return unitFlutterError;
            }
        });
        builder.paymentInfo(new Function1() { // from class: br.com.xpinc.pix.pix_receipts.base.presentation.PixReceiptUIModel$$ExternalSyntheticLambda9
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 67;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                PixReceipt pixReceipt2 = pixReceipt;
                ReceiptVOInfo.Builder builder2 = (ReceiptVOInfo.Builder) obj;
                if (i4 != 0) {
                    return PixReceiptUIModel.FlutterError(pixReceipt2, builder2);
                }
                PixReceiptUIModel.FlutterError(pixReceipt2, builder2);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        FlutterError(builder, pixReceipt);
        pixReceiptUIModel.ColorUtils(builder);
        Unit unit = Unit.INSTANCE;
        int i2 = ColorUtilsCompanion + 101;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit FlutterError(br.com.xpinc.pix.pix_receipts.base.domain.model.PixReceipt r4, br.com.xpinc.pix.pix_receipts.base.presentation.PixReceiptUIModel r5, br.com.xpinc.financecomponenents.success.model.ReceiptVOText.Builder r6) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.pix.pix_receipts.base.presentation.PixReceiptUIModel.IsEnabledMessageCompanion
            int r1 = r1 + 99
            int r2 = r1 % 128
            br.com.xpinc.pix.pix_receipts.base.presentation.PixReceiptUIModel.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L28
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r2)
            br.com.xpinc.pix.pix_receipts.base.domain.model.TransactionType r1 = r4.getTransactionType()
            int[] r3 = br.com.xpinc.pix.pix_receipts.base.presentation.PixReceiptUIModel.WhenMappings.$EnumSwitchMapping$0
            int r1 = r1.ordinal()
            r1 = r3[r1]
            if (r1 != 0) goto L55
            goto L40
        L28:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r2)
            br.com.xpinc.pix.pix_receipts.base.domain.model.TransactionType r1 = r4.getTransactionType()
            int[] r3 = br.com.xpinc.pix.pix_receipts.base.presentation.PixReceiptUIModel.WhenMappings.$EnumSwitchMapping$0
            int r1 = r1.ordinal()
            r1 = r3[r1]
            r3 = 1
            if (r1 != r3) goto L55
        L40:
            android.content.res.Resources r1 = r5.ColorUtils
            int r3 = br.com.xpinc.pix.pix_receipts.R.string.WakelockPlusApiCompanioncodec2
            java.lang.String r1 = r1.getString(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            int r2 = br.com.xpinc.pix.pix_receipts.base.presentation.PixReceiptUIModel.ColorUtilsCompanion
            int r2 = r2 + 77
            int r3 = r2 % 128
            br.com.xpinc.pix.pix_receipts.base.presentation.PixReceiptUIModel.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            goto L6b
        L55:
            br.com.xpinc.pix.pix_receipts.base.domain.model.PixReceiptPurpose r1 = r4.getPurpose()
            java.lang.String r1 = r5.IsEnabledMessageCompanion(r1)
            int r2 = br.com.xpinc.pix.pix_receipts.base.presentation.PixReceiptUIModel.IsEnabledMessageCompanion
            int r2 = r2 + 53
            int r3 = r2 % 128
            br.com.xpinc.pix.pix_receipts.base.presentation.PixReceiptUIModel.ColorUtilsCompanion = r3
            int r2 = r2 % r0
            if (r2 == 0) goto L6b
            r0 = 3
            int r0 = r0 / 5
        L6b:
            r6.setTitleText(r1)
            br.com.xpinc.pix.pix_receipts.base.domain.model.PixReceiptPurpose r4 = r4.getPurpose()
            java.lang.String r4 = r5.ColorUtilsCompanion(r4)
            r6.setHeaderText(r4)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_receipts.base.presentation.PixReceiptUIModel.FlutterError(br.com.xpinc.pix.pix_receipts.base.domain.model.PixReceipt, br.com.xpinc.pix.pix_receipts.base.presentation.PixReceiptUIModel, br.com.xpinc.financecomponenents.success.model.ReceiptVOText$Builder):kotlin.Unit");
    }

    private static final Unit ColorUtils(PixReceiptUIModel pixReceiptUIModel, ReceiptVOStatus.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pixReceiptUIModel, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.setTitle(pixReceiptUIModel.ColorUtils.getString(R.string.WakelockPlusApiCodec));
        builder.setDescription(pixReceiptUIModel.ColorUtils.getString(R.string._BOUNDARY));
        builder.setIcon(ReceiptVOStatusIcon.Check.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 89;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(PixReceipt pixReceipt, ReceiptVOInfo.Builder builder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(pixReceipt, "");
            Intrinsics.checkNotNullParameter(builder, "");
            builder.setText(pixReceipt.getInfo());
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(pixReceipt, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.setText(pixReceipt.getInfo());
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        final PixReceiptUIModel pixReceiptUIModel = (PixReceiptUIModel) objArr[0];
        final PixReceipt pixReceipt = (PixReceipt) objArr[1];
        ReceiptVOSections.Builder builder = (ReceiptVOSections.Builder) objArr[2];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(pixReceiptUIModel, "");
        Intrinsics.checkNotNullParameter(pixReceipt, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.paymentStatus(new Function1() { // from class: br.com.xpinc.pix.pix_receipts.base.presentation.PixReceiptUIModel$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 55;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                PixReceiptUIModel pixReceiptUIModel2 = this.IsEnabledMessage;
                ReceiptVOStatus.Builder builder2 = (ReceiptVOStatus.Builder) obj;
                if (i4 != 0) {
                    return PixReceiptUIModel.ColorUtilsCompanion(pixReceiptUIModel2, builder2);
                }
                PixReceiptUIModel.ColorUtilsCompanion(pixReceiptUIModel2, builder2);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        builder.paymentInfo(new Function1() { // from class: br.com.xpinc.pix.pix_receipts.base.presentation.PixReceiptUIModel$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 37;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    PixReceiptUIModel.ColorUtilsCompanion(pixReceipt, (ReceiptVOInfo.Builder) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitColorUtilsCompanion = PixReceiptUIModel.ColorUtilsCompanion(pixReceipt, (ReceiptVOInfo.Builder) obj);
                int i4 = ColorUtils + 9;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 33 / 0;
                }
                return unitColorUtilsCompanion;
            }
        });
        FlutterError(builder, pixReceipt);
        pixReceiptUIModel.ColorUtils(builder);
        Unit unit = Unit.INSTANCE;
        int i2 = ColorUtilsCompanion + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private final void ColorUtils(ReceiptVOSections.Builder builder) {
        int i = 2 % 2;
        builder.callToAction(new Function1() { // from class: br.com.xpinc.pix.pix_receipts.base.presentation.PixReceiptUIModel$$ExternalSyntheticLambda7
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 79;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = PixReceiptUIModel.FlutterError(this.IsEnabledMessageCompanion, (ReceiptVOAction.Builder) obj);
                if (i4 == 0) {
                    int i5 = 83 / 0;
                }
                return unitFlutterError;
            }
        });
        int i2 = IsEnabledMessageCompanion + 85;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit IsEnabledMessageCompanion(PixReceiptUIModel pixReceiptUIModel, ReceiptVOAction.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(pixReceiptUIModel, "");
            Intrinsics.checkNotNullParameter(builder, "");
            builder.setLabel(pixReceiptUIModel.ColorUtils.getString(R.string.Messages_gKt));
            builder.setIcon(R.drawable.ColorUtilsCompanion);
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(pixReceiptUIModel, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.setLabel(pixReceiptUIModel.ColorUtils.getString(R.string.Messages_gKt));
        builder.setIcon(R.drawable.ColorUtilsCompanion);
        Unit unit2 = Unit.INSTANCE;
        int i3 = IsEnabledMessageCompanion + 11;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private static void FlutterError(ReceiptVOSections.Builder builder, final PixReceipt pixReceipt) {
        int i = 2 % 2;
        builder.receipts(new Function1() { // from class: br.com.xpinc.pix.pix_receipts.base.presentation.PixReceiptUIModel$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 19;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = PixReceiptUIModel.FlutterError(pixReceipt, (Receipts) obj);
                int i5 = IsEnabledMessage + 125;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 58 / 0;
                }
                return unitFlutterError;
            }
        });
        int i2 = IsEnabledMessageCompanion + 1;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 67 / 0;
        }
    }

    private static final Unit IsEnabledMessage(String str, String str2, Receipt.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(builder, "");
            builder.setLabel(str);
            builder.setValue(str2);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.setLabel(str);
        builder.setValue(str2);
        Unit unit2 = Unit.INSTANCE;
        int i3 = ColorUtilsCompanion + 101;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return unit2;
        }
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessage(PixReceipt pixReceipt, Receipts receipts) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(pixReceipt, "");
        Intrinsics.checkNotNullParameter(receipts, "");
        Iterator<T> it = pixReceipt.getData().iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            final String str = (String) pair.component1();
            final String str2 = (String) pair.component2();
            receipts.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.pix.pix_receipts.base.presentation.PixReceiptUIModel$$ExternalSyntheticLambda6
                private static int ColorUtilsCompanion = 0;
                private static int IsEnabledMessage = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessage + 63;
                    ColorUtilsCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    Unit unitColorUtils = PixReceiptUIModel.ColorUtils(str, str2, (Receipt.Builder) obj);
                    int i5 = ColorUtilsCompanion + 87;
                    IsEnabledMessage = i5 % 128;
                    if (i5 % 2 == 0) {
                        int i6 = 96 / 0;
                    }
                    return unitColorUtils;
                }
            });
            int i2 = IsEnabledMessageCompanion + 63;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
        }
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 75;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final String IsEnabledMessageCompanion(PixReceiptPurpose p0) {
        String string;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = WhenMappings.$EnumSwitchMapping$1[p0.ordinal()];
        if (i4 == 1) {
            string = this.ColorUtils.getString(R.string.ICustomTabsCallbackDefault);
        } else if (i4 == 2) {
            string = this.ColorUtils.getString(R.string.WakelockPlusApiCompanion);
        } else {
            if (i4 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            int i5 = IsEnabledMessageCompanion + 101;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                this.ColorUtils.getString(R.string.WakelockPlusApi);
                throw null;
            }
            string = this.ColorUtils.getString(R.string.WakelockPlusApi);
            int i6 = ColorUtilsCompanion + 63;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        Intrinsics.checkNotNull(string);
        return string;
    }

    private final String ColorUtilsCompanion(PixReceiptPurpose p0) {
        String string;
        int i = 2 % 2;
        int i2 = WhenMappings.$EnumSwitchMapping$1[p0.ordinal()];
        if (i2 != 1) {
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 67;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0 ? i2 == 2 : i2 == 5) {
                string = this.ColorUtils.getString(R.string.ToggleMessage);
                int i5 = ColorUtilsCompanion + 59;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            } else {
                int i7 = i3 + 117;
                ColorUtilsCompanion = i7 % 128;
                if (i7 % 2 == 0 ? i2 != 3 : i2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                string = this.ColorUtils.getString(R.string.ToggleMessageCompanion);
            }
        } else {
            string = this.ColorUtils.getString(R.string.WakelockPlusApiCompanionExternalSyntheticLambda0);
        }
        Intrinsics.checkNotNull(string);
        return string;
    }

    private final ReceiptVO ColorUtils(final PixReceipt p0) {
        int i = 2 % 2;
        ReceiptVO.Companion companion = ReceiptVO.INSTANCE;
        ReceiptVO.Builder builder = new ReceiptVO.Builder();
        builder.usingAs(new Function1() { // from class: br.com.xpinc.pix.pix_receipts.base.presentation.PixReceiptUIModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 121;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unit = (Unit) PixReceiptUIModel.ColorUtils(-27107602, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), 27107606, new Object[]{this.IsEnabledMessage, (ReceiptVOText.Builder) obj});
                int i4 = ColorUtils + 111;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return unit;
            }
        });
        builder.withSections(new Function1() { // from class: br.com.xpinc.pix.pix_receipts.base.presentation.PixReceiptUIModel$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 21;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = PixReceiptUIModel.IsEnabledMessageCompanion(this.FlutterError, p0, (ReceiptVOSections.Builder) obj);
                int i5 = IsEnabledMessageCompanion + 75;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        });
        ReceiptVO receiptVOBuild = builder.build();
        int i2 = IsEnabledMessageCompanion + 53;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return receiptVOBuild;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        final PixReceiptUIModel pixReceiptUIModel = (PixReceiptUIModel) objArr[0];
        final PixReceipt pixReceipt = (PixReceipt) objArr[1];
        int i = 2 % 2;
        ReceiptVO.Companion companion = ReceiptVO.INSTANCE;
        ReceiptVO.Builder builder = new ReceiptVO.Builder();
        builder.usingAs(new Function1() { // from class: br.com.xpinc.pix.pix_receipts.base.presentation.PixReceiptUIModel$$ExternalSyntheticLambda10
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 121;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    PixReceiptUIModel.ColorUtils(pixReceipt, pixReceiptUIModel, (ReceiptVOText.Builder) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitColorUtils = PixReceiptUIModel.ColorUtils(pixReceipt, pixReceiptUIModel, (ReceiptVOText.Builder) obj);
                int i4 = FlutterError + 105;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return unitColorUtils;
            }
        });
        builder.withSections(new Function1() { // from class: br.com.xpinc.pix.pix_receipts.base.presentation.PixReceiptUIModel$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 61;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                PixReceiptUIModel pixReceiptUIModel2 = this.ColorUtils;
                if (i4 == 0) {
                    return PixReceiptUIModel.ColorUtilsCompanion(pixReceiptUIModel2, pixReceipt, (ReceiptVOSections.Builder) obj);
                }
                Unit unitColorUtilsCompanion = PixReceiptUIModel.ColorUtilsCompanion(pixReceiptUIModel2, pixReceipt, (ReceiptVOSections.Builder) obj);
                int i5 = 25 / 0;
                return unitColorUtilsCompanion;
            }
        });
        ReceiptVO receiptVOBuild = builder.build();
        int i2 = ColorUtilsCompanion + 55;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return receiptVOBuild;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        PixReceiptUIModel pixReceiptUIModel = (PixReceiptUIModel) objArr[0];
        ReceiptVOText.Builder builder = (ReceiptVOText.Builder) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(pixReceiptUIModel, builder);
        int i4 = ColorUtilsCompanion + 109;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unitFlutterError;
        }
        throw null;
    }

    @Override // br.com.xpinc.pix.pix_receipts.base.presentation.IPixReceiptUIModel
    public final ReceiptVO ColorUtilsCompanion(PixReceipt p0) {
        return (ReceiptVO) ColorUtils(2091030587, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), -2091030584, new Object[]{this, p0});
    }

    private static final Unit IsEnabledMessage(PixReceiptUIModel pixReceiptUIModel, ReceiptVOStatus.Builder builder) {
        return (Unit) ColorUtils(-1641434876, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), 1641434878, new Object[]{pixReceiptUIModel, builder});
    }

    private static final Unit ColorUtils(PixReceiptUIModel pixReceiptUIModel, PixReceipt pixReceipt, ReceiptVOSections.Builder builder) {
        return (Unit) ColorUtils(-990321279, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), 990321280, new Object[]{pixReceiptUIModel, pixReceipt, builder});
    }

    private final ReceiptVO IsEnabledMessageCompanion(PixReceipt p0) {
        return (ReceiptVO) ColorUtils(-1028132926, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), 1028132926, new Object[]{this, p0});
    }

    public static /* synthetic */ Unit FlutterError(PixReceiptUIModel pixReceiptUIModel, ReceiptVOStatus.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) ColorUtils(-1641434876, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), 1641434878, new Object[]{pixReceiptUIModel, builder});
        int i4 = IsEnabledMessageCompanion + 63;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(PixReceipt pixReceipt, ReceiptVOInfo.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(pixReceipt, builder);
        }
        IsEnabledMessage(pixReceipt, builder);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(PixReceipt pixReceipt, Receipts receipts) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(pixReceipt, receipts);
        if (i3 != 0) {
            int i4 = 33 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 85;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(PixReceipt pixReceipt, ReceiptVOInfo.Builder builder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(pixReceipt, builder);
        if (i3 != 0) {
            int i4 = 48 / 0;
        }
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit FlutterError(PixReceiptUIModel pixReceiptUIModel, ReceiptVOAction.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(pixReceiptUIModel, builder);
        if (i3 == 0) {
            int i4 = 15 / 0;
        }
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessage(PixReceiptUIModel pixReceiptUIModel, ReceiptVOText.Builder builder) {
        return (Unit) ColorUtils(-27107602, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), 27107606, new Object[]{pixReceiptUIModel, builder});
    }

    public static /* synthetic */ Unit ColorUtils(String str, String str2, Receipt.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            IsEnabledMessage(str, str2, builder);
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(str, str2, builder);
        int i3 = ColorUtilsCompanion + 23;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return unitIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(PixReceiptUIModel pixReceiptUIModel, PixReceipt pixReceipt, ReceiptVOSections.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(pixReceiptUIModel, pixReceipt, builder);
        }
        IsEnabledMessage(pixReceiptUIModel, pixReceipt, builder);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(PixReceiptUIModel pixReceiptUIModel, ReceiptVOStatus.Builder builder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(pixReceiptUIModel, builder);
        }
        ColorUtils(pixReceiptUIModel, builder);
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        static {
            int[] iArr = new int[TransactionType.values().length];
            try {
                iArr[TransactionType.Devolution.ordinal()] = 1;
            } catch (Exception e) {
                throw e;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PixReceiptPurpose.values().length];
            try {
                iArr2[PixReceiptPurpose.PurchaseOrTransfer.ordinal()] = 1;
                int i = IsEnabledMessageCompanion + 37;
                IsEnabledMessage = i % 128;
                if (i % 2 != 0) {
                    int i2 = 4 / 2;
                } else {
                    int i3 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[PixReceiptPurpose.Change.ordinal()] = 2;
                int i4 = IsEnabledMessage + 1;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 2 % 2;
                }
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[PixReceiptPurpose.Withdraw.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(PixReceiptUIModel pixReceiptUIModel, PixReceipt pixReceipt, ReceiptVOSections.Builder builder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (Unit) ColorUtils(-990321279, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), 990321280, new Object[]{pixReceiptUIModel, pixReceipt, builder});
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(PixReceipt pixReceipt, PixReceiptUIModel pixReceiptUIModel, ReceiptVOText.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(pixReceipt, pixReceiptUIModel, builder);
            throw null;
        }
        Unit unitFlutterError = FlutterError(pixReceipt, pixReceiptUIModel, builder);
        int i3 = ColorUtilsCompanion + 71;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unitFlutterError;
    }
}
