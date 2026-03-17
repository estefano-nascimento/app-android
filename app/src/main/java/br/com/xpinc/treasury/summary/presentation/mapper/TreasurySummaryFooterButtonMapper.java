package br.com.xpinc.treasury.summary.presentation.mapper;

import android.view.View;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.button.model.AcquisitionButtonVO;
import br.com.xpinc.acquisition.components.model.types.AcquisitionComponentButtonType;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentSpacingVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentStylesVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO;
import br.com.xpinc.acquisition.components.spacer.model.AcquisitionSpacerVO;
import br.com.xpinc.acquisition.components.utils.AcquisitionViewUiUtilsKt;
import br.com.xpinc.treasury.R;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002$\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00040\u0001B\t\b\u0007¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/treasury/summary/presentation/mapper/TreasurySummaryFooterButtonMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentVO;", "Lkotlin/jvm/JvmSuppressWildcards;", "<init>", "()V", "p0", "FlutterError", "(Ljava/util/List;)Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TreasurySummaryFooterButtonMapper implements IMapper<List<AcquisitionComponentVO>, List<AcquisitionComponentVO>> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Inject
    public TreasurySummaryFooterButtonMapper() {
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ List<AcquisitionComponentVO> map(List<AcquisitionComponentVO> list) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        List<AcquisitionComponentVO> listFlutterError = FlutterError(list);
        int i4 = ColorUtils + 21;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return listFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static List<AcquisitionComponentVO> FlutterError(List<? extends AcquisitionComponentVO> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ArrayList arrayList = new ArrayList();
        for (AcquisitionComponentVO acquisitionComponentVO : p0) {
            int i2 = ColorUtils + 21;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            arrayList.add(acquisitionComponentVO);
            List listListOf = CollectionsKt.listOf((Object[]) new AcquisitionComponentButtonType[]{AcquisitionComponentButtonType.PRIMARY_BLOCKED, AcquisitionComponentButtonType.SECONDARY_BLOCKED});
            if (!(!(acquisitionComponentVO instanceof AcquisitionButtonVO))) {
                int i4 = IsEnabledMessageCompanion + 61;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                if (!listListOf.contains(((AcquisitionButtonVO) acquisitionComponentVO).getType())) {
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "");
                    arrayList.add(new AcquisitionSpacerVO(string, AcquisitionComponentStylesVO.INSTANCE.getDEFAULT(), new Function1() { // from class: br.com.xpinc.treasury.summary.presentation.mapper.TreasurySummaryFooterButtonMapper$$ExternalSyntheticLambda0
                        private static int ColorUtils = 0;
                        private static int ColorUtilsCompanion = 1;

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            int i6 = 2 % 2;
                            int i7 = ColorUtilsCompanion + 93;
                            ColorUtils = i7 % 128;
                            int i8 = i7 % 2;
                            Unit unitColorUtilsCompanion = TreasurySummaryFooterButtonMapper.ColorUtilsCompanion((View) obj);
                            int i9 = ColorUtilsCompanion + 5;
                            ColorUtils = i9 % 128;
                            int i10 = i9 % 2;
                            return unitColorUtilsCompanion;
                        }
                    }));
                    int i6 = ColorUtils + 81;
                    IsEnabledMessageCompanion = i6 % 128;
                    int i7 = i6 % 2;
                }
            }
        }
        int i8 = IsEnabledMessageCompanion + 55;
        ColorUtils = i8 % 128;
        if (i8 % 2 == 0) {
            return arrayList;
        }
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        AcquisitionViewUiUtilsKt.IsEnabledMessageCompanion(view, new AcquisitionComponentSpacingVO(0, 0, -1, R.dimen.ColorUtilsCompanion, 3, null));
        Unit unit = Unit.INSTANCE;
        int i2 = ColorUtils + 23;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(view);
        int i4 = IsEnabledMessageCompanion + 59;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }
}
