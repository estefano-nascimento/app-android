package br.com.xp.push.approvals.presentation.fragments;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import br.com.xp.push.R;
import br.com.xp.push.approvals.data.ApprovalsAnalytics;
import br.com.xp.push.approvals.domain.ApprovalsContract;
import br.com.xp.push.approvals.presentation.adapter.ApprovalsItemAdapter;
import br.com.xp.push.databinding.FragmentApprovalsItemsBinding;
import br.com.xp.push.pendingItem.presentation.view.PendingItemsViewActivity;
import br.com.xp.push.shoppingCart.presentation.ShoppingCartActivity;
import br.com.xp.push.summary.domain.model.PendingItem;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.viewbinding.FragmentInflaterViewBindingDelegate;
import br.com.xpinc.viewbinding.FragmentViewBindingDelegateKt;
import com.google.android.gms.internal.location.zzct;
import dagger.android.support.DaggerFragment;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 12\u00020\u0001:\u00011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J9\u0010\u0015\u001a\u00020\u00062\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u00132\u0006\u0010\u000b\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u001f\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0019R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0015\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001eR\"\u0010 \u001a\u00020\u001f8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010'\u001a\u00020&8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001b\u0010/\u001a\u00020-8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010.\u001a\u0004\b/\u00100"}, d2 = {"Lbr/com/xp/push/approvals/presentation/fragments/ApprovalsItemsFragment;", "Ldagger/android/support/DaggerFragment;", "<init>", "()V", "Landroid/content/Context;", "p0", "", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Ljava/util/ArrayList;", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "Lkotlin/collections/ColorUtilsCompanion;", "", "IsEnabledMessage", "(Ljava/util/ArrayList;Ljava/lang/String;)V", "ColorUtilsCompanion", "ColorUtils", "(Ljava/lang/String;)V", "Lbr/com/xp/push/approvals/domain/ApprovalsContract$OnTrackingListener;", "IsEnabledMessageCompanion", "Lbr/com/xp/push/approvals/domain/ApprovalsContract$OnTrackingListener;", "Lbr/com/xp/push/approvals/presentation/adapter/ApprovalsItemAdapter;", "Lbr/com/xp/push/approvals/presentation/adapter/ApprovalsItemAdapter;", "Lbr/com/xp/push/approvals/data/ApprovalsAnalytics;", "analytics", "Lbr/com/xp/push/approvals/data/ApprovalsAnalytics;", "getAnalytics", "()Lbr/com/xp/push/approvals/data/ApprovalsAnalytics;", "setAnalytics", "(Lbr/com/xp/push/approvals/data/ApprovalsAnalytics;)V", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "reporter", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "getReporter", "()Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "setReporter", "(Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "Lbr/com/xp/push/databinding/FragmentApprovalsItemsBinding;", "Lbr/com/xpinc/viewbinding/FragmentInflaterViewBindingDelegate;", "FlutterError", "()Lbr/com/xp/push/databinding/FragmentApprovalsItemsBinding;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ApprovalsItemsFragment extends DaggerFragment {
    static final /* synthetic */ KProperty<Object>[] ColorUtils = {Reflection.property1(new PropertyReference1Impl(ApprovalsItemsFragment.class, "binding", "getBinding()Lbr/com/xp/push/databinding/FragmentApprovalsItemsBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ApprovalsItemAdapter IsEnabledMessage = new ApprovalsItemAdapter();

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final FragmentInflaterViewBindingDelegate FlutterError = FragmentViewBindingDelegateKt.ColorUtilsCompanion(ApprovalsItemsFragment$binding$2.FlutterError);

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private ApprovalsContract.OnTrackingListener ColorUtilsCompanion;

    @Inject
    public ApprovalsAnalytics analytics;

    @Inject
    public IReporter reporter;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i6;
        int i8 = ~i4;
        int i9 = (~(i8 | i3)) | i7;
        int i10 = ~i3;
        int i11 = ~(i8 | i10 | i6);
        int i12 = (~(i3 | i7)) | i8 | (~(i10 | i6));
        int i13 = i6 + i4 + i5 + (325770565 * i) + ((-1284996642) * i2);
        int i14 = i13 * i13;
        int i15 = ((789042555 * i6) - 1205338112) + ((-1364710777) * i4) + (i9 * 1076876666) + (1076876666 * i11) + ((-1076876666) * i12) + ((-287834112) * i5) + ((-667418624) * i) + ((-145752064) * i2) + (1116340224 * i14);
        int i16 = (i6 * (-1991011123)) + 595473426 + (i4 * (-1991009311)) + (i9 * (-906)) + (i11 * (-906)) + (i12 * 906) + (i5 * (-1991010217)) + (i * (-1223611789)) + (i2 * (-291900814)) + (i14 * (-1931083776));
        if (i15 + (i16 * i16 * (-1558839296)) == 1) {
            return FlutterError(objArr);
        }
        ApprovalsItemsFragment approvalsItemsFragment = (ApprovalsItemsFragment) objArr[0];
        ArrayList arrayList = (ArrayList) objArr[1];
        String str = (String) objArr[2];
        int i17 = 2 % 2;
        if (arrayList.isEmpty()) {
            int i18 = FlutterError;
            int i19 = i18 + 95;
            WakelockPlusApi = i19 % 128;
            int i20 = i19 % 2;
            if (str == null) {
                int i21 = i18 + 63;
                WakelockPlusApi = i21 % 128;
                int i22 = i21 % 2;
                str = "";
            }
            approvalsItemsFragment.IsEnabledMessage(str);
        } else {
            approvalsItemsFragment.ColorUtils();
            approvalsItemsFragment.FlutterError().ColorUtilsCompanion.setLayoutManager(new LinearLayoutManager(approvalsItemsFragment.getActivity()));
            approvalsItemsFragment.FlutterError().ColorUtilsCompanion.setAdapter(approvalsItemsFragment.IsEnabledMessage);
            approvalsItemsFragment.IsEnabledMessage.ColorUtils(arrayList);
        }
        return null;
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xp/push/approvals/presentation/fragments/ApprovalsItemsFragment$Companion;", "", "<init>", "()V", "", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "p0", "", "p1", "Lbr/com/xp/push/approvals/presentation/fragments/ApprovalsItemsFragment;", "ColorUtils", "(Ljava/util/List;Ljava/lang/String;)Lbr/com/xp/push/approvals/presentation/fragments/ApprovalsItemsFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        private Companion() {
        }

        public static ApprovalsItemsFragment ColorUtils(List<PendingItem> p0, String p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p1, "");
            ApprovalsItemsFragment approvalsItemsFragment = new ApprovalsItemsFragment();
            if (p0 != null) {
                Bundle bundle = new Bundle();
                bundle.putParcelableArrayList("arrayListItems", new ArrayList<>(p0));
                bundle.putString("fragmentName", p1);
                approvalsItemsFragment.setArguments(bundle);
                int i2 = ColorUtilsCompanion + 99;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
            }
            int i4 = ColorUtilsCompanion + 107;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return approvalsItemsFragment;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final ApprovalsAnalytics getAnalytics() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 29;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        ApprovalsAnalytics approvalsAnalytics = this.analytics;
        if (approvalsAnalytics == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i3 + 51;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return approvalsAnalytics;
    }

    public final IReporter getReporter() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 115;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        IReporter iReporter = this.reporter;
        if (iReporter != null) {
            int i5 = i2 + 3;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 7 / 0;
            }
            return iReporter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i7 = FlutterError + 123;
        WakelockPlusApi = i7 % 128;
        if (i7 % 2 == 0) {
            int i8 = 4 / 0;
        }
        return null;
    }

    static {
        int i = ToggleMessageCompanion + 17;
        Messages_gKt = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    private final FragmentApprovalsItemsBinding FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        FragmentApprovalsItemsBinding fragmentApprovalsItemsBinding = (FragmentApprovalsItemsBinding) this.FlutterError.IsEnabledMessageCompanion(this, ColorUtils[0]);
        int i4 = FlutterError + 63;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 40 / 0;
        }
        return fragmentApprovalsItemsBinding;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // dagger.android.support.DaggerFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onAttach(p0);
        this.ColorUtilsCompanion = (ApprovalsContract.OnTrackingListener) p0;
        int i4 = FlutterError + 17;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 75;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 53 / 0;
        }
    }

    private static final Unit ColorUtils(ApprovalsItemsFragment approvalsItemsFragment, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 71;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(approvalsItemsFragment, "");
        IReporter reporter = approvalsItemsFragment.getReporter();
        Intrinsics.checkNotNull(th);
        reporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 107;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 34 / 0;
        }
        return unit;
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 9;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = FlutterError + 91;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(ApprovalsItemsFragment approvalsItemsFragment, PendingItem pendingItem) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(approvalsItemsFragment, "");
        ApprovalsContract.OnTrackingListener onTrackingListener = approvalsItemsFragment.ColorUtilsCompanion;
        if (onTrackingListener != null) {
            int i2 = WakelockPlusApi + 113;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNull(pendingItem);
            onTrackingListener.FlutterError(pendingItem);
        }
        approvalsItemsFragment.getAnalytics().FlutterError();
        int category = pendingItem.getCategory();
        if (category != 6) {
            int i4 = FlutterError;
            int i5 = i4 + 75;
            WakelockPlusApi = i5 % 128;
            int i6 = i5 % 2;
            if (category != 7) {
                int i7 = i4 + 45;
                WakelockPlusApi = i7 % 128;
                int i8 = i7 % 2;
                PendingItemsViewActivity.Companion companion = PendingItemsViewActivity.INSTANCE;
                FragmentActivity activity = approvalsItemsFragment.getActivity();
                Intrinsics.checkNotNull(activity, "");
                approvalsItemsFragment.startActivity(PendingItemsViewActivity.Companion.ColorUtilsCompanion((AppCompatActivity) activity, CollectionsKt.arrayListOf(pendingItem)));
            } else {
                Intent intentColorUtils = DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion(pendingItem.getContent().getUrl()));
                Context contextRequireContext = approvalsItemsFragment.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
                DeeplinkExtensionsKt.IsEnabledMessage(intentColorUtils, contextRequireContext);
                int i9 = WakelockPlusApi + 99;
                FlutterError = i9 % 128;
                int i10 = i9 % 2;
            }
        } else {
            FragmentActivity activity2 = approvalsItemsFragment.getActivity();
            if (activity2 != null) {
                ShoppingCartActivity.Companion companion2 = ShoppingCartActivity.INSTANCE;
                Intrinsics.checkNotNull(pendingItem);
                approvalsItemsFragment.startActivity(ShoppingCartActivity.Companion.ColorUtilsCompanion(activity2, pendingItem));
            }
        }
        Unit unit = Unit.INSTANCE;
        int i11 = FlutterError + 105;
        WakelockPlusApi = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 92 / 0;
        }
        return unit;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        ArrayList parcelableArrayList;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ConstraintLayout constraintLayoutColorUtils = FlutterError().ColorUtils();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutColorUtils, "");
        Bundle arguments = getArguments();
        if (arguments != null) {
            int i2 = WakelockPlusApi + 57;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                arguments.getParcelableArrayList("arrayListItems");
                throw null;
            }
            parcelableArrayList = arguments.getParcelableArrayList("arrayListItems");
        } else {
            int i3 = FlutterError + 121;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
            parcelableArrayList = null;
        }
        Bundle arguments2 = getArguments();
        String string = arguments2 != null ? arguments2.getString("fragmentName") : null;
        if (parcelableArrayList != null) {
            int i5 = WakelockPlusApi + 43;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            ColorUtils(zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), -267726373, zzct.ColorUtils(), 267726373, new Object[]{this, parcelableArrayList, string});
        } else {
            ColorUtils(zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), -846863472, zzct.ColorUtils(), 846863473, new Object[]{this});
        }
        PublishSubject<PendingItem> publishSubjectColorUtils = this.IsEnabledMessage.ColorUtils();
        final Function1 function1 = new Function1() { // from class: br.com.xp.push.approvals.presentation.fragments.ApprovalsItemsFragment$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i7 = 2 % 2;
                int i8 = IsEnabledMessageCompanion + 95;
                ColorUtilsCompanion = i8 % 128;
                int i9 = i8 % 2;
                Unit unitM351$r8$lambda$QXkibn1fmGGFeGTHhx6JvvvHU = ApprovalsItemsFragment.m351$r8$lambda$QXkibn1fmGGFeGTHhx6JvvvHU(this.FlutterError, (PendingItem) obj);
                int i10 = ColorUtilsCompanion + 9;
                IsEnabledMessageCompanion = i10 % 128;
                int i11 = i10 % 2;
                return unitM351$r8$lambda$QXkibn1fmGGFeGTHhx6JvvvHU;
            }
        };
        Consumer<? super PendingItem> consumer = new Consumer() { // from class: br.com.xp.push.approvals.presentation.fragments.ApprovalsItemsFragment$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i7 = 2 % 2;
                int i8 = FlutterError + 113;
                ColorUtils = i8 % 128;
                if (i8 % 2 != 0) {
                    ApprovalsItemsFragment.m352$r8$lambda$rcO_GcONTC2rvnxF5LhvFm_9w(function1, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                ApprovalsItemsFragment.m352$r8$lambda$rcO_GcONTC2rvnxF5LhvFm_9w(function1, obj);
                int i9 = FlutterError + 17;
                ColorUtils = i9 % 128;
                int i10 = i9 % 2;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xp.push.approvals.presentation.fragments.ApprovalsItemsFragment$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i7 = 2 % 2;
                int i8 = IsEnabledMessage + 81;
                ColorUtilsCompanion = i8 % 128;
                int i9 = i8 % 2;
                Unit unit$r8$lambda$KOK2CsP3RQMSuM2gIg9YnriiLYk = ApprovalsItemsFragment.$r8$lambda$KOK2CsP3RQMSuM2gIg9YnriiLYk(this.ColorUtils, (Throwable) obj);
                int i10 = IsEnabledMessage + 15;
                ColorUtilsCompanion = i10 % 128;
                int i11 = i10 % 2;
                return unit$r8$lambda$KOK2CsP3RQMSuM2gIg9YnriiLYk;
            }
        };
        publishSubjectColorUtils.subscribe(consumer, new Consumer() { // from class: br.com.xp.push.approvals.presentation.fragments.ApprovalsItemsFragment$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i7 = 2 % 2;
                int i8 = ColorUtils + 95;
                FlutterError = i8 % 128;
                if (i8 % 2 != 0) {
                    ApprovalsItemsFragment.$r8$lambda$fByKrTDkVXmo_Hr0B2iiUMfWF_A(function12, obj);
                    throw null;
                }
                ApprovalsItemsFragment.$r8$lambda$fByKrTDkVXmo_Hr0B2iiUMfWF_A(function12, obj);
                int i9 = FlutterError + 37;
                ColorUtils = i9 % 128;
                if (i9 % 2 == 0) {
                    throw null;
                }
            }
        });
        ConstraintLayout constraintLayout = constraintLayoutColorUtils;
        int i7 = WakelockPlusApi + 89;
        FlutterError = i7 % 128;
        if (i7 % 2 != 0) {
            int i8 = 16 / 0;
        }
        return constraintLayout;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        ApprovalsItemsFragment approvalsItemsFragment = (ApprovalsItemsFragment) objArr[0];
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            approvalsItemsFragment.FlutterError().FlutterError.FlutterError().setVisibility(1);
            approvalsItemsFragment.FlutterError().ColorUtils.setVisibility(59);
            approvalsItemsFragment.FlutterError().ColorUtilsCompanion.setVisibility(10);
        } else {
            approvalsItemsFragment.FlutterError().FlutterError.FlutterError().setVisibility(0);
            approvalsItemsFragment.FlutterError().ColorUtils.setVisibility(8);
            approvalsItemsFragment.FlutterError().ColorUtilsCompanion.setVisibility(8);
        }
        int i3 = WakelockPlusApi + 59;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    private final void ColorUtils() {
        int i;
        ConstraintLayout constraintLayoutFlutterError;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 123;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            FlutterError().ColorUtilsCompanion.setVisibility(0);
            FlutterError().ColorUtils.setVisibility(40);
            constraintLayoutFlutterError = FlutterError().FlutterError.FlutterError();
            i = 16;
        } else {
            FlutterError().ColorUtilsCompanion.setVisibility(0);
            i = 8;
            FlutterError().ColorUtils.setVisibility(8);
            constraintLayoutFlutterError = FlutterError().FlutterError.FlutterError();
        }
        constraintLayoutFlutterError.setVisibility(i);
    }

    private final void IsEnabledMessage(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        FlutterError().ColorUtils.setText(getString(R.string.IsEnabledMessage, str));
        FlutterError().ColorUtils.setVisibility(0);
        FlutterError().ColorUtilsCompanion.setVisibility(8);
        FlutterError().FlutterError.FlutterError().setVisibility(8);
        int i4 = WakelockPlusApi + 39;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setReporter(IReporter iReporter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 87;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.reporter = iReporter;
        if (i3 != 0) {
            int i4 = 41 / 0;
        }
        int i5 = FlutterError + 111;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setAnalytics(ApprovalsAnalytics approvalsAnalytics) {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(approvalsAnalytics, "");
        this.analytics = approvalsAnalytics;
        int i4 = WakelockPlusApi + 23;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtilsCompanion() {
        ColorUtils(zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), -846863472, zzct.ColorUtils(), 846863473, new Object[]{this});
    }

    private final void IsEnabledMessage(ArrayList<PendingItem> arrayList, String str) {
        ColorUtils(zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), -267726373, zzct.ColorUtils(), 267726373, new Object[]{this, arrayList, str});
    }

    /* JADX INFO: renamed from: $r8$lambda$rcO_GcONT-C2rvnxF5LhvFm_-9w, reason: not valid java name */
    public static /* synthetic */ void m352$r8$lambda$rcO_GcONTC2rvnxF5LhvFm_9w(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function1, obj);
        if (i3 == 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApi + 33;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void $r8$lambda$fByKrTDkVXmo_Hr0B2iiUMfWF_A(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, obj);
        int i4 = FlutterError + 67;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$QXkibn1f-mGGFeGTHhx6Jvv-vHU, reason: not valid java name */
    public static /* synthetic */ Unit m351$r8$lambda$QXkibn1fmGGFeGTHhx6JvvvHU(ApprovalsItemsFragment approvalsItemsFragment, PendingItem pendingItem) {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(approvalsItemsFragment, pendingItem);
        int i4 = WakelockPlusApi + 39;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit $r8$lambda$KOK2CsP3RQMSuM2gIg9YnriiLYk(ApprovalsItemsFragment approvalsItemsFragment, Throwable th) {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(approvalsItemsFragment, th);
        int i4 = WakelockPlusApi + 29;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 40 / 0;
        }
        return unitColorUtils;
    }
}
