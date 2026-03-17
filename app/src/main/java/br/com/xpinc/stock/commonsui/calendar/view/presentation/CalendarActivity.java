package br.com.xpinc.stock.commonsui.calendar.view.presentation;

import android.content.Context;
import android.os.Bundle;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.commons.shared.viewmodel.SafeObserver;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.stock.commonsui.R;
import br.com.xpinc.stock.commonsui.databinding.ActivityCalendarViewBinding;
import com.google.android.gms.internal.measurement.zzbd;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003R\u001b\u0010\u000f\u001a\u00020\n8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\"\u0010\u0014\u001a\u00020\u00108\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\r\u0010\u0011\u001a\u0004\b\u000f\u0010\u0012\"\u0004\b\u000b\u0010\u0013"}, d2 = {"Lbr/com/xpinc/stock/commonsui/calendar/view/presentation/CalendarActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "FlutterError", "Lbr/com/xpinc/stock/commonsui/calendar/view/presentation/CalendarViewModel;", "ColorUtils", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/stock/commonsui/calendar/view/presentation/CalendarViewModel;", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/commonsui/databinding/ActivityCalendarViewBinding;", "Lbr/com/xpinc/stock/commonsui/databinding/ActivityCalendarViewBinding;", "()Lbr/com/xpinc/stock/commonsui/databinding/ActivityCalendarViewBinding;", "(Lbr/com/xpinc/stock/commonsui/databinding/ActivityCalendarViewBinding;)V", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CalendarActivity extends BaseMvvmActivity {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessage = {Reflection.property1(new PropertyReference1Impl(CalendarActivity.class, "vm", "getVm()Lbr/com/xpinc/stock/commonsui/calendar/view/presentation/CalendarViewModel;", 0))};
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ViewModelDelegate ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public ActivityCalendarViewBinding IsEnabledMessage;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i5;
        int i8 = (~(i7 | i6)) | i3;
        int i9 = i6 | i3 | i7;
        int i10 = i3 + i5 + i4 + (1159740906 * i) + ((-617157175) * i2);
        int i11 = i10 * i10;
        int i12 = ((i3 * 934236018) - 2089811968) + (934236018 * i5) + (i8 * (-953110385)) + ((-953110385) * i9) + (953110385 * i7) + ((-18874368) * i4) + (1488977920 * i) + (2111832064 * i2) + (2070937600 * i11);
        int i13 = (i3 * (-824977050)) + 1921657099 + (i5 * (-824977050)) + (i8 * (-923)) + (i9 * (-923)) + (i7 * 923) + (i4 * (-824977973)) + (i * (-135083378)) + (i2 * 1125239651) + (i11 * 298844160);
        return i12 + ((i13 * i13) * 2098200576) != 1 ? ColorUtilsCompanion(objArr) : FlutterError(objArr);
    }

    public CalendarActivity() {
        final CalendarActivity calendarActivity = this;
        this.ColorUtilsCompanion = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(CalendarViewModel.class), calendarActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.stock.commonsui.calendar.view.presentation.CalendarActivity$special$$inlined$appViewModel$1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            private DaggerViewModelFactory IsEnabledMessageCompanion() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 95;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = calendarActivity.getVmFactory();
                int i4 = IsEnabledMessage + 57;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return vmFactory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 109;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
                int i4 = IsEnabledMessage + 105;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 18 / 0;
                }
                return daggerViewModelFactoryIsEnabledMessageCompanion;
            }
        });
    }

    static {
        int i = WakelockPlusApiCompanion + 125;
        WakelockPlusApi = i % 128;
        if (i % 2 != 0) {
            int i2 = 47 / 0;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        ViewModelDelegate viewModelDelegate;
        CalendarActivity calendarActivity;
        KProperty<?> kProperty;
        CalendarActivity calendarActivity2 = (CalendarActivity) objArr[0];
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            viewModelDelegate = calendarActivity2.ColorUtilsCompanion;
            calendarActivity = calendarActivity2;
            kProperty = IsEnabledMessage[0];
        } else {
            viewModelDelegate = calendarActivity2.ColorUtilsCompanion;
            calendarActivity = calendarActivity2;
            kProperty = IsEnabledMessage[0];
        }
        CalendarViewModel calendarViewModel = (CalendarViewModel) viewModelDelegate.FlutterError(calendarActivity, kProperty);
        int i3 = ColorUtilsCompanion + 123;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return calendarViewModel;
        }
        throw null;
    }

    private ActivityCalendarViewBinding ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 99;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        ActivityCalendarViewBinding activityCalendarViewBinding = this.IsEnabledMessage;
        Object obj = null;
        if (activityCalendarViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i2 + 27;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return activityCalendarViewBinding;
        }
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessage(CalendarActivity calendarActivity, QuickChoicesVO quickChoicesVO) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(calendarActivity, "");
        Intrinsics.checkNotNullParameter(quickChoicesVO, "");
        calendarActivity.ColorUtilsCompanion().IsEnabledMessage.setRangeSelected(quickChoicesVO.getStartDate(), quickChoicesVO.getEndDate());
        ((CalendarViewModel) ColorUtils(zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), -67733202, new Object[]{calendarActivity}, zzbd.IsEnabledMessageCompanion(), 67733203, zzbd.IsEnabledMessageCompanion())).FlutterError(quickChoicesVO);
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 5;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        super.onCreate(p0);
        ColorUtils((ActivityCalendarViewBinding) DataBindingUtil.setContentView(this, R.layout.ColorUtils));
        ColorUtilsCompanion().setLifecycleOwner(this);
        ColorUtilsCompanion().FlutterError((CalendarViewModel) ColorUtils(zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), -67733202, new Object[]{this}, zzbd.IsEnabledMessageCompanion(), 67733203, zzbd.IsEnabledMessageCompanion()));
        ColorUtilsCompanion().IsEnabledMessage.setDateRange(0, 1, 5, 1);
        ColorUtilsCompanion().IsEnabledMessageCompanion.setAdapter(new QuickChoicesAdapter(null, new Function1() { // from class: br.com.xpinc.stock.commonsui.calendar.view.presentation.CalendarActivity$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 41;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = CalendarActivity.ColorUtilsCompanion(this.IsEnabledMessage, (QuickChoicesVO) obj);
                int i5 = ColorUtilsCompanion + 123;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        }, 1, 0 == true ? 1 : 0));
        FlutterError();
        int i2 = FlutterError + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ColorUtils(CalendarActivity calendarActivity, List list) {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(calendarActivity, "");
        RecyclerView.Adapter adapter = calendarActivity.ColorUtilsCompanion().IsEnabledMessageCompanion.getAdapter();
        Intrinsics.checkNotNull(adapter, "");
        ((QuickChoicesAdapter) adapter).IsEnabledMessageCompanion((List<QuickChoicesVO>) list);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 47;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 96 / 0;
        }
        return unit;
    }

    private final void FlutterError() {
        int i = 2 % 2;
        CalendarActivity calendarActivity = this;
        ((CalendarViewModel) ColorUtils(zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), -67733202, new Object[]{this}, zzbd.IsEnabledMessageCompanion(), 67733203, zzbd.IsEnabledMessageCompanion())).ColorUtilsCompanion().observe(calendarActivity, new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.commonsui.calendar.view.presentation.CalendarActivity$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitColorUtilsCompanion;
                int i2 = 2 % 2;
                int i3 = ColorUtils + 57;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    unitColorUtilsCompanion = CalendarActivity.ColorUtilsCompanion(this.IsEnabledMessageCompanion, (List) obj);
                    int i4 = 44 / 0;
                } else {
                    unitColorUtilsCompanion = CalendarActivity.ColorUtilsCompanion(this.IsEnabledMessageCompanion, (List) obj);
                }
                int i5 = ColorUtils + 123;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 93 / 0;
                }
                return unitColorUtilsCompanion;
            }
        }));
        ((CalendarViewModel) ColorUtils(zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), -67733202, new Object[]{this}, zzbd.IsEnabledMessageCompanion(), 67733203, zzbd.IsEnabledMessageCompanion())).IsEnabledMessage().observe(calendarActivity, new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.commonsui.calendar.view.presentation.CalendarActivity$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 119;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) CalendarActivity.ColorUtils(zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), -1543805778, new Object[]{this.ColorUtils}, zzbd.IsEnabledMessageCompanion(), 1543805778, zzbd.IsEnabledMessageCompanion());
                int i5 = IsEnabledMessage + 83;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        }));
        int i2 = ColorUtilsCompanion + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(CalendarActivity calendarActivity) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(calendarActivity, "");
        RecyclerView.Adapter adapter = calendarActivity.ColorUtilsCompanion().IsEnabledMessageCompanion.getAdapter();
        Intrinsics.checkNotNull(adapter, "");
        ((QuickChoicesAdapter) adapter).IsEnabledMessageCompanion();
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 93;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        CalendarActivity calendarActivity = (CalendarActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(calendarActivity);
        int i4 = FlutterError + 87;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unitIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
    }

    private void ColorUtils(ActivityCalendarViewBinding activityCalendarViewBinding) {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(activityCalendarViewBinding, "");
        this.IsEnabledMessage = activityCalendarViewBinding;
        int i4 = ColorUtilsCompanion + 115;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private final CalendarViewModel IsEnabledMessageCompanion() {
        return (CalendarViewModel) ColorUtils(zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), -67733202, new Object[]{this}, zzbd.IsEnabledMessageCompanion(), 67733203, zzbd.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(CalendarActivity calendarActivity, List list) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(calendarActivity, list);
        }
        ColorUtils(calendarActivity, list);
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(CalendarActivity calendarActivity) {
        return (Unit) ColorUtils(zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), -1543805778, new Object[]{calendarActivity}, zzbd.IsEnabledMessageCompanion(), 1543805778, zzbd.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(CalendarActivity calendarActivity, QuickChoicesVO quickChoicesVO) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(calendarActivity, quickChoicesVO);
        }
        IsEnabledMessage(calendarActivity, quickChoicesVO);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
