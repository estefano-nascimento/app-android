package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.pattern;

import android.content.res.Resources;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.R;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.CustomerServiceHandler;
import br.com.xpinc.mobile.commons.flavor.Flavor;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import br.com.xpinc.mobile.soma.sheetaction.ActionCellView;
import br.com.xpinc.mobile.soma.sheetaction.ActionViewData;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000f"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/pattern/AssistanceFactory;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/pattern/IAssistanceFactory;", "Landroid/content/res/Resources;", "p0", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "p1", "<init>", "(Landroid/content/res/Resources;Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;)V", "", "Lbr/com/xpinc/mobile/soma/sheetaction/ActionCellView$ActionViewVO;", "ColorUtils", "()Ljava/util/List;", "FlutterError", "Landroid/content/res/Resources;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AssistanceFactory implements IAssistanceFactory {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final SelectedFlavor ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Resources IsEnabledMessageCompanion;

    @Inject
    public AssistanceFactory(Resources resources, SelectedFlavor selectedFlavor) {
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(selectedFlavor, "");
        this.IsEnabledMessageCompanion = resources;
        this.ColorUtilsCompanion = selectedFlavor;
    }

    @Override // br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.pattern.IAssistanceFactory
    public final List<ActionCellView.ActionViewVO<?>> ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (this.ColorUtilsCompanion.IsEnabledMessage() != Flavor.WakelockPlusApiCompanioncodec2) {
            List<ActionCellView.ActionViewVO<?>> listEmptyList = CollectionsKt.emptyList();
            int i4 = IsEnabledMessage + 89;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return listEmptyList;
        }
        String string = this.IsEnabledMessageCompanion.getString(R.string.Messages_gKt);
        int i6 = R.drawable.ColorUtilsCompanion;
        ActionViewData.Menu menu = new ActionViewData.Menu(CustomerServiceHandler.FAQ.INSTANCE);
        int i7 = R.color.IsEnabledMessage;
        int i8 = R.color.IsEnabledMessage;
        int i9 = R.color.IsEnabledMessage;
        return CollectionsKt.listOf(new ActionCellView.ActionViewVO(string, 0, Integer.valueOf(i7), Integer.valueOf(i9), Integer.valueOf(i8), Integer.valueOf(i6), menu, 2, null));
    }
}
