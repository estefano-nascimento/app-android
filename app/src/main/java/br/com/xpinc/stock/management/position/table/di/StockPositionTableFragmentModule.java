package br.com.xpinc.stock.management.position.table.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.stock.commons.extensions.FragmentExtensionsKt;
import br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnum;
import br.com.xpinc.stock.management.position.table.data.StockTableRepository;
import br.com.xpinc.stock.management.position.table.data.StockTableRepositoryImpl;
import br.com.xpinc.stock.management.position.table.domain.StockPositionTableInteractor;
import br.com.xpinc.stock.management.position.table.domain.StockPositionTableInteractorImpl;
import br.com.xpinc.stock.management.position.table.domain.model.StockTypeColumn;
import br.com.xpinc.stock.management.position.table.presentation.StockPositionTableFragment;
import br.com.xpinc.stock.management.position.table.presentation.StockPositionTableFragmentViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u0007\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\fH'¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/management/position/table/di/StockPositionTableFragmentModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/management/position/table/presentation/StockPositionTableFragmentViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "FlutterError", "(Lbr/com/xpinc/stock/management/position/table/presentation/StockPositionTableFragmentViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/stock/management/position/table/domain/StockPositionTableInteractorImpl;", "Lbr/com/xpinc/stock/management/position/table/domain/StockPositionTableInteractor;", "(Lbr/com/xpinc/stock/management/position/table/domain/StockPositionTableInteractorImpl;)Lbr/com/xpinc/stock/management/position/table/domain/StockPositionTableInteractor;", "Lbr/com/xpinc/stock/management/position/table/data/StockTableRepositoryImpl;", "Lbr/com/xpinc/stock/management/position/table/data/StockTableRepository;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/management/position/table/data/StockTableRepositoryImpl;)Lbr/com/xpinc/stock/management/position/table/data/StockTableRepository;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class StockPositionTableFragmentModule {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Binds
    public abstract StockTableRepository ColorUtilsCompanion(StockTableRepositoryImpl p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel FlutterError(StockPositionTableFragmentViewModel p0);

    @Binds
    public abstract StockPositionTableInteractor FlutterError(StockPositionTableInteractorImpl p0);

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/management/position/table/di/StockPositionTableFragmentModule$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/management/position/table/presentation/StockPositionTableFragment;", "p0", "", "Lbr/com/xpinc/stock/management/position/table/domain/model/StockTypeColumn;", "FlutterError", "(Lbr/com/xpinc/stock/management/position/table/presentation/StockPositionTableFragment;)Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final List<StockTypeColumn> FlutterError(StockPositionTableFragment p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            ArrayList<String> arrayListIsEnabledMessageCompanion = FragmentExtensionsKt.IsEnabledMessageCompanion(p0, "ARRAY_COLUMN");
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayListIsEnabledMessageCompanion, 10));
            Iterator<T> it = arrayListIsEnabledMessageCompanion.iterator();
            while (it.hasNext()) {
                arrayList.add(new StockTypeColumn(StockPositionTypeColumnEnum.valueOf((String) it.next())));
                int i2 = IsEnabledMessageCompanion + 77;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
            }
            ArrayList arrayList2 = arrayList;
            int i4 = IsEnabledMessageCompanion + 95;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return arrayList2;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final List<StockTypeColumn> IsEnabledMessage(StockPositionTableFragment stockPositionTableFragment) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 == 0) {
            return companion.FlutterError(stockPositionTableFragment);
        }
        companion.FlutterError(stockPositionTableFragment);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = IsEnabledMessageCompanion + 27;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            int i2 = 99 / 0;
        }
    }
}
