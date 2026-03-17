package br.com.xpinc.stock.home.content.presentation.view.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.commons.util.DiffUtilDelegate;
import br.com.xpinc.stock.home.content.databinding.ContentItemBinding;
import br.com.xpinc.stock.home.content.presentation.model.ContentItemUiModel;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00040\u0003B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013R7\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00152\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00158W@WX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018\"\u0004\b\u0019\u0010\u001a"}, d2 = {"Lbr/com/xpinc/stock/home/content/presentation/view/adapter/ContentItemAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/stock/home/content/presentation/view/adapter/ContentItemViewHolder;", "Lbr/com/xpinc/stock/commons/util/DiffUtilDelegate;", "Lbr/com/xpinc/stock/home/content/presentation/model/ContentItemUiModel;", "Lbr/com/xpinc/stock/home/content/presentation/view/adapter/ContentItemClickListener;", "p0", "<init>", "(Lbr/com/xpinc/stock/home/content/presentation/view/adapter/ContentItemClickListener;)V", "Landroid/view/ViewGroup;", "", "p1", "FlutterError", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/home/content/presentation/view/adapter/ContentItemViewHolder;", "", "ColorUtils", "(Lbr/com/xpinc/stock/home/content/presentation/view/adapter/ContentItemViewHolder;I)V", "getItemCount", "()I", "Lbr/com/xpinc/stock/home/content/presentation/view/adapter/ContentItemClickListener;", "IsEnabledMessageCompanion", "", "IsEnabledMessage", "Lkotlin/properties/ReadWriteProperty;", "()Ljava/util/List;", "ColorUtilsCompanion", "(Ljava/util/List;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ContentItemAdapter extends RecyclerView.Adapter<ContentItemViewHolder> implements DiffUtilDelegate<ContentItemUiModel> {
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(ContentItemAdapter.class, FirebaseAnalytics.Param.ITEMS, "getItems()Ljava/util/List;", 0))};
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ContentItemClickListener IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ReadWriteProperty FlutterError;

    @Override // br.com.xpinc.stock.commons.util.DiffUtilDelegate
    public final <T> void FlutterError(RecyclerView.Adapter<?> adapter, List<? extends T> list, List<? extends T> list2, Function2<? super T, ? super T, Boolean> function2) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 75;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        DiffUtilDelegate.DefaultImpls.IsEnabledMessage(adapter, list, list2, function2);
        if (i3 == 0) {
            throw null;
        }
        int i4 = ToggleMessageCompanion + 37;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 19;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        ColorUtils((ContentItemViewHolder) viewHolder, i);
        int i5 = ToggleMessageCompanion + 69;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 123;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        ContentItemViewHolder contentItemViewHolderFlutterError = FlutterError(viewGroup);
        if (i4 != 0) {
            return contentItemViewHolderFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public ContentItemAdapter(ContentItemClickListener contentItemClickListener) {
        Intrinsics.checkNotNullParameter(contentItemClickListener, "");
        this.IsEnabledMessageCompanion = contentItemClickListener;
        Delegates delegates = Delegates.INSTANCE;
        final List listEmptyList = CollectionsKt.emptyList();
        this.FlutterError = new ObservableProperty<List<? extends ContentItemUiModel>>(listEmptyList) { // from class: br.com.xpinc.stock.home.content.presentation.view.adapter.ContentItemAdapter$special$$inlined$observable$1
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> p0, List<? extends ContentItemUiModel> p1, List<? extends ContentItemUiModel> p2) {
                int i = 2 % 2;
                int i2 = ColorUtils + 33;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    Intrinsics.checkNotNullParameter(p0, "");
                    ContentItemAdapter contentItemAdapter = this;
                    ContentItemAdapter contentItemAdapter2 = contentItemAdapter;
                    contentItemAdapter.FlutterError(contentItemAdapter2, p1, p2, new Function2<ContentItemUiModel, ContentItemUiModel, Boolean>() { // from class: br.com.xpinc.stock.home.content.presentation.view.adapter.ContentItemAdapter$items$2$1
                        private static int ColorUtils = 1;
                        private static int FlutterError = 1;
                        private static int IsEnabledMessage;
                        private static int IsEnabledMessageCompanion;

                        private static Boolean ColorUtilsCompanion(ContentItemUiModel contentItemUiModel, ContentItemUiModel contentItemUiModel2) {
                            int i3 = 2 % 2;
                            int i4 = FlutterError + 77;
                            IsEnabledMessageCompanion = i4 % 128;
                            if (i4 % 2 != 0) {
                                Intrinsics.checkNotNullParameter(contentItemUiModel, "");
                                Intrinsics.checkNotNullParameter(contentItemUiModel2, "");
                                Boolean.valueOf(Intrinsics.areEqual(contentItemUiModel, contentItemUiModel2));
                                Object obj = null;
                                obj.hashCode();
                                throw null;
                            }
                            Intrinsics.checkNotNullParameter(contentItemUiModel, "");
                            Intrinsics.checkNotNullParameter(contentItemUiModel2, "");
                            Boolean boolValueOf = Boolean.valueOf(Intrinsics.areEqual(contentItemUiModel, contentItemUiModel2));
                            int i5 = FlutterError + 15;
                            IsEnabledMessageCompanion = i5 % 128;
                            int i6 = i5 % 2;
                            return boolValueOf;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final /* synthetic */ Boolean invoke(ContentItemUiModel contentItemUiModel, ContentItemUiModel contentItemUiModel2) {
                            int i3 = 2 % 2;
                            int i4 = FlutterError + 119;
                            IsEnabledMessageCompanion = i4 % 128;
                            ContentItemUiModel contentItemUiModel3 = contentItemUiModel;
                            ContentItemUiModel contentItemUiModel4 = contentItemUiModel2;
                            if (i4 % 2 == 0) {
                                return ColorUtilsCompanion(contentItemUiModel3, contentItemUiModel4);
                            }
                            ColorUtilsCompanion(contentItemUiModel3, contentItemUiModel4);
                            Object obj = null;
                            obj.hashCode();
                            throw null;
                        }

                        static {
                            int i3 = ColorUtils + 65;
                            IsEnabledMessage = i3 % 128;
                            if (i3 % 2 != 0) {
                                int i4 = 2 / 0;
                            }
                        }
                    });
                    throw null;
                }
                Intrinsics.checkNotNullParameter(p0, "");
                ContentItemAdapter contentItemAdapter3 = this;
                ContentItemAdapter contentItemAdapter4 = contentItemAdapter3;
                contentItemAdapter3.FlutterError(contentItemAdapter4, p1, p2, new Function2<ContentItemUiModel, ContentItemUiModel, Boolean>() { // from class: br.com.xpinc.stock.home.content.presentation.view.adapter.ContentItemAdapter$items$2$1
                    private static int ColorUtils = 1;
                    private static int FlutterError = 1;
                    private static int IsEnabledMessage;
                    private static int IsEnabledMessageCompanion;

                    private static Boolean ColorUtilsCompanion(ContentItemUiModel contentItemUiModel, ContentItemUiModel contentItemUiModel2) {
                        int i3 = 2 % 2;
                        int i4 = FlutterError + 77;
                        IsEnabledMessageCompanion = i4 % 128;
                        if (i4 % 2 != 0) {
                            Intrinsics.checkNotNullParameter(contentItemUiModel, "");
                            Intrinsics.checkNotNullParameter(contentItemUiModel2, "");
                            Boolean.valueOf(Intrinsics.areEqual(contentItemUiModel, contentItemUiModel2));
                            Object obj = null;
                            obj.hashCode();
                            throw null;
                        }
                        Intrinsics.checkNotNullParameter(contentItemUiModel, "");
                        Intrinsics.checkNotNullParameter(contentItemUiModel2, "");
                        Boolean boolValueOf = Boolean.valueOf(Intrinsics.areEqual(contentItemUiModel, contentItemUiModel2));
                        int i5 = FlutterError + 15;
                        IsEnabledMessageCompanion = i5 % 128;
                        int i6 = i5 % 2;
                        return boolValueOf;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final /* synthetic */ Boolean invoke(ContentItemUiModel contentItemUiModel, ContentItemUiModel contentItemUiModel2) {
                        int i3 = 2 % 2;
                        int i4 = FlutterError + 119;
                        IsEnabledMessageCompanion = i4 % 128;
                        ContentItemUiModel contentItemUiModel3 = contentItemUiModel;
                        ContentItemUiModel contentItemUiModel4 = contentItemUiModel2;
                        if (i4 % 2 == 0) {
                            return ColorUtilsCompanion(contentItemUiModel3, contentItemUiModel4);
                        }
                        ColorUtilsCompanion(contentItemUiModel3, contentItemUiModel4);
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }

                    static {
                        int i3 = ColorUtils + 65;
                        IsEnabledMessage = i3 % 128;
                        if (i3 % 2 != 0) {
                            int i4 = 2 / 0;
                        }
                    }
                });
                int i3 = ColorUtils + 101;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
            }
        };
    }

    private ContentItemViewHolder FlutterError(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        ContentItemBinding contentItemBindingColorUtilsCompanion = ContentItemBinding.ColorUtilsCompanion(LayoutInflater.from(viewGroup.getContext()), viewGroup);
        Intrinsics.checkNotNullExpressionValue(contentItemBindingColorUtilsCompanion, "");
        ContentItemViewHolder contentItemViewHolder = new ContentItemViewHolder(contentItemBindingColorUtilsCompanion, this.IsEnabledMessageCompanion);
        int i2 = ToggleMessageCompanion + 121;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return contentItemViewHolder;
        }
        throw null;
    }

    private void ColorUtils(ContentItemViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 63;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.IsEnabledMessageCompanion(IsEnabledMessage().get(p1));
        int i4 = ToggleMessageCompanion + 101;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 111;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        int size = IsEnabledMessage().size();
        int i4 = ToggleMessageCompanion + 83;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return size;
        }
        throw null;
    }

    static {
        int i = FlutterError + 33;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private List<ContentItemUiModel> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 69;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<ContentItemUiModel> list = (List) this.FlutterError.getValue(this, ColorUtilsCompanion[0]);
        int i4 = ToggleMessageCompanion + 107;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.commons.util.DiffUtilDelegate
    public final void ColorUtilsCompanion(List<? extends ContentItemUiModel> list) {
        ReadWriteProperty readWriteProperty;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 9;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(list, "");
            readWriteProperty = this.FlutterError;
            kProperty = ColorUtilsCompanion[1];
        } else {
            Intrinsics.checkNotNullParameter(list, "");
            readWriteProperty = this.FlutterError;
            kProperty = ColorUtilsCompanion[0];
        }
        readWriteProperty.setValue(this, kProperty, list);
    }
}
