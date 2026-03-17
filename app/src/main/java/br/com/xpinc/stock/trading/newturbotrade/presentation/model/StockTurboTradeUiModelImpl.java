package br.com.xpinc.stock.trading.newturbotrade.presentation.model;

import android.content.res.Resources;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.trading.R;
import br.com.xpinc.stock.trading.suitabilityterm.presentation.SuitabilityUIModel;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Arrays;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0003HÂ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0005HÂ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J$\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010#R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010$"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/presentation/model/StockTurboTradeUiModelImpl;", "Lbr/com/xpinc/stock/trading/newturbotrade/presentation/model/StockTurboTradeUiModel;", "Lbr/com/xpinc/stock/trading/suitabilityterm/presentation/SuitabilityUIModel;", "Landroid/content/res/Resources;", "resources", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "remoteConfigRepository", "<init>", "(Landroid/content/res/Resources;Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;)V", "", "name", "Lbr/com/xpinc/stock/trading/newturbotrade/presentation/model/StockTurboTradeDialogModel;", "getDialogReset", "(Ljava/lang/String;)Lbr/com/xpinc/stock/trading/newturbotrade/presentation/model/StockTurboTradeDialogModel;", "getDialogReverse", FirebaseAnalytics.Param.QUANTITY, "getDialogBuy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/trading/newturbotrade/presentation/model/StockTurboTradeDialogModel;", "getDialogSell", "component1", "()Landroid/content/res/Resources;", "component2", "()Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "copy", "(Landroid/content/res/Resources;Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;)Lbr/com/xpinc/stock/trading/newturbotrade/presentation/model/StockTurboTradeUiModelImpl;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Landroid/content/res/Resources;", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTurboTradeUiModelImpl extends SuitabilityUIModel implements StockTurboTradeUiModel {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final RemoteConfigRepository remoteConfigRepository;
    private final Resources resources;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public StockTurboTradeUiModelImpl(Resources resources, RemoteConfigRepository remoteConfigRepository) {
        super(resources);
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        this.resources = resources;
        this.remoteConfigRepository = remoteConfigRepository;
    }

    @Override // br.com.xpinc.stock.trading.newturbotrade.presentation.model.StockTurboTradeUiModel
    public final StockTurboTradeDialogModel getDialogReset(String name) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(name, "");
        String string = this.resources.getString(R.string.AudioAttributesImplApi26Parcelizer);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = this.resources.getString(R.string.AudioAttributesCompatParcelizer);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        String str = String.format(string2, Arrays.copyOf(new Object[]{name}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "");
        String string3 = this.resources.getString(R.string.IEngagementSignalsCallbackDefault);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        String string4 = this.resources.getString(R.string.AudioAttributesImplApi26Parcelizer);
        Intrinsics.checkNotNullExpressionValue(string4, "");
        StockTurboTradeDialogModel stockTurboTradeDialogModel = new StockTurboTradeDialogModel(string, str, string3, string4);
        int i2 = IsEnabledMessageCompanion + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return stockTurboTradeDialogModel;
    }

    @Override // br.com.xpinc.stock.trading.newturbotrade.presentation.model.StockTurboTradeUiModel
    public final StockTurboTradeDialogModel getDialogReverse(String name) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(name, "");
        String string = this.resources.getString(R.string.MediaBrowserCompatMediaBrowserImplApi217);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = this.resources.getString(R.string.MediaBrowserCompatMediaBrowserImplBase1);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        String str = String.format(string2, Arrays.copyOf(new Object[]{name}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "");
        String string3 = this.resources.getString(R.string.IEngagementSignalsCallbackDefault);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        String string4 = this.resources.getString(R.string.MediaBrowserCompatMediaBrowserImplApi217);
        Intrinsics.checkNotNullExpressionValue(string4, "");
        StockTurboTradeDialogModel stockTurboTradeDialogModel = new StockTurboTradeDialogModel(string, str, string3, string4);
        int i2 = ColorUtils + 19;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return stockTurboTradeDialogModel;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0093 A[PHI: r1
      0x0093: PHI (r1v8 java.lang.String) = (r1v5 java.lang.String), (r1v10 java.lang.String) binds: [B:8:0x0048, B:5:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x004a A[PHI: r1
      0x004a: PHI (r1v6 java.lang.String) = (r1v5 java.lang.String), (r1v10 java.lang.String) binds: [B:8:0x0048, B:5:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // br.com.xpinc.stock.trading.newturbotrade.presentation.model.StockTurboTradeUiModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.stock.trading.newturbotrade.presentation.model.StockTurboTradeDialogModel getDialogBuy(java.lang.String r10, java.lang.String r11) {
        /*
            Method dump skipped, instruction units count: 233
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.newturbotrade.presentation.model.StockTurboTradeUiModelImpl.getDialogBuy(java.lang.String, java.lang.String):br.com.xpinc.stock.trading.newturbotrade.presentation.model.StockTurboTradeDialogModel");
    }

    @Override // br.com.xpinc.stock.trading.newturbotrade.presentation.model.StockTurboTradeUiModel
    public final StockTurboTradeDialogModel getDialogSell(String quantity, String name) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(quantity, "");
        Intrinsics.checkNotNullParameter(name, "");
        String string = this.resources.getString(R.string.MediaBrowserCompatCallbackHandler);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = this.resources.getString(R.string.MediaBrowserCompatConnectionCallback);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        int i2 = (int) Double.parseDouble(quantity);
        StringBuilder sb = new StringBuilder();
        sb.append(i2);
        sb.append(" ");
        sb.append(name);
        String str = String.format(string2, Arrays.copyOf(new Object[]{sb.toString()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "");
        String string3 = this.resources.getString(R.string.IEngagementSignalsCallbackDefault);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        String string4 = this.resources.getString(R.string.ICustomTabsServiceStub);
        Intrinsics.checkNotNullExpressionValue(string4, "");
        StockTurboTradeDialogModel stockTurboTradeDialogModel = new StockTurboTradeDialogModel(string, str, string3, string4);
        int i3 = ColorUtils + 125;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return stockTurboTradeDialogModel;
        }
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        Resources resources = this.resources;
        RemoteConfigRepository remoteConfigRepository = this.remoteConfigRepository;
        StringBuilder sb = new StringBuilder("StockTurboTradeUiModelImpl(resources=");
        sb.append(resources);
        sb.append(", remoteConfigRepository=");
        sb.append(remoteConfigRepository);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.resources.hashCode() * 31) + this.remoteConfigRepository.hashCode();
        int i4 = ColorUtils + 111;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if ((r6 instanceof br.com.xpinc.stock.trading.newturbotrade.presentation.model.StockTurboTradeUiModelImpl) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        r6 = (br.com.xpinc.stock.trading.newturbotrade.presentation.model.StockTurboTradeUiModelImpl) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.resources, r6.resources) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003a, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.remoteConfigRepository, r6.remoteConfigRepository) != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003c, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003d, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r1 = r1 + 99;
        br.com.xpinc.stock.trading.newturbotrade.presentation.model.StockTurboTradeUiModelImpl.IsEnabledMessageCompanion = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.trading.newturbotrade.presentation.model.StockTurboTradeUiModelImpl.ColorUtils
            int r2 = r1 + 41
            int r3 = r2 % 128
            br.com.xpinc.stock.trading.newturbotrade.presentation.model.StockTurboTradeUiModelImpl.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L16
            r2 = 26
            int r2 = r2 / r4
            if (r5 != r6) goto L20
            goto L18
        L16:
            if (r5 != r6) goto L20
        L18:
            int r1 = r1 + 99
            int r6 = r1 % 128
            br.com.xpinc.stock.trading.newturbotrade.presentation.model.StockTurboTradeUiModelImpl.IsEnabledMessageCompanion = r6
            int r1 = r1 % r0
            return r3
        L20:
            boolean r0 = r6 instanceof br.com.xpinc.stock.trading.newturbotrade.presentation.model.StockTurboTradeUiModelImpl
            if (r0 != 0) goto L25
            return r4
        L25:
            br.com.xpinc.stock.trading.newturbotrade.presentation.model.StockTurboTradeUiModelImpl r6 = (br.com.xpinc.stock.trading.newturbotrade.presentation.model.StockTurboTradeUiModelImpl) r6
            android.content.res.Resources r0 = r5.resources
            android.content.res.Resources r1 = r6.resources
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L32
            return r4
        L32:
            br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository r0 = r5.remoteConfigRepository
            br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository r6 = r6.remoteConfigRepository
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r6 != 0) goto L3d
            return r4
        L3d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.newturbotrade.presentation.model.StockTurboTradeUiModelImpl.equals(java.lang.Object):boolean");
    }

    public final StockTurboTradeUiModelImpl copy(Resources resources, RemoteConfigRepository remoteConfigRepository) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        StockTurboTradeUiModelImpl stockTurboTradeUiModelImpl = new StockTurboTradeUiModelImpl(resources, remoteConfigRepository);
        int i2 = ColorUtils + 59;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 26 / 0;
        }
        return stockTurboTradeUiModelImpl;
    }

    public static /* synthetic */ StockTurboTradeUiModelImpl copy$default(StockTurboTradeUiModelImpl stockTurboTradeUiModelImpl, Resources resources, RemoteConfigRepository remoteConfigRepository, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            resources = stockTurboTradeUiModelImpl.resources;
        }
        if ((i & 2) != 0) {
            int i3 = ColorUtils + 73;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            remoteConfigRepository = stockTurboTradeUiModelImpl.remoteConfigRepository;
        }
        StockTurboTradeUiModelImpl stockTurboTradeUiModelImplCopy = stockTurboTradeUiModelImpl.copy(resources, remoteConfigRepository);
        int i5 = ColorUtils + 31;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return stockTurboTradeUiModelImplCopy;
    }

    private final RemoteConfigRepository component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.remoteConfigRepository;
        }
        throw null;
    }

    private final Resources component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.resources;
        }
        throw null;
    }
}
