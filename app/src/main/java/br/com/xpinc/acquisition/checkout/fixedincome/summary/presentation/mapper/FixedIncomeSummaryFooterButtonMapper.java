package br.com.xpinc.acquisition.checkout.fixedincome.summary.presentation.mapper;

import android.view.View;
import br.com.xpinc.acquisition.checkout.fixedincome.R;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.button.model.AcquisitionButtonVO;
import br.com.xpinc.acquisition.components.model.types.AcquisitionComponentButtonType;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentSpacingVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentStylesVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO;
import br.com.xpinc.acquisition.components.spacer.model.AcquisitionSpacerVO;
import br.com.xpinc.acquisition.components.utils.AcquisitionViewUiUtilsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002$\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00040\u0001B\t\b\u0007¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/summary/presentation/mapper/FixedIncomeSummaryFooterButtonMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentVO;", "Lkotlin/jvm/JvmSuppressWildcards;", "<init>", "()V", "p0", "ColorUtils", "(Ljava/util/List;)Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FixedIncomeSummaryFooterButtonMapper implements IMapper<List<AcquisitionComponentVO>, List<AcquisitionComponentVO>> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Inject
    public FixedIncomeSummaryFooterButtonMapper() {
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ List<AcquisitionComponentVO> map(List<AcquisitionComponentVO> list) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<AcquisitionComponentVO> listColorUtils = ColorUtils(list);
        int i4 = ColorUtilsCompanion + 21;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return listColorUtils;
    }

    public static List<AcquisitionComponentVO> ColorUtils(List<? extends AcquisitionComponentVO> p0) {
        AcquisitionComponentVO acquisitionComponentVO;
        AcquisitionButtonVO acquisitionButtonVO;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = p0.iterator();
        int i2 = ColorUtilsCompanion + 97;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        while (!(!it.hasNext())) {
            int i4 = ColorUtilsCompanion + 105;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                acquisitionComponentVO = (AcquisitionComponentVO) it.next();
                arrayList.add(acquisitionComponentVO);
                int i5 = 5 / 0;
                if (acquisitionComponentVO instanceof AcquisitionButtonVO) {
                    acquisitionButtonVO = (AcquisitionButtonVO) acquisitionComponentVO;
                    if (acquisitionButtonVO.getType() == AcquisitionComponentButtonType.PRIMARY_BLOCKED && acquisitionButtonVO.getType() != AcquisitionComponentButtonType.SECONDARY_BLOCKED) {
                        String string = UUID.randomUUID().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "");
                        arrayList.add(new AcquisitionSpacerVO(string, AcquisitionComponentStylesVO.INSTANCE.getDEFAULT(), new Function1() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.summary.presentation.mapper.FixedIncomeSummaryFooterButtonMapper$$ExternalSyntheticLambda0
                            private static int ColorUtilsCompanion = 1;
                            private static int IsEnabledMessage;

                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                int i6 = 2 % 2;
                                int i7 = ColorUtilsCompanion + 111;
                                IsEnabledMessage = i7 % 128;
                                int i8 = i7 % 2;
                                Unit unitIsEnabledMessage = FixedIncomeSummaryFooterButtonMapper.IsEnabledMessage((View) obj);
                                int i9 = IsEnabledMessage + 105;
                                ColorUtilsCompanion = i9 % 128;
                                int i10 = i9 % 2;
                                return unitIsEnabledMessage;
                            }
                        }));
                    }
                }
            } else {
                acquisitionComponentVO = (AcquisitionComponentVO) it.next();
                arrayList.add(acquisitionComponentVO);
                if (acquisitionComponentVO instanceof AcquisitionButtonVO) {
                    acquisitionButtonVO = (AcquisitionButtonVO) acquisitionComponentVO;
                    if (acquisitionButtonVO.getType() == AcquisitionComponentButtonType.PRIMARY_BLOCKED) {
                    }
                }
            }
        }
        return arrayList;
    }

    private static final Unit FlutterError(View view) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        AcquisitionViewUiUtilsKt.IsEnabledMessageCompanion(view, new AcquisitionComponentSpacingVO(0, 0, -1, R.dimen.FlutterError, 3, null));
        Unit unit = Unit.INSTANCE;
        int i2 = ColorUtilsCompanion + 87;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(view);
        int i4 = IsEnabledMessageCompanion + 35;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 9 / 0;
        }
        return unitFlutterError;
    }
}
