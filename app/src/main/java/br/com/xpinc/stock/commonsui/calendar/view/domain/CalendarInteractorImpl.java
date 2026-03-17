package br.com.xpinc.stock.commonsui.calendar.view.domain;

import br.com.xpinc.stock.commonsui.calendar.view.data.CalendarRepository;
import br.com.xpinc.stock.commonsui.calendar.view.presentation.QuickChoicesVO;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/stock/commonsui/calendar/view/domain/CalendarInteractorImpl;", "Lbr/com/xpinc/stock/commonsui/calendar/view/domain/CalendarInteractor;", "Ljava/text/SimpleDateFormat;", "p0", "p1", "Lbr/com/xpinc/stock/commonsui/calendar/view/data/CalendarRepository;", "p2", "<init>", "(Ljava/text/SimpleDateFormat;Ljava/text/SimpleDateFormat;Lbr/com/xpinc/stock/commonsui/calendar/view/data/CalendarRepository;)V", "", "Lbr/com/xpinc/stock/commonsui/calendar/view/presentation/QuickChoicesVO;", "FlutterError", "()Ljava/util/List;", "Lkotlin/Pair;", "Ljava/util/Date;", "ColorUtils", "(Ljava/text/SimpleDateFormat;Lkotlin/Pair;)Lbr/com/xpinc/stock/commonsui/calendar/view/presentation/QuickChoicesVO;", "Ljava/text/SimpleDateFormat;", "IsEnabledMessage", "Lbr/com/xpinc/stock/commonsui/calendar/view/data/CalendarRepository;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CalendarInteractorImpl implements CalendarInteractor {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final SimpleDateFormat ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SimpleDateFormat IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final CalendarRepository IsEnabledMessageCompanion;

    @Inject
    public CalendarInteractorImpl(SimpleDateFormat simpleDateFormat, SimpleDateFormat simpleDateFormat2, CalendarRepository calendarRepository) {
        Intrinsics.checkNotNullParameter(simpleDateFormat, "");
        Intrinsics.checkNotNullParameter(simpleDateFormat2, "");
        Intrinsics.checkNotNullParameter(calendarRepository, "");
        this.ColorUtils = simpleDateFormat;
        this.IsEnabledMessage = simpleDateFormat2;
        this.IsEnabledMessageCompanion = calendarRepository;
    }

    @Override // br.com.xpinc.stock.commonsui.calendar.view.domain.CalendarInteractor
    public final List<QuickChoicesVO> FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<QuickChoicesVO> listListOf = CollectionsKt.listOf((Object[]) new QuickChoicesVO[]{ColorUtils(this.IsEnabledMessage, this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(0, 5, true)), ColorUtils(this.IsEnabledMessage, CalendarRepository.DefaultImpls.FlutterError(this.IsEnabledMessageCompanion, 1)), ColorUtils(this.IsEnabledMessage, CalendarRepository.DefaultImpls.FlutterError(this.IsEnabledMessageCompanion, 2)), ColorUtils(this.ColorUtils, CalendarRepository.DefaultImpls.FlutterError(this.IsEnabledMessageCompanion)), ColorUtils(this.ColorUtils, this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(1, 2, 2, 2, true, true)), ColorUtils(this.ColorUtils, this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(2, 2, 3, 2, true, true)), ColorUtils(this.ColorUtils, this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(3, 2, 4, 2, true, true)), ColorUtils(this.ColorUtils, this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(4, 2, 5, 2, true, true)), ColorUtils(this.ColorUtils, this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(5, 2, 6, 2, true, true))});
        int i4 = IsEnabledMessageCompanion + 23;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return listListOf;
    }

    private static QuickChoicesVO ColorUtils(SimpleDateFormat p0, Pair<? extends Date, ? extends Date> p1) {
        int i = 2 % 2;
        String str = p0.format(p1.getFirst());
        Intrinsics.checkNotNullExpressionValue(str, "");
        QuickChoicesVO quickChoicesVO = new QuickChoicesVO(str, p1.getFirst(), p1.getSecond(), false, 8, null);
        int i2 = IsEnabledMessageCompanion + 3;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return quickChoicesVO;
    }
}
