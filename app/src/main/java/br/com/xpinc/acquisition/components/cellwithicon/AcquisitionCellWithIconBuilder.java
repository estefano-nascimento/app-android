package br.com.xpinc.acquisition.components.cellwithicon;

import android.content.Context;
import android.view.ContextThemeWrapper;
import br.com.xpinc.acquisition.components.R;
import br.com.xpinc.acquisition.components.cellwithicon.model.AcquisitionCellWithIconVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import com.xpinc.soma.cells.cell.SomaCell;
import com.xpinc.soma.cells.cell.SomaCellControlType;
import com.xpinc.soma.cells.cell.SomaCellVO;
import com.xpinc.soma.view.StateComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J(\u0010\n\u001a\u00020\u00002\u0019\u0010\u0003\u001a\u0015\u0012\u000b\u0012\t\u0018\u00010\u0007¢\u0006\u0002\b\b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\n\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\f¢\u0006\u0004\b\n\u0010\u000eR+\u0010\n\u001a\u0017\u0012\u000b\u0012\t\u0018\u00010\u0007¢\u0006\u0002\b\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/acquisition/components/cellwithicon/AcquisitionCellWithIconBuilder;", "", "Landroid/content/Context;", "p0", "<init>", "(Landroid/content/Context;)V", "Lkotlin/Function1;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "Lkotlin/ParameterName;", "", "IsEnabledMessage", "(Lkotlin/jvm/functions/Function1;)Lbr/com/xpinc/acquisition/components/cellwithicon/AcquisitionCellWithIconBuilder;", "Lbr/com/xpinc/acquisition/components/cellwithicon/model/AcquisitionCellWithIconVO;", "Lcom/xpinc/soma/cells/cell/SomaCell;", "(Lbr/com/xpinc/acquisition/components/cellwithicon/model/AcquisitionCellWithIconVO;)Lcom/xpinc/soma/cells/cell/SomaCell;", "ColorUtils", "Lkotlin/jvm/functions/Function1;", "FlutterError", "Lcom/xpinc/soma/cells/cell/SomaCell;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionCellWithIconBuilder {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Function1<? super AcquisitionActionVO, Unit> IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SomaCell IsEnabledMessageCompanion;

    public AcquisitionCellWithIconBuilder(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessageCompanion = new SomaCell(new ContextThemeWrapper(context, R.style.IEngagementSignalsCallback), null, 0, 0, 14, null);
    }

    public final SomaCell IsEnabledMessage(final AcquisitionCellWithIconVO p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        SomaCell somaCell = this.IsEnabledMessageCompanion;
        somaCell.setCurrentState(StateComponent.State.ColorUtilsCompanion);
        somaCell.setSomaCellVO(new SomaCellVO(p0.getTitle(), p0.getDescription(), null, p0.getShowDivider(), new SomaCellControlType.ChevronRight(null, 1, null), null, new Function1() { // from class: br.com.xpinc.acquisition.components.cellwithicon.AcquisitionCellWithIconBuilder$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 47;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    AcquisitionCellWithIconBuilder.ColorUtils(this.ColorUtilsCompanion, p0);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitColorUtils = AcquisitionCellWithIconBuilder.ColorUtils(this.ColorUtilsCompanion, p0);
                int i4 = IsEnabledMessageCompanion + 11;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return unitColorUtils;
            }
        }, 36, null));
        int i2 = ColorUtilsCompanion + 11;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 77 / 0;
        }
        return somaCell;
    }

    private static final Unit ColorUtilsCompanion(AcquisitionCellWithIconBuilder acquisitionCellWithIconBuilder, AcquisitionCellWithIconVO acquisitionCellWithIconVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(acquisitionCellWithIconBuilder, "");
        Intrinsics.checkNotNullParameter(acquisitionCellWithIconVO, "");
        Function1<? super AcquisitionActionVO, Unit> function1 = acquisitionCellWithIconBuilder.IsEnabledMessage;
        if (function1 != null) {
            int i4 = IsEnabledMessageCompanion + 93;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            function1.invoke(acquisitionCellWithIconVO.getAction());
        }
        Unit unit = Unit.INSTANCE;
        int i6 = IsEnabledMessageCompanion + 121;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    public final AcquisitionCellWithIconBuilder IsEnabledMessage(Function1<? super AcquisitionActionVO, Unit> p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessage = p0;
        int i4 = IsEnabledMessageCompanion + 75;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return this;
        }
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(AcquisitionCellWithIconBuilder acquisitionCellWithIconBuilder, AcquisitionCellWithIconVO acquisitionCellWithIconVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(acquisitionCellWithIconBuilder, acquisitionCellWithIconVO);
        int i4 = ColorUtilsCompanion + 47;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }
}
