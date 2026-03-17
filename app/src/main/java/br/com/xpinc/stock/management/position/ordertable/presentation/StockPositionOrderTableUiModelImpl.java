package br.com.xpinc.stock.management.position.ordertable.presentation;

import android.content.res.Resources;
import br.com.xpinc.stock.management.R;
import br.com.xpinc.stock.widget.xpviewcomponents.ActionSnack;
import com.xpinc.soma.alerts.SomaAlert;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015"}, d2 = {"Lbr/com/xpinc/stock/management/position/ordertable/presentation/StockPositionOrderTableUiModelImpl;", "Lbr/com/xpinc/stock/management/position/ordertable/presentation/StockPositionOrderTableUiModel;", "Landroid/content/res/Resources;", "p0", "<init>", "(Landroid/content/res/Resources;)V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/ActionSnack;", "FlutterError", "()Lbr/com/xpinc/stock/widget/xpviewcomponents/ActionSnack;", "IsEnabledMessageCompanion", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Landroid/content/res/Resources;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockPositionOrderTableUiModelImpl implements StockPositionOrderTableUiModel {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Resources IsEnabledMessage;

    @Inject
    public StockPositionOrderTableUiModelImpl(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "");
        this.IsEnabledMessage = resources;
    }

    @Override // br.com.xpinc.stock.management.position.ordertable.presentation.StockPositionOrderTableUiModel
    public final ActionSnack FlutterError() {
        int i = 2 % 2;
        String string = this.IsEnabledMessage.getString(R.string.INotificationSideChannelDefault);
        Intrinsics.checkNotNullExpressionValue(string, "");
        ActionSnack actionSnack = new ActionSnack(string, R.attr.IsEnabledMessage, R.attr.IsEnabledMessageCompanion, R.drawable.FlutterError, SomaAlert.Mode.Type.IsEnabledMessageCompanion);
        int i2 = IsEnabledMessage + 109;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return actionSnack;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.management.position.ordertable.presentation.StockPositionOrderTableUiModel
    public final ActionSnack IsEnabledMessageCompanion() {
        int i = 2 % 2;
        String string = this.IsEnabledMessage.getString(R.string.ITrustedWebActivityCallback_Parcel);
        Intrinsics.checkNotNullExpressionValue(string, "");
        ActionSnack actionSnack = new ActionSnack(string, R.attr.ColorUtils, R.attr.IsEnabledMessageCompanion, R.drawable.ColorUtilsCompanion, SomaAlert.Mode.Type.ColorUtilsCompanion);
        int i2 = IsEnabledMessage + 13;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return actionSnack;
        }
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        Resources resources = this.IsEnabledMessage;
        StringBuilder sb = new StringBuilder("StockPositionOrderTableUiModelImpl(IsEnabledMessage=");
        sb.append(resources);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 27;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.IsEnabledMessage.hashCode();
        int i4 = ColorUtils + 47;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            int i2 = ColorUtils + 35;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(p0 instanceof StockPositionOrderTableUiModelImpl) || !Intrinsics.areEqual(this.IsEnabledMessage, ((StockPositionOrderTableUiModelImpl) p0).IsEnabledMessage)) {
            return false;
        }
        int i4 = IsEnabledMessage + 93;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 68 / 0;
        }
        return true;
    }
}
