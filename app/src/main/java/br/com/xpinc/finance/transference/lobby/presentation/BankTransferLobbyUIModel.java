package br.com.xpinc.finance.transference.lobby.presentation;

import android.content.res.Resources;
import br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy;
import br.com.xpinc.finance.transference.lobby.R;
import br.com.xpinc.finance.transference.lobby.domain.model.BetweenMyAccountsText;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015R\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0016"}, d2 = {"Lbr/com/xpinc/finance/transference/lobby/presentation/BankTransferLobbyUIModel;", "Lbr/com/xpinc/finance/transference/lobby/presentation/IBankTransferLobbyUIModel;", "", "p0", "Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;", "p1", "Landroid/content/res/Resources;", "p2", "<init>", "(ILbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;Landroid/content/res/Resources;)V", "", "FlutterError", "()Ljava/lang/String;", "ColorUtilsCompanion", "Lbr/com/xpinc/finance/transference/lobby/domain/model/BetweenMyAccountsText;", "IsEnabledMessage", "()Lbr/com/xpinc/finance/transference/lobby/domain/model/BetweenMyAccountsText;", "ColorUtils", "()I", "IsEnabledMessageCompanion", "I", "Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;", "Landroid/content/res/Resources;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BankTransferLobbyUIModel implements IBankTransferLobbyUIModel {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Resources ColorUtils;
    private final IRunningAppStrategy IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    @Inject
    public BankTransferLobbyUIModel(int i, IRunningAppStrategy iRunningAppStrategy, Resources resources) {
        Intrinsics.checkNotNullParameter(iRunningAppStrategy, "");
        Intrinsics.checkNotNullParameter(resources, "");
        this.ColorUtilsCompanion = i;
        this.IsEnabledMessage = iRunningAppStrategy;
        this.ColorUtils = resources;
    }

    @Override // br.com.xpinc.finance.transference.lobby.presentation.IBankTransferLobbyUIModel
    public final String FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String string = this.ColorUtils.getString(R.string.ColorUtils);
        Intrinsics.checkNotNullExpressionValue(string, "");
        int i4 = FlutterError + 55;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return string;
        }
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.lobby.presentation.IBankTransferLobbyUIModel
    public final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            String string = this.ColorUtils.getString(R.string.IsEnabledMessage);
            Intrinsics.checkNotNullExpressionValue(string, "");
            return string;
        }
        Intrinsics.checkNotNullExpressionValue(this.ColorUtils.getString(R.string.IsEnabledMessage), "");
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.lobby.presentation.IBankTransferLobbyUIModel
    public final BetweenMyAccountsText IsEnabledMessage() {
        int i = 2 % 2;
        String string = this.ColorUtils.getString(R.string.ColorUtilsCompanion, this.IsEnabledMessage.IsEnabledMessageCompanion());
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = this.ColorUtils.getString(R.string.WakelockPlusApiCompanion);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        BetweenMyAccountsText betweenMyAccountsText = new BetweenMyAccountsText(string, string2);
        int i2 = FlutterError + 119;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return betweenMyAccountsText;
    }

    @Override // br.com.xpinc.finance.transference.lobby.presentation.IBankTransferLobbyUIModel
    public final int ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 65;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        if (i3 % 2 != 0 ? this.ColorUtilsCompanion != 1 : this.ColorUtilsCompanion != 1) {
            int i5 = i4 + 91;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return 8;
        }
        int i7 = i2 + 71;
        ColorUtilsCompanion = i7 % 128;
        int i8 = i7 % 2;
        return 0;
    }
}
