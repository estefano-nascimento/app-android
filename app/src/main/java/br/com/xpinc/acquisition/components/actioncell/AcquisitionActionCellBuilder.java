package br.com.xpinc.acquisition.components.actioncell;

import android.content.Context;
import br.com.xpinc.acquisition.components.R;
import br.com.xpinc.acquisition.components.actioncell.model.AcquisitionActionCellVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import com.xpinc.soma.cells.cell.SomaCell;
import com.xpinc.soma.cells.cell.SomaCellControlType;
import com.xpinc.soma.cells.cell.SomaCellImageType;
import com.xpinc.soma.cells.cell.SomaCellVO;
import com.xpinc.soma.utils.Style;
import com.xpinc.soma.utils.StyleTextExtensionKt;
import com.xpinc.soma.view.StateComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J(\u0010\n\u001a\u00020\u00002\u0019\u0010\u0003\u001a\u0015\u0012\u000b\u0012\t\u0018\u00010\u0007¢\u0006\u0002\b\b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R+\u0010\u0014\u001a\u0017\u0012\u000b\u0012\t\u0018\u00010\u0007¢\u0006\u0002\b\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0013"}, d2 = {"Lbr/com/xpinc/acquisition/components/actioncell/AcquisitionActionCellBuilder;", "", "Landroid/content/Context;", "p0", "<init>", "(Landroid/content/Context;)V", "Lkotlin/Function1;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "Lkotlin/ParameterName;", "", "ColorUtils", "(Lkotlin/jvm/functions/Function1;)Lbr/com/xpinc/acquisition/components/actioncell/AcquisitionActionCellBuilder;", "Lbr/com/xpinc/acquisition/components/actioncell/model/AcquisitionActionCellVO;", "Lcom/xpinc/soma/cells/cell/SomaCell;", "ColorUtilsCompanion", "(Lbr/com/xpinc/acquisition/components/actioncell/model/AcquisitionActionCellVO;)Lcom/xpinc/soma/cells/cell/SomaCell;", "FlutterError", "Landroid/content/Context;", "IsEnabledMessageCompanion", "Lkotlin/jvm/functions/Function1;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionActionCellBuilder {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Function1<? super AcquisitionActionVO, Unit> IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Context IsEnabledMessageCompanion;

    public AcquisitionActionCellBuilder(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessageCompanion = context;
    }

    public final SomaCell ColorUtilsCompanion(final AcquisitionActionCellVO p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        SomaCell somaCell = new SomaCell(this.IsEnabledMessageCompanion, null, 0, 0, 14, null);
        somaCell.setCurrentState(StateComponent.State.ColorUtilsCompanion);
        somaCell.setSomaCellVO(new SomaCellVO(StyleTextExtensionKt.IsEnabledMessage(p0.getTitle(), new Style[0]), StyleTextExtensionKt.IsEnabledMessage(p0.getDescription(), new Style[0]), null, p0.getHasDivisor(), new SomaCellControlType.ChevronRight(null, 1, null), new SomaCellImageType.Icon(R.drawable.IsEnabledMessage, 0, null, 6, null), new Function1() { // from class: br.com.xpinc.acquisition.components.actioncell.AcquisitionActionCellBuilder$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 9;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                AcquisitionActionCellBuilder acquisitionActionCellBuilder = this.IsEnabledMessage;
                if (i4 == 0) {
                    return AcquisitionActionCellBuilder.ColorUtilsCompanion(acquisitionActionCellBuilder, p0);
                }
                Unit unitColorUtilsCompanion = AcquisitionActionCellBuilder.ColorUtilsCompanion(acquisitionActionCellBuilder, p0);
                int i5 = 82 / 0;
                return unitColorUtilsCompanion;
            }
        }, 4, null));
        int i2 = IsEnabledMessage + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return somaCell;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0029 A[PHI: r3
      0x0029: PHI (r3v2 kotlin.jvm.functions.Function1<? super br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO, kotlin.Unit>) = 
      (r3v1 kotlin.jvm.functions.Function1<? super br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO, kotlin.Unit>)
      (r3v7 kotlin.jvm.functions.Function1<? super br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO, kotlin.Unit>)
     binds: [B:8:0x0027, B:5:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit IsEnabledMessage(br.com.xpinc.acquisition.components.actioncell.AcquisitionActionCellBuilder r3, br.com.xpinc.acquisition.components.actioncell.model.AcquisitionActionCellVO r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.components.actioncell.AcquisitionActionCellBuilder.IsEnabledMessageCompanion
            int r1 = r1 + 11
            int r2 = r1 % 128
            br.com.xpinc.acquisition.components.actioncell.AcquisitionActionCellBuilder.IsEnabledMessage = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L1f
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.functions.Function1<? super br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO, kotlin.Unit> r3 = r3.IsEnabledMessage
            r1 = 71
            int r1 = r1 / 0
            if (r3 == 0) goto L39
            goto L29
        L1f:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.functions.Function1<? super br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO, kotlin.Unit> r3 = r3.IsEnabledMessage
            if (r3 == 0) goto L39
        L29:
            br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO r4 = r4.getAction()
            r3.invoke(r4)
            int r3 = br.com.xpinc.acquisition.components.actioncell.AcquisitionActionCellBuilder.IsEnabledMessage
            int r3 = r3 + 47
            int r4 = r3 % 128
            br.com.xpinc.acquisition.components.actioncell.AcquisitionActionCellBuilder.IsEnabledMessageCompanion = r4
            int r3 = r3 % r0
        L39:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.components.actioncell.AcquisitionActionCellBuilder.IsEnabledMessage(br.com.xpinc.acquisition.components.actioncell.AcquisitionActionCellBuilder, br.com.xpinc.acquisition.components.actioncell.model.AcquisitionActionCellVO):kotlin.Unit");
    }

    public final AcquisitionActionCellBuilder ColorUtils(Function1<? super AcquisitionActionVO, Unit> p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessage = p0;
        if (i3 != 0) {
            throw null;
        }
        int i4 = IsEnabledMessage + 73;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return this;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(AcquisitionActionCellBuilder acquisitionActionCellBuilder, AcquisitionActionCellVO acquisitionActionCellVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(acquisitionActionCellBuilder, acquisitionActionCellVO);
        }
        IsEnabledMessage(acquisitionActionCellBuilder, acquisitionActionCellVO);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
