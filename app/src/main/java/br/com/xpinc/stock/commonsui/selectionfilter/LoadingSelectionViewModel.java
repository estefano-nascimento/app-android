package br.com.xpinc.stock.commonsui.selectionfilter;

import android.net.Uri;
import androidx.view.MutableLiveData;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.stock.commonsui.selectionfilter.LoadingSelectionViewModelState;
import br.com.xpinc.stock.dynamic.data.model.OptionFilterVO;
import br.com.xpinc.stock.dynamic.data.model.SimpleVO;
import br.com.xpinc.stock.dynamic.presentation.adapter.Dynamic;
import br.com.xpinc.stock.dynamic.presentation.adapter.renderers.OptionFilterControl;
import br.com.xpinc.stock.dynamic.presentation.adapter.renderers.OptionsFilterRendererDataBinding;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u00012\u00020\u0002B3\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0011\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0010R\u0017\u0010\u0015\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R&\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\"\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b\u0014\u0010\u001c\u001a\u0004\b\u0015\u0010\u001d"}, d2 = {"Lbr/com/xpinc/stock/commonsui/selectionfilter/LoadingSelectionViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/OptionFilterControl;", "Lbr/com/xpinc/stock/dynamic/presentation/adapter/Dynamic;", "p0", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "", "Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;", "p1", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/commonsui/selectionfilter/LoadingSelectionViewModelState;", "p2", "<init>", "(Lbr/com/xpinc/stock/dynamic/presentation/adapter/Dynamic;Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;Landroidx/lifecycle/MutableLiveData;)V", "", "onCreate", "()V", "FlutterError", "Lbr/com/xpinc/stock/dynamic/data/model/OptionFilterVO;", "(Lbr/com/xpinc/stock/dynamic/data/model/OptionFilterVO;)V", "IsEnabledMessage", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/dynamic/presentation/adapter/Dynamic;", "ColorUtils", "()Lbr/com/xpinc/stock/dynamic/presentation/adapter/Dynamic;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "ColorUtilsCompanion", "()Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LoadingSelectionViewModel extends BaseViewModel implements OptionFilterControl {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final SingleLiveEvent<List<SimpleVO>> ColorUtils;
    private MutableLiveData<LoadingSelectionViewModelState> IsEnabledMessage;
    private final Dynamic IsEnabledMessageCompanion;

    @Inject
    public LoadingSelectionViewModel(Dynamic dynamic, SingleLiveEvent<List<SimpleVO>> singleLiveEvent, MutableLiveData<LoadingSelectionViewModelState> mutableLiveData) {
        Intrinsics.checkNotNullParameter(dynamic, "");
        Intrinsics.checkNotNullParameter(singleLiveEvent, "");
        Intrinsics.checkNotNullParameter(mutableLiveData, "");
        this.IsEnabledMessageCompanion = dynamic;
        this.ColorUtils = singleLiveEvent;
        this.IsEnabledMessage = mutableLiveData;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        this.IsEnabledMessageCompanion.FlutterError(new OptionsFilterRendererDataBinding(this));
        int i2 = ColorUtilsCompanion + 81;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 55 / 0;
        }
    }

    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessage.setValue(LoadingSelectionViewModelState.TryAgain.INSTANCE);
            int i3 = 84 / 0;
        } else {
            this.IsEnabledMessage.setValue(LoadingSelectionViewModelState.TryAgain.INSTANCE);
        }
        int i4 = ColorUtilsCompanion + 117;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.dynamic.presentation.adapter.renderers.OptionFilterControl
    public final void FlutterError(OptionFilterVO p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        List<SimpleVO> value = this.ColorUtils.getValue();
        Object obj = null;
        if (value != null) {
            List<SimpleVO> list = value;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (SimpleVO simpleVO : list) {
                int i2 = FlutterError + 87;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                OptionFilterVO optionFilterVO = simpleVO instanceof OptionFilterVO ? (OptionFilterVO) simpleVO : null;
                if (optionFilterVO != null) {
                    optionFilterVO.setSelected(Boolean.FALSE);
                }
                arrayList.add(Unit.INSTANCE);
            }
            int i4 = ColorUtilsCompanion + 1;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 3 % 5;
            }
        }
        p0.setSelected(Boolean.TRUE);
        if (!(p0.getFilter() instanceof String)) {
            this.IsEnabledMessage.setValue(new LoadingSelectionViewModelState.FilterItemSelected(p0));
            return;
        }
        MutableLiveData<LoadingSelectionViewModelState> mutableLiveData = this.IsEnabledMessage;
        Object filter = p0.getFilter();
        Intrinsics.checkNotNull(filter, "");
        Uri uri = Uri.parse((String) filter);
        Intrinsics.checkNotNullExpressionValue(uri, "");
        mutableLiveData.setValue(new LoadingSelectionViewModelState.AddMoreSelected(uri));
        int i6 = ColorUtilsCompanion + 39;
        FlutterError = i6 % 128;
        if (i6 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void IsEnabledMessage() {
        int i = 2 % 2;
        Dynamic dynamic = this.IsEnabledMessageCompanion;
        List<SimpleVO> value = this.ColorUtils.getValue();
        if (value == null) {
            value = CollectionsKt.emptyList();
            int i2 = ColorUtilsCompanion + 37;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
        }
        dynamic.ColorUtils(value);
        int i4 = ColorUtilsCompanion + 83;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final SingleLiveEvent<List<SimpleVO>> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        SingleLiveEvent<List<SimpleVO>> singleLiveEvent = this.ColorUtils;
        int i5 = i3 + 101;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return singleLiveEvent;
    }

    public final MutableLiveData<LoadingSelectionViewModelState> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 87;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<LoadingSelectionViewModelState> mutableLiveData = this.IsEnabledMessage;
        int i5 = i2 + 15;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return mutableLiveData;
        }
        throw null;
    }

    public final Dynamic ColorUtils() {
        Dynamic dynamic;
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            dynamic = this.IsEnabledMessageCompanion;
            int i4 = 70 / 0;
        } else {
            dynamic = this.IsEnabledMessageCompanion;
        }
        int i5 = i3 + 117;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return dynamic;
    }
}
