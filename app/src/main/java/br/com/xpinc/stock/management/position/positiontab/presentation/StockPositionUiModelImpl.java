package br.com.xpinc.stock.management.position.positiontab.presentation;

import android.content.res.Resources;
import br.com.xpinc.stock.management.R;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.rx2.RxSingleKt$$ExternalSyntheticLambda0;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\bJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\bJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\bJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\bJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\bJ\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\bJ\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\bJ\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\bJ\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\bJ\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\bR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionUiModelImpl;", "Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionUiModel;", "Landroid/content/res/Resources;", "p0", "<init>", "(Landroid/content/res/Resources;)V", "", "IsEnabledMessage", "()Ljava/lang/String;", "FlutterError", "WakelockPlusApi", "WakelockPlusApiCompanionExternalSyntheticLambda0", "ToggleMessageCompanion", "WakelockPlusApiCompanioncodec2", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "ColorUtils", "WakelockPlusApiCompanion", "Messages_gKt", "WakelockPlusApiCompanionExternalSyntheticLambda1", "ArtificialStackFrames", "ToggleMessage", "Landroid/content/res/Resources;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockPositionUiModelImpl implements StockPositionUiModel {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Resources ColorUtilsCompanion;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~((~i4) | i7);
        int i9 = (~i6) | (~(i7 | i4));
        int i10 = i4 | i6 | i7;
        int i11 = i6 + i + i2 + (1635157569 * i5) + ((-1141649966) * i3);
        int i12 = i11 * i11;
        int i13 = (((-1186836012) * i6) - 711983104) + (488484398 * i) + (i8 * 1309823443) + (1309823443 * i9) + ((-1309823443) * i10) + (1798307840 * i2) + (1462763520 * i5) + (1566572544 * i3) + (1631846400 * i12);
        int i14 = (i6 * 1521345644) + 2088555610 + (i * 1521346098) + (i8 * (-227)) + (i9 * (-227)) + (i10 * 227) + (i2 * 1521345871) + (i5 * (-1382509809)) + (i3 * 37969358) + (i12 * (-671350784));
        return i13 + ((i14 * i14) * (-1069809664)) != 1 ? IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr);
    }

    @Inject
    public StockPositionUiModelImpl(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "");
        this.ColorUtilsCompanion = resources;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionUiModel
    public final String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullExpressionValue(this.ColorUtilsCompanion.getString(R.string.Messages_gKt), "");
            throw null;
        }
        String string = this.ColorUtilsCompanion.getString(R.string.Messages_gKt);
        Intrinsics.checkNotNullExpressionValue(string, "");
        int i3 = IsEnabledMessageCompanion + 27;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return string;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        StockPositionUiModelImpl stockPositionUiModelImpl = (StockPositionUiModelImpl) objArr[0];
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String string = stockPositionUiModelImpl.ColorUtilsCompanion.getString(R.string.Messages_gKt);
        Intrinsics.checkNotNullExpressionValue(string, "");
        int i4 = FlutterError + 23;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return string;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionUiModel
    public final String WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullExpressionValue(this.ColorUtilsCompanion.getString(R.string.WakelockPlusApiCompanion), "");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String string = this.ColorUtilsCompanion.getString(R.string.WakelockPlusApiCompanion);
        Intrinsics.checkNotNullExpressionValue(string, "");
        int i3 = FlutterError + 125;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        StockPositionUiModelImpl stockPositionUiModelImpl = (StockPositionUiModelImpl) objArr[0];
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String string = stockPositionUiModelImpl.ColorUtilsCompanion.getString(R.string.IEngagementSignalsCallback_Parcel);
        Intrinsics.checkNotNullExpressionValue(string, "");
        int i4 = IsEnabledMessageCompanion + 39;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionUiModel
    public final String ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String string = this.ColorUtilsCompanion.getString(R.string.WakelockPlusApiCompanionExternalSyntheticLambda1);
        Intrinsics.checkNotNullExpressionValue(string, "");
        int i4 = IsEnabledMessageCompanion + 31;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionUiModel
    public final String WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            String string = this.ColorUtilsCompanion.getString(R.string.IPostMessageService);
            Intrinsics.checkNotNullExpressionValue(string, "");
            return string;
        }
        Intrinsics.checkNotNullExpressionValue(this.ColorUtilsCompanion.getString(R.string.IPostMessageService), "");
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionUiModel
    public final String IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            String string = this.ColorUtilsCompanion.getString(R.string.ToggleMessage);
            Intrinsics.checkNotNullExpressionValue(string, "");
            return string;
        }
        String string2 = this.ColorUtilsCompanion.getString(R.string.ToggleMessage);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        int i3 = 96 / 0;
        return string2;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionUiModel
    public final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullExpressionValue(this.ColorUtilsCompanion.getString(R.string._BOUNDARY), "");
            throw null;
        }
        String string = this.ColorUtilsCompanion.getString(R.string._BOUNDARY);
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionUiModel
    public final String ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String string = this.ColorUtilsCompanion.getString(R.string.ICustomTabsService);
        Intrinsics.checkNotNullExpressionValue(string, "");
        int i4 = FlutterError + 77;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionUiModel
    public final String WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullExpressionValue(this.ColorUtilsCompanion.getString(R.string.ICustomTabsCallback_Parcel), "");
            throw null;
        }
        String string = this.ColorUtilsCompanion.getString(R.string.ICustomTabsCallback_Parcel);
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionUiModel
    public final String Messages_gKt() {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String string = this.ColorUtilsCompanion.getString(R.string.ICustomTabsCallbackStub);
        Intrinsics.checkNotNullExpressionValue(string, "");
        int i4 = IsEnabledMessageCompanion + 49;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return string;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionUiModel
    public final String WakelockPlusApiCompanionExternalSyntheticLambda1() {
        String string;
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            string = this.ColorUtilsCompanion.getString(R.string.ICustomTabsServiceDefault);
            Intrinsics.checkNotNullExpressionValue(string, "");
            int i3 = 72 / 0;
        } else {
            string = this.ColorUtilsCompanion.getString(R.string.ICustomTabsServiceDefault);
            Intrinsics.checkNotNullExpressionValue(string, "");
        }
        int i4 = FlutterError + 29;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return string;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionUiModel
    public final String ArtificialStackFrames() {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String string = this.ColorUtilsCompanion.getString(R.string.ICustomTabsServiceStub);
        Intrinsics.checkNotNullExpressionValue(string, "");
        int i4 = IsEnabledMessageCompanion + 29;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 50 / 0;
        }
        return string;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionUiModel
    public final String ToggleMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String string = this.ColorUtilsCompanion.getString(R.string.ICustomTabsCallbackStubProxy);
        Intrinsics.checkNotNullExpressionValue(string, "");
        int i4 = IsEnabledMessageCompanion + 23;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionUiModel
    public final String WakelockPlusApiCompanionExternalSyntheticLambda0() {
        return (String) IsEnabledMessage(-851686246, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{this}, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), 851686246);
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionUiModel
    public final String FlutterError() {
        return (String) IsEnabledMessage(-1284151528, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{this}, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), 1284151529);
    }
}
