package br.com.xpinc.acquisition.components.spacer.model;

import android.view.View;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentStylesVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B4\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u001b\b\u0002\u0010\n\u001a\u0015\u0012\t\u0012\u00070\u0007¢\u0006\u0002\b\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R-\u0010\n\u001a\u0015\u0012\t\u0012\u00070\u0007¢\u0006\u0002\b\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015"}, d2 = {"Lbr/com/xpinc/acquisition/components/spacer/model/AcquisitionSpacerVO;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentVO;", "", "uniqueId", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;", "styles", "Lkotlin/Function1;", "Landroid/view/View;", "Lkotlin/ParameterName;", "", "onRequestMargin", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;Lkotlin/jvm/functions/Function1;)V", "Ljava/lang/String;", "getUniqueId", "()Ljava/lang/String;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;", "getStyles", "()Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;", "Lkotlin/jvm/functions/Function1;", "getOnRequestMargin", "()Lkotlin/jvm/functions/Function1;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionSpacerVO implements AcquisitionComponentVO {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Function1<View, Unit> onRequestMargin;
    private final AcquisitionComponentStylesVO styles;
    private final String uniqueId;

    /* JADX WARN: Multi-variable type inference failed */
    public AcquisitionSpacerVO(String str, AcquisitionComponentStylesVO acquisitionComponentStylesVO, Function1<? super View, Unit> function1) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(acquisitionComponentStylesVO, "");
        this.uniqueId = str;
        this.styles = acquisitionComponentStylesVO;
        this.onRequestMargin = function1;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionSpacerVO(String str, AcquisitionComponentStylesVO acquisitionComponentStylesVO, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 4) != 0) {
            int i2 = IsEnabledMessage;
            int i3 = i2 + 39;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 12 / 0;
            }
            int i5 = i2 + 7;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 2;
            }
            function1 = null;
        }
        this(str, acquisitionComponentStylesVO, function1);
    }

    @Override // br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO
    public final String getUniqueId() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 41;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.uniqueId;
        int i5 = i2 + 39;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionComponentStylesVO getStyles() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionComponentStylesVO acquisitionComponentStylesVO = this.styles;
        if (i3 == 0) {
            int i4 = 22 / 0;
        }
        return acquisitionComponentStylesVO;
    }

    public final Function1<View, Unit> getOnRequestMargin() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Function1<View, Unit> function1 = this.onRequestMargin;
        if (i3 == 0) {
            int i4 = 6 / 0;
        }
        return function1;
    }
}
