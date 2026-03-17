package br.com.xpinc.mobile.commons.widgets.presentation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import br.com.xpinc.mobile.commons.livedata.SafeObserver;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.commons.widgets.databinding.ViewWidgetsListViewBinding;
import br.com.xpinc.mobile.commons.widgets.presentation.adapter.WidgetsAdapter;
import br.com.xpinc.mobile.commons.widgets.presentation.adapter.decorator.WidgetsDecorator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.ws.WebSocketReader;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\r\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\nJ\u000f\u0010\u0012\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\nJ#\u0010\u0014\u001a\u00020\b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\b0\u0015H\u0002¢\u0006\u0004\b\u0014\u0010\u0017R$\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR.\u0010!\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u001f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010'\u001a\u00020\u00168\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0014\u0010\r\u001a\u00020-8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0018\u0010\f\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b.\u00100R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u0011018\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\f\u00102"}, d2 = {"Lbr/com/xpinc/mobile/commons/widgets/presentation/WidgetsListView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "onAttachedToWindow", "()V", "onDetachedFromWindow", "ColorUtils", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/widgets/presentation/adapter/WidgetsAdapter$Item;", "p0", "(Lbr/com/xpinc/mobile/commons/widgets/presentation/adapter/WidgetsAdapter$Item;)V", "Lbr/com/xpinc/mobile/commons/widgets/presentation/WidgetViewHolder;", "FlutterError", "(Lbr/com/xpinc/mobile/commons/widgets/presentation/adapter/WidgetsAdapter$Item;)Lbr/com/xpinc/mobile/commons/widgets/presentation/WidgetViewHolder;", "IsEnabledMessageCompanion", "Lkotlin/Function1;", "Landroidx/fragment/app/FragmentManager;", "(Lkotlin/jvm/functions/Function1;)V", "Lbr/com/xpinc/mobile/commons/widgets/presentation/adapter/WidgetsAdapter;", "adapter", "Lbr/com/xpinc/mobile/commons/widgets/presentation/adapter/WidgetsAdapter;", "getAdapter", "()Lbr/com/xpinc/mobile/commons/widgets/presentation/adapter/WidgetsAdapter;", "setAdapter", "(Lbr/com/xpinc/mobile/commons/widgets/presentation/adapter/WidgetsAdapter;)V", "Lbr/com/xpinc/mobile/commons/widgets/presentation/adapter/decorator/WidgetsDecorator;", "value", "decorator", "Lbr/com/xpinc/mobile/commons/widgets/presentation/adapter/decorator/WidgetsDecorator;", "getDecorator", "()Lbr/com/xpinc/mobile/commons/widgets/presentation/adapter/decorator/WidgetsDecorator;", "setDecorator", "(Lbr/com/xpinc/mobile/commons/widgets/presentation/adapter/decorator/WidgetsDecorator;)V", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "getFragmentManager", "()Landroidx/fragment/app/FragmentManager;", "setFragmentManager", "(Landroidx/fragment/app/FragmentManager;)V", "Lbr/com/xpinc/mobile/commons/widgets/databinding/ViewWidgetsListViewBinding;", "IsEnabledMessage", "()Lbr/com/xpinc/mobile/commons/widgets/databinding/ViewWidgetsListViewBinding;", "Lbr/com/xpinc/mobile/commons/widgets/databinding/ViewWidgetsListViewBinding;", "", "Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WidgetsListView extends ConstraintLayout {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final List<WidgetViewHolder> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private ViewWidgetsListViewBinding ColorUtils;
    private WidgetsAdapter adapter;
    private WidgetsDecorator decorator;
    public FragmentManager fragmentManager;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~i6;
        int i9 = ~i;
        int i10 = (~(i8 | i9)) | i7;
        int i11 = ~(i | i6);
        int i12 = i10 | i11;
        int i13 = (~(i7 | i6)) | (~(i7 | i9)) | (~(i9 | i6));
        int i14 = i6 + i3 + i5 + (669352129 * i2) + (266941808 * i4);
        int i15 = i14 * i14;
        int i16 = (720661947 * i6) + 1572077568 + ((-1243901369) * i3) + (1165201990 * i12) + (i11 * (-1165201990)) + ((-1165201990) * i13) + (1885863936 * i5) + ((-1100480512) * i2) + ((-1249902592) * i4) + ((-491520000) * i15);
        int i17 = (i6 * 1617402437) + 56426783 + (i3 * 1617401273) + (i12 * (-582)) + (i11 * 582) + (i13 * 582) + (i5 * 1617401855) + (i2 * 1244927807) + (i4 * (-404665712)) + (i15 * (-45350912));
        int i18 = i16 + (i17 * i17 * 1565261824);
        if (i18 == 1) {
            return IsEnabledMessageCompanion(objArr);
        }
        if (i18 != 2) {
            return IsEnabledMessage(objArr);
        }
        final WidgetsListView widgetsListView = (WidgetsListView) objArr[0];
        int i19 = 2 % 2;
        widgetsListView.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.mobile.commons.widgets.presentation.WidgetsListView$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitColorUtils;
                int i20 = 2 % 2;
                int i21 = ColorUtilsCompanion + 77;
                FlutterError = i21 % 128;
                if (i21 % 2 == 0) {
                    unitColorUtils = WidgetsListView.ColorUtils(this.IsEnabledMessageCompanion, (FragmentManager) obj);
                    int i22 = 13 / 0;
                } else {
                    unitColorUtils = WidgetsListView.ColorUtils(this.IsEnabledMessageCompanion, (FragmentManager) obj);
                }
                int i23 = FlutterError + 49;
                ColorUtilsCompanion = i23 % 128;
                if (i23 % 2 != 0) {
                    int i24 = 8 / 0;
                }
                return unitColorUtils;
            }
        });
        int i20 = FlutterError + 23;
        IsEnabledMessageCompanion = i20 % 128;
        int i21 = i20 % 2;
        return null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ WidgetsListView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = FlutterError + 121;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 107;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 2;
            }
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WidgetsListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessage = new ArrayList();
        this.ColorUtils = ViewWidgetsListViewBinding.FlutterError(LayoutInflater.from(context), this);
    }

    public final void setDecorator(WidgetsDecorator widgetsDecorator) {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.decorator = widgetsDecorator;
        if (!this.IsEnabledMessage.isEmpty()) {
            int i4 = IsEnabledMessageCompanion + 71;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            FlutterError();
            if (i5 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
        r1 = br.com.xpinc.mobile.commons.widgets.presentation.WidgetsListView.FlutterError + 117;
        br.com.xpinc.mobile.commons.widgets.presentation.WidgetsListView.IsEnabledMessageCompanion = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002b, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (r1 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        if (r1 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.fragment.app.FragmentManager getFragmentManager() {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.widgets.presentation.WidgetsListView.IsEnabledMessageCompanion
            int r1 = r1 + 41
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.widgets.presentation.WidgetsListView.FlutterError = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L17
            androidx.fragment.app.FragmentManager r1 = r3.fragmentManager
            r2 = 76
            int r2 = r2 / 0
            if (r1 == 0) goto L1c
            goto L1b
        L17:
            androidx.fragment.app.FragmentManager r1 = r3.fragmentManager
            if (r1 == 0) goto L1c
        L1b:
            return r1
        L1c:
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            int r1 = br.com.xpinc.mobile.commons.widgets.presentation.WidgetsListView.FlutterError
            int r1 = r1 + 117
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.widgets.presentation.WidgetsListView.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.widgets.presentation.WidgetsListView.getFragmentManager():androidx.fragment.app.FragmentManager");
    }

    private final ViewWidgetsListViewBinding IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ViewWidgetsListViewBinding viewWidgetsListViewBinding = this.ColorUtils;
        Intrinsics.checkNotNull(viewWidgetsListViewBinding);
        int i4 = FlutterError + 99;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return viewWidgetsListViewBinding;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onAttachedToWindow() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            super.onAttachedToWindow();
            ColorUtilsCompanion(WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), -1575393270, WebSocketReader.ColorUtils(), new Object[]{this}, WebSocketReader.ColorUtils(), 1575393270);
            ColorUtilsCompanion();
            int i3 = 27 / 0;
        } else {
            super.onAttachedToWindow();
            ColorUtilsCompanion(WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), -1575393270, WebSocketReader.ColorUtils(), new Object[]{this}, WebSocketReader.ColorUtils(), 1575393270);
            ColorUtilsCompanion();
        }
        int i4 = FlutterError + 107;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 99 / 0;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        SingleLiveEvent<List<WidgetsAdapter.Item>> singleLiveEventFlutterError;
        int i = 2 % 2;
        WidgetsAdapter widgetsAdapter = this.adapter;
        if (widgetsAdapter != null && (singleLiveEventFlutterError = widgetsAdapter.FlutterError()) != null) {
            int i2 = FlutterError + 37;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Context context = getContext();
                Intrinsics.checkNotNull(context, "");
                singleLiveEventFlutterError.removeObservers((FragmentActivity) context);
                int i3 = 55 / 0;
            } else {
                Context context2 = getContext();
                Intrinsics.checkNotNull(context2, "");
                singleLiveEventFlutterError.removeObservers((FragmentActivity) context2);
            }
        }
        WidgetsAdapter widgetsAdapter2 = this.adapter;
        if (widgetsAdapter2 != null) {
            int i4 = IsEnabledMessageCompanion + 27;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            SingleLiveEvent<Integer> singleLiveEventColorUtilsCompanion = widgetsAdapter2.ColorUtilsCompanion();
            if (singleLiveEventColorUtilsCompanion != null) {
                int i6 = IsEnabledMessageCompanion + 29;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                Context context3 = getContext();
                Intrinsics.checkNotNull(context3, "");
                singleLiveEventColorUtilsCompanion.removeObservers((FragmentActivity) context3);
                int i8 = IsEnabledMessageCompanion + 101;
                FlutterError = i8 % 128;
                int i9 = i8 % 2;
            }
        }
        super.onDetachedFromWindow();
        this.ColorUtils = null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        final WidgetsListView widgetsListView = (WidgetsListView) objArr[0];
        int i = 2 % 2;
        WidgetsAdapter widgetsAdapter = widgetsListView.adapter;
        if (widgetsAdapter != null) {
            int i2 = IsEnabledMessageCompanion + 103;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                widgetsAdapter.FlutterError();
                throw null;
            }
            SingleLiveEvent<List<WidgetsAdapter.Item>> singleLiveEventFlutterError = widgetsAdapter.FlutterError();
            if (singleLiveEventFlutterError != null) {
                Context context = widgetsListView.getContext();
                Intrinsics.checkNotNull(context, "");
                singleLiveEventFlutterError.observe((FragmentActivity) context, new SafeObserver(new Function1() { // from class: br.com.xpinc.mobile.commons.widgets.presentation.WidgetsListView$$ExternalSyntheticLambda3
                    private static int ColorUtils = 0;
                    private static int FlutterError = 1;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i3 = 2 % 2;
                        int i4 = ColorUtils + 95;
                        FlutterError = i4 % 128;
                        int i5 = i4 % 2;
                        Unit unitIsEnabledMessageCompanion = WidgetsListView.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (List) obj);
                        int i6 = FlutterError + 67;
                        ColorUtils = i6 % 128;
                        if (i6 % 2 == 0) {
                            return unitIsEnabledMessageCompanion;
                        }
                        throw null;
                    }
                }));
                int i3 = IsEnabledMessageCompanion + 81;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 3 % 4;
                }
            }
        }
        return null;
    }

    private static final Unit ColorUtilsCompanion(WidgetsListView widgetsListView, List list) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(widgetsListView, "");
            Intrinsics.checkNotNullParameter(list, "");
            widgetsListView.IsEnabledMessage().ColorUtilsCompanion.removeAllViews();
            widgetsListView.IsEnabledMessage.clear();
            list.iterator();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(widgetsListView, "");
        Intrinsics.checkNotNullParameter(list, "");
        widgetsListView.IsEnabledMessage().ColorUtilsCompanion.removeAllViews();
        widgetsListView.IsEnabledMessage.clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            widgetsListView.ColorUtilsCompanion((WidgetsAdapter.Item) it.next());
            int i3 = IsEnabledMessageCompanion + 103;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
        }
        ColorUtilsCompanion(WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), -318157185, WebSocketReader.ColorUtils(), new Object[]{widgetsListView}, WebSocketReader.ColorUtils(), 318157187);
        widgetsListView.FlutterError();
        widgetsListView.requestLayout();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtilsCompanion() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            br.com.xpinc.mobile.commons.widgets.presentation.adapter.WidgetsAdapter r1 = r5.adapter
            if (r1 == 0) goto L3b
            int r2 = br.com.xpinc.mobile.commons.widgets.presentation.WidgetsListView.FlutterError
            int r2 = r2 + 65
            int r3 = r2 % 128
            br.com.xpinc.mobile.commons.widgets.presentation.WidgetsListView.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            br.com.xpinc.mobile.commons.livedata.SingleLiveEvent r1 = r1.ColorUtilsCompanion()
            if (r2 == 0) goto L1d
            r2 = 91
            int r2 = r2 / 0
            if (r1 == 0) goto L3b
            goto L1f
        L1d:
            if (r1 == 0) goto L3b
        L1f:
            android.content.Context r2 = r5.getContext()
            java.lang.String r3 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r3)
            androidx.fragment.app.FragmentActivity r2 = (androidx.fragment.app.FragmentActivity) r2
            androidx.lifecycle.LifecycleOwner r2 = (androidx.view.LifecycleOwner) r2
            br.com.xpinc.mobile.commons.widgets.presentation.WidgetsListView$$ExternalSyntheticLambda0 r3 = new br.com.xpinc.mobile.commons.widgets.presentation.WidgetsListView$$ExternalSyntheticLambda0
            r3.<init>()
            br.com.xpinc.mobile.commons.livedata.SafeObserver r4 = new br.com.xpinc.mobile.commons.livedata.SafeObserver
            r4.<init>(r3)
            androidx.lifecycle.Observer r4 = (androidx.view.Observer) r4
            r1.observe(r2, r4)
        L3b:
            int r1 = br.com.xpinc.mobile.commons.widgets.presentation.WidgetsListView.IsEnabledMessageCompanion
            int r1 = r1 + 47
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.widgets.presentation.WidgetsListView.FlutterError = r2
            int r1 = r1 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.widgets.presentation.WidgetsListView.ColorUtilsCompanion():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0035 A[PHI: r3
      0x0035: PHI (r3v4 br.com.xpinc.mobile.commons.widgets.presentation.WidgetViewHolder) = 
      (r3v3 br.com.xpinc.mobile.commons.widgets.presentation.WidgetViewHolder)
      (r3v11 br.com.xpinc.mobile.commons.widgets.presentation.WidgetViewHolder)
     binds: [B:8:0x0033, B:5:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit FlutterError(br.com.xpinc.mobile.commons.widgets.presentation.WidgetsListView r3, int r4, androidx.fragment.app.FragmentManager r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.widgets.presentation.WidgetsListView.IsEnabledMessageCompanion
            int r1 = r1 + 23
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.widgets.presentation.WidgetsListView.FlutterError = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L25
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            java.util.List<br.com.xpinc.mobile.commons.widgets.presentation.WidgetViewHolder> r3 = r3.IsEnabledMessage
            java.lang.Object r3 = kotlin.collections.CollectionsKt.getOrNull(r3, r4)
            br.com.xpinc.mobile.commons.widgets.presentation.WidgetViewHolder r3 = (br.com.xpinc.mobile.commons.widgets.presentation.WidgetViewHolder) r3
            r4 = 34
            int r4 = r4 / 0
            if (r3 == 0) goto L41
            goto L35
        L25:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            java.util.List<br.com.xpinc.mobile.commons.widgets.presentation.WidgetViewHolder> r3 = r3.IsEnabledMessage
            java.lang.Object r3 = kotlin.collections.CollectionsKt.getOrNull(r3, r4)
            br.com.xpinc.mobile.commons.widgets.presentation.WidgetViewHolder r3 = (br.com.xpinc.mobile.commons.widgets.presentation.WidgetViewHolder) r3
            if (r3 == 0) goto L41
        L35:
            r3.ColorUtils(r5)
            int r3 = br.com.xpinc.mobile.commons.widgets.presentation.WidgetsListView.IsEnabledMessageCompanion
            int r3 = r3 + 85
            int r4 = r3 % 128
            br.com.xpinc.mobile.commons.widgets.presentation.WidgetsListView.FlutterError = r4
            int r3 = r3 % r0
        L41:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.widgets.presentation.WidgetsListView.FlutterError(br.com.xpinc.mobile.commons.widgets.presentation.WidgetsListView, int, androidx.fragment.app.FragmentManager):kotlin.Unit");
    }

    private static final Unit ColorUtils(final WidgetsListView widgetsListView, final int i) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(widgetsListView, "");
        widgetsListView.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.mobile.commons.widgets.presentation.WidgetsListView$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessageCompanion + 119;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    return (Unit) WidgetsListView.ColorUtilsCompanion(WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), -69659899, WebSocketReader.ColorUtils(), new Object[]{this.IsEnabledMessage, Integer.valueOf(i), (FragmentManager) obj}, WebSocketReader.ColorUtils(), 69659900);
                }
                throw null;
            }
        });
        Unit unit = Unit.INSTANCE;
        int i3 = FlutterError + 75;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private final void ColorUtilsCompanion(WidgetsAdapter.Item p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage.add(FlutterError(p0));
        int i4 = IsEnabledMessageCompanion + 79;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 3 / 0;
        }
    }

    private final WidgetViewHolder FlutterError(WidgetsAdapter.Item p0) {
        int i = 2 % 2;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        WidgetViewHolder widgetViewHolder = new WidgetViewHolder(context, null, 2, null);
        IsEnabledMessage().ColorUtilsCompanion.addView(widgetViewHolder);
        widgetViewHolder.setContent(p0);
        int i2 = FlutterError + 67;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return widgetViewHolder;
    }

    private static final Unit IsEnabledMessageCompanion(WidgetsListView widgetsListView, FragmentManager fragmentManager) {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(widgetsListView, "");
        Intrinsics.checkNotNullParameter(fragmentManager, "");
        Iterator<T> it = widgetsListView.IsEnabledMessage.iterator();
        while (it.hasNext()) {
            int i4 = IsEnabledMessageCompanion + 95;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            ((WidgetViewHolder) it.next()).FlutterError(fragmentManager);
        }
        Unit unit = Unit.INSTANCE;
        int i6 = FlutterError + 57;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        for (WidgetViewHolder widgetViewHolder : this.IsEnabledMessage) {
            if (this.decorator != null) {
                int i4 = IsEnabledMessageCompanion + 55;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
            }
        }
        int i5 = IsEnabledMessageCompanion + 49;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 14 / 0;
        }
    }

    private final void IsEnabledMessageCompanion(Function1<? super FragmentManager, Unit> p0) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 3;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (this.fragmentManager != null) {
            int i5 = i2 + 103;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            p0.invoke(getFragmentManager());
            if (i6 != 0) {
                int i7 = 97 / 0;
            }
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        WidgetsListView widgetsListView = (WidgetsListView) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        FragmentManager fragmentManager = (FragmentManager) objArr[2];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(widgetsListView, iIntValue, fragmentManager);
        }
        FlutterError(widgetsListView, iIntValue, fragmentManager);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setFragmentManager(FragmentManager fragmentManager) {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fragmentManager, "");
        this.fragmentManager = fragmentManager;
        int i4 = IsEnabledMessageCompanion + 59;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 11 / 0;
        }
    }

    public final void setAdapter(WidgetsAdapter widgetsAdapter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.adapter = widgetsAdapter;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final WidgetsDecorator getDecorator() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        WidgetsDecorator widgetsDecorator = this.decorator;
        int i5 = i3 + 3;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return widgetsDecorator;
        }
        throw null;
    }

    public final WidgetsAdapter getAdapter() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 27;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        WidgetsAdapter widgetsAdapter = this.adapter;
        int i5 = i2 + 97;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return widgetsAdapter;
    }

    private final void IsEnabledMessageCompanion() {
        ColorUtilsCompanion(WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), -318157185, WebSocketReader.ColorUtils(), new Object[]{this}, WebSocketReader.ColorUtils(), 318157187);
    }

    private final void ColorUtils() {
        ColorUtilsCompanion(WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), -1575393270, WebSocketReader.ColorUtils(), new Object[]{this}, WebSocketReader.ColorUtils(), 1575393270);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WidgetsListView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ Unit IsEnabledMessage(WidgetsListView widgetsListView, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 115;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Unit unitColorUtils = ColorUtils(widgetsListView, i);
        if (i4 != 0) {
            int i5 = 67 / 0;
        }
        return unitColorUtils;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(WidgetsListView widgetsListView, int i, FragmentManager fragmentManager) {
        return (Unit) ColorUtilsCompanion(WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), -69659899, WebSocketReader.ColorUtils(), new Object[]{widgetsListView, Integer.valueOf(i), fragmentManager}, WebSocketReader.ColorUtils(), 69659900);
    }

    public static /* synthetic */ Unit ColorUtils(WidgetsListView widgetsListView, FragmentManager fragmentManager) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(widgetsListView, fragmentManager);
        }
        IsEnabledMessageCompanion(widgetsListView, fragmentManager);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(WidgetsListView widgetsListView, List list) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(widgetsListView, list);
        int i4 = IsEnabledMessageCompanion + 53;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }
}
