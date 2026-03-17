package br.com.xpinc.stock.commonsui.calendar.view.presentation;

import android.content.res.Resources;
import androidx.view.MutableLiveData;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.stock.commonsui.R;
import br.com.xpinc.stock.commonsui.calendar.component.data.model.DayVO;
import br.com.xpinc.stock.commonsui.calendar.view.domain.CalendarInteractor;
import com.dynatrace.android.agent.Global;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000f\u001a\u00020\n2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0007¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u000f\u0010\u001fR \u0010 \u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b \u0010\u001fR&\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\r0\u001b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b\u001a\u0010\u001fR \u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\n0\u001b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u001e\u001a\u0004\b\u0017\u0010\u001fR \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020!0\u001b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001e\u001a\u0004\b\u0012\u0010\u001f"}, d2 = {"Lbr/com/xpinc/stock/commonsui/calendar/view/presentation/CalendarViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Ljava/text/SimpleDateFormat;", "p0", "Lbr/com/xpinc/stock/commonsui/calendar/view/domain/CalendarInteractor;", "p1", "Landroid/content/res/Resources;", "p2", "<init>", "(Ljava/text/SimpleDateFormat;Lbr/com/xpinc/stock/commonsui/calendar/view/domain/CalendarInteractor;Landroid/content/res/Resources;)V", "", "onCreate", "()V", "", "Lbr/com/xpinc/stock/commonsui/calendar/component/data/model/DayVO;", "IsEnabledMessageCompanion", "(Ljava/util/List;)V", "Lbr/com/xpinc/stock/commonsui/calendar/view/presentation/QuickChoicesVO;", "FlutterError", "(Lbr/com/xpinc/stock/commonsui/calendar/view/presentation/QuickChoicesVO;)V", "Ljava/text/SimpleDateFormat;", "Messages_gKt", "Lbr/com/xpinc/stock/commonsui/calendar/view/domain/CalendarInteractor;", "IsEnabledMessage", "ToggleMessage", "Landroid/content/res/Resources;", "ColorUtilsCompanion", "Landroidx/lifecycle/MutableLiveData;", "", "WakelockPlusApiCompanion", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "ColorUtils", ""}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CalendarViewModel extends BaseViewModel {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final MutableLiveData<List<QuickChoicesVO>> ToggleMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> Messages_gKt;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final MutableLiveData<Unit> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final MutableLiveData<String> ColorUtils;
    private final SimpleDateFormat IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final CalendarInteractor IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Resources ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final MutableLiveData<String> FlutterError;

    @Inject
    public CalendarViewModel(SimpleDateFormat simpleDateFormat, CalendarInteractor calendarInteractor, Resources resources) {
        Intrinsics.checkNotNullParameter(simpleDateFormat, "");
        Intrinsics.checkNotNullParameter(calendarInteractor, "");
        Intrinsics.checkNotNullParameter(resources, "");
        this.IsEnabledMessageCompanion = simpleDateFormat;
        this.IsEnabledMessage = calendarInteractor;
        this.ColorUtilsCompanion = resources;
        MutableLiveData<String> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(Global.HYPHEN);
        this.FlutterError = mutableLiveData;
        MutableLiveData<String> mutableLiveData2 = new MutableLiveData<>();
        mutableLiveData2.setValue(Global.HYPHEN);
        this.ColorUtils = mutableLiveData2;
        this.ToggleMessage = new MutableLiveData<>();
        this.WakelockPlusApiCompanion = new MutableLiveData<>();
        MutableLiveData<Boolean> mutableLiveData3 = new MutableLiveData<>();
        mutableLiveData3.setValue(Boolean.FALSE);
        this.Messages_gKt = mutableLiveData3;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 45;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate();
        this.ToggleMessage.setValue(this.IsEnabledMessage.FlutterError());
        int i4 = WakelockPlusApi + 105;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void IsEnabledMessageCompanion(List<DayVO> p0) {
        Long lValueOf;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 117;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        boolean z = false;
        DayVO dayVO = (DayVO) CollectionsKt.getOrNull(p0, 0);
        if (dayVO != null) {
            int i4 = ToggleMessageCompanion + 69;
            WakelockPlusApi = i4 % 128;
            if (i4 % 2 != 0) {
                Long.valueOf(dayVO.getTime());
                throw null;
            }
            lValueOf = Long.valueOf(dayVO.getTime());
        } else {
            lValueOf = null;
        }
        DayVO dayVO2 = (DayVO) CollectionsKt.getOrNull(p0, 1);
        Long lValueOf2 = dayVO2 != null ? Long.valueOf(dayVO2.getTime()) : null;
        this.FlutterError.setValue(lValueOf != null ? this.IsEnabledMessageCompanion.format(new Date(lValueOf.longValue())) : this.ColorUtilsCompanion.getString(R.string.ColorUtils));
        this.ColorUtils.setValue(lValueOf2 != null ? this.IsEnabledMessageCompanion.format(new Date(lValueOf2.longValue())) : this.ColorUtilsCompanion.getString(R.string.ColorUtils));
        this.WakelockPlusApiCompanion.setValue(Unit.INSTANCE);
        MutableLiveData<Boolean> mutableLiveData = this.Messages_gKt;
        if (p0.size() == 2) {
            int i5 = WakelockPlusApi + 87;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            z = true;
        }
        mutableLiveData.setValue(Boolean.valueOf(z));
    }

    public final void FlutterError(QuickChoicesVO p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 65;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.FlutterError.setValue(this.IsEnabledMessageCompanion.format(p0.getStartDate()));
        this.ColorUtils.setValue(this.IsEnabledMessageCompanion.format(p0.getEndDate()));
        this.Messages_gKt.setValue(Boolean.TRUE);
        int i4 = ToggleMessageCompanion + 95;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public final MutableLiveData<String> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 95;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.FlutterError;
        }
        throw null;
    }

    public final MutableLiveData<List<QuickChoicesVO>> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 53;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        MutableLiveData<List<QuickChoicesVO>> mutableLiveData = this.ToggleMessage;
        int i5 = i3 + 39;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 64 / 0;
        }
        return mutableLiveData;
    }

    public final MutableLiveData<String> ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 57;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        MutableLiveData<String> mutableLiveData = this.ColorUtils;
        int i4 = i3 + 23;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return mutableLiveData;
        }
        throw null;
    }

    public final MutableLiveData<Unit> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 111;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        MutableLiveData<Unit> mutableLiveData = this.WakelockPlusApiCompanion;
        int i5 = i3 + 17;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<Boolean> FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 13;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        MutableLiveData<Boolean> mutableLiveData = this.Messages_gKt;
        int i5 = i3 + 99;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
