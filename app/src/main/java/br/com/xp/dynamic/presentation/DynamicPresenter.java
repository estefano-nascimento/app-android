package br.com.xp.dynamic.presentation;

import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.domain.DynamicContract;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J'\u0010\u0016\u001a\u00020\u000b2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\b\u0010\u0005\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00142\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0019\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010#R\u0011\u0010\u001f\u001a\u00020%8\u0006¢\u0006\u0006\n\u0004\b\u0019\u0010&R-\u0010+\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00140'j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0014`(8\u0006¢\u0006\u0006\n\u0004\b)\u0010*R!\u0010)\u001a\u0012\u0012\u0004\u0012\u00020\u00100'j\b\u0012\u0004\u0012\u00020\u0010`(8\u0006¢\u0006\u0006\n\u0004\b,\u0010*R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b!\u0010-"}, d2 = {"Lbr/com/xp/dynamic/presentation/DynamicPresenter;", "Lbr/com/xp/dynamic/domain/DynamicContract$IPresenter;", "Lbr/com/xp/dynamic/domain/DynamicContract$IView;", "p0", "Lbr/com/xp/dynamic/domain/DynamicContract$IInteractor;", "p1", "Lio/reactivex/Scheduler;", "p2", "p3", "<init>", "(Lbr/com/xp/dynamic/domain/DynamicContract$IView;Lbr/com/xp/dynamic/domain/DynamicContract$IInteractor;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "", "backToScreen", "()V", "attachView", "detachView", "", "getDynamicView", "(Ljava/lang/String;)V", "setScreenName", "", "", "goToScreen", "(Ljava/util/List;Ljava/lang/String;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "IsEnabledMessage", "(Ljava/util/List;)Ljava/util/List;", "getStackLabel", "()Ljava/lang/String;", "WakelockPlusApi", "Lbr/com/xp/dynamic/domain/DynamicContract$IView;", "ColorUtilsCompanion", "Lbr/com/xp/dynamic/domain/DynamicContract$IInteractor;", "ColorUtils", "IsEnabledMessageCompanion", "Lio/reactivex/Scheduler;", "FlutterError", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;", "Ljava/util/ArrayList;", "Lkotlin/collections/ColorUtilsCompanion;", "ToggleMessage", "Ljava/util/ArrayList;", "WakelockPlusApiCompanion", "Messages_gKt", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class DynamicPresenter implements DynamicContract.IPresenter {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public String WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final DynamicContract.IInteractor ColorUtils;
    private final Scheduler FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final CompositeDisposable ColorUtilsCompanion;
    private final Scheduler IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final ArrayList<String> ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final ArrayList<List<SimpleVO>> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final DynamicContract.IView IsEnabledMessage;

    @Inject
    public DynamicPresenter(DynamicContract.IView iView, DynamicContract.IInteractor iInteractor, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(iView, "");
        Intrinsics.checkNotNullParameter(iInteractor, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.IsEnabledMessage = iView;
        this.ColorUtils = iInteractor;
        this.IsEnabledMessageCompanion = scheduler;
        this.FlutterError = scheduler2;
        this.ColorUtilsCompanion = new CompositeDisposable();
        this.WakelockPlusApiCompanion = new ArrayList<>();
        this.ToggleMessage = new ArrayList<>();
    }

    @Override // br.com.xp.dynamic.domain.DynamicContract.IPresenter
    public void backToScreen() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 53;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0 ? (!this.ToggleMessage.isEmpty()) : (!this.ToggleMessage.isEmpty())) {
            int i3 = ToggleMessageCompanion + 119;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            ArrayList<String> arrayList = this.ToggleMessage;
            arrayList.remove(CollectionsKt.getLastIndex(arrayList));
        }
        if (!this.WakelockPlusApiCompanion.isEmpty()) {
            int i5 = ToggleMessageCompanion + 79;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            ArrayList<List<SimpleVO>> arrayList2 = this.WakelockPlusApiCompanion;
            arrayList2.remove(CollectionsKt.getLastIndex(arrayList2));
        }
        if (!(!this.WakelockPlusApiCompanion.isEmpty()) || !(!this.ToggleMessage.isEmpty())) {
            this.IsEnabledMessage.finishView();
            return;
        }
        DynamicContract.IView iView = this.IsEnabledMessage;
        ArrayList<List<SimpleVO>> arrayList3 = this.WakelockPlusApiCompanion;
        List<SimpleVO> list = arrayList3.get(CollectionsKt.getLastIndex(arrayList3));
        Intrinsics.checkNotNullExpressionValue(list, "");
        iView.backToView(list);
        DynamicContract.IView iView2 = this.IsEnabledMessage;
        ArrayList<String> arrayList4 = this.ToggleMessage;
        String str = arrayList4.get(CollectionsKt.getLastIndex(arrayList4));
        Intrinsics.checkNotNullExpressionValue(str, "");
        iView2.setScreenName(str);
    }

    @Override // br.com.xp.dynamic.domain.DynamicContract.IPresenter
    public void goToScreen(List<? extends Object> p0, String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        List<SimpleVO> listIsEnabledMessage = IsEnabledMessage(p0);
        this.WakelockPlusApiCompanion.add(listIsEnabledMessage);
        if (p1 != null) {
            int i2 = ToggleMessageCompanion + 65;
            WakelockPlusApiCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                this.ToggleMessage.add(p1);
                this.IsEnabledMessage.setScreenName(p1);
                throw null;
            }
            this.ToggleMessage.add(p1);
            this.IsEnabledMessage.setScreenName(p1);
            int i3 = WakelockPlusApiCompanion + 105;
            ToggleMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 5 / 5;
            }
        }
        this.IsEnabledMessage.goToView(listIsEnabledMessage);
    }

    private static List<SimpleVO> IsEnabledMessage(List<? extends Object> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = p0.iterator();
        int i2 = WakelockPlusApiCompanion + 15;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        while (it.hasNext()) {
            arrayList.add(new ObjectMapper().convertValue(it.next(), SimpleVO.class));
        }
        ArrayList arrayList2 = arrayList;
        int i4 = WakelockPlusApiCompanion + 33;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return arrayList2;
    }

    @Override // br.com.xp.dynamic.domain.DynamicContract.IPresenter
    public String getStackLabel() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 11;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = ToggleMessageCompanion + 123;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 2 % 3;
        }
        String string = "";
        for (String str : this.ToggleMessage) {
            StringBuilder sb = new StringBuilder();
            sb.append((Object) string);
            sb.append(str);
            String string2 = sb.toString();
            StringBuilder sb2 = new StringBuilder();
            sb2.append((Object) string2);
            sb2.append(" - ");
            string = sb2.toString();
        }
        return string;
    }

    @Override // br.com.xp.dynamic.domain.DynamicContract.IPresenter
    public void setScreenName(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 21;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.WakelockPlusApi = p0;
        if (i3 == 0) {
            throw null;
        }
    }

    @Override // br.com.xp.dynamic.domain.DynamicContract.IPresenter
    public void getDynamicView(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 81;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (i3 == 0) {
            int i4 = 99 / 0;
        }
        int i5 = WakelockPlusApiCompanion + 9;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.base.BaseMvpPresenter
    public void detachView() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 5;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 26 / 0;
        }
    }

    @Override // br.com.xp.base.BaseMvpPresenter
    public void attachView() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 59;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }
}
