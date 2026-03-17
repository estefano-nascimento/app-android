package br.com.xpinc.finance.digitalaccount.home.domain.pattern;

import br.com.xpinc.finance.digitalaccount.home.presentation.model.ShowClipboardBannerVO;
import br.com.xpinc.finance.digitalaccount.home.presentation.pattern.clipboard.ClipboardData;
import br.com.xpinc.finance.transference.ui.components.vo.InfoSheetVO;
import br.com.xpinc.financecomponenents.patterns.OnBankCardAction;
import com.xpinc.soma.shortcuts.sm.SomaShortcutSMVO;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004H&¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\t\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u0014H&¢\u0006\u0004\b\u0016\u0010\u0017"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/domain/pattern/IDigitalAccountHomeUIModel;", "", "Lbr/com/xpinc/financecomponenents/patterns/OnBankCardAction;", "p0", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/financecomponenents/patterns/OnBankCardAction;)Ljava/lang/String;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/pattern/clipboard/ClipboardData;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/model/ShowClipboardBannerVO;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/digitalaccount/home/presentation/pattern/clipboard/ClipboardData;)Lbr/com/xpinc/finance/digitalaccount/home/presentation/model/ShowClipboardBannerVO;", "", "(Ljava/lang/String;)Z", "FlutterError", "(Ljava/lang/String;)Ljava/lang/String;", "p1", "(ZLjava/lang/String;)Z", "Lcom/xpinc/soma/shortcuts/sm/SomaShortcutSMVO$Normal;", "IsEnabledMessage", "()Lcom/xpinc/soma/shortcuts/sm/SomaShortcutSMVO$Normal;", "", "Lbr/com/xpinc/finance/transference/ui/components/vo/InfoSheetVO;", "ColorUtils", "(D)Lbr/com/xpinc/finance/transference/ui/components/vo/InfoSheetVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IDigitalAccountHomeUIModel {
    InfoSheetVO ColorUtils(double p0);

    String ColorUtilsCompanion(OnBankCardAction p0);

    boolean ColorUtilsCompanion(String p0);

    String FlutterError(String p0);

    SomaShortcutSMVO.Normal IsEnabledMessage();

    ShowClipboardBannerVO IsEnabledMessageCompanion(ClipboardData p0);

    boolean IsEnabledMessageCompanion(boolean p0, String p1);
}
